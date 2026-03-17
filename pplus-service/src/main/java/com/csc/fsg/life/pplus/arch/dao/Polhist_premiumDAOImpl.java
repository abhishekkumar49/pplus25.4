package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Polhist_premiumModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table POLHIST_PREMIUM.
**/
public class Polhist_premiumDAOImpl 
	extends BaseSqlSessionSupport
	implements Polhist_premiumDAO
{
	
	/**
	   Creates a new Polhist_premiumDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Polhist_premiumDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query POLHIST_PREMIUM by using the primary keys in the given model.
     *    companyCode
     *    policyNumber
     *    fileCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Polhist_premiumModel selectByPrimaryKey(Polhist_premiumModel model)
	{
		return (Polhist_premiumModel) getSqlSession().selectOne("selectByPrimaryKeyFromPOLHIST_PREMIUM", model);
	}
	
	/**
	 *	Query POLHIST_PREMIUM for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromPOLHIST_PREMIUM(Polhist_premiumModel model)
	{
		return getSqlSession().selectList("selectListFromPOLHIST_PREMIUM", model);
	}
}
