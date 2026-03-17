/**
 * 
 */
package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.AgentAppointmentExtractRecord;

/* Modifications: ENH1249, T0202 */

/**
 * This interface must be implemented by a service used for
 * producer Appointment Extract Creation  
 * <p>
 * This service has been developed for XML Gateway.
 */
@ServiceMetaData (functionalId = "producer.inquire.agentappointmentextractXMLGService")
public interface AgentAppointmentExtractService extends Service {

	// Inquire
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
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public AgentAppointmentExtractRecord inquire(ServiceParam param, InquiryRequest appointmentExtractRecord) throws BusinessException, ServiceManagerException;

}
