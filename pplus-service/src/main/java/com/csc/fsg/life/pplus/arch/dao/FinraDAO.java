package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

// Data Models
import com.csc.fsg.life.pplus.arch.bo.FinraModel;

 /* Modifications:  ENH1312  */

/**
	Data access interface for table FINRA.
**/
public interface FinraDAO
{

	/**
	 *	Query FINRA by using the primary keys in the given model.
	 *  Primary Keys are:
     *    mstrCompanyCode
     *    mstrAgentId
     *    stateCode
     *    finraSeriesCode
     *    finraTermDt
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public FinraModel selectByPrimaryKey(FinraModel model);
	
	/**
	 *	Query FINRA by using the primary keys in the given model.
	 *  Primary Keys are:
     *    mstrCompanyCode
     *    mstrAgentId
     *    stateCode
     *    finraSeriesCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	
	public FinraModel selectAmiRecordByPrimaryKey(FinraModel model);
	
	/**
	 *	Query FINRA for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromFINRA(FinraModel model);
}
