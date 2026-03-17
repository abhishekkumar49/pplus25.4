package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplateUpdate;
import com.csc.fsg.life.pplus.template.bo.TemplateErrorRecords;

/* Modifications: T0202, ENH1290 */

@ServiceMetaData(functionalId="producer.template.producertemplateService")
public interface ProducerTemplateMaintenanceService extends Service {
	
	/**
	 * Retrieve Agent Template record
	 * 
	 * @param param
	 *            User session-specific run-time information.
	 * 
	 * @param inquiryRequest
	 *            Data container holding the key information used to identify
	 *            the fetched Agent Template record.
	 * 
	 * @return The retrieved instance of AgentTemplateCopyObject.
	 * 
	 * @exception BusinessException
	 * @exception ServiceManagerException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireTemplate(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;
	
	//Update Template
	@ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
	public void updateTemplateForDonot(ServiceParam param, AgentTemplateUpdate agentTemplateUpdateObj) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
	public Object updateTemplate(ServiceParam param, AgentTemplateUpdate agentTemplateUpdateObj) throws BusinessException, ServiceManagerException;
	
	//Delete Template
	@ServiceMetaData (serviceEventType = ServiceEventType.DELETE)
	public void deleteTemplate(ServiceParam param, AgentTemplate agentTemplate) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AprAprPfContractAcrAddrModel> getProducerList(AprAprPfContractAcrAddrModel model, UserContext userContext) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public Agency inquireAgency(ServiceParam param, Agency requestModel) throws BusinessException, ServiceManagerException;
}
