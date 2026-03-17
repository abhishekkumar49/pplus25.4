package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.MprAprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.DebtManagementGroupModel;

/* Modifications: ENH1148 */

public class DebtManagementGroupDAOImpl extends BaseSqlSessionSupport implements  DebtManagementGroupDAO{

	/**
	 * Creates a new DebtManagementGroupDAOImpl for the specified user context.
	 * 
	 * @param context
	 *            The user context.
	 **/
	public DebtManagementGroupDAOImpl(UserContext context) {
		super(context);
	}

	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *            The object to fixup values in.
	 */
	private void fixupSelectColumns(DebtManagementGroupModel model) {
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());
		
	}
	
	private void fixupSelectColumns(MprAprAprpfModel model) {
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());
		
		String mstrAgentId = model.getMstrAgentId();
		if (StringUtils.hasText(mstrAgentId))
			model.setMstrAgentId(DAOUtils.getJustifiedString(mstrAgentId.trim(), 10).toUpperCase());
		
	}

	@Override
	public DebtManagementGroupModel selectDebtManagementGroupNameFromDebtManagementGroup(DebtManagementGroupModel model)
			throws DataAccessException {
		fixupSelectColumns(model);
		return getSqlSession().selectOne("selectDebtManagementGroupNameFromDebtManagementGroup", model);
	}
	
	@Override
	public List<DebtManagementGroupModel> selectListFromDebtManagementGroup(DebtManagementGroupModel model)
			throws DataAccessException {
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromDebtManagementGroup", model);
	}

	@Override
	public List<DebtManagementGroupModel> selectDebtMgmtGrpListFromAprAndDebtMgmtGroupByMasterAgentId(MprAprAprpfModel model) throws DataAccessException {
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectDebtMgmtGrpListFromAprAndDebtMgmtGroupByMasterAgentId", model);
	}
}
