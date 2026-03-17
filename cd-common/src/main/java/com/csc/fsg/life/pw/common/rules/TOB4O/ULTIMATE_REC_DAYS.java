package com.csc.fsg.life.pw.common.rules.TOB4O;

import com.csc.fsg.life.pw.common.rules.*;

/* Modifications : ENH1261 */

public class ULTIMATE_REC_DAYS
	extends IntegerRule {

	private static final String INTERIM_REC_DAYS = "INTERIM_REC_DAYS";

	/**
	 * Constructor ULTIMATE_REC_DAYS
	 * @param table
	 * @param column
	 */

	public ULTIMATE_REC_DAYS(String table, String column) {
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

		int interimRecDays = getEditValue(da, row, INTERIM_REC_DAYS);

		if (eval(_value < interimRecDays)) {
			_error.append(_column);
			_error.append(" must be greater than or equal to ");
			_error.append(INTERIM_REC_DAYS);

			return false;
		}

		return true;
	}
}
