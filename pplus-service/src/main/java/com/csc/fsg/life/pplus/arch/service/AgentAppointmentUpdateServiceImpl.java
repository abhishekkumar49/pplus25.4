package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.AgentAppointmentUpdateRecords;

/* Modifications: ENH1249 */

/**
 * This service has been developed for XML Gateway.
 */
@Service("agentAppointmentUpdateService")
public class AgentAppointmentUpdateServiceImpl
	extends BusinessService
	implements AgentAppointmentUpdateService
{

	public AgentAppointmentUpdateServiceImpl() {
		eventId = "E0284";
	}
	
	private static final long serialVersionUID = 8492504987515430457L;

	/**
	 * Update a submitted agent appointment record with status information
	 * information.
	 * 
	 * @param param
	 *        User-session specific run-time information.
	 * 
	 * @param updateInfo
	 *        Information required to identify the agent appointment data to be updated, and to
	 *        update it.
	 * 
	 * @exception BusinessException
	 */
	 @ServiceMetaData(serviceEventType=ServiceEventType.UPDATE)
	public void updateAgentAppointnmentData(ServiceParam param, AgentAppointmentUpdateRecords updateInfo)
		throws BusinessException
	{
		// Build service manager input.
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("AgentAppoinmentUpdateService.updateAppointment");
		smi.addInputObject(updateInfo);

		// Invoke the event using Service Manager.
		invoke(param, smi);
	}
}
