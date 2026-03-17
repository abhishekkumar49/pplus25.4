package com.csc.fsg.life.webapp.bw.formulabuilder;

import com.csc.fsg.life.bw.formulabuilder.bo.Formula;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.bw.common.FormulaBuilderSessionData;
import com.csc.fsg.life.webapp.bw.common.FormulaState;
import com.csc.fsg.life.webapp.common.BaseSessionData;
import com.csc.fsg.life.webapp.event.BWEventConditionHandler;
import com.csc.fsg.life.webapp.event.BWEventConditionResult;
import com.csc.fsg.life.webapp.event.BaseEventConditionHandler;

/**
 *	Common Event condition handler for Formula Builder Variable Definition/Declaration pages
 */
public class FormulaBuilderVariableEventConditionHandler extends BaseEventConditionHandler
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
        FormulaBuilderSessionData formulaSessData = ((BWSessionData) sessionData).getFormulaSessionData();
    	// Get the View's state from the cache.
        result.setEnabled(false);
		if(formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId()) != null) {
			FormulaState formulaState =  formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
			Formula formula = formulaState.getFormula();
			   if(formula!= null && formula.getVariable()!= null && formula.getVariable().getVariable_data()!=null) {
		        	if(formula.getVariable().getVariable_data().length > 0)
		        		result.setEnabled(true);
		        }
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
        result.setVisible(true);

        return result;
	}
}