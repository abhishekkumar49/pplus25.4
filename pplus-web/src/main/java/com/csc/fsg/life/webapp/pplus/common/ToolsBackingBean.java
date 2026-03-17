package com.csc.fsg.life.webapp.pplus.common;

import java.net.URI;
import java.net.URISyntaxException;
import java.security.GeneralSecurityException;

import com.csc.fsg.life.security.authentication.LoginCookie;
import com.csc.fsg.life.security.authentication.SsoUtils;
import com.csc.fsg.life.avm.environments.AVMConfigBean;
import com.csc.fsg.life.pplus.context.PPlusApplicationConfigBean;
import com.csc.fsg.life.security.authorization.permissions.PermissionsList;
import com.csc.fsg.life.security.authorization.resourceidentity.UseCaseAclIdentity;
import com.csc.fsg.life.webapp.pplus.search.CompRuleLookupBackingBean;
import com.csc.fsg.life.webapp.pplus.search.SessionHistoryBackingBean;

/* Modifications: T0175, PPLUS-2476, T0235 */

public class ToolsBackingBean 
    extends PPlusBaseBackingBean
{
    private AVMConfigBean avmConfigBean = null;
	private PPlusApplicationConfigBean pplusConfigBean = null;
	private boolean showCoreLink;

    public void setAvmConfigBean(AVMConfigBean bean)
    {
        avmConfigBean = bean;
    }

	public void setPplusConfigBean(PPlusApplicationConfigBean bean)
	{
		pplusConfigBean = bean;
	}
    
    public String getAvmLink()
    {
		return avmConfigBean.getAvmServerlink();
    }
    
    public String getCdLink()
    {
		return pplusConfigBean.getCdLink();
    }
    
    public String getCdCookie() {
		return getCookie( getCdLink() );
	}

	public String getAvmCookie() {
		return getCookie( getAvmLink() );
	}

	public String getSsoQueryParam() {
		return SsoUtils.SSO_QUERY_PARAM;
	}
	
	protected String getCookie(String link) {
		String cookieStr = "";
		try {
			URI uri = new URI(link);
			String cookiePath = uri.getPath();
			int pos = cookiePath.substring(1).indexOf("/");
			if ( pos >= 0 )
				cookiePath = cookiePath.substring(0, pos+1);
			String shortDurationToken = SsoUtils.createShortDurationToken(getSsoToken());
			LoginCookie cookie = SsoUtils.createSsoLoginCookie(shortDurationToken, cookiePath);
			cookieStr = cookie.toString();
		} catch (URISyntaxException e) {
			e.printStackTrace();
		} catch (GeneralSecurityException e) {
			e.printStackTrace();
		}
		return cookieStr;
	}

	protected String getSsoToken() {
		return getUserContext().getSsoToken();
	}
    
    public String getBoInfoViewLink()
    {
        return pplusConfigBean.getBoInfoViewLink();
    }
    
    public boolean isShowCoreLink() {
    	if (pplusConfigBean.isShowCoreLink() && isCompRuleLookUpAllowed()) {
    		return true;
    	}
		return false;
	}

	public void setShowCoreLink(boolean showCoreLink) {
		this.showCoreLink = showCoreLink;
	}
    public String viewCore()
    {
    	PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
		sessionData.initCore();
        return "COMPRULE_SEARCH";
    }
    
    /**
	 * Perform security check to see if the CompRule LookUp link should be rendered.
	 */
	private boolean isCompRuleLookUpAllowed()
	{
		String useCaseId = CompRuleLookupBackingBean.USE_CASE_ID;
		UseCaseAclIdentity aclIdentity = UseCaseAclIdentity.getInstance(getUserContext(), useCaseId);
		return performSecurityCheck(aclIdentity, PermissionsList.READ);
	}
    
    /**
	 * Perform security check to see if the Session History link should be rendered.
	 */
	public boolean isSessionHistoryAllowed()
	{
		String useCaseId = SessionHistoryBackingBean.USE_CASE_ID;
		UseCaseAclIdentity aclIdentity = UseCaseAclIdentity.getInstance(getUserContext(), useCaseId);
		return performSecurityCheck(aclIdentity, PermissionsList.READ);
	}
    
}
