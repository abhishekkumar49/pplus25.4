package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the TOU7O table.
**/
public class Tou7oModelImpl 
	extends BaseBusinessObject
	implements Tou7oModel
{

	private String companyCode;
	private String channel;
	private String productGrouping;
	private String flexcompPlan;
	private Date effDate;
	private String fcProduct;
	private String fcShow;
	private String fytDesc;
	private Double fytTotalPoints;
	private Double fytMaxPtsForWa;
	private String fyeDesc;
	private Double fyeTotalPoints;
	private Double fyeMaxPtsForWa;
	private String annDesc;
	private Double annTotalPoints;
	private Double annMaxPtsForWa;
	private String renDesc;
	private Double renTotalPoints;
	private Double renMaxPtsForWa;
	private String fcValue1Desc;
	private Double fcValue1;
	private String fcValue2Desc;
	private Double fcValue2;
	private String fcValue3Desc;
	private Double fcValue3;
	private String fcValue4Desc;
	private Double fcValue4;
	private String fcValue5Desc;
	private Double fcValue5;

	/**
	   Creates a new Tou7oModelImpl object.
	**/
	public Tou7oModelImpl()
	{
	}

	/**
	   Creates this object and initializes all fields
	   and sub-objects with default values.   In addition, initializes 
	   the user context.
	   @param userContext the user context.
	   @throws BusinessObjectException If there is an initialization problem.
	**/
    public void init(UserContext userContext) 
        throws BusinessObjectException
    {
        if (isInitialized())
        	return;
        	
        setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	/**
	   Creates a new Tou7oModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Tou7oModelImpl(Tou7oModel model)
	{
		companyCode = model.getCompanyCode();
		channel = model.getChannel();
		productGrouping = model.getProductGrouping();
		flexcompPlan = model.getFlexcompPlan();
		effDate = model.getEffDate();
		fcProduct = model.getFcProduct();
		fcShow = model.getFcShow();
		fytDesc = model.getFytDesc();
		fytTotalPoints = model.getFytTotalPoints();
		fytMaxPtsForWa = model.getFytMaxPtsForWa();
		fyeDesc = model.getFyeDesc();
		fyeTotalPoints = model.getFyeTotalPoints();
		fyeMaxPtsForWa = model.getFyeMaxPtsForWa();
		annDesc = model.getAnnDesc();
		annTotalPoints = model.getAnnTotalPoints();
		annMaxPtsForWa = model.getAnnMaxPtsForWa();
		renDesc = model.getRenDesc();
		renTotalPoints = model.getRenTotalPoints();
		renMaxPtsForWa = model.getRenMaxPtsForWa();
		fcValue1Desc = model.getFcValue1Desc();
		fcValue1 = model.getFcValue1();
		fcValue2Desc = model.getFcValue2Desc();
		fcValue2 = model.getFcValue2();
		fcValue3Desc = model.getFcValue3Desc();
		fcValue3 = model.getFcValue3();
		fcValue4Desc = model.getFcValue4Desc();
		fcValue4 = model.getFcValue4();
		fcValue5Desc = model.getFcValue5Desc();
		fcValue5 = model.getFcValue5();
	}

	/**
	 *  Sets a new value to the companyCode property.
	 *	@param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value)
	{
		this.companyCode = value;
	}

	/**
	 *  Returns the current value of the companyCode property.
#renderdoc($columnData)
	 *	@return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return this.companyCode;
	}	
	
	/**
	 *  Sets a new value to the channel property.
	 *	@param value New value for channel property.
	 *  @see #getChannel
	 */
	public void setChannel(String value)
	{
		this.channel = value;
	}

	/**
	 *  Returns the current value of the channel property.
#renderdoc($columnData)
	 *	@return The value of the channel property.
	 *  @see #setChannel
	 */
	public String getChannel()
	{
		return this.channel;
	}	
	
	/**
	 *  Sets a new value to the productGrouping property.
	 *	@param value New value for productGrouping property.
	 *  @see #getProductGrouping
	 */
	public void setProductGrouping(String value)
	{
		this.productGrouping = value;
	}

	/**
	 *  Returns the current value of the productGrouping property.
#renderdoc($columnData)
	 *	@return The value of the productGrouping property.
	 *  @see #setProductGrouping
	 */
	public String getProductGrouping()
	{
		return this.productGrouping;
	}	
	
	/**
	 *  Sets a new value to the flexcompPlan property.
	 *	@param value New value for flexcompPlan property.
	 *  @see #getFlexcompPlan
	 */
	public void setFlexcompPlan(String value)
	{
		this.flexcompPlan = value;
	}

	/**
	 *  Returns the current value of the flexcompPlan property.
#renderdoc($columnData)
	 *	@return The value of the flexcompPlan property.
	 *  @see #setFlexcompPlan
	 */
	public String getFlexcompPlan()
	{
		return this.flexcompPlan;
	}	
	
	/**
	 *  Sets a new value to the effDate property.
	 *	@param value New value for effDate property.
	 *  @see #getEffDate
	 */
	public void setEffDate(Date value)
	{
		this.effDate = value;
	}

	/**
	 *  Returns the current value of the effDate property.
#renderdoc($columnData)
	 *	@return The value of the effDate property.
	 *  @see #setEffDate
	 */
	public Date getEffDate()
	{
		return this.effDate;
	}	
	
	/**
	 *  Sets a new value to the fcProduct property.
	 *	@param value New value for fcProduct property.
	 *  @see #getFcProduct
	 */
	public void setFcProduct(String value)
	{
		this.fcProduct = value;
	}

	/**
	 *  Returns the current value of the fcProduct property.
#renderdoc($columnData)
	 *	@return The value of the fcProduct property.
	 *  @see #setFcProduct
	 */
	public String getFcProduct()
	{
		return this.fcProduct;
	}	
	
	/**
	 *  Sets a new value to the fcShow property.
	 *	@param value New value for fcShow property.
	 *  @see #getFcShow
	 */
	public void setFcShow(String value)
	{
		this.fcShow = value;
	}

	/**
	 *  Returns the current value of the fcShow property.
#renderdoc($columnData)
	 *	@return The value of the fcShow property.
	 *  @see #setFcShow
	 */
	public String getFcShow()
	{
		return this.fcShow;
	}	
	
	/**
	 *  Sets a new value to the fytDesc property.
	 *	@param value New value for fytDesc property.
	 *  @see #getFytDesc
	 */
	public void setFytDesc(String value)
	{
		this.fytDesc = value;
	}

	/**
	 *  Returns the current value of the fytDesc property.
#renderdoc($columnData)
	 *	@return The value of the fytDesc property.
	 *  @see #setFytDesc
	 */
	public String getFytDesc()
	{
		return this.fytDesc;
	}	
	
	/**
	 *  Sets a new value to the fytTotalPoints property.
	 *	@param value New value for fytTotalPoints property.
	 *  @see #getFytTotalPoints
	 */
	public void setFytTotalPoints(Double value)
	{
		this.fytTotalPoints = value;
	}

	/**
	 *  Returns the current value of the fytTotalPoints property.
#renderdoc($columnData)
	 *	@return The value of the fytTotalPoints property.
	 *  @see #setFytTotalPoints
	 */
	public Double getFytTotalPoints()
	{
		return this.fytTotalPoints;
	}	
	
	/**
	 *  Sets a new value to the fytMaxPtsForWa property.
	 *	@param value New value for fytMaxPtsForWa property.
	 *  @see #getFytMaxPtsForWa
	 */
	public void setFytMaxPtsForWa(Double value)
	{
		this.fytMaxPtsForWa = value;
	}

	/**
	 *  Returns the current value of the fytMaxPtsForWa property.
#renderdoc($columnData)
	 *	@return The value of the fytMaxPtsForWa property.
	 *  @see #setFytMaxPtsForWa
	 */
	public Double getFytMaxPtsForWa()
	{
		return this.fytMaxPtsForWa;
	}	
	
	/**
	 *  Sets a new value to the fyeDesc property.
	 *	@param value New value for fyeDesc property.
	 *  @see #getFyeDesc
	 */
	public void setFyeDesc(String value)
	{
		this.fyeDesc = value;
	}

	/**
	 *  Returns the current value of the fyeDesc property.
#renderdoc($columnData)
	 *	@return The value of the fyeDesc property.
	 *  @see #setFyeDesc
	 */
	public String getFyeDesc()
	{
		return this.fyeDesc;
	}	
	
	/**
	 *  Sets a new value to the fyeTotalPoints property.
	 *	@param value New value for fyeTotalPoints property.
	 *  @see #getFyeTotalPoints
	 */
	public void setFyeTotalPoints(Double value)
	{
		this.fyeTotalPoints = value;
	}

	/**
	 *  Returns the current value of the fyeTotalPoints property.
#renderdoc($columnData)
	 *	@return The value of the fyeTotalPoints property.
	 *  @see #setFyeTotalPoints
	 */
	public Double getFyeTotalPoints()
	{
		return this.fyeTotalPoints;
	}	
	
	/**
	 *  Sets a new value to the fyeMaxPtsForWa property.
	 *	@param value New value for fyeMaxPtsForWa property.
	 *  @see #getFyeMaxPtsForWa
	 */
	public void setFyeMaxPtsForWa(Double value)
	{
		this.fyeMaxPtsForWa = value;
	}

	/**
	 *  Returns the current value of the fyeMaxPtsForWa property.
#renderdoc($columnData)
	 *	@return The value of the fyeMaxPtsForWa property.
	 *  @see #setFyeMaxPtsForWa
	 */
	public Double getFyeMaxPtsForWa()
	{
		return this.fyeMaxPtsForWa;
	}	
	
	/**
	 *  Sets a new value to the annDesc property.
	 *	@param value New value for annDesc property.
	 *  @see #getAnnDesc
	 */
	public void setAnnDesc(String value)
	{
		this.annDesc = value;
	}

	/**
	 *  Returns the current value of the annDesc property.
#renderdoc($columnData)
	 *	@return The value of the annDesc property.
	 *  @see #setAnnDesc
	 */
	public String getAnnDesc()
	{
		return this.annDesc;
	}	
	
	/**
	 *  Sets a new value to the annTotalPoints property.
	 *	@param value New value for annTotalPoints property.
	 *  @see #getAnnTotalPoints
	 */
	public void setAnnTotalPoints(Double value)
	{
		this.annTotalPoints = value;
	}

	/**
	 *  Returns the current value of the annTotalPoints property.
#renderdoc($columnData)
	 *	@return The value of the annTotalPoints property.
	 *  @see #setAnnTotalPoints
	 */
	public Double getAnnTotalPoints()
	{
		return this.annTotalPoints;
	}	
	
	/**
	 *  Sets a new value to the annMaxPtsForWa property.
	 *	@param value New value for annMaxPtsForWa property.
	 *  @see #getAnnMaxPtsForWa
	 */
	public void setAnnMaxPtsForWa(Double value)
	{
		this.annMaxPtsForWa = value;
	}

	/**
	 *  Returns the current value of the annMaxPtsForWa property.
#renderdoc($columnData)
	 *	@return The value of the annMaxPtsForWa property.
	 *  @see #setAnnMaxPtsForWa
	 */
	public Double getAnnMaxPtsForWa()
	{
		return this.annMaxPtsForWa;
	}	
	
	/**
	 *  Sets a new value to the renDesc property.
	 *	@param value New value for renDesc property.
	 *  @see #getRenDesc
	 */
	public void setRenDesc(String value)
	{
		this.renDesc = value;
	}

	/**
	 *  Returns the current value of the renDesc property.
#renderdoc($columnData)
	 *	@return The value of the renDesc property.
	 *  @see #setRenDesc
	 */
	public String getRenDesc()
	{
		return this.renDesc;
	}	
	
	/**
	 *  Sets a new value to the renTotalPoints property.
	 *	@param value New value for renTotalPoints property.
	 *  @see #getRenTotalPoints
	 */
	public void setRenTotalPoints(Double value)
	{
		this.renTotalPoints = value;
	}

	/**
	 *  Returns the current value of the renTotalPoints property.
#renderdoc($columnData)
	 *	@return The value of the renTotalPoints property.
	 *  @see #setRenTotalPoints
	 */
	public Double getRenTotalPoints()
	{
		return this.renTotalPoints;
	}	
	
	/**
	 *  Sets a new value to the renMaxPtsForWa property.
	 *	@param value New value for renMaxPtsForWa property.
	 *  @see #getRenMaxPtsForWa
	 */
	public void setRenMaxPtsForWa(Double value)
	{
		this.renMaxPtsForWa = value;
	}

	/**
	 *  Returns the current value of the renMaxPtsForWa property.
#renderdoc($columnData)
	 *	@return The value of the renMaxPtsForWa property.
	 *  @see #setRenMaxPtsForWa
	 */
	public Double getRenMaxPtsForWa()
	{
		return this.renMaxPtsForWa;
	}	
	
	/**
	 *  Sets a new value to the fcValue1Desc property.
	 *	@param value New value for fcValue1Desc property.
	 *  @see #getFcValue1Desc
	 */
	public void setFcValue1Desc(String value)
	{
		this.fcValue1Desc = value;
	}

	/**
	 *  Returns the current value of the fcValue1Desc property.
#renderdoc($columnData)
	 *	@return The value of the fcValue1Desc property.
	 *  @see #setFcValue1Desc
	 */
	public String getFcValue1Desc()
	{
		return this.fcValue1Desc;
	}	
	
	/**
	 *  Sets a new value to the fcValue1 property.
	 *	@param value New value for fcValue1 property.
	 *  @see #getFcValue1
	 */
	public void setFcValue1(Double value)
	{
		this.fcValue1 = value;
	}

	/**
	 *  Returns the current value of the fcValue1 property.
#renderdoc($columnData)
	 *	@return The value of the fcValue1 property.
	 *  @see #setFcValue1
	 */
	public Double getFcValue1()
	{
		return this.fcValue1;
	}	
	
	/**
	 *  Sets a new value to the fcValue2Desc property.
	 *	@param value New value for fcValue2Desc property.
	 *  @see #getFcValue2Desc
	 */
	public void setFcValue2Desc(String value)
	{
		this.fcValue2Desc = value;
	}

	/**
	 *  Returns the current value of the fcValue2Desc property.
#renderdoc($columnData)
	 *	@return The value of the fcValue2Desc property.
	 *  @see #setFcValue2Desc
	 */
	public String getFcValue2Desc()
	{
		return this.fcValue2Desc;
	}	
	
	/**
	 *  Sets a new value to the fcValue2 property.
	 *	@param value New value for fcValue2 property.
	 *  @see #getFcValue2
	 */
	public void setFcValue2(Double value)
	{
		this.fcValue2 = value;
	}

	/**
	 *  Returns the current value of the fcValue2 property.
#renderdoc($columnData)
	 *	@return The value of the fcValue2 property.
	 *  @see #setFcValue2
	 */
	public Double getFcValue2()
	{
		return this.fcValue2;
	}	
	
	/**
	 *  Sets a new value to the fcValue3Desc property.
	 *	@param value New value for fcValue3Desc property.
	 *  @see #getFcValue3Desc
	 */
	public void setFcValue3Desc(String value)
	{
		this.fcValue3Desc = value;
	}

	/**
	 *  Returns the current value of the fcValue3Desc property.
#renderdoc($columnData)
	 *	@return The value of the fcValue3Desc property.
	 *  @see #setFcValue3Desc
	 */
	public String getFcValue3Desc()
	{
		return this.fcValue3Desc;
	}	
	
	/**
	 *  Sets a new value to the fcValue3 property.
	 *	@param value New value for fcValue3 property.
	 *  @see #getFcValue3
	 */
	public void setFcValue3(Double value)
	{
		this.fcValue3 = value;
	}

	/**
	 *  Returns the current value of the fcValue3 property.
#renderdoc($columnData)
	 *	@return The value of the fcValue3 property.
	 *  @see #setFcValue3
	 */
	public Double getFcValue3()
	{
		return this.fcValue3;
	}	
	
	/**
	 *  Sets a new value to the fcValue4Desc property.
	 *	@param value New value for fcValue4Desc property.
	 *  @see #getFcValue4Desc
	 */
	public void setFcValue4Desc(String value)
	{
		this.fcValue4Desc = value;
	}

	/**
	 *  Returns the current value of the fcValue4Desc property.
#renderdoc($columnData)
	 *	@return The value of the fcValue4Desc property.
	 *  @see #setFcValue4Desc
	 */
	public String getFcValue4Desc()
	{
		return this.fcValue4Desc;
	}	
	
	/**
	 *  Sets a new value to the fcValue4 property.
	 *	@param value New value for fcValue4 property.
	 *  @see #getFcValue4
	 */
	public void setFcValue4(Double value)
	{
		this.fcValue4 = value;
	}

	/**
	 *  Returns the current value of the fcValue4 property.
#renderdoc($columnData)
	 *	@return The value of the fcValue4 property.
	 *  @see #setFcValue4
	 */
	public Double getFcValue4()
	{
		return this.fcValue4;
	}	
	
	/**
	 *  Sets a new value to the fcValue5Desc property.
	 *	@param value New value for fcValue5Desc property.
	 *  @see #getFcValue5Desc
	 */
	public void setFcValue5Desc(String value)
	{
		this.fcValue5Desc = value;
	}

	/**
	 *  Returns the current value of the fcValue5Desc property.
#renderdoc($columnData)
	 *	@return The value of the fcValue5Desc property.
	 *  @see #setFcValue5Desc
	 */
	public String getFcValue5Desc()
	{
		return this.fcValue5Desc;
	}	
	
	/**
	 *  Sets a new value to the fcValue5 property.
	 *	@param value New value for fcValue5 property.
	 *  @see #getFcValue5
	 */
	public void setFcValue5(Double value)
	{
		this.fcValue5 = value;
	}

	/**
	 *  Returns the current value of the fcValue5 property.
#renderdoc($columnData)
	 *	@return The value of the fcValue5 property.
	 *  @see #setFcValue5
	 */
	public Double getFcValue5()
	{
		return this.fcValue5;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nchannel: ");
        buf.append(channel);
		buf.append("\nproductGrouping: ");
        buf.append(productGrouping);
		buf.append("\nflexcompPlan: ");
        buf.append(flexcompPlan);
		buf.append("\neffDate: ");
        buf.append(effDate);
		buf.append("\nfcProduct: ");
        buf.append(fcProduct);
		buf.append("\nfcShow: ");
        buf.append(fcShow);
		buf.append("\nfytDesc: ");
        buf.append(fytDesc);
		buf.append("\nfytTotalPoints: ");
        buf.append(fytTotalPoints);
		buf.append("\nfytMaxPtsForWa: ");
        buf.append(fytMaxPtsForWa);
		buf.append("\nfyeDesc: ");
        buf.append(fyeDesc);
		buf.append("\nfyeTotalPoints: ");
        buf.append(fyeTotalPoints);
		buf.append("\nfyeMaxPtsForWa: ");
        buf.append(fyeMaxPtsForWa);
		buf.append("\nannDesc: ");
        buf.append(annDesc);
		buf.append("\nannTotalPoints: ");
        buf.append(annTotalPoints);
		buf.append("\nannMaxPtsForWa: ");
        buf.append(annMaxPtsForWa);
		buf.append("\nrenDesc: ");
        buf.append(renDesc);
		buf.append("\nrenTotalPoints: ");
        buf.append(renTotalPoints);
		buf.append("\nrenMaxPtsForWa: ");
        buf.append(renMaxPtsForWa);
		buf.append("\nfcValue1Desc: ");
        buf.append(fcValue1Desc);
		buf.append("\nfcValue1: ");
        buf.append(fcValue1);
		buf.append("\nfcValue2Desc: ");
        buf.append(fcValue2Desc);
		buf.append("\nfcValue2: ");
        buf.append(fcValue2);
		buf.append("\nfcValue3Desc: ");
        buf.append(fcValue3Desc);
		buf.append("\nfcValue3: ");
        buf.append(fcValue3);
		buf.append("\nfcValue4Desc: ");
        buf.append(fcValue4Desc);
		buf.append("\nfcValue4: ");
        buf.append(fcValue4);
		buf.append("\nfcValue5Desc: ");
        buf.append(fcValue5Desc);
		buf.append("\nfcValue5: ");
        buf.append(fcValue5);
        return buf.toString();
    }
}
