package com.csc.fsg.life.pplus.performance.bo;

import java.sql.Timestamp;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications:  T0190*/

/**
 * Data transfer interface that represents data in the VLOGJ table.
 */
public interface VlogjModel
	extends UserContextAware
{
	/**
	 * Sets a new value to the logActivityId property.
	 * 
	 * @param value
	 *        New value for logActivityId property.
	 * @see #getLogActivityId
	 */
	public void setLogActivityId(String value);

	/**
	 * Returns the current value of the logActivityId property.
	 * 
	 * @return The value of the logActivityId property.
	 * @see #setLogActivityId
	 */
	@MetaData(size = 20)
	public String getLogActivityId();

	/**
	 * Sets a new value to the logSequenceNo property.
	 * 
	 * @param value
	 *        New value for logSequenceNo property.
	 * @see #getLogSequenceNo
	 */
	public void setLogSequenceNo(Integer value);

	/**
	 * Returns the current value of the logSequenceNo property.
	 * 
	 * @return The value of the logSequenceNo property.
	 * @see #setLogSequenceNo
	 */
	@MetaData(size = 6)
	public Integer getLogSequenceNo();

	/**
	 * Sets a new value to the logBegTimestamp property.
	 * 
	 * @param value
	 *        New value for logBegTimestamp property.
	 * @see #getLogBegTimestamp
	 */
	public void setLogBegTimestamp(Timestamp value);

	/**
	 * Returns the current value of the logBegTimestamp property.
	 * 
	 * @return The value of the logBegTimestamp property.
	 * @see #setLogBegTimestamp
	 */
	@MetaData(size = 26)
	public Timestamp getLogBegTimestamp();

	/**
	 * Sets a new value to the logElapsedTime property.
	 * 
	 * @param value
	 *        New value for logElapsedTime property.
	 * @see #getLogElapsedTime
	 */
	public void setLogElapsedTime(Double value);

	/**
	 * Returns the current value of the logElapsedTime property.
	 * 
	 * @return The value of the logElapsedTime property.
	 * @see #setLogElapsedTime
	 */
	@MetaData(size = 15, scale = 6)
	public Double getLogElapsedTime();

	/**
	 * Sets a new value to the logUserId property.
	 * 
	 * @param value
	 *        New value for logUserId property.
	 * @see #getLogUserId
	 */
	public void setLogUserId(String value);

	/**
	 * Returns the current value of the logUserId property.
	 * 
	 * @return The value of the logUserId property.
	 * @see #setLogUserId
	 */
	@MetaData(size = 8)
	public String getLogUserId();

	/**
	 * Sets a new value to the logEnvironment property.
	 * 
	 * @param value
	 *        New value for logEnvironment property.
	 * @see #getLogEnvironment
	 */
	public void setLogEnvironment(String value);

	/**
	 * Returns the current value of the logEnvironment property.
	 * 
	 * @return The value of the logEnvironment property.
	 * @see #setLogEnvironment
	 */
	@MetaData(size = 33)
	public String getLogEnvironment();

	/**
	 * Sets a new value to the logHostIp property.
	 * 
	 * @param value
	 *        New value for logHostIp property.
	 * @see #getLogHostIp
	 */
	public void setLogHostIp(String value);

	/**
	 * Returns the current value of the logHostIp property.
	 * 
	 * @return The value of the logHostIp property.
	 * @see #setLogHostIp
	 */
	@MetaData(size = 15)
	public String getLogHostIp();

	/**
	 * Sets a new value to the logIpPort property.
	 * 
	 * @param value
	 *        New value for logIpPort property.
	 * @see #getLogIpPort
	 */
	public void setLogIpPort(Integer value);

	/**
	 * Returns the current value of the logIpPort property.
	 * 
	 * @return The value of the logIpPort property.
	 * @see #setLogIpPort
	 */
	@MetaData(size = 5)
	public Integer getLogIpPort();

	/**
	 * Sets a new value to the logViewId property.
	 * 
	 * @param value
	 *        New value for logViewId property.
	 * @see #getLogViewId
	 */
	public void setLogViewId(String value);

	/**
	 * Returns the current value of the logViewId property.
	 * 
	 * @return The value of the logViewId property.
	 * @see #setLogViewId
	 */
	@MetaData(size = 100)
	public String getLogViewId();

	/**
	 * Sets a new value to the logEnclosingClass property.
	 * 
	 * @param value
	 *        New value for logEnclosingClass property.
	 * @see #getLogEnclosingClass
	 */
	public void setLogEnclosingClass(String value);

	/**
	 * Returns the current value of the logEnclosingClass property.
	 * 
	 * @return The value of the logEnclosingClass property.
	 * @see #setLogEnclosingClass
	 */
	@MetaData(size = 100)
	public String getLogEnclosingClass();

	/**
	 * Sets a new value to the logDeclaringClass property.
	 * 
	 * @param value
	 *        New value for logDeclaringClass property.
	 * @see #getLogDeclaringClass
	 */
	public void setLogDeclaringClass(String value);

	/**
	 * Returns the current value of the logDeclaringClass property.
	 * 
	 * @return The value of the logDeclaringClass property.
	 * @see #setLogDeclaringClass
	 */
	@MetaData(size = 100)
	public String getLogDeclaringClass();

	/**
	 * Sets a new value to the logJavaMethod property.
	 * 
	 * @param value
	 *        New value for logJavaMethod property.
	 * @see #getLogJavaMethod
	 */
	public void setLogJavaMethod(String value);

	/**
	 * Returns the current value of the logJavaMethod property.
	 * 
	 * @return The value of the logJavaMethod property.
	 * @see #setLogJavaMethod
	 */
	@MetaData(size = 100)
	public String getLogJavaMethod();

	/**
	 * Sets a new value to the logSegmentType property.
	 * 
	 * @param value
	 *        New value for logSegmentType property.
	 * @see #getLogSegmentType
	 */
	public void setLogSegmentType(String value);

	/**
	 * Returns the current value of the logSegmentType property.
	 * 
	 * @return The value of the logSegmentType property.
	 * @see #setLogSegmentType
	 */
	@MetaData(size = 2)
	public String getLogSegmentType();

	/**
	 * Sets a new value to the logSqlQuery property.
	 * 
	 * @param value
	 *        New value for logSqlQuery property.
	 * @see #getLogSqlQuery
	 */
	public void setLogSqlQuery(String value);

	/**
	 * Returns the current value of the logSqlQuery property.
	 * 
	 * @return The value of the logSqlQuery property.
	 * @see #setLogSqlQuery
	 */
	@MetaData(size = 32000)
	public String getLogSqlQuery();
}
