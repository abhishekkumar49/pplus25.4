package com.csc.fsg.life.pplus.portal.context;

import java.io.Serializable;

import com.csc.fsg.life.common.util.ApplicationContextUtils;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.security.SecurityManager;
import com.csc.fsg.life.pplus.portal.arch.bo.ProducerList;
import com.csc.fsg.life.pplus.portal.arch.bo.ProducerListAgtList;

/* Modifications: ENH1220P */

public class PPlusPortalUserContext
	extends UserContext
	implements Serializable
{
	// Context information - Current search state
	private int mode;
	private String taxId;
	private ProducerList producerList;
	private ProducerListAgtList producerListAgtList;
	
	/** 
	 * <em>userData</em> can be used to store any serializable object
	 * in this instance of <code>PPlusUserContext</code>.  This can
	 * be useful in a situation, where passing information between pages
	 * by binding it to HTTP request is not feasible.
	 */
	private Serializable userData;

	private String defaultCompanyCode = null;
	
	public static Integer MODE_GENERAL = 0;
	
	public boolean isLoggedIn() { return (getUserId() != null); }
	
	public int getMode() { return mode;}
	public void setMode(int m) { mode = m;}
	
	public String getTaxId() {
		return taxId;
	}

	public void setTaxId(String taxId) {
		this.taxId = taxId;
	}

	/**
	   Clears any current state information other than login information
	   for the context.
	**/
	public void clearContext()
	{
		userData = null;
		
	
	}
	
	/**
	   Dump details about user context.
	**/
	public String toString()
	{
		StringBuffer buf = new StringBuffer();
		buf.append(super.toString());
		buf.append("\n   userId: ");
		buf.append(getUserId());
		return buf.toString();
	}

	/**
	 * @return Current value of the property <em>userData</em>.
	 */
	public Serializable getUserData()
	{
		return userData;
	}

	/**
	 * @param userData
	 *        New value of the property <em>userData</em>.
	 */
	public void setUserData(Serializable userData)
	{
		this.userData = userData;
	}
	
	public String getDefaultCompanyCode() 
	{
        return defaultCompanyCode;
    }
	
    public void setDefaultCompanyCode(String defaultCompanyCode) 
    {
		this.defaultCompanyCode = defaultCompanyCode;
    }	
    	
    public ProducerListAgtList getProducerListAgtList() {
		return producerListAgtList;
	}

	public void setProducerListAgtList(ProducerListAgtList producerListAgtList) {
		this.producerListAgtList = producerListAgtList;
	}
	
	public ProducerList getProducerList() {
		return producerList;
	}

	public void setProducerList(ProducerList producerList) {
		this.producerList = producerList;
	}
	
	@Override
	public SecurityManager getSecurityManager() {
    	SecurityManager securityManager = ApplicationContextUtils.getBean(SecurityManager.class);
		return securityManager;
	}


}