package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AcrModelImpl;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.AgencyImpl;
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.AgencyModelImpl;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.bo.MprModelImpl;
import com.csc.fsg.life.pplus.arch.bo.PifModel;
import com.csc.fsg.life.pplus.arch.bo.PifModelImpl;
import com.csc.fsg.life.pplus.arch.bo.PolhistModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.dao.AcrDAO;
import com.csc.fsg.life.pplus.arch.dao.AcrDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AgencyDAO;
import com.csc.fsg.life.pplus.arch.dao.AgencyDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.MprDAO;
import com.csc.fsg.life.pplus.arch.dao.MprDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.PifDAO;
import com.csc.fsg.life.pplus.arch.dao.PifDAOImpl;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;

/* Modifications: T0202, PPLUS-2701 */

@Service("classicSearchService")
public class ClassicSearchServiceImpl extends MasterSearchService implements
		ClassicSearchService {

	public ClassicSearchServiceImpl() {
	}
	
	public Object findPolicy (ServiceParam param , InquiryRequest inquiryRequest)
		throws BusinessException, ServiceManagerException
	{
		return this.masterFindPolicy(param, inquiryRequest);
	}	
	
	public String findTaxIdforNPN (ServiceParam param , String npnId)throws DataAccessException
	{
		UserContext context = param.getUserContext();
		
		MprModel mprModel = new MprModelImpl();
		mprModel.setNationalProdNo(npnId);
	
		List<MprModel> MprDataList = inquireMPR(mprModel, context);
		
		if(!MprDataList.isEmpty())
			mprModel = (MprModel)MprDataList.get(0);
		else 
			mprModel.setMstrAgentId("");
	
		return mprModel.getMstrAgentId();
	}
	
	public String findProducerIdForLegacyId(ServiceParam param ,String companyCode , String legacyId)throws DataAccessException
	{
		UserContext context = param.getUserContext();
	
		AcrModel requestData = new AcrModelImpl();
		requestData.setCompanyCode(companyCode);
		requestData.setTranslNumber(legacyId);
	
		AcrModel acrData = getAcrDao(context).selectByCompanyCodeLegacyId(requestData);
		
		if(acrData!=null)
			return acrData.getAgentId();
		else
			return "";
	}

	/**
	   Find matching Agreement.
	**/
	public List<AcrModel> selectListFromACR(AcrModel acrmodel, UserContext context)
	{
		return getAcrDao(context).selectListFromACR(acrmodel);
	}

	public Agency findOfficeAgency(ServiceParam param, Agency requestData)throws DataAccessException {

		AgencyModel requestModel = new AgencyModelImpl();
		requestModel.setAgencyNumber(requestData.getAgencyNumber());
		requestModel.setCompanyCode(requestData.getCompanyCode());
		AgencyModel agencyModel = selectByPrimaryKey(param.getUserContext(), requestModel);
		if (agencyModel == null)
		return null;
		
		return getAgencyMaintainInfo(agencyModel);
	}
	
	public AgencyModel selectByPrimaryKey(UserContext context,
			AgencyModel requestModel)throws DataAccessException {
		return getAgencyDao(context).selectByPrimaryKey(requestModel);
	}

	private AgencyDAO getAgencyDao(UserContext context) {
		return (new AgencyDAOImpl(context));
	}

	private Agency getAgencyMaintainInfo(AgencyModel agencyModel) {
		Agency agency = new AgencyImpl();
		if(agencyModel.getAdvIntRateCode()!=null){
			agency.setAdvIntRateCode(agencyModel.getAdvIntRateCode());
		}
		if(agencyModel.getAgencyName()!=null){
			agency.setAgencyName(agencyModel.getAgencyName());
		}
		if(agencyModel.getAgencyNumber()!=null){
			agency.setAgencyNumber(agencyModel.getAgencyNumber());
		}
		if(agencyModel.getAgencyState()!=null){
			agency.setAgencyState(agencyModel.getAgencyState());
		}
		if(agencyModel.getAgencyType()!=null){
			agency.setAgencyType(agencyModel.getAgencyType());
		}
		if(agencyModel.getAprCounter()!=null){
			agency.setAprCounter(agencyModel.getAprCounter());
		}
		if(agencyModel.getCompanyCode()!=null){
			agency.setCompanyCode(agencyModel.getCompanyCode());
		}
		if(agencyModel.getDartEffectiveDte()!=null){
			agency.setDartEffectiveDte(agencyModel.getDartEffectiveDte());
		}
		if(agencyModel.getDartTerminDte()!=null){
			agency.setDartTerminDte(agencyModel.getDartTerminDte());
		}
		if(agencyModel.getDartTranslate()!=null){
			agency.setDartTranslate(agencyModel.getDartTranslate());
		}
		if(agencyModel.getEffectiveDte()!=null){
			agency.setEffectiveDte(agencyModel.getEffectiveDte());
		}
		if(agencyModel.getLastChangeDte()!=null){
			agency.setLastChangeDte(agencyModel.getLastChangeDte());
		}
		if(agencyModel.getLastChgOperator()!=null){
			agency.setLastChgOperator(agencyModel.getLastChgOperator());
		}
		if(agencyModel.getManagementAgent()!=null){
			agency.setManagementAgent(agencyModel.getManagementAgent());
		}
		if(agencyModel.getSecIntRateCode()!=null){
			agency.setSecIntRateCode(agencyModel.getSecIntRateCode());
		}
		if(agencyModel.getTerminationDte()!=null){
			agency.setTerminationDte(agencyModel.getTerminationDte());
		}
		if(agencyModel.getTimeStamp()!=null){
			agency.setTimeStamp(agencyModel.getTimeStamp());
		}
		if(agencyModel.getUserArea1()!=null){
			agency.setUserArea1(agencyModel.getUserArea1());
		}
		if(agencyModel.getUserArea2()!=null){
			agency.setUserArea2(agencyModel.getUserArea2());
		}
		return agency;
	}
	
	public boolean findCaseId(ServiceParam param, PolicyCommission policyComm)throws DataAccessException
	{
		UserContext context = param.getUserContext();
		
		// Setup key fields.
		PifModel requestData = new PifModelImpl();
		requestData.setCompanyCode(policyComm.getCompanyCode());
		requestData.setPlanId(policyComm.getPlanId());
		
		List<PifModel> pifList = getPifDao(context).selectListFromPIF(requestData);
		if(pifList.isEmpty())
			return false;
		
		return true;
	}
    
    private PifDAO getPifDao(UserContext context) {
    	return (new PifDAOImpl(context));
	}

	// inquire MPR 
    public List<MprModel> inquireMPR(MprModel model, UserContext context)
	throws DataAccessException
	{
		return getMprDAO(context).selectListFromMPR(model);
	}

	private MprDAO getMprDAO(UserContext userContext) {
		return (new MprDAOImpl(userContext));
	}

	private AcrDAO getAcrDao(UserContext context) {
		return (new AcrDAOImpl(context));
	}

	public PifModel selectByPrimaryKey(UserContext context, PifModel model)
			throws DataAccessException {
		return getPifDao(context).selectByPrimaryKey(model);
	}
	
	public Object findNameRecords(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		return masterFindNameRecords(param, inquiryRequest);
	}
	
	public List<AprModel> selectByMstrAgtIdFromAPR(UserContext userContext, AprModel aprModel) 
			throws DataAccessException {
		return masterSelectByMstrAgtIdFromAPR(userContext, aprModel);
	}
	
	public List<AprModel> selectByTaxIdFromAPR(UserContext userContext, AprModel aprModel) 
			throws DataAccessException {
		return masterSelectByTaxIdFromAPR(userContext, aprModel);
	}
	
	public List findPolicyHistory(PolhistModel polHistModel, ServiceParam param){
		return masterFindPolicyHistory(polHistModel, param);
	}
	
	public List<AgthistModel> selectListFromAGTHIST(UserContext userContext, AgthistModel model) throws DataAccessException {
		return masterSelectListFromAGTHIST(userContext, model);
	}
	
	public Object inquireNotepads(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException,
			ServiceManagerException {
		return masterInquireNotepads(param, inquiryRequest);
	}
	
	public Producer findProducer(ServiceParam param, Producer request)
			throws DataAccessException {
		return masterfindProducer(param, request);
	}
}
