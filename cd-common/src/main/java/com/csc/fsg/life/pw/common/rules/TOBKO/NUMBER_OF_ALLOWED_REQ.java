package com.csc.fsg.life.pw.common.rules.TOBKO;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.IntegerRule;

/* Modifications : ENH1243 */

public class NUMBER_OF_ALLOWED_REQ
	extends IntegerRule {

	/**
	 * Constructor NUMBER_OF_ALLOWED_REQ
	 * @param table
	 * @param column
	 */

	public NUMBER_OF_ALLOWED_REQ(String table, String column) {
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

		if (eval(_value == 0)) {
			_error.append(_column);
			_error.append(" cannot be zero ");
			return false;
		}
		return true;
	}
}
