package com.csc.fsg.life.pw.web.security.authorization.context;

import org.springframework.security.authentication.AuthenticationTrustResolver;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;

/* Modifications: ENH1220P */

/**
 * The purpose of this custom extension of
 * {@code HttpSessionSecurityContextRepository} is to influence execution of the
 * logic in method {@code saveContext(SecurityContext)} of
 * {@code HttpSessionSecurityContextRepository.SaveToSessionResponseWrapper}, in
 * order to allow anonymous authentication token to be persisted in HTTP
 * session.
 * 
 * @see HttpSessionSecurityContextRepository
 * @see org.springframework.security.web.context.HttpSessionSecurityContextRepository.SaveToSessionResponseWrapper#saveContext(SecurityContext)
 */
public class SecurityContextCustomRepository
	extends HttpSessionSecurityContextRepository
{
	public SecurityContextCustomRepository()
	{
		super();

		setTrustResolver(new AuthenticationTrustResolver() {
			public boolean isAnonymous(Authentication authentication)
			{
				return false;
			}

			public boolean isRememberMe(Authentication authentication)
			{
				return false;
			}
		});
	}
}
