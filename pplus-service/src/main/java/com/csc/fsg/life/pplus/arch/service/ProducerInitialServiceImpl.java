package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;

/* Modifications: T0202 */

@Service("producerInitialService")
public class ProducerInitialServiceImpl extends MasterProducerService
    implements ProducerInitialService
{

	public ProducerInitialServiceImpl() {
		eventId = "E0026";
	}
	
	// Inquire Templates
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	return masterInquireProducerTemplateMaintenance(param, inquiryRequest);
    }
    
    // Add
    public void add(ServiceParam param, AgentPersonal agentPersonal)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("ProducerInitialService.add");
        smi.addInputObject(agentPersonal);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    @Override
	public List<MprModel> inquireMPR(MprModel model, UserContext context)
			throws DataAccessException {
		return this.masterInquireMPR(model, context);
	}
    
    @Override
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model,
			UserContext context) throws DataAccessException {
		return this.masterInquireAPRByCompanyCodeAgentId(model, context);
	}
}
