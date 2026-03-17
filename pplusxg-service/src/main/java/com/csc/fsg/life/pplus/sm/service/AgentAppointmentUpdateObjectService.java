package com.csc.fsg.life.pplus.sm.service;

import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.service.AgentAppointmentUpdateService;
import com.csc.fsg.life.pplus.producer.bo.AgentAppointmentUpdateRecords;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.sm.arch.XgObjectService;

/* Modifications: ENH1249 */

public class AgentAppointmentUpdateObjectService extends XgObjectService {
	protected AgentAppointmentUpdateService service;

	public Object internalService(ServiceParam param) throws BusinessException {

		CopybookData cdata = (CopybookData) getCopybookData().get(0);
		CopyObject copyObject = getCopyObject(cdata.getName(), param.getUserContext(), cdata.getByteArray());
			
		AgentAppointmentUpdateRecords agentAppointmentUpdateRecord = (AgentAppointmentUpdateRecords)copyObject;		
		param.getUserContext().setCompanyCode(agentAppointmentUpdateRecord.getErrorCompanyCode());			
		service.updateAgentAppointnmentData(param, agentAppointmentUpdateRecord);
		
		return new Object();
	}

	/**
	 * Gets the service.
	 * 
	 * @return the service
	 */
	public AgentAppointmentUpdateService getService() {

		return service;
	}

	/**
	 * Sets the service.
	 * 
	 * @param service the new service
	 */
	public void setService(AgentAppointmentUpdateService service) {

		this.service = service;
	}
	
}

