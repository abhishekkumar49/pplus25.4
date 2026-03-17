package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.AgentProfile;
import com.csc.fsg.life.pplus.producer.bo.AgentProfileKey;

/* Modifications: T0202 */

/**
 * This interface must be implemented by a service used to provide Agent Profile
 * information.
 * <p>
 * This service has been developed for XML Gateway.
 */
@ServiceMetaData (functionalId = "producer.inquire.agentprofileXMLGService")
public interface AgentProfileService
	extends Service
{
	/**
	 * Fetch and return profile information corresponding to the key data in
	 * <em>key</em>.
	 * 
	 * @param param
	 *        User-session specific run-time information.
	 * 
	 * @param key
	 *        Container for the key data to be used in search.
	 * 
	 * @return Agent profile data encapsulated in an instance of
	 *         <code>AgentProfile</code> copy object.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public AgentProfile inquire(ServiceParam param, AgentProfileKey key)
		throws BusinessException;
}
