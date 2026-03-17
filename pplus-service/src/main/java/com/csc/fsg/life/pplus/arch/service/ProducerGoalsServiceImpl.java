package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalRecord;

/* Modifications: T0202 */

@Service("producerGoalsService")
public class ProducerGoalsServiceImpl extends MasterProducerService implements ProducerGoalsService{
	
	@Override
	public Object inquireAgents(ServiceParam param, InquiryRequest inquiryRequest) 
			throws BusinessException, ServiceManagerException {
		return this.masterInquireAgents(param, inquiryRequest);
	}
	
	@Override
	public void update(ServiceParam param, ProducerGoalRecord producerGoalRecord)
			throws BusinessException, ServiceManagerException {
		this.masterUpdateProducerGoalRecord(param, producerGoalRecord);
	}

	@Override
	public void add(ServiceParam param, ProducerGoalRecord producerGoalRecord)
			throws BusinessException, ServiceManagerException {
		this.masterAddProducerGoalRecord(param, producerGoalRecord);
	}

	@Override
	public void delete(ServiceParam param, ProducerGoalRecord producerGoalRecord)
			throws BusinessException, ServiceManagerException {
		this.masterDeleteProducerGoalRecord(param, producerGoalRecord);
	}

}
