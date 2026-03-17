package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TobgoModel;

/* Modifications: T0190, T0199 */

/**
	Data access class for table TOBGO.
**/
public class TobgoDAOImpl 
	extends BaseSqlSessionSupport
	implements TobgoDAO
{
	
	/**
	   Creates a new TobgoDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public TobgoDAOImpl(UserContext context)
    {
        super(context);
    }
    

    /**
	 * Query TOBGO for one record. The query will be dynamically created based
	 * upon the populated attributes in the given model, with consideration of
	 * all valid wild card values in key fields.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the row that matched the query.
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<TobgoModel> selectWildcardFromTOBGO(TobgoModel model) {
		String companyCode = model.getCompanyCode();
		if (companyCode != null)
			model.setCompanyCode(companyCode.trim().toUpperCase());
		
		String stateCode = model.getStateCode();
		if (stateCode != null)
			model.setStateCode(stateCode.trim().toUpperCase());
		
		
		
		List<TobgoModel> results = getSqlSession().selectList("selectWildcardFromTOBGO", model);
		return results;
	}
}
