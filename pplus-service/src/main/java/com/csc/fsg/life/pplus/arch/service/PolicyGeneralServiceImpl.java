package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrx;

/* Modifications: T0202, PPLUS-1720, ENH1359 */

@Service("policyGeneralService")
public class PolicyGeneralServiceImpl extends MasterPolicyService implements
		PolicyGeneralService {

	
	public PolicyGeneralServiceImpl() {
	}
	
	// Update
	public void update(ServiceParam param, PolicyCommission policyCommission)
			throws BusinessException, ServiceManagerException {
		this.masterUpdatePolicy(param, policyCommission);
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
	public AgencyModel selectByPrimaryKey(UserContext context, AgencyModel requestModel) throws DataAccessException {
		return this.masterSelectAgencyByPrimaryKey(context, requestModel);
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
	public Object inquireProducerGroup(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		return this.masterInquireProducerGroup(param, inquiryRequest);
	}
	
	// Add Real Time
	public void addPolicyRealTime(ServiceParam param, PolicyAddTrx policyAddTrx)
			throws BusinessException, ServiceManagerException {
		// build service manager input

		ServiceManagerInput smi = new ServiceManagerInput(param, "REALT", this, ServiceManagerInput.EVENT_MODE_ADD);
		smi.setEventName("Policy.add");
		smi.addInputObject(policyAddTrx);

		// invoke the event using Service Manager
		invoke(param, smi);
	}

}
