package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TobpoModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table TOBPO.
**/
public class TobpoDAOImpl 
	extends BaseSqlSessionSupport
	implements TobpoDAO
{
	
	/**
	   Creates a new TobpoDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public TobpoDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query TOBPO by using the primary keys in the given model.
     *    companyCode
     *    stateCode
     *    variationCode1
     *    variationCode2
     *    planCode
     *    productLine
     *    trainingType
     *    effectiveDate
     *    userArea
     *    coursePointer1
     *    coursePointer2
     *    coursePointer3
     *    coursePointer4
     *    coursePointer5
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobpoModel selectByPrimaryKey(TobpoModel model)
	{
		return (TobpoModel)getSqlSession().selectOne("selectByPrimaryKeyFromTOBPO", model);
	}
	
	/**
	 *	Query TOBPO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOBPO(TobpoModel model)
	{
		return getSqlSession().selectList("selectListFromTOBPO", model);
	}

	 /**
	 * Query TOBPO for one record. The query will be dynamically created based
	 * upon the populated attributes in the given model, with consideration of
	 * all valid wild card values in key fields.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the row that matched the query.
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<TobpoModel> selectWildcardFromTOBPO(TobpoModel model) {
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

		String userArea = model.getUserArea();
		if (userArea != null)
			model.setUserArea(userArea.trim().toUpperCase());
		
		String planCode = model.getPlanCode();
		if (planCode != null)
			model.setPlanCode(planCode.trim().toUpperCase());
		
		List<TobpoModel> results = getSqlSession().selectList("selectWildcardFromTOBPO", model);
		return results;
	}
}
