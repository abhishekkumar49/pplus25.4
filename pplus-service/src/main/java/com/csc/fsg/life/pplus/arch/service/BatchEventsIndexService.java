package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.bo.XgreposModel;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.BatchEventService;
import com.csc.fsg.life.biz.service.ServiceParam;

/* Modifications: T0202 */

/**
 * This interface is implemented by the service used to support the Batch Events
 * Index page.
 */
@ServiceMetaData(functionalId = "batch.events.reviewService")
public interface BatchEventsIndexService
	extends BatchEventService
{
	/**
	 * Return a list of Batch Events for the current user, which have not yet
	 * been marked as received. The return List includes only enough information
	 * to to identify each Batch Event: the first row of the first transaction.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @return List of rows with key information for each applicable Batch
	 *         Event.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<XgreposModel> getCurrentUsersBatchEvents(ServiceParam param)
		throws BusinessException;
}
