package com.csc.fsg.life.bw.context;

import com.csc.fsg.life.common.config.CommonApplicationConfigBean;

/*Modifications: T0180*/

/**
 * Configuration class for BW.  
 */
public class BWApplicationConfigBean
	extends CommonApplicationConfigBean
{
	private String endpoint;
	private String wsdlLoc;
	private String serviceName;
	private String maxRecordCount;
	
	private static BWApplicationConfigBean applicationConfigBean = null;

	/**
     * Typically called by an IOC container such as Spring.  Set
     * the instance variable to allow access to this class as a
     * singleton through the getInstance method.
     * 
     * @see #getInstance()
     */
    public BWApplicationConfigBean() {
    	applicationConfigBean = this;
    }
    
    public static BWApplicationConfigBean getInstance() {
        return applicationConfigBean;
    }
    
    /**
	 * @return the wsdlLoc
	 */
	public String getWsdlLoc() {
		return wsdlLoc;
	}

	/**
	 * @param wsdlLoc the wsdlLoc to set
	 */
	public void setWsdlLoc(String wsdlLoc) {
		this.wsdlLoc = wsdlLoc;
	}
	
	/**
	 * @return the endpoint
	 */
	public String getEndpoint() {
		return endpoint;
	}
	
	/**
	 * @return the serviceName
	 */
	public String getServiceName() {
		return serviceName;
	}

	/**
	 * @param serviceName the serviceName to set
	 */
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	
	/**
	 * @param endpoint the endpoint to set
	 */
	public void setEndpoint(String endpoint) {
		this.endpoint = endpoint;
	}

	/**
	 * @return the maxRecordCount
	 */
	public String getMaxRecordCount() {
		return maxRecordCount;
	}

	/**
	 * @param maxRecordCount the maxRecordCount to set
	 */
	public void setMaxRecordCount(String maxRecordCount) {
		this.maxRecordCount = maxRecordCount;
	}
	
} 