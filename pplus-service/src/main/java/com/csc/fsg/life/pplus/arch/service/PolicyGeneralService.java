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
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrx;

/* Modifications: T0202, PPLUS-1720, ENH1359 */

@ServiceMetaData (functionalId="policy.maintenance.policysummaryService")
public interface PolicyGeneralService extends Service {
	// Update
	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void update(ServiceParam param, PolicyCommission policyCommission) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public Object findPolicy(ServiceParam param, InquiryRequest inquiryRequest)
	throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AcrModel> selectListFromACR(AcrModel acrmodel, UserContext userContext) throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public AgencyModel selectByPrimaryKey(UserContext context, AgencyModel requestModel)throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context) throws BusinessException, DataAccessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public MprModel inquireMPRByMasterCompanyCodeAgentId(MprModel model, UserContext context) throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireProducerGroup(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void addPolicyRealTime(ServiceParam param, PolicyAddTrx policyAddTrx) throws BusinessException,
			ServiceManagerException;
	
}
