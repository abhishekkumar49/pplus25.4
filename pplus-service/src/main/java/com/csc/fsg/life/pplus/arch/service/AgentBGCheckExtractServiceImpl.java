package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.AgentBGCheckExtractRecord;

/* Modifications: ENH1247 */

/**
 * This service has been developed for XML Gateway.
 */
@Service("agentBGChecktExtractService")
public class AgentBGCheckExtractServiceImpl
	extends BusinessService
	implements AgentBGCheckExtractService
{

	public AgentBGCheckExtractServiceImpl() {
		eventId = "E0280";
	}
	private static final long serialVersionUID = 5940958809581734435L;

	/**
	 * Inquire Agent BG Check data in <em>bgcheckExtractRecord</em>.
	 * 
	 * @param param
	 *        User-session specific run-time information.
	 * 
	 * @param bgcheckExtractRecord
	 *        Container for the data to be extracted.
	 * 
	 * @return Extract response encapsulated in an instance of
	 *         <code>AgentBGCheckExtractRecord</code> copy object.
	 * 
	 * @exception BusinessException
	 */
	public AgentBGCheckExtractRecord inquire(ServiceParam param, InquiryRequest bgcheckExtractRecord)
		throws BusinessException
	{
		// Build service manager input.
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("AgentBGCheckExtractService.inquire");
		smi.addInputObject(bgcheckExtractRecord);

		// Invoke the event using Service Manager.
		ServiceManagerResult result = invoke(param, smi);

		// Verify that we have a result.
		List<?> returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// Return the first returned object.
		return (AgentBGCheckExtractRecord) returnObjects.get(0);
	}
}
