package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;

/* Modifications: T0202 */

@Service("producerAchievementsService")
public class ProducerAchievementsServiceImpl extends MasterProducerService implements ProducerAchievementsService
{

	@Override
	public Object inquireAgent(ServiceParam param, InquiryRequest inquiryRequest)
			throws BusinessException, ServiceManagerException {
		return this.masterInquireAgent(param, inquiryRequest);
	}

	@Override
	public void update(ServiceParam param, AgentPersonal agentPersonal)
			throws BusinessException, ServiceManagerException {
		this.masterUpdateAgent(param, agentPersonal);
	}

}
