package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.policy.bo.PlanInfo;

/* Modifications: T0202 */

@ServiceMetaData(functionalId="policy.case.caseAddService")
public interface CaseAddService extends Service
{
  	@ServiceMetaData(serviceEventType = ServiceEventType.ADD )
    public void add(ServiceParam param, PlanInfo planInfo)
    	throws BusinessException, ServiceManagerException;
}
