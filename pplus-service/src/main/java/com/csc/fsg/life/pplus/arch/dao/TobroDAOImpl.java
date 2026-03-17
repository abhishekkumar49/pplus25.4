package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TobroModel;

/* Modifications: T0190, T0199, ENH1273, ENH1291 */

/**
	Data access class for table TOBRO.
**/
public class TobroDAOImpl 
	extends BaseSqlSessionSupport
	implements TobroDAO
{
	
	/**
	   Creates a new TobroDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public TobroDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query TOBRO by using the primary keys in the given model.
     *    companyCode
     *    errorCode
     *    userArea
     *    severityCode
     *    statusIndicator
     *    errorMessage
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobroModel selectByPrimaryKey(TobroModel model)
	{
		return (TobroModel)getSqlSession().selectOne("selectByPrimaryKeyFromTOBRO", model);
	}
	
	/**
	 *	Query TOBRO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOBRO(TobroModel model)
	{
		return getSqlSession().selectList("selectListFromTOBRO", model);
	}
	
	public List selectErrorMessagesFromTOBROByCompanyCodeAndErrorCodes(TobroModel model)
	{
		return getSqlSession().selectList("selectErrorMessagesFromTOBROByCompanyCodeAndErrorCodes", model);
	}
	
	public List<TobroModel> selectErrorMessagesFromTOBROByErrorCodes(TobroModel model)
	{
		return getSqlSession().selectList("selectErrorMessagesFromTOBROByErrorCodes", model);
	}
}
