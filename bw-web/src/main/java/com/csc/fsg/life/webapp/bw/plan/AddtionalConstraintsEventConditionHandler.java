package com.csc.fsg.life.webapp.bw.plan;

import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.plan.bo.PlanInfo;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.webapp.common.BaseSessionData;
import com.csc.fsg.life.webapp.event.BWEventConditionHandler;
import com.csc.fsg.life.webapp.event.BWEventConditionResult;
import com.csc.fsg.life.webapp.event.BaseEventConditionHandler;
import com.csc.fsg.life.webapp.event.EventConditionResult;

public class AddtionalConstraintsEventConditionHandler extends BaseEventConditionHandler
implements BWEventConditionHandler{

	@Override
	public EventConditionResult isEventEnabled(UserContext userContext,
			BaseSessionData sessionData) {
		BWEventConditionResult result = new BWEventConditionResult();

        // get current user context
        BWUserContext context = (BWUserContext)userContext;

		PlanInfo planInfo = context.getPlanInfo();
		if (planInfo == null) 
			return result;
		if(!planInfo.isSigmaPlan()	){
            result.setEnabled(false);
            result.setMessage("Plan Type : Sigma");
        }

        return result;
	}

	@Override
	public BWEventConditionResult isEventVisible(UserContext userContext,
			BaseSessionData sessionData) {
		BWEventConditionResult result = new BWEventConditionResult();

        // get current user context
        BWUserContext context = (BWUserContext)userContext;

		PlanInfo planInfo = context.getPlanInfo();
		if (planInfo == null) 
			return result;
		if(!planInfo.isSigmaPlan()	){
            result.setEnabled(false);
            result.setMessage("Plan Type : Sigma");
        }

        return result;
	}
	
}

