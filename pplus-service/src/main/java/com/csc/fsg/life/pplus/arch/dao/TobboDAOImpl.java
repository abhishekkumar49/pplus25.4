package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TobboModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table TOBBO.
**/
public class TobboDAOImpl 
	extends BaseSqlSessionSupport
	implements TobboDAO
{
	
	/**
	   Creates a new TobboDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public TobboDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query TOBBO by using the primary keys in the given model.
     *    companyCode
     *    tableSubset
     *    variationCode1
     *    variationCode2
     *    basePlanCode
     *    coveragePlanCd
     *    effectiveDate
     *    userArea
     *    spClsCommCode
     *    spClsDuration
     *    spClsLimitInd
     *    ratFctrCommCode
     *    ratFctrDuration
     *    ratFctrDurLimI
     *    ratFctrAmtInd
     *    ratFctrAmtPct
     *    ratFctrAmtLimI
     *    flatExCommCode
     *    flatExDur
     *    flatExDurLimI
     *    flatExAccumInd
     *    flatExAmount
     *    flatExAmtLimI
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobboModel selectByPrimaryKey(TobboModel model)
	{
		return (TobboModel)getSqlSession().selectOne("selectByPrimaryKeyFromTOBBO", model);
	}
	
	/**
	 *	Query TOBBO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOBBO(TobboModel model)
	{
		return getSqlSession().selectList("selectListFromTOBBO", model);
	}
}
