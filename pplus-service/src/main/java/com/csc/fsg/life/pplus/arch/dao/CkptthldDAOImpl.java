package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CkptthldModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table CKPTTHLD.
**/
public class CkptthldDAOImpl 
	extends BaseSqlSessionSupport
	implements CkptthldDAO
{
	
	/**
	   Creates a new CkptthldDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public CkptthldDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query CKPTTHLD by using the primary keys in the given model.
     *    checkpointId
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public CkptthldModel selectByPrimaryKey(CkptthldModel model)
	{
		return (CkptthldModel)getSqlSession().selectOne("selectByPrimaryKeyFromCKPTTHLD", model);
	}
	
	/**
	 *	Query CKPTTHLD for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromCKPTTHLD(CkptthldModel model)
	{
		return getSqlSession().selectList("selectListFromCKPTTHLD", model);
	}
	
	/**
	 *	Query CKPTTHLD to Insert a new record.
	 *
	 *  @param model The object containing values to be inserted.
	 */
	public void insertCKPTTHLD(CkptthldModel model) throws DataAccessException
	{
		getSqlSession().insert("insertCKPTTHLD", model);
	}
	
	/**
	 *	Query CKPTTHLD to Update an existing record.
	 *
	 *  @param model The object containing values to be updated.
	 */
	public void updateCKPTTHLD(CkptthldModel model) throws DataAccessException
	{
		getSqlSession().update("updateCKPTTHLD", model);
	}
	
	/**
	 * Query CKPTTHLD to Delete an existing record.
	 * 
	 * @param model
	 *            The object containing key values corresponding to the table
	 *            row to be deleted.
	 */
	public void deleteCKPTTHLD(CkptthldModel model) throws DataAccessException
	{
		getSqlSession().delete("deleteCKPTTHLD", model);
	}
}
