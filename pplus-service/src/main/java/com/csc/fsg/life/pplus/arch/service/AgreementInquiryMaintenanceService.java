package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.Acrs1Model;
import com.csc.fsg.life.pplus.arch.bo.AddrModel;
import com.csc.fsg.life.pplus.arch.bo.AdvisorBillingAbility;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprpfModel;
import com.csc.fsg.life.pplus.arch.bo.ContractModel;
import com.csc.fsg.life.pplus.arch.bo.DistModel;
import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_percentModel;
import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_schemaModel;
import com.csc.fsg.life.pplus.arch.bo.HindexModel;
import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.OnlineMaintenanceHistoryModel;
import com.csc.fsg.life.pplus.arch.bo.RiaBillingGroupModel;
import com.csc.fsg.life.pplus.arch.bo.RiaBillingGroupPolicyModel;
import com.csc.fsg.life.pplus.arch.bo.Tob2oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob3oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob4oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob5oModel;
import com.csc.fsg.life.pplus.arch.bo.TobaoModel;
import com.csc.fsg.life.pplus.arch.bo.TobcoModel;
import com.csc.fsg.life.pplus.arch.bo.TobeoModel;
import com.csc.fsg.life.pplus.arch.bo.TobtoModel;
import com.csc.fsg.life.pplus.arch.bo.TobvrModel;
import com.csc.fsg.life.pplus.arch.bo.TobwoModel;
import com.csc.fsg.life.pplus.arch.bo.TobxoModel;
import com.csc.fsg.life.pplus.arch.bo.Toc2oModel;
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;

/* Modifications: ENH1146, PP1402-67, T0202, T0199, ENH1319, ENH1331, ENH1322 */

@ServiceMetaData(functionalId = "producer.maintenance.agreementsService")
public interface AgreementInquiryMaintenanceService extends Service {

	// Inquire
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquire(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void add(ServiceParam param, AgentCommission agentCommission) throws BusinessException, ServiceManagerException;

	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, AgentCommission agentCommission) throws BusinessException, ServiceManagerException;

	// Delete
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void delete(ServiceParam param, AgentCommission agentCommission) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireAgentCommission(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object findActiveAcr(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AcrHindexModel> inquireACRHINDEX(AcrHindexModel model, UserContext context) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<HindexModel> selectListFromHindex(HindexModel model, UserContext context) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AdvisorBillingAbility> inquireACRHINDEXForBillingActivity(AcrHindexModel model, UserContext context) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public AprModel inquireTemplateNameFromAPR(AprModel model, UserContext context) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireAgentCommissionOffice(ServiceParam param,InquiryRequest inquiryRequest)
		throws BusinessException, ServiceManagerException;
	
	// Inquire Contracts
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	 public Object inquireContracts(ServiceParam param, InquiryRequest inquiryRequest)
	    throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object uplineValidation(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AddrModel> getList(ServiceParam param, AddrModel addrModel) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	List<Flexible_compensation_schemaModel> inquireSchemaNames(Flexible_compensation_schemaModel model, ServiceParam param)	throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Flexible_compensation_schemaModel selectBySchemaIdFromFLEXIBLE_COMPENSATION_SCHEMA(
			Flexible_compensation_schemaModel model, UserContext context)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<Flexible_compensation_schemaModel> inquireMaxSchemaId(Flexible_compensation_schemaModel model, ServiceParam param) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void insertFlexible_compensation_schemas(Flexible_compensation_schemaModel model, ServiceParam param) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void insertLevelPercentage(Flexible_compensation_percentModel model, ServiceParam param)	throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<TobwoModel> inquireTOBWO(TobwoModel tobwo, UserContext userContext) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<TobwoModel> getSchemaGroupsFromTOBWO(TobwoModel tobwo, UserContext userContext) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Flexible_compensation_schemaModel getSchemaNameBySchemaId(Flexible_compensation_schemaModel model,  ServiceParam param) throws BusinessException, DataAccessException;
	
	/**
	 * Retrieve Agent Personal record
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * 
	 * @param inquiryRequest
	 *            Data container holding the key information used to identify
	 *            the fetched Agent Personal record.
	 * 
	 * @return The retrieved instance of AgentPersonal.
	 * 
	 * @exception BusinessException
	 * @exception ServiceManagerException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireAgent(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireHierarchyIndex(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<TobtoModel> inquireTOBTO(TobtoModel tobto, UserContext userContext) throws BusinessException, DataAccessException;

	
    // Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
    public void addIdChange(ServiceParam param, IdChange idChange)
    	throws BusinessException, ServiceManagerException;
	
	/**
	 * Fetches a APR record based upon Company Code and Agent ID
	 * 
	 * @param userContext
	 *            User session-specific run-time information
	 * @param model
	 *            Object containing query parameters
	 * @return AprModel APR record present in the database
	 * @throws DataAccessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public AcrModel selectByPrimaryKeyFromACR(AcrModel model, UserContext context) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public AcrModel selectByPrimaryKeyFromACRForUnique(AcrModel model, UserContext context) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireAgentCommissionTemplate(ServiceParam param,InquiryRequest inquiryRequest)
	throws BusinessException, ServiceManagerException;
	
	/**
	 * Fetches a list of CONTRACT records
	 * 
	 * @param userContext
	 *            User session-specific run-time information
	 * @param request
	 *            Object containing query parameters
	 * @return List containing CONTRACT records
	 * @throws DataAccessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<ContractModel> selectListFromCONTRACT(UserContext userContext, ContractModel request) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AcrModel> selectListFromACR(AcrModel acrmodel, UserContext userContext)	throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public ArrayList<AprModel> selectListFromAPR(ServiceParam param, AprModel aprModel) throws BusinessException, DataAccessException;
	
	//SPR 1678 TLH 12/20/2012
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public ArrayList<AprModel> selectAgentNameFromAPR(ServiceParam param, AprModel aprModel) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public ArrayList<AddrModel> selectListFromADDR(ServiceParam param, AddrModel addrModel) throws BusinessException, DataAccessException;
	
	/**
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for Plan Codes inquiry.
	 * 
	 * @return A list of plan codes matching key data supplied in
	 *         <em>model,</em> and retrieved from <em>TOB2O</em>.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<String> getPlanCodes(ServiceParam param, Tob2oModel model)
		throws BusinessException;
	
	/**
	 * Retrieve from table TOB2O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<Tob2oModel> lookupOb2Rules(ServiceParam param, Tob2oModel model)
		throws BusinessException;

	/**
	 * Retrieve from table TOB3O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<Tob3oModel> lookupOb3Rules(ServiceParam param, Tob3oModel model)
		throws BusinessException;
	
	/**
	 * Retrieve from table TOB4O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<Tob4oModel> lookupOb4Rules(ServiceParam param, Tob4oModel model)
		throws BusinessException;

	/**
	 * Retrieve from table TOB5O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<Tob5oModel> lookupOb5Rules(ServiceParam param, Tob5oModel model)
		throws BusinessException;
	
	/**
	 * Retrieve from table TOBAO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<TobaoModel> lookupObaRules(ServiceParam param, TobaoModel model)
		throws BusinessException;

	/**
	 * Retrieve from table TOBCO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<TobcoModel> lookupObcRules(ServiceParam param, TobcoModel model)
		throws BusinessException;

	/**
	 * Retrieve from table TOBEO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<TobeoModel> lookupObeRules(ServiceParam param, TobeoModel model)
		throws BusinessException;

	/**
	 * Retrieve from table TOBVR business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<TobvrModel> lookupObvRules(ServiceParam param, TobvrModel model)
		throws BusinessException;
	
	/**
	 * Retrieve from table TOBXO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<TobxoModel> lookupObxRules(ServiceParam param, TobxoModel model)
		throws BusinessException;
	
	
	/**
	 * Retrieve from table TOC2O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<Toc2oModel> lookupOc2Rules(ServiceParam param, Toc2oModel model)
		throws BusinessException;
	
	
	/**
	 * Retrieve from table ACRS1 Commission Rate Overrides matching the key data
	 * in <em>model</em>.<br>
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the rate overrides lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<Acrs1Model> lookupCommissionRateOverrides(ServiceParam param, Acrs1Model model)
		throws BusinessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
    public List<DistModel> selectDistIDFromDIST(UserContext context, DistModel distModel)
	throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AprpfModel> inquirePaymentMethodFromAPRPF(AprpfModel model, UserContext context) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<RiaBillingGroupModel> getACRBillingGroups(RiaBillingGroupModel model, UserContext context) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<RiaBillingGroupPolicyModel> getACRPolicies(RiaBillingGroupModel model, UserContext context) throws BusinessException, DataAccessException;
	
	public Long getMaxGroupNumFromRiaBillingGroupByCompanyCode(UserContext context, RiaBillingGroupModel model) throws BusinessException, DataAccessException;
	
	public void addRiaBillingGroupRecord(UserContext context, RiaBillingGroupModel model) throws BusinessException, DataAccessException;
	
	public void updateRiaBillingGroupRecordByCompCodeGroupNum(UserContext context, RiaBillingGroupModel model) throws BusinessException, DataAccessException;
	
	public void deleteRiaBillingGroupRecordByCompCodeGroupNum(UserContext context, RiaBillingGroupModel model) throws BusinessException, DataAccessException;
	
	public void addRiaBillingGroupPolicyRecords(UserContext context, List<RiaBillingGroupPolicyModel> list) throws BusinessException, DataAccessException;
	
	public void deleteRiaBillingGroupPolicyRecordsByCompCodeGroupNum(UserContext context, RiaBillingGroupPolicyModel model) throws BusinessException, DataAccessException;
	
	public void deleteRiaBillingGroupPolicyRecordsByCompCodeGroupNumPolicyNum(UserContext context, List<RiaBillingGroupPolicyModel> policyList) throws BusinessException, DataAccessException;

	public void addOnlineMaintenanceHistoryRecords(UserContext context, List<OnlineMaintenanceHistoryModel> list) throws BusinessException, DataAccessException;
	
	/*
	 * public void
	 * deleteOnlineMaintenanceHistoryPolicyRecordsByCompCodeGroupNum(UserContext
	 * context, OnlineMaintenanceHistoryModel model) throws BusinessException,
	 * DataAccessException;
	 * 
	 * public void
	 * deleteOnlineMaintenanceHistoryPolicyRecordsByCompCodePolicyNum(UserContext
	 * context, List<OnlineMaintenanceHistoryModel> policyList) throws
	 * BusinessException, DataAccessException;
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<OnlineMaintenanceHistoryModel> getPoliciesListFromOnlineHistory(OnlineMaintenanceHistoryModel model, UserContext context) throws BusinessException, DataAccessException;
	
	public List<RiaBillingGroupPolicyModel> getPoliciesListFromRiaBillingPolicy(RiaBillingGroupPolicyModel model, UserContext context) throws BusinessException, DataAccessException;
	
	public List<RiaBillingGroupPolicyModel> getPoliciesList(UserContext context) throws BusinessException, DataAccessException;
}
