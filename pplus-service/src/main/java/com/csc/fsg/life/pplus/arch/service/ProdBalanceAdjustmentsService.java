package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.PayeeModel;
import com.csc.fsg.life.pplus.producer.bo.BalanceAdjustment;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="producer.financial.prodBalanceAdjustmentService")
public interface ProdBalanceAdjustmentsService extends Service
{
	// Add Bal Adj
	@ServiceMetaData (serviceEventType = ServiceEventType.ADD)
	public void addBalAdj(ServiceParam param,BalanceAdjustment balanceAdjustment)
	throws BusinessException, ServiceManagerException;

    // Update Bal Adj
	@ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
	public void updateBalAdj(ServiceParam param,BalanceAdjustment balanceAdjustment)
	throws BusinessException, ServiceManagerException;

	// Delete Bal Adj
	@ServiceMetaData (serviceEventType = ServiceEventType.DELETE)
	public void deleteBalAdj(ServiceParam param,BalanceAdjustment balanceAdjustment)
		throws BusinessException, ServiceManagerException;
	
	// Inquire PAYEE
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<PayeeModel> inquirePAYEE(PayeeModel model, UserContext context)
			throws BusinessException, DataAccessException;

}