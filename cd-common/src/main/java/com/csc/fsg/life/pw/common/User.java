
package com.csc.fsg.life.pw.common;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import org.springframework.security.acls.model.Permission;
import org.springframework.security.core.GrantedAuthority;

import com.csc.fsg.life.security.SecurityManager;
import com.csc.fsg.life.security.authorization.permissions.PermissionsList;
import com.csc.fsg.life.security.authorization.pw.permissions.PwPermissionsList;
import com.csc.fsg.life.security.authorization.pw.resourceidentity.PwBusinessRuleAclIdentity;
import com.csc.fsg.life.security.authorization.pw.resourceidentity.PwSpecialOpAclIdentity;
import com.csc.fsg.life.security.authorization.resourceidentity.AclIdentity;


/* Modifications: T0091,T0120, WMABASEIXI-4515, WMABASEIXI-4584, ENH1220P */
// WMABASEIXI-4515 - trim company names in resource keys


public class User implements PolicyConstants, Serializable {

	private Map<String, List<EnvironmentElement>> envMap = new TreeMap<String, List<EnvironmentElement>>();	
	private transient SecurityManager _securityManager;

	private String _userId;
	private Collection<? extends GrantedAuthority> _grantedAuthorities;
	
	private String appKey;
	private String productSelected;
	
	private static final String DELIM = "\t";
	private static final String END_OF_USER = "<END-OF-USER>";
	private static final String END_OF_ENV = "<END-OF-ENV>";
	private static final String END_OF_ENVS = "<END-OF-ENVS>";

	
	
	public User(String userId, Collection<? extends GrantedAuthority> grantedAuthorities, SecurityManager securityManager,
			Set<EnvironmentElement> envs) {
	_userId = userId;
	_grantedAuthorities = grantedAuthorities;
	_securityManager = securityManager;
	loadEnvs(envs);
}

	private void loadEnvs(Set<EnvironmentElement> envs) {
		for (String action : envActions) {
			List<EnvironmentElement> list = new ArrayList<EnvironmentElement>();
			for (EnvironmentElement env : envs) {  //check in only viewable envs-???
				if ( checkPermission(env.getSchema(), null, null, action) )
					list.add(env);
			}
			
			Collections.sort(list, new EnvElementComparator());
			envMap.put(action, list);
		}
	}
	
	public String toTabbedString() 
	{
		StringBuffer sb = new StringBuffer();

		sb.append(_userId).append(DELIM);
		sb.append(END_OF_USER);
		
		for (EnvironmentElement env : envMap.get(VIEW))
			sb.append(env.getEnvironmentName()).append(DELIM).append(env.getEnvironmentSchema()).append(DELIM).append("").append(END_OF_ENV);
		sb.append(END_OF_ENVS);
		
		for (EnvironmentElement env : envMap.get(UPDATE))
			sb.append(env.getEnvironmentName()).append(DELIM).append(env.getEnvironmentSchema()).append(DELIM).append("").append(END_OF_ENV);
		sb.append(END_OF_ENVS);
		
		for (EnvironmentElement env : envMap.get(AUDIT_PURGE))
			sb.append(env.getEnvironmentName()).append(DELIM).append(env.getEnvironmentSchema()).append(DELIM).append("").append(END_OF_ENV);
		sb.append(END_OF_ENVS);
		
		for (EnvironmentElement env : envMap.get(PROMOTE))
			sb.append(env.getEnvironmentName()).append(DELIM).append(env.getEnvironmentSchema()).append(DELIM).append("").append(END_OF_ENV);
		sb.append(END_OF_ENVS);
		
		return sb.toString();
	}
	
	public User(String userStr)throws Exception {
		String[] userParts = userStr.split(END_OF_USER);
		_userId = userParts[0];
		userParts = userParts[1].split(END_OF_ENVS);
		buildEnvironments(userParts[0],VIEW);
		buildEnvironments(userParts[1],UPDATE);
		buildEnvironments(userParts[2],AUDIT_PURGE);
		buildEnvironments(userParts[3],PROMOTE);
	}


	private void buildEnvironments(String envs,String action) throws Exception{
		List<EnvironmentElement> list = new ArrayList<EnvironmentElement>();
		if ( envs.trim().length() > 0 ) {
			String[] envParts = envs.split(END_OF_ENV);
	
			for (String envPart : envParts) 
				list.add(buildEnvironment(envPart));
		}
		envMap.put(action, list);
	}

	private EnvironmentElement buildEnvironment(String envStr) throws Exception{
		
		if (envStr==null || envStr.trim().length()==0)
			throw new Exception(" No Authorized Environments for "+getUserId());
			
		String[] envAttrs = envStr.split(DELIM);
		String spSchema = null; 
		if (envAttrs.length>2)
			spSchema = envAttrs[2];
		return new EnvironmentElement(0, envAttrs[0], envAttrs[1], null, null,
				spSchema);
	}

	public void setSecurityManager(SecurityManager securityManager) {
		_securityManager = securityManager;
	}

	public String getUserId() {
		// WMABASEIXI-4584 - upper case user id
		return _userId.toUpperCase();
	}
	
	class EnvElementComparator implements java.util.Comparator<EnvironmentElement> {
		public int compare(EnvironmentElement o1, EnvironmentElement o2) {
			EnvironmentElement ee1 = o1;
			EnvironmentElement ee2 = o2;
			return ee1.getEnvironmentName().compareTo(ee2.getEnvironmentName());
		}
	}

	public int getHighestAuthority() {
		return 0;
	}

	
	private boolean checkPermission(String env, String comp, String resource, String action)
	{
		if (env != null)
			env = env.trim();
		if (comp != null)
			comp = comp.trim();

		AclIdentity resourceId = null;
		List<Permission> permissions = null;

		// check for wild card denies
		resourceId = PwSpecialOpAclIdentity.getSpecialOpInstance(action);
		permissions = PermissionsList.GENERAL;
		if (!_securityManager.hasAuthority(_grantedAuthorities, resourceId, permissions, true))
			return false;

		if (comp != null) {
			resourceId = PwSpecialOpAclIdentity.getSpecialOpInstance(comp, action);
			if (!_securityManager.hasAuthority(_grantedAuthorities, resourceId, permissions, true))
				return false;

			if (resource != null) {
				resourceId = PwBusinessRuleAclIdentity.getInstance(null, null, resource);
				permissions = PwPermissionsList.getMatchingInstance(action);
				if (!_securityManager.hasAuthority(_grantedAuthorities, resourceId, permissions, true))
					return false;
			}
		}

		resourceId = PwSpecialOpAclIdentity.getSpecialOpInstance(env, null, action);
		permissions = PermissionsList.GENERAL;
		if (_securityManager.hasAuthority(_grantedAuthorities, resourceId, permissions, true)) {
			if (comp == null)
				return true;

			resourceId = PwSpecialOpAclIdentity.getSpecialOpInstance(env, comp, action);
			if (_securityManager.hasAuthority(_grantedAuthorities, resourceId, permissions, true)) {
				if (resource == null)
					return true;

				resourceId = PwBusinessRuleAclIdentity.getInstance(env, comp, resource);
				permissions = PwPermissionsList.getMatchingInstance(action);
				if (_securityManager.hasAuthority(_grantedAuthorities, resourceId, permissions, true))
					return true;
			}
		}

		return false;
	}

	public boolean isPermitted(String env, String comp, String resource, String action)
	{
		return checkPermission(env, comp, resource, action);
	}

	public boolean isPermitted(String env, String comp, String action)
	{
		return checkPermission(env, comp, null, action);
	}

	public String getAppKey() {
		return appKey;
	}
	public void setAppKey(String appKey) {
		this.appKey = appKey;
	}
	public String getProductSelected() {
		return productSelected;
	}
	public void setProductSelected(String productSelected) {
		this.productSelected = productSelected;
	}
	public Map<String, List<EnvironmentElement>> getEnvMap() {
		return envMap;
	}

	public void setEnvMap(Map<String, List<EnvironmentElement>> envMap) {
		this.envMap = envMap;
	}
	
	public boolean hasEnvPermission(String envId, String action) {
		List<EnvironmentElement> envs = getEnvMap().get(action);
		if ( envs != null ) {
			for ( EnvironmentElement env : envs ) {
				if ( env.getSchema().equals(envId) )
					return true;
			}
		}
		return false;
	}
}
