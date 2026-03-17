package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;

/* Modifications: T0202 */

@Service("producerFinancialDeductionService")
public class ProducerFinancialDeductionServiceImpl extends MasterProducerService implements ProducerFinancialDeductionService
{
	@Override
	public void update(ServiceParam param, AgentPersonal agentPersonal)
			throws BusinessException, ServiceManagerException {
		this.masterUpdateAgent(param, agentPersonal);
	}
	
}
