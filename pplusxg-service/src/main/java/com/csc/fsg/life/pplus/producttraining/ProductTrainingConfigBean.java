package com.csc.fsg.life.pplus.producttraining;

import java.io.File;
import java.io.Serializable;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * This class defines configuration parameters necessary for 
 * PPLUS Product Training web service invocation
 */
public class ProductTrainingConfigBean implements Serializable {

	private static final Log log = LogFactory.getLog(ProductTrainingConfigBean.class);
	private static final long serialVersionUID = -7513268618257701299L;
	// Root directory for Product Training
	private  String productTrainingDir;
	private  String incomingWorkDir;
	private  String processedWorkDir;
	private  String successWorkDir;
	private  String successRequestsDir;
	private  String successResponsesDir;
	private  String failureWorkDir;
	private  String failedRequestsDir;
	private  String failedResponsesDir;
	private  String location;
	private  String namespace;
	private  String actor;
	private  String portOperation;
	private  String mrocontrolregion;
	private  String filecodes;
	private  String system;
	private  String mroindicator;
	private  String username;
	private  String password;
	
	private  Integer debugLevel;
	private  Integer timeout;	
	
	/**
	 * Initializes the system configuration parameters NOT 
	 * defined in product-training-service-context.xml
	 * 
	 */
	public  void init() {
		try {
			productTrainingDir = productTrainingDir + File.separator;
			checkForDir(productTrainingDir, "ProductTrainingWorkDir");
			
			incomingWorkDir = productTrainingDir + "Incoming" + File.separator;
			createDirs(incomingWorkDir);
			
			processedWorkDir = productTrainingDir + "Processed"	+ File.separator;
			createDirs(processedWorkDir);
					
			successWorkDir = productTrainingDir + "SuccessFul" + File.separator;
			createDirs(successWorkDir);
			successRequestsDir = successWorkDir + "Requests" + File.separator;
			createDirs(successRequestsDir);
			successResponsesDir = successWorkDir + "Responses" + File.separator;
			createDirs(successResponsesDir);
			
			failureWorkDir = productTrainingDir + "Failed" + File.separator;
			createDirs(failureWorkDir);
			failedRequestsDir = failureWorkDir + "Requests" + File.separator;
			createDirs(failedRequestsDir);
			failedResponsesDir = failureWorkDir + "Responses" + File.separator;
			createDirs(failedResponsesDir);
		} catch (Exception e) {
			log.error("", e);
		}

	}

	/**
	 * Creates directory paths if not exist or throws an error property points
	 * to a file.
	 * 
	 * @param dirName
	 *            the directory name
	 * @param propertyName
	 *            the property name
	 * 
	 * @throws Exception
	 *             the exception
	 */
	protected static void checkForDir(String dirName, String propertyName)
			throws Exception {

		File file = new File(dirName);
		if (!(file.exists())) {
			file.mkdirs();
		} else if (!(file.isDirectory())) {
			throw new Exception(propertyName
					+ "/directory value refers to a file not a directory");
		}
	}

	/**
	 * Creates directory paths if not exist.
	 * 
	 * @param dirName
	 *            the directory name
	 * 
	 * @throws Exception
	 *             the exception
	 */
	protected static void createDirs(String dirName) {
		File file = new File(dirName);
		if (!(file.exists())) {
			file.mkdirs();
		}
	}

	/**
	 * @return the location
	 */
	public String getLocation() {
		return location;
	}

	/**
	 * @param location
	 *            the location to set
	 */
	public void setLocation(String location) {
		this.location = location;
	}

	/**
	 * @return the incomingWorkDir
	 */
	public String getIncomingWorkDir() {
		return incomingWorkDir;
	}

	

	/**
	 * @param productTrainingDir the productTrainingDir to set
	 */
	public void setProductTrainingDir(String productTrainingDir) {
		this.productTrainingDir = productTrainingDir;
	}

	/**
	 * @return the processedWorkDir
	 */
	public String getProcessedWorkDir() {
		return processedWorkDir;
	}


	/**
	 * @return the successWorkDir
	 */
	public String getSuccessWorkDir() {
		return successWorkDir;
	}

	

	/**
	 * @return the failureWorkDir
	 */
	public String getFailureWorkDir() {
		return failureWorkDir;
	}

	

	/**
	 * @return the successRequestsDir
	 */
	public String getSuccessRequestsDir() {
		return successRequestsDir;
	}

	
	/**
	 * @return the successResponsesDir
	 */
	public String getSuccessResponsesDir() {
		return successResponsesDir;
	}

	/**
	 * @return the failedRequestsDir
	 */
	public String getFailedRequestsDir() {
		return failedRequestsDir;
	}

	
	/**
	 * @return the failedResponsesDir
	 */
	public String getFailedResponsesDir() {
		return failedResponsesDir;
	}
	/**
	 * @return the productTrainingDir
	 */
	public String getProductTrainingDir() {
		return productTrainingDir;
	}

	public String getNamespace() {
		return namespace;
	}

	public String getActor() {
		return actor;
	}

	public String getPortOperation() {
		return portOperation;
	}

	public Integer getTimeout() {

		return timeout;
	}

	public String getUsername() {

		return username;
	}

	public String getPassword() {

		return password;
	}

	public Integer getDebugLevel() {

		return debugLevel;
	}

	public String getMroindicator() {
		return mroindicator;
	}

	/**
	 * @return the mrocontrolregion
	 */
	public String getMrocontrolregion() {
		return mrocontrolregion;
	}

	/**
	 * @param mrocontrolregion
	 *            the mrocontrolregion to set
	 */
	public void setMrocontrolregion(String mrocontrolregion) {
		this.mrocontrolregion = mrocontrolregion;
	}

	/**
	 * @return the filecodes
	 */
	public String getFilecodes() {
		return filecodes;
	}

	/**
	 * @param filecodes
	 *            the filecodes to set
	 */
	public void setFilecodes(String filecodes) {
		this.filecodes = filecodes;
	}

	/**
	 * @return the system
	 */
	public String getSystem() {
		return system;
	}

	/**
	 * @param namespace
	 *            the namespace to set
	 */
	public void setNamespace(String namespace) {
		this.namespace = namespace;
	}

	/**
	 * @param actor
	 *            the actor to set
	 */
	public void setActor(String actor) {
		this.actor = actor;
	}

	/**
	 * @param portOperation
	 *            the portOperation to set
	 */
	public void setPortOperation(String portOperation) {
		this.portOperation = portOperation;
	}

	/**
	 * @param timeout
	 *            the timeout to set
	 */
	public void setTimeout(Integer timeout) {
		this.timeout = timeout;
	}

	/**
	 * @param mroindicator
	 *            the mroindicator to set
	 */
	public void setMroindicator(String mroindicator) {
		this.mroindicator = mroindicator;
	}

	/**
	 * @param username
	 *            the username to set
	 */
	public void setUsername(String username) {
		this.username = username;
	}

	/**
	 * @param password
	 *            the password to set
	 */
	public void setPassword(String password) {
		this.password = password;
	}

	/**
	 * @param debugLevel
	 *            the debugLevel to set
	 */
	public void setDebugLevel(Integer debugLevel) {
		this.debugLevel = debugLevel;
	}

	/**
	 * @param system
	 *            the system to set
	 */
	public void setSystem(String system) {
		this.system = system;
	}
}
