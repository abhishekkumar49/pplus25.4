package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.NpadModel;

/* Modifications: T0190, T0199, ENH1312 */

/**
	Data access class for table NPAD.
**/
public class NpadDAOImpl 
	extends BaseSqlSessionSupport
	implements NpadDAO
{
	
	/**
	   Creates a new NpadDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public NpadDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query NPAD by using the primary keys in the given model.
     *    companyCd
     *    policyNumber
     *    agencyNum
     *    agentId
     *    noteType
     *    originalOperid
     *    originalDtR
     *    changedOperid
     *    changedDtR
     *    beginDtR
     *    endDtR
     *    noteOrigination
     *    noteResolution
     *    noteSeverity
     *    notepadData
     *    timeStamp
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public NpadModel selectByPrimaryKey(NpadModel model)
	{
		return (NpadModel)getSqlSession().selectOne("selectByPrimaryKeyFromNPAD", model);
	}
	
	/**
	 *	AMI Query NPAD by using the primary keys in the given model.
     *    companyCd
     *    policyNumber
     *    agencyNum
     *    agentId
     *    noteType
     *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public NpadModel selectAmiRecordByPrimaryKey(NpadModel model)
	{
		return (NpadModel)getSqlSession().selectOne("selectAmiRecordByPrimaryKeyFromNPAD", model);
	}
	
	
	/**
	 *	Query NPAD for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromNPAD(NpadModel model)
	{
		return getSqlSession().selectList("selectListFromNPAD", model);
	}
}
