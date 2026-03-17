package com.csc.fsg.life.webapp.bw.plan;

import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.plan.bo.PlanInfo;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.webapp.common.BaseSessionData;
import com.csc.fsg.life.webapp.event.BWEventConditionHandler;
import com.csc.fsg.life.webapp.event.BWEventConditionResult;
import com.csc.fsg.life.webapp.event.BaseEventConditionHandler;
import com.csc.fsg.life.webapp.event.EventConditionResult;

public class ProcessingScheduleEventConditionHandler extends BaseEventConditionHandler
implements BWEventConditionHandler{

	/**
     * Method used when rendering navigation items.  If
     * EventConditionResult.enabled = false, then the item will be 
     * disabled.  If disabled, EventConditionHandler.message will
     * be used to display a message to the user indicating why it
     * is disabled.
     * 
     * @param userContext   User context
     * @param sessionData   Session data
     * @see BWEventConditionResult
     * @return  result that is used to determine if the navigation
     *          item should be enabled.
     */
	public EventConditionResult isEventEnabled(UserContext userContext,
			BaseSessionData sessionData) {
		BWEventConditionResult result = new BWEventConditionResult();

        // get current user context
        BWUserContext context = (BWUserContext)userContext;

		PlanInfo planInfo = context.getPlanInfo();
		
		if (planInfo != null && planInfo.getSourceInfoPlanPurpose()!=null && planInfo.getSourceInfoPlanPurpose().equalsIgnoreCase("batch"))
			result.setEnabled(true);
		 else {
			result.setEnabled(false);
			result.setMessage("Tab has been disabled as selected Processing Type is " + planInfo.getSourceInfoPlanPurpose());
		 }
        return result;
	}

	/**
     * Interface method used when rendering navigation items.  If
     * EventConditionResult.visible = false, then the item will be 
     * hidden.  
     *  
     * @param userContext   User context
     * @param sessionData   Session data
     * @see BWEventConditionResult
     * @return  result that is used to determine if the navigation
     *          item should be visible.
     */
	public BWEventConditionResult isEventVisible(UserContext userContext,
			BaseSessionData sessionData) {
		BWEventConditionResult result = new BWEventConditionResult();
        return result;
	}
	
}

