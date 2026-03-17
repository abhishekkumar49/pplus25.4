package com.csc.fsg.life.webapp.pplus.portal.common;

import com.csc.fsg.life.pplus.portal.context.PPlusPortalUserContext;
import com.csc.fsg.life.webapp.common.BaseSessionData;
import com.csc.fsg.life.webapp.pplus.portal.iconbar.PPlusIconBarState;
import com.csc.fsg.life.webapp.pplus.portal.session.NavigationHistory;
import com.csc.fsg.life.webapp.pplus.portal.summarybar.PPlusSummaryBar;
import com.csc.fsg.life.webapp.util.FacesUtils;


public class PPlusSessionData extends BaseSessionData {

    private SummaryBarViewHelper sbvh;
    private NavigationHistory navigationHistory = null;
    
	public boolean isLoggedIn() {
		return (getUserContext().getUserId() != null);
	}
	
	// Current state of buttons in the icon bar 
	private PPlusIconBarState iconBarState = null;


	private void clearSession(PPlusPortalUserContext userContext) {
		userContext.clearContext();
		FacesUtils.removeSessionAttribute("quickTabValues");
		
	}
	
	/**
	   Initialize context to a general state for showing Company Code.
	**/
	public void initGeneral()
	{                   
		// Clear out any current state.
		//clearCurrentSearch();

		// Setup new state
		PPlusPortalUserContext userContext = (PPlusPortalUserContext)getUserContext();
		clearSession(userContext);
		userContext.setMode(PPlusPortalUserContext.MODE_GENERAL);

		PPlusSummaryBar pplusSummaryBar = new PPlusSummaryBar();
		SummaryBarViewHelper summaryBar = pplusSummaryBar.buildSummaryBar(userContext);
		summaryBar.setSummaryMode(SummaryBarViewHelper.MODE_GENERAL);        
		setSummaryBarViewHelper(summaryBar);
	}	
	
	
    public SummaryBarViewHelper getSummaryBarViewHelper() { return sbvh; }
    
    public void setSummaryBarViewHelper( SummaryBarViewHelper inSbvh ) { sbvh = inSbvh; }

	
	/**
	 * @return Current value of the property <em>navigationHistory</em>.
	 */
	public NavigationHistory getNavigationHistory()
	{
		return navigationHistory;
	}

	/**
	 * @param navigationHistory 
	 *        New value of the property <em>navigationHistory</em>.
	 */
	public void setNavigationHistory(NavigationHistory navigationHistory)
	{
		navigationHistory.setSessionData(this);
		this.navigationHistory = navigationHistory;
	}
	
	/**
	 * Get the iconbar state.
	 * @return the iconbar state.
	 * @see setIconBarState
	 */
	public PPlusIconBarState getIconBarState()
	{
		return iconBarState;
	}

	
	/**
	 * Set the iconbar state.
	 * @param iconBarState the new iconbar state.
	 * @see getIconBarState
	 */
	public void setIconBarState(PPlusIconBarState iconBarState)
	{
		this.iconBarState = iconBarState;
	}
}