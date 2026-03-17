package com.csc.fsg.life.pplus.arch.bo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0199 */

/**
   Data transfer class that represents data in the TOBGO table.
**/
@Alias("TOBGO")
public class TobgoModelImpl 
	extends BusinessRuleModelImpl
	implements TobgoModel
{
	private List<String> tableSubsetList = new ArrayList<String>();
	private String companyCode;
	private String tableSubset;
	private String stateCode;
	private Date effectiveDate;
	private String productTraining1;
	private Integer courseHours1;
	private String productTraining2;
	private Integer courseHours2;
	private String productTraining3;
	private Integer courseHours3;
	private String productTraining4;
	private Integer courseHours4;
	private String productTraining5;
	private Integer courseHours5;

	/**
	   Creates a new TobgoModelImpl object.
	**/
	public TobgoModelImpl()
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
	   Creates a new TobgoModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public TobgoModelImpl(TobgoModel model)
	{
		companyCode = model.getCompanyCode();
		tableSubsetList.clear();
		tableSubsetList.addAll(model.getTableSubsetList());
		tableSubset = model.getTableSubset();
		stateCode = model.getStateCode();
		effectiveDate = model.getEffectiveDate();
		productTraining1 = model.getProductTraining1();
		courseHours1 = model.getCourseHours1();
		productTraining2 = model.getProductTraining2();
		courseHours2 = model.getCourseHours2();
		productTraining3 = model.getProductTraining3();
		courseHours3 = model.getCourseHours3();
		productTraining4 = model.getProductTraining4();
		courseHours4 = model.getCourseHours4();
		productTraining5 = model.getProductTraining5();
		courseHours5 = model.getCourseHours5();
	}
	
	/**
	 * @return the tableSubsetList
	 */
	public List<String> getTableSubsetList() {
		return tableSubsetList;
	}

	/**
	 * @param tableSubsetList the tableSubsetList to set
	 */
	public void setTableSubsetList(List<String> tableSubsetList) {
		this.tableSubsetList = tableSubsetList;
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
	 *  Sets a new value to the tableSubset property.
	 *	@param value New value for tableSubset property.
	 *  @see #getTableSubset
	 */
	public void setTableSubset(String value)
	{
		this.tableSubset = value;
	}

	/**
	 *  Returns the current value of the tableSubset property.
#renderdoc($columnData)
	 *	@return The value of the tableSubset property.
	 *  @see #setTableSubset
	 */
	public String getTableSubset()
	{
		return this.tableSubset;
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
	 *  Sets a new value to the productTraining1 property.
	 *	@param value New value for productTraining1 property.
	 *  @see #getProductTraining1
	 */
	public void setProductTraining1(String value)
	{
		this.productTraining1 = value;
	}

	/**
	 *  Returns the current value of the productTraining1 property.
#renderdoc($columnData)
	 *	@return The value of the productTraining1 property.
	 *  @see #setProductTraining1
	 */
	public String getProductTraining1()
	{
		return this.productTraining1;
	}	
	
	/**
	 *  Sets a new value to the courseHours1 property.
	 *	@param value New value for courseHours1 property.
	 *  @see #getCourseHours1
	 */
	public void setCourseHours1(Integer value)
	{
		this.courseHours1 = value;
	}

	/**
	 *  Returns the current value of the courseHours1 property.
#renderdoc($columnData)
	 *	@return The value of the courseHours1 property.
	 *  @see #setCourseHours1
	 */
	public Integer getCourseHours1()
	{
		return this.courseHours1;
	}	
	
	/**
	 *  Sets a new value to the productTraining2 property.
	 *	@param value New value for productTraining2 property.
	 *  @see #getProductTraining2
	 */
	public void setProductTraining2(String value)
	{
		this.productTraining2 = value;
	}

	/**
	 *  Returns the current value of the productTraining2 property.
#renderdoc($columnData)
	 *	@return The value of the productTraining2 property.
	 *  @see #setProductTraining2
	 */
	public String getProductTraining2()
	{
		return this.productTraining2;
	}	
	
	/**
	 *  Sets a new value to the courseHours2 property.
	 *	@param value New value for courseHours2 property.
	 *  @see #getCourseHours2
	 */
	public void setCourseHours2(Integer value)
	{
		this.courseHours2 = value;
	}

	/**
	 *  Returns the current value of the courseHours2 property.
#renderdoc($columnData)
	 *	@return The value of the courseHours2 property.
	 *  @see #setCourseHours2
	 */
	public Integer getCourseHours2()
	{
		return this.courseHours2;
	}	
	
	/**
	 *  Sets a new value to the productTraining3 property.
	 *	@param value New value for productTraining3 property.
	 *  @see #getProductTraining3
	 */
	public void setProductTraining3(String value)
	{
		this.productTraining3 = value;
	}

	/**
	 *  Returns the current value of the productTraining3 property.
#renderdoc($columnData)
	 *	@return The value of the productTraining3 property.
	 *  @see #setProductTraining3
	 */
	public String getProductTraining3()
	{
		return this.productTraining3;
	}	
	
	/**
	 *  Sets a new value to the courseHours3 property.
	 *	@param value New value for courseHours3 property.
	 *  @see #getCourseHours3
	 */
	public void setCourseHours3(Integer value)
	{
		this.courseHours3 = value;
	}

	/**
	 *  Returns the current value of the courseHours3 property.
#renderdoc($columnData)
	 *	@return The value of the courseHours3 property.
	 *  @see #setCourseHours3
	 */
	public Integer getCourseHours3()
	{
		return this.courseHours3;
	}	
	
	/**
	 *  Sets a new value to the productTraining4 property.
	 *	@param value New value for productTraining4 property.
	 *  @see #getProductTraining4
	 */
	public void setProductTraining4(String value)
	{
		this.productTraining4 = value;
	}

	/**
	 *  Returns the current value of the productTraining4 property.
#renderdoc($columnData)
	 *	@return The value of the productTraining4 property.
	 *  @see #setProductTraining4
	 */
	public String getProductTraining4()
	{
		return this.productTraining4;
	}	
	
	/**
	 *  Sets a new value to the courseHours4 property.
	 *	@param value New value for courseHours4 property.
	 *  @see #getCourseHours4
	 */
	public void setCourseHours4(Integer value)
	{
		this.courseHours4 = value;
	}

	/**
	 *  Returns the current value of the courseHours4 property.
#renderdoc($columnData)
	 *	@return The value of the courseHours4 property.
	 *  @see #setCourseHours4
	 */
	public Integer getCourseHours4()
	{
		return this.courseHours4;
	}	
	
	/**
	 *  Sets a new value to the productTraining5 property.
	 *	@param value New value for productTraining5 property.
	 *  @see #getProductTraining5
	 */
	public void setProductTraining5(String value)
	{
		this.productTraining5 = value;
	}

	/**
	 *  Returns the current value of the productTraining5 property.
#renderdoc($columnData)
	 *	@return The value of the productTraining5 property.
	 *  @see #setProductTraining5
	 */
	public String getProductTraining5()
	{
		return this.productTraining5;
	}	
	
	/**
	 *  Sets a new value to the courseHours5 property.
	 *	@param value New value for courseHours5 property.
	 *  @see #getCourseHours5
	 */
	public void setCourseHours5(Integer value)
	{
		this.courseHours5 = value;
	}

	/**
	 *  Returns the current value of the courseHours5 property.
#renderdoc($columnData)
	 *	@return The value of the courseHours5 property.
	 *  @see #setCourseHours5
	 */
	public Integer getCourseHours5()
	{
		return this.courseHours5;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\ntableSubset: ");
        buf.append(tableSubset);
		buf.append("\nstateCode: ");
        buf.append(stateCode);
		buf.append("\neffectiveDate: ");
        buf.append(effectiveDate);
		buf.append("\nproductTraining1: ");
        buf.append(productTraining1);
		buf.append("\ncourseHours1: ");
        buf.append(courseHours1);
		buf.append("\nproductTraining2: ");
        buf.append(productTraining2);
		buf.append("\ncourseHours2: ");
        buf.append(courseHours2);
		buf.append("\nproductTraining3: ");
        buf.append(productTraining3);
		buf.append("\ncourseHours3: ");
        buf.append(courseHours3);
		buf.append("\nproductTraining4: ");
        buf.append(productTraining4);
		buf.append("\ncourseHours4: ");
        buf.append(courseHours4);
		buf.append("\nproductTraining5: ");
        buf.append(productTraining5);
		buf.append("\ncourseHours5: ");
        buf.append(courseHours5);
        return buf.toString();
    }

}
