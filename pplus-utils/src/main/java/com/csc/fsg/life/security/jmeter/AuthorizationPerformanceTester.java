package com.csc.fsg.life.security.jmeter;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.security.acls.model.Permission;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.jaas.JaasGrantedAuthority;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.security.SecurityManager;
import com.csc.fsg.life.security.authentication.UserGroupPrincipal;
import com.csc.fsg.life.security.authorization.permissions.PermissionsList;
import com.csc.fsg.life.security.authorization.resourceidentity.AclIdentity;
import com.csc.fsg.life.security.authorization.resourceidentity.UseCaseAclIdentity;

/* Modifications: ENH1220, T0234 */

/**
 * This class is a JUnit test case enhanced for use as JUnit Request in a JMeter
 * Test Plan, designed to measure performance of the mechanism used to evaluate
 * user's authorization to access pages identified in a configuration file.
 */
public class AuthorizationPerformanceTester
{
	static private final String ROLE = "CSR.SUPERVISOR";
	static private final Log log = LogFactory.getLog("com.csc.fsg");

	private ClassPathXmlApplicationContext appContext = null;
	private SecurityManager securityManager = null;

	@BeforeEach
	public void setUp()
		throws Exception
	{
		try {
			appContext = new ClassPathXmlApplicationContext("com/csc/fsg/life/security/jmeter/AuthorizationPerformanceTesterConfig.xml");
			securityManager = appContext.getBean(SecurityManager.class);
		}
		catch (Exception e) {
			log.error(e.getMessage());
			Assertions.fail("Fail in setUp(): " + e.getMessage());
		}
	}

	@AfterEach
	public void tearDown()
		throws Exception
	{
		try {
			appContext.close();
			SecurityContextHolder.clearContext();
		}
		catch (Exception e) {
			log.error(e.getMessage());
			Assertions.fail("Fail in tearDown: " + e.getMessage());
		}
	}

	@Test
	public void test()
	{
		try {
			Collection<JaasGrantedAuthority> grantedAuthorities = new ArrayList<>();
			UserGroupPrincipal principal = new UserGroupPrincipal(ROLE);
			grantedAuthorities.add(new JaasGrantedAuthority(ROLE, principal));

			Authentication authRequest = new UsernamePasswordAuthenticationToken("csrsupvr", "wma", grantedAuthorities);
			SecurityContextHolder.getContext().setAuthentication(authRequest);
			runSecurityTest();
		}
		catch (Exception e) {
			log.error(e.getMessage());
			Assertions.fail("Fail in test(): " + e.getMessage());
		}
	}

	private void runSecurityTest()
		throws IOException
	{
		BufferedReader br = null;

		try {
			br = new BufferedReader(new InputStreamReader(getClass().getResourceAsStream("/com/csc/fsg/life/security/jmeter/AuthorizationPerformanceTestUseCases.txt")));

			String useCaseId = br.readLine();
			while (useCaseId != null) {
				useCaseId = useCaseId.trim();
				if (useCaseId.length() == 0 || useCaseId.startsWith(";")) {
					useCaseId = br.readLine();
					continue;
				}

				if (StringUtils.hasText(useCaseId)) {
					UserContext userContext = new UserContext();
					UseCaseAclIdentity useCaseIdentity = UseCaseAclIdentity.getInstance(userContext, useCaseId);
					String authorizationLevel = getAuthorizationLevelWithDefaultGranted(userContext, useCaseIdentity);
					log.info("Role: " + ROLE + "; Use Case: " + useCaseId + "; Authorization Level: " + authorizationLevel);
				}

				useCaseId = br.readLine();
			}
		}
		finally {
			if (br != null)
				br.close();
		}
	}

	private String getAuthorizationLevelWithDefaultGranted(UserContext userContext, AclIdentity resource)
	{
		boolean isAuthorizedToView = true;
		boolean isAuthorizedToModify = false;

		boolean isAbleToViewWithDefaultDeny = performSecurityCheck(userContext, resource, PermissionsList.EXCLUSIVE_READ, false);
		boolean isAbleToViewWithDefaultGrant = performSecurityCheck(userContext, resource, PermissionsList.EXCLUSIVE_READ, true);
		boolean isExplicitViewPermission = (isAbleToViewWithDefaultDeny == isAbleToViewWithDefaultGrant);

		if (isExplicitViewPermission) {
			isAuthorizedToView = isAbleToViewWithDefaultGrant;

			boolean isAbleToModifyWithDefaultDeny = performSecurityCheck(userContext, resource, PermissionsList.FULL, false);
			boolean isAbleToModifyWithDefaultGrant = performSecurityCheck(userContext, resource, PermissionsList.FULL, true);
			boolean isExplicitModifyPermission = (isAbleToModifyWithDefaultDeny == isAbleToModifyWithDefaultGrant);
			if (isExplicitModifyPermission)
				isAuthorizedToModify = isAbleToModifyWithDefaultGrant;
		}
		else {
			isAuthorizedToModify = performSecurityCheck(userContext, resource, PermissionsList.FULL, true);
		}

		if (isAuthorizedToModify)
			return "ENABLED";
		else if (isAuthorizedToView && !isAuthorizedToModify)
			return "DISABLED";
		else
			return "HIDDEN";
	}

	private boolean performSecurityCheck(UserContext userContext, AclIdentity resource, List<Permission> permissions, boolean isGrantedByDefault)
	{
		return securityManager.hasAuthority(userContext, resource, permissions, isGrantedByDefault);
	}
}