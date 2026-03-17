package com.csc.fsg.life.rest.param;

import org.springframework.util.StringUtils;

/* Modifications: ENH1332 */

public enum UserRole {
	CSR(UserRole.ROLE_CSR) 	{ @Override public String toString() { return UserRole.ROLE_CSR; }},
	PRODUCER(UserRole.ROLE_PRODUCER) 	{ @Override public String toString() { return UserRole.ROLE_PRODUCER; }},
	POLICYADMIN(UserRole.ROLE_POLICYADMIN) 	{ @Override public String toString() { return UserRole.ROLE_POLICYADMIN; }};
	
	static public final String ROLE_CSR = "csr";
	static public final String ROLE_PRODUCER = "producer";
	static public final String ROLE_POLICYADMIN = "policyadmin";

	private String textRepresentation = null;

	private UserRole(String textRepresentation)
	{
		this.textRepresentation = textRepresentation;
	}

	static public UserRole fromString(String textRepresentation)
	{
		if (StringUtils.hasText(textRepresentation)) {
			String trimmedTextRepresentation = textRepresentation.trim();
			for (UserRole role : UserRole.values())
				if (role.textRepresentation.equalsIgnoreCase(trimmedTextRepresentation))
					return role;
		}

		throw new IllegalArgumentException("Missing or invalid User Role detected: " + textRepresentation);
	}
}
