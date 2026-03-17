package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TobhoModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table TOBHO.
**/
public class TobhoDAOImpl 
	extends BaseSqlSessionSupport
	implements TobhoDAO
{
	
	/**
	   Creates a new TobhoDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public TobhoDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query TOBHO by using the primary keys in the given model.
     *    companyCode
     *    statCompanyCode
     *    issueState
     *    variationCode1
     *    variationCode2
     *    planCode
     *    businessEvent
     *    initialPaidInd
     *    hierLevel
     *    roleCode
     *    payNameType
     *    effectiveDate
     *    issueStateVr
     *    residentStateVr
     *    appSignStateVr
     *    polDelStateVr
     *    rsdntCountyVr
     *    nonRsdntCtyVr
     *    trainingVr
     *    finraVr
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobhoModel selectByPrimaryKey(TobhoModel model)
	{
		return (TobhoModel)getSqlSession().selectOne("selectByPrimaryKeyFromTOBHO", model);
	}
	
	/**
	 *	Query TOBHO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOBHO(TobhoModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromTOBHO", model);
	}
	
	/**
	 * Prepare key columns for the inquiry.
	 */
	private void fixupSelectColumns(TobhoModel model)
	{
		String companyCode = model.getCompanyCode();
		if (companyCode != null)
			model.setCompanyCode(companyCode.trim().toUpperCase());
		
		String statCompanyCode = model.getStatCompanyCode();
		if (statCompanyCode != null)
			model.setStatCompanyCode(statCompanyCode.trim().toUpperCase());
		
		String issueState = model.getIssueState();
		if (issueState != null)
			model.setIssueState(issueState.trim().toUpperCase());
		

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
