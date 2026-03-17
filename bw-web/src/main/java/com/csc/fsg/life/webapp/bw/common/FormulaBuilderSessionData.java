package com.csc.fsg.life.webapp.bw.common;

import java.util.HashMap;
import java.util.Map;

import com.csc.fsg.life.bw.formulabuilder.bo.FormulaBuilderInfo;
import com.csc.fsg.life.bw.plan.bo.PlanInfo;

/** Maintains all the data in a session corresponding to a Main formula **/
public class FormulaBuilderSessionData {
	
	public static final int NO_EVENT     	   				   	   		= 0;
	public static final int CREATE_FORMULA_TEMPLATE     	   			= 1;
	public static final int CLONE_TEMPLATE	   					   		= 2;
	public static final int RESUSE_FORMULA	   					   		= 3;
	public static final int VIEW_PLAN_FORMULA 	   				   		= 4;
	public static final int ASSIGN_FORMULA_TO_PLAN 	       				= 5;
	public static final int ASSIGN_CLONED_FORMULA_TO_PLAN 	       		= 6;
	public static final int ASSIGN_CLONED_TEMPLATE_TO_PLAN	   	   		= 7;
	public static final int ASSIGN_NEW_FORMULA_TO_PLAN   		   		= 8;
	public static final int VIEW_SUB_FORMULA	   				   		= 9;
	public static final int ASSIGN_SUB_FORMULA	   				   		= 10;
	public static final int SAVE_OR_CLOSE_SUB_FORMULA	   		   		= 11;
	public static final int VIEW_ENTRIES_FORMULA	   			   		= 12;
	public static final int SAVE_OR_CLOSE_ENTRIES_FORMULA	   	   		= 13;
	public static final int ASSIGN_TABLE	   				   	  	 	= 14;
	public static final int SAVE_OR_CANCEL_TABLE	   		   	   		= 15;
	public static final int VIEW_TABLE_FORMULA 					   		= 16;
	public static final int SAVE_TABLE_FORMULA	   		   				= 17;
	public static final int CLOSE_TABLE_FORMULA	   		   				= 18;
	public static final int ASSIGN_EXISTING_FORMULA_TO_TABLE	   		= 19;
	public static final int ASSIGN_CLONED_FORMULA_TO_TABLE	   		    = 20;
	public static final int ASSIGN_CLONED_TEMPLATE_TO_TABLE   	        = 21;
	public static final int ASSIGN_ORIGINAL_FORMULA_TO_TABLE	        = 22;
	public static final int ASSIGN_NEW_FORMULA_TO_TABLE	   		  		= 23;
	public static final int CANCEL_EXISTING_FORMULA_TO_TABLE			= 24;
	public static final int UPDATE_FORMULA_NAME	   				   		= 25;
	public static final int ASSIGN_EXISTING_FORMULA_TO_PLAN 	       	= 26;
	

	
	/** Cache the view state corresponding to a Formula **/
    private Map<String, FormulaState> cacheFormulaState = new HashMap<String, FormulaState>();
    
	private String currentFormulaId;
	private String mainFormulaId;
	private FormulaBuilderInfo currentFormulaInfo;
	/** Store the Plan Info */
	private PlanInfo planInfo;
	private Map<String, Object> searchViewState;
	
	/**
	 * Indicates the Event triggered which is needed for updating the formula
	 * builder navigation items based on the triggered event.
	 **/
	private int eventTriggered;
	
	/**
	 * @return the currentFormulaInfo
	 */
	public FormulaBuilderInfo getCurrentFormulaInfo() {
		return currentFormulaInfo;
	}

	/**
	 * @param currentFormulaInfo the currentFormulaInfo to set
	 */
	public void setCurrentFormulaInfo(FormulaBuilderInfo currentFormulaInfo) {
		this.currentFormulaInfo = currentFormulaInfo;
	}
	
	/**
	 * @return the planInfo
	 */
	public PlanInfo getPlanInfo() {
		return planInfo;
	}

	/**
	 * @param planInfo the planInfo to set
	 */
	public void setPlanInfo(PlanInfo planInfo) {
		this.planInfo = planInfo;
	}
	
	/**
	 * @return the searchViewState
	 */
	public Map<String, Object> getSearchViewState() {
		return searchViewState;
	}

	/**
	 * @param searchViewState the searchViewState to set
	 */
	public void setSearchViewState(Map<String, Object> searchViewState) {
		this.searchViewState = searchViewState;
	}

	/**
	 * @return the eventTriggered
	 */
	public int getEventTriggered() {
		return eventTriggered;
	}

	/**
	 * @param eventTriggered the eventTriggered to set
	 */
	public void setEventTriggered(int eventTriggered) {
		this.eventTriggered = eventTriggered;
	}
	
	/**
	 * @return the currentFormulaId
	 */
	public String getCurrentFormulaId() {
		return currentFormulaId;
	}
	
	/**
	 * @param currentFormulaId the currentFormulaId to set
	 */
	public void setCurrentFormulaId(String formulaId) {
		currentFormulaId = formulaId;
	}
	
	/**
	 * @return the mainFormulaId
	 */
	public String getMainFormulaId() {
		return mainFormulaId;
	}
	
	/**
	 * @param mainFormulaId
	 *            the mainFormulaId to set
	 */
	public void setMainFormulaId(String formulaId) {
		mainFormulaId = formulaId;
	}
	
	/**
	 * Retrieve the Formula state from the cache.
	 * 
	 * @param FormulaId
	 *            ID of the Formula whose state needs to be retrieved.
	 * 
	 * @return Object which contains the Formula State.
	 */
	public FormulaState getFormulaState(String formulaId) {
		if (formulaId != null && !formulaId.equals(""))
			return cacheFormulaState.get(formulaId);
		return null;
	}
	
	/**
	 * Cache the Formula State.
	 * 
	 * @param FormulaId
	 *            ID of the Formula whose state needs to be cached.
	 * @param FormulaState
	 *            Object which contains the Formula State.
	 */
	public void cacheFormulaState(String formulaId, FormulaState state) {
		if (formulaId != null && !formulaId.equals("")) {
			cacheFormulaState.put(formulaId, state);
		}
	}
	
	/**
	 * @return <code>true</code> if the current Formula is the Main Formula,
	 *         otherwise <code>false</code>.
	 */
	public boolean isMainFormula() {
		if (mainFormulaId != null && currentFormulaId != null) {
			if (mainFormulaId.equals(currentFormulaId))
				return true;
			else
				return false;
		}
		return false;
	}
	
}