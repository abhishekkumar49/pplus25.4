package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.policy.bo.PlanInfo;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="policy.case.caseInfoService")
public interface CaseInfoService extends Service {
	// Overloaded Inquire
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquire(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Overloaded Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void add(ServiceParam param, PlanInfo planInfo) throws BusinessException, ServiceManagerException;

	// Overloaded Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, PlanInfo planInfo) throws BusinessException, ServiceManagerException;

	// Overloaded Delete
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void delete(ServiceParam param, PlanInfo planInfo) throws BusinessException, ServiceManagerException;

}
