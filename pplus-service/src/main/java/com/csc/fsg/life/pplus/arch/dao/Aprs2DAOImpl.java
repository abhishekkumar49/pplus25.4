package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Aprs2Model;

/* Modifications: T0190, T0199 */

/**
	Data access class for table APRS2.
**/
public class Aprs2DAOImpl 
	extends BaseSqlSessionSupport
	implements Aprs2DAO
{
	
	/**
	   Creates a new Aprs2DAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Aprs2DAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query APRS2 by using the primary keys in the given model.
     *    companyCode
     *    agentId
     *    sequenceNumber
     *    achievementCode
     *    achievementYears
     *    achievementDte
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Aprs2Model selectByPrimaryKey(Aprs2Model model)
	{
		return (Aprs2Model)getSqlSession().selectOne("selectByPrimaryKeyFromAPRS2", model);
	}
	
	/**
	 *	Query APRS2 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAPRS2(Aprs2Model model)
	{
		return getSqlSession().selectList("selectListFromAPRS2", model);
	}
}
