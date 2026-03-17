package com.csc.fsg.life.rest.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.common.util.DateHelper;

/* Modifications: ENH1332 */

public class RestDateHelper
{
	private RestDateHelper()
	{
	}

	static public LocalDate toLocalDate(String dateString)
	{
		if (!StringUtils.hasText(dateString))
			return LocalDate.MIN;

		Date date = DateHelper.parseDate(dateString);
		return toLocalDate(date);
	}

	static public LocalDate toLocalDate(Date date)
	{
		if (date == null)
			return LocalDate.MIN;

		String dateString = DateHelper.toFormattedISOShortString(date);
		return LocalDate.parse(dateString);
	}

	/**
	 * This method is preferred to the similar method in DateHelper, because on
	 * bad input it throws exception, rather than returning an invalid date.
	 * 
	 * @see DateHelper#parseDate(String)
	 * @see DateHelper#parseDate(String, String)
	 */
	static public Date toDate(String dateString)
		throws ParseException
	{
		SimpleDateFormat format = new SimpleDateFormat(DateHelper.ISO_SHORT);
		format.setLenient(false);
		return format.parse(dateString);
	}

	static public Date toDate(LocalDate localDate)
	{
		if (localDate == null)
			return null;

		String dateString = localDate.toString();
		return DateHelper.parseDate(dateString);
	}
}
