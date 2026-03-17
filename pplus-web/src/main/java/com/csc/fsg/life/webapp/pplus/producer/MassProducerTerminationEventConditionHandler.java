package com.csc.fsg.life.webapp.pplus.producer;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.common.BaseSessionData;
import com.csc.fsg.life.webapp.event.BaseEventConditionHandler;
import com.csc.fsg.life.webapp.event.PPlusEventConditionHandler;
import com.csc.fsg.life.webapp.event.PPlusEventConditionResult;

/* Modifications: ENH1271 */

/**
 *	Event condition handler for Mass Producer Termination page
 */
public class MassProducerTerminationEventConditionHandler extends BaseEventConditionHandler
    implements PPlusEventConditionHandler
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
    public PPlusEventConditionResult isEventEnabled(UserContext userContext, BaseSessionData sessionData)
    {
        PPlusEventConditionResult result = new PPlusEventConditionResult();

        // get current user context
        PPlusUserContext context = (PPlusUserContext)userContext;
        
        if (context.isMassPolicyProducerOfficeFromPending_ErrorEvent() || context.isMassSuperiorFromPending_ErrorEvent()
        		|| context.isMailingFromPending_ErrorEvent() || context.isAllAlphaSearchPerformed()
        		|| context.isIndividualAlphaSearchPerformed() || context.isOfficeAlphaSearchPerformed()
        		|| context.isCorporateAlphaSearchPerformed()){
            result.setEnabled(false);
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
     * @see PPlusEventConditionResult
     * @return  result that is used to determine if the navigation
     *          item should be visible.
     */
	public PPlusEventConditionResult isEventVisible(UserContext userContext,
			BaseSessionData sessionData) {
        PPlusEventConditionResult result = new PPlusEventConditionResult();
        result.setVisible(true);

        return result;
	}
}