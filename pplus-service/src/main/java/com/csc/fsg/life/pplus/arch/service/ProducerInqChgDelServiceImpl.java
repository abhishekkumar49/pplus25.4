package com.csc.fsg.life.pplus.arch.service;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;

/* Modifications: T0202 */

@Service("producerInqChgDelService")
public class ProducerInqChgDelServiceImpl extends MasterProducerService
		implements ProducerInqChgDelService {

	public ProducerInqChgDelServiceImpl() {
		eventId = "E0026";
	}

    // Update
    public void update(ServiceParam param, AgentPersonal agentPersonal)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProducerInqChgDelService.update");
        smi.addInputObject(agentPersonal);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void delete(ServiceParam param, AgentPersonal agentPersonal)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("ProducerInqChgDelService.delete");
        smi.addInputObject(agentPersonal);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void updateComm(ServiceParam param, AgentPersonal agentPersonal)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0030", this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("ProducerInqChgDelService.update");
        smi.addInputObject(agentPersonal);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    @Override
	public AprModel inquireTemplateNameFromAPR(AprModel model, UserContext context) throws DataAccessException {
		return this.masterInquireTemplateNameFromAPR(model, context);
	}
    
    @Override
	public void addIdChange(ServiceParam param, IdChange idChange) throws BusinessException, ServiceManagerException {
		this.masterAddIdChange(param, idChange);
		
	}
}
