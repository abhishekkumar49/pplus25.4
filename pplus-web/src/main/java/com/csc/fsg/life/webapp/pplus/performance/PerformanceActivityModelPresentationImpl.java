package com.csc.fsg.life.webapp.pplus.performance;

import java.sql.Timestamp;

import com.csc.fsg.life.webapp.performance.WebAppPerformanceLogSegment.WebAppSegmentType;
import com.csc.fsg.life.pplus.performance.bo.PerformanceActivityModel;

/* Modifications:  T0190*/

public class PerformanceActivityModelPresentationImpl
	extends PerformanceModelAbstract
	implements PerformanceActivityModelPresentation
{
	private static final long serialVersionUID = 1437003578680698092L;

	private PerformanceActivityModel model = null;

	PerformanceActivityModelPresentationImpl(PerformanceActivityModel model)
	{
		if (model == null)
			throw new IllegalArgumentException();
		else
			this.model = model;
	}

	public String getUserId()
	{
		return model.getUserId();
	}

	public String getActivityId()
	{
		return model.getActivityId();
	}

	public Timestamp getBeginTimestamp()
	{
		return model.getBeginTimestamp();
	}

	public String getBeginTimestampDisplay()
	{
		return formatTimestampDisplay(model.getBeginTimestamp());
	}

	public String getLocation()
	{
		if (WebAppSegmentType.WEB_INTERCEPTOR.toString().equals(model.getSegmentType()))
			return removePathInfo(model.getViewId());
		else
			return removePackageInfo(model.getDeclaringClass());
	}

	public int getSegmentCount()
	{
		return model.getSegmentCount();
	}

	public double getPageTime()
	{
		return model.getPageTime();
	}

	public double getServiceTime()
	{
		return model.getServiceTime();
	}

	public double getJdbcTime()
	{
		return model.getJdbcTime();
	}

	public double getServiceManagerTime()
	{
		return model.getServiceManagerTime();
	}
}
