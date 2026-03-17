package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TobqoModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table TOBQO.
**/
public class TobqoDAOImpl 
	extends BaseSqlSessionSupport
	implements TobqoDAO
{
	
	/**
	   Creates a new TobqoDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public TobqoDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query TOBQO by using the primary keys in the given model.
     *    companyCode
     *    variationCode1
     *    variationCode2
     *    trxType
     *    payCode
     *    duration
     *    agentRoleCode
     *    levelIndicator
     *    premiumCategory
     *    effectiveDate
     *    userArea
     *    detailCompElemnt
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobqoModel selectByPrimaryKey(TobqoModel model)
	{
		return (TobqoModel)getSqlSession().selectOne("selectByPrimaryKeyFromTOBQO", model);
	}
	
	/**
	 *	Query TOBQO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOBQO(TobqoModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromTOBQO", model);
	}
	
	/**
	 * Prepare key columns for the inquiry.
	 */
	private void fixupSelectColumns(TobqoModel model)
	{
		String companyCode = model.getCompanyCode();
		if (companyCode != null)
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String variationCode1 = model.getVariationCode1();
		if (variationCode1 != null)
			model.setVariationCode1(variationCode1.trim().toUpperCase());

		String variationCode2 = model.getVariationCode2();
		if (variationCode2 != null)
			model.setVariationCode2(variationCode2.trim().toUpperCase());

		String trxType = model.getTrxType();
		if (trxType != null)
			model.setTrxType(trxType.trim().toUpperCase());

		String payCode = model.getPayCode();
		if (payCode != null)
			model.setPayCode(payCode.trim().toUpperCase());



		String agentRoleCode = model.getAgentRoleCode();
		if (agentRoleCode != null)
			model.setAgentRoleCode(agentRoleCode.trim().toUpperCase());
		
		String premiumCategory = model.getPremiumCategory();
		if (premiumCategory != null)
			model.setPremiumCategory(premiumCategory.trim().toUpperCase());

		String detailCompElemnt = model.getDetailCompElemnt();
		if (detailCompElemnt != null)
			model.setDetailCompElemnt(detailCompElemnt.trim().toUpperCase());



		String userArea = model.getUserArea();
		if (userArea != null)
			model.setUserArea(userArea.trim().toUpperCase());
	}
	
	
	
	
	
}
