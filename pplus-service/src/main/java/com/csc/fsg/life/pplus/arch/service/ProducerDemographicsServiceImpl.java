package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.NiprModel;
import com.csc.fsg.life.pplus.arch.dao.NiprDAO;
import com.csc.fsg.life.pplus.arch.dao.NiprDAOImpl;
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;

/* Modifications: T0202, ENH1382 */

@Service("producerDemographicsService")
public class ProducerDemographicsServiceImpl extends MasterProducerService
		implements ProducerDemographicsService {

	public ProducerDemographicsServiceImpl() {
	}

	@Override
	public void add(ServiceParam param, AddressDetail addressDetail)
			throws BusinessException, ServiceManagerException {
		this.masterAddAddressPanel(param, addressDetail);
	}

	@Override
	public void update(ServiceParam param, AddressDetail addressDetail)
			throws BusinessException, ServiceManagerException {
		this.masterUpdateAddressPanel(param, addressDetail);
	}

	@Override
	public void delete(ServiceParam param, AddressDetail addressDetail)
			throws BusinessException, ServiceManagerException {
		this.masterDeleteAddressPanel(param, addressDetail);
	}

	@Override
	public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
			throws BusinessException, ServiceManagerException {
		return this.masterInquireAddress(param, inquiryRequest);
	}
	
	@Override
	public Object inquireAddresses(ServiceParam param,
			InquiryRequest inquiryRequest) throws BusinessException,
			ServiceManagerException {
		return this.masterInquireOfficeAddresses(param, inquiryRequest);
	}
	
	@Override
	public Object inquireAgentCommission(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException,
			ServiceManagerException {
		return this.masterInquireAgentCommission(param, inquiryRequest);
	}
	
	@Override
	public List<AcrHindexModel> inquireACRHINDEX(AcrHindexModel model,
			UserContext context) throws DataAccessException {
		return this.masterInquireACRHINDEX(model, context);
	}
	
	@Override
    public void updateAgreement(ServiceParam param, AgentCommission agentCommission)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0029", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("AgreementInquiryMaintenanceService.update");
        smi.addInputObject(agentCommission);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }

	@Override
	public NiprModel selectXmlDataFromNipr(UserContext context, String npnNumber) {
		NiprDAO niprDao = new NiprDAOImpl(context);
		return niprDao.selectXmlDataFromNipr(npnNumber);
	}
	
	@Override
	public List<NiprModel> selectListXmlDataFromNipr(UserContext context, String npnNumber) {
		NiprDAO niprDao = new NiprDAOImpl(context);
		return niprDao.selectListXmlDataFromNipr(npnNumber);
	}
	
}

