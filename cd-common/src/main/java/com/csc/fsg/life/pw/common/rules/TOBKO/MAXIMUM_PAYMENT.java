package com.csc.fsg.life.pw.common.rules.TOBKO;

import com.csc.fsg.life.pw.common.rules.*;

/* Modifications : ENH1243 */

public class MAXIMUM_PAYMENT
	extends DoubleRule {

	private static final String MINIMUM_PAYMENT = "MINIMUM_PAYMENT";

	/**
	 * Constructor MAXIMUM_PAYMENT
	 * @param table
	 * @param column
	 */

	public MAXIMUM_PAYMENT(String table, String column) {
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

		double minPayment = getEditValue(da, row, MINIMUM_PAYMENT);

		if (eval(_value <= minPayment)) {
			_error.append(_column);
			_error.append(" must be greater than ");
			_error.append(MINIMUM_PAYMENT);

			return false;
		}

		return true;
	}
}
