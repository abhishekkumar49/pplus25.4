package com.csc.fsg.life.rest.am.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class AmUserProfileResponse
{
	private Long _rev = null;
	private String _id = null;
	private String username = null;
	private String realm = null;
	private List<String> uid = null;	// Unique identifier
	private List<String> universalid = null;
	private List<String> givenName = null;
	private List<String> cn = null;		// Common name
	private List<String> dn = null;		// Distinguished name
	private List<String> sn = null;		// Surname
	private List<String> partyid = null;
	private List<String> roles = null;
	private List<String> objectClass = null;
	private List<String> inetUserStatus = null;
	private List<String> createTimestamp = null;
	private List<String> modifyTimetamp = null;

	public Long get_rev()
	{
		return _rev;
	}

	public void set_rev(Long _rev)
	{
		this._rev = _rev;
	}

	public String get_id()
	{
		return _id;
	}

	public void set_id(String _id)
	{
		this._id = _id;
	}

	public String getUserName()
	{
		return username;
	}

	public void setUsername(String username)
	{
		this.username = username;
	}

	public String getRealm()
	{
		return realm;
	}

	public void setRealm(String realm)
	{
		this.realm = realm;
	}

	public List<String> getUid()
	{
		return uid;
	}

	public void setUid(List<String> uid)
	{
		this.uid = uid;
	}

	public List<String> getUniversalid()
	{
		return universalid;
	}

	public void setUniversalid(List<String> universalid)
	{
		this.universalid = universalid;
	}

	public List<String> getGivenName()
	{
		return givenName;
	}

	public void setGivenName(List<String> givenName)
	{
		this.givenName = givenName;
	}

	public List<String> getCn()
	{
		return cn;
	}

	public void setCn(List<String> cn)
	{
		this.cn = cn;
	}

	public List<String> getDn()
	{
		return dn;
	}

	public void setDn(List<String> dn)
	{
		this.dn = dn;
	}

	public List<String> getSn()
	{
		return sn;
	}

	public void setSn(List<String> sn)
	{
		this.sn = sn;
	}

	public List<String> getPartyid()
	{
		return partyid;
	}

	public void setPartyid(List<String> partyid)
	{
		this.partyid = partyid;
	}

	public List<String> getRoles()
	{
		return roles;
	}

	public void setRoles(List<String> roles)
	{
		this.roles = roles;
	}

	public List<String> getObjectClass()
	{
		return objectClass;
	}

	public void setObjectClass(List<String> objectClass)
	{
		this.objectClass = objectClass;
	}

	public List<String> getInetUserStatus()
	{
		return inetUserStatus;
	}

	public void setInetUserStatus(List<String> inetUserStatus)
	{
		this.inetUserStatus = inetUserStatus;
	}

	public List<String> getCreateTimestamp()
	{
		return createTimestamp;
	}

	public void setCreateTimestamp(List<String> createTimestamp)
	{
		this.createTimestamp = createTimestamp;
	}

	public List<String> getModifyTimetamp()
	{
		return modifyTimetamp;
	}

	public void setModifyTimetamp(List<String> modifyTimetamp)
	{
		this.modifyTimetamp = modifyTimetamp;
	}

	public String getPartyId() {
		// TODO Auto-generated method stub
		return null;
	}
}
