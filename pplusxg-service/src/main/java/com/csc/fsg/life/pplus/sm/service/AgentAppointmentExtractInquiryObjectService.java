package com.csc.fsg.life.pplus.sm.service;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.AgentAppointmentExtractService;
import com.csc.fsg.life.pplus.producer.bo.AgentAppointmentExtractRecord;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.sm.arch.XgObjectService;

/* Modifications: ENH1249 */

public class AgentAppointmentExtractInquiryObjectService extends XgObjectService {

	protected AgentAppointmentExtractService service;

	public Object internalService(ServiceParam param) throws BusinessException {

		CopybookData cdata = (CopybookData) getCopybookData().get(0);
		CopyObject copyObject = getCopyObject(cdata.getName(), param.getUserContext(), cdata.getByteArray());
		InquiryRequest agentAppointmentExtractRecord =(InquiryRequest)copyObject; 
		
		//set the company code in user context as we need to send the company code to BE for verification
		param.getUserContext().setCompanyCode(agentAppointmentExtractRecord.getCompanyCode());
		AgentAppointmentExtractRecord agentAppointmentExtractResults =(AgentAppointmentExtractRecord)service.inquire(param, agentAppointmentExtractRecord);
		
		return agentAppointmentExtractResults;
	}

	/**
	 * Gets the service.
	 * 
	 * @return the service
	 */
	public AgentAppointmentExtractService getService() {

		return service;
	}

	/**
	 * Sets the service.
	 * 
	 * @param service the new service
	 */
	public void setService(AgentAppointmentExtractService service) {

		this.service = service;
	}
}
