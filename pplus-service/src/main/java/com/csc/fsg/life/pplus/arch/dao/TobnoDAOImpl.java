package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TobnoModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table TOBNO.
**/
public class TobnoDAOImpl 
	extends BaseSqlSessionSupport
	implements TobnoDAO
{
	
	/**
	   Creates a new TobnoDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public TobnoDAOImpl(UserContext context)
    {
        super(context);
    }
    

    /**
	 * Query TOBNO for one record. The query will be dynamically created based
	 * upon the populated attributes in the given model, with consideration of
	 * all valid wild card values in key fields.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the row that matched the query.
	 */
	@SuppressWarnings("unchecked")
	public List<TobnoModel> selectWildcardFromTOBNO(TobnoModel model) {
		String companyCode = model.getCompanyCode();
		if (companyCode != null)
			model.setCompanyCode(companyCode.trim().toUpperCase());
		
		String stateCode = model.getStateCode();
		if (stateCode != null)
			model.setStateCode(stateCode.trim().toUpperCase());
		
		String payNameCode = model.getPayNameCode();
		if (payNameCode != null)
			model.setPayNameCode(payNameCode.trim().toUpperCase());
		
		String regulation = model.getRegulation();
		if (regulation != null)
			model.setRegulation(regulation.trim().toUpperCase());

		String userArea = model.getUserArea();
		if (userArea != null)
			model.setUserArea(userArea.trim().toUpperCase());

		List<TobnoModel> result = getSqlSession().selectList("selectWildcardFromTOBNO", model);
		return result;

	}
}
