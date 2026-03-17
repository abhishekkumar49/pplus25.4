package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.PrhiModel;

/* Modifications: T0190, T0199,PPLUSDEV-21568 */

/**
	Data access class for table PRHI.
**/
public class PrhiDAOImpl 
	extends BaseSqlSessionSupport
	implements PrhiDAO
{
	
	/**
	   Creates a new PrhiDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public PrhiDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query PRHI by using the primary keys in the given model.
     *    companyCode
     *    productOrGroup
     *    planCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public PrhiModel selectByPrimaryKey(PrhiModel model)throws DataAccessException
	{
		return (PrhiModel)getSqlSession().selectOne("selectByPrimaryKeyFromPRHI", model);
	}
	
	/**
	 *	Query PRHI for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<PrhiModel> selectListFromPRHI(PrhiModel model)throws DataAccessException
	{
		return getSqlSession().selectList("selectListFromPRHI", model);
	}
	
	public void updatePRHI(PrhiModel model)throws DataAccessException
	{
		 getSqlSession().update("updatePRHI", model);
	}
	
	public void insertPRHI(PrhiModel model)	throws DataAccessException
	{
		 getSqlSession().insert("insertPRHI", model);
	}
	
	public void deletePRHI(PrhiModel model)throws DataAccessException
	{
		getSqlSession().delete("deletePRHI", model);
	}
	public List<PrhiModel> selectListPlanCodesFromPRHI(PrhiModel model)throws DataAccessException
	{
		return getSqlSession().selectList("selectListPlanCodesFromPRHI", model);
	}
}
