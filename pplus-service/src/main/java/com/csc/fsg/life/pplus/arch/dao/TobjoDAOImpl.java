package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TobjoModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table TOBJO.
**/
public class TobjoDAOImpl 
	extends BaseSqlSessionSupport
	implements TobjoDAO
{
	
	/**
	   Creates a new TobjoDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public TobjoDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query TOBJO by using the primary keys in the given model.
     *    companyCode
     *    stateCode
     *    variationCode1
     *    variationCode2
     *    planCode
     *    effectiveDate
     *    licenseAloa1Code
     *    licenseAloa2Code
     *    licenseAloa3Code
     *    licenseAloa4Code
     *    licenseAloa5Code
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobjoModel selectByPrimaryKey(TobjoModel model)
	{
		return (TobjoModel)getSqlSession().selectOne("selectByPrimaryKeyFromTOBJO", model);
	}
	
	/**
	 *	Query TOBJO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOBJO(TobjoModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromTOBJO", model);
	}
	
	/**
	 * Prepare key columns for the inquiry.
	 */
	private void fixupSelectColumns(TobjoModel model)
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

