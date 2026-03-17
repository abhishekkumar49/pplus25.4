package com.csc.fsg.life.webapp.bw.plan;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.webapp.common.BaseSessionData;
import com.csc.fsg.life.webapp.event.BaseEventConditionHandler;
import com.csc.fsg.life.webapp.event.BWEventConditionHandler;
import com.csc.fsg.life.webapp.event.BWEventConditionResult;

/**
 *	Event condition handler for Plan Search page
 */
public class PlanSearchEventConditionHandler extends BaseEventConditionHandler
    implements BWEventConditionHandler
{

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
    public BWEventConditionResult isEventEnabled(UserContext userContext, BaseSessionData sessionData)
    {
        BWEventConditionResult result = new BWEventConditionResult();

        // get current user context
        BWUserContext context = (BWUserContext)userContext;
        context.setPlanExtractInfo(null);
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
        result.setVisible(true);

        return result;
	}
}