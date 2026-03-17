package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.policy.bo.RepositionTrx;

/* Modifications: T0202 ,PPLUSDEV-5875*/

@ServiceMetaData(functionalId = "policy.maintenance.policyrepositionService")
public interface PolicyRepositionService extends Service {

	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void add(ServiceParam param, RepositionTrx repositionTrx) throws BusinessException, ServiceManagerException;

	// Delete
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void update(ServiceParam param, RepositionTrx repositionTrx) throws BusinessException, ServiceManagerException;
	
	// real time Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void dynamicAdd(ServiceParam param, String eventId ,RepositionTrx repositionTrx) throws BusinessException, ServiceManagerException;

	// real time update
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void dynamicUpdate(ServiceParam param, String eventId ,RepositionTrx repositionTrx) throws BusinessException, ServiceManagerException;
}
