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
import com.csc.fsg.life.pplus.arch.bo.MprAprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.NiprModel;
import com.csc.fsg.life.pplus.arch.bo.AgtecmModel;
import com.csc.fsg.life.pplus.arch.bo.BgcheckModel;
import com.csc.fsg.life.pplus.arch.bo.Contracts;
import com.csc.fsg.life.pplus.arch.bo.DebtManagementGroupModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.ProducerOnBoardingRecord;

/* Modifications: ENH1257, T0202, ENH1148, ENH1319, ENH1382 */

@ServiceMetaData (functionalId = "producer.inquiry.producerAddService")
public interface ProducerAddService extends Service
{
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireMasterAgentByTaxId(ServiceParam param, InquiryRequest inquiryRequest)
	throws BusinessException, ServiceManagerException ;
	
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public Producer findProducer(ServiceParam param, Producer producer)
			throws BusinessException,DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireTemplate(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	// Inquire
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireOffice(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	//Inquiry
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<BgcheckModel> selectListFromBGCHECK(BgcheckModel model, UserContext context) throws BusinessException, DataAccessException;

	  // Add
	@ServiceMetaData (serviceEventType = ServiceEventType.ADD)
    public void add(ServiceParam param, AgentPersonal agentPersonal)
    	throws BusinessException, ServiceManagerException;    
	
	// Add Contracts
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void addContracts(ServiceParam param, Contracts contracts) throws BusinessException, ServiceManagerException;
	
	// Add Agreement
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void addAgreement(ServiceParam param, AgentCommission agentCommission) throws BusinessException, ServiceManagerException;
	
	// Add
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void addOnBoardingRecord(ServiceParam param, ProducerOnBoardingRecord producerOnBoardingRecord) throws BusinessException, ServiceManagerException;
	
	// Update
	@ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
    public void update(ServiceParam param, AgentPersonal agentPersonal)
    	throws BusinessException, ServiceManagerException;
	
	// Inquire auto generate AgentID
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Object inquireNextAvailableAgentId(ServiceParam param,InquiryRequest inquiryRequest) 
		throws BusinessException,ServiceManagerException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<DebtManagementGroupModel> getDebtManagementGroups(UserContext context, MprAprAprpfModel model) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	List<AgtecmModel> checkAgtecm(UserContext context, AgtecmModel model) throws BusinessException, DataAccessException;

	// Add NIPR
		@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void addNiprDetails(UserContext context, NiprModel niprModel) throws BusinessException, ServiceManagerException;
	
		
	public NiprModel fetchNiprDetails(UserContext context, String npnNumber) throws BusinessException, ServiceManagerException;
		
	
}
