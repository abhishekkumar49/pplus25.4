package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.Pprs1Model;

/* Modifications: ENH1146B */

/**
Data access interface for table PPRS1.
**/
public interface Pprs1DAO {

	/**
	 *	Query PPRS1 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<Pprs1Model> selectListFromPPRS1(Pprs1Model model);
}
