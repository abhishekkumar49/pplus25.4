package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.pplus.arch.bo.*;

/* Modifications: ENH1247, ENH1250, T0199 */

/**
	Data access class for table BGCEXT.
**/
public class BgcheckDAOImpl 
	extends BaseSqlSessionSupport
	implements BgcheckDAO
{
	
	/**
	   Creates a new BgcheckDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public BgcheckDAOImpl(UserContext context)
    {
        super(context);
    }

    /**
	 *	Query BGCHECK for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	@SuppressWarnings("rawtypes")
	public List selectListFromBGCHECK(BgcheckModel model)
	{
		return getSqlSession().selectList("selectListFromBGCHECK", model);
	}
	@SuppressWarnings("rawtypes")
	public List lookupBGCHECK(BgcheckModel model)
	{
		return getSqlSession().selectList("lookupBGCHECK", model);
	}
}
