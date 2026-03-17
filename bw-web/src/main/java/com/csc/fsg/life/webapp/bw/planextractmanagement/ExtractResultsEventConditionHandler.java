package com.csc.fsg.life.webapp.bw.planextractmanagement;

import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractInfo;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.webapp.common.BaseSessionData;
import com.csc.fsg.life.webapp.event.BWEventConditionHandler;
import com.csc.fsg.life.webapp.event.BWEventConditionResult;
import com.csc.fsg.life.webapp.event.BaseEventConditionHandler;
import com.csc.fsg.life.webapp.event.EventConditionResult;

public class ExtractResultsEventConditionHandler extends BaseEventConditionHandler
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
		PlanExtractInfo planExtractInfo = context.getPlanExtractInfo();
		
		if (planExtractInfo != null){ 
			if (planExtractInfo.getSourceInfoTermination() != null && !planExtractInfo.getSourceInfoTermination().equals("12/31/9999")) 
				result.setEnabled(false);
			else {
				if (planExtractInfo.isDiasbleOtherExtractTabs()) {
					result.setEnabled(false);result.setVisible(false);
				} else if ( planExtractInfo.getGroupIdName() != null && ! planExtractInfo.getGroupIdName().equals("")) 
					result.setEnabled(true);result.setVisible(true);
				}
			} else {
				result.setEnabled(false);result.setVisible(false);
				result.setMessage("Tab has been disabled");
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

		// get current user context
        BWUserContext context = (BWUserContext)userContext;
		PlanExtractInfo planExtractInfo = context.getPlanExtractInfo();
		
		if (planExtractInfo != null){
			if (planExtractInfo.isDiasbleOtherExtractTabs()) {
				result.setVisible(false);
			} else if ( planExtractInfo.getGroupIdName() != null && ! planExtractInfo.getGroupIdName().equals("")) 
				result.setVisible(true);
		} else {
			result.setVisible(false);
			result.setMessage("Tab has been disabled");
		}
        return result;
	}
}