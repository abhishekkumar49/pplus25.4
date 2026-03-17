package com.csc.fsg.life.pplus.arch.dao;

import com.csc.fsg.life.pplus.arch.bo.Polhist_AdvanceModel;

public interface Polhist_AdvanceDAO {

	/**
	 *	Query POLHIST_ADVANCE by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    policyNumber
     *    fileCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Polhist_AdvanceModel selectByPrimaryKey(Polhist_AdvanceModel model);
}
