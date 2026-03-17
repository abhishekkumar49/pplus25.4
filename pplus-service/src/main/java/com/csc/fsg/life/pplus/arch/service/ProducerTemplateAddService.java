package com.csc.fsg.life.pplus.arch.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="producer.maintain.producerTemplateAddService")
public interface ProducerTemplateAddService extends Service
{
    
    // Add
	@ServiceMetaData (serviceEventType = ServiceEventType.ADD)
    public void add(ServiceParam param, AgentTemplate agentTemplate)
    	throws BusinessException, ServiceManagerException;
}
