package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the TOBBO table.
**/
public interface TobboModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the companyCode property.  
	 *  @param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value);
	
	/**
	 *  Returns the current value of the companyCode property.
	 *  @return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	@MetaData (size=3)	
	public String getCompanyCode();
	
	/**
	 *  Sets a new value to the tableSubset property.  
	 *  @param value New value for tableSubset property.
	 *  @see #getTableSubset
	 */
	public void setTableSubset(String value);
	
	/**
	 *  Returns the current value of the tableSubset property.
	 *  @return The value of the tableSubset property.
	 *  @see #setTableSubset
	 */
	@MetaData (size=3)	
	public String getTableSubset();
	
	/**
	 * @return Current value of property <em>tableSubsetList</em>.
	 */
	public List<String> getTableSubsetList();
	
	public void setTableSubsetList(List<String> value);

	
	/**
	 *  Sets a new value to the variationCode1 property.  
	 *  @param value New value for variationCode1 property.
	 *  @see #getVariationCode1
	 */
	public void setVariationCode1(String value);
	
	/**
	 *  Returns the current value of the variationCode1 property.
	 *  @return The value of the variationCode1 property.
	 *  @see #setVariationCode1
	 */
	@MetaData (size=1)	
	public String getVariationCode1();
	
	/**
	 *  Sets a new value to the variationCode2 property.  
	 *  @param value New value for variationCode2 property.
	 *  @see #getVariationCode2
	 */
	public void setVariationCode2(String value);
	
	/**
	 *  Returns the current value of the variationCode2 property.
	 *  @return The value of the variationCode2 property.
	 *  @see #setVariationCode2
	 */
	@MetaData (size=1)	
	public String getVariationCode2();
	
	/**
	 *  Sets a new value to the basePlanCode property.  
	 *  @param value New value for basePlanCode property.
	 *  @see #getBasePlanCode
	 */
	public void setBasePlanCode(String value);
	
	/**
	 *  Returns the current value of the basePlanCode property.
	 *  @return The value of the basePlanCode property.
	 *  @see #setBasePlanCode
	 */
	@MetaData (size=6)	
	public String getBasePlanCode();
	
	/**
	 *  Sets a new value to the coveragePlanCd property.  
	 *  @param value New value for coveragePlanCd property.
	 *  @see #getCoveragePlanCd
	 */
	public void setCoveragePlanCd(String value);
	
	/**
	 *  Returns the current value of the coveragePlanCd property.
	 *  @return The value of the coveragePlanCd property.
	 *  @see #setCoveragePlanCd
	 */
	@MetaData (size=6)	
	public String getCoveragePlanCd();
	
	/**
	 *  Sets a new value to the effectiveDate property.  
	 *  @param value New value for effectiveDate property.
	 *  @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value);
	
	/**
	 *  Returns the current value of the effectiveDate property.
	 *  @return The value of the effectiveDate property.
	 *  @see #setEffectiveDate
	 */
	public Date getEffectiveDate();
	
	/**
	 *  Sets a new value to the userArea property.  
	 *  @param value New value for userArea property.
	 *  @see #getUserArea
	 */
	public void setUserArea(String value);
	
	/**
	 *  Returns the current value of the userArea property.
	 *  @return The value of the userArea property.
	 *  @see #setUserArea
	 */
	@MetaData (size=8)	
	public String getUserArea();
	
	/**
	 *  Sets a new value to the spClsCommCode property.  
	 *  @param value New value for spClsCommCode property.
	 *  @see #getSpClsCommCode
	 */
	public void setSpClsCommCode(String value);
	
	/**
	 *  Returns the current value of the spClsCommCode property.
	 *  @return The value of the spClsCommCode property.
	 *  @see #setSpClsCommCode
	 */
	@MetaData (size=1)	
	public String getSpClsCommCode();
	
	/**
	 *  Sets a new value to the spClsDuration property.  
	 *  @param value New value for spClsDuration property.
	 *  @see #getSpClsDuration
	 */
	public void setSpClsDuration(Integer value);
	
	/**
	 *  Returns the current value of the spClsDuration property.
	 *  @return The value of the spClsDuration property.
	 *  @see #setSpClsDuration
	 */
	@MetaData (size=5)	
	public Integer getSpClsDuration();
	
	/**
	 *  Sets a new value to the spClsLimitInd property.  
	 *  @param value New value for spClsLimitInd property.
	 *  @see #getSpClsLimitInd
	 */
	public void setSpClsLimitInd(String value);
	
	/**
	 *  Returns the current value of the spClsLimitInd property.
	 *  @return The value of the spClsLimitInd property.
	 *  @see #setSpClsLimitInd
	 */
	@MetaData (size=1)	
	public String getSpClsLimitInd();
	
	/**
	 *  Sets a new value to the ratFctrCommCode property.  
	 *  @param value New value for ratFctrCommCode property.
	 *  @see #getRatFctrCommCode
	 */
	public void setRatFctrCommCode(String value);
	
	/**
	 *  Returns the current value of the ratFctrCommCode property.
	 *  @return The value of the ratFctrCommCode property.
	 *  @see #setRatFctrCommCode
	 */
	@MetaData (size=1)	
	public String getRatFctrCommCode();
	
	/**
	 *  Sets a new value to the ratFctrDuration property.  
	 *  @param value New value for ratFctrDuration property.
	 *  @see #getRatFctrDuration
	 */
	public void setRatFctrDuration(Integer value);
	
	/**
	 *  Returns the current value of the ratFctrDuration property.
	 *  @return The value of the ratFctrDuration property.
	 *  @see #setRatFctrDuration
	 */
	@MetaData (size=5)	
	public Integer getRatFctrDuration();
	
	/**
	 *  Sets a new value to the ratFctrDurLimI property.  
	 *  @param value New value for ratFctrDurLimI property.
	 *  @see #getRatFctrDurLimI
	 */
	public void setRatFctrDurLimI(String value);
	
	/**
	 *  Returns the current value of the ratFctrDurLimI property.
	 *  @return The value of the ratFctrDurLimI property.
	 *  @see #setRatFctrDurLimI
	 */
	@MetaData (size=1)	
	public String getRatFctrDurLimI();
	
	/**
	 *  Sets a new value to the ratFctrAmtInd property.  
	 *  @param value New value for ratFctrAmtInd property.
	 *  @see #getRatFctrAmtInd
	 */
	public void setRatFctrAmtInd(String value);
	
	/**
	 *  Returns the current value of the ratFctrAmtInd property.
	 *  @return The value of the ratFctrAmtInd property.
	 *  @see #setRatFctrAmtInd
	 */
	@MetaData (size=1)	
	public String getRatFctrAmtInd();
	
	/**
	 *  Sets a new value to the ratFctrAmtPct property.  
	 *  @param value New value for ratFctrAmtPct property.
	 *  @see #getRatFctrAmtPct
	 */
	public void setRatFctrAmtPct(Double value);
	
	/**
	 *  Returns the current value of the ratFctrAmtPct property.
	 *  @return The value of the ratFctrAmtPct property.
	 *  @see #setRatFctrAmtPct
	 */
	@MetaData (size=7, scale=2)
	public Double getRatFctrAmtPct();
	
	/**
	 *  Sets a new value to the ratFctrAmtLimI property.  
	 *  @param value New value for ratFctrAmtLimI property.
	 *  @see #getRatFctrAmtLimI
	 */
	public void setRatFctrAmtLimI(String value);
	
	/**
	 *  Returns the current value of the ratFctrAmtLimI property.
	 *  @return The value of the ratFctrAmtLimI property.
	 *  @see #setRatFctrAmtLimI
	 */
	@MetaData (size=1)	
	public String getRatFctrAmtLimI();
	
	/**
	 *  Sets a new value to the flatExCommCode property.  
	 *  @param value New value for flatExCommCode property.
	 *  @see #getFlatExCommCode
	 */
	public void setFlatExCommCode(String value);
	
	/**
	 *  Returns the current value of the flatExCommCode property.
	 *  @return The value of the flatExCommCode property.
	 *  @see #setFlatExCommCode
	 */
	@MetaData (size=1)	
	public String getFlatExCommCode();
	
	/**
	 *  Sets a new value to the flatExDur property.  
	 *  @param value New value for flatExDur property.
	 *  @see #getFlatExDur
	 */
	public void setFlatExDur(Integer value);
	
	/**
	 *  Returns the current value of the flatExDur property.
	 *  @return The value of the flatExDur property.
	 *  @see #setFlatExDur
	 */
	@MetaData (size=5)	
	public Integer getFlatExDur();
	
	/**
	 *  Sets a new value to the flatExDurLimI property.  
	 *  @param value New value for flatExDurLimI property.
	 *  @see #getFlatExDurLimI
	 */
	public void setFlatExDurLimI(String value);
	
	/**
	 *  Returns the current value of the flatExDurLimI property.
	 *  @return The value of the flatExDurLimI property.
	 *  @see #setFlatExDurLimI
	 */
	@MetaData (size=1)	
	public String getFlatExDurLimI();
	
	/**
	 *  Sets a new value to the flatExAccumInd property.  
	 *  @param value New value for flatExAccumInd property.
	 *  @see #getFlatExAccumInd
	 */
	public void setFlatExAccumInd(String value);
	
	/**
	 *  Returns the current value of the flatExAccumInd property.
	 *  @return The value of the flatExAccumInd property.
	 *  @see #setFlatExAccumInd
	 */
	@MetaData (size=1)	
	public String getFlatExAccumInd();
	
	/**
	 *  Sets a new value to the flatExAmount property.  
	 *  @param value New value for flatExAmount property.
	 *  @see #getFlatExAmount
	 */
	public void setFlatExAmount(Double value);
	
	/**
	 *  Returns the current value of the flatExAmount property.
	 *  @return The value of the flatExAmount property.
	 *  @see #setFlatExAmount
	 */
	@MetaData (size=7, scale=2)
	public Double getFlatExAmount();
	
	/**
	 *  Sets a new value to the flatExAmtLimI property.  
	 *  @param value New value for flatExAmtLimI property.
	 *  @see #getFlatExAmtLimI
	 */
	public void setFlatExAmtLimI(String value);
	
	/**
	 *  Returns the current value of the flatExAmtLimI property.
	 *  @return The value of the flatExAmtLimI property.
	 *  @see #setFlatExAmtLimI
	 */
	@MetaData (size=1)	
	public String getFlatExAmtLimI();
	

}
