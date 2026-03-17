package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TobxoModel;

/* Modifications: ENH1261, T0199 */ 

/**
	Data access class for table TOBXO.
**/
public class TobxoDAOImpl 
	extends BaseSqlSessionSupport
	implements TobxoDAO
{
	
	/**
	   Creates a new TobxoDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public TobxoDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query TOBXO by using the primary keys in the given model.
     *    companyCode
     *    variationCode1
     *    variationCode2
     *    advancePlanCode
     *    effectiveDate
     *    covPlanCode
     *    trxType
     *    termDuration
     *    paidToDuration
     *    userArea
     *    termRecoupRule
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobxoModel selectByPrimaryKey(TobxoModel model)
	{
		return (TobxoModel)getSqlSession().selectOne("selectByPrimaryKeyFromTOBXO", model);
	}
	
	/**
	 *	Query TOBXO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOBXO(TobxoModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromTOBXO", model);
	}
	
	/**
	 * Prepare key columns for the inquiry.
	 */
	private void fixupSelectColumns(TobxoModel model)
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

		String advPlanCode = model.getAdvancePlanCode();
		if (advPlanCode != null)
			model.setAdvancePlanCode(advPlanCode.trim().toUpperCase());

		String covPlanCode = model.getCovPlanCode();
		if (covPlanCode != null)
			model.setCovPlanCode(covPlanCode.trim().toUpperCase());
		
		String trxType = model.getTrxType();
		if (trxType != null)
			model.setTrxType(trxType.trim().toUpperCase());
		
	}
}
