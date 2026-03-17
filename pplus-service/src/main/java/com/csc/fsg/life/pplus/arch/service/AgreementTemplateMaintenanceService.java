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
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AddrModel;
import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_percentModel;
import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_schemaModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.TobtoModel;
import com.csc.fsg.life.pplus.arch.bo.TobwoModel;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplate;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplateUpdate;

/* Modifications: PP1402-58, T0202, T0199, ENH1290 */

@ServiceMetaData (functionalId="producer.template.agreementtemplateService")
public interface AgreementTemplateMaintenanceService extends Service {

	// Inquire
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquire(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public Object addTemplate(ServiceParam param, AgentCommissionTemplateUpdate agentCommissionTemplateUpdateObj) throws BusinessException, ServiceManagerException;

	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public Object updateTemplate(ServiceParam param, AgentCommissionTemplateUpdate agentCommissionTemplateUpdateObj) throws BusinessException, ServiceManagerException;

	// Delete
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void delete(ServiceParam param, AgentCommissionTemplate agentCommissionTemplate) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireAgentCommissionTemplate(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	// Inquire Contracts
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireContracts(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
		
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object findActiveAcr(ServiceParam param,InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireHierarchyIndex(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AddrModel> getList(ServiceParam param, AddrModel addrModel) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<TobtoModel> inquireTOBTO(TobtoModel tobto, UserContext userContext) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AcrModel> selectListFromACR(AcrModel acrMod, UserContext userContext) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<Flexible_compensation_schemaModel> inquireSchemaNames(Flexible_compensation_schemaModel model, ServiceParam param)	throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<Flexible_compensation_schemaModel> inquireMaxSchemaId(Flexible_compensation_schemaModel model, ServiceParam param) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void insertFlexible_compensation_schemas(Flexible_compensation_schemaModel model, ServiceParam param) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void insertLevelPercentage(Flexible_compensation_percentModel model, ServiceParam param)	throws BusinessException, DataAccessException;

	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<TobwoModel> inquireTOBWO(TobwoModel tobwo, UserContext userContext) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireAgent(ServiceParam buildServiceParam, InquiryRequest inquiryRequest) throws ServiceManagerException, BusinessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Flexible_compensation_schemaModel getSchemaNameBySchemaId(Flexible_compensation_schemaModel model,  ServiceParam param) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<TobwoModel> getSchemaGroupsFromTOBWO(TobwoModel tobwo, UserContext userContext) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AprAprPfContractAcrAddrModel> getAgreementTemplateProducerFilterData(UserContext userContext,
			AprAprPfContractAcrAddrModel model) throws BusinessException, DataAccessException;
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AprAprPfContractAcrAddrModel> getAgreementTemplateProducerFilterDataAddSearch(UserContext userContext,
			AprAprPfContractAcrAddrModel model) throws BusinessException, DataAccessException;
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AcrModel> selectAgentProfileAndIdFromACR(AcrModel model, UserContext context) throws BusinessException, DataAccessException;
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AcrModel> selectAgentProfileAndAgentIdFromACR(AcrModel acrModel, UserContext userContext)throws BusinessException, DataAccessException;
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AcrModel> selectEffDateFromACR(AcrModel acrModel, UserContext userContext)
			throws BusinessException, DataAccessException;
	
	public List<AprModel> getEffDateFromAPR(AprModel model, UserContext userContext)
			throws BusinessException, DataAccessException;
}
