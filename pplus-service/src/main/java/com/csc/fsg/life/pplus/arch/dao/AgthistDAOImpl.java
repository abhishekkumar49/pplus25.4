package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;

/* Modifications: T0190, T0199, PPLUS-1951 */

/**
	Data access class for table AGTHIST.
**/
public class AgthistDAOImpl 
	extends BaseSqlSessionSupport
	implements AgthistDAO
{
	
	/**
	   Creates a new AgthistDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public AgthistDAOImpl(UserContext context)
    {
        super(context);
    }
    
    /**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *        The object to fixup values in.
	 */
	private void fixupSelectColumns(AgthistModel model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
		
		String polNumber = model.getPolicyNumber();
		if (StringUtils.hasText(polNumber))
			model.setPolicyNumber(DAOUtils.getJustifiedString(polNumber.trim(), 15).toUpperCase());
		
	}
	
	/**
	 *	Query AGTHIST by using the primary keys in the given model.
     *    companyCode
     *    policyNumber
     *    policyFileCode
     *    agentId
     *    agentFileCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public AgthistModel selectByPrimaryKey(AgthistModel model)
	{
		fixupSelectColumns(model);
		return (AgthistModel)getSqlSession().selectOne("selectByPrimaryKeyFromAGTHIST", model);
	}
	
	/**
	 *	Query AGTHIST for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAGTHIST(AgthistModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromAGTHIST", model);
	}
}
