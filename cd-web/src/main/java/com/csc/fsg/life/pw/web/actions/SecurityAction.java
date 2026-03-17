package com.csc.fsg.life.pw.web.actions;

import java.net.URLDecoder;
import java.security.GeneralSecurityException;
import java.security.Principal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.logging.Log;
import org.springframework.security.authentication.jaas.JaasGrantedAuthority;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.EnvironmentElement;
import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.config.ProductManager;
import com.csc.fsg.life.pw.web.controller.BaseAction;
import com.csc.fsg.life.pw.web.controller.IRequest;
import com.csc.fsg.life.pw.web.controller.IResponse;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.security.EmptyLoginListener;
import com.csc.fsg.life.security.LoginListener;
import com.csc.fsg.life.security.SecurityManager;
import com.csc.fsg.life.security.authentication.UserGroupPrincipal;

/* Modifications: T0091, T0113, WMABASEIXI-3067, T0175, T0177, ENH1220P */
// WMABASEIXI-3067 - remove "GET_USERS" and unused session attributes

public class SecurityAction extends BaseAction {

	private static Log _log = PWServerLogManager.getLog(SecurityAction.class
	        .getPackage().getName());
	
	private void validateUser(IRequest reqObj, IResponse res) throws Exception {

		HashMap req = reqObj.getRequest();
		boolean pwApp = getRequestParam(req, "pw").equalsIgnoreCase(
		        "Application");
		String userid = Utils.safeTrim(getRequestParam(req, "userid"));
		char[] password = Utils.safeTrim(getRequestParam(req, "passwd")).toCharArray();
		
		String product = Utils.safeTrim(getRequestParam(req, "combo"));
		if (product==null || product.trim().length()==0)
			product = (String)ProductManager.getInstance().getProducts().keySet().iterator().next();
		
		String userInfoIn = getRequestParam(req, "appKey");
		if (userInfoIn != null && userInfoIn.trim().length() > 0){
			int endPassword = userInfoIn.indexOf("!$");
			password = decrypt(urlDecode(userInfoIn.substring(1, endPassword)).toCharArray());
			userid = decrypt(userInfoIn.substring(endPassword + 2));
			product = "PPLUS";
		}
		
		if ( userid != null )
			userid = userid.toUpperCase();
		
		StringBuffer message = new StringBuffer();
		boolean authorized = isAuthorized(reqObj, userid, password, product, message);

		if (authorized) {

			if (getRequestParam(req, "pw") != null) {
				if (!pwApp) {
				//	if (PWConfigBean.getInstance().getHost() != null)
					//	res.setRedirectURL(PWConfigBean.getInstance()
					//	        .getHost()
					//	        + reqObj.getContextPath()
					//	        + "/jsp/ProductWizard.jsp");
					//else
						res.setRedirectURL(reqObj.getContextPath()
						        + "/jsp/ProductWizard.jsp");
				} else
					res.print("Login Successful");

			}
		} else {
			res.setRedirectURL(reqObj.getContextPath()
			        + "/jsp/login.jsp?retry=yes&error=" + message);
		}
	}

	private boolean isAuthorized(IRequest reqObj, String userId,
	        char[] password, String product, final StringBuffer message) {
		if ((userId == null) || (userId.trim().length() == 0)) {
			message.append("User ID is not provided.");
			return false;
		}

		_log.info("Authenticating user " + userId);
		try {
			LoginListener loginListener = new EmptyLoginListener();
			SecurityManager securityManager = EnvironmentManager.getInstance().getSecurityManager();

			Authentication authentication = securityManager.login(userId, password, loginListener);
			SecurityContextHolder.getContext().setAuthentication(authentication);

			Iterator<Environment> environments = EnvironmentManager.getInstance().getEnvironments().values().iterator();
			Set<EnvironmentElement> applicableEnvs = new HashSet<EnvironmentElement>();
			while (environments.hasNext()){
				Environment environment = environments.next();
				applicableEnvs.add(environment.getEnvironmentElement());
			}
				
			User user = new User(userId, getGrantedGroupAuthorities(), securityManager, applicableEnvs);
			user.setAppKey(decrypt("+" + new String(password) + "!$"+userId));
			user.setProductSelected(product);
			reqObj.setAttribute("pwUser", user, IRequest.SCOPE_SESSION);
			return true;
			
		} catch (GeneralSecurityException e1) {

			message.append("User name and password not found.");
			_log.error("User " + userId + ": " + e1.getMessage());
			return false;
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}
	}

	private Collection<? extends GrantedAuthority> getGrantedGroupAuthorities()
	{
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		Collection<? extends GrantedAuthority> grantedAuthorities = authentication.getAuthorities();
		Collection<GrantedAuthority> grantedGroupAuthorities = new ArrayList<>();

		for (GrantedAuthority grantedAuthority : grantedAuthorities) {
			if (grantedAuthority instanceof JaasGrantedAuthority) {
				JaasGrantedAuthority jaasGrantedAuthority = (JaasGrantedAuthority) grantedAuthority;
				Principal principal = jaasGrantedAuthority.getPrincipal();
				if (principal instanceof UserGroupPrincipal)
					grantedGroupAuthorities.add(grantedAuthority);
			}
		}

		return grantedGroupAuthorities;
	}

	public void process(IRequest reqObj, IResponse res) throws Exception {

		HashMap req = reqObj.getRequest();
		String action = getRequestParam(req, "pwaction").trim();

		if (action.equals("LOGIN")) {
			validateUser(reqObj, res);
		} else if (action.equals("GET_LOGGED_IN_USER")
		        || action.equals("GET_USER")) {
			res.print(reqObj.getUser().toTabbedString());
		}

	}
	
	private String urlDecode(String textToDecode)
    {
    	String decodedPassword = "";
    	if (textToDecode != null) {
    		try {
    			decodedPassword = URLDecoder.decode(textToDecode, "UTF-8");
    		}
    		catch (Exception e) {
     			return textToDecode; //Return unencoded text
    		}
    	}
    	return decodedPassword;
    }
	
	private String decrypt(String inString)
	{
		char[] chArray = inString.toCharArray();
		return new String(decrypt(chArray));
	}

	private char[] decrypt(char[] chArray) 
	{
		for (int i = 0; i < chArray.length; i++) {
			char ch = chArray[i];
			if (ch >= 'a' && ch <= 'm')
				ch += 13;
			else if (ch >= 'n' && ch <= 'z')
				ch -= 13;
			else if (ch >= 'A' && ch <= 'M')
				ch += 13;
			else if (ch >= 'A' && ch <= 'Z')
				ch -= 13;
			chArray[i] = ch;
		}
		return chArray;
	}

}
