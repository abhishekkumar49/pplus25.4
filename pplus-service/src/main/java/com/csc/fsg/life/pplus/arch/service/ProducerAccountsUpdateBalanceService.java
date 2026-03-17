package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;

/* Modifications: T0202 */

@ServiceMetaData(functionalId="producer.financial.accountsUpdateBalanceService")
public interface ProducerAccountsUpdateBalanceService extends Service {
	// Update
	@ServiceMetaData (serviceEventType = ServiceEventType.UPDATE)
    public void update(ServiceParam param, AgentPersonal agentPersonal)
    	throws BusinessException, ServiceManagerException;
	
}
