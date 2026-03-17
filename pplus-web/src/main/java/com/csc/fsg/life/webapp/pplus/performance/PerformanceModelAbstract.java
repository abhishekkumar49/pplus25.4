package com.csc.fsg.life.webapp.pplus.performance;

import java.io.Serializable;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;

/* Modifications: T0190 */

public abstract class PerformanceModelAbstract
	implements Serializable
{
	private static final long serialVersionUID = -4527903416797658424L;

	protected String formatTimestampDisplay(Timestamp timestamp)
	{
		if (timestamp == null)
			return null;

		Date date = new Date(timestamp.getTime());
		SimpleDateFormat format = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss.SSS");
		return format.format(date);
	}

	protected String removePathInfo(String path)
	{
		if (path == null)
			return null;

		int lastSlashIdx = path.lastIndexOf('/');
		if (lastSlashIdx < 0)
			return path;
		else
			return path.substring(lastSlashIdx + 1);
	}

	protected String removePackageInfo(String className)
	{
		if (className == null)
			return null;

		int lastDotIdx = className.lastIndexOf('.');
		if (lastDotIdx < 0)
			return className;
		else
			return className.substring(lastDotIdx + 1);
	}
}
