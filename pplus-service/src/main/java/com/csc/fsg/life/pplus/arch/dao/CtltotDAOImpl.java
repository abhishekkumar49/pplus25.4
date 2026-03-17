package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CtltotModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table CTLTOT.
**/
public class CtltotDAOImpl 
	extends BaseSqlSessionSupport
	implements CtltotDAO
{
	
	/**
	   Creates a new CtltotDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public CtltotDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query CTLTOT by using the primary keys in the given model.
     *    processDte
     *    processStepId
     *    concProcessId
     *    processFileId
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public CtltotModel selectByPrimaryKey(CtltotModel model)
	{
		return (CtltotModel)getSqlSession().selectOne("selectByPrimaryKeyFromCTLTOT", model);
	}
	
	/**
	 *	Query CTLTOT for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromCTLTOT(CtltotModel model)
	{
		return getSqlSession().selectList("selectListFromCTLTOT", model);
	}
	
	/**
	 *	Query CTLTOT to Insert a new record.
	 *
	 *  @param model The object containing values to be inserted.
	 */
	public void insertCTLTOT(CtltotModel model) throws DataAccessException
	{
		getSqlSession().insert("insertCTLTOT", model);
	}
	
	/**
	 *	Query CTLTOT to Update an existing record.
	 *
	 *  @param model The object containing values to be updated.
	 */
	public void updateCTLTOT(CtltotModel model) throws DataAccessException
	{
		getSqlSession().update("updateCTLTOT", model);
	}
	
	/**
	 * Query CTLTOT to Delete an existing record.
	 * 
	 * @param model
	 *            The object containing key values corresponding to the table
	 *            row to be deleted.
	 */
	public void deleteCTLTOT(CtltotModel model) throws DataAccessException
	{
		getSqlSession().delete("deleteCTLTOT", model);
	}
}
