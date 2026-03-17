package com.csc.fsg.life.webapp.aa.trx;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.webapp.aa.common.AaSessionData;
import com.csc.fsg.life.webapp.common.BaseSessionData;
import com.csc.fsg.life.webapp.event.AaEventConditionHandler;
import com.csc.fsg.life.webapp.event.AaEventConditionResult;
import com.csc.fsg.life.webapp.event.BaseEventConditionHandler;

/**
 *	Event condition handler for Policy Add page
 */
public class PolicyAddEventConditionHandler extends BaseEventConditionHandler
    implements AaEventConditionHandler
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
     * @see PPlusEventConditionResult
     * @return  result that is used to determine if the navigation
     *          item should be enabled.
     */
    public AaEventConditionResult isEventEnabled(UserContext userContext, BaseSessionData sessionData)
    {
    	AaEventConditionResult result = new AaEventConditionResult();
        result.setEnabled(true);
        return result;
    }

    /**
     * Interface method used when rendering navigation items.  If
     * EventConditionResult.visible = false, then the item will be 
     * hidden.  
     *  
     * @param userContext   User context
     * @param sessionData   Session data
     * @see PPlusEventConditionResult
     * @return  result that is used to determine if the navigation
     *          item should be visible.
     */
	public AaEventConditionResult isEventVisible(UserContext userContext,
			BaseSessionData sessionData) {
		
		AaEventConditionResult result = new AaEventConditionResult();
		AaSessionData session = (AaSessionData)sessionData;
		if (session == null)
			return null;

		if (session.getSelectedTrx() != null && session.getSelectedTrx().equalsIgnoreCase(AaSessionData.POLICY_ADD))
			result.setVisible(true);
		else
			result.setVisible(false);

        return result;
	}
}