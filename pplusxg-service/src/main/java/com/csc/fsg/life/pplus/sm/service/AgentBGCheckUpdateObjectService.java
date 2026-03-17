package com.csc.fsg.life.pplus.sm.service;

import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.service.AgentBGCheckUpdateService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.producer.bo.AgentBGCheckUpdateRecords;
import com.csc.fsg.life.pplus.producer.copyobject.AgentBGCheckUpdateRecordsCopyObject;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.sm.arch.XgObjectService;

/* Modifications: ENH1247 */

/**
 * The Class AgentBGCheckUpdateObjectService.
 *
 */
public class AgentBGCheckUpdateObjectService extends XgObjectService {
	protected AgentBGCheckUpdateService service;
	protected ProducerTemplateAddInitService inquireService;

	public Object internalService(ServiceParam param) throws BusinessException {

		CopybookData cdata = (CopybookData) getCopybookData().get(0);
		CopyObject copyObject = getCopyObject(cdata.getName(), param.getUserContext(), cdata.getByteArray());
		
	
		AgentBGCheckUpdateRecords agentBGCheckUpdateRecord = (AgentBGCheckUpdateRecords)copyObject;		
		param.getUserContext().setCompanyCode(agentBGCheckUpdateRecord.getErrorCompanyCode());		
		service.updateAgentBGCheckData(param, agentBGCheckUpdateRecord);
		
		return new Object();
		
	}

	/**
	 * Gets the service.
	 * 
	 * @return the service
	 */
	public AgentBGCheckUpdateService getService() {

		return service;
	}

	/**
	 * Sets the service.
	 * 
	 * @param service the new service
	 */
	public void setService(AgentBGCheckUpdateService service) {

		this.service = service;
	}
	
	/**
	 * Gets the service.
	 * 
	 * @return the service
	 */
	public ProducerTemplateAddInitService getInquireService() {

		return inquireService;
	}

	/**
	 * Sets the service.
	 * 
	 * @param service the new service
	 */
	public void setInquireService(ProducerTemplateAddInitService service) {

		this.inquireService = service;
	}
	
}

