package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Tob8oModel;

/* Modifications: T0190, T0199, PPLUSDEV-10836 */

/**
	Data access class for table TOB8O.
**/
public class Tob8oDAOImpl 
	extends BaseSqlSessionSupport
	implements Tob8oDAO
{
	
	/**
	   Creates a new Tob8oDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Tob8oDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query TOB8O by using the primary keys in the given model.
     *    companyCode
     *    stateCode
     *    variationCode1
     *    variationCode2
     *    planCode
     *    effectiveDate
     *    userArea
     *    licenseLloa1Code
     *    licenseLloa2Code
     *    licenseLloa3Code
     *    licenseLloa4Code
     *    licenseLloa5Code
     *    businessCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Tob8oModel selectByPrimaryKey(Tob8oModel model)
	{
		
		return (Tob8oModel)getSqlSession().selectOne("selectByPrimaryKeyFromTOB8O", model);
	}
	
	/**
	 *	Query TOB8O for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOB8O(Tob8oModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromTOB8O", model);
	}
	
	/**
	 * Prepare key columns for the inquiry.
	 */
	private void fixupSelectColumns(Tob8oModel model)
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


		String userArea = model.getUserArea();
		if (userArea != null)
			model.setUserArea(userArea.trim().toUpperCase());
	}

	public List selectListFromTOB8OByStateCode(Tob8oModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromTOB8OByStateCode", model);
	}
}
