package com.csc.fsg.life.pplus.sm.service;

import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.AgentBGCheckExtractService;
import com.csc.fsg.life.pplus.producer.bo.AgentBGCheckExtractRecord;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.sm.arch.XgObjectService;

/* Modifications: ENH1247 */

/**
 * The Class AgentBGCheckExtractInquiryObjectService.
 */
public class AgentBGCheckExtractInquiryObjectService extends XgObjectService {

	protected AgentBGCheckExtractService service;

	public Object internalService(ServiceParam param) throws BusinessException {

		CopybookData cdata = (CopybookData) getCopybookData().get(0);
		CopyObject copyObject = getCopyObject(cdata.getName(), param.getUserContext(), cdata.getByteArray());
		InquiryRequest agentBGCheckExtractRecord =(InquiryRequest)copyObject; 
		
		//set the company code in user context as we need to send the company code to BE for verification
		param.getUserContext().setCompanyCode(agentBGCheckExtractRecord.getCompanyCode());
		AgentBGCheckExtractRecord agentBGCheckExtractResult =(AgentBGCheckExtractRecord)service.inquire(param, agentBGCheckExtractRecord);
		
		
		return agentBGCheckExtractResult;
	}

	/**
	 * Gets the service.
	 * 
	 * @return the service
	 */
	public AgentBGCheckExtractService getService() {

		return service;
	}

	/**
	 * Sets the service.
	 * 
	 * @param service the new service
	 */
	public void setService(AgentBGCheckExtractService service) {

		this.service = service;
	}
}
