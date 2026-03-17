package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.CkptthldModel;

/* Modifications: T0190, T0199 */

/**
	Data access interface for table CKPTTHLD.
**/
public interface CkptthldDAO
{

	/**
	 *	Query CKPTTHLD by using the primary keys in the given model.
	 *  Primary Keys are:
     *    checkpointId
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public CkptthldModel selectByPrimaryKey(CkptthldModel model);
	
	/**
	 *	Query CKPTTHLD for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromCKPTTHLD(CkptthldModel model);
	
	/**
	 *	Query CKPTTHLD to Insert a new record.
	 *
	 *  @param model The object containing values to be inserted.
	 */
	public void insertCKPTTHLD(CkptthldModel model) throws DataAccessException;
	
	/**
	 *	Query CKPTTHLD to Update an existing record.
	 *
	 *  @param model The object containing values to be updated.
	 */
	public void updateCKPTTHLD(CkptthldModel model) throws DataAccessException;
	
	/**
	 * Query CKPTTHLD to Delete an existing record.
	 * 
	 * @param model
	 *            The object containing key values corresponding to the table
	 *            row to be deleted.
	 */
	public void deleteCKPTTHLD(CkptthldModel model) throws DataAccessException;
	
}
