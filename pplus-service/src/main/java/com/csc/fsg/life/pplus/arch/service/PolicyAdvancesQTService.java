package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.AdvanceModel;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="policy.maintain.policyAdvancesQTService")
public interface PolicyAdvancesQTService extends Service
{
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<AdvanceModel> findAdvances(AdvanceModel advanceModel, ServiceParam param);
}
