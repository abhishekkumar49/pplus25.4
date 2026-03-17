package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.TobwoModel;
// Spring Framework
// Data Models

/* Modifications :ENH1146 */

/**
	Data access interface for table TOBWO.
**/
public interface TobwoDAO
{

	/**
	 *	Query TOBWO by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    productGrouping
     *    schemaGroup
     *    occurNumber
     *    effectiveDate
     *    flexCompSchemaType
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobwoModel selectByPrimaryKey(TobwoModel model);
	
	/**
	 *	Query TOBWO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<TobwoModel> selectListFromTOBWO(TobwoModel model);
	
	/**
	 *	Query TOBWO for 1 record. The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return The object that matched the query.
	 */
	public List<TobwoModel> selectSchemaGroups(TobwoModel model);
}
