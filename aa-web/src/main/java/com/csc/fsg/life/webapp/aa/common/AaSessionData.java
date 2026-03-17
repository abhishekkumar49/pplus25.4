package com.csc.fsg.life.webapp.aa.common;

import com.csc.fsg.life.webapp.aa.summarybar.AaSummary;
import com.csc.fsg.life.webapp.common.BaseSessionData;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class AaSessionData extends BaseSessionData {

	public static final String SESSION_KEY = "AASessionData_SessionKey";
	private boolean debug = true;
	
    // data object for summarybar
    private AaSummary summary = null;
    //private UserContext userContext;
    private int mode;
    private String selectedTrx;
    private String policyNumber;
    private String cycleIdentifier;
    private String planCode;
    private String producerId;
    private String profile;
    private Long seqNum;

	public static final int    MODE_GENERAL     	= 0;
	public static final int    MODE_TRANSACTION     = 1;
	
	public static final String    POLICY_ADD  				= "POLADD";
	public static final String    COVERAGE_ADD    			= "COVADD";
	public static final String    PAYMENT  					= "PAY";
	public static final String    TERMINATION 				= "TERM";
	public static final String    ASSET_BASED_COMMISSION 	= "ABC";
	public static final String    ADVANCE    				= "ADV";
	public static final String    COST_OF_INSURANCE 		= "COI";
	public static final String    POLICY_DELETE     		= "POLDEL";
	
	// Constructor
	public AaSessionData() {
	}

	public boolean isDebug() {
		return debug;
	}

	// implement base abstract...
	protected String getSessionKey() {
		return SESSION_KEY;
	}

	public AaSummary getSummary() {
		return summary;
	}

	public void setSummary(AaSummary summary) {
		this.summary = summary;
	}

	public int getMode() {
		return mode;
	}

	public void setMode(int m) {
		mode = m;
	}

	public String getSelectedTrx() {
		return selectedTrx;
	}

	public void setSelectedTrx(String selectedTrx) {
		this.selectedTrx = selectedTrx;
	}
	
    
    /**
	 * @return the policyNumber
	 */
	public String getPolicyNumber() {
		return policyNumber;
	}

	/**
	 * @param policyNumber the policyNumber to set
	 */
	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	/**
	 * @return the cycleIdentifier
	 */
	public String getCycleIdentifier() {
		return cycleIdentifier;
	}

	/**
	 * @param cycleIdentifier the cycleIdentifier to set
	 */
	public void setCycleIdentifier(String cycleIdentifier) {
		this.cycleIdentifier = cycleIdentifier;
	}

	/**
	 * @return the planCode
	 */
	public String getPlanCode() {
		return planCode;
	}

	/**
	 * @param planCode the planCode to set
	 */
	public void setPlanCode(String planCode) {
		this.planCode = planCode;
	}

	/**
	 * @return the producerId
	 */
	public String getProducerId() {
		return producerId;
	}

	/**
	 * @param producerId the producerId to set
	 */
	public void setProducerId(String producerId) {
		this.producerId = producerId;
	}

	/**
	 * @return the profile
	 */
	public String getProfile() {
		return profile;
	}

	/**
	 * @param profile the profile to set
	 */
	public void setProfile(String profile) {
		this.profile = profile;
	}
    
	public Long getSeqNum() {
		return seqNum;
	}

	public void setSeqNum(Long seqNum) {
		this.seqNum = seqNum;
	}
	
	public void clearSession() {
		
		/**
		 * clear out the navigation bean so that tab state is defaulted
		 */
		resetNavigationState();
		mode = MODE_GENERAL;
		selectedTrx = null;
		reset();
	}
	
	public void reset() {
	    policyNumber = null;
	    cycleIdentifier = null;
	    planCode = null;
	    producerId = null;
	    profile = null;
	    seqNum = null;
	}
	
	/**
     * Reset the state of the navigation items.
     */
    private void resetNavigationState()
    {
        FacesUtils.resetManagedBean("NavigationBackingBean");
    }
}