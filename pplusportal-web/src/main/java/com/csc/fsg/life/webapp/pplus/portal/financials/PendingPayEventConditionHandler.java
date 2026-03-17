package com.csc.fsg.life.webapp.pplus.portal.financials;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.portal.arch.bo.ProducerList;
import com.csc.fsg.life.pplus.portal.context.PPlusPortalUserContext;
import com.csc.fsg.life.webapp.common.BaseSessionData;
import com.csc.fsg.life.webapp.event.BaseEventConditionHandler;
import com.csc.fsg.life.webapp.pplus.portal.event.PPlusPortalEventConditionHandler;
import com.csc.fsg.life.webapp.pplus.portal.event.PPlusPortalEventConditionResult;

/**
 *	Event condition handler for Producer Agreement page
 */
public class PendingPayEventConditionHandler extends BaseEventConditionHandler
	implements PPlusPortalEventConditionHandler {

	
	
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
	    public PPlusPortalEventConditionResult isEventEnabled(UserContext userContext, BaseSessionData sessionData)
	    {
	        PPlusPortalEventConditionResult result = new PPlusPortalEventConditionResult();

	        // get current user context
	        PPlusPortalUserContext context = (PPlusPortalUserContext)userContext;

			ProducerList producer = context.getProducerList();
			if (producer == null) 
				return result;
			if(context.isProductCodeDefault()){
					//isProdAdjFromPending_ErrorEvent()){
	            result.setEnabled(false);
	            result.setMessage("Pending/Error Events Update Trx: Producer Adjustments");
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
		public PPlusPortalEventConditionResult isEventVisible(UserContext userContext,
				BaseSessionData sessionData) {
	        PPlusPortalEventConditionResult result = new PPlusPortalEventConditionResult();
	        result.setVisible(true);

	        return result;
		}
	}

