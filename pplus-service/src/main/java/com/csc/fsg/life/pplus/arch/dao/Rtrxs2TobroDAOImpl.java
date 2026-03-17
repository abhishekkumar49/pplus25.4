package com.csc.fsg.life.pplus.arch.dao;

/* Modifications: ENH1273 */

import java.util.List;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Rtrxs2TobroModel;

public class Rtrxs2TobroDAOImpl extends BaseSqlSessionSupport implements Rtrxs2TobroDAO {

	/**
	 * Creates a new Rtrxs2TobroDAOImpl for the specified user context.
	 * 
	 * @param context
	 *            The user context.
	 **/
	public Rtrxs2TobroDAOImpl(UserContext context) {
		super(context);
	}

	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *            The object to fixup values in.
	 */
	private void fixupSelectColumns(Rtrxs2TobroModel model) {
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());

		String polNum = model.getPolicyNumber();
		if (StringUtils.hasText(polNum))
			model.setPolicyNumber(DAOUtils.getJustifiedString(polNum.trim(), 15).toUpperCase());
	}
	
	public List<Rtrxs2TobroModel> selectListFromRtrxs2Tobro(Rtrxs2TobroModel model) {
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromRtrxs2Tobro", model);
	}
}
