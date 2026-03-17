package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Ahfs1Model;

/* Modifications: T0190, T0199, PPLUS-2542 */

/**
	Data access class for table AHFS1.
**/
public class Ahfs1DAOImpl 
	extends BaseSqlSessionSupport
	implements Ahfs1DAO
{
	
	/**
	   Creates a new Ahfs1DAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Ahfs1DAOImpl(UserContext context)
    {
        super(context);
    }
    
    /**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *            The object to fixup values in.
	 */
	private void fixupSelectColumns(Ahfs1Model model) {
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String polNum = model.getPolicyNumber();
		if (StringUtils.hasText(polNum))
			model.setPolicyNumber(DAOUtils.getJustifiedString(polNum.trim(), 15).toUpperCase());
		
		String agentId = model.getAgentId();
		if (StringUtils.hasText(polNum))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
		
		String distribAgentId = model.getDistribAgentId();
		if (StringUtils.hasText(polNum))
			model.setDistribAgentId(DAOUtils.getJustifiedString(distribAgentId.trim(), 10).toUpperCase());
	}
    

	/**
	 *	Query AHFS1 by using the primary keys in the given model.
     *    companyCode
     *    policyNumber
     *    policyFileCode
     *    agentId
     *    agentFileCode
     *    distribAgentId
     *    distribFileCode
     *    distribAcctId
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Ahfs1Model selectByPrimaryKey(Ahfs1Model model)
	{
		fixupSelectColumns(model);
		return (Ahfs1Model)getSqlSession().selectOne("selectByPrimaryKeyFromAHFS1", model);
	}
	
	/**
	 *	Query AHFS1 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAHFS1(Ahfs1Model model)
	{
		return getSqlSession().selectList("selectListFromAHFS1", model);
	}
}
