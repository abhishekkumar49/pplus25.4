package com.csc.fsg.life.pplus.performance.bo;

import java.io.Serializable;
import java.sql.Timestamp;

/* Modifications: T0190 */

public interface PerformanceActivityModel
	extends Serializable
{
	public String getUserId();

	public void setUserId(String userId);

	public String getActivityId();

	public void setActivityId(String activityId);

	public Timestamp getBeginTimestamp();

	public void setBeginTimestamp(Timestamp beginTimestamp);

	public String getSegmentType();

	public void setSegmentType(String segmentType);

	public String getViewId();

	public void setViewId(String viewId);

	public String getDeclaringClass();

	public void setDeclaringClass(String declaringClass);

	public int getSegmentCount();

	public void setSegmentCount(int segmentCount);

	public double getPageTime();

	public void setPageTime(double pageTime);

	public double getServiceTime();

	public void setServiceTime(double serviceTime);

	public double getJdbcTime();

	public void setJdbcTimeTime(double jdbcTime);

	public double getServiceManagerTime();

	public void setServiceManagerTime(double serviceManagerTime);
}
