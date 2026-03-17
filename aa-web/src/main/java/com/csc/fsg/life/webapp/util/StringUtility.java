package com.csc.fsg.life.webapp.util;

import java.text.DecimalFormat;

/* Modification: ENH1466 */

public class StringUtility {

	/**
	 * Right justifies a string to the specified size.
	 **/
	public static String getRightJustifiedString(String str, int size) {
		if (str == null)
			str = "";
		
		StringBuffer justifyString = new StringBuffer();
		int adjustmentLength = size - str.trim().length();
		for (int i = 0; i < adjustmentLength; i++)
			justifyString.append(' ');
		return justifyString.toString() + str.trim();
	}
	
	/**
	 * Left justifies a string to the specified size.
	 **/
	public static String getLeftJustifiedString(String str, int size) {
		if (str == null)
			str = "";
		
		StringBuffer justifyString = new StringBuffer();
		int adjustmentLength = size - str.trim().length();
		for (int i = 0; i < adjustmentLength; i++)
			justifyString.append(' ');
		
		return str.trim() + justifyString.toString();
	}
	
	public static String getLeftJustifiedString(String str, int size, String padWith) {
		if (str == null)
			str = "";
		
		StringBuffer justifyString = new StringBuffer();
		int adjustmentLength = size - str.trim().length();
		for (int i = 0; i < adjustmentLength; i++)
			justifyString.append(padWith);
		
		return str.trim() + justifyString.toString();
	}
	
	public static String getDecimalAsJustifiedString(String decimalStr, int sizeBeforeDecimal, int scale, String padWith, boolean formatForCSV) {
		if (decimalStr == null || decimalStr.trim().length() == 0)
			decimalStr = "0";
		else if (decimalStr.toLowerCase().contains("e"))
			decimalStr = decimalFormatter(decimalStr, sizeBeforeDecimal, scale);
		
		String strAfterDecimal = null;

		if (scale != 0) {
			if (decimalStr.indexOf(".") != -1) {
				strAfterDecimal = decimalStr.substring(decimalStr.indexOf(".") + 1, decimalStr.length());
				decimalStr = decimalStr.substring(0, decimalStr.indexOf("."));
			} else
				strAfterDecimal = "";
		} else if (scale == 0 && decimalStr.indexOf(".") != -1)  {
			decimalStr = decimalStr.substring(0, decimalStr.indexOf("."));
		}

		StringBuffer justifyStringbeforeDec = new StringBuffer();

		int adjustmentLength = sizeBeforeDecimal - decimalStr.trim().length();
		if(adjustmentLength>=0) {
		for (int i = 0; i < adjustmentLength; i++)
			justifyStringbeforeDec.append(padWith);
		
		decimalStr = justifyStringbeforeDec + decimalStr.trim();
		}
		if (strAfterDecimal != null) {
			if(adjustmentLength>=0) {
			StringBuffer justifyStringAfterDec = new StringBuffer();
			adjustmentLength = scale - strAfterDecimal.trim().length();
			for (int i = 0; i < adjustmentLength; i++)
				justifyStringAfterDec.append(padWith);

			strAfterDecimal = strAfterDecimal.trim() + justifyStringAfterDec;
			}
			if (formatForCSV)
				return decimalStr + "." + strAfterDecimal;
			else
				return decimalStr + strAfterDecimal;
		}
		
		return decimalStr;
	}
	
	public static String decimalFormatter(String number, int sizeBeforeDecimal, int scale) {
		DecimalFormat decimalFormat = new DecimalFormat(getPattern(sizeBeforeDecimal, scale, "#"));
        return decimalFormat.format((Double.valueOf(number)));
		
	}
	
	private static String getPattern(int sizeBeforeDecimal, int scale, String charInPattern) {
		StringBuffer patternBeforeDec = new StringBuffer();
		StringBuffer patternAfterDec = new StringBuffer();

		for (int i = 1; i <= sizeBeforeDecimal; i++)
			patternBeforeDec.append(charInPattern);

		for (int i = 1; i <= scale; i++)
			patternAfterDec.append(charInPattern);
		
		if (scale > 0)
			return patternBeforeDec.toString() + "." + patternAfterDec.toString();
		else
			return patternBeforeDec.toString();
	}
}
