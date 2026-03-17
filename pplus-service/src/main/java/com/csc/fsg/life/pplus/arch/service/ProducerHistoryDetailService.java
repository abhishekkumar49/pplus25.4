package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.InfohistModel;

/* Modifications: T0202 */

@ServiceMetaData(functionalId = "producer.performance.historyDetailService")
public interface ProducerHistoryDetailService
	extends Service
{
	/**
	 * Fetch producer history detail information.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated search input data.
	 * 
	 * @return The required history detail information.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public AgthistModel retrieveDetail(ServiceParam param, AgthistModel model)
		throws BusinessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<InfohistModel> getInfohistRecords(InfohistModel infohistModel, UserContext context) throws BusinessException;
}
