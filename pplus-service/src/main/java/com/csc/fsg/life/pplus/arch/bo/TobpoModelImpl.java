package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199 */

/**
   Data transfer class that represents data in the TOBPO table.
**/
@Alias("TOBPO")
public class TobpoModelImpl 
	extends BusinessRuleModelImpl
	implements TobpoModel
{

	private String companyCode;
	private String stateCode;
	private String variationCode1;
	private String variationCode2;
	private String planCode;
	private String productLine;
	private String trainingType;
	private Date effectiveDate;
	private String userArea;
	private String coursePointer1;
	private String coursePointer2;
	private String coursePointer3;
	private String coursePointer4;
	private String coursePointer5;

	/**
	   Creates a new TobpoModelImpl object.
	**/
	public TobpoModelImpl()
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
	   Creates a new TobpoModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public TobpoModelImpl(TobpoModel model)
	{
		companyCode = model.getCompanyCode();
		stateCode = model.getStateCode();
		variationCode1 = model.getVariationCode1();
		variationCode2 = model.getVariationCode2();
		planCode = model.getPlanCode();
		productLine = model.getProductLine();
		trainingType = model.getTrainingType();
		effectiveDate = model.getEffectiveDate();
		userArea = model.getUserArea();
		coursePointer1 = model.getCoursePointer1();
		coursePointer2 = model.getCoursePointer2();
		coursePointer3 = model.getCoursePointer3();
		coursePointer4 = model.getCoursePointer4();
		coursePointer5 = model.getCoursePointer5();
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
	 *  Sets a new value to the stateCode property.
	 *	@param value New value for stateCode property.
	 *  @see #getStateCode
	 */
	public void setStateCode(String value)
	{
		this.stateCode = value;
	}

	/**
	 *  Returns the current value of the stateCode property.
#renderdoc($columnData)
	 *	@return The value of the stateCode property.
	 *  @see #setStateCode
	 */
	public String getStateCode()
	{
		return this.stateCode;
	}	
	
	/**
	 *  Sets a new value to the variationCode1 property.
	 *	@param value New value for variationCode1 property.
	 *  @see #getVariationCode1
	 */
	public void setVariationCode1(String value)
	{
		this.variationCode1 = value;
	}

	/**
	 *  Returns the current value of the variationCode1 property.
#renderdoc($columnData)
	 *	@return The value of the variationCode1 property.
	 *  @see #setVariationCode1
	 */
	public String getVariationCode1()
	{
		return this.variationCode1;
	}	
	
	/**
	 *  Sets a new value to the variationCode2 property.
	 *	@param value New value for variationCode2 property.
	 *  @see #getVariationCode2
	 */
	public void setVariationCode2(String value)
	{
		this.variationCode2 = value;
	}

	/**
	 *  Returns the current value of the variationCode2 property.
#renderdoc($columnData)
	 *	@return The value of the variationCode2 property.
	 *  @see #setVariationCode2
	 */
	public String getVariationCode2()
	{
		return this.variationCode2;
	}	
	
	/**
	 *  Sets a new value to the planCode property.
	 *	@param value New value for planCode property.
	 *  @see #getPlanCode
	 */
	public void setPlanCode(String value)
	{
		this.planCode = value;
	}

	/**
	 *  Returns the current value of the planCode property.
#renderdoc($columnData)
	 *	@return The value of the planCode property.
	 *  @see #setPlanCode
	 */
	public String getPlanCode()
	{
		return this.planCode;
	}	
	
	/**
	 *  Sets a new value to the productLine property.
	 *	@param value New value for productLine property.
	 *  @see #getProductLine
	 */
	public void setProductLine(String value)
	{
		this.productLine = value;
	}

	/**
	 *  Returns the current value of the productLine property.
#renderdoc($columnData)
	 *	@return The value of the productLine property.
	 *  @see #setProductLine
	 */
	public String getProductLine()
	{
		return this.productLine;
	}	
	
	/**
	 *  Sets a new value to the trainingType property.
	 *	@param value New value for trainingType property.
	 *  @see #getTrainingType
	 */
	public void setTrainingType(String value)
	{
		this.trainingType = value;
	}

	/**
	 *  Returns the current value of the trainingType property.
#renderdoc($columnData)
	 *	@return The value of the trainingType property.
	 *  @see #setTrainingType
	 */
	public String getTrainingType()
	{
		return this.trainingType;
	}	
	
	/**
	 *  Sets a new value to the effectiveDate property.
	 *	@param value New value for effectiveDate property.
	 *  @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value)
	{
		this.effectiveDate = value;
	}

	/**
	 *  Returns the current value of the effectiveDate property.
#renderdoc($columnData)
	 *	@return The value of the effectiveDate property.
	 *  @see #setEffectiveDate
	 */
	public Date getEffectiveDate()
	{
		return this.effectiveDate;
	}	
	
	/**
	 *  Sets a new value to the userArea property.
	 *	@param value New value for userArea property.
	 *  @see #getUserArea
	 */
	public void setUserArea(String value)
	{
		this.userArea = value;
	}

	/**
	 *  Returns the current value of the userArea property.
#renderdoc($columnData)
	 *	@return The value of the userArea property.
	 *  @see #setUserArea
	 */
	public String getUserArea()
	{
		return this.userArea;
	}	
	
	/**
	 *  Sets a new value to the coursePointer1 property.
	 *	@param value New value for coursePointer1 property.
	 *  @see #getCoursePointer1
	 */
	public void setCoursePointer1(String value)
	{
		this.coursePointer1 = value;
	}

	/**
	 *  Returns the current value of the coursePointer1 property.
#renderdoc($columnData)
	 *	@return The value of the coursePointer1 property.
	 *  @see #setCoursePointer1
	 */
	public String getCoursePointer1()
	{
		return this.coursePointer1;
	}	
	
	/**
	 *  Sets a new value to the coursePointer2 property.
	 *	@param value New value for coursePointer2 property.
	 *  @see #getCoursePointer2
	 */
	public void setCoursePointer2(String value)
	{
		this.coursePointer2 = value;
	}

	/**
	 *  Returns the current value of the coursePointer2 property.
#renderdoc($columnData)
	 *	@return The value of the coursePointer2 property.
	 *  @see #setCoursePointer2
	 */
	public String getCoursePointer2()
	{
		return this.coursePointer2;
	}	
	
	/**
	 *  Sets a new value to the coursePointer3 property.
	 *	@param value New value for coursePointer3 property.
	 *  @see #getCoursePointer3
	 */
	public void setCoursePointer3(String value)
	{
		this.coursePointer3 = value;
	}

	/**
	 *  Returns the current value of the coursePointer3 property.
#renderdoc($columnData)
	 *	@return The value of the coursePointer3 property.
	 *  @see #setCoursePointer3
	 */
	public String getCoursePointer3()
	{
		return this.coursePointer3;
	}	
	
	/**
	 *  Sets a new value to the coursePointer4 property.
	 *	@param value New value for coursePointer4 property.
	 *  @see #getCoursePointer4
	 */
	public void setCoursePointer4(String value)
	{
		this.coursePointer4 = value;
	}

	/**
	 *  Returns the current value of the coursePointer4 property.
#renderdoc($columnData)
	 *	@return The value of the coursePointer4 property.
	 *  @see #setCoursePointer4
	 */
	public String getCoursePointer4()
	{
		return this.coursePointer4;
	}	
	
	/**
	 *  Sets a new value to the coursePointer5 property.
	 *	@param value New value for coursePointer5 property.
	 *  @see #getCoursePointer5
	 */
	public void setCoursePointer5(String value)
	{
		this.coursePointer5 = value;
	}

	/**
	 *  Returns the current value of the coursePointer5 property.
#renderdoc($columnData)
	 *	@return The value of the coursePointer5 property.
	 *  @see #setCoursePointer5
	 */
	public String getCoursePointer5()
	{
		return this.coursePointer5;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nstateCode: ");
        buf.append(stateCode);
		buf.append("\nvariationCode1: ");
        buf.append(variationCode1);
		buf.append("\nvariationCode2: ");
        buf.append(variationCode2);
		buf.append("\nplanCode: ");
        buf.append(planCode);
		buf.append("\nproductLine: ");
        buf.append(productLine);
		buf.append("\ntrainingType: ");
        buf.append(trainingType);
		buf.append("\neffectiveDate: ");
        buf.append(effectiveDate);
		buf.append("\nuserArea: ");
        buf.append(userArea);
		buf.append("\ncoursePointer1: ");
        buf.append(coursePointer1);
		buf.append("\ncoursePointer2: ");
        buf.append(coursePointer2);
		buf.append("\ncoursePointer3: ");
        buf.append(coursePointer3);
		buf.append("\ncoursePointer4: ");
        buf.append(coursePointer4);
		buf.append("\ncoursePointer5: ");
        buf.append(coursePointer5);
        return buf.toString();
    }
}
