package com.csc.fsg.life.pplus.biz.dao.dbutils;

import java.math.BigDecimal;

public final class Padder {
	public static void main(String[] args) {
		System.out.println("'" + pad("p", 10, '0') + "'");
	}

	public static String pad(Object obj, int size, char padCharacter) {
		String s = "";
		if (obj != null) {
			s = obj.toString();
		}
		return pad(s, size, padCharacter);
	}

	public static String pad(String s, int size, char padCharacter) {
		int length = 0;
		if (s != null) {
			length = s.length();
		}
		StringBuffer sb = new StringBuffer(length);
		if (length < size) {
			for (int i = 0; i < (size - length); i++) {
				sb.append(padCharacter);
			}
		}
		sb.append(s);
		return sb.toString();
	}
	
	/**
	 * Convert decimal number(Exponential format/Simple format) to the String.
	 * 
	 * @param d
	 *            Decimal number.
	 * @return Decimal String
	 */
	public static String convertDoubleToString(Double d) {
		return BigDecimal.valueOf(d).toPlainString();
	}
}