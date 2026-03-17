package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.AgentValidation;

/* Modifications: T0202, ENH1299 */

/**
 * This interface must be implemented by a service used to validate Agent
 * information.
 * <p>
 * This service has been developed for XML Gateway.
 */
@ServiceMetaData (functionalId = "producer.inquire.agentvalidationXMLGService")
public interface AgentValidationService
	extends Service
{
	
	/**
	 * Validate Agent data in <em>agent</em>.
	 * 
	 * @param param
	 *        User-session specific run-time information.
	 * 
	 * @param agent
	 *        Container for the data to be validated.
	 * 
	 * @return Validation response encapsulated in an instance of
	 *         <code>AgentValidation</code> copy object.
	 * 
	 * @exception BusinessException
	 */
	 @ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public AgentValidation validateAgent(ServiceParam param, AgentValidation agent)
		throws BusinessException;
	 
	 @ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	 public Object agentValidation(ServiceParam param, AgentValidation agent)
			 throws BusinessException;

}
