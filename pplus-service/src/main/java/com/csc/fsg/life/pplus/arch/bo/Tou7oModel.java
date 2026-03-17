package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the TOU7O table.
**/
public interface Tou7oModel 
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
	 *  Sets a new value to the channel property.  
	 *  @param value New value for channel property.
	 *  @see #getChannel
	 */
	public void setChannel(String value);
	
	/**
	 *  Returns the current value of the channel property.
	 *  @return The value of the channel property.
	 *  @see #setChannel
	 */
	@MetaData (size=6)	
	public String getChannel();
	
	/**
	 *  Sets a new value to the productGrouping property.  
	 *  @param value New value for productGrouping property.
	 *  @see #getProductGrouping
	 */
	public void setProductGrouping(String value);
	
	/**
	 *  Returns the current value of the productGrouping property.
	 *  @return The value of the productGrouping property.
	 *  @see #setProductGrouping
	 */
	@MetaData (size=15)	
	public String getProductGrouping();
	
	/**
	 *  Sets a new value to the flexcompPlan property.  
	 *  @param value New value for flexcompPlan property.
	 *  @see #getFlexcompPlan
	 */
	public void setFlexcompPlan(String value);
	
	/**
	 *  Returns the current value of the flexcompPlan property.
	 *  @return The value of the flexcompPlan property.
	 *  @see #setFlexcompPlan
	 */
	@MetaData (size=10)	
	public String getFlexcompPlan();
	
	/**
	 *  Sets a new value to the effDate property.  
	 *  @param value New value for effDate property.
	 *  @see #getEffDate
	 */
	public void setEffDate(Date value);
	
	/**
	 *  Returns the current value of the effDate property.
	 *  @return The value of the effDate property.
	 *  @see #setEffDate
	 */
	public Date getEffDate();
	
	/**
	 *  Sets a new value to the fcProduct property.  
	 *  @param value New value for fcProduct property.
	 *  @see #getFcProduct
	 */
	public void setFcProduct(String value);
	
	/**
	 *  Returns the current value of the fcProduct property.
	 *  @return The value of the fcProduct property.
	 *  @see #setFcProduct
	 */
	@MetaData (size=30)	
	public String getFcProduct();
	
	/**
	 *  Sets a new value to the fcShow property.  
	 *  @param value New value for fcShow property.
	 *  @see #getFcShow
	 */
	public void setFcShow(String value);
	
	/**
	 *  Returns the current value of the fcShow property.
	 *  @return The value of the fcShow property.
	 *  @see #setFcShow
	 */
	@MetaData (size=1)	
	public String getFcShow();
	
	/**
	 *  Sets a new value to the fytDesc property.  
	 *  @param value New value for fytDesc property.
	 *  @see #getFytDesc
	 */
	public void setFytDesc(String value);
	
	/**
	 *  Returns the current value of the fytDesc property.
	 *  @return The value of the fytDesc property.
	 *  @see #setFytDesc
	 */
	@MetaData (size=40)	
	public String getFytDesc();
	
	/**
	 *  Sets a new value to the fytTotalPoints property.  
	 *  @param value New value for fytTotalPoints property.
	 *  @see #getFytTotalPoints
	 */
	public void setFytTotalPoints(Double value);
	
	/**
	 *  Returns the current value of the fytTotalPoints property.
	 *  @return The value of the fytTotalPoints property.
	 *  @see #setFytTotalPoints
	 */
	@MetaData (size=9, scale=4)
	public Double getFytTotalPoints();
	
	/**
	 *  Sets a new value to the fytMaxPtsForWa property.  
	 *  @param value New value for fytMaxPtsForWa property.
	 *  @see #getFytMaxPtsForWa
	 */
	public void setFytMaxPtsForWa(Double value);
	
	/**
	 *  Returns the current value of the fytMaxPtsForWa property.
	 *  @return The value of the fytMaxPtsForWa property.
	 *  @see #setFytMaxPtsForWa
	 */
	@MetaData (size=9, scale=4)
	public Double getFytMaxPtsForWa();
	
	/**
	 *  Sets a new value to the fyeDesc property.  
	 *  @param value New value for fyeDesc property.
	 *  @see #getFyeDesc
	 */
	public void setFyeDesc(String value);
	
	/**
	 *  Returns the current value of the fyeDesc property.
	 *  @return The value of the fyeDesc property.
	 *  @see #setFyeDesc
	 */
	@MetaData (size=40)	
	public String getFyeDesc();
	
	/**
	 *  Sets a new value to the fyeTotalPoints property.  
	 *  @param value New value for fyeTotalPoints property.
	 *  @see #getFyeTotalPoints
	 */
	public void setFyeTotalPoints(Double value);
	
	/**
	 *  Returns the current value of the fyeTotalPoints property.
	 *  @return The value of the fyeTotalPoints property.
	 *  @see #setFyeTotalPoints
	 */
	@MetaData (size=9, scale=4)
	public Double getFyeTotalPoints();
	
	/**
	 *  Sets a new value to the fyeMaxPtsForWa property.  
	 *  @param value New value for fyeMaxPtsForWa property.
	 *  @see #getFyeMaxPtsForWa
	 */
	public void setFyeMaxPtsForWa(Double value);
	
	/**
	 *  Returns the current value of the fyeMaxPtsForWa property.
	 *  @return The value of the fyeMaxPtsForWa property.
	 *  @see #setFyeMaxPtsForWa
	 */
	@MetaData (size=9, scale=4)
	public Double getFyeMaxPtsForWa();
	
	/**
	 *  Sets a new value to the annDesc property.  
	 *  @param value New value for annDesc property.
	 *  @see #getAnnDesc
	 */
	public void setAnnDesc(String value);
	
	/**
	 *  Returns the current value of the annDesc property.
	 *  @return The value of the annDesc property.
	 *  @see #setAnnDesc
	 */
	@MetaData (size=40)	
	public String getAnnDesc();
	
	/**
	 *  Sets a new value to the annTotalPoints property.  
	 *  @param value New value for annTotalPoints property.
	 *  @see #getAnnTotalPoints
	 */
	public void setAnnTotalPoints(Double value);
	
	/**
	 *  Returns the current value of the annTotalPoints property.
	 *  @return The value of the annTotalPoints property.
	 *  @see #setAnnTotalPoints
	 */
	@MetaData (size=9, scale=4)
	public Double getAnnTotalPoints();
	
	/**
	 *  Sets a new value to the annMaxPtsForWa property.  
	 *  @param value New value for annMaxPtsForWa property.
	 *  @see #getAnnMaxPtsForWa
	 */
	public void setAnnMaxPtsForWa(Double value);
	
	/**
	 *  Returns the current value of the annMaxPtsForWa property.
	 *  @return The value of the annMaxPtsForWa property.
	 *  @see #setAnnMaxPtsForWa
	 */
	@MetaData (size=9, scale=4)
	public Double getAnnMaxPtsForWa();
	
	/**
	 *  Sets a new value to the renDesc property.  
	 *  @param value New value for renDesc property.
	 *  @see #getRenDesc
	 */
	public void setRenDesc(String value);
	
	/**
	 *  Returns the current value of the renDesc property.
	 *  @return The value of the renDesc property.
	 *  @see #setRenDesc
	 */
	@MetaData (size=40)	
	public String getRenDesc();
	
	/**
	 *  Sets a new value to the renTotalPoints property.  
	 *  @param value New value for renTotalPoints property.
	 *  @see #getRenTotalPoints
	 */
	public void setRenTotalPoints(Double value);
	
	/**
	 *  Returns the current value of the renTotalPoints property.
	 *  @return The value of the renTotalPoints property.
	 *  @see #setRenTotalPoints
	 */
	@MetaData (size=9, scale=4)
	public Double getRenTotalPoints();
	
	/**
	 *  Sets a new value to the renMaxPtsForWa property.  
	 *  @param value New value for renMaxPtsForWa property.
	 *  @see #getRenMaxPtsForWa
	 */
	public void setRenMaxPtsForWa(Double value);
	
	/**
	 *  Returns the current value of the renMaxPtsForWa property.
	 *  @return The value of the renMaxPtsForWa property.
	 *  @see #setRenMaxPtsForWa
	 */
	@MetaData (size=9, scale=4)
	public Double getRenMaxPtsForWa();
	
	/**
	 *  Sets a new value to the fcValue1Desc property.  
	 *  @param value New value for fcValue1Desc property.
	 *  @see #getFcValue1Desc
	 */
	public void setFcValue1Desc(String value);
	
	/**
	 *  Returns the current value of the fcValue1Desc property.
	 *  @return The value of the fcValue1Desc property.
	 *  @see #setFcValue1Desc
	 */
	@MetaData (size=20)	
	public String getFcValue1Desc();
	
	/**
	 *  Sets a new value to the fcValue1 property.  
	 *  @param value New value for fcValue1 property.
	 *  @see #getFcValue1
	 */
	public void setFcValue1(Double value);
	
	/**
	 *  Returns the current value of the fcValue1 property.
	 *  @return The value of the fcValue1 property.
	 *  @see #setFcValue1
	 */
	@MetaData (size=9, scale=4)
	public Double getFcValue1();
	
	/**
	 *  Sets a new value to the fcValue2Desc property.  
	 *  @param value New value for fcValue2Desc property.
	 *  @see #getFcValue2Desc
	 */
	public void setFcValue2Desc(String value);
	
	/**
	 *  Returns the current value of the fcValue2Desc property.
	 *  @return The value of the fcValue2Desc property.
	 *  @see #setFcValue2Desc
	 */
	@MetaData (size=20)	
	public String getFcValue2Desc();
	
	/**
	 *  Sets a new value to the fcValue2 property.  
	 *  @param value New value for fcValue2 property.
	 *  @see #getFcValue2
	 */
	public void setFcValue2(Double value);
	
	/**
	 *  Returns the current value of the fcValue2 property.
	 *  @return The value of the fcValue2 property.
	 *  @see #setFcValue2
	 */
	@MetaData (size=9, scale=4)
	public Double getFcValue2();
	
	/**
	 *  Sets a new value to the fcValue3Desc property.  
	 *  @param value New value for fcValue3Desc property.
	 *  @see #getFcValue3Desc
	 */
	public void setFcValue3Desc(String value);
	
	/**
	 *  Returns the current value of the fcValue3Desc property.
	 *  @return The value of the fcValue3Desc property.
	 *  @see #setFcValue3Desc
	 */
	@MetaData (size=20)	
	public String getFcValue3Desc();
	
	/**
	 *  Sets a new value to the fcValue3 property.  
	 *  @param value New value for fcValue3 property.
	 *  @see #getFcValue3
	 */
	public void setFcValue3(Double value);
	
	/**
	 *  Returns the current value of the fcValue3 property.
	 *  @return The value of the fcValue3 property.
	 *  @see #setFcValue3
	 */
	@MetaData (size=9, scale=4)
	public Double getFcValue3();
	
	/**
	 *  Sets a new value to the fcValue4Desc property.  
	 *  @param value New value for fcValue4Desc property.
	 *  @see #getFcValue4Desc
	 */
	public void setFcValue4Desc(String value);
	
	/**
	 *  Returns the current value of the fcValue4Desc property.
	 *  @return The value of the fcValue4Desc property.
	 *  @see #setFcValue4Desc
	 */
	@MetaData (size=20)	
	public String getFcValue4Desc();
	
	/**
	 *  Sets a new value to the fcValue4 property.  
	 *  @param value New value for fcValue4 property.
	 *  @see #getFcValue4
	 */
	public void setFcValue4(Double value);
	
	/**
	 *  Returns the current value of the fcValue4 property.
	 *  @return The value of the fcValue4 property.
	 *  @see #setFcValue4
	 */
	@MetaData (size=9, scale=4)
	public Double getFcValue4();
	
	/**
	 *  Sets a new value to the fcValue5Desc property.  
	 *  @param value New value for fcValue5Desc property.
	 *  @see #getFcValue5Desc
	 */
	public void setFcValue5Desc(String value);
	
	/**
	 *  Returns the current value of the fcValue5Desc property.
	 *  @return The value of the fcValue5Desc property.
	 *  @see #setFcValue5Desc
	 */
	@MetaData (size=20)	
	public String getFcValue5Desc();
	
	/**
	 *  Sets a new value to the fcValue5 property.  
	 *  @param value New value for fcValue5 property.
	 *  @see #getFcValue5
	 */
	public void setFcValue5(Double value);
	
	/**
	 *  Returns the current value of the fcValue5 property.
	 *  @return The value of the fcValue5 property.
	 *  @see #setFcValue5
	 */
	@MetaData (size=9, scale=4)
	public Double getFcValue5();
	

}
