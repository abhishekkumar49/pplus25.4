package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.ProdfaModel;

/* Modifications: T0190, T0199, PPLUS-2386 */

/**
	Data access class for table PRODFA.
**/
public class ProdfaDAOImpl 
	extends BaseSqlSessionSupport
	implements ProdfaDAO
{
	
	/**
	   Creates a new ProdfaDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public ProdfaDAOImpl(UserContext context)
    {
        super(context);
    }
    
    /**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *  The object to fixup values in.
	 */
	
	private void fixupSelectColumns(ProdfaModel model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getProducerId();
		if (StringUtils.hasText(agentId))
			model.setProducerId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
		
		String agentAccId = model.getAgtAcctId();
		if (StringUtils.hasText(agentAccId))
			model.setAgtAcctId(DAOUtils.getJustifiedString(agentAccId.trim(), 6).toUpperCase());
	}
    
	/**
	 *	Query PRODFA by using the primary keys in the given model.
     *    companyCode
     *    producerId
     *    agtAcctId
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public ProdfaModel selectByPrimaryKey(ProdfaModel model)
	{
		fixupSelectColumns(model);
		return (ProdfaModel)getSqlSession().selectOne("selectByPrimaryKeyFromPRODFA", model);
	}
	
	/**
	 *	Query PRODFA for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromPRODFA(ProdfaModel model)
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromPRODFA", model);
	}
	
	public void updatePRODFA(ProdfaModel model)
	throws DataAccessException
	{
		fixupSelectColumns(model);
		getSqlSession().update("updatePRODFA", model);
	}
	
	public  void insertPRODFA(ProdfaModel model)
	throws DataAccessException
	{
		fixupSelectColumns(model);
	    getSqlSession().insert("insertPRODFA", model);
	}
	
	public  void deletePRODFA(ProdfaModel model)
	throws DataAccessException
	{
		fixupSelectColumns(model);
		getSqlSession().insert("deletePRODFA", model);
	}
}
