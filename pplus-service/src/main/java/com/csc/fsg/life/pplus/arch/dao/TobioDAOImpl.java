package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TobioModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table TOBIO.
**/
public class TobioDAOImpl 
	extends BaseSqlSessionSupport
	implements TobioDAO
{
	
	/**
	   Creates a new TobioDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public TobioDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query TOBIO by using the primary keys in the given model.
     *    companyCode
     *    stateCode
     *    variationCode1
     *    variationCode2
     *    planCode
     *    effectiveDate
     *    appSignedDateVr
     *    policyEffDateVr
     *    hoRecvdDateVr
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobioModel selectByPrimaryKey(TobioModel model)
	{
		return (TobioModel)getSqlSession().selectOne("selectByPrimaryKeyFromTOBIO", model);
	}
	
	/**
	 *	Query TOBIO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOBIO(TobioModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromTOBIO", model);
	}
	
	/**
	 * Prepare key columns for the inquiry.
	 */
	private void fixupSelectColumns(TobioModel model)
	{
		String companyCode = model.getCompanyCode();
		if (companyCode != null)
			model.setCompanyCode(companyCode.trim().toUpperCase());
		
		String stateCode = model.getStateCode();
		if (stateCode != null)
			model.setStateCode(stateCode.trim().toUpperCase());
		

		String variationCode1 = model.getVariationCode1();
		if (variationCode1 != null)
			model.setVariationCode1(variationCode1.trim().toUpperCase());

		String variationCode2 = model.getVariationCode2();
		if (variationCode2 != null)
			model.setVariationCode2(variationCode2.trim().toUpperCase());

		String planCode = model.getPlanCode();
		if (planCode != null)
			model.setPlanCode(planCode.trim().toUpperCase());

	}
	
}
