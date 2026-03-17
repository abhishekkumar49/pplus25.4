package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.PolhierPprModel;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="policy.maintain.policyProducerQTService")
public interface PolicyProducerQTService extends Service
{
	@ServiceMetaData (serviceEventType =ServiceEventType.INQUIRY)
	public List findPolicyProducer(PolhierPprModel polhierPprModel, ServiceParam param);
}
