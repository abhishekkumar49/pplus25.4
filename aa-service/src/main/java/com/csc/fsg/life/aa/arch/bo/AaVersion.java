package com.csc.fsg.life.aa.arch.bo;


import java.io.Serializable;

/** 
 * Class that exposes the AA version. Fetches the Implementation-Version
 * manifest attribute from the aaService jar file.
*/
public class AaVersion implements Serializable
{
	public static String getImplementationVersion()
	{		
		return AaVersion.class.getPackage().getImplementationVersion();
	}	
	
	public static String getSpecificationVersion()
	{		
		return AaVersion.class.getPackage().getSpecificationVersion();
	}

}
