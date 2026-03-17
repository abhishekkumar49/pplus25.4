package com.csc.fsg.life.rest.am.security;

import java.util.List;

import org.apache.commons.collections4.CollectionUtils;

import com.csc.fsg.life.rest.am.model.AmLdapProfile;
import com.csc.fsg.life.rest.am.model.AmUserProfileResponse;

/* Modifications: T0217 */

final class LdapProfileImpl
	implements AmLdapProfile
{
	private String userName = null;
	private String commonName = null;
	private String partyId = null;

	/**
	 * The constructor has package visibility, in order to restrict access to
	 * the logic used to create a profile.
	 */
	LdapProfileImpl(AmUserProfileResponse profile)
	{
		if (profile != null) {
			userName = profile.getUserName();

			List<String> cn = profile.getCn();
			if (!CollectionUtils.isEmpty(cn))
				commonName = cn.get(0);

			List<String> pid = profile.getPartyid();
			if (!CollectionUtils.isEmpty(pid))
				partyId = pid.get(0);
		}
	}

	/**
	 * Copy constructor<br>
	 * The constructor has package visibility, in order to restrict access to
	 * the logic used to create a profile.
	 */
	LdapProfileImpl(AmLdapProfile profile)
	{
		this.userName = profile.getUserName();
		this.commonName = profile.getCommonName();
		this.partyId = profile.getPartyId();
	}

	public String getUserName()
	{
		return userName;
	}

	public String getCommonName()
	{
		return commonName;
	}

	public String getPartyId()
	{
		return partyId;
	}
}
