package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications: ENH1301 */

public interface CycleParmModel extends UserContextAware{

	/**
	 * Sets a new value to the sourceDB property.
	 * 
	 * @param value
	 *            New value for sourceDB property.
	 * @see #getSourceDB
	 */
	public void setSourceDB(String value);

	/**
	 * Returns the current value of the sourceDB property.
	 * 
	 * @return The value of the sourceDB property.
	 * @see #setSourceDB
	 */
	@MetaData(size = 8)
	public String getSourceDB();
	
	/**
	 * Sets a new value to the TargetDB property.
	 * 
	 * @param value
	 *            New value for TargetDB property.
	 * @see #getTargetDB
	 */
	public void setTargetDB(String value);

	/**
	 * Returns the current value of the TargetDB property.
	 * 
	 * @return The value of the TargetDB property.
	 * @see #setTargetDB
	 */
	@MetaData(size = 8)
	public String getTargetDB();
	
	/**
	 * Sets a new value to the cycleDate property.
	 * 
	 * @param value
	 *            New value for cycleDate property.
	 * @see #getCycleDate
	 */
	public void setCycleDate(Date value);

	/**
	 * Returns the current value of the cycleDate property.
	 * 
	 * @return The value of the cycleDate property.
	 * @see #setCycleDate
	 */
	public Date getCycleDate();
	
	/**
	 * Sets a new value to the PayProcessInd property.
	 * 
	 * @param value
	 *            New value for PayProcessInd property.
	 * @see #getPayProcessInd
	 */
	public void setPayInd(String value);

	/**
	 * Returns the current value of the PayProcessInd property.
	 * 
	 * @return The value of the PayProcessInd property.
	 * @see #setPayProcessInd
	 */
	@MetaData(size = 1)
	public String getPayInd();
	
	/**
	 * Sets a new value to the RollOverInd property.
	 * 
	 * @param value
	 *            New value for RollOverInd property.
	 * @see #getRolloverInd
	 */
	public void setRolloverInd(String value);

	/**
	 * Returns the current value of the RollOverInd property.
	 * 
	 * @return The value of the RollOverInd property.
	 * @see #setRolloverInd
	 */
	@MetaData(size = 1)
	public String getRolloverInd();
	

	/**
	 * Sets a new value to the TaxReporting property.
	 * 
	 * @param value
	 *            New value for TaxReportingInd property.
	 * @see #getTaxReportingInd
	 */
	public void setTax1099Ind(String value);

	/**
	 * Returns the current value of the TaxReportingInd property.
	 * 
	 * @return The value of the TaxReportingInd property.
	 * @see #setTaxReportingInd
	 */
	@MetaData(size = 1)
	public String getTax1099Ind();
	
	/**
	 * Sets a new value to the AssetBasedCommInd property.
	 * 
	 * @param value
	 *            New value for AssetBasedCommInd property.
	 * @see #getAssetBasedCommInd
	 */
	public void setAssetBasedCommInd(String value);

	/**
	 * Returns the current value of the AssetBasedCommInd property.
	 * 
	 * @return The value of the AssetBasedCommInd property.
	 * @see #setAssetBasedCommInd
	 */
	@MetaData(size = 1)
	public String getAssetBasedCommInd();
	
	/**
	 * Sets a new value to the pendingPayPurgeInd property.
	 * 
	 * @param value
	 *            New value for pendingPayPurgeInd property.
	 * @see #getPendingPayPurgeInd
	 */
	public void setPendingPayPurgeInd(String value);

	/**
	 * Returns the current value of the pendingPayPurgeInd property.
	 * 
	 * @return The value of the pendingPayPurgeInd property.
	 * @see #setPendingPayPurgeInd
	 */
	@MetaData(size = 1)
	public String getPendingPayPurgeInd();
	
	/**
	 * Returns the current value of the cycleCheck property.
	 * 
	 * @return The value of the cycleCheck property.
	 * @see #getcycleCheck
	 */
	@MetaData(size = 1)
	
	public String getActiveInd() ;

	/**
	 * Sets a new value to the cycleCheck property.
	 * 
	 * @param value
	 *            New value for cycleCheck property.
	 * @see #setcycleCheck
	 */
	
	public void setActiveInd(String activeInd) ;

	/**
	 * Returns the current value of the cycleQualifier property.
	 * 
	 * @return The value of the cycleQualifier property.
	 * @see #getcycleQualifier
	 */
	@MetaData(size = 8,avref="CYCLEQUALIFIER")
	public String getCycleQualifier() ;
	/**
	 * Sets a new value to the cycleQualifier property.
	 * 
	 * @param value
	 *            New value for cycleQualifier property.
	 * @see #setcycleQualifier
	 */
	
	public void setCycleQualifier(String cycleQualifier) ;
	/**
	 * Returns the current value of the accuredCommOrLiabilityExp property.
	 * 
	 * @return The value of the accuredCommOrLiabilityExp property.
	 * @see #getaccuredCommOrLiabilityExp
	 */
	@MetaData(size = 1)
	public String getAccuredCommOrLiabilityExp() ;
	/**
	 * Sets a new value to the accuredCommOrLiabilityExp property.
	 * 
	 * @param value
	 *            New value for accuredCommOrLiabilityExp property.
	 * @see #setAccuredCommOrLiabilityExp
	 */
	
	public void setAccuredCommOrLiabilityExp(String accuredCommOrLiabilityExp) ;
	/**
	 * Returns the current value of the zeroCommDelete property.
	 * 
	 * @return The value of the zeroCommDelete property.
	 * @see #getzeroCommDelete
	 */
	@MetaData(size = 1)
	public String getZeroCommDelInd() ;
	
	/**
	 * Sets a new value to the zeroCommDelete property.
	 * 
	 * @param value
	 *            New value for zeroCommDelete property.
	 * @see #setzeroCommDelete
	 */
	
	public void setZeroCommDelInd(String zeroCommDelete) ;
	
	/**
	 * Returns the current value of the almostAdminFile property.
	 * 
	 * @return The value of the almostAdminFile property.
	 * @see #getalmostAdminFile
	 */
	@MetaData(size = 20)
	
	public String getAlmostAdminFile() ;

	/**
	 * Sets a new value to the almostAdminFile property.
	 * 
	 * @param value
	 *            New value for almostAdminFile property.
	 * @see #setalmostAdminFile
	 */
	
	public void setAlmostAdminFile(String almostAdminFile) ;
	
	@MetaData(size = 1)
	public String getContEdConsolidInd() ;
	
	/**
	 * Sets a new value to the ContEdConsolidInd property.
	 * 
	 * @param value
	 *            New value for ContEdConsolidInd property.
	 * @see #setContEdConsolidInd
	 */
	
	public void setContEdConsolidInd(String contEdConsolidInd) ;
	
	@MetaData(size = 1)
	public String getContEdExtInd() ;
	
	public void setContEdExtInd(String contEdExtInd) ;
	
	@MetaData(size = 1)
	public String getApptExtractInd() ;
	
	public void setApptExtractInd(String apptExtractInd) ;
	
	@MetaData(size = 1)
	public String getBgCheckInd() ;
	
	public void setBgCheckInd(String bgCheckInd) ;
	
	/**
	 *  Sets a new value to the lastChgOperator property.  
	 *  @param value New value for lastChgOperator property.
	 *  @see #getLastChgOperator
	 */
	public void setLastChgOperator(String value);
	
	/**
	 *  Returns the current value of the lastChgOperator property.
	 *  @return The value of the lastChgOperator property.
	 *  @see #setLastChgOperator
	 */
	@MetaData (size=8)	
	public String getLastChgOperator();
	
	/**
	 *  Sets a new value to the lastChangeDte property.  
	 *  @param value New value for lastChangeDte property.
	 *  @see #getLastChangeDte
	 */
	public void setLastChangeDte(Date value);
	
	/**
	 *  Returns the current value of the lastChangeDte property.
	 *  @return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getLastChangeDte();
	
	@MetaData(size = 8,avref="CompRulesSource")
	public String getCompRuleSource() ;
	
	public void setCompRuleSource(String compRuleSource) ;
	
	@MetaData (size=3)
	public String getMasterCompanyCode();

	public void setMasterCompanyCode(String masterCompanyCode);
}
