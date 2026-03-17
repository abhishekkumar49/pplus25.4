
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOBGO;

/**
 * Insert the type's description here.
 * Creation date: (05/14/2013)
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.IDataAccess;

/**
 * Class PRODUCT_TRAINING_5
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1301 , 04-19-2013
 */

public class PRODUCT_TRAINING_5
	extends com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String COURSE_HOURS_5 = "COURSE_HOURS_5";

	/**
	 * @param table java.lang.String
	 * @param column java.lang.String
	 */

	public PRODUCT_TRAINING_5(String table, String column) {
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

		Object obj = da.getEditValue(row, COURSE_HOURS_5);

		_values.add("0");

		if (!isEqual(obj, _values)) {
			if (isBlank(_value)) {
				_error.append(_column);
				_error.append(" must not be blank when ");
				_error.append(COURSE_HOURS_5);
				_error.append(" is not equal to 0");

				return false;
			}
		}

		return true;
	}
}
