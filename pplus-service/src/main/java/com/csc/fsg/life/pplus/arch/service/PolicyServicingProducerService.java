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
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;

/* Modifications: T0202, ENH1341 */

@ServiceMetaData (functionalId="policy.maintenance.servicingproducersService")
public interface PolicyServicingProducerService extends Service {
	
	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, PolicyCommission policyCommission) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public Object findPolicy(ServiceParam param, InquiryRequest inquiryRequest)
	throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AcrModel> selectListFromACR(AcrModel acrmodel, UserContext userContext) throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context) throws BusinessException, DataAccessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public MprModel inquireMPRByMasterCompanyCodeAgentId(MprModel model, UserContext context) throws BusinessException, DataAccessException;
	
	public List<AcrHindexModel> getAgreementListByAgentIdProfile(AcrHindexModel model, UserContext context) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireHierarchyIndex(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
}


