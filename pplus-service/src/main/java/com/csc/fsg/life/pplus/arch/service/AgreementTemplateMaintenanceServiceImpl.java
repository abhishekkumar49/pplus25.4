package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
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
import com.csc.fsg.life.pplus.arch.dao.AcrDAO;
import com.csc.fsg.life.pplus.arch.dao.AcrDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AddrDAO;
import com.csc.fsg.life.pplus.arch.dao.AddrDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AprAprPfContractAcrAddrDAO;
import com.csc.fsg.life.pplus.arch.dao.AprAprPfContractAcrAddrDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AprDAO;
import com.csc.fsg.life.pplus.arch.dao.AprDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Flexible_compensation_percentDAO;
import com.csc.fsg.life.pplus.arch.dao.Flexible_compensation_percentDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Flexible_compensation_schemaDAO;
import com.csc.fsg.life.pplus.arch.dao.Flexible_compensation_schemaDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobtoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobtoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobwoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobwoDAOImpl;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplate;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplateUpdate;

/* Modifications: PP1402-58, T0202, T0199, ENH1290 */

@Service("agreementTemplateMaintenanceService")
public class AgreementTemplateMaintenanceServiceImpl extends MasterProducerService
implements AgreementTemplateMaintenanceService
{

	public AgreementTemplateMaintenanceServiceImpl() {
		eventId = "E0244";
	}
    
    // Inquire
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, "E0245", this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AgreementTemplateMaintenanceService.inquire");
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
    public Object addTemplate(ServiceParam param, AgentCommissionTemplateUpdate agentCommissionTemplateUpdateObj)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("AgreementTemplateMaintenanceService.add");
        smi.addInputObject(agentCommissionTemplateUpdateObj);

		// invoke the event using Service Manager
        ServiceManagerResult result = invoke(param, smi);
		if (result == null || result.getReturnObjects() == null || result.getReturnObjects().size() == 0)
			return null;

		// return the first return object
		return result.getReturnObjects().get(0);
    }
    
    // Update
    public Object updateTemplate(ServiceParam param, AgentCommissionTemplateUpdate agentCommissionTemplateUpdateObj)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
       	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("AgreementTemplateMaintenanceService.update");
        smi.addInputObject(agentCommissionTemplateUpdateObj);

		// invoke the event using Service Manager
        ServiceManagerResult result = invoke(param, smi);
		if (result == null || result.getReturnObjects() == null || result.getReturnObjects().size() == 0)
			return null;

		// return the first return object
		return result.getReturnObjects().get(0);
    }
    
    // Delete
    public void delete(ServiceParam param, AgentCommissionTemplate agentCommissionTemplate)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
   		
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_DELETE);
		smi.setEventName("AgreementTemplateMaintenanceService.delete");
        smi.addInputObject(agentCommissionTemplate);
		
		// invoke the event using Service Manager
    	invoke(param, smi);
    }
    
 // Inquire
    public Object inquireAgentCommissionTemplate(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException
    {
    	// build service manager input
      	
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AgreementTemplateMaintenanceService.inquire");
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
	public Object inquireContracts(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		return this.masterInquireContractsTemplate(param, inquiryRequest);
	}

	@Override
	public Object findActiveAcr(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		return this.masterFindActiveAcr(param, inquiryRequest);
	}

	@Override
	public Object inquireHierarchyIndex(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		return this.masterInquireHierarchyIndex(param, inquiryRequest);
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
	public Flexible_compensation_schemaModel getSchemaNameBySchemaId(Flexible_compensation_schemaModel model, ServiceParam param)
			throws DataAccessException {
		return masterGetSchemaNameBySchemaId(model, param);
	}
	
	@Override
	public Object inquireAgent(ServiceParam param, InquiryRequest inquiryRequest)
			throws ServiceManagerException, BusinessException {
		// build service manager input

		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this,
				ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AgreementTemplateMaintenanceService.inquire");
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
	public List<AcrModel> selectListFromACR(AcrModel acrMod,
			UserContext userContext) throws DataAccessException {
		return getAcrDao(userContext).selectListFromACR(acrMod);
	}

	private AcrDAO getAcrDao(UserContext userContext) {
		return (new AcrDAOImpl(userContext));
	}
	
	private Flexible_compensation_schemaDAO getFlexible_compensation_schemaDAO(UserContext userContext) {
		return (new Flexible_compensation_schemaDAOImpl(userContext));
	}
	
	@Override
	public List<TobwoModel> getSchemaGroupsFromTOBWO(TobwoModel tobwo, UserContext userContext) throws DataAccessException {
		TobwoDAO tobwoDAO = new TobwoDAOImpl(userContext);
		return tobwoDAO.selectSchemaGroups(tobwo);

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
	public List<AprAprPfContractAcrAddrModel> getAgreementTemplateProducerFilterData(UserContext userContext,
			AprAprPfContractAcrAddrModel model)throws BusinessException, DataAccessException {
		List<AprAprPfContractAcrAddrModel> result = null;
		AprAprPfContractAcrAddrDAO aprAprPfContractAcrDAO = new AprAprPfContractAcrAddrDAOImpl(userContext);
		result=aprAprPfContractAcrDAO.selectListFromAprAprPfAcrAddrContract(model);
		if (result == null)
			result = new ArrayList<AprAprPfContractAcrAddrModel>();

		return result;
	}
	@Override
	public List<AprAprPfContractAcrAddrModel> getAgreementTemplateProducerFilterDataAddSearch(UserContext userContext,
			AprAprPfContractAcrAddrModel model)throws BusinessException, DataAccessException {
		List<AprAprPfContractAcrAddrModel> result = null;
		AprAprPfContractAcrAddrDAO aprAprPfContractAcrDAO = new AprAprPfContractAcrAddrDAOImpl(userContext);
		result=aprAprPfContractAcrDAO.selectListFromAprAprPfAcrAddrContractAddSearch(model);
		if (result == null)
			result = new ArrayList<AprAprPfContractAcrAddrModel>();

		return result;
	}

	@Override
	public List<AcrModel> selectAgentProfileAndIdFromACR(AcrModel model, UserContext context)
			throws BusinessException, DataAccessException {
		List<AcrModel> result = null;
		AcrDAO acrDao = new AcrDAOImpl(context);
		result  = acrDao.selectAgentProfileAndIdFromACR(model);
		if (result == null)
			result = new ArrayList<AcrModel>();
		return result;
	}

	@Override
	public List<AcrModel> selectAgentProfileAndAgentIdFromACR(AcrModel acrModel, UserContext userContext)
			throws BusinessException, DataAccessException {
		List<AcrModel> result = null;
		AcrDAO acrDao = new AcrDAOImpl(userContext);
		result  = acrDao.selectAgentProfileAndAgentIdFromACR(acrModel);
		if (result == null)
			result = new ArrayList<AcrModel>();
		return result;
	}
	@Override
	public List<AcrModel> selectEffDateFromACR(AcrModel acrModel, UserContext userContext)
			throws BusinessException, DataAccessException {
		List<AcrModel> result = null;
		AcrDAO acrDao = new AcrDAOImpl(userContext);
		result  = acrDao.selectEffDateFromACR(acrModel);
		if (result == null)
			result = new ArrayList<AcrModel>();
		return result;
	}
	
	public List<AprModel> getEffDateFromAPR(AprModel model, UserContext userContext)
			throws BusinessException, DataAccessException {
		List<AprModel> result = null;
		AprDAO aprDao = new AprDAOImpl(userContext);
		result  = aprDao.selectEffDateFromAPR(model);
		if (result == null)
			result = new ArrayList<AprModel>();
		return result;
	}
}
