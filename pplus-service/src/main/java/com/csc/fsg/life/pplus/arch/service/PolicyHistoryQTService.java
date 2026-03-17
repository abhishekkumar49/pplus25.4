package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.PolHistPremiumModel;
import com.csc.fsg.life.pplus.arch.bo.PolhistModel;

/* Modifications: T0202 */

@ServiceMetaData (functionalId="producer.inquiry.policyHistoryQTService")
public interface PolicyHistoryQTService extends Service
{
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PolhistModel> findPolicyHistory(PolhistModel polhistModel, ServiceParam param);
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<PolHistPremiumModel> getPolicyHistoryIndexRecords(PolHistPremiumModel model, UserContext context) throws BusinessException;
}
