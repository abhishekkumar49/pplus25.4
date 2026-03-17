package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Tob9oModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table TOB9O.
**/
public class Tob9oDAOImpl 
	extends BaseSqlSessionSupport
	implements Tob9oDAO
{
	
	/**
	   Creates a new Tob9oDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Tob9oDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query TOB9O by using the primary keys in the given model.
     *    companyCode
     *    stateCode
     *    variationCode1
     *    variationCode2
     *    covPlanCode
     *    effectiveDate
     *    userArea
     *    finraCode1
     *    finraCode2
     *    finraCode3
     *    finraCode4
     *    finraCode5
     *    finraCode6
     *    finraCode7
     *    finraCode8
     *    finraCode9
     *    finraCode10
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Tob9oModel selectByPrimaryKey(Tob9oModel model)
	{
		return (Tob9oModel)getSqlSession().selectOne("selectByPrimaryKeyFromTOB9O", model);
	}
	
	/**
	 *	Query TOB9O for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOB9O(Tob9oModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromTOB9O", model);
	}
	/**
	 * Prepare key columns for the inquiry.
	 */
	private void fixupSelectColumns(Tob9oModel model)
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

		String covPlanCode = model.getCovPlanCode();
		if (covPlanCode != null)
			model.setCovPlanCode(covPlanCode.trim().toUpperCase());
		
		String userArea = model.getUserArea();
		if (userArea != null)
			model.setUserArea(userArea.trim().toUpperCase());


	}

	
}
