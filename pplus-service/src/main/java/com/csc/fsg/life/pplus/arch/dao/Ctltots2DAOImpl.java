package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Ctltots2Model;

/* Modifications: T0190, T0199 */

/**
	Data access class for table CTLTOTS2.
**/
public class Ctltots2DAOImpl 
	extends BaseSqlSessionSupport
	implements Ctltots2DAO
{
	
	/**
	   Creates a new Ctltots2DAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Ctltots2DAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query CTLTOTS2 by using the primary keys in the given model.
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
	public Ctltots2Model selectByPrimaryKey(Ctltots2Model model)
	{
		return (Ctltots2Model)getSqlSession().selectOne("selectByPrimaryKeyFromCTLTOTS2", model);
	}
	
	/**
	 *	Query CTLTOTS2 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromCTLTOTS2(Ctltots2Model model)
	{
		return getSqlSession().selectList("selectListFromCTLTOTS2", model);
	}
	
	/**
	 *	Query CTLTOTS2 to Insert a new record.
	 *
	 *  @param model The object containing values to be inserted.
	 */
	public void insertCTLTOTS2(Ctltots2Model model) throws DataAccessException
	{
		getSqlSession().insert("insertCTLTOTS2", model);
	}
	
	/**
	 *	Query CTLTOTS2 to Update an existing record.
	 *
	 *  @param model The object containing values to be updated.
	 */
	public void updateCTLTOTS2(Ctltots2Model model) throws DataAccessException
	{
		getSqlSession().update("updateCTLTOTS2", model);
	}

	/**
	 * Query CTLTOTS2 to Delete an existing record.
	 * 
	 * @param model
	 *            The object containing key values corresponding to the table
	 *            row to be deleted.
	 */
	public void deleteCTLTOTS2(Ctltots2Model model) throws DataAccessException
	{
		getSqlSession().delete("deleteCTLTOTS2", model);
	}
}
