package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.TobxoModel;
// Spring Framework
// Data Models

/* Modifications: ENH1261 */ 

/**
	Data access interface for table TOBXO.
**/
public interface TobxoDAO
{

	/**
	 *	Query TOBXO by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    variationCode1
     *    variationCode2
     *    advancePlanCode
     *    effectiveDate
     *    covPlanCode
     *    trxType
     *    termDuration
     *    paidToDuration
     *    userArea
     *    termRecoupRule
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobxoModel selectByPrimaryKey(TobxoModel model);
	
	/**
	 *	Query TOBXO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOBXO(TobxoModel model);
}
