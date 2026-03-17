package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplateUpdate;
import com.csc.fsg.life.pplus.template.bo.ContractTemplate;
import com.csc.fsg.life.pplus.template.bo.ContractTemplateUpdate;

/* Modifications: T0202,  ENH1290, PPLUSDEV-7142 */

@ServiceMetaData (functionalId="producer.template.contracttemplateService")
public interface ContractTemplateMaintenanceService extends Service {
	// Inquire Contracts
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireContracts(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Inquire Contract
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireContract(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void addTemplateForDonot(ServiceParam param, ContractTemplateUpdate contractTemplate) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public Object addTemplate(ServiceParam param, ContractTemplateUpdate contractTemplate) throws BusinessException, ServiceManagerException;

	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateTemplateForDonot(ServiceParam param, ContractTemplateUpdate contractTemplate) throws BusinessException, ServiceManagerException;

	@ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
	public Object updateTemplate(ServiceParam param, ContractTemplateUpdate contractTemplateUpdateObj) throws BusinessException, ServiceManagerException;
	
	// Delete
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void delete(ServiceParam param, ContractTemplate contractTemplate) throws BusinessException, ServiceManagerException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AprAprPfContractAcrAddrModel> getContractTemplateProducerFilterData(UserContext userContext,AprAprPfContractAcrAddrModel model) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AprAprPfContractAcrAddrModel> getContractTemplateProducerAddFilterData(UserContext userContext,AprAprPfContractAcrAddrModel model) throws BusinessException, ServiceManagerException;
}
