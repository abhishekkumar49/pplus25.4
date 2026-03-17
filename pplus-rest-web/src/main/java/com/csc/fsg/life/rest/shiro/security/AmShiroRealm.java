package com.csc.fsg.life.rest.shiro.security;

import java.util.HashSet;
import java.util.Map;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.subject.PrincipalCollection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.client.HttpStatusCodeException;

import com.csc.fsg.life.common.util.ApplicationContextUtils;
import com.csc.fsg.life.rest.am.model.AmAuthzQuery;
import com.csc.fsg.life.rest.am.model.AmAuthzResponse;
import com.csc.fsg.life.rest.am.model.AmAuthzSubject;
import com.csc.fsg.life.rest.context.RestRequestContext;
import com.csc.fsg.life.rest.exception.UnauthorizedException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.param.UserRole;
import com.csc.fsg.life.rest.security.SecurityInput;
import com.csc.fsg.life.rest.security.SecurityOutput;
import com.csc.fsg.life.rest.security.SecurityService;

/* Modifications: ENH1299, T0234, T0243, ENH1332 */

public class AmShiroRealm
	extends ShiroRealm
{
	static private final String RESOURCE_CORE = "https://*:*/pplus/roles/";
	static private final String RESOURCE_CSR = RESOURCE_CORE + UserRole.ROLE_CSR;
	static private final String RESOURCE_PRODUCER = RESOURCE_CORE + UserRole.ROLE_PRODUCER;
	static private final String RESOURCE_POLICYADMIN = RESOURCE_CORE + UserRole.ROLE_POLICYADMIN;

	@Autowired
	private SecurityService<AmAuthzResponse[], AmAuthzQuery> securityService = null;

	/**
	 * @see org.apache.shiro.realm.AuthorizingRealm#doGetAuthorizationInfo(org.apache.shiro.subject.PrincipalCollection)
	 */
	@Override
	protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principals)
	{
		AmAuthzResponse[] policyResponse = validatePolicyAccess(principals.getPrimaryPrincipal().toString());

		SimpleAuthorizationInfo info = new SimpleAuthorizationInfo(new HashSet<>());
		for (AmAuthzResponse responseItem : policyResponse) {
			Map<String, Boolean> itemActions = responseItem.getActions();
			if (!CollectionUtils.isEmpty(itemActions.entrySet()) && RESOURCE_CSR.equals(responseItem.getResource())) {
				info.addRole(UserRole.ROLE_CSR);
			} else if (!CollectionUtils.isEmpty(itemActions.entrySet()) && RESOURCE_PRODUCER.equals(responseItem.getResource())) {
				info.addRole(UserRole.ROLE_PRODUCER);
			} else if (!CollectionUtils.isEmpty(itemActions.entrySet()) && RESOURCE_POLICYADMIN.equals(responseItem.getResource())) {
				info.addRole(UserRole.ROLE_POLICYADMIN);
			}
		}

		RestRequestContext requestContext = ApplicationContextUtils.getBean(RestRequestContext.class);
		RestServiceParam restServiceParam = requestContext.getRestServiceParam();
		restServiceParam.setUserRoles(info.getRoles());
		return info;
	}

	private AmAuthzResponse[] validatePolicyAccess(String userToken)
	{
		AmAuthzQuery query = new AmAuthzQuery();
		query.addResource(RESOURCE_CSR);
		query.addResource(RESOURCE_PRODUCER);
		query.addResource(RESOURCE_POLICYADMIN);

		AmAuthzSubject subject = new AmAuthzSubject();
		subject.setSsoToken(userToken);
		query.setSubject(subject);
		SecurityInput<AmAuthzQuery> input = new SecurityInput<AmAuthzQuery>(query);

		try {
			SecurityOutput<AmAuthzResponse[]> outputData = securityService.evaluateAuthorization(input);
			AmAuthzResponse[] response = outputData.getData();
			return response;
		}
		catch (HttpStatusCodeException e) {
			if (e.getStatusCode() == HttpStatus.UNAUTHORIZED)
				throw new UnauthorizedException();
			else
				throw e;
		}
	}
}
