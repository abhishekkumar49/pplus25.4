package com.csc.fsg.life.webapp.pplus.portal.iconbar;


import jakarta.servlet.http.HttpSession;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.pplus.portal.context.PPlusPortalUserContext;
import com.csc.fsg.life.webapp.iconbar.IconBarBackingBean;
import com.csc.fsg.life.webapp.iconbar.IconBarState;
import com.csc.fsg.life.webapp.pplus.portal.common.PPlusSessionData;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;


/**
 * This class is used to render the icon bar.
 */
public class PPlusIconBarBackingBean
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
     */
    private void setIconState() throws BusinessObjectException
    {
    	// set icon states here
    }	
    
    public String gotoHome(){
    	PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
    	sessionData.initGeneral();
    	return "NAME_SEARCH";
    }
	
    public String getRenderedOutput()
    {
		// Don't render if not logged in.
		PPlusPortalUserContext context = (PPlusPortalUserContext)getUserContext();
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
		return new PPlusIconBarState();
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
