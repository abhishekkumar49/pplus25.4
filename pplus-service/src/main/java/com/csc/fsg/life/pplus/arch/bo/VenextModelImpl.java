package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1247, T0199 */

/**
   Data transfer class that represents data in the VENEXT table.
**/
@Alias("VENEXT")
public class VenextModelImpl 
	extends BaseBusinessObject
	implements VenextModel
{

	private String vendorId;
	private String extractType;
	private String courseId;
	private String vendorCourseId;
	private String extractFrequency;
	private Date nextExtractDate;
	private Date lastExtractDate;
	private String lastChgOperator;
	private Date lastChgDate;
	private Timestamp timeStamp;

	/**
	   Creates a new VenextModelImpl object.
	**/
	public VenextModelImpl()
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
        setVendorId(getDefaultString("vendorId", VenextModel.class));
        setExtractType(getDefaultString("extractType", VenextModel.class));
        setExtractFrequency(getDefaultString("extractFrequency", VenextModel.class));
	}

	/**
	   Creates a new VenextModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public VenextModelImpl(VenextModel model)
	{
		vendorId = model.getVendorId();
		extractType = model.getExtractType();
		courseId = model.getCourseId();
		vendorCourseId = model.getVendorCourseId();
		extractFrequency = model.getExtractFrequency();
		nextExtractDate = model.getNextExtractDate();
		lastExtractDate = model.getLastExtractDate();
		lastChgOperator = model.getLastChgOperator();
		lastChgDate = model.getLastChgDate();
		timeStamp = model.getTimeStamp();
	}

	/**
	 *  Sets a new value to the vendorId property.
	 *	@param value New value for vendorId property.
	 *  @see #getVendorId
	 */
	public void setVendorId(String value)
	{
		this.vendorId = value;
	}

	/**
	 *  Returns the current value of the vendorId property.
#renderdoc($columnData)
	 *	@return The value of the vendorId property.
	 *  @see #setVendorId
	 */
	public String getVendorId()
	{
		return this.vendorId;
	}	
	
	/**
	 *  Sets a new value to the extractType property.
	 *	@param value New value for extractType property.
	 *  @see #getExtractType
	 */
	public void setExtractType(String value)
	{
		this.extractType = value;
	}

	/**
	 *  Returns the current value of the extractType property.
#renderdoc($columnData)
	 *	@return The value of the extractType property.
	 *  @see #setExtractType
	 */
	public String getExtractType()
	{
		return this.extractType;
	}	
	
	/**
	 *  Sets a new value to the courseId property.
	 *	@param value New value for courseId property.
	 *  @see #getCourseId
	 */
	public void setCourseId(String value)
	{
		this.courseId = value;
	}

	/**
	 *  Returns the current value of the courseId property.
#renderdoc($columnData)
	 *	@return The value of the courseId property.
	 *  @see #setCourseId
	 */
	public String getCourseId()
	{
		return this.courseId;
	}	
	
	/**
	 *  Sets a new value to the vendorCourseId property.
	 *	@param value New value for vendorCourseId property.
	 *  @see #getVendorCourseId
	 */
	public void setVendorCourseId(String value)
	{
		this.vendorCourseId = value;
	}

	/**
	 *  Returns the current value of the vendorCourseId property.
#renderdoc($columnData)
	 *	@return The value of the vendorCourseId property.
	 *  @see #setVendorCourseId
	 */
	public String getVendorCourseId()
	{
		return this.vendorCourseId;
	}	
	
	/**
	 *  Sets a new value to the extractFrequency property.
	 *	@param value New value for extractFrequency property.
	 *  @see #getExtractFrequency
	 */
	public void setExtractFrequency(String value)
	{
		this.extractFrequency = value;
	}

	/**
	 *  Returns the current value of the extractFrequency property.
#renderdoc($columnData)
	 *	@return The value of the extractFrequency property.
	 *  @see #setExtractFrequency
	 */
	public String getExtractFrequency()
	{
		return this.extractFrequency;
	}	
	
	/**
	 *  Sets a new value to the nextExtractDate property.
	 *	@param value New value for nextExtractDate property.
	 *  @see #getNextExtractDate
	 */
	public void setNextExtractDate(Date value)
	{
		this.nextExtractDate = value;
	}

	/**
	 *  Returns the current value of the nextExtractDate property.
#renderdoc($columnData)
	 *	@return The value of the nextExtractDate property.
	 *  @see #setNextExtractDate
	 */
	public Date getNextExtractDate()
	{
		return this.nextExtractDate;
	}	
	
	/**
	 *  Sets a new value to the lastExtractDate property.
	 *	@param value New value for lastExtractDate property.
	 *  @see #getLastExtractDate
	 */
	public void setLastExtractDate(Date value)
	{
		this.lastExtractDate = value;
	}

	/**
	 *  Returns the current value of the lastExtractDate property.
#renderdoc($columnData)
	 *	@return The value of the lastExtractDate property.
	 *  @see #setLastExtractDate
	 */
	public Date getLastExtractDate()
	{
		return this.lastExtractDate;
	}	
	
	/**
	 *  Sets a new value to the lastChgOperator property.
	 *	@param value New value for lastChgOperator property.
	 *  @see #getLastChgOperator
	 */
	public void setLastChgOperator(String value)
	{
		this.lastChgOperator = value;
	}

	/**
	 *  Returns the current value of the lastChgOperator property.
#renderdoc($columnData)
	 *	@return The value of the lastChgOperator property.
	 *  @see #setLastChgOperator
	 */
	public String getLastChgOperator()
	{
		return this.lastChgOperator;
	}	
	
	/**
	 *  Sets a new value to the lastChgDate property.
	 *	@param value New value for lastChgDate property.
	 *  @see #getLastChgDate
	 */
	public void setLastChgDate(Date value)
	{
		this.lastChgDate = value;
	}

	/**
	 *  Returns the current value of the lastChgDate property.
#renderdoc($columnData)
	 *	@return The value of the lastChgDate property.
	 *  @see #setLastChgDate
	 */
	public Date getLastChgDate()
	{
		return this.lastChgDate;
	}	
	
	/**
	 *  Sets a new value to the timeStamp property.
	 *	@param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp value)
	{
		this.timeStamp = value;
	}

	/**
	 *  Returns the current value of the timeStamp property.
#renderdoc($columnData)
	 *	@return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	public Timestamp getTimeStamp()
	{
		return this.timeStamp;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\nvendorId: ");
        buf.append(vendorId);
		buf.append("\nextractType: ");
        buf.append(extractType);
		buf.append("\ncourseId: ");
        buf.append(courseId);
		buf.append("\nvendorCourseId: ");
        buf.append(vendorCourseId);
		buf.append("\nextractFrequency: ");
        buf.append(extractFrequency);
		buf.append("\nnextExtractDate: ");
        buf.append(nextExtractDate);
		buf.append("\nlastExtractDate: ");
        buf.append(lastExtractDate);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChgDate: ");
        buf.append(lastChgDate);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
