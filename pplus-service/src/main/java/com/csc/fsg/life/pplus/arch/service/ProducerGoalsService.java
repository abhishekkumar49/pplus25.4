package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalRecord;

/* Modifications: T0202 */

@ServiceMetaData(functionalId="producer.maintenance.goalsService")
public interface ProducerGoalsService extends Service {
	
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
    public Object inquireAgents(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessException, ServiceManagerException;  
	
	@ServiceMetaData (serviceEventType = ServiceEventType.ADD)
    public void add(ServiceParam param, ProducerGoalRecord producerGoalRecord) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
    public void update(ServiceParam param, ProducerGoalRecord producerGoalRecord) throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (serviceEventType = ServiceEventType.DELETE)
    public void delete(ServiceParam param, ProducerGoalRecord producerGoalRecord) throws BusinessException, ServiceManagerException;
	
}
