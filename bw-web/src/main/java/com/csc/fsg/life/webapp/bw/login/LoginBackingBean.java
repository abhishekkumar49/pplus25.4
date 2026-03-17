package com.csc.fsg.life.webapp.bw.login;

import java.util.Arrays;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.bw.arch.bo.Login;
import com.csc.fsg.life.bw.arch.bo.LoginRequest;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.security.LoginListener;
import com.csc.fsg.life.webapp.bw.common.BWBaseBackingBean;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.security.WebApplicationLoginListener;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;

/* Modifications: T0175, T0177 */
/**
 * Generic login bean.
 **/
public class LoginBackingBean extends BWBaseBackingBean implements LifeInitBean {

	private static final long serialVersionUID = 1L;

	// Logger
	protected static Log log = LogFactory.getLog("com.csc.fsg");

	private FacesErrorUtil errorUtil = null;
	private String userId;
	private String userPassword;
	private String environment;
	private String companyCode;

	/**
	 * Constructor.
	 */
	public LoginBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.bw.login.Login");
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public void setUserId(String val) {
		userId = val;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserPassword(String val) {
		userPassword = val;
	}

	public String getUserPassword() {
		return userPassword;
	}

	public void setEnvironment(String val) {
		environment = val;
	}

	public String getEnvironment() {
		return environment;
	}

	private boolean hasUserId() {
		return ((userId != null) && (userId.trim().length() > 0));
	}

	@SuppressWarnings("unused")
	private boolean hasPassword() {
		return ((userPassword != null) && (userPassword.trim().length() > 0));
	}

	/**
	 * Method called when actually attempting to login.
	 **/
	public String login() {
		if (!hasUserId()) {
			errorUtil.addBundleMessage("no_userid");
			return "LOGIN_FAILED";
		}

		return login(userId, userPassword, environment);
	}

	/**
	 * Login method for internal and external use.
	 **/
	public String login(String user, String pwd, String env) {
		BWUserContext userContext = (BWUserContext) getUserContext();

		char[] userPwd = null;
		try {
			log.info("Attempting login for user: " + user);
			if (pwd != null)
				userPwd = pwd.toCharArray();
			LoginListener loginListener = new WebApplicationLoginListener();
			userContext.login(user, userPwd, loginListener);

			userContext.setPassword(pwd);
			Login request = (Login) getBean("login");
			UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
			request.setUserAuthRequest(userAuthRequest);
			request.setLoginRequest((LoginRequest) getBean("loginRequest"));
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Login failed:", e);
			FacesErrorUtil.addMessage(e.getMessage());
			return "LOGIN_FAILED";
		} finally {
			if (userPwd != null)
				Arrays.fill(userPwd, ' ');
		}

		getUserContext().setCompanyCode(getCompanyCode());

		// Initialize the mode to General so that the Company Code shows in the
		// banner.
		((BWSessionData) getSessionData()).initGeneral();
		return "LOGIN_SUCCESS";
	}

	public void init() throws BusinessException {
		String msg = (String) FacesUtils.getRequestValue("loginmsg");
		if (msg != null)
			FacesUtils.addInfoMessage(msg);

		// Bail if we are already initialized.
		if (isInitialized())
			return;

		BWUserContext userContext = (BWUserContext) getUserContext();

		// set default company code in the dropdown
		if (userContext.getDefaultCompanyCode() != null
				&& !userContext.getDefaultCompanyCode().trim().equals(""))
			setCompanyCode(userContext.getDefaultCompanyCode());

		// Set the initialized flag.
		setInitialized(true);

	}

}
