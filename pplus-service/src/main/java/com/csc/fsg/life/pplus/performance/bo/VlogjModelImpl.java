package com.csc.fsg.life.pplus.performance.bo;

import java.sql.Timestamp;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.biz.meta.MetaDataHelper;
import com.csc.fsg.life.context.UserContext;

/* Modifications: T0190 */

/**
 * Data transfer class that represents data in the VLOGJ table.
 */
@Component("vlogjModel")
@Scope("prototype")
public class VlogjModelImpl
	extends BaseBusinessObject
	implements VlogjModel
{
	private static final long serialVersionUID = 2987007429876464908L;

	private String logActivityId;
	private Integer logSequenceNo;
	private Timestamp logBegTimestamp;
	private Double logElapsedTime;
	private String logUserId;
	private String logEnvironment;
	private String logHostIp;
	private Integer logIpPort;
	private String logViewId;
	private String logEnclosingClass;
	private String logDeclaringClass;
	private String logJavaMethod;
	private String logSegmentType;
	private String logSqlQuery;

	/**
	 * Creates a new VlogjModelImpl object.
	 */
	public VlogjModelImpl()
	{
	}

	/**
	 * Creates this object and initializes all fields and sub-objects with
	 * default values. In addition, initializes the user context.
	 * 
	 * @param userContext
	 *        the user context.
	 * @throws BusinessObjectException
	 *         If there is an initialization problem.
	 */
	@Override
	public void init(UserContext userContext)
		throws BusinessObjectException
	{
		if (isInitialized())
			return;

		setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	/**
	 * Creates a new VlogjModelImpl object as a clone of the specified model.
	 * 
	 * @param model
	 *        the model object to copy.
	 */
	public VlogjModelImpl(VlogjModel model)
	{
		logActivityId = model.getLogActivityId();
		logSequenceNo = model.getLogSequenceNo();
		logBegTimestamp = model.getLogBegTimestamp();
		logElapsedTime = model.getLogElapsedTime();
		logUserId = model.getLogUserId();
		logEnvironment = model.getLogEnvironment();
		logHostIp = model.getLogHostIp();
		logIpPort = model.getLogIpPort();
		logViewId = model.getLogViewId();
		logEnclosingClass = model.getLogEnclosingClass();
		logDeclaringClass = model.getLogDeclaringClass();
		logJavaMethod = model.getLogJavaMethod();
		logSegmentType = model.getLogSegmentType();
		logSqlQuery = model.getLogSqlQuery();
	}

	/**
	 * Sets a new value to the logActivityId property.
	 * 
	 * @param value
	 *        New value for logActivityId property.
	 * @see #getLogActivityId
	 */
	public void setLogActivityId(String value)
	{
		this.logActivityId = value;
	}

	/**
	 * Returns the current value of the logActivityId property.
	 * 
	 * @return The value of the logActivityId property.
	 * @see #setLogActivityId
	 */
	public String getLogActivityId()
	{
		return this.logActivityId;
	}

	/**
	 * Sets a new value to the logSequenceNo property.
	 * 
	 * @param value
	 *        New value for logSequenceNo property.
	 * @see #getLogSequenceNo
	 */
	public void setLogSequenceNo(Integer value)
	{
		this.logSequenceNo = value;
	}

	/**
	 * Returns the current value of the logSequenceNo property.
	 * 
	 * @return The value of the logSequenceNo property.
	 * @see #setLogSequenceNo
	 */
	public Integer getLogSequenceNo()
	{
		return this.logSequenceNo;
	}

	/**
	 * Sets a new value to the logBegTimestamp property.
	 * 
	 * @param value
	 *        New value for logBegTimestamp property.
	 * @see #getLogBegTimestamp
	 */
	public void setLogBegTimestamp(Timestamp value)
	{
		this.logBegTimestamp = value;
	}

	/**
	 * Returns the current value of the logBegTimestamp property.
	 * 
	 * @return The value of the logBegTimestamp property.
	 * @see #setLogBegTimestamp
	 */
	public Timestamp getLogBegTimestamp()
	{
		return this.logBegTimestamp;
	}

	/**
	 * Sets a new value to the logElapsedTime property.
	 * 
	 * @param value
	 *        New value for logElapsedTime property.
	 * @see #getLogElapsedTime
	 */
	public void setLogElapsedTime(Double value)
	{
		this.logElapsedTime = value;
	}

	/**
	 * Returns the current value of the logElapsedTime property.
	 * 
	 * @return The value of the logElapsedTime property.
	 * @see #setLogElapsedTime
	 */
	public Double getLogElapsedTime()
	{
		return this.logElapsedTime;
	}

	/**
	 * Sets a new value to the logUserId property.
	 * 
	 * @param value
	 *        New value for logUserId property.
	 * @see #getLogUserId
	 */
	public void setLogUserId(String value)
	{
		this.logUserId = value;
	}

	/**
	 * Returns the current value of the logUserId property.
	 * 
	 * @return The value of the logUserId property.
	 * @see #setLogUserId
	 */
	public String getLogUserId()
	{
		return this.logUserId;
	}

	/**
	 * Sets a new value to the logEnvironment property.
	 * 
	 * @param value
	 *        New value for logEnvironment property.
	 * @see #getLogEnvironment
	 */
	public void setLogEnvironment(String value)
	{
		this.logEnvironment = value;
	}

	/**
	 * Returns the current value of the logEnvironment property.
	 * 
	 * @return The value of the logEnvironment property.
	 * @see #setLogEnvironment
	 */
	public String getLogEnvironment()
	{
		return this.logEnvironment;
	}

	/**
	 * Sets a new value to the logHostIp property.
	 * 
	 * @param value
	 *        New value for logHostIp property.
	 * @see #getLogHostIp
	 */
	public void setLogHostIp(String value)
	{
		this.logHostIp = value;
	}

	/**
	 * Returns the current value of the logHostIp property.
	 * 
	 * @return The value of the logHostIp property.
	 * @see #setLogHostIp
	 */
	public String getLogHostIp()
	{
		return this.logHostIp;
	}

	/**
	 * Sets a new value to the logIpPort property.
	 * 
	 * @param value
	 *        New value for logIpPort property.
	 * @see #getLogIpPort
	 */
	public void setLogIpPort(Integer value)
	{
		this.logIpPort = value;
	}

	/**
	 * Returns the current value of the logIpPort property.
	 * 
	 * @return The value of the logIpPort property.
	 * @see #setLogIpPort
	 */
	public Integer getLogIpPort()
	{
		return this.logIpPort;
	}

	/**
	 * Sets a new value to the logViewId property.
	 * 
	 * @param value
	 *        New value for logViewId property.
	 * @see #getLogViewId
	 */
	public void setLogViewId(String value)
	{
		if (value != null)
			value = limitStringSize("logViewId", value);

		this.logViewId = value;
	}

	/**
	 * Returns the current value of the logViewId property.
	 * 
	 * @return The value of the logViewId property.
	 * @see #setLogViewId
	 */
	public String getLogViewId()
	{
		return this.logViewId;
	}

	/**
	 * Sets a new value to the logEnclosingClass property.
	 * 
	 * @param value
	 *        New value for logEnclosingClass property.
	 * @see #getLogEnclosingClass
	 */
	public void setLogEnclosingClass(String value)
	{
		if (value != null)
			value = limitStringSize("logEnclosingClass", value);

		this.logEnclosingClass = value;
	}

	/**
	 * Returns the current value of the logEnclosingClass property.
	 * 
	 * @return The value of the logEnclosingClass property.
	 * @see #setLogEnclosingClass
	 */
	public String getLogEnclosingClass()
	{
		return this.logEnclosingClass;
	}

	/**
	 * Sets a new value to the logDeclaringClass property.
	 * 
	 * @param value
	 *        New value for logDeclaringClass property.
	 * @see #getLogDeclaringClass
	 */
	public void setLogDeclaringClass(String value)
	{
		if (value != null)
			value = limitStringSize("logDeclaringClass", value);

		this.logDeclaringClass = value;
	}

	/**
	 * Returns the current value of the logDeclaringClass property.
	 * 
	 * @return The value of the logDeclaringClass property.
	 * @see #setLogDeclaringClass
	 */
	public String getLogDeclaringClass()
	{
		return this.logDeclaringClass;
	}

	/**
	 * Sets a new value to the logJavaMethod property.
	 * 
	 * @param value
	 *        New value for logJavaMethod property.
	 * @see #getLogJavaMethod
	 */
	public void setLogJavaMethod(String value)
	{
		if (value != null)
			value = limitStringSize("logJavaMethod", value);

		this.logJavaMethod = value;
	}

	/**
	 * Returns the current value of the logJavaMethod property.
	 * 
	 * @return The value of the logJavaMethod property.
	 * @see #setLogJavaMethod
	 */
	public String getLogJavaMethod()
	{
		return this.logJavaMethod;
	}

	/**
	 * Sets a new value to the logSegmentType property.
	 * 
	 * @param value
	 *        New value for logSegmentType property.
	 * @see #getLogSegmentType
	 */
	public void setLogSegmentType(String value)
	{
		this.logSegmentType = value;
	}

	/**
	 * Returns the current value of the logSegmentType property.
	 * 
	 * @return The value of the logSegmentType property.
	 * @see #setLogSegmentType
	 */
	public String getLogSegmentType()
	{
		return this.logSegmentType;
	}

	/**
	 * Sets a new value to the logSqlQuery property.
	 * 
	 * @param value
	 *        New value for logSqlQuery property.
	 * @see #getLogSqlQuery
	 */
	public void setLogSqlQuery(String value)
	{
		if (value != null)
			value = limitStringSize("logSqlQuery", value);

		this.logSqlQuery = value;
	}

	/**
	 * Returns the current value of the logSqlQuery property.
	 * 
	 * @return The value of the logSqlQuery property.
	 * @see #setLogSqlQuery
	 */
	public String getLogSqlQuery()
	{
		return this.logSqlQuery;
	}

	private String limitStringSize(String attributeName, String value)
	{
		MetaData metaData = MetaDataHelper.getMetaData(getClass(), attributeName);
		if (metaData != null) {
			int size = metaData.size();
			if (size > 0 && value.length() > size)
				value = value.substring(0, size);
		}

		return value;
	}

	/**
	 * Dumps model class to a string.
	 */
	@Override
	public String toString()
	{
		StringBuffer buf = new StringBuffer();
		buf.append("\nlogActivityId: ");
		buf.append(logActivityId);
		buf.append("\nlogSequenceNo: ");
		buf.append(logSequenceNo);
		buf.append("\nlogBegTimestamp: ");
		buf.append(logBegTimestamp);
		buf.append("\nlogElapsedTime: ");
		buf.append(logElapsedTime);
		buf.append("\nlogUserId: ");
		buf.append(logUserId);
		buf.append("\nlogEnvironment: ");
		buf.append(logEnvironment);
		buf.append("\nlogHostIp: ");
		buf.append(logHostIp);
		buf.append("\nlogIpPort: ");
		buf.append(logIpPort);
		buf.append("\nlogViewId: ");
		buf.append(logViewId);
		buf.append("\nlogEnclosingClass: ");
		buf.append(logEnclosingClass);
		buf.append("\nlogDeclaringClass: ");
		buf.append(logDeclaringClass);
		buf.append("\nlogJavaMethod: ");
		buf.append(logJavaMethod);
		buf.append("\nlogSegmentType: ");
		buf.append(logSegmentType);
		buf.append("\nlogSqlQuery: ");
		buf.append(logSqlQuery);
		return buf.toString();
	}
}
