package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.StateTaxExemptionsModel;
import com.csc.fsg.life.pplus.producer.bo.StateTaxExemptions;

/* Modifications: ENH1280, ENH1312 */

@ServiceMetaData(functionalId = "producer.maintenance.stateTaxExemptionsService")
public interface StateTaxExemptionsService extends Service {

	// Inquire
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<StateTaxExemptionsModel> getStateTaxExemptionsData(UserContext context,
			StateTaxExemptionsModel model) throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public StateTaxExemptionsModel getStateTaxExemptionsRecord(UserContext context,
			StateTaxExemptionsModel model) throws BusinessException, DataAccessException;

	public void add(ServiceParam param, StateTaxExemptions stateTaxExemp)
			throws BusinessException, ServiceManagerException;
	
	public void delete(ServiceParam param, StateTaxExemptions stateTaxExemp)
			throws BusinessException, ServiceManagerException;
}
