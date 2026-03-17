package com.csc.fsg.life.rest.pplus.service;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.MasterRecordChangeService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.MasterRecordChange;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.ProducerMasterRecordChangeUpdate;
import com.csc.fsg.life.rest.util.RestDateHelper;

/* Modifications : ENH 1359 */ 

@Service
public class ProducerMasterRecordChangeServiceImpl extends PPlusBaseServiceImpl implements ProducerMasterRecordChangeService {
	
	@Autowired
	ProducerTemplateAddInitService producerTemplateAddInitService = null;
	
	@Autowired
	MasterRecordChangeService masterRecordChangeService = null;
	
	private Timestamp timeStampCty;
	
	/**
	 * Get the Producer Information.
	 */
	public AgentPersonal getAgentPersonalInfo(RestServiceParam restParam, String companyCode, String agentId)
			throws ServiceManagerException, BusinessException {

		AgentPersonal agentPersonal = null;
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.init(restParam.getUserContext());

		if (companyCode != null && agentId != null) {
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10));
			agentPersonal = (AgentPersonal) producerTemplateAddInitService.inquireAgent(restParam.getServiceParam(),
					inquiryRequest);
		} else {
			agentPersonal = (AgentPersonal) getBean("agentPersonal");
			agentPersonal.init(restParam.getUserContext());
		}
		return agentPersonal;
	}
	
	@Override
	public boolean updateProducerContractRecord(RestServiceParam restParam,
			ProducerMasterRecordChangeUpdate producerMasterRecordChangeUpdate, String companyCode, String producerId)
			throws BusinessException {
		MasterRecordChange masterRecordChange = (MasterRecordChange) getBean("masterRecordChange");
		MasterRecordChange masterRecordChange1 = (MasterRecordChange) getBean("masterRecordChange");
		//InquiryRequest masterInquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		boolean status = false;
		try {
			if (validateProducerMasterRecordChangeUpdate(restParam, producerMasterRecordChangeUpdate,companyCode, producerId)) {
				InquiryRequest masterInquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				masterInquiryRequest.init(restParam.getUserContext());
				masterInquiryRequest.setCompanyCode(companyCode);
				AgentPersonal agentPersonal = (AgentPersonal) getAgentPersonalInfo(restParam, companyCode, producerId);
				//timeStampCty = agentPersonal.getTimeStamp().;
				if (agentPersonal.getSexCode().equals("E"))
					masterInquiryRequest.setMasterAgentId(DAOUtils
							.getJustifiedString(agentPersonal.getCorpTaxNumber() + agentPersonal.getCorpTaxSuffix(), 10));
				else
					masterInquiryRequest.setMasterAgentId(
							DAOUtils.getJustifiedString(agentPersonal.getTaxNumber().trim() + agentPersonal.getTaxSuffix(), 10));
				masterRecordChange = (MasterRecordChange) masterRecordChangeService.inquire(restParam.getServiceParam(), masterInquiryRequest);
				masterRecordChange = buildUpdateMasterData(restParam, producerMasterRecordChangeUpdate, producerId,masterRecordChange);
				masterRecordChange.setTimeStamp(masterRecordChange.getTimeStamp());
				restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
				masterRecordChange.setAgentAprCount(masterRecordChange.getAgentAprCount());
				masterRecordChange.setCompanyCode(restParam.getUserContext().getCompanyCode());
				masterRecordChangeService.update(restParam.getServiceParam(), masterRecordChange);
				status = true;
			} else {
				throw new RestServiceException(new ErrorDetails("Invalid Data", HttpStatus.BAD_REQUEST));
			}
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;
		
	}
	
	private boolean validateProducerMasterRecordChangeUpdate(RestServiceParam restParam,
			ProducerMasterRecordChangeUpdate producerMasterRecordChangeUpdate, String companyCode, String producerId) {
		boolean isValidData = true;
		boolean check = false;

		/*
		 * try { AgentPersonal agentPersonal = (AgentPersonal)
		 * getAgentPersonalInfo(restParam, companyCode, producerId); if
		 * (producerMasterRecordChangeUpdate.getGender().equals("E"))
		 * producerMasterRecordChangeUpdate.setCorpTaxNum(DAOUtils
		 * .getJustifiedString(agentPersonal.getCorpTaxNumber() +
		 * agentPersonal.getCorpTaxSuffix(), 10)); else
		 * producerMasterRecordChangeUpdate.setSocialSecurityNum(
		 * DAOUtils.getJustifiedString(agentPersonal.getTaxNumber().trim() +
		 * agentPersonal.getTaxSuffix(), 10)); } catch (BusinessException e) {
		 * e.printStackTrace(); }
		 */

		if (producerMasterRecordChangeUpdate.getGender().trim().equalsIgnoreCase("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field Gender ", HttpStatus.BAD_REQUEST));
		} else if (producerMasterRecordChangeUpdate.getGender().equalsIgnoreCase("E")) {
			if (producerMasterRecordChangeUpdate.getPaynameCode().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field Pay Name Code ", HttpStatus.BAD_REQUEST));
			} else if (!validateFieldValueFromAVM(restParam.getUserContext(), MasterRecordChange.class, "payNameCode",
					producerMasterRecordChangeUpdate.getPaynameCode())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Pay Name Code ", HttpStatus.BAD_REQUEST));
			} else if (!producerMasterRecordChangeUpdate.getPaynameCode().equalsIgnoreCase("C")) {
				check = true;
				isValidData = false;
			} else if (producerMasterRecordChangeUpdate.getCorporateName().trim().length() == 0) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field Corporate Name ", HttpStatus.BAD_REQUEST));
			}

		} else if (producerMasterRecordChangeUpdate.getGender().equalsIgnoreCase("M")
				|| producerMasterRecordChangeUpdate.getGender().equalsIgnoreCase("F")) {
			if (producerMasterRecordChangeUpdate.getPaynameCode().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field Pay Name Code ", HttpStatus.BAD_REQUEST));
			} else if (!validateFieldValueFromAVM(restParam.getUserContext(), MasterRecordChange.class, "payNameCode",
					producerMasterRecordChangeUpdate.getPaynameCode())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Pay Name Code ", HttpStatus.BAD_REQUEST));
			} else if (producerMasterRecordChangeUpdate.getPaynameCode().equalsIgnoreCase("C")) {
				isValidData = false;
				check = true;
			} else if (producerMasterRecordChangeUpdate.getPaynameCode().equalsIgnoreCase("N")) {
				if (producerMasterRecordChangeUpdate.getCorporateName() == null
						|| producerMasterRecordChangeUpdate.getCorporateName().trim().length() == 0) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Missing value in the field Corporate Name ", HttpStatus.BAD_REQUEST));
				}
			} else {
				if (producerMasterRecordChangeUpdate.getLastName() == null
						|| producerMasterRecordChangeUpdate.getLastName().trim().length() == 0) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("Missing value in the field Last Name ", HttpStatus.BAD_REQUEST));
				}
			}
		} else if (!producerMasterRecordChangeUpdate.getGender().trim().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), MasterRecordChange.class, "sexCode",
					producerMasterRecordChangeUpdate.getGender())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Sex Code", HttpStatus.BAD_REQUEST));
			}
		}
		if (!producerMasterRecordChangeUpdate.getIsTaxIdPayOnDemand().trim().equalsIgnoreCase("")) {
			if (!((producerMasterRecordChangeUpdate.getIsTaxIdPayOnDemand().equalsIgnoreCase("N"))
					|| (producerMasterRecordChangeUpdate.getIsTaxIdPayOnDemand().equalsIgnoreCase("Y"))))

			{
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid IsTaxIdPayOnDemand ", HttpStatus.BAD_REQUEST));
			}
		}
		if (check == true) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Sex/Pay Code/Name mismatch ", HttpStatus.BAD_REQUEST));
		}

		if ((producerMasterRecordChangeUpdate.getGender().equals("F")
				|| producerMasterRecordChangeUpdate.getGender().equals("M"))
				&& producerMasterRecordChangeUpdate.getSocialSecurityNum().equals("")) {
			producerMasterRecordChangeUpdate
					.setSocialSecurityNum(producerMasterRecordChangeUpdate.getSocialSecurityNum());
			producerMasterRecordChangeUpdate.setCorpTaxNum("");
		}
		if (producerMasterRecordChangeUpdate.getGender().equals("E")
				&& producerMasterRecordChangeUpdate.getCorpTaxNum().equals("")) {
			producerMasterRecordChangeUpdate.setCorpTaxNum(producerMasterRecordChangeUpdate.getCorpTaxNum());
			producerMasterRecordChangeUpdate.setSocialSecurityNum("");
		}
		if ((producerMasterRecordChangeUpdate.getGender().equals("F")
				|| producerMasterRecordChangeUpdate.getGender().equals("M"))
				&& producerMasterRecordChangeUpdate.getSocialSecurityNum().equals("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Missing Value in the field SSN", HttpStatus.BAD_REQUEST));
		}

		if (producerMasterRecordChangeUpdate.getGender().equals("E")
				&& producerMasterRecordChangeUpdate.getCorpTaxNum().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field Tax Id", HttpStatus.BAD_REQUEST));

		}

		return isValidData;

	}
	
	private MasterRecordChange buildUpdateMasterData(RestServiceParam param, ProducerMasterRecordChangeUpdate producerMasterRecordChangeUpdate,
			String decryptedProducerId,MasterRecordChange masterRecordChange) throws BusinessException {
		//MasterRecordChange masterRecordChange = (MasterRecordChange) getBean("masterRecordChange");
		masterRecordChange.setSexCode(producerMasterRecordChangeUpdate.getGender());
		if (!producerMasterRecordChangeUpdate.getBirthDate().trim().equals("")) {
			try {
				masterRecordChange.setBirthDate(RestDateHelper.toDate(producerMasterRecordChangeUpdate.getBirthDate()));
			} catch (ParseException pex) {
				throw new RestServiceException(new ErrorDetails(
						"Please enter a valid  date  format in the field  Birth Date", HttpStatus.BAD_REQUEST));
			}
			if (!compareDate(producerMasterRecordChangeUpdate.getBirthDate())) {
				throw new RestServiceException(
						new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
			}
		}
		masterRecordChange.setPayNameCode(producerMasterRecordChangeUpdate.getPaynameCode());
		masterRecordChange.setLastName(producerMasterRecordChangeUpdate.getLastName());
		masterRecordChange.setFirstName(producerMasterRecordChangeUpdate.getFirstname());
		masterRecordChange.setNamePrefix(producerMasterRecordChangeUpdate.getNamePrefix());
		masterRecordChange.setNameSuffix(producerMasterRecordChangeUpdate.getNamesuffix());
		masterRecordChange.setCorporateName(producerMasterRecordChangeUpdate.getCorporateName());
		masterRecordChange.setUserArea1(producerMasterRecordChangeUpdate.getUserArea_1());
		//masterRecordChange.setCorptaxnum(producerMasterRecordChangeUpdate.getCorpTaxNum());
		masterRecordChange.setOverCtrNumber(producerMasterRecordChangeUpdate.getDealerId());
		masterRecordChange.setMiddleName(producerMasterRecordChangeUpdate.getMiddleName());
		masterRecordChange.setNationalProdNo(producerMasterRecordChangeUpdate.getNationalProducerNum());
		masterRecordChange.setNickName(producerMasterRecordChangeUpdate.getNickName());
		masterRecordChange.setSpouseName(producerMasterRecordChangeUpdate.getSpouseName());
		masterRecordChange.setMprPodEligibility(producerMasterRecordChangeUpdate.getIsTaxIdPayOnDemand());
		if (!producerMasterRecordChangeUpdate.getNationalProducerNum().equals("")) {
			Long nationalProducerNumber = new Long(masterRecordChange.getNationalProdNo());
			if (nationalProducerNumber.equals(new Long(0)))
				masterRecordChange.setNationalProdNo("");
		}
		masterRecordChange.setLastChgOperator(param.getUserContext().getUserId().toUpperCase());
		masterRecordChange.setLastChangeDate(new Date());
		if (producerMasterRecordChangeUpdate.getGender().equalsIgnoreCase("E")) { // gender
			// =
			// corporation
			masterRecordChange.setCorptaxnum(producerMasterRecordChangeUpdate.getCorpTaxNum().trim());
			
			masterRecordChange.setTaxNumber("");
			masterRecordChange.setCorpTaxSuf(masterRecordChange.getTaxSuffix());
			masterRecordChange.setTaxSuffix("");
			masterRecordChange.setMasterAgentId(DAOUtils
					.getJustifiedString(masterRecordChange.getCorptaxnum().trim() + masterRecordChange.getCorpTaxSuf(), 10));
			if (producerMasterRecordChangeUpdate.getPaynameCode().equalsIgnoreCase("C")) {// if
				// payNameCode
				// is
				// Corporation
				masterRecordChange.setFirstName("");
				masterRecordChange.setMiddleName("");
				masterRecordChange.setLastName("");
			} else {// if paynameCode is individual or non corporate
				masterRecordChange.setFirstName("");
				masterRecordChange.setMiddleName("");
				masterRecordChange.setLastName("");
				masterRecordChange.setCorporateName("");
			}
		} else { // gender= male or female
			masterRecordChange.setTaxNumber(producerMasterRecordChangeUpdate.getSocialSecurityNum().trim());
			masterRecordChange.setCorptaxnum("");
			masterRecordChange.setMasterAgentId(
					DAOUtils.getJustifiedString(masterRecordChange.getTaxNumber().trim() + masterRecordChange.getTaxSuffix(), 10));
			if (producerMasterRecordChangeUpdate.getPaynameCode().equalsIgnoreCase("I")) { // if
				// payname
				// code
				// is
				// individual
				masterRecordChange.setCorporateName("");
			} else if (producerMasterRecordChangeUpdate.getPaynameCode().equalsIgnoreCase("N")) {// if
				// payname
				// code
				// is
				// noncorporate
				masterRecordChange.setFirstName("");
				masterRecordChange.setMiddleName("");
				masterRecordChange.setLastName("");
			} else if (producerMasterRecordChangeUpdate.getPaynameCode().equalsIgnoreCase("C")) {// if
				// paynamecode
				// is
				// corporate
				masterRecordChange.setFirstName("");
				masterRecordChange.setMiddleName("");
				masterRecordChange.setLastName("");
				masterRecordChange.setCorporateName("");
			}
		}
		masterRecordChange.setMasterCompanyCode(masterRecordChange.getMasterCompanyCode());
		//masterRecordChange.setTimeStamp(format(agentPersonal.getTimeStamp(), agentPersonal.getTimeStamp().getNanos()));
		return masterRecordChange;
	}
	
	public boolean compareDate(String date) {
		try {
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
			Date dateStart = dateFormat.parse("1900-01-01");
			Date dateEnd = dateFormat.parse("9999-12-31");
			if (date != null) {
				Date enteredDate = dateFormat.parse(date);
				if (enteredDate.after(dateStart) && enteredDate.before(dateEnd))
					return true;
				else
					return false;

			}
		} catch (ParseException e) {
			throw new RestServiceException(new ErrorDetails("Please enter valid Date format", HttpStatus.BAD_REQUEST));
		}
		return false;
	}
}
