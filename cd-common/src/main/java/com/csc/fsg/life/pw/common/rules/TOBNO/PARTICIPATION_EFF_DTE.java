/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOBNO;

/**
 * Insert the type's description here.
 * Creation date: (04/19/2013)
 * @author: Administrator
 */

import java.util.Date;
import java.util.GregorianCalendar;

import com.csc.fsg.life.pw.common.rules.DateRule;
import com.csc.fsg.life.pw.common.rules.IDataAccess;

/**
 * Class PARTICIPATION_EFF_DTE
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1301 , 04-19-2013
 */

public class PARTICIPATION_EFF_DTE
	extends com.csc.fsg.life.pw.common.rules.DateRule {

	private static final String PARTICIPATION = "PARTICIPATION";

	/**
	 * @param table java.lang.String
	 * @param column java.lang.String
	 */

	public PARTICIPATION_EFF_DTE(String table, String column) {
		super(table, column);
	}

	/**
	 * Method check
	 * @param row
	 * @param da
	 * @return
	 *
	 * @throws Exception
	 */

	public boolean check(int row, IDataAccess da)
		throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, PARTICIPATION);

		_values.add("N");
		
		if (isEqual(obj, _values)) {
			Date date = parseDate("01/01/1900");
			GregorianCalendar cal = DateRule.createCalendar(date);
			if (_value == null || !_value.equals(cal)) {
				_error.append(_column);
				_error.append(" must be 01-01-1900 when ");
				_error.append(PARTICIPATION);
				_error.append(" is N");

				return false;
			}
		}
		
		_values.clear();
		_values.add("Y");
		
		if (isEqual(obj, _values)) {
			Date date = parseDate("01/01/1900");
			GregorianCalendar cal = DateRule.createCalendar(date);
			if ((_value != null && _value.equals(cal)) || isMaxDate()) {
				_error.append(_column);
				_error.append(" must not be 01-01-1900 or 12-31-9999 when ");
				_error.append(PARTICIPATION);
				_error.append(" is Y");

				return false;
			}
		}

		return true;
	}
}
