package com.csc.fsg.life.webapp.aa.iconbar;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.webapp.aa.common.AaSessionData;
import com.csc.fsg.life.webapp.iconbar.IconBarBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;

/**
 * This class supports the rendering of the icon bar.
 */
public class AaIconBarBackingBean 
	extends IconBarBackingBean 
	implements LifeInitBean 
{
	// utility for retrieving error messages
	@SuppressWarnings("unused")
	private FacesErrorUtil errorUtil = null;

	public AaIconBarBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.aa.common");
	}

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 */
	public void init() throws BusinessException {
		// setIconState();
	}
	
	public String gotoHome(){
    	AaSessionData sessionData = (AaSessionData)getSessionData();
    	sessionData.clearSession();
    	FacesUtils.resetManagedBean("HomeBackingBean");
    	return "HOME";
    }
}