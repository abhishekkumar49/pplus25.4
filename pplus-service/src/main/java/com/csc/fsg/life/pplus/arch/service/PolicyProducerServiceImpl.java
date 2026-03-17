package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_schemaModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.bo.Polhies1Model;
import com.csc.fsg.life.pplus.arch.bo.Pprs1Model;
import com.csc.fsg.life.pplus.arch.dao.Polhies1DAO;
import com.csc.fsg.life.pplus.arch.dao.Polhies1DAOImpl;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecord;

/* Modifications: T0202 */

@Service("policyProducerService")
public class PolicyProducerServiceImpl extends MasterPolicyService implements
		PolicyProducerService {

	@Override
	public Object inquireProducerGroup(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		return this.masterInquireProducerGroup(param, inquiryRequest);
	}

	@Override
	public Object inquireProducerHierarchy(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		return this.masterInquireProducerHierarchy(param, inquiryRequest);
	}

	@Override
	public Object getPolicyHierarchy(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		return this.masterGetPolicyHierarchy(param, inquiryRequest);
	}

	@Override
	public void updatePolicyHierarchy(ServiceParam param, PolicyHierarchyRecord policyHierarchyRecord)
			throws BusinessException, ServiceManagerException {
		this.masterUpdatePolicyHierarchy(param, policyHierarchyRecord);
	}
	
	@Override
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context) 
			throws DataAccessException {
		return this.masterInquireAPRByCompanyCodeAgentId(model, context);
	}
	
	@Override
	public MprModel inquireMPRByMasterCompanyCodeAgentId(MprModel model, UserContext context) 
			throws DataAccessException {
		return this.masterInquireMPRByMasterCompanyCodeAgentId(model, context);
	}
	
	@Override
	public List<Polhies1Model> inquireSelectListFromPOLHIES1( Polhies1Model model, UserContext context)
			throws DataAccessException {
		return getPolhies1DAO(context).selectListFromPOLHIES1(model);
	}
	
	private Polhies1DAO getPolhies1DAO(UserContext userContext) {
		return (new Polhies1DAOImpl(userContext));
	}
	
	public List<Pprs1Model> selectListFromPPRS1(Pprs1Model model, UserContext userContext) 
			throws DataAccessException {
		return masterSelectListFromPPRS1(model, userContext);
	}
	
	@Override
	public Flexible_compensation_schemaModel getSchemaNameBySchemaId(Flexible_compensation_schemaModel model, ServiceParam param)
			throws DataAccessException {
		return masterGetSchemaNameBySchemaId(model, param);
	}

}
