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
import com.csc.fsg.life.pplus.arch.bo.AddrModel;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.AgtccModel;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.ContractModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.bo.PolhistModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;

/* Modifications: ENH1260, T0202, PPLUS-2701, ENH-1362 */

@ServiceMetaData (functionalId="mainSearch.search.DetailedSearchService")
public interface DetailedSearchService extends Service
{
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public Producer findProducer(ServiceParam param, Producer producer)
			throws BusinessException, DataAccessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public Object findNameRecords(ServiceParam param,
			InquiryRequest inquiryRequest) throws BusinessException,
			ServiceManagerException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AgthistModel> selectListFromAGTHIST(UserContext userContext,
			AgthistModel agthistModel) throws BusinessException, DataAccessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AprModel> selectByMstrAgtIdFromAPR(UserContext userContext,
			AprModel requestData) throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AprModel> selectByTaxIdFromAPR(UserContext userContext,
			AprModel requestData) throws BusinessException, DataAccessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<ContractModel> selectListFromCONTRACT(UserContext userContext,
			ContractModel request) throws BusinessException, DataAccessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AddrModel> selectListFromADDR(UserContext context,
			AddrModel model) throws BusinessException, DataAccessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AgtccModel> selectListFromAGTCC(UserContext context,
			AgtccModel model) throws BusinessException, DataAccessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model,
			UserContext context) throws BusinessException, DataAccessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public MprModel inquireMPRByMasterCompanyCodeAgentId(MprModel model,
			UserContext context) throws BusinessException, DataAccessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public void findSuperiorNameInfo(AprModel aprModel, ServiceParam param)
			throws BusinessException, DataAccessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public void findTemplateInfo(AprModel aprModel, ServiceParam param)
			throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public Agency findOfficeAgency(ServiceParam param, Agency requestData)
	throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<PolhistModel> findPolicyHistory(PolhistModel polhistModel, ServiceParam param)
	throws BusinessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public Object findPolicy(ServiceParam param, InquiryRequest inquiryRequest)
	throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireNotepads(ServiceParam param, InquiryRequest inquiryRequest)
    throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<MprModel> selectByNpnFromMPR(UserContext userContext, MprModel requestData)
			throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AprModel> selectByCrdFromAPR(UserContext userContext, AprModel requestData)
			throws BusinessException, DataAccessException;

}