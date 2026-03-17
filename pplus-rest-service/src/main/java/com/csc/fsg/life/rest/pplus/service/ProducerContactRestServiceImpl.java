package com.csc.fsg.life.rest.pplus.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.ProducerInqChgDelService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalClientCentricData;
import com.csc.fsg.life.pplus.producer.copyobject.AgentPersonalClientCentricDataCopyObject;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.NotFoundException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.Contact;
import com.csc.fsg.life.rest.pplus.model.ContactInput;
import com.csc.fsg.life.rest.pplus.response.ProducerContactResponse;
import com.csc.fsg.life.rest.util.AvHelper;

/* Modifications: ENH1332 */

@Service
public class ProducerContactRestServiceImpl extends PPlusBaseServiceImpl implements ProducerContactRestService {
	
	@Autowired
	private CoreService coreService = null;
	
	@Autowired
	private ProducerTemplateAddInitService service;
	@Autowired
	private ProducerInqChgDelService updateService;
	
	public ProducerContactResponse getProducerContacts(RestServiceParam restParam, String companyCode, String producerId)
			throws BusinessException {
		
		return buildContacts(getProducerData(restParam, companyCode, producerId));
	}
	
	private AgentPersonal getProducerData(RestServiceParam restParam, String companyCode, String producerId) throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();

		InquiryRequest commKey = (InquiryRequest) coreService.getBean("inquiryRequest");
		commKey.init(userContext);
		commKey.setCompanyCode(companyCode);
		commKey.setAgentId(DAOUtils.getJustifiedString(producerId, 10));
		
		return  (AgentPersonal) service.inquireAgent(param, commKey);
		
	}
	
	private ProducerContactResponse buildContacts(AgentPersonal agentData) {
		ProducerContactResponse producerContactResp = new ProducerContactResponse();
		producerContactResp.setCompanyCode(agentData.getCompanyCode());
		producerContactResp.setProducerID(agentData.getAgentId());
		List<Contact> contacts = null;
		if (agentData != null && agentData.getAgentPersonalClientCentricData() != null && agentData.getAgentPersonalClientCentricData().size() > 0) {
			
			contacts = new ArrayList<Contact>();
			for (AgentPersonalClientCentricData agentContact : agentData.getAgentPersonalClientCentricData()) {
				Contact contact = new Contact();
				contact.setContactType(agentContact.getCommunicationType());
				contact.setContactInfo(agentContact.getCommunicationNum());
				contacts.add(contact);
			}
		}
		producerContactResp.setContacts(contacts);
		return producerContactResp;
	}
	
	public boolean addProducerContact(RestServiceParam restParam, String companyCode, String producerId, ContactInput contact)
			throws BusinessException {
		
		ServiceParam param = restParam.getServiceParam();
		boolean counter = false;
		try {
			AgentPersonal agentPersonalRecord = getProducerData(restParam, companyCode, producerId);
			agentPersonalRecord.setAgentId(DAOUtils.getJustifiedString(producerId.trim().toUpperCase(), 10));

			if (contact != null) {
				AgentPersonalClientCentricData agentPersonalClientCentricData = new AgentPersonalClientCentricDataCopyObject();
				if (contact.getContactType() == null || contact.getContactType().trim().equals(""))
					throw new NotFoundException("Contact Type not found");
				else if (contact.getContactInfo() == null || contact.getContactInfo().trim().equals(""))
					throw new NotFoundException("Contact Info not found");
				else {
					if (validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalClientCentricData.class,
							"CommunicationType", contact.getContactType())) {
						agentPersonalClientCentricData.setCommunicationType(contact.getContactType().toUpperCase());
					} else {
						throw new RestServiceException(
								new ErrorDetails("Invalid Contact Type", HttpStatus.BAD_REQUEST));
					}
				}
				
				for (int i = 0; i < agentPersonalRecord.getAgentPersonalClientCentricData().size(); i++) {
					if (agentPersonalRecord.getAgentPersonalClientCentricData().get(i).getCommunicationType()
							.equalsIgnoreCase(contact.getContactType())) {
						throw new RestServiceException(
								new ErrorDetails("Contact Type already exist", HttpStatus.BAD_REQUEST));
					}
				}
				agentPersonalClientCentricData.setCommunicationNum(contact.getContactInfo());
				agentPersonalRecord.getAgentPersonalClientCentricData().add(agentPersonalClientCentricData);

				agentPersonalRecord
						.setCltCentCtr(new Long(agentPersonalRecord.getAgentPersonalClientCentricData().size()));
				agentPersonalRecord.setLastChangeOperator(param.getUserContext().getUserId());
				agentPersonalRecord.setLastChangeDate(new Date());

				// set the company code in user context as we need to send the
				// company code to BE for verification
				param.getUserContext().setCompanyCode(companyCode.toUpperCase());
				updateService.updateComm(param, agentPersonalRecord);
				counter = true;
			}
		} finally {
			param.getUserContext().setProductCode(null);
		}
		return counter;
	}
	
	public boolean updateContact(RestServiceParam restParam, String companyCode, String producerId, ContactInput contact)
			throws BusinessException {
		
		ServiceParam param = restParam.getServiceParam();
		boolean counter = false ;
		if (contact == null || contact.getContactType() == null || contact.getContactType().trim().equals(""))
			throw new NotFoundException("Contact Type not found");
		else if (contact == null || contact.getContactInfo() == null || contact.getContactInfo().trim().equals(""))
			throw new NotFoundException("Contact Info not found");
		
		try {
			AgentPersonal agentPersonalRecord = getProducerData(restParam, companyCode, producerId);
			agentPersonalRecord.setAgentId(DAOUtils.getJustifiedString(producerId.trim().toUpperCase(), 10));
			
			if (agentPersonalRecord.getAgentPersonalClientCentricData() != null
					&& agentPersonalRecord.getAgentPersonalClientCentricData().size() > 0) {
				for (int i = 0; i < agentPersonalRecord.getAgentPersonalClientCentricData().size(); i++) {
					if (agentPersonalRecord.getAgentPersonalClientCentricData().get(i).getCommunicationType().equalsIgnoreCase(contact.getContactType())) {
						agentPersonalRecord.getAgentPersonalClientCentricData().remove(i);
						break;
					}
				}
			}
			AgentPersonalClientCentricData agentPersonalClientCentricData = new AgentPersonalClientCentricDataCopyObject();
			
			if (validateFieldValueFromAVM(restParam.getUserContext(), AgentPersonalClientCentricData.class,
					"CommunicationType", contact.getContactType())) {
				agentPersonalClientCentricData.setCommunicationType(contact.getContactType().toUpperCase());
			} else {
				throw new RestServiceException(new ErrorDetails("Invalid Contact Type", HttpStatus.BAD_REQUEST));
			}
			
			agentPersonalClientCentricData.setCommunicationNum(contact.getContactInfo());
			agentPersonalRecord.getAgentPersonalClientCentricData().add(agentPersonalClientCentricData);
			
			agentPersonalRecord.setCltCentCtr(new Long(agentPersonalRecord.getAgentPersonalClientCentricData().size()));
			agentPersonalRecord.setLastChangeOperator(param.getUserContext().getUserId());
			agentPersonalRecord.setLastChangeDate(new Date());
		
			//set the company code in user context as we need to send the company code to BE for verification
			param.getUserContext().setCompanyCode(companyCode.toUpperCase());
			updateService.updateComm(param, agentPersonalRecord);
			counter = true ;
		} finally {
			param.getUserContext().setProductCode(null);
		}
		/*Response response = new Response();
		response.setResponseMsg("Contact Information updated sucessfully");*/
		return counter;
	}
	
	public boolean deleteContact(RestServiceParam restParam, String companyCode, String producerId, String contactType)
			throws BusinessException {
		
		ServiceParam param = restParam.getServiceParam();
		boolean counter = false ;
		if (contactType == null || contactType.isEmpty())
			throw new NotFoundException("Contact Type not found");
		
		AgentPersonal agentPersonalRecord = getProducerData(restParam, companyCode, producerId);
		agentPersonalRecord.setAgentId(DAOUtils.getJustifiedString(producerId.trim().toUpperCase(), 10));
		
		boolean contactTypeRemoved = false;
		if (agentPersonalRecord.getAgentPersonalClientCentricData() != null
				&& agentPersonalRecord.getAgentPersonalClientCentricData().size() > 0) {
			for (int i = 0; i < agentPersonalRecord.getAgentPersonalClientCentricData().size(); i++) {
				if (agentPersonalRecord.getAgentPersonalClientCentricData().get(i).getCommunicationType().equalsIgnoreCase(contactType)) {
					agentPersonalRecord.getAgentPersonalClientCentricData().remove(i);
					contactTypeRemoved = true;
					break;
				}
			}
		}
		
		if (!contactTypeRemoved)
			throw new NotFoundException("Contact Type does not exist");
		
		agentPersonalRecord.setCltCentCtr(new Long(agentPersonalRecord.getAgentPersonalClientCentricData().size()));
		agentPersonalRecord.setLastChangeOperator(param.getUserContext().getUserId());
		agentPersonalRecord.setLastChangeDate(new Date());
	
		//set the company code in user context as we need to send the company code to BE for verification
		param.getUserContext().setCompanyCode(companyCode.toUpperCase());
		updateService.updateComm(param, agentPersonalRecord);
		counter = true ;
		/*Response response = new Response();
		response.setResponseMsg("Contact Information deleted sucessfully");*/
		return counter;
	}
	
}
