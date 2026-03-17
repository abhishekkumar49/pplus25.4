package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.policy.bo.PlanInfo;

/* Modifications: T0202 */

@Service("caseAddService")
public class CaseAddServiceImpl extends BusinessService
    implements CaseAddService
{
	
	public CaseAddServiceImpl() {
		eventId = "E0154";
	}
    
	@Override
	public void add(ServiceParam param, PlanInfo planInfo)
			throws BusinessException, ServiceManagerException {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("CaseInfoService.add");
        smi.addInputObject(planInfo);

		// invoke the event using Service Manager
    	invoke(param, smi);
	}
}
