package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.dao.AcrHindexDAO;
import com.csc.fsg.life.pplus.arch.dao.AcrHindexDAOImpl;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;

/* Modifications: T0202, ENH1341 */

@Service("policyServicingProducerService")
public class PolicyServicingProducerServiceImpl extends MasterPolicyService
		implements PolicyServicingProducerService {

	public PolicyServicingProducerServiceImpl() {
	}
	
	// Update
	public void update(ServiceParam param, PolicyCommission policyCommission)
			throws BusinessException, ServiceManagerException {
		masterUpdatePolicy(param, policyCommission);
	}
    
    @Override
	public Object findPolicy(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException {
		return this.masterFindPolicy(param, inquiryRequest);
	}
	
	@Override
	public List<AcrModel> selectListFromACR(AcrModel acrmodel, UserContext userContext) throws DataAccessException {
		return this.masterSelectListFromACR(acrmodel, userContext);
	}
	
	@Override
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context) throws DataAccessException {
		return this.masterInquireAPRByCompanyCodeAgentId(model, context);
	}
	
	@Override
	public MprModel inquireMPRByMasterCompanyCodeAgentId(MprModel model, UserContext context) throws DataAccessException {
		return this.masterInquireMPRByMasterCompanyCodeAgentId(model, context);
	}
	
	@Override
	public List<AcrHindexModel> getAgreementListByAgentIdProfile(AcrHindexModel model, UserContext context) throws DataAccessException {
		AcrHindexDAO acrHindexDao = new AcrHindexDAOImpl(context);
		return acrHindexDao.selectAgreementListFromAcrHINDEXByAgentIdProfile(model);
	
	}
	
	@Override
	public Object inquireHierarchyIndex(ServiceParam param,
			InquiryRequest inquiryRequest) throws BusinessException,
			ServiceManagerException {
		return this.masterInquireHierarchyIndex(param, inquiryRequest);
	}
	
}
