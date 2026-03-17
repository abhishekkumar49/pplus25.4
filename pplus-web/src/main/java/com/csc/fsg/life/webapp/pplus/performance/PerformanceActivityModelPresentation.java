package com.csc.fsg.life.webapp.pplus.performance;

import java.io.Serializable;
import java.sql.Timestamp;

/* Modifications: T0190 */

public interface PerformanceActivityModelPresentation
	extends Serializable
{
	public String getUserId();

	public String getActivityId();

	public Timestamp getBeginTimestamp();

	public String getBeginTimestampDisplay();

	public String getLocation();

	public int getSegmentCount();

	public double getPageTime();

	public double getServiceTime();

	public double getJdbcTime();

	public double getServiceManagerTime();
}
