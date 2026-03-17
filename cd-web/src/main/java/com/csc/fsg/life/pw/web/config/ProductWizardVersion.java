package com.csc.fsg.life.pw.web.config;

import com.csc.fsg.life.common.util.BuildProperties;

/* Modifications: T0150 */
 
public class ProductWizardVersion 
{
	public static String getBuildIdentifier()
	{
		return BuildProperties.getInstance().getBuildIdentifier();
	}	
}
