/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOBNO;

/**
 * Insert the type's description here.
 * Creation date: (06/12/2013)
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.IDataAccess;

/**
 * Class WINDOWS_DAYS
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1301 , 06-12-2013
 */

public class WINDOWS_DAYS
	extends com.csc.fsg.life.pw.common.rules.IntegerRule {

	private static final String PARTICIPATION = "PARTICIPATION";

	/**
	 * @param table java.lang.String
	 * @param column java.lang.String
	 */

	public WINDOWS_DAYS(String table, String column) {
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
			if (_value != 998) {
				_error.append(_column);
				_error.append(" must be 998 when ");
				_error.append(PARTICIPATION);
				_error.append(" is N");

				return false;
			}
		}
		
		return true;
	}
}
