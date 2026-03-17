package com.csc.fsg.life.pw.web.security.authorization.context;

import org.springframework.security.web.context.SecurityContextPersistenceFilter;

/* Modifications: ENH1220P */

/**
 * The purpose of this class is to modify logic in the default constructor of
 * the super class. This logic is used to initialize the filter with customized
 * implementation of
 * {@code org.springframework.security.web.context.SecurityContextRepository}.
 * 
 * @see org.springframework.security.web.context.SecurityContextRepository
 * @see org.springframework.security.web.context.SecurityContextPersistenceFilter
 * @see SecurityContextPersistenceFilter
 */
public class SecurityContextCustomPersistenceFilter
	extends SecurityContextPersistenceFilter
{
	public SecurityContextCustomPersistenceFilter()
	{
		super(new SecurityContextCustomRepository());
	}
}
