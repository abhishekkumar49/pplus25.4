package com.csc.fsg.life.webapp.bw.common;

import static com.csc.fsg.life.webapp.security.authorization.AuthorizationLevel.ENABLED;
import static com.csc.fsg.life.webapp.security.authorization.AuthorizationLevel.HIDDEN;

import java.io.Serializable;

import jakarta.faces.context.FacesContext;
import jakarta.servlet.ServletContext;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequestUserPswd;
import com.csc.fsg.life.bw.arch.service.BWClient;
import com.csc.fsg.life.bw.context.BWApplicationConfigBean;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.security.authorization.resourceidentity.UseCaseAclIdentity;
import com.csc.fsg.life.webapp.bw.session.BWNavigationHistory;
import com.csc.fsg.life.webapp.common.BaseBackingBean;
import com.csc.fsg.life.webapp.security.authorization.AuthorizationLevel;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: T0180, ENH1220P */
/**
 * Base class for all JSF backing beans in the BW.
 */
public abstract class BWBaseBackingBean extends BaseBackingBean implements
		Serializable, BackingBeanParameterMapper {
	
    // utility for retrieving error messages
    protected FacesErrorUtil baseErrorUtil = null;
    
    // utility for retrieving error messages
    protected FacesErrorUtil sqlErrorUtil = null;
    
    /**
     **/
    public BWBaseBackingBean()
    {
        baseErrorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.bw.common.BWBase");
        sqlErrorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.bw.common.SQLErrorMessages");
    }
    
	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @exception BusinessException
	 */
	public void init()
		throws BusinessException
	{
		trackPageHistory();
	}
	
	/**
	 * Add the current page to the session history.<p>
	 * Note that pages hosted in any of the quick view tabs are ignored, 
	 * as they would disrupt linearity of the page sequence.<br>  
	 * Current implementation of the session history facility supports 
	 * only single-threaded history sequences. 
	 */
	protected void trackPageHistory()
	{
		if (isQuickView())
			return;
		
		String currentPageUrl = FacesContext.getCurrentInstance().getViewRoot().getViewId();
		BWSessionData sessionData = (BWSessionData) getSessionData();
		BWNavigationHistory history = sessionData.getNavigationHistory();
		history.trackPageDisplay(currentPageUrl, isNavigationToPendingEventsSupported(), isNavigationToErrorEventsSupported());
	}
	
	/**
	 * Build the User Authentication Request Object Parameters
	 * 
	 * @return UserAuthRequest
	 */
	public UserAuthRequest buildUserAuthRequestObjParam() {
		UserAuthRequest userAuthRequest = (UserAuthRequest) getBean("userAuthRequest");
		BWUserContext userContext = (BWUserContext) getUserContext();
		
		userAuthRequest.setUserLoginName(userContext.getUserId());
		UserAuthRequestUserPswd userPswd = (UserAuthRequestUserPswd) getBean("userAuthRequestUserPswd");
		userPswd.setPswd(userContext.getPassword());
		userAuthRequest.setUserPswd(userPswd);

		return userAuthRequest;
	}
    
	/**
	 * Get the Implementor which invokes the Web Service.
	 * 
	 * @return BWClient	
	 */
	public BWClient getStub() {			
		 return new BWClient(((ServletContext) FacesContext.getCurrentInstance()
		            .getExternalContext().getContext()).getRealPath("/") + BWApplicationConfigBean.getInstance().getWsdlLoc());
	}
	
	
	/**
	 * Default implementation of the method used to determine 
	 * whether the page supported by the current instance 
	 * of this class is rendered in a quick view tab.
	 * <p>
	 * This method is intended to be overriden in all 
	 * quick view backing beans.
	 * 
	 * @return A flag indicating whether the current page 
	 *         is rendered in a quick view tab.
	 */
	protected boolean isQuickView()
	{
		return false;
	}
	
	/**
	 * Default implementation of the method used to determine 
	 * whether the page supported by the current instance 
	 * of this class supports direct return navigation to 
	 * the Pending Events page.
	 * <p>
	 * This method is intended to be overriden in backing 
	 * beans corresponding to pages, support such navigation.
	 * 
	 * @return A flag indicating whether the current page
	 *         supports direct return navigation to  
	 *         the Pending Events page. 
	 */
	protected boolean isNavigationToPendingEventsSupported()
	{
		return false;
	}

	/**
	 * Default implementation of the method used to determine 
	 * whether the page supported by the current instance 
	 * of this class supports direct return navigation to 
	 * the Error Events page.
	 * <p>
	 * This method is intended to be overriden in backing 
	 * beans corresponding to pages, support such navigation.
	 * 
	 * @return A flag indicating whether the current page
	 *         supports direct return navigation to  
	 *         the Error Events page. 
	 */
	protected boolean isNavigationToErrorEventsSupported()
	{
		return false;
	}

	/**
     * The flag <em>isAllInputDiscarded</em> can be used by a page 
     * to indicate that all user input is in the process of being 
     * discarded.
     * <p>
     * An example of situation, where this flag would be used, 
     * is to bypass application-level edits triggered inside of 
     * a value change listener.  Fields associated with such 
     * listeners are generated with the attribute 
     * <code>immediate=true</code>, and thus the corresponding 
     * events are triggered even if the user is navigating away 
     * from the page, for example by using <em>Return</em> or 
     * <em>Cancel</em> buttons, which themselves are equipped 
     * with <code>immediate=true</code>.  In this scenario JSF 
     * converters and validators would not be invoked, but 
     * the value change event would still be triggered.  
     * <p>
     * By default, this flag always has a value of <em>false</em>.
     * It is intended to be set to <em>true</em> by using script
     * to change value of the corresponding HTML hidden input 
     * element, as part of response to click on <em>Return</em> or 
     * <em>Cancel</em>.
     * <p>
     * The returned value is obtained directly from the parameter map,
     * rather than through standard JSF model update.  This is due
     * to the fact, that when a page is navigated away from, using 
     * a command button with an immediate action, the JSF Apply Values
     * phase is bypassed. 
     *   
	 * @return Current value of the property <em>allInputDiscarded</em>.
	 */
	public boolean isAllInputDiscarded()
	{
		String isAllInputDiscarded = FacesUtils.getRequestParameter("isAllInputDiscarded");
		return Boolean.valueOf(isAllInputDiscarded).booleanValue();
	}
	
	@Override
	protected boolean checkAuthority()
		throws SecurityException
	{	
		// security authorization check, if user group does not have update authority 
		// businessEventType is always update, as user has already navigated to the page passing the tab security
        String useCaseId = getUseCaseId();
        String businessEventType = getBusinessEventType(); 

        if (StringUtils.hasText(useCaseId)
         && StringUtils.hasText(businessEventType)) {
			UseCaseAclIdentity useCaseIdentity = UseCaseAclIdentity.getInstance(getUserContext(), useCaseId);
			AuthorizationLevel authorizationLevel = getAuthorizationLevel(useCaseIdentity);

			if (authorizationLevel == HIDDEN)
				throw new SecurityException(baseErrorUtil.getMessage("no_view_authorization"));

			if (authorizationLevel != ENABLED) {
				if (!"INQUIRY".equals(businessEventType)) {
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("no_submit_security"));
				}
				return false;
			}
        }
        
        return true;
	}


	public void pageClear()
    {
        if (getSessionData() != null) {
            // Reset the navigation tabs
            resetNavigationState();
        }
    }
}
