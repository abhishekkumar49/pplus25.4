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
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.bo.PifModel;
import com.csc.fsg.life.pplus.arch.bo.PolhistModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;

/* Modifications: T0202, PPLUS-2701 */

@ServiceMetaData (functionalId="producer.inquire.classicSearchService")
public interface ClassicSearchService extends Service
{
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public Object findPolicy(ServiceParam param, InquiryRequest inquiryRequest)
	throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public String findTaxIdforNPN (ServiceParam param , String npnId)
	throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public String findProducerIdForLegacyId(ServiceParam param ,String companyCode , String legacyId)
	throws BusinessException, DataAccessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public Agency findOfficeAgency(ServiceParam param, Agency requestData)
	throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public boolean findCaseId(ServiceParam param, PolicyCommission policyComm)
	throws BusinessException, DataAccessException;
    
    // inquire MPR 
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public List<MprModel> inquireMPR(MprModel model, UserContext context)
	throws BusinessException, DataAccessException;	
    
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AcrModel> selectListFromACR(AcrModel acrmodel, UserContext userContext)
	throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public AgencyModel selectByPrimaryKey(UserContext context,
			AgencyModel requestModel)throws BusinessException, DataAccessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public PifModel selectByPrimaryKey(UserContext context, PifModel requestData)
	throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public Object findNameRecords(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AprModel> selectByMstrAgtIdFromAPR(UserContext userContext, AprModel requestData) throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AprModel> selectByTaxIdFromAPR(UserContext userContext, AprModel requestData) throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<PolhistModel> findPolicyHistory(PolhistModel polhistModel, ServiceParam param);
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AgthistModel> selectListFromAGTHIST(UserContext userContext, AgthistModel agthistModel) throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireNotepads(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public Producer findProducer(ServiceParam param, Producer producer) throws BusinessException, DataAccessException;
}
