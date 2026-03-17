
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

import com.csc.fsg.life.pw.common.rules.IDataAccess;

/**
 * Class STATE_RECIPROCITY_1
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1301 , 04-19-2013
 */

public class STATE_RECIPROCITY_50
	extends com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String PARTICIPATION = "PARTICIPATION";

	/**
	 * @param table java.lang.String
	 * @param column java.lang.String
	 */

	public STATE_RECIPROCITY_50(String table, String column) {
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
			if (!(isBlank(_value))) {
				_error.append(_column);
				_error.append(" must be blank when ");
				_error.append(PARTICIPATION);
				_error.append(" is N");

				return false;
			}
		}

		return true;
	}
}
