package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.Flexible_compensation_percentModel;

/* Modifications: T0199 */

/**
	Data access interface for table FLEXIBLE_COMPENSATION_PERCENT.
**/
public interface Flexible_compensation_percentDAO
{

	/**
	 *	Query FLEXIBLE_COMPENSATION_PERCENT by using the primary keys in the given model.
	 *  Primary Keys are:
     *    schemaId
     *    sequenceNumber
     *    hierarchyPosition
     *    hierarchyPercent
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Flexible_compensation_percentModel selectByPrimaryKey(Flexible_compensation_percentModel model);
	
	/**
	 *	Query FLEXIBLE_COMPENSATION_PERCENT for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromFLEXIBLE_COMPENSATION_PERCENT(Flexible_compensation_percentModel model);
	
	public void insert(Flexible_compensation_percentModel model) throws DataAccessException;
}
