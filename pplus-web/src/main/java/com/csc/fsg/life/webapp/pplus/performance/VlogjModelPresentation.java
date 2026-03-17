package com.csc.fsg.life.webapp.pplus.performance;

import java.io.Serializable;
import java.sql.Timestamp;

import com.csc.fsg.life.biz.meta.MetaData;

/* Modifications:  T0190 */

public interface VlogjModelPresentation
	extends Serializable
{
	public String getLogActivityId();

	public Integer getLogSequenceNo();

	public Timestamp getLogBegTimestamp();

	public String getLogBegTimestampDisplay();

	public Double getLogElapsedTime();

	public String getLogUserId();

	public String getLogEnvironment();

	public String getLogHostIp();

	public Integer getLogIpPort();

	public String getLogLocation();

	public String getLogEnclosingClass();

	public String getLogEnclosingClassDisplay();

	public String getLogDeclaringClass();

	public String getLogDeclaringClassDisplay();

	public String getLogJavaMethod();

	@MetaData(avref = "PerformanceSegmentType")
	public String getLogSegmentType();

	public String getLogSqlQuery();
}
