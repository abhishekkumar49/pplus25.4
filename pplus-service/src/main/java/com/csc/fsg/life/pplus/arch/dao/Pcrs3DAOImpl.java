package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Pcrs3Model;

/* Modifications: ENH1267 */

/**
	Data access class for table PCRS3.
**/
public class Pcrs3DAOImpl 
	extends BaseSqlSessionSupport
	implements Pcrs3DAO
{
	
	/**
	   Creates a new Pcrs1DAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Pcrs3DAOImpl(UserContext context)
    {
        super(context);
    }

	/**
	 *	Query PCRS3 by using the primary keys in the given model.
     *    companyCode
     *    policyNumber
     *    servAgentId
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Pcrs3Model selectByPrimaryKey(Pcrs3Model model) throws DataAccessException
	{
		fixupSelectColumns(model);
		return (Pcrs3Model)getSqlSession().selectOne("selectByPrimaryKeyFromPCRS3", model);
	}
	
	/**
	 *	Query PCRS1 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<Pcrs3Model> selectListFromPCRS3(Pcrs3Model model) throws DataAccessException
	{
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromPCRS3", model);
	}
	
	private void fixupSelectColumns(Pcrs3Model model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String policyNumber = model.getPolicyNumber();
		if (StringUtils.hasText(policyNumber))
			model.setPolicyNumber(DAOUtils.getJustifiedString(policyNumber.trim(), 15).toUpperCase());

		String servAgentId = model.getServAgentId();
		if (StringUtils.hasText(servAgentId))
			model.setServAgentId(DAOUtils.getJustifiedString(servAgentId.trim(), 10).toUpperCase());
	}
}
