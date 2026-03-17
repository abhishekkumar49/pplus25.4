package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;

/* Modifications: T0202 */

@Service("producerTemplateMaintenanceInitService")
public class ProducerTemplateMaintenanceInitServiceImpl extends
		MasterProducerService implements ProducerTemplateMaintenanceInitService {

	public ProducerTemplateMaintenanceInitServiceImpl() {
	}
    
    // Inquire Templates
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
        return masterInquireProducerTemplateMaintenance(param, inquiryRequest);
    }
    
	//Update Template
	public void updateTemplate(ServiceParam param, AgentTemplate agentTemplate)
	throws BusinessException, ServiceManagerException
	{
		// build service manager input
		
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0246", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProducerTemplateMaintenanceInitService.update");
		smi.addInputObject(agentTemplate);

		// invoke the event using Service Manager
		invoke(param, smi);
	}
	
	//Delete Template
	public void deleteTemplate(ServiceParam param, AgentTemplate agentTemplate)
	throws BusinessException, ServiceManagerException
	{
		// build service manager input
		
		ServiceManagerInput smi = new ServiceManagerInput(param, "E0246", this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ProducerTemplateMaintenanceInitService.update");
		smi.addInputObject(agentTemplate);

		// invoke the event using Service Manager
		invoke(param, smi);
	}
	
	@Override
	public Object inquireTemplate(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException {
		return this.masterInquireTemplate(param, inquiryRequest);
	}
}
