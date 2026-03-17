package com.csc.fsg.life.pplus.arch.service;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.TobroModel;
import com.csc.fsg.life.pplus.producer.bo.CoverageAddTrx;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrx;

/* Modifications: T0202, ENH1273 */

@ServiceMetaData (functionalId="producer.correction.producerCorrectionService")
public interface ProducerCorrectionService extends Service {

	// Update EA
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public Object updatePolicyAddTransaction(ServiceParam param, PolicyAddTrx policyAddTrx) throws BusinessException, ServiceManagerException;

	// Delete EA
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deletePolicyAddTransaction(ServiceParam param, PolicyAddTrx policyAddTrx) throws BusinessException, ServiceManagerException;

	// Update GS
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateCoverageAddTransaction(ServiceParam param, CoverageAddTrx coverageAddTrx) throws BusinessException, ServiceManagerException;

	// Delete GS
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteCoverageAddTransaction(ServiceParam param, CoverageAddTrx coverageAddTrx) throws BusinessException, ServiceManagerException;

	// Inquire PAYEE
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public TobroModel selectByPrimaryKey(TobroModel model, UserContext context) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Producer findProducer(ServiceParam param, Producer producer) throws BusinessException, DataAccessException;

}
