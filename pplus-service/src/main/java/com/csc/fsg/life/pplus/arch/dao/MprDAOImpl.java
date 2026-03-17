package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.MprModel;

/* Modifications: T0190, T0199, PPLUS-2119 ENH1148, ENH1362*/

/**
	Data access class for table MPR.
**/
public class MprDAOImpl 
	extends BaseSqlSessionSupport
	implements MprDAO
{
	
	/**
	   Creates a new MprDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public MprDAOImpl(UserContext context)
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
	
	private void fixupSelectColumns(MprModel model)
	{
		String companyCode = model.getMstrCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setMstrCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getMstrAgentId();
		if (StringUtils.hasText(agentId))
			model.setMstrAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
		
		String nationalProdNo = model.getNationalProdNo();
		if (StringUtils.hasText(nationalProdNo))
			model.setNationalProdNo(nationalProdNo.trim());
	}
    

	/**
	 *	Query MPR by using the primary keys in the given model.
     *    mstrAgentId
     *    mstrCompanyCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public MprModel selectByPrimaryKey(MprModel model) throws DataAccessException
	{
		fixupSelectColumns(model);
		return (MprModel)getSqlSession().selectOne("selectByPrimaryKeyFromMPR", model);
	}
	
	/**
	 *	Query MPR for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<MprModel> selectListFromMPR(MprModel model) throws DataAccessException
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromMPR", model);
	}
	
	public List<MprModel> selectNpnFromMPR(MprModel model) throws DataAccessException {
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectNpnFromMPR", model);
	}
}
