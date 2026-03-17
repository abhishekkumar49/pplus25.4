package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TobdoModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table TOBDO.
**/
public class TobdoDAOImpl 
	extends BaseSqlSessionSupport
	implements TobdoDAO
{
	
	/**
	   Creates a new TobdoDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public TobdoDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query TOBDO by using the primary keys in the given model.
     *    companyCode
     *    stateCode
     *    payNameCode
     *    effectiveDate
     *    userArea
     *    plmaInd
     *    apptReqmtsInd
     *    licWindowsDays
     *    valSeverity
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobdoModel selectByPrimaryKey(TobdoModel model)
	{
		return (TobdoModel)getSqlSession().selectOne("selectByPrimaryKeyFromTOBDO", model);
	}
	
	/**
	 *	Query TOBDO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOBDO(TobdoModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromTOBDO", model);
	}
	
	/**
	 * Prepare key columns for the inquiry.
	 */
	private void fixupSelectColumns(TobdoModel model)
	{
		String companyCode = model.getCompanyCode();
		if (companyCode != null)
			model.setCompanyCode(companyCode.trim().toUpperCase());
		
		String stateCode = model.getStateCode();
		if (stateCode != null)
			model.setStateCode(stateCode.trim().toUpperCase());

		String payNameCode = model.getPayNameCode();
		if (payNameCode != null)
			model.setPayNameCode(payNameCode.trim().toUpperCase());
		
		String userArea = model.getUserArea();
		if (userArea != null)
			model.setUserArea(userArea.trim().toUpperCase());

	}

}
