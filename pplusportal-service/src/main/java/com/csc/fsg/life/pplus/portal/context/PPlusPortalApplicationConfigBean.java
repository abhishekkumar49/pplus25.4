package com.csc.fsg.life.pplus.portal.context;

import java.util.*;

import com.csc.fsg.life.common.config.*;


/**
 * Configuration class for pplus.  
 */
public class PPlusPortalApplicationConfigBean
	extends CommonApplicationConfigBean
{

	private String cdLink = "";

    /**
     * Typically called by an IOC container such as Spring.  Set
     * the instance variable to allow access to this class as a
     * singleton through the getInstance method.
     * 
     * @see #getInstance()
     */
    public PPlusPortalApplicationConfigBean()
    {
        super();
    }
    
	public void setCdLink(String l)
	{
		cdLink = l;
	}

	public String getCdLink()
	{
		return cdLink;
	}


}