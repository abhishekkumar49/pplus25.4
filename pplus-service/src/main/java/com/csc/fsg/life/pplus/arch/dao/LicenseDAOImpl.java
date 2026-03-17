package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.LicenseModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table LICENSE.
**/
public class LicenseDAOImpl 
	extends BaseSqlSessionSupport
	implements LicenseDAO
{
	
	/**
	   Creates a new LicenseDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public LicenseDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query LICENSE by using the primary keys in the given model.
     *    mstrCompanyCode
     *    mstrAgentId
     *    stateCode
     *    licenseType
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public LicenseModel selectByPrimaryKey(LicenseModel model)
	{
		return (LicenseModel)getSqlSession().selectOne("selectByPrimaryKeyFromLICENSE", model);
	}
	
	/**
	 *	Query LICENSE for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromLICENSE(LicenseModel model)
	{
		return getSqlSession().selectList("selectListFromLICENSE", model);
	}
}
