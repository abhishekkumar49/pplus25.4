package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.PolHistPremiumModel;
import com.csc.fsg.life.pplus.arch.bo.PolhistModel;

/* Modifications: T0202 */

@Service("policyHistoryQTService")
public class PolicyHistoryQTServiceImpl extends MasterPolicyService implements
		PolicyHistoryQTService {
	
	@Override
	public List findPolicyHistory(PolhistModel polHistModel, ServiceParam param){
		return masterFindPolicyHistory(polHistModel, param);
	}

	@Override
	public List<PolHistPremiumModel> getPolicyHistoryIndexRecords( PolHistPremiumModel model, UserContext context) throws BusinessException {
		return this.masterGetPolicyHistoryIndexRecords(model, context);
	}
}
