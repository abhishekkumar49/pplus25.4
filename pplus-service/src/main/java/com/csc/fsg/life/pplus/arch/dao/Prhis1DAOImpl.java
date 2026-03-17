package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Prhis1Model;

/* Modifications: T0190, T0199 */

/**
	Data access class for table PRHIS1.
**/
public class Prhis1DAOImpl 
	extends BaseSqlSessionSupport
	implements Prhis1DAO
{
	
	/**
	   Creates a new Prhis1DAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Prhis1DAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query PRHIS1 by using the primary keys in the given model.
     *    companyCode
     *    productOrGroup
     *    planCode
     *    prodGroup
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Prhis1Model selectByPrimaryKey(Prhis1Model model)throws DataAccessException
	{
		return (Prhis1Model)getSqlSession().selectOne("selectByPrimaryKeyFromPRHIS1", model);
	}
	
	/**
	 *	Query PRHIS1 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<Prhis1Model> selectListFromPRHIS1(Prhis1Model model)throws DataAccessException
	{
		return getSqlSession().selectList("selectListFromPRHIS1", model);
	}
	
	
	public  void insertPRHIS1(Prhis1Model model)throws DataAccessException	
	{
		 getSqlSession().insert("insertPRHIS1", model);
	}
	
	public void updatePRHIS1(Prhis1Model model)throws DataAccessException
	{
		 getSqlSession().update("updatePRHIS1", model);
	}
	
	public void deletePRHIS1(Prhis1Model model)throws DataAccessException
	{
		getSqlSession().delete("deletePRHIS1", model);
	}
}
