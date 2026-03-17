/** This is a data store class for the person version of the summary bar
  *
  */
package com.csc.fsg.life.webapp.bw.common;

public class SummaryBarViewHelper
{
  // Everything that goes in the session should have one of these!
  public static final String SESSION_KEY = "SummaryBarViewHelper_SessionKey";

  public static final int    LABEL_NONE       		= 0;
  public static final int    LABEL_OWNER      		= 1;

  public static final int    MODE_GENERAL     		= 0;
  public static final int 	 MODE_PLAN   			= 1;
  public static final int 	 MODE_TABLE_MGMT   		= 2;
  public static final int    MODE_FORMULA_BUILDER	= 3;
  public static final int    MODE_PLAN_EXTRACT		= 4;

  // Control Data
  private int     summaryMode;       // controls at the highest level which summary bar is shown.

  // General Data
  private int     nameLabel;         // holds an int value indicating which name label to use.
  private String  companyCode;
  
  // Plan
  private String planID;
  private String planName;
  
 //Table
  private String tableId;
  private String tableIdName;
  
  // Producer
  private String producerName;
  private String producerID;
  private String taxID;
  private String npn;
  private String nationalProdNo;
  // Policy
  private String statCompanyCode;
  private String insuredLastName;
  private String policyID;
// Plan extract
  
  private String groupIdName;
  
  
  public SummaryBarViewHelper()
  {
    // Control
    summaryMode        = MODE_GENERAL;

    // General
    nameLabel          = LABEL_OWNER;
    companyCode		   = "";
    
    // Plan
    planID		   	   = "";
    planName		   = "";
    
    //Table
    tableId			   = "";
    tableIdName          = "";

    // Producer
    producerName	   = "";
    producerID		   = "";
    taxID			   = "";
    npn				   = "";
    
    // Policy
    statCompanyCode	   = "";
    insuredLastName	   = "";
    policyID		   = "";  
    
    //Plan Exract
    groupIdName        = "";
  }

  // Clear Function
  public void clearAll()
  {
    // Control
    summaryMode        = MODE_GENERAL;

    // General
    nameLabel          = LABEL_OWNER;
    companyCode		   = "";
    
    // Plan
    planID		   	   = "";
    planName		   = "";
    
    //Table
    tableId			   = "";
    tableIdName          = "";
    
    // Producer
    producerName	   = "";
    producerID		   = "";
    taxID			   = "";
    npn				   = "";
    
    // Policy
    statCompanyCode	   = "";
    insuredLastName	   = "";
    policyID		   = "";

  //Plan Exract
    groupIdName        = "";
  }


  // Control Gets ---------------------------------------------------------------
  public int getSummaryMode()
  {
    return summaryMode;
  }

  // General Gets ---------------------------------------------------------------
  public int getNameLabel()
  {
    return nameLabel;
  }



  // ----------------------------------------------------------------------------
  // ----------------------------------------------------------------------------

  // Control Sets ---------------------------------------------------------------
  public void setSummaryMode( int in )
  {
    summaryMode = in;
  }

  // General Sets ---------------------------------------------------------------
  public void setNameLabel( int in )
  {
    nameLabel = in;
  }

/**
 * @return the companyCode
 */
public String getCompanyCode() {
	return companyCode;
}

/**
 * @param companyCode the companyCode to set
 */
public void setCompanyCode(String companyCode) {
	this.companyCode = companyCode;
}

/**
 * @return the planID
 */
public String getPlanID() {
	return planID;
}

/**
 * @param planID the planID to set
 */
public void setPlanID(String planID) {
	this.planID = planID;
}

/**
 * @return the planName
 */
public String getPlanName() {
	return planName.toUpperCase();
}

/**
 * @param planName the planName to set
 */
public void setPlanName(String planName) {
	this.planName = planName;
}

/**
 * @return the tableId
 */
public String getTableId() {
	return tableId;
}

/**
 * @param tableId the tableId to set
 */
public void setTableId(String tableId) {
	this.tableId = tableId;
}

/**
 * @return the tableIdName
 */
public String getTableIdName() {
	return tableIdName;
}

/**
 * @param tableIdName the tableIdName to set
 */
public void setTableIdName(String tableIdName) {
	this.tableIdName = tableIdName;
}

/**
 * @return the producerName
 */
public String getProducerName() {
	return producerName;
}

/**
 * @param producerName the producerName to set
 */
public void setProducerName(String producerName) {
	this.producerName = producerName;
}

/**
 * @return the producerID
 */
public String getProducerID() {
	return producerID;
}

/**
 * @param producerID the producerID to set
 */
public void setProducerID(String producerID) {
	this.producerID = producerID;
}

/**
 * @return the taxID
 */
public String getTaxID() {
	return taxID;
}

/**
 * @param taxID the taxID to set
 */
public void setTaxID(String taxID) {
	this.taxID = taxID;
}

/**
 * @return the npn
 */
public String getNpn() {
	return npn;
}

/**
 * @param npn the npn to set
 */
public void setNpn(String npn) {
	this.npn = npn;
}

/**
 * @return the statCompanyCode
 */
public String getStatCompanyCode() {
	return statCompanyCode;
}

/**
 * @param statCompanyCode the statCompanyCode to set
 */
public void setStatCompanyCode(String statCompanyCode) {
	this.statCompanyCode = statCompanyCode;
}

/**
 * @return the insuredLastName
 */
public String getInsuredLastName() {
	return insuredLastName;
}

/**
 * @param insuredLastName the insuredLastName to set
 */
public void setInsuredLastName(String insuredLastName) {
	this.insuredLastName = insuredLastName;
}

/**
 * @return the policyID
 */
public String getPolicyID() {
	return policyID;
}

/**
 * @param policyID the policyID to set
 */
public void setPolicyID(String policyID) {
	this.policyID = policyID;
}

/**
 * @param groupIdName the groupIdName to set
 */
public void setGroupIdName(String groupIdName) {
	this.groupIdName = groupIdName;
}

/**
 * @return the groupIdName
 */
public String getGroupIdName() {
	return groupIdName;
}

public void setNationalProdNo(String nationalProdNo) {
	this.nationalProdNo = nationalProdNo;
}
public String getNationalProdNo() {
	return nationalProdNo;
}


}













