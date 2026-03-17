package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Polhist_policy_addModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table POLHIST_POLICY_ADD.
**/
public class Polhist_policy_addDAOImpl 
	extends BaseSqlSessionSupport
	implements Polhist_policy_addDAO
{
	
	/**
	   Creates a new Polhist_policy_addDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Polhist_policy_addDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query POLHIST_POLICY_ADD by using the primary keys in the given model.
     *    companyCode
     *    policyNumber
     *    fileCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Polhist_policy_addModel selectByPrimaryKey(Polhist_policy_addModel model)
	{
		return (Polhist_policy_addModel)getSqlSession().selectOne("selectByPrimaryKeyFromPOLHIST_POLICY_ADD", model);
	}
	
	/**
	 *	Query POLHIST_POLICY_ADD for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromPOLHIST_POLICY_ADD(Polhist_policy_addModel model)
	{
		return getSqlSession().selectList("selectListFromPOLHIST_POLICY_ADD", model);
	}
}
