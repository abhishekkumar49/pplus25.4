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
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_schemaModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.bo.Polhies1Model;
import com.csc.fsg.life.pplus.arch.bo.Pprs1Model;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecord;

/* Modifications: T0202 */

@ServiceMetaData(functionalId="policy.maintenance.policyproducerService")
public interface PolicyProducerService extends Service {

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireProducerGroup(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	// Inquire Producer Hierarchy
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireProducerHierarchy(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
    //  Inquire
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public Object getPolicyHierarchy(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
    //Update
	@ServiceMetaData (eventType="UPDATE")
	public void updatePolicyHierarchy(ServiceParam param,PolicyHierarchyRecord policyHierarchyRecord) throws BusinessException, ServiceManagerException;
	
	// Inquire
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<Polhies1Model> inquireSelectListFromPOLHIES1(Polhies1Model model, UserContext context)  throws BusinessException, DataAccessException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context)  throws BusinessException, DataAccessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public MprModel inquireMPRByMasterCompanyCodeAgentId(MprModel model, UserContext context) throws BusinessException, DataAccessException;
	
	// Inquire PPRS1
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<Pprs1Model> selectListFromPPRS1(Pprs1Model model, UserContext userContext) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Flexible_compensation_schemaModel getSchemaNameBySchemaId(Flexible_compensation_schemaModel model,  ServiceParam param) throws BusinessException, DataAccessException;
	
}
