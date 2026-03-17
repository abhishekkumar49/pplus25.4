package com.csc.fsg.life.rest.util;

import org.springframework.util.StringUtils;

public class ZipHelper
{
	private ZipHelper()
	{
	}

	static public String buildFullZipCode(String zip5, String zip4)
	{
		StringBuilder buf = new StringBuilder();
		if (zip5 != null)
			buf.append(zip5.trim());

		if (buf.length() > 0 && StringUtils.hasText(zip4))
			buf.append('-');

		if (StringUtils.hasText(zip4))
			buf.append(zip4);

		return buf.toString();
	}
}
