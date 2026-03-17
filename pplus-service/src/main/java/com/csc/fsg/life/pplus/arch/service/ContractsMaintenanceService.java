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
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.ContractModel;
import com.csc.fsg.life.pplus.arch.bo.Contracts;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="producer.maintenance.contractsService")
public interface ContractsMaintenanceService extends Service {

	// Inquire Contracts
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireContracts(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Inquire Contract
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireContract(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void add(ServiceParam param, Contracts contracts) throws BusinessException, ServiceManagerException;

	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, Contracts contracts) throws BusinessException, ServiceManagerException;

	// Delete
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void delete(ServiceParam param, Contracts contracts) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List selectListFromCONTRACT(UserContext userContext, ContractModel contModel)throws BusinessException,DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public AprModel inquireTemplateNameFromAPR(AprModel request, UserContext userContext)throws BusinessException;
}
