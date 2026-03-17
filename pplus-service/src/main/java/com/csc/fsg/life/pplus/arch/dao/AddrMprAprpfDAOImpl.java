package com.csc.fsg.life.pplus.arch.dao;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AddrMprAprpfModel;

/* Modifications: T0190, T0199 */

public class AddrMprAprpfDAOImpl extends BaseSqlSessionSupport
implements AddrMprAprpfDAO{

	public AddrMprAprpfDAOImpl(UserContext context)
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
	private void fixupSelectColumns(AddrMprAprpfModel model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
		
		String mstrAgentId = model.getMstrAgentId();
		if (StringUtils.hasText(mstrAgentId))
			model.setMstrAgentId(DAOUtils.getJustifiedString(mstrAgentId.trim(), 10).toUpperCase());
	}
    	
	public AddrMprAprpfModel selectFromAddrMprAprpf(AddrMprAprpfModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return (AddrMprAprpfModel)getSqlSession().selectOne("selectFromAddrMprAprpf", model);
	}
	
}
