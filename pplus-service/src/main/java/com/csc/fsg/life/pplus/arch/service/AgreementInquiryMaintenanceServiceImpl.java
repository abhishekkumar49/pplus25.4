package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
import java.util.List;

import org.apache.ibatis.session.ExecutorType;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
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
import com.csc.fsg.life.pplus.arch.dao.AcrDAO;
import com.csc.fsg.life.pplus.arch.dao.AcrDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AcrHindexDAO;
import com.csc.fsg.life.pplus.arch.dao.AcrHindexDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AddrDAO;
import com.csc.fsg.life.pplus.arch.dao.AddrDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AprDAO;
import com.csc.fsg.life.pplus.arch.dao.AprDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AprpfDAO;
import com.csc.fsg.life.pplus.arch.dao.AprpfDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Flexible_compensation_percentDAO;
import com.csc.fsg.life.pplus.arch.dao.Flexible_compensation_percentDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Flexible_compensation_schemaDAO;
import com.csc.fsg.life.pplus.arch.dao.Flexible_compensation_schemaDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.HindexDAO;
import com.csc.fsg.life.pplus.arch.dao.HindexDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.OnlineMaintenanceHistoryDao;
import com.csc.fsg.life.pplus.arch.dao.OnlineMaintenanceHistoryDaoImpl;
import com.csc.fsg.life.pplus.arch.dao.RiaBillingGroupDAO;
import com.csc.fsg.life.pplus.arch.dao.RiaBillingGroupDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.RiaBillingGroupPolicyDAO;
import com.csc.fsg.life.pplus.arch.dao.RiaBillingGroupPolicyDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobtoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobtoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobwoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobwoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Toc2oDAO;
import com.csc.fsg.life.pplus.arch.dao.Toc2oDAOImpl;
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;

/* Modifications: ENH1146, PP1402-67, T0202, T0199, ENH1319, ENH1331, ENH1322 */

@Service("agreementInquiryMaintenanceService")
public class AgreementInquiryMaintenanceServiceImpl extends
		MasterProducerService implements AgreementInquiryMaintenanceService {

	public AgreementInquiryMaintenanceServiceImpl() {
		eventId = "E0029";
	}
    
    // Inquire
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0036", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AgreementInquiryMaintenanceService.inquire");
        smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            throw new BusinessServiceException("No record found");
        
        // return the first return object
    	return returnObjects.get(0);
    }
    
    // Inquire
    public Object inquireAgentCommission(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AgreementInquiryMaintenanceService.inquire");
        smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            throw new BusinessServiceException("No record found");
        
        // return the first return object
    	return returnObjects.get(0);
    }

    // Add
    public void add(ServiceParam param, AgentCommission agentCommission)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("AgreementInquiryMaintenanceService.add");
        smi.addInputObject(agentCommission);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Update
    public void update(ServiceParam param, AgentCommission agentCommission)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("AgreementInquiryMaintenanceService.update");
        smi.addInputObject(agentCommission);

		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    // Delete
    public void delete(ServiceParam param, AgentCommission agentCommission)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("AgreementInquiryMaintenanceService.delete");
        smi.addInputObject(agentCommission);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
    public Object findActiveAcr(ServiceParam param, InquiryRequest inquiryRequest)
	throws BusinessException, ServiceManagerException
	{
		// build service manager input
	  	
	    ServiceManagerInput smi = new ServiceManagerInput(param, "E0186", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AgreementInquiryMaintenanceService.findActiveAcr");
	    smi.addInputObject(inquiryRequest);
	
		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);
		
		// verify that we have a result
	    List returnObjects = result.getReturnObjects();
	    if (returnObjects == null || returnObjects.size() == 0)
	        throw new BusinessServiceException("No record found");
	    
	    // return the first return object
		return returnObjects.get(0);
	}
    
    //inquire 
    public List<AcrHindexModel> inquireACRHINDEX(AcrHindexModel model, UserContext context)
	throws DataAccessException
	{
    	List<AcrHindexModel> result = null;

		AcrHindexDAO acrHindexDao = getAcrHindexDAO(context);
		result = acrHindexDao.selectListFromAcrHindex(model);
	

		if (result == null)
			result = new ArrayList<AcrHindexModel>();

		return result;
	}
    
  //inquire 
    public List<HindexModel> selectListFromHindex(HindexModel model, UserContext context)
	throws DataAccessException
	{
    	List<HindexModel> result = null;

		HindexDAO hindexDao = new HindexDAOImpl(context);
		result = hindexDao.selectListFromHINDEX(model);
	

		if (result == null)
			result = new ArrayList<HindexModel>();

		return result;
	}
    
  //inquire 
    public List<AdvisorBillingAbility> inquireACRHINDEXForBillingActivity(AcrHindexModel model, UserContext context)
	throws DataAccessException
	{
    	List<AdvisorBillingAbility> result = null;

		AcrHindexDAO acrHindexDao = getAcrHindexDAO(context);
		result = acrHindexDao.selectListFromAcrHindexForBillingActivity(model);
	

		if (result == null)
			result = new ArrayList<AdvisorBillingAbility>();

		return result;
	}
    
    public AprModel inquireTemplateNameFromAPR(AprModel model, UserContext context)
	throws DataAccessException
	{
    	AprModel result = null;

		AprDAO aprDao = getAprDAO(context);
		result = aprDao.selectTemplateNameFromAPR(model);

		return result;
    }
    
    private AprDAO getAprDAO(UserContext context) {
		return (new AprDAOImpl(context));
	}
    private AcrHindexDAO getAcrHindexDAO(UserContext context) {
		return (new AcrHindexDAOImpl(context));
	}

    public AcrModel selectByPrimaryKeyFromACR(AcrModel model, UserContext context)
    		throws DataAccessException
    		{
    	AcrModel result = null;

    			AcrDAO acrDao = getAcrDAO(context);
    			result = acrDao.selectByPrimaryKey(model);

    			return result;
    	    }
    	    
    	    private AcrDAO getAcrDAO(UserContext context) {
    			return (new AcrDAOImpl(context));
    		}
    	    
    	    public AcrModel selectByPrimaryKeyFromACRForUnique(AcrModel model, UserContext context)
    	    		throws DataAccessException
    	    		{
    	    	AcrModel result = null;

    	    			AcrDAO acrDao = getAcrDAO(context);
    	    			result = acrDao.selectByPrimaryKeyForUnique(model);

    	    			return result;
    	    	    }
    	    	    
    	    	    
    @ServiceMetaData (eventType="INQUIRY")
	public Object uplineValidation(ServiceParam param, InquiryRequest inquiryRequest)
	throws BusinessException, ServiceManagerException
	{
// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0270", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AgreementInquiryMaintenanceService.uplineValidation");
        smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            throw new BusinessServiceException("No record found");
        
        // return the first return object
    	return returnObjects.get(0);
    }
    
   /**
    * Inquiry
    * @return list of Address
    */
	public List<AddrModel> getList(ServiceParam param, AddrModel addrModel)
			throws DataAccessException {
    	AddrDAO	addrDAO = new AddrDAOImpl(param.getUserContext());
		return (ArrayList<AddrModel>) addrDAO.selectListFromADDR(addrModel);
	}

	@Override
	public Object inquireAgent(ServiceParam param, InquiryRequest inquiryRequest)
			throws ServiceManagerException, BusinessException {
		// build service manager input

		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this,
				ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AgreementInquiryMaintenanceService.inquire");
		smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
		ServiceManagerResult result = invoke(param, smi);

		// verify that we have a result
		List returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// return the first return object
		return returnObjects.get(0);

	}

	@Override
	public List<TobtoModel> inquireTOBTO(TobtoModel tobto,
			UserContext userContext) throws DataAccessException {
		List<TobtoModel> result = null;

		TobtoDAO tobtoDAO = new TobtoDAOImpl(userContext);
		result = tobtoDAO.selectListFromTOBTO(tobto);

		if (result == null)
			result = new ArrayList<TobtoModel>();
		return result;
	}

	@Override
	public List<TobwoModel> inquireTOBWO(TobwoModel tobwo,
			UserContext userContext) throws DataAccessException {
		List<TobwoModel> result = null;

		TobwoDAO tobwoDAO = new TobwoDAOImpl(userContext);
		result = tobwoDAO.selectListFromTOBWO(tobwo);
		if (result == null)
			result = new ArrayList<TobwoModel>();

		return result;
	}

	@Override
	public List<AcrModel> selectListFromACR(AcrModel acrMod,
			UserContext userContext) throws DataAccessException {
		return getAcrDao(userContext).selectListFromACR(acrMod);
	}

	private AcrDAO getAcrDao(UserContext userContext) {
		return (new AcrDAOImpl(userContext));
	}

	@Override
	public List<Flexible_compensation_schemaModel> inquireSchemaNames(Flexible_compensation_schemaModel model, ServiceParam param)
			throws DataAccessException {
		List<Flexible_compensation_schemaModel> resultList = getFlexible_compensation_schemaDAO(param.getUserContext()).selectListFromFLEXIBLE_COMPENSATION_SCHEMA(model);
		if (resultList != null)
			return resultList;
		else
			return new ArrayList<Flexible_compensation_schemaModel>();
	}
	
	@Override
	public Flexible_compensation_schemaModel selectBySchemaIdFromFLEXIBLE_COMPENSATION_SCHEMA(Flexible_compensation_schemaModel model, UserContext userContext)
			throws DataAccessException {
		return getFlexible_compensation_schemaDAO(userContext).selectByPrimaryKey(model);
	}

	private Flexible_compensation_schemaDAO getFlexible_compensation_schemaDAO(UserContext userContext) {
		return (new Flexible_compensation_schemaDAOImpl(userContext));
	}

	@Override
	public List<Flexible_compensation_schemaModel> inquireMaxSchemaId(Flexible_compensation_schemaModel model, ServiceParam param)
			throws DataAccessException {
		return getFlexible_compensation_schemaDAO(param.getUserContext())
				.selectMaxSchemaIdFromFLEXIBLE_COMPENSATION_SCHEMA(model);
	}

	@Override
	public void insertFlexible_compensation_schemas(Flexible_compensation_schemaModel model, ServiceParam param)
			throws DataAccessException {
		getFlexible_compensation_schemaDAO(param.getUserContext()).insert(model);
	}

	@Override
	public void insertLevelPercentage(Flexible_compensation_percentModel model, ServiceParam param)
			throws DataAccessException {
		getFlexible_compensation_percentDao(param.getUserContext()).insert(model);
	}
	
	
	private Flexible_compensation_percentDAO getFlexible_compensation_percentDao(
			UserContext userContext) {
		return (new Flexible_compensation_percentDAOImpl(userContext));
	}

	@Override
	public List<TobwoModel> getSchemaGroupsFromTOBWO(TobwoModel tobwo, UserContext userContext) throws DataAccessException {
		TobwoDAO tobwoDAO = new TobwoDAOImpl(userContext);
		return tobwoDAO.selectSchemaGroups(tobwo);

	}

	@Override
	public Flexible_compensation_schemaModel getSchemaNameBySchemaId(Flexible_compensation_schemaModel model, ServiceParam param)
			throws DataAccessException {
		return masterGetSchemaNameBySchemaId(model, param);
	}

	@Override
    public Object inquireAgentCommissionOffice(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "JP006", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AgreementInquiryMaintenanceService.inquire");
        smi.addInputObject(inquiryRequest);

		// invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            throw new BusinessServiceException("No record found");
        
        // return the first return object
    	return returnObjects.get(0);
    }

	@Override
	public Object inquireContracts(ServiceParam param,
			InquiryRequest inquiryRequest) throws BusinessException,
			ServiceManagerException {
		return this.masterInquireContracts(param, inquiryRequest);
	}

	@Override
	public Object inquireHierarchyIndex(ServiceParam param,
			InquiryRequest inquiryRequest) throws BusinessException,
			ServiceManagerException {
		return this.masterInquireHierarchyIndex(param, inquiryRequest);
	}

	@Override
	public void addIdChange(ServiceParam param, IdChange idChange)
			throws BusinessException, ServiceManagerException {
		this.masterAddIdChange(param, idChange);
	}

	@Override
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model,
			UserContext context) throws DataAccessException {
		return this.masterInquireAPRByCompanyCodeAgentId(model, context);
	}

	@Override
	public Object inquireAgentCommissionTemplate(ServiceParam param,
			InquiryRequest inquiryRequest) throws BusinessException,
			ServiceManagerException {
		return this.masterInquireAgentCommissionTemplate(param, inquiryRequest);
	}

	@Override
	public List<ContractModel> selectListFromCONTRACT(UserContext userContext,
			ContractModel request) throws DataAccessException {
		return this.masterSelectListFromCONTRACT(userContext, request);
	}

	@Override
	public ArrayList<AprModel> selectListFromAPR(ServiceParam param,
			AprModel aprModel) throws DataAccessException {
		return this.masterSelectListFromAPR(param, aprModel);
	}

	@Override
	public ArrayList<AprModel> selectAgentNameFromAPR(ServiceParam param,
			AprModel aprModel) throws DataAccessException {
		return this.masterSelectListFromAPR(param, aprModel);
	}

	@Override
	public ArrayList<AddrModel> selectListFromADDR(ServiceParam param,
			AddrModel addrModel) throws DataAccessException {
		return this.masterSelectListFromADDR(param, addrModel);
	}
	
	@Override
	public List<String> getPlanCodes(ServiceParam param, Tob2oModel model)
			throws BusinessException {
		return this.masterGetPlanCodes(param, model);
	}

	@Override
	public List<Tob2oModel> lookupOb2Rules(ServiceParam param, Tob2oModel model)
			throws BusinessException {
		return this.masterLookupOb2Rules(param, model);
	}

	@Override
	public List<Tob3oModel> lookupOb3Rules(ServiceParam param, Tob3oModel model)
			throws BusinessException {
		return this.masterLookupOb3Rules(param, model);	}

	@Override
	public List<Tob4oModel> lookupOb4Rules(ServiceParam param, Tob4oModel model)
			throws BusinessException {
		return this.masterLookupOb4Rules(param, model);	}

	@Override
	public List<Tob5oModel> lookupOb5Rules(ServiceParam param, Tob5oModel model)
			throws BusinessException {
		return this.masterLookupOb5Rules(param, model);	}

	@Override
	public List<TobaoModel> lookupObaRules(ServiceParam param, TobaoModel model)
			throws BusinessException {
		return this.masterLookupObaRules(param, model);	}

	@Override
	public List<TobcoModel> lookupObcRules(ServiceParam param, TobcoModel model)
			throws BusinessException {
		return this.masterLookupObcRules(param, model);	}

	@Override
	public List<TobeoModel> lookupObeRules(ServiceParam param, TobeoModel model)
			throws BusinessException {
		return this.masterLookupObeRules(param, model);	}

	@Override
	public List<TobvrModel> lookupObvRules(ServiceParam param, TobvrModel model)
			throws BusinessException {
		return this.masterLookupObvRules(param, model);	}
	
	@Override
	public List<TobxoModel> lookupObxRules(ServiceParam param, TobxoModel model)
			throws BusinessException {
		return this.masterLookupObxRules(param, model);	
	}
	

	@Override
	public List<Toc2oModel> lookupOc2Rules(ServiceParam param, Toc2oModel model) throws BusinessException {
		Toc2oDAO dao = new Toc2oDAOImpl(param.getUserContext());
		List<Toc2oModel> rules = null;

		try {
			rules = dao.selectWildCardListFromTOC2O(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
		return rules;

	}

	@Override
	public List<Acrs1Model> lookupCommissionRateOverrides(ServiceParam param,
			Acrs1Model model) throws BusinessException {
		return this.masterLookupCommissionRateOverrides(param, model);
	}

	@Override
	public List<DistModel> selectDistIDFromDIST(UserContext context,
			DistModel distModel) throws DataAccessException {
		return this.masterSelectDistIDFromDIST(context, distModel);
	}
	
	@Override
	public List<AprpfModel> inquirePaymentMethodFromAPRPF(AprpfModel model, UserContext context)
			throws BusinessException {
		AprpfDAO dao = new AprpfDAOImpl(context);
		List<AprpfModel> result = null;

		try {
			result = dao.selectListFromAPRPF(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return result;

	}
	
	@Override
	public List<RiaBillingGroupModel> getACRBillingGroups(RiaBillingGroupModel model, UserContext context)
			throws BusinessException {
		RiaBillingGroupDAO dao = new RiaBillingGroupDAOImpl(context);
		List<RiaBillingGroupModel> result = null;

		try {
			result = dao.selectListFromRiaBillingGroupByCompanyCodeAndACR(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return result;
	}
	
	@Override
	public List<RiaBillingGroupPolicyModel> getACRPolicies(RiaBillingGroupModel model, UserContext context)
			throws BusinessException {
		RiaBillingGroupPolicyDAO dao = new RiaBillingGroupPolicyDAOImpl(context);
		List<RiaBillingGroupPolicyModel> result = null;

		try {
			result = dao.selectPolicyByCompanyCodeACR(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return result;
	}
	
	@Override
	public Long getMaxGroupNumFromRiaBillingGroupByCompanyCode(UserContext context, RiaBillingGroupModel model) throws DataAccessException {
		RiaBillingGroupDAO dao = new RiaBillingGroupDAOImpl(context);
		return dao.selectMaxGroupNumFromRiaBillingGroupByCompanyCode(model);
	}
	
	@Override
	public void addRiaBillingGroupRecord(UserContext context, RiaBillingGroupModel model) throws DataAccessException {
		RiaBillingGroupDAO dao = new RiaBillingGroupDAOImpl(context);
		dao.insertRiaBillingGroupRecord(model);
	}
	
	@Override
	public void updateRiaBillingGroupRecordByCompCodeGroupNum(UserContext context, RiaBillingGroupModel model)
			throws BusinessException, DataAccessException {
		RiaBillingGroupDAO dao = new RiaBillingGroupDAOImpl(context);
		dao.updateRiaBillingGroupRecordByCompCodeGroupNum(model);
	}

	@Override
	public void deleteRiaBillingGroupRecordByCompCodeGroupNum(UserContext context, RiaBillingGroupModel model)
			throws BusinessException, DataAccessException {
		RiaBillingGroupDAO dao = new RiaBillingGroupDAOImpl(context);
		dao.deleteRiaBillingGroupRecordByCompCodeGroupNum(model);
	}
	
	@Override
	public void addRiaBillingGroupPolicyRecords(UserContext context, List<RiaBillingGroupPolicyModel> list) throws DataAccessException {
		if (list != null && list.size() == 1) {
			RiaBillingGroupPolicyDAO dao = new RiaBillingGroupPolicyDAOImpl(context);
			dao.insertRiaBillingGroupPolicyRecord(list.get(0));
		} else if (list != null && list.size() > 1) {
			RiaBillingGroupPolicyDAO batchDao = new RiaBillingGroupPolicyDAOImpl(context, ExecutorType.BATCH);
			batchDao.insertRiaBillingGroupPolicyRecords(list);
		}
		
	}
	
	@Override
	public void deleteRiaBillingGroupPolicyRecordsByCompCodeGroupNum(UserContext context, RiaBillingGroupPolicyModel model) throws DataAccessException {
		RiaBillingGroupPolicyDAO dao = new RiaBillingGroupPolicyDAOImpl(context);
		dao.deleteFromRiaBillingGroupPolicyByCompCodeGroupNum(model);
	}
	
	@Override
	public void deleteRiaBillingGroupPolicyRecordsByCompCodeGroupNumPolicyNum(UserContext context, List<RiaBillingGroupPolicyModel> policyList) throws DataAccessException {
		if (policyList != null && policyList.size() == 1) {
			RiaBillingGroupPolicyDAO dao = new RiaBillingGroupPolicyDAOImpl(context);
			dao.deleteFromRiaBillingGroupPolicyByCompCodeGroupNumPolicyNum(policyList.get(0));
		} else if (policyList != null && policyList.size() > 1) {
			RiaBillingGroupPolicyDAO batchDao = new RiaBillingGroupPolicyDAOImpl(context, ExecutorType.BATCH);
			batchDao.deleteRecordsFromRiaBillingGroupPolicyByCompCodeGroupNumPolicyNum(policyList);
		}
	}
	
	@Override
	public void addOnlineMaintenanceHistoryRecords(UserContext context, List<OnlineMaintenanceHistoryModel> list) throws DataAccessException {
		if (list != null && list.size() == 1) {
			OnlineMaintenanceHistoryDao dao = new OnlineMaintenanceHistoryDaoImpl(context);
			dao.insertOnlineMaintenanceHistoryRecord(list.get(0));
		} else if (list != null && list.size() > 1) {
			OnlineMaintenanceHistoryDao batchDao = new OnlineMaintenanceHistoryDaoImpl(context, ExecutorType.BATCH);
			batchDao.insertOnlineMaintenanceHistoryRecords(list);
		}
		
	}
	
	/*
	 * @Override public void
	 * deleteOnlineMaintenanceHistoryPolicyRecordsByCompCodeGroupNum(UserContext
	 * context, OnlineMaintenanceHistoryModel model) throws DataAccessException {
	 * OnlineMaintenanceHistoryDao dao = new
	 * OnlineMaintenanceHistoryDaoImpl(context);
	 * dao.deleteFromOnlineMaintenancehistoryPolicyByCompCodeGroupNum(model); }
	 * 
	 * @Override public void
	 * deleteOnlineMaintenanceHistoryPolicyRecordsByCompCodePolicyNum(UserContext
	 * context, List<OnlineMaintenanceHistoryModel> policyList) throws
	 * DataAccessException { if (policyList != null && policyList.size() == 1) {
	 * OnlineMaintenanceHistoryDao dao = new
	 * OnlineMaintenanceHistoryDaoImpl(context);
	 * dao.deleteFromOnlineMaintenancehistoryPolicyByCompCodeGroupNum(policyList.get
	 * (0)); } else if (policyList != null && policyList.size() > 1) {
	 * OnlineMaintenanceHistoryDao batchDao = new
	 * OnlineMaintenanceHistoryDaoImpl(context, ExecutorType.BATCH);
	 * batchDao.deleteRecordsFromOnlineMaintenanceHistoryPolicyByCompCodePolicyNum(
	 * policyList); } }
	 */

	@Override
	public List<OnlineMaintenanceHistoryModel> getPoliciesListFromOnlineHistory(OnlineMaintenanceHistoryModel model,
			UserContext context) throws BusinessException, DataAccessException {
		OnlineMaintenanceHistoryDao dao = new OnlineMaintenanceHistoryDaoImpl(context);
		List<OnlineMaintenanceHistoryModel> result = null;

		try {
			result = dao.selectPoliciesFromOnlineHistory(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return result;
	}

	@Override
	public List<RiaBillingGroupPolicyModel> getPoliciesListFromRiaBillingPolicy(RiaBillingGroupPolicyModel model,
			UserContext context) throws BusinessException, DataAccessException {
		RiaBillingGroupPolicyDAO dao = new RiaBillingGroupPolicyDAOImpl(context);
		List<RiaBillingGroupPolicyModel> result = null;

		try {
			result = dao.selectPolicyByCompanyCodeGroupNum(model);
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return result;
	}

	@Override
	public List<RiaBillingGroupPolicyModel> getPoliciesList(UserContext context) throws BusinessException, DataAccessException {
		RiaBillingGroupPolicyDAO dao = new RiaBillingGroupPolicyDAOImpl(context);
		List<RiaBillingGroupPolicyModel> result = null;

		try {
			result = dao.selectAllPolicies();
		} catch (DataAccessException e) {
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return result;
	}
	
}
