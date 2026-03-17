package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Polhies1Model;

/* Modifications: T0190, T0199 */

/**
	Data access class for table POLHIES1.
**/
public class Polhies1DAOImpl 
	extends BaseSqlSessionSupport
	implements Polhies1DAO
{
	
	/**
	   Creates a new Polhies1DAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Polhies1DAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query POLHIES1 by using the primary keys in the given model.
     *    companyCode
     *    policyNumber
     *    producerGrpCode
     *    lvl1AgentRoleCd
     *    level1AgentId
     *    level1AgentPro
     *    terminationDte
     *    hierarchyLevel
     *    agentId
     *    agentProfile
     *    recordType
     *    cvgOrSeqNumber
     *    validationInd
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Polhies1Model selectByPrimaryKey(Polhies1Model model)
	{
		return (Polhies1Model)getSqlSession().selectOne("selectByPrimaryKeyFromPOLHIES1", model);
	}
	
	/**
	 *	Query POLHIES1 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromPOLHIES1(Polhies1Model model)
	{
		return getSqlSession().selectList("selectListFromPOLHIES1", model);
	}
}
