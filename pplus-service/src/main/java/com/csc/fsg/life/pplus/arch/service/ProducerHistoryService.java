package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AgthistAhfs1Model;
import com.csc.fsg.life.pplus.arch.bo.AgthistAhfs1ModelImpl;
import com.csc.fsg.life.pplus.arch.bo.Ahfs1Model;
import com.csc.fsg.life.pplus.arch.bo.InfohistModelImpl;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="producer.performance.historyService")
public interface ProducerHistoryService extends Service {
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AgthistAhfs1Model> getProducerHistoryAndDistributionHistoryRecords(AgthistAhfs1ModelImpl model, UserContext context)
		throws BusinessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AgthistAhfs1Model> getProducerHistoryRecords(AgthistAhfs1ModelImpl model, UserContext context) throws BusinessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AgthistAhfs1Model> getDistributionHistoryRecords(AgthistAhfs1ModelImpl model, UserContext context) throws BusinessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public Ahfs1Model selectByPrimaryKeyAhfs1Model(Ahfs1Model model, UserContext context) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<InfohistModelImpl> getInfohistRecords(InfohistModelImpl model, UserContext context) throws BusinessException;

}
