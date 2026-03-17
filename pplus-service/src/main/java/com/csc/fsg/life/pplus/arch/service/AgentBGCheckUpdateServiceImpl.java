package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.AgentBGCheckUpdateRecords;

/* Modifications: ENH1247 */

/**
 * This service has been developed for XML Gateway.
 */
@Service("agentBGCheckUpdateService")
public class AgentBGCheckUpdateServiceImpl
	extends BusinessService
	implements AgentBGCheckUpdateService
{

	public AgentBGCheckUpdateServiceImpl() {
		eventId = "E0281";
	}
	private static final long serialVersionUID = 8492504987515430457L;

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
	public void updateAgentBGCheckData(ServiceParam param, AgentBGCheckUpdateRecords updateInfo)
		throws BusinessException
	{
		// Build service manager input.
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_UPDATE);
		smi.setEventName("AgentBGCheckUpdateService.updateAgentBGCheckData");
		smi.addInputObject(updateInfo);

		// Invoke the event using Service Manager.
		invoke(param, smi);
	}
}
