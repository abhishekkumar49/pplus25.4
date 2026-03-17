package com.csc.fsg.life.pplus.portal.config;


/** 
	This class holds the config options for a web service host.
 */
public class WebServiceProviderConfig {
	
	
	private String username;
	private String password;
	private String inputDir;
	private String outputDir;
	private String endPoint;
	private Integer debug;
	private Integer timeout;
	private String system;
	
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getInputDir() {
		return inputDir;
	}
	public void setInputDir(String inputDir) {
		this.inputDir = inputDir;
	}
	public String getOutputDir() {
		return outputDir;
	}
	public void setOutputDir(String outputDir) {
		this.outputDir = outputDir;
	}
	public String getEndPoint() {
		return endPoint;
	}
	public void setEndPoint(String endPoint) {
		this.endPoint = endPoint;
	}
	public Integer getDebug() {
		return debug;
	}
	public void setDebug(Integer debug) {
		this.debug = debug;
	}
	public Integer getTimeout() {
		return timeout;
	}
	public void setTimeout(Integer timeout) {
		this.timeout = timeout;
	}
	public String getSystem() {
		return system;
	}
	public void setSystem(String system) {
		this.system = system;
	}
	

}
