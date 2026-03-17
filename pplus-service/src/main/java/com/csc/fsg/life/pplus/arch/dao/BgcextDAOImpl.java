package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.pplus.arch.bo.*;

/* Modifications: ENH1247, T0199 */
/**
	Data access class for table BGCEXT.
**/
public class BgcextDAOImpl 
	extends BaseSqlSessionSupport
	implements BgcextDAO
{
	
	/**
	   Creates a new BgcextDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public BgcextDAOImpl(UserContext context)
    {
        super(context);
    }

	/**
	 *	Query BGCEXT by using the primary keys in the given model.
     *    companyCode
     *    agentId
     *    mstrCompanyCode
     *    mstrAgentId
     *    requestType
     *    timeStamp
     *    identityNumber
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public BgcextModel selectByPrimaryKey(BgcextModel model)
	{
		return (BgcextModel)getSqlSession().selectOne("selectByPrimaryKeyFromBGCEXT", model);
	}
	
	/**
	 *	Query BGCEXT for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromBGCEXT(BgcextModel model)
	{
		return getSqlSession().selectList("selectListFromBGCEXT", model);
	}
	
	public void insertBGCEXT(BgcextModel model) {
		getSqlSession().insert("insertBGCEXT", model);
	}
}
