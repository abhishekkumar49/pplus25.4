package com.csc.fsg.life.pw.common.rules.TOBXO;

import com.csc.fsg.life.pw.common.rules.*;

/* Modifications : ENH1261 */

public class RECOUP_PCT
	extends DoubleRule {

	private static final String TERM_RECOUP_RULE = "TERM_RECOUP_RULE";

	/**
	 * Constructor RECOUP_PCT
	 * @param table
	 * @param column
	 */

	public RECOUP_PCT(String table, String column) {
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

		Object obj = da.getEditValue(row, TERM_RECOUP_RULE);
		
		_values.add("04");
		if (isEqual(obj, _values)) {
			if (eval(_value == 0)) {
				_error.append(_column);
				_error.append(" cannot be 0 when ");
				_error.append(TERM_RECOUP_RULE);
				_error.append(" is 04 ");

				return false;
			}
		}
		
		if (!isEqual(obj, _values)) {
			if (eval(_value != 0)) {
				_error.append(_column);
				_error.append(" should be 0 when ");
				_error.append(TERM_RECOUP_RULE);
				_error.append(" is not 04 ");

				return false;
			}
		}

		return true;
	}
}
