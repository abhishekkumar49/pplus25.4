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

public class MprAprAprPfDAOImpl extends BaseSqlSessionSupport implements  MprAprAprPfDAO {

	/**
	 * Creates a new DebtManagementGroupDAOImpl for the specified user context.
	 * 
	 * @param context
	 *            The user context.
	 **/
	public MprAprAprPfDAOImpl(UserContext context) {
		super(context);
	}

	private void fixupSelectColumns(MprAprAprpfModel model) {
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());
		
		String agentId = model.getProducerId();
		if (StringUtils.hasText(agentId))
			model.setProducerId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
		
		String mstrAgentId = model.getMstrAgentId();
		if (StringUtils.hasText(mstrAgentId))
			model.setMstrAgentId(DAOUtils.getJustifiedString(mstrAgentId.trim(), 10).toUpperCase());
		
	}

	@Override
	public List<MprAprAprpfModel> selectListFromMprAprAprpf(MprAprAprpfModel model) throws DataAccessException {
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromMprAprAprpf", model);
	}
	

}
