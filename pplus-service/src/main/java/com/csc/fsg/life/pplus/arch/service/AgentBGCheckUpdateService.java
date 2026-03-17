package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.AgentBGCheckUpdateRecords;

/* Modifications: ENH1247, T0202 */

/**
 * This interface must be implemented by a service used to update a submitted
 * agent BG record with status update information.
 * <p>
 * This service has been developed for XML Gateway.
 */
@ServiceMetaData (functionalId="producer.maintenance.agentbgcheckupdateXMLGService")
public interface AgentBGCheckUpdateService
	extends Service
{
	/**
	 * Update a submitted agent BG check record with status information
	 * information.
	 * 
	 * @param param
	 *        User-session specific run-time information.
	 * 
	 * @param updateInfo
	 *        Information required to identify the agent BG check data to be updated, and to
	 *        update it.
	 * 
	 * @exception BusinessException
	 */
	 @ServiceMetaData(serviceEventType=ServiceEventType.UPDATE)
	public void updateAgentBGCheckData(ServiceParam param, AgentBGCheckUpdateRecords updateInfo)
		throws BusinessException;
}
