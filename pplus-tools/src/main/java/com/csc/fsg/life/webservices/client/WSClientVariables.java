package com.csc.fsg.life.webservices.client;

/* Modifications: ENH1247 */
/**
 * Gathers all required and optional parameter for web service client.
 */
public class WSClientVariables {
	
	//These variables are for XMLG web service call
	private String hostEP ;
	private String extractWS ;
	private String updateWS ;
	private String ackUpdateWS ;
	private String inputDir ;
	private String outputDir ;
	private String userId ;
	private String password ;
	private String inputDirPath;
	
	//These variables are for client or external web service call
	private String clientEP ;
	private String clientUserId ;
	private String clientPassword ;
	
	/**
	 * Instantiates a new WS client variables.
	 */
	public WSClientVariables() {
	}
	
	/**
	 * Instantiates a new WS client variables.
	 * 
	 * @param args
	 *            the args
	 */
	public WSClientVariables(String[] args) throws Exception {

		for (int i = 0; i < args.length - 1; i++) {
			String nextArg = args[i];
			String nextArgValue = args[i + 1];
			
			if (nextArg.equalsIgnoreCase("-host")) {
				if (nextArgValue.startsWith("-"))
					throw new IllegalArgumentException("Host can not start with '-'");
				if (nextArgValue.trim().equals(""))
					throw new IllegalArgumentException("Host can not be blank");
				setHostEP(nextArgValue);
			} else if (nextArg.equalsIgnoreCase("-inputdir")) {
				if (nextArgValue.startsWith("-"))
					throw new IllegalArgumentException("Input directory can not start with '-'");
				if (nextArgValue.trim().equals(""))
					throw new IllegalArgumentException("Input directory can not be blank");
				setInputDir(nextArgValue);
			} else if (nextArg.equalsIgnoreCase("-outputdir")) {
				if (nextArgValue.startsWith("-"))
					throw new IllegalArgumentException("Output directory can not start with '-'");
				if (nextArgValue.trim().equals(""))
					throw new IllegalArgumentException("Output directory can not be blank");
				setOutputDir(nextArgValue);
			} else if (nextArg.equalsIgnoreCase("-extractws")) {
				if (nextArgValue.startsWith("-"))
					throw new IllegalArgumentException("Extract Web Service name can not start with '-'");
				if (nextArgValue.trim().equals(""))
					throw new IllegalArgumentException("Extract Web Service name can not be blank");
				setExtractWS(nextArgValue);
			} else if (nextArg.equalsIgnoreCase("-updatews")) {
				if (nextArgValue.startsWith("-"))
					throw new IllegalArgumentException("Update Web Service name can not start with '-'");
				if (nextArgValue.trim().equals(""))
					throw new IllegalArgumentException("Update Web Service name can not be blank");
				setUpdateWS(nextArgValue);
			} else if (nextArg.equalsIgnoreCase("-ackupdatews")) {
				if (nextArgValue.startsWith("-"))
					throw new IllegalArgumentException("Acknowledge Update Web Service name can not start with '-'");
				if (nextArgValue.trim().equals(""))
					throw new IllegalArgumentException("Acknowledge Update Web Service name can not be blank");
				setAckUpdateWS(nextArgValue);
			} else if (nextArg.equalsIgnoreCase("-user")) {
				setUserId(nextArgValue);
			} else if (nextArg.equalsIgnoreCase("-pwd")) {
				setPassword(nextArgValue);
			} else if (nextArg.equalsIgnoreCase("-clientep")) {
				setClientEP(nextArgValue);
			} else if (nextArg.equalsIgnoreCase("-clientuser")) {
				setClientUserId(nextArgValue);
			} else if (nextArg.equalsIgnoreCase("-clientpwd")) {
				setClientPassword(nextArgValue);
			}
			
			i++;
		}
		validateRequiredParams();
	}
	
	private void validateRequiredParams() throws Exception {
		if (hostEP == null)
			throw new Exception("Host can not be null");

		if (inputDir == null)
			throw new Exception("Input directory can not be null");

		if (outputDir == null)
			throw new Exception("Output directory can not be null");
	}	
	
	/**
	 * @return the hostEP
	 */
	public String getHostEP() {
		return hostEP;
	}
	
	/**
	 * @param hostEP the hostEP to set
	 */
	public void setHostEP(String hostEP) {
		this.hostEP = hostEP;
	}
	
	/**
	 * @return the extractWS
	 */
	public String getExtractWS() {
		return extractWS;
	}
	
	/**
	 * @param extractWS the extractWS to set
	 */
	public void setExtractWS(String extractWS) {
		this.extractWS = extractWS;
	}
	
	/**
	 * @return the ackUpdateWS
	 */
	public String getAckUpdateWS() {
		return ackUpdateWS;
	}
	/**
	 * @param ackUpdateWS the ackUpdateWS to set
	 */
	public void setAckUpdateWS(String ackUpdateWS) {
		this.ackUpdateWS = ackUpdateWS;
	}
	
	/**
	 * @return the updateWS
	 */
	public String getUpdateWS() {
		return updateWS;
	}
	
	/**
	 * @param updateWS the updateWS to set
	 */
	public void setUpdateWS(String updateWS) {
		this.updateWS = updateWS;
	}
	
	/**
	 * @return the inputDir
	 */
	public String getInputDir() {
		return inputDir;
	}
	
	/**
	 * @param inputDir the inputDir to set
	 */
	public void setInputDir(String inputDir) {
		this.inputDir = inputDir;
	}		
	
	/**
	 * @return the inputDirPath
	 */
	public String getInputDirPath() {
		return inputDirPath;
	}
	
	/**
	 * @param inputDirPath the inputDirPath to set
	 */
	public void setInputDirPath(String inputDirPath) {
		this.inputDirPath = inputDirPath;
	}
	
	/**
	 * @return the outputDir
	 */
	public String getOutputDir() {
		return outputDir;
	}
	
	/**
	 * @param outputDir the outputDir to set
	 */
	public void setOutputDir(String outputDir) {
		this.outputDir = outputDir;
	}
	
	/**
	 * @return the userId
	 */
	public String getUserId() {
		return userId;
	}
	
	/**
	 * @param userId the userId to set
	 */
	public void setUserId(String userId) {
		this.userId = userId;
	}
	
	/**
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}
	
	/**
	 * @param password the password to set
	 */
	public void setPassword(String password) {
		this.password = password;
	}
	
	/**
	 * @return the clientEP
	 */
	public String getClientEP() {
		return clientEP;
	}
	
	/**
	 * @param clientEP the clientEP to set
	 */
	public void setClientEP(String clientEP) {
		this.clientEP = clientEP;
	}
	
	/**
	 * @return the clientUserId
	 */
	public String getClientUserId() {
		return clientUserId;
	}
	
	/**
	 * @param clientUserId the clientUserId to set
	 */
	public void setClientUserId(String clientUserId) {
		this.clientUserId = clientUserId;
	}
	
	/**
	 * @return the clientPassword
	 */
	public String getClientPassword() {
		return clientPassword;
	}
	
	/**
	 * @param clientPassword the clientPassword to set
	 */
	public void setClientPassword(String clientPassword) {
		this.clientPassword = clientPassword;
	}
	
	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "WSClientVariables [hostEP=" + hostEP + ", inputDir=" + inputDir + ", outputDir="
				+ outputDir + ", userId=" + userId + ", password=" + password
				+ ", inputDirPath=" + inputDirPath + ", clientEP=" + clientEP
				+ ", clientUserId=" + clientUserId + ", clientPassword=" + clientPassword + "]";
	}

}
