package com.csc.fsg.life.webapp.pplus.login;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jakarta.faces.model.SelectItem;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.common.config.ApplicationEnvironmentBean;
import com.csc.fsg.life.common.config.CommonApplicationConfigBean;
import com.csc.fsg.life.pplus.arch.service.HighValueDiscoveryService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.security.LoginListener;
import com.csc.fsg.life.security.authorization.permissions.PermissionsList;
import com.csc.fsg.life.security.authorization.resourceidentity.UseCaseAclIdentity;
import com.csc.fsg.life.webapp.navigation.NavigationHierarchy;
import com.csc.fsg.life.webapp.navigation.NavigationItem;
import com.csc.fsg.life.webapp.pplus.common.PPlusBaseBackingBean;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.pplus.navigation.PPlusNavigationBackingBean;
import com.csc.fsg.life.webapp.security.WebApplicationLoginListener;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: ENH1220, PPLUS-2486,  PPLUS-2950, ENH1362 */

/**
   Generic login bean.
 **/
public class LoginBackingBean
extends PPlusBaseBackingBean
implements LifeInitBean
{

	// Logger
	protected static Log log = LogFactory.getLog("com.csc.fsg");

	private FacesErrorUtil errorUtil = null;
	private String userId;
	private String userPassword;
	private String environment;
	private String companyCode;

	private HighValueCache highValueCache = null;
	private PPlusNavigationBackingBean navigationBackingBean;

	/**
	 * Constructor.
	 */
	public LoginBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.login.Login");
	}

	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public void setUserId(String val) { userId = val; }
	public String getUserId() { return userId; }

	public void setUserPassword(String val) { userPassword = val; }
	public String getUserPassword() { return userPassword; }

	public void setEnvironment(String val) { environment = val; }
	public String getEnvironment() { return environment; }

	/**
	 * @return Current value of property <em>highValueCache</em>.
	 */
	public HighValueCache getHighValueCache()
	{
		return highValueCache;
	}

	/**
	 * @param New value of property <em>highValueCache</em>.
	 */
	public void setHighValueCache(HighValueCache highValueCache)
	{
		this.highValueCache = highValueCache;
	}

	/**
	 * @return Current value of property <em>navigationBackingBean</em>.
	 */
	public PPlusNavigationBackingBean getNavigationBackingBean() {
		return navigationBackingBean;
	}

	/**
	 * @param New value of property <em>navigationBackingBean</em>.
	 */
	public void setNavigationBackingBean(
			PPlusNavigationBackingBean navigationBackingBean) {
		this.navigationBackingBean = navigationBackingBean;
	}

	private boolean hasUserId()
	{
		return ((userId != null) && (userId.trim().length() > 0));
	}

	private boolean hasPassword()
	{
		return ((userPassword != null) && (userPassword.trim().length() > 0));
	}

	/**
	   Method called when actually attempting to login.
	 **/
	public String login()
	{
		if (!hasUserId())
		{
			errorUtil.addBundleMessage("no_userid");
			return "LOGIN_FAILED";
		}
		return login(userId, userPassword, environment);
	}

	/**
	   Login method for internal and external use.
	 **/
	public String login(String user, String pwd, String env)
	{
		//Check LDAP
		char[] userPwd = null;
		try 
		{
			if (pwd != null)
				userPwd = pwd.toCharArray();

			log.debug("Attempting login for user: " + user);
			LoginListener loginListener = new WebApplicationLoginListener();
			PPlusUserContext userContext = (PPlusUserContext)getUserContext();
			userContext.login(user, userPwd, loginListener);

			// Clear session data associated with the session invalidated as part of the login process
			setSessionData(null);
		} 
		catch (Exception e)
		{
			e.printStackTrace();
			log.error("Login failed:", e);
			FacesErrorUtil.addMessage(e.getMessage());
			return "LOGIN_FAILED";
		}
		finally {
			if (userPwd != null)
				Arrays.fill(userPwd, ' ');
		}

		// set application environment 
		CommonApplicationConfigBean appContext = 
				(CommonApplicationConfigBean) getBean("AppConfigContext");        
		getUserContext().setApplicationEnvironmentBean(appContext.getEnvironment(env));

		//set the loggedinenvrioment
		getUserContext().setLoggedInEnvironment(env);

		getUserContext().setCompanyCode(getCompanyCode());

		// log environment info
		log.debug("Environment: " + getUserContext().getApplicationEnvironment());
		// Initialize the mode to General so that the Company Code shows in the banner
		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
		sessionData.initGeneral();

		// Determine applicable value of the High-Value character.
		discoverHighValue(appContext);
		buildNotAccessiblePageCache();

		return "LOGIN_SUCCESS";
	}


	public void init() throws BusinessException
	{
		String msg = (String)FacesUtils.getRequestValue("loginmsg");
		if (msg != null)
			FacesUtils.addInfoMessage(msg);

		// Bail if we are already initialized.
		if (isInitialized())
			return;

		PPlusUserContext userContext = (PPlusUserContext)getUserContext();

		// set default company code in the dropdown
		setCompanyCode(SelectHelper.getDefaultValue(getUserContext(), "companyCode"));
		// Set the initialized flag.
		setInitialized(true);

	}	

	/**
	 * Build environments dropdown.
	 */
	public List<SelectItem> getEnvironmentOptions()
	{
		List<SelectItem> envOptions = new ArrayList<SelectItem>();
		CommonApplicationConfigBean appContext = 
				(CommonApplicationConfigBean) getBean("AppConfigContext");
		Map<String,ApplicationEnvironmentBean> environments = appContext.getEnvironments();
		Iterator<String> envItt = environments.keySet().iterator();
		while (envItt.hasNext()) {
			String key = envItt.next();
			ApplicationEnvironmentBean value = environments.get(key);
			String display = value.getDisplayName();            
			if(!value.isArchivedEnv())
				envOptions.add(new SelectItem(key, display));
		}

		return envOptions;
	}

	/**
	 * Build list of choices for companyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "companyCode");
	}

	/**
	 * Determine applicable value of the High-Value character.<br>
	 * If this value has already been determined for the current environment, 
	 * then it is cached in <em>highValueCache</em>, and the cached value
	 * will be used.<br>
	 * Otherwise the value will be empirically discovered; in such case it 
	 * will be cached for subsequent use.
	 */
	private synchronized void discoverHighValue(CommonApplicationConfigBean appContext)
	{
		try
		{
			ApplicationEnvironmentBean environmentBean = appContext.getEnvironment(environment);
			ApplicationEnvironmentBean.setEnvironment(environmentBean);

			char highValueChar = 0;

			String environmentName = environmentBean.getDataBaseId();
			Character cachedHighValue = highValueCache.getHighValue(environmentName);
			if (cachedHighValue == null)
			{
				HighValueDiscoveryService hvService = getHighValueDiscoveryService();
				highValueChar = hvService.discoverHighValueCharacter(buildServiceParam());
				highValueCache.addHighValue(environmentName, new Character(highValueChar));
			}
			else
			{
				highValueChar = cachedHighValue.charValue();
			}

			environmentBean.setHighValueChar(highValueChar);
		}
		catch (BusinessException e)
		{
			errorUtil.addBundleMessage("high_value_discovery_error");
			e.printStackTrace();
		}
	}

	/**
	 * @return An instance of <code>HighValueDiscoveryService</code>.
	 */
	private HighValueDiscoveryService getHighValueDiscoveryService()
	{
		return (HighValueDiscoveryService) getService("highValueDiscoveryService");
	}

	/**
	 * Add those Pages to the cache for which the user don't have the access
	 * authority.
	 */
	private void buildNotAccessiblePageCache() {
		Map<String, String> pageCache = ((PPlusSessionData) getSessionData()).getNotAccessiblePageCache();
		if (navigationBackingBean != null) {

			// cache the Producer pages which do not have access authority
			NavigationHierarchy producerNavHier = navigationBackingBean.getProducerNavigationHierarchy();
			checkPageAccessAuthority(producerNavHier.getNavigationItems(),"PRODUCER", pageCache);

			// cache the Policy pages which do not have access authority
			NavigationHierarchy policyNavHier = navigationBackingBean.getPolicyNavigationHierarchy();
			checkPageAccessAuthority(policyNavHier.getNavigationItems(), "POLICY", pageCache);

			// cache the Case pages which do not have access authority
			NavigationHierarchy caseNavHier = navigationBackingBean.getaccountNavigationHierarchy();
			checkPageAccessAuthority(caseNavHier.getNavigationItems(), "CASE", pageCache);

			// cache the Office pages which do not have access authority
			NavigationHierarchy officeNavHier = navigationBackingBean.getOrganizationNavigationHierarchy();
			checkPageAccessAuthority(officeNavHier.getNavigationItems(), "OFFICE", pageCache);

			// cache the Tax related pages which do not have access authority
			NavigationHierarchy taxHier = navigationBackingBean.getTaxNavigationHierarchy();
			checkPageAccessAuthority(taxHier.getNavigationItems(), "TAX", pageCache);

			// cache the Template pages which do not have access authority
			NavigationHierarchy templateHier = navigationBackingBean.getTemplateNavigationHierarchy();
			checkPageAccessAuthority(templateHier.getNavigationItems(), "TEMPLATE", pageCache);
			
			// cache the Npn related pages which do not have access authority
			NavigationHierarchy npnHier = navigationBackingBean.getNpnNavigationHierarchy();
			checkPageAccessAuthority(npnHier.getNavigationItems(), "NPN", pageCache);
			
			// cache the Crd related pages which do not have access authority
			NavigationHierarchy crdHier = navigationBackingBean.getCrdNavigationHierarchy();
			checkPageAccessAuthority(crdHier.getNavigationItems(), "CRD", pageCache);
		}
	}

	/**
	 * Check to see if the user has sufficient security permissions
	 * to access the given item.
	 * 
	 * @param items
	 *        List of Navigation Items.
	 * @param typeOfPage
	 * @param pageCache
	 *        Map to add the page/pages which do not have access authority.
	 */
	private void checkPageAccessAuthority(List<NavigationItem> items, String typeOfPage, Map<String, String> pageCache) {

		for (Iterator<NavigationItem> iterator = items.iterator(); iterator.hasNext();) {
			NavigationItem item = iterator.next();
			String useCaseId = item.getUseCaseId();

			if (useCaseId != null && useCaseId.trim().length() > 0) {
				UseCaseAclIdentity aclIdentity = UseCaseAclIdentity.getInstance(getUserContext(), useCaseId);

				if (!performSecurityCheck(aclIdentity, PermissionsList.READ)) {
					pageCache.put(typeOfPage+"-"+item.getId(), item.getLabel());
				}
			}
			if (item.hasChildren())
				checkPageAccessAuthority(item.getChildren(),typeOfPage,pageCache);

		}
	}

}
