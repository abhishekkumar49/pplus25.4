package com.csc.fsg.life.webapp.aa.common;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.webapp.event.AaEventConditionHandler;
import com.csc.fsg.life.webapp.event.AaEventConditionResult;
import com.csc.fsg.life.webapp.navigation.NavigationBackingBean;
import com.csc.fsg.life.webapp.navigation.NavigationHierarchy;
import com.csc.fsg.life.webapp.navigation.NavigationItem;


public class AaNavigationBackingBean extends NavigationBackingBean {

	private static final long serialVersionUID = 6101620354426404829L;
	
	private NavigationHierarchy mainNavigationHierarchy = null;
	private NavigationHierarchy trxNavigationHierarchy = null;

	public NavigationHierarchy getMainNavigationHierarchy() {
		if (mainNavigationHierarchy == null)
			mainNavigationHierarchy = (NavigationHierarchy)getBean("mainNavigationHierarchy");

		return mainNavigationHierarchy;
	}
	
	public NavigationHierarchy getTrxNavigationHierarchy() {
		if (trxNavigationHierarchy == null)
			trxNavigationHierarchy = (NavigationHierarchy)getBean("trxNavigationHierarchy");

		return trxNavigationHierarchy;
	}
	
	/**
     * Determine the navigation hierarchy to display based on
     * the context of the user's session.
     */
    protected NavigationHierarchy determineHierarchy()
    {
    	AaSessionData session = (AaSessionData)getSessionData();
		if (session == null)
			return null;

		int mode = session.getMode();
		
		if (mode == AaSessionData.MODE_GENERAL){
			NavigationHierarchy mainNav = getMainNavigationHierarchy(); 
			mainNav.setRefreshRequired(true);
			return mainNav;
		}
		if (mode == AaSessionData.MODE_TRANSACTION){
			NavigationHierarchy trxNav = getTrxNavigationHierarchy(); 
			trxNav.setRefreshRequired(true);
			return trxNav;
		}
		
        return getMainNavigationHierarchy();
    }
    
    
    public void customPermissions(NavigationItem item) {
		UserContext userContext = getUserContext();
		
		AaEventConditionHandler eventCondHandler = (AaEventConditionHandler) item.getEventConditionHandler();
		if (eventCondHandler != null) {
			AaEventConditionResult result = eventCondHandler.isEventVisible(userContext, getSessionData());
			item.setVisible(result.isVisible());
		}
	}

}
