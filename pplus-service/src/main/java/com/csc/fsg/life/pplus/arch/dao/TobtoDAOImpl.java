package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TobtoModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table TOBTO.
**/
public class TobtoDAOImpl 
	extends BaseSqlSessionSupport
	implements TobtoDAO
{
	
	/**
	   Creates a new TobtoDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public TobtoDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query TOBTO by using the primary keys in the given model.
     *    companyCode
     *    contractType
     *    effectiveDate
     *    compArrangemnt
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobtoModel selectByPrimaryKey(TobtoModel model)
	{
		return (TobtoModel)getSqlSession().selectOne("selectByPrimaryKeyFromTOBTO", model);
	}
	
	/**
	 *	Query TOBTO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOBTO(TobtoModel model)
	{
		return getSqlSession().selectList("selectListFromTOBTO", model);
	}
}
