package com.csc.fsg.life.webapp.bw.navigation;

import java.util.Iterator;
import java.util.List;

import jakarta.faces.context.FacesContext;

import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.bw.common.FormulaBuilderSessionData;
import com.csc.fsg.life.webapp.bw.common.FormulaState;
import com.csc.fsg.life.webapp.event.BWEventConditionHandler;
import com.csc.fsg.life.webapp.event.BWEventConditionResult;
import com.csc.fsg.life.webapp.navigation.NavigationBackingBean;
import com.csc.fsg.life.webapp.navigation.NavigationHierarchy;
import com.csc.fsg.life.webapp.navigation.NavigationItem;
import com.csc.fsg.life.webapp.util.FacesUtils;

/**
 **/
public class BWNavigationBackingBean extends NavigationBackingBean
{

    private NavigationHierarchy mainNavigationHierarchy					= null;
    private NavigationHierarchy planNavigationHierarchy 				= null;
    private NavigationHierarchy tableNavigationHierarchy 				= null;
    private NavigationHierarchy formulaBuilderNavigationHierarchy    	= null;
    private NavigationHierarchy planExtractNavigationHierarchy			= null;
    
    public NavigationHierarchy getMainNavigationHierarchy()
    {
    	if(mainNavigationHierarchy == null)
    		mainNavigationHierarchy = (NavigationHierarchy)getBean("mainNavigationHierarchy"); 
        return mainNavigationHierarchy;
    }
    
    public NavigationHierarchy getPlanNavigationHierarchy()
    {
    	if(planNavigationHierarchy == null)
    		planNavigationHierarchy = (NavigationHierarchy)getBean("planNavigationHierarchy"); 
        return planNavigationHierarchy;
    }
    
    public NavigationHierarchy getTableNavigationHierarchy()
    {
    	if(tableNavigationHierarchy == null)
    		tableNavigationHierarchy = (NavigationHierarchy)getBean("tableManagementNavigationHierarchy"); 
        return tableNavigationHierarchy;
    }
    
    public NavigationHierarchy getFormulaBuilderNavigationHierarchy()
    {
    	if(formulaBuilderNavigationHierarchy == null)
    		formulaBuilderNavigationHierarchy = (NavigationHierarchy)getBean("formulaBuilderNavigationHierarchy"); 
        return formulaBuilderNavigationHierarchy;
    }
    
    public NavigationHierarchy getPlanExtractNavigationHierarchy()
    {
    	if(planExtractNavigationHierarchy == null)
    		planExtractNavigationHierarchy = (NavigationHierarchy)getBean("planExtractNavigationHierarchy"); 
        return planExtractNavigationHierarchy;
    }
    
    /**
     * Determine the navigation hierarchy to display based on
     * the context of the user's session.
     */
    protected NavigationHierarchy determineHierarchy()
    {
		BWUserContext userContext = (BWUserContext)getUserContext();
		if (userContext == null)
			return null;

		// this will re-validate the user permissions
		setInitialized(false);
		int mode = userContext.getMode();
		
		if (mode == BWUserContext.MODE_PLAN){
			NavigationHierarchy planNav = getPlanNavigationHierarchy(); 
			planNav.setRefreshRequired(true);
			return planNav;
		}
		if (mode == BWUserContext.MODE_TABLE_MGMT){
			NavigationHierarchy mainNav = getTableNavigationHierarchy(); 
			mainNav.setRefreshRequired(true);
			return mainNav;
		}
		if (mode == BWUserContext.MODE_GENERAL){
			NavigationHierarchy mainNav = getMainNavigationHierarchy(); 
			mainNav.setRefreshRequired(true);
			return mainNav;
		}
		if (mode == BWUserContext.MODE_FORMULA_BUILDER){
			NavigationHierarchy formulaNav = getFormulaBuilderNavigationHierarchy();
			formulaNav.setRefreshRequired(true);
			if(((BWSessionData) getSessionData()).getFormulaSessionData().getEventTriggered() != FormulaBuilderSessionData.NO_EVENT) {
				// Update the navigation items according to the triggered event.
				updateFormulaBuilderNavigationItems(formulaNav);
				// After updating the navigation items, reset the event to default.
				((BWSessionData) getSessionData()).getFormulaSessionData().setEventTriggered(FormulaBuilderSessionData.NO_EVENT);
			} else if ((String) FacesUtils.getRequestValue("navForm:selectedNavItem") != null) { 
				// If user has clicked any navigation item, then set the Id of the parent
				// of the selected navigation item as the current Formula Id.
				setSelectedFormulaId(formulaNav);
			} else {
				// Page is reloaded due to the invocation of an event.
				selectCurrentFormulaNavigationItem(formulaNav);
			}
			disabledFormulaNavigationItems(formulaNav);
			return formulaNav;
		}
		if (mode == BWUserContext.MODE_PLAN_EXTRACT){
			NavigationHierarchy mainNav = getPlanExtractNavigationHierarchy(); 
			mainNav.setRefreshRequired(true);
			return mainNav;
		}
		if (userContext.isLoggedIn()){
			NavigationHierarchy mainNav = getMainNavigationHierarchy(); 
			mainNav.setRefreshRequired(true);
			return mainNav;
		}
		else
			return null;
    }

	/**
	 * determine if matching item found is null or not
	 * 
	 * @param matchingItem
	 * @return
	 */
    protected boolean isMatchingItemValid(NavigationItem matchingItem) {
		if(matchingItem!=null){
			FacesUtils.setSessionAttribute("selectedNavItemUrl", matchingItem.getUrl());
			return true;
		}
		return false;
	}
    
	public void customPermissions(NavigationItem item) {
		UserContext userContext = getUserContext();
		
		BWEventConditionHandler eventCondHandler = (BWEventConditionHandler) item.getEventConditionHandler();
		if (eventCondHandler != null) {
			BWEventConditionResult result = eventCondHandler.isEventVisible(userContext, getSessionData());
			item.setVisible(result.isVisible());
		}
	}
	
	/**
	 * Allows one to override the style specifics for a given tab
	 */
	protected boolean doCustomRender(NavigationItem item, StringBuffer sb, NavigationItem activeItem, int i) {
			return false;
	}
	
	// Update navigation items associated with the Formula Builder pages - Start.
	
	/**
	 * Set the the Formula Id associated with the parent of the selected navigation item.
	 * 
	 * @param navigationHierarchy
	 *            Contains the information of all the navigation items.
	 */
	private void setSelectedFormulaId(NavigationHierarchy navigationHierarchy) {
		// pull selected navigation item from request
		String selectedNavItem = (String) FacesUtils.getRequestValue("navForm:selectedNavItem");
		NavigationItem matchingItem;
		if (selectedNavItem != null) {
			matchingItem = findItemById(navigationHierarchy.getNavigationItems(), selectedNavItem);
			if(matchingItem != null && matchingItem.getParent() != null && matchingItem.getParent().getId() != null)
				((BWSessionData) getSessionData()).getFormulaSessionData().setCurrentFormulaId(matchingItem.getParent().getId());
		}
	}
	
	/**
	 * Finds the NavigationItem with a matching ID.
	 * 
	 * @param items
	 *            List of items to look through.
	 * @param id
	 *            Id of the item to find.)
	 */
	private NavigationItem findItemById(List<NavigationItem> items, String id) {
		Iterator<NavigationItem> itemsItt = items.iterator();
		while (itemsItt.hasNext()) {
			NavigationItem item = itemsItt.next();

			if (id.equals(item.getId()))
				return item;
			else if (item.hasChildren()) {
				NavigationItem childItem = findItemById(item.getChildren(), id);
				if (childItem != null)
					return childItem;
			}
		}

		return null;
	}
	
	/**
	 * Update the list of navigation items associated with the formula builder.
	 * 
	 * @param formulaNav
	 *            Contains the information of all the navigation items.
	 */
	private void updateFormulaBuilderNavigationItems(NavigationHierarchy formulaNav) {
		
		BWSessionData sessionData = (BWSessionData) getSessionData();
		FormulaBuilderSessionData formulaSessData = sessionData.getFormulaSessionData();
		FormulaState formulaState = formulaSessData.getFormulaState(formulaSessData.getCurrentFormulaId());
		
		// All the below events indicates the Main Formula's Tab
		if(formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_CLONED_FORMULA_TO_PLAN 
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_CLONED_TEMPLATE_TO_PLAN
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_NEW_FORMULA_TO_PLAN
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.VIEW_PLAN_FORMULA
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.CREATE_FORMULA_TEMPLATE
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.CLONE_TEMPLATE				
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.RESUSE_FORMULA
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_EXISTING_FORMULA_TO_PLAN) {
			
			if (formulaState != null && formulaState.getFormula() != null)
				updateMainFormulaNavigationItem(formulaState.getFormula().getId(), formulaState.getFormula().getLabel(),
						formulaNav.getNavigationItems());
			
		} else if(formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_NEW_FORMULA_TO_TABLE
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.VIEW_SUB_FORMULA
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_SUB_FORMULA
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.VIEW_ENTRIES_FORMULA
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.VIEW_TABLE_FORMULA) {
			// Create new Tab corresponding to a Sub Formula or if the tab already
			// exists, set visible property to true to make it visible and active.
			if(formulaState != null && formulaState.getFormula() != null) {
				if(!itemExist(formulaState.getFormula().getId(), formulaNav)){
					createNewNavigationItem(formulaState.getFormula().getId(), formulaState.getFormula().getLabel(), formulaNav.getNavigationItems());
				}
			}
		} else if (formulaSessData.getEventTriggered() == FormulaBuilderSessionData.SAVE_OR_CLOSE_SUB_FORMULA
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.SAVE_OR_CLOSE_ENTRIES_FORMULA
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.SAVE_TABLE_FORMULA
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.CLOSE_TABLE_FORMULA) {
			String formulaId = formulaState.getFormula().getId();
			for (int i = 0; i < formulaNav.getNavigationItems().size(); i++) {
				NavigationItem item = formulaNav.getNavigationItems().get(i);
				// Display the parent Formula tab which is now the current Formula. 
				if (item.getId().equals(formulaId)) {
					if(item.getChildren().size() > 0) {
						for (int j = 0; j < item.getChildren().size(); j++) {
							NavigationItem childItem = item.getChildren().get(j);
							// General page.
							if (childItem.getLabel().contains("General")
									&& formulaSessData.getEventTriggered() == FormulaBuilderSessionData.SAVE_OR_CLOSE_SUB_FORMULA)
								FacesUtils.setRequestAttribute("navForm:selectedNavItem",childItem.getId());
							// Definition page.
							else if (childItem.getLabel().contains("Definition")
									&& formulaSessData.getEventTriggered() == FormulaBuilderSessionData.SAVE_OR_CLOSE_ENTRIES_FORMULA)
								FacesUtils.setRequestAttribute("navForm:selectedNavItem", childItem.getId());
							// Table page.
							else if (childItem.getLabel().contains("Table")
									&& (formulaSessData.getEventTriggered() == FormulaBuilderSessionData.SAVE_TABLE_FORMULA 
											|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.CLOSE_TABLE_FORMULA))
								FacesUtils.setRequestAttribute("navForm:selectedNavItem", childItem.getId());
						}
					} else
					      FacesUtils.setRequestAttribute("navForm:selectedNavItem", item.getId());
				} // Hide the currently saved Sub Formula tab. 
				else if (item.getId().equals(formulaState.getCurrentSubFormulaId())) {
					item.setVisible(false);
				}
			}
		} else if(formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_TABLE
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_EXISTING_FORMULA_TO_TABLE
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_CLONED_TEMPLATE_TO_TABLE
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_CLONED_FORMULA_TO_TABLE
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_ORIGINAL_FORMULA_TO_TABLE
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.CANCEL_EXISTING_FORMULA_TO_TABLE
				|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.SAVE_OR_CANCEL_TABLE) {
			String formulaId = formulaSessData.getCurrentFormulaId();
			for (int i = 0; i < formulaNav.getNavigationItems().size(); i++) {
				NavigationItem item = formulaNav.getNavigationItems().get(i);
				if (item.getId().equals(formulaId)) {
					if(item.getChildren().size() > 0) {
						for (int j = 0; j < item.getChildren().size(); j++) {
							NavigationItem childItem = item.getChildren().get(j);
							// Search page.
							if (childItem.getLabel().contains("Search") 
									&& formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_EXISTING_FORMULA_TO_TABLE)
								FacesUtils.setRequestAttribute("navForm:selectedNavItem",childItem.getId());
							// Table page.
							else if (childItem.getLabel().contains("Table")
									&& (formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_TABLE
											|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.CANCEL_EXISTING_FORMULA_TO_TABLE
											|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_CLONED_TEMPLATE_TO_TABLE
											|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_CLONED_FORMULA_TO_TABLE 
											|| formulaSessData.getEventTriggered() == FormulaBuilderSessionData.ASSIGN_ORIGINAL_FORMULA_TO_TABLE))
								FacesUtils.setRequestAttribute("navForm:selectedNavItem", childItem.getId());
							 // General page.
							else if (childItem.getLabel().contains("General") 
									&& formulaSessData.getEventTriggered() == FormulaBuilderSessionData.SAVE_OR_CANCEL_TABLE)
								FacesUtils.setRequestAttribute("navForm:selectedNavItem",childItem.getId());
						}
					} else
					      FacesUtils.setRequestAttribute("navForm:selectedNavItem", item.getId());
				} 
			}
		} else if (formulaSessData.getEventTriggered() == FormulaBuilderSessionData.UPDATE_FORMULA_NAME) {
			if (formulaState != null && formulaState.getFormula() != null)
				updateFormulaNavigationItemLabel(formulaState.getFormula().getId(), formulaState.getFormula().getLabel(),
						formulaNav.getNavigationItems());

		}
	}
	
	/**
	 * Update the existing navigation item corresponding to a Formula.
	 * 
	 * @param formulaId
	 *            ID of the Formula.
	 * @param formulaName
	 *            Name of the Formula.
	 * @param navItems
	 *            List of all the navigation items.
	 */
	private void updateMainFormulaNavigationItem(String formulaId, String formulaName,
			List<NavigationItem> navItems) {
		
		NavigationItem item = navItems.get(0);
		if (formulaId != null && !formulaId.equals(""))
			item.setId(formulaId);
		if (formulaName != null && !formulaName.equals(""))
			item.setLabel(formulaName);
		FacesUtils.setRequestAttribute("navForm:selectedNavItem", item.getId());
	}
	
	/**
	 * Update the selected navigation item label.
	 * 
	 * @param formulaId
	 *            ID of the Formula.
	 * 
	 * @param formulaName
	 *            Name of the Formula.
	 * @param navItems
	 *            List of all the navigation items.
	 */
	private void updateFormulaNavigationItemLabel(String formulaId, String formulaName, List<NavigationItem> navItems) {
		for (int i = 0; i < navItems.size(); i++) {
			NavigationItem item = navItems.get(i);
			if (item.getId().equals(formulaId)) {
				if (formulaName != null && !formulaName.equals("")) {
					item.setLabel(formulaName);
					FacesUtils.setRequestAttribute("navForm:selectedNavItem", item.getId());
					break;
				}
			}
		}
	}
	
	/**
	 * Create new navigation item corresponding to a Formula.
	 * 
	 * @param formulaId
	 *            ID of the Formula..
	 * @param formulaName
	 *            Name of the Formula.
	 * @param navItems
	 *            List of all the navigation items.
	 */
	private void createNewNavigationItem(String formulaId, String formulaName,
			List<NavigationItem> navItems) {
		
		NavigationItem item = navItems.get(0);
		NavigationItem newItem = new NavigationItem();
		newItem.setId(formulaId);
		if(formulaName == null || formulaName.trim().equals(""))
			newItem.setLabel(item.getLabel());
		else
			newItem.setLabel(formulaName);
		newItem.setBusinessEventType(item.getBusinessEventType());
		newItem.setUrl(item.getUrl());
		
		for (int i = 0; i < item.getChildren().size(); i++) {
			NavigationItem childItem = item.getChildren().get(i);
			NavigationItem newChildItem = new NavigationItem();
			newChildItem.setId(formulaId + ":" + childItem.getId());
			newChildItem.setLabel(childItem.getLabel());
			newChildItem.setBusinessEventType(childItem.getBusinessEventType());
			newChildItem.setUrl(childItem.getUrl());
			newChildItem.setEventConditionHandler(childItem.getEventConditionHandler());
			newChildItem.setEnabled(childItem.isEnabled());
			newItem.addChild(newChildItem);
		}
		navItems.add(newItem);
		// Set the new item as the selected item in the request attribute.
		FacesUtils.setRequestAttribute("navForm:selectedNavItem", newItem.getId());
	}
	
	/**
	 * Check whether the item associated with the current formula exists in the
	 * navigation item list.
	 * 
	 * @param formulaId
	 *            ID of the Formula.
	 * @param formulaNav
	 *            Contains the list of all the navigation items.
	 * @return <code>true</code> if the navigation item exists, otherwise
	 *         <code>false</code>.
	 */
	private boolean itemExist(String formulaId, NavigationHierarchy formulaNav) {
		boolean isExist = false;
		for (int i = 0; i < formulaNav.getNavigationItems().size(); i++) {
			NavigationItem item = formulaNav.getNavigationItems().get(i);
			if (item.getId().equals(formulaId)) {
				item.setVisible(true);
				isExist = true;
				FacesUtils.setRequestAttribute("navForm:selectedNavItem", item.getId());
				break;
			}
		}
		return isExist;
	}
	
	/**
	 * Select the navigation item associated with the currently selected
	 * Formula.
	 * 
	 * @param formulaNav
	 */
	private void selectCurrentFormulaNavigationItem(
			NavigationHierarchy formulaNav) {
		String currentViewURL = FacesContext.getCurrentInstance().getViewRoot().getViewId();
		// Could have the same view URL for the multiple Formula navigation
		// items, so need to find the current Formula navigation item and
		// select its child item having the same URL as of the currently selected view.
		if(currentViewURL != null) {
			FormulaBuilderSessionData formulaSessData = ((BWSessionData) getSessionData()).getFormulaSessionData();
			for (int i = 0; i < formulaNav.getNavigationItems().size(); i++) {
				NavigationItem item = formulaNav.getNavigationItems().get(i);
				if (item.getId().equals(formulaSessData.getCurrentFormulaId())) {
					for (int j = 0; j < item.getChildren().size(); j++) {
						NavigationItem childItem = item.getChildren().get(j);
						if (scrubUrl(childItem.getUrl()).equals(scrubUrl(currentViewURL))) {
							FacesUtils.setRequestAttribute("navForm:selectedNavItem", childItem.getId());
							break;
						}
					}
				}
			}
		}
	}
	
	/**
	 * Remove any URL parameters and extension from the URL to a get a proper
	 * prefix.
	 */
	private String scrubUrl(String url) {
		if (url == null)
			return "";
		int dotIdx = url.indexOf('.');
		if (dotIdx > 0)
			return url.substring(0, dotIdx);
		return url;
	}
	
	/**
	 * Enabled the navigation item associated with the current formula and
	 * disabled rest of the navigation items associated with other formulas.
	 * 
	 * @param formulaNav
	 */
	private void disabledFormulaNavigationItems(NavigationHierarchy formulaNav) {
		if (formulaNav.getNavigationItems() != null && formulaNav.getNavigationItems().size() >= 1) {
			String currentFrmlaId = ((BWSessionData) getSessionData()).getFormulaSessionData().getCurrentFormulaId();
			for (NavigationItem item : formulaNav.getNavigationItems()) {
				if (item.getId().equals(currentFrmlaId))
					item.setEnabled(true);
				else
					item.setEnabled(false);
			}
		}
	}
	// Update navigation items associated with the Formula Builder pages - End.
}
