package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.AgentBGCheckExtractRecord;

/* Modifications: ENH1247, T0202 */

/**
 * This interface must be implemented by a service used for
 * producer Appointment Extract Creation  
 * <p>
 * This service has been developed for XML Gateway.
 */
@ServiceMetaData (functionalId = "producer.inquire.agentbgcheckextractXMLGService")
public interface AgentBGCheckExtractService  extends Service{

	// Inquire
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
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public AgentBGCheckExtractRecord inquire(ServiceParam param, InquiryRequest bgcheckExtractRecord) throws BusinessException, ServiceManagerException;

}
