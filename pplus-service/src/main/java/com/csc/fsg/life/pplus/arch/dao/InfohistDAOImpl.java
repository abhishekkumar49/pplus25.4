package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.InfohistModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table INFOHIST.
**/
public class InfohistDAOImpl 
	extends BaseSqlSessionSupport
	implements InfohistDAO
{
	
	/**
	   Creates a new InfohistDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public InfohistDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query INFOHIST by using the primary keys in the given model.
     *    sequenceNumber
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public InfohistModel selectByPrimaryKey(InfohistModel model)
	{
		return (InfohistModel)getSqlSession().selectOne("selectByPrimaryKeyFromINFOHIST", model);
	}
	
	/**
	 *	Query INFOHIST for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromINFOHIST(InfohistModel model)
	{
		return getSqlSession().selectList("selectListFromINFOHIST", model);
	}
}
