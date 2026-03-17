package com.csc.fsg.life.webapp.pplus.search;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.common.BaseSessionData;
import com.csc.fsg.life.webapp.event.BaseEventConditionHandler;
import com.csc.fsg.life.webapp.event.PPlusEventConditionHandler;
import com.csc.fsg.life.webapp.event.PPlusEventConditionResult;

/* Modifications: PPLUS-1412 */

/**
 *	Event condition handler for Detailed Search page
 */
public class DetailedSearchEventConditionHandler extends BaseEventConditionHandler
    implements PPlusEventConditionHandler
{

	/**
     * Method used when rendering navigation items.  If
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
        
        if(context.isMassOfficeFromPending_ErrorEvent() || 
        		context.isMassSuperiorFromPending_ErrorEvent() 
        		|| context.isMailingFromPending_ErrorEvent()){
            result.setEnabled(false);
            result.setMessage("");
        } else if(context.isAllAlphaSearchPerformed() || context.isIndividualAlphaSearchPerformed() 
        		|| context.isOfficeAlphaSearchPerformed() || context.isCorporateAlphaSearchPerformed()){
            result.setEnabled(false);
        }else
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
	public PPlusEventConditionResult isEventVisible(UserContext userContext,
			BaseSessionData sessionData) {
        PPlusEventConditionResult result = new PPlusEventConditionResult();
        // get current user context
        PPlusUserContext context = (PPlusUserContext)userContext;
        if(context.isAllAlphaSearchPerformed() || context.isIndividualAlphaSearchPerformed() 
        		|| context.isOfficeAlphaSearchPerformed() || context.isCorporateAlphaSearchPerformed()){
            result.setVisible(false);
        }else
        	result.setVisible(true);

        return result;
	}
}