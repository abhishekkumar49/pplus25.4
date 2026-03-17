package com.csc.fsg.life.webapp.bw.common;

import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaBuilderInfo;
import com.csc.fsg.life.bw.plan.bo.PlanInfo;
import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractInfo;
import com.csc.fsg.life.bw.tablemanagement.bo.TableData;
import com.csc.fsg.life.webapp.bw.iconbar.BWIconBarState;
import com.csc.fsg.life.webapp.bw.session.BWNavigationHistory;
import com.csc.fsg.life.webapp.bw.summarybar.BWSummaryBar;
import com.csc.fsg.life.webapp.common.BaseSessionData;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class BWSessionData extends BaseSessionData {

    private SummaryBarViewHelper sbvh;
    private BWNavigationHistory navigationHistory = null;
    private FormulaBuilderSessionData formulaSessionData = null;
    
	public boolean isLoggedIn() {
		return (getUserContext().getUserId() != null);
	}
	
	// Current state of buttons in the icon bar 
	private BWIconBarState iconBarState = null;

	
	private void clearSession(BWUserContext userContext) {
		userContext.clearContext();
		FacesUtils.removeSessionAttribute("quickTabValues");
		/**
		 * clear out the session data related to the Main Formula.
		 */
		formulaSessionData = null;
		/**
		 * clear out the navigation bean so that tab state is defaulted
		 */
		resetNavigationState();
	}
	
	/**
	   Initialize context to a general state for showing Company Code.
	**/
	public void initGeneral()
	{                   
		// Clear out any current state.
		//clearCurrentSearch();

		// Setup new state
		BWUserContext userContext = (BWUserContext)getUserContext();
		clearSession(userContext);
		userContext.setMode(BWUserContext.MODE_GENERAL);

		BWSummaryBar bwSummaryBar = new BWSummaryBar();
		SummaryBarViewHelper summaryBar = bwSummaryBar.buildSummaryBar(userContext);
		summaryBar.setSummaryMode(SummaryBarViewHelper.MODE_GENERAL);        
		setSummaryBarViewHelper(summaryBar);
	}	
	
	/**
	 * Initialize context to the specified Plan.
	 **/
	public void initPlanProduction(PlanInfo planInfo)
	{                   
		// Setup new state
		BWUserContext userContext = (BWUserContext)getUserContext();
		clearSession(userContext);
		userContext.setPlanInfo(planInfo);
		userContext.setMode(BWUserContext.MODE_PLAN);

		BWSummaryBar bwSummaryBar = new BWSummaryBar();
		SummaryBarViewHelper summaryBar = bwSummaryBar.buildSummaryBar(userContext, planInfo);
		summaryBar.setSummaryMode(SummaryBarViewHelper.MODE_PLAN);        
		setSummaryBarViewHelper(summaryBar);
	}
	
	/**
	   Initialize context to the selected Multi Criteria Table.
	**/
	public void initTableInfo(TableData tableData)
	{                   
		// Setup new state
		BWUserContext userContext = (BWUserContext)getUserContext();
		clearSession(userContext);
		userContext.setTableData(tableData);
		userContext.setMode(BWUserContext.MODE_TABLE_MGMT);

		BWSummaryBar bwSummaryBar = new BWSummaryBar();
		SummaryBarViewHelper summaryBar = bwSummaryBar.buildSummaryBar(userContext, tableData);
		summaryBar.setSummaryMode(SummaryBarViewHelper.MODE_TABLE_MGMT);        
		setSummaryBarViewHelper(summaryBar);
	}
		
	/**
	 * Initialize context to the specified Formula.
	 **/
	public void initFormulaBuilder(FormulaBuilderInfo sourceInfo, PlanInfo planInfo)
	{                   
		// Setup new state
		BWUserContext userContext = (BWUserContext)getUserContext();
		clearSession(userContext);
		userContext.setMode(BWUserContext.MODE_FORMULA_BUILDER);
		userContext.setFormulaInfo(sourceInfo);
		setFormulaSessionData(new FormulaBuilderSessionData());
		getFormulaSessionData().setPlanInfo(planInfo);
		
		BWSummaryBar bwSummaryBar = new BWSummaryBar();
		SummaryBarViewHelper summaryBar = bwSummaryBar.buildSummaryBar(userContext, getFormulaSessionData());
		summaryBar.setSummaryMode(SummaryBarViewHelper.MODE_FORMULA_BUILDER);        
		setSummaryBarViewHelper(summaryBar);
	}
	
	/**
	 * Initialize context to the specified Extract.
	 **/
	public void initPlanExtract(PlanExtractInfo planExtractInfo)
	{                   
		// Setup new state
		BWUserContext userContext = (BWUserContext)getUserContext();
		clearSession(userContext);
		userContext.setMode(BWUserContext.MODE_PLAN_EXTRACT);
		userContext.setPlanExtractInfo(planExtractInfo);
		
		BWSummaryBar bwSummaryBar = new BWSummaryBar();
		SummaryBarViewHelper summaryBar = bwSummaryBar.buildSummaryBar(userContext);
		summaryBar.setSummaryMode(SummaryBarViewHelper.MODE_PLAN_EXTRACT);        
		setSummaryBarViewHelper(summaryBar);
	}
	
    public SummaryBarViewHelper getSummaryBarViewHelper() { return sbvh; }
    public void setSummaryBarViewHelper( SummaryBarViewHelper inSbvh ) { sbvh = inSbvh; }
	
	/**
	 * @return Current value of the property <em>navigationHistory</em>.
	 */
	public BWNavigationHistory getNavigationHistory()
	{
		return navigationHistory;
	}

	/**
	 * @param navigationHistory 
	 *        New value of the property <em>navigationHistory</em>.
	 */
	public void setNavigationHistory(BWNavigationHistory navigationHistory)
	{
		navigationHistory.setSessionData(this);
		this.navigationHistory = navigationHistory;
	}
	
	/**
	 * @return Current value of the property <em>formulaSessionData</em>.
	 */
	public FormulaBuilderSessionData getFormulaSessionData()
	{
		return formulaSessionData;
	}

	/**
	 * @param formulaSessionData 
	 *        New value of the property <em>formulaSessionData</em>.
	 */
	public void setFormulaSessionData(FormulaBuilderSessionData formulaSessionData)
	{
		this.formulaSessionData = formulaSessionData;
	}
	
	/**
	 * Get the iconbar state.
	 * @return the iconbar state.
	 * @see setIconBarState
	 */
	public BWIconBarState getIconBarState()
	{
		return iconBarState;
	}

	
	/**
	 * Set the iconbar state.
	 * @param iconBarState the new iconbar state.
	 * @see getIconBarState
	 */
	public void setIconBarState(BWIconBarState iconBarState)
	{
		this.iconBarState = iconBarState;
	}
	
    /**
     * Reset the state of the navigation items.
     */
    private void resetNavigationState()
    {
        FacesUtils.resetManagedBean("NavigationBackingBean");
    }	
}