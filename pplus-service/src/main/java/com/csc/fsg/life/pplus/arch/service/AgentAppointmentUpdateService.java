package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.AgentAppointmentUpdateRecords;

/* Modifications: ENH1249, T0202 */

/**
 * This interface must be implemented by a service used to update a submitted
 * agent appointment record with status update information.
 * <p>
 * This service has been developed for XML Gateway.
 */
@ServiceMetaData (functionalId="producer.maintenance.agentappointmentupdateXMLGService")
public interface AgentAppointmentUpdateService
	extends Service
{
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
		throws BusinessException;
}
