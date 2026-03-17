package com.csc.fsg.life.webapp.bw.iconbar;

// J2EE

import jakarta.servlet.http.HttpSession;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.iconbar.IconBarBackingBean;
import com.csc.fsg.life.webapp.iconbar.IconBarState;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;

/* Modifications: T0180, PPLUSDEV-5056 */

/**
 * This class is used to render the icon bar.
 */
public class BWIconBarBackingBean
	extends IconBarBackingBean implements LifeInitBean
{
	
	/**
     *  Lifecycle method used to initialize any beans prior to
     *  page load.
     */
    public void init() throws BusinessException
    {     
        setIconState();
    }

    /**
     * Update the state of the icons based on the given context.
     * 
     */
    private void setIconState()
    {
    }
    
    public String gotoHome(){
    	BWSessionData sessionData = (BWSessionData)getSessionData();
    	sessionData.initGeneral();
    	FacesUtils.resetManagedBean("PlanSearchBackingBean");
    	return "HOME";
    }
	
    public String getRenderedOutput()
    {
		// Don't render if not logged in.
		BWUserContext context = (BWUserContext)getUserContext();
		if (context == null)
			return "";

		if ( ! context.isLoggedIn() )
			return "";

		return "<span class=\"textLabel\">Producer/Policy:</span> <input type=\"text\" size=\"10\"/>";
//		+	super.getRenderedOutput();
	}
	
	/**
	   Return the application specific IconBarState object.
	**/
	protected IconBarState getIconBarState(HttpSession session)
	{
		return new BWIconBarState();
	}
	/**
     * Invalidate the current session and forward to login.
     */
    public String logout()
    {
        FacesUtils.getSession().invalidate();
        
        return "INVALID_SESSION";
    }
    
    /**
     * Forward to data collect with data collect flag set to true.
     */
    public String gotoDataCollect()
    {
       // FacesUtils.setRequestAttribute("dataCollectFlag", "true");
		FacesUtils.resetManagedBean("PendingEventsBackingBean");
    	FacesUtils.setRequestAttribute("selectedNavItem", "PendingEvents");
    	
        return "PendingEvents";
    }
    
    /**
     * Forward to data collect with data collect flag set to false.
     * Also, set the "selectedNavItem" request attribute so that
     * the navigation tabs can select the appropriate tab.
     */
    public String gotoRevolvingError()
    {
        //FacesUtils.setRequestAttribute("dataCollectFlag", "false");
		FacesUtils.resetManagedBean("ErrorEventsBackingBean");
        FacesUtils.setRequestAttribute("selectedNavItem", "errorEvents");
        
        return "ErrorEvents";
    }
    
}
