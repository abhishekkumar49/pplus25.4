package com.csc.fsg.life.webapp.bw.plan;

import com.csc.fsg.life.bw.plan.bo.PlanInfo;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.webapp.common.BaseSessionData;
import com.csc.fsg.life.webapp.event.BWEventConditionHandler;
import com.csc.fsg.life.webapp.event.BWEventConditionResult;
import com.csc.fsg.life.webapp.event.BaseEventConditionHandler;
import com.csc.fsg.life.webapp.event.EventConditionResult;

/* Modifications: ENH1281 */

/**
 *	Event condition handler for Additional Constraints page
 */
public class AdditionalConstraintsEventConditionHandler extends BaseEventConditionHandler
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
		/* BWUserContext context = (BWUserContext)userContext;
		PlanInfo planInfo = context.getPlanInfo();
		
		if (planInfo != null && planInfo.getPlanType() !=null) {
			if (planInfo.getPlanType().equals("surr") // Plan Type is Asset Base
					|| planInfo.getPlanType().equals("prm")   // Plan Type is Premium
					|| planInfo.getPlanType().equals("premg") // Plan Type is Premium (Generic)
					|| planInfo.getPlanType().equals("plcy")  // Plan Type is Production (Policy Count)
					|| planInfo.getPlanType().equals("fplcy") // Plan Type is Production (Volume)
					|| planInfo.getPlanType().equals("sles")) // Plan Type is Sales Contest	
					{
						if (planInfo.getAgentDetailLevel() != null && ! planInfo.getAgentDetailLevel().trim().equals("")) {
							if (planInfo.getAgentDetailLevel().equals("all_acr"))
								result.setEnabled(true);
							else 
								disable(result,planInfo);
						} else 
							disable(result,planInfo);
					} else if(planInfo.getPlanType().equalsIgnoreCase("cvrg") 	// Plan Type is Coverage (Count)
							|| planInfo.getPlanType().equalsIgnoreCase("ccvrg") // Plan Type is Coverage (Cash Val)
							|| planInfo.getPlanType().equalsIgnoreCase("fcvrg"))// Plan Type is Coverage (Face Amt)
						{
						if (planInfo.getSourceInfoFlowInd() != null && planInfo.getSourceInfoFlowInd().equalsIgnoreCase("yes")){
							if (planInfo.getAgentDetailLevel() != null && ! planInfo.getAgentDetailLevel().trim().equals("")) {
								if (planInfo.getAgentDetailLevel().equals("all_acr"))
									result.setEnabled(true);
								else 
									disableFlowBased(result,planInfo);
							} 
							else 
								disableFlowBased(result,planInfo);
					}
			}
		}*/
		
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
		/*BWUserContext context = (BWUserContext)userContext;
        PlanInfo planInfo = context.getPlanInfo();
		
		if (planInfo != null && planInfo.getPlanType() !=null) {
			if (planInfo.getPlanType().equals("surr") // Plan Type is Asset Base
					|| planInfo.getPlanType().equals("prm")   // Plan Type is Premium
					|| planInfo.getPlanType().equals("premg") // Plan Type is Premium (Generic)
					|| planInfo.getPlanType().equals("plcy")  // Plan Type is Production (Policy Count)
					|| planInfo.getPlanType().equals("fplcy") // Plan Type is Production (Volume)
					|| planInfo.getPlanType().equals("sles")) // Plan Type is Sales Contest	
					{
						if (planInfo.getAgentDetailLevel() != null && ! planInfo.getAgentDetailLevel().trim().equals("")) {
							if (planInfo.getAgentDetailLevel().equals("all_acr"))
								result.setEnabled(true);
							else
								disable(result,planInfo);
						} else 
							disable(result,planInfo);
					} else if(planInfo.getPlanType().equalsIgnoreCase("cvrg") 	// Plan Type is Coverage (Count)
							|| planInfo.getPlanType().equalsIgnoreCase("ccvrg") // Plan Type is Coverage (Cash Val)
							|| planInfo.getPlanType().equalsIgnoreCase("fcvrg"))// Plan Type is Coverage (Face Amt)
						{
						if (planInfo.getSourceInfoFlowInd() != null &&planInfo.getSourceInfoFlowInd().equalsIgnoreCase("yes")){
							if (planInfo.getAgentDetailLevel() != null && ! planInfo.getAgentDetailLevel().trim().equals("")) {
								if (planInfo.getAgentDetailLevel().equals("all_acr"))
									result.setEnabled(true);
								else
									disableFlowBased(result,planInfo);
							} 
							else 
								disableFlowBased(result,planInfo);
					}
			}
		}*/
		
        return result;
	}
	
	/*
	 * To disable the tab on basis of plan type
	 */
	public void disable(BWEventConditionResult result,PlanInfo planInfo) {
		result.setEnabled(false);
		result.setMessage("Tab has been disabled as selected Plan Type is " + planInfo.getPlanTypeLabel());
	}
	
	/*
	 * To disable the tab on basis of plan type and flow indicator
	 */
	public void disableFlowBased(BWEventConditionResult result,PlanInfo planInfo) {
		result.setEnabled(false);
		result.setMessage("Tab has been disabled as selected Plan Type is " + planInfo.getPlanTypeLabel() + "and the plan is not Flow Based");
	}
}

