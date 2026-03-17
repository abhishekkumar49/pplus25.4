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
import com.csc.fsg.life.pplus.producer.bo.AgentAppointmentExtractRecord;

/* Modifications: ENH1249 */
/**
 * This service has been developed for XML Gateway.
 */
@Service("agentAppointmentExtractService")
public class AgentAppointmentExtractServiceImpl
	extends BusinessService
	implements AgentAppointmentExtractService
{

	public AgentAppointmentExtractServiceImpl() {
		eventId = "E0279";
	}
	private static final long serialVersionUID = 5940958809581734435L;

	/**
	 * Inquire Agent Appointment Extract data in <em>appointmentExtractRecord</em>.
	 * 
	 * @param param
	 *        User-session specific run-time information.
	 * 
	 * @param appointmentExtractRecord
	 *        Container for the data to be extracted.
	 * 
	 * @return Extract response encapsulated in an instance of
	 *         <code>AgentAppointmentExtractRecord</code> copy object.
	 * 
	 * @exception BusinessException
	 */
	public AgentAppointmentExtractRecord inquire(ServiceParam param, InquiryRequest appointmentExtractRecord)
		throws BusinessException
	{
		// Build service manager input.
		ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("ProducerAppointmentExtractService.inquire");
		smi.addInputObject(appointmentExtractRecord);

		// Invoke the event using Service Manager.
		ServiceManagerResult result = invoke(param, smi);

		// Verify that we have a result.
		List<?> returnObjects = result.getReturnObjects();
		if (returnObjects == null || returnObjects.size() == 0)
			throw new BusinessServiceException("No record found");

		// Return the first returned object.
		return (AgentAppointmentExtractRecord) returnObjects.get(0);
	}
}
