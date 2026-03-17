package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.RtrxTempModel;

/* Modifications: ENH1273 */

@ServiceMetaData (functionalId="reports.maintenance.rtfValidationsService")
public interface RTFValidationsService extends Service {

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<RtrxTempModel> selectListFromRtrxTemp(UserContext context, RtrxTempModel model) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteRtrxTemp(UserContext context, RtrxTempModel model) throws BusinessException, DataAccessException;
}
