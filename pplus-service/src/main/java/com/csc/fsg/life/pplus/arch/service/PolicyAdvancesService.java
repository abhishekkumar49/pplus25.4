package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.policy.bo.AdvanceBalanceAdjustmentTrx;

/* Modifications: T0202, ENH1292 */

@ServiceMetaData (functionalId="policy.maintenance.policyadvancesService")
public interface PolicyAdvancesService extends Service {

	// Inquire
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquire(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateR(ServiceParam param, AdvanceBalanceAdjustmentTrx advanceBalanceAdjustmentTrx) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, AdvanceBalanceAdjustmentTrx advanceBalanceAdjustmentTrx) throws BusinessException, ServiceManagerException;
	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void add(ServiceParam param, AdvanceBalanceAdjustmentTrx advanceBalanceAdjustmentTrx) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void addR(ServiceParam param, AdvanceBalanceAdjustmentTrx advanceBalanceAdjustmentTrx) throws BusinessException, ServiceManagerException;

	// Delete
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void delete(ServiceParam param, AdvanceBalanceAdjustmentTrx advanceBalanceAdjustmentTrx) throws BusinessException, ServiceManagerException;
}
