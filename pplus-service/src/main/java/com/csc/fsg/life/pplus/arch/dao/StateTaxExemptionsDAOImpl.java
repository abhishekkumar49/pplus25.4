package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.StateTaxExemptionsModel;

/* Modifications: ENH1280, ENH1312 */

public class StateTaxExemptionsDAOImpl extends BaseSqlSessionSupport implements  StateTaxExemptionsDAO{

	/**
	 * Creates a new DebtManagementGroupDAOImpl for the specified user context.
	 * 
	 * @param context
	 *            The user context.
	 **/
	public StateTaxExemptionsDAOImpl(UserContext context) {
		super(context);
	}

	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *            The object to fixup values in.
	 */
	private void fixupSelectColumns(StateTaxExemptionsModel model) {
		String companyCode = model.getCompanyCode();
		String mstrAgentId = model.getAgentId();
		String stateCode = model.getStateCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());
		if (StringUtils.hasText(mstrAgentId))
			model.setAgentId(DAOUtils.getJustifiedString(mstrAgentId.trim(), 10).toUpperCase());
		/*if (StringUtils.hasText(stateCode))
			model.setCompanyCode(stateCode.trim().toUpperCase());*/
		
	}
	
	@Override
	public List<StateTaxExemptionsModel> getStateTaxExemptionsData(StateTaxExemptionsModel model)
			throws DataAccessException {
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromAgemtStateTaxExempt", model);
	}

	@Override
	public StateTaxExemptionsModel getStateTaxExemptionRecord(StateTaxExemptionsModel model) throws DataAccessException {
		return getSqlSession().selectOne("selectRecordFromAgentStateTaxExempt", model);
	}
}
