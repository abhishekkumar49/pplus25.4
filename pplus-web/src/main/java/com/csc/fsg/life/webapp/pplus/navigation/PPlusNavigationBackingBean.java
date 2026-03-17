package com.csc.fsg.life.webapp.pplus.navigation;

/* Modifications : ENH1362 */

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.event.PPlusEventConditionHandler;
import com.csc.fsg.life.webapp.event.PPlusEventConditionResult;
import com.csc.fsg.life.webapp.navigation.NavigationBackingBean;
import com.csc.fsg.life.webapp.navigation.NavigationHierarchy;
import com.csc.fsg.life.webapp.navigation.NavigationItem;
import com.csc.fsg.life.webapp.util.FacesUtils;


/**
 **/
public class PPlusNavigationBackingBean extends NavigationBackingBean
{

    private NavigationHierarchy mainNavigationHierarchy		 		= null;
    private NavigationHierarchy producerNavigationHierarchy 		= null;
    private NavigationHierarchy policyNavigationHierarchy 			= null;
    private NavigationHierarchy organizationNavigationHierarchy 	= null;
    private NavigationHierarchy templateNavigationHierarchy 		= null;
    private NavigationHierarchy taxNavigationHierarchy	 			= null;
    private NavigationHierarchy accountNavigationHierarchy			= null;
    private NavigationHierarchy preCalcHistoryNavigationHierarchy 	= null;
    private NavigationHierarchy miscNavigationHierarchy	 			= null;
    private NavigationHierarchy coreNavigationHierarchy	 			= null;
    private NavigationHierarchy npnNavigationHierarchy	 			= null;
    private NavigationHierarchy crdNavigationHierarchy	 			= null;

    public NavigationHierarchy getMainNavigationHierarchy()
    {
    	if(mainNavigationHierarchy == null)
    		mainNavigationHierarchy = (NavigationHierarchy)getBean("mainNavigationHierarchy"); 
        return mainNavigationHierarchy;
    }
    
    public NavigationHierarchy getProducerNavigationHierarchy()
    {
    	if(producerNavigationHierarchy == null)
    		producerNavigationHierarchy = (NavigationHierarchy)getBean("producerNavigationHierarchy"); 
        return producerNavigationHierarchy;
    }

    public NavigationHierarchy getPolicyNavigationHierarchy()
    {
    	if(policyNavigationHierarchy == null)
    		policyNavigationHierarchy = (NavigationHierarchy)getBean("policyNavigationHierarchy"); 
        return policyNavigationHierarchy;
    }

    public NavigationHierarchy getOrganizationNavigationHierarchy()
    {
    	if(organizationNavigationHierarchy == null)
    		organizationNavigationHierarchy = (NavigationHierarchy)getBean("organizationNavigationHierarchy"); 
        return organizationNavigationHierarchy;
    }
    
    public NavigationHierarchy getTemplateNavigationHierarchy()
    {
    	if(templateNavigationHierarchy == null)
    		templateNavigationHierarchy = (NavigationHierarchy)getBean("templateNavigationHierarchy"); 
        return templateNavigationHierarchy;
    }
    
    public NavigationHierarchy getTaxNavigationHierarchy()
    {
    	if(taxNavigationHierarchy == null)
    		taxNavigationHierarchy = (NavigationHierarchy)getBean("taxNavigationHierarchy"); 
        return taxNavigationHierarchy;
    }
    
	public NavigationHierarchy getNpnNavigationHierarchy() {
		if (npnNavigationHierarchy == null)
			npnNavigationHierarchy = (NavigationHierarchy) getBean("npnNavigationHierarchy");
		return npnNavigationHierarchy;
	}

	public NavigationHierarchy getCrdNavigationHierarchy() {
		if (crdNavigationHierarchy == null)
			crdNavigationHierarchy = (NavigationHierarchy) getBean("crdNavigationHierarchy");
		return crdNavigationHierarchy;
	}

    public NavigationHierarchy getaccountNavigationHierarchy()
    {
    	if(accountNavigationHierarchy == null)
    		accountNavigationHierarchy = (NavigationHierarchy)getBean("accountNavigationHierarchy"); 
        return accountNavigationHierarchy;
    }
    
    public NavigationHierarchy getPreCalcHistoryNavigationHierarchy()
    {
    	if(preCalcHistoryNavigationHierarchy == null)
    		preCalcHistoryNavigationHierarchy = (NavigationHierarchy)getBean("preCalcHistoryNavigationHierarchy"); 
        return preCalcHistoryNavigationHierarchy;
    }
    
    public NavigationHierarchy getMiscNavigationHierarchy()
    {
    	if(miscNavigationHierarchy == null)
    		miscNavigationHierarchy = (NavigationHierarchy)getBean("miscNavigationHierarchy"); 
        return miscNavigationHierarchy;
    }
    public NavigationHierarchy getCoreNavigationHierarchy()
    {
    	if(coreNavigationHierarchy == null)
    		coreNavigationHierarchy = (NavigationHierarchy)getBean("coreNavigationHierarchy"); 
        return coreNavigationHierarchy;
    }

    /**
     * Determine the navigation hierarchy to display based on
     * the context of the user's session.
     */
    protected NavigationHierarchy determineHierarchy()
    {
		PPlusUserContext userContext = (PPlusUserContext)getUserContext();
		if (userContext == null)
			return null;

		int mode = userContext.getMode();
		
		if (userContext.hasCurrentProducer() && mode == PPlusUserContext.MODE_PRODUCER){
			NavigationHierarchy producerNav = getProducerNavigationHierarchy(); 
			producerNav.setRefreshRequired(true);
			return producerNav;
		}
		if (userContext.hasCurrentPolicy() && mode == PPlusUserContext.MODE_POLICY){
			NavigationHierarchy policyNav = getPolicyNavigationHierarchy(); 
			policyNav.setRefreshRequired(true);
			return policyNav;
		}
		if (userContext.hasCurrentAgency() && mode == PPlusUserContext.MODE_OFFICE){
			NavigationHierarchy officeNav = getOrganizationNavigationHierarchy(); 
			officeNav.setRefreshRequired(true);
			return officeNav;
		}
		if (userContext.hasCurrentAgentTemplate() && mode == PPlusUserContext.MODE_TEMPLATE){
			NavigationHierarchy templateNav = getTemplateNavigationHierarchy(); 
			templateNav.setRefreshRequired(true);
			return templateNav;
		}
		if (userContext.hasCurrentProducer() && mode == PPlusUserContext.MODE_TAX){
			NavigationHierarchy taxNav = getTaxNavigationHierarchy(); 
			taxNav.setRefreshRequired(true);
			return taxNav;
		}
		if (userContext.hasCurrentProducer() && mode == PPlusUserContext.MODE_NPN) {
			NavigationHierarchy npnNav = getNpnNavigationHierarchy();
			npnNav.setRefreshRequired(true);
			return npnNav;
		}

		if (userContext.hasCurrentProducer() && mode == PPlusUserContext.MODE_CRD) {
			NavigationHierarchy crdNav = getNpnNavigationHierarchy();
			crdNav.setRefreshRequired(true);
			return crdNav;
		}
		if (mode == PPlusUserContext.MODE_MISC){
			NavigationHierarchy miscNav = getMiscNavigationHierarchy(); 
			miscNav.setRefreshRequired(true);
			return miscNav;
		}
		if(userContext.hasCurrentPolicy() && mode == PPlusUserContext.MODE_CASE){
			NavigationHierarchy caseNav = getaccountNavigationHierarchy(); 
			caseNav.setRefreshRequired(true);
			return caseNav;
		}
		if(userContext.hasCurrentPolicy() && mode == PPlusUserContext.MODE_PRECALC_HISTORY){
			NavigationHierarchy preCalcNav = getPreCalcHistoryNavigationHierarchy(); 
			preCalcNav.setRefreshRequired(true);
			return preCalcNav;
		}
		if (mode == PPlusUserContext.MODE_CORE){
			NavigationHierarchy coreNav = getCoreNavigationHierarchy(); 
			coreNav.setRefreshRequired(true);
			return coreNav;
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
		
		PPlusEventConditionHandler eventCondHandler = (PPlusEventConditionHandler) item.getEventConditionHandler();
		if (eventCondHandler != null) {
			PPlusEventConditionResult result = eventCondHandler.isEventVisible(userContext, getSessionData());
			item.setVisible(result.isVisible());
		}
	}
	
	/**
	 * Allows one to override the style specifics for a given tab
	 */
	protected boolean doCustomRender(NavigationItem item, StringBuffer sb, NavigationItem activeItem, int i) {
		// For the Notes Tab in PPlus, Color the Tab according to the Notes Severity
		if(item.getId() != null && (item.getId().equalsIgnoreCase("ProducerNotepad_ID") 
				|| item.getId().equalsIgnoreCase("PolicyNotepad_ID") 
				|| item.getId().equalsIgnoreCase("OfficeNotepad_ID"))){
			
			// if we are not enabled, set the style to disabled
			if (item.isActive()) {
				// store the active item so we can render its children later
				activeItem = item;
				if(FacesUtils.getSessionAttribute("colourSeverity")!=null){
					if((FacesUtils.getSessionAttribute("colourSeverity")).toString().equalsIgnoreCase("1")){
						sb.append("<li class=selectedNavItem_green_tab_on");
					}else if((FacesUtils.getSessionAttribute("colourSeverity")).toString().equalsIgnoreCase("2")){
						sb.append("<li class=selectedNavItem_yellow_tab_on");
					}else if((FacesUtils.getSessionAttribute("colourSeverity")).toString().equalsIgnoreCase("3")){
						 sb.append("<li class=selectedNavItem_red_tab_on");
					}else
				         sb.append("<li class=\"selectedNavItem" + rowCount + "\"");
				}else{//if colorSeverity has not been set
					sb.append("<li class=\"selectedNavItem" + rowCount + "\"");
				}
			} else if (!item.isEnabled())
				sb.append("<li class=\"disabledNavItem" + rowCount + "\"");
			else{
				if(FacesUtils.getSessionAttribute("colourSeverity")!=null){
					if((FacesUtils.getSessionAttribute("colourSeverity")).toString().equalsIgnoreCase("1")){
						sb.append("<li class=green_tab_off");
					}else if((FacesUtils.getSessionAttribute("colourSeverity")).toString().equalsIgnoreCase("2")){
						sb.append("<li class=yellow_tab_off");
					}else if((FacesUtils.getSessionAttribute("colourSeverity")).toString().equalsIgnoreCase("3")){
						 sb.append("<li class=red_tab_off");
					}else
						sb.append("<li");
				}else{//if colorSeverity has not been set
					sb.append("<li");
				}
			}
            sb.append(" id=\"" + item.getId() + "\"");
			// add the message as a tooltip if one exists
			if (item.getMessage() != null)
				sb.append(" title=\"" + item.getMessage() + "\"");
           
			sb.append(">");

			sb.append("<a href=\"#\" ");
			if (item.isEnabled() && item.isClickable()) {
				sb.append("onclick=\"return dynamicNavigationHandler('" + item.getId() + "');\"");
                sb.append(" onmouseout=\"hideTabMenu()\" onmouseover=\"showTabMenu('" + item.getId() + "')\"");
            } else
				sb.append("onclick=\"return false;\"");

			// adjust the z-index of the item if it is not active to ensure
			// proper overlapping
			if (!item.isActive())
				sb.append(" style=\"z-index:" + (99 - i) + "\"");
			    sb.append(">" + item.getLabel() + "</a>");
			 
			return true;
		}// End the Notes Tab Color Coding
		else{
			return false;
		}
	}
}
