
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
 * Class COURSE_HOURS_1
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1301 , 04-19-2013
 */

public class COURSE_HOURS_1
	extends com.csc.fsg.life.pw.common.rules.IntegerRule {

	private static final String PRODUCT_TRAINING_1 = "PRODUCT_TRAINING_1";

	/**
	 * @param table java.lang.String
	 * @param column java.lang.String
	 */

	public COURSE_HOURS_1(String table, String column) {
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

		Object obj = da.getEditValue(row, PRODUCT_TRAINING_1);

		/*if (!isBlank(obj.toString())) {
			if (_value == 0) {
				_error.append(_column);
				_error.append(" must not be 0 when ");
				_error.append(PRODUCT_TRAINING_1);
				_error.append(" is not blank");

				return false;
			}
		}*/

		return true;
	}
}
