package com.csc.fsg.life.pplus.performance.bo;

import java.sql.Timestamp;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/* Modifications:  T0190*/

@Component("performanceActivityModel")
@Scope("prototype")
public class PerformanceActivityModelImpl
	implements PerformanceActivityModel
{
	private static final long serialVersionUID = -4117869214595543139L;

	private String userId = null;
	private String activityId = null;
	private Timestamp beginTimestamp = null;
	private String segmentType = null;
	private String viewId = null;
	private String declaringClass = null;
	private int segmentCount = -1;
	private double pageTime = 0d;
	private double serviceTime = 0d;
	private double jdbcTime = 0d;
	private double serviceManagerTime = 0d;

	public String getUserId()
	{
		return userId;
	}

	public void setUserId(String userId)
	{
		this.userId = userId;
	}

	public String getActivityId()
	{
		return activityId;
	}

	public void setActivityId(String activityId)
	{
		this.activityId = activityId;
	}

	public Timestamp getBeginTimestamp()
	{
		return beginTimestamp;
	}

	public void setBeginTimestamp(Timestamp beginTimestamp)
	{
		this.beginTimestamp = beginTimestamp;
	}

	public String getSegmentType()
	{
		return segmentType;
	}

	public void setSegmentType(String segmentType)
	{
		this.segmentType = segmentType;
	}

	public String getViewId()
	{
		return viewId;
	}

	public void setViewId(String viewId)
	{
		this.viewId = viewId;
	}

	public String getDeclaringClass()
	{
		return declaringClass;
	}

	public void setDeclaringClass(String declaringClass)
	{
		this.declaringClass = declaringClass;
	}

	public int getSegmentCount()
	{
		return segmentCount;
	}

	public void setSegmentCount(int segmentCount)
	{
		this.segmentCount = segmentCount;
	}

	public double getPageTime()
	{
		return pageTime;
	}

	public void setPageTime(double pageTime)
	{
		this.pageTime = pageTime;
	}

	public double getServiceTime()
	{
		return serviceTime;
	}

	public void setServiceTime(double serviceTime)
	{
		this.serviceTime = serviceTime;
	}

	public double getJdbcTime()
	{
		return jdbcTime;
	}

	public void setJdbcTimeTime(double jdbcTime)
	{
		this.jdbcTime = jdbcTime;
	}

	public double getServiceManagerTime()
	{
		return serviceManagerTime;
	}

	public void setServiceManagerTime(double serviceManagerTime)
	{
		this.serviceManagerTime = serviceManagerTime;
	}
}
