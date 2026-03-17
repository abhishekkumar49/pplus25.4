package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.Ctltots2Model;

/* Modifications: T0199 */

/**
	Data access interface for table CTLTOTS2.
**/
public interface Ctltots2DAO
{

	/**
	 *	Query CTLTOTS2 by using the primary keys in the given model.
	 *  Primary Keys are:
     *    processDte
     *    processStepId
     *    concProcessId
     *    processFileId
     *    sequenceNum
     *    controlType
     *    recordCount
     *    regularAmount
     *    reversalAmount
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Ctltots2Model selectByPrimaryKey(Ctltots2Model model);
	
	/**
	 *	Query CTLTOTS2 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromCTLTOTS2(Ctltots2Model model);
	
	/**
	 *	Query CTLTOTS2 to Insert a new record.
	 *
	 *  @param model The object containing values to be inserted.
	 */
	public void insertCTLTOTS2(Ctltots2Model model) throws DataAccessException;
	
	/**
	 *	Query CTLTOTS2 to Update an existing record.
	 *
	 *  @param model The object containing values to be updated.
	 */
	public void updateCTLTOTS2(Ctltots2Model model) throws DataAccessException;

	/**
	 * Query CTLTOTS2 to Delete an existing record.
	 * 
	 * @param model
	 *            The object containing key values corresponding to the table
	 *            row to be deleted.
	 */
	public void deleteCTLTOTS2(Ctltots2Model model) throws DataAccessException;
	
}
