package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CgrpModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table CGRP.
**/
public class CgrpDAOImpl 
	extends BaseSqlSessionSupport
	implements CgrpDAO
{
	
	/**
	   Creates a new CgrpDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public CgrpDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query CGRP by using the primary keys in the given model.
     *    companyCode
     *    compElement
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public CgrpModel selectByPrimaryKey(CgrpModel model) throws DataAccessException
	{
		return (CgrpModel)getSqlSession().selectOne("selectByPrimaryKeyFromCGRP", model);
	}
	
	/**
	 *	Query CGRP for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<CgrpModel> selectListFromCGRP(CgrpModel model) throws DataAccessException
	{
		return getSqlSession().selectList("selectListFromCGRP", model);
	}
	
	public void updateCGRP(CgrpModel cgrpModel) throws DataAccessException
	{
		getSqlSession().update("updateCGRP", cgrpModel);
	}


	public void insertCGRP(CgrpModel cgrpModel) throws DataAccessException
	{
		getSqlSession().insert("insertCGRP", cgrpModel);
	}
	
	public void deleteCGRP(CgrpModel model) 
	{
		getSqlSession().delete("deleteCGRP", model);
	}
}
