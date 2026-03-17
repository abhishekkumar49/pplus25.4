package com.csc.fsg.life.webapp.pplus.performance;

import java.sql.Timestamp;

import com.csc.fsg.life.webapp.performance.WebAppPerformanceLogSegment.WebAppSegmentType;
import com.csc.fsg.life.pplus.performance.bo.VlogjModel;

/* Modifications: T0190 */

public class VlogjModelPresentationImpl
	extends PerformanceModelAbstract
	implements VlogjModelPresentation
{
	private static final long serialVersionUID = -4694672958537574467L;

	private VlogjModel model = null;

	VlogjModelPresentationImpl(VlogjModel model)
	{
		if (model == null)
			throw new IllegalArgumentException();
		else
			this.model = model;
	}

	public String getLogActivityId()
	{
		return model.getLogActivityId();
	}

	public Integer getLogSequenceNo()
	{
		return model.getLogSequenceNo();
	}

	public Timestamp getLogBegTimestamp()
	{
		return model.getLogBegTimestamp();
	}

	public String getLogBegTimestampDisplay()
	{
		return formatTimestampDisplay(model.getLogBegTimestamp());
	}

	public Double getLogElapsedTime()
	{
		return model.getLogElapsedTime();
	}

	public String getLogUserId()
	{
		return model.getLogUserId();
	}

	public String getLogEnvironment()
	{
		return model.getLogEnvironment();
	}

	public String getLogHostIp()
	{
		return model.getLogHostIp();
	}

	public Integer getLogIpPort()
	{
		return model.getLogIpPort();
	}

	public String getLogLocation()
	{
		if (WebAppSegmentType.WEB_INTERCEPTOR.toString().equals(model.getLogSegmentType()))
			return removePathInfo(model.getLogViewId());
		else
			return removePackageInfo(model.getLogDeclaringClass());
	}

	public String getLogEnclosingClass()
	{
		return model.getLogEnclosingClass();
	}

	public String getLogEnclosingClassDisplay()
	{
		return removePackageInfo(model.getLogEnclosingClass());
	}

	public String getLogDeclaringClass()
	{
		return model.getLogDeclaringClass();
	}

	public String getLogDeclaringClassDisplay()
	{
		return removePackageInfo(model.getLogDeclaringClass());
	}

	public String getLogJavaMethod()
	{
		return model.getLogJavaMethod();
	}

	public String getLogSegmentType()
	{
		return model.getLogSegmentType();
	}

	public String getLogSqlQuery()
	{
		return model.getLogSqlQuery();
	}
}
