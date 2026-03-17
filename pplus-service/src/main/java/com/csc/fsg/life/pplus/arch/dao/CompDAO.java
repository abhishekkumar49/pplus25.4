package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.CompModel;
// Spring Framework
// Data Models

/* Modifications: ENH1154, ENH1148*/

/**
	Data access interface for table COMP.
**/
public interface CompDAO
{
	
	 /**
	 *	Query COMP for 1 record.The query will be
	 *	dynamically created based upon the populated companyCd value in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the row object that matched the query.
	 */
	public CompModel selectUpdateModeIndFromCOMP(CompModel model);
	
	/**
	 *	Query COMP for 1 record.The query will be
	 *	dynamically created based upon the populated companyCd value in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the row object that matched the query.
	 */
	public CompModel selectAppointmentIndFromCOMP(CompModel model);

	/**
	 *	Query COMP by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCd
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public CompModel selectByPrimaryKey(CompModel model);
	
	/**
	 *	Query COMP for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromCOMP(CompModel model);
	
	/**
	 *	Query COMP for 1 record.The query will be
	 *	dynamically created based upon the populated companyCd value in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the row object that matched the query.
	 */
	public CompModel selectLastUsedDebtManagementGroupNumberFromCOMPByCompanyCode(CompModel model);
}
