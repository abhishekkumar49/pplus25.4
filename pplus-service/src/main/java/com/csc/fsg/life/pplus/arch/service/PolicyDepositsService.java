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
import com.csc.fsg.life.pplus.arch.bo.CovcommModel;
import com.csc.fsg.life.pplus.arch.bo.PcrModel;
import com.csc.fsg.life.pplus.arch.bo.Pcrs1Model;
import com.csc.fsg.life.pplus.policy.bo.PaymentTransaction;

/* Modifications: T0202 , PPLUSDEV-5871, ENH1292  */

@ServiceMetaData(functionalId="policy.maintenance.policydepositService")
public interface PolicyDepositsService extends Service {
	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public Object add(ServiceParam param, PaymentTransaction paymentTransaction) throws BusinessException, ServiceManagerException;

	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public Object update(ServiceParam param, PaymentTransaction paymentTransaction) throws BusinessException, ServiceManagerException;

	// Inquire COVCOMM
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<CovcommModel> inquireCOVCOMM(CovcommModel covcommModel, UserContext context) throws BusinessException, DataAccessException;

	// Inquire PCRS1
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<Pcrs1Model> inquirePCRS1(Pcrs1Model pcrs1Model, UserContext context) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PcrModel> selectListFromPCR(PcrModel model, UserContext context) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public Object addRealTime(ServiceParam param, PaymentTransaction paymentTransaction) throws BusinessException, ServiceManagerException;

	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public Object updateRealTime(ServiceParam param,PaymentTransaction paymentTransaction) throws BusinessException, ServiceManagerException;
}
