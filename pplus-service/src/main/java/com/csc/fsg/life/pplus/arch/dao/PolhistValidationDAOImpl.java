package com.csc.fsg.life.pplus.arch.dao;

/* Modifications: ENH1273 */

import java.util.List;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.PolhistValidationModel;

public class PolhistValidationDAOImpl extends BaseSqlSessionSupport implements PolhistValidationDAO {

	/**
	 * Creates a new PolhistValidationDAOImpl for the specified user context.
	 * 
	 * @param context
	 *            The user context.
	 **/
	public PolhistValidationDAOImpl(UserContext context) {
		super(context);
	}

	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *            The object to fixup values in.
	 */
	private void fixupSelectColumns(PolhistValidationModel model) {
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getHierarchyAgentId();
		if (StringUtils.hasText(agentId))
			model.setHierarchyAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());

		String mstrAgentId = model.getPolicyNumber();
		if (StringUtils.hasText(mstrAgentId))
			model.setPolicyNumber(DAOUtils.getJustifiedString(mstrAgentId.trim(), 15).toUpperCase());
	}

	/**
	 * Query POLHIST_VALIDATION by using the primary keys in the given model.
	 * companyCode policyNumber fileCode
	 * 
	 * @param model
	 *            The object containing primary key values to query on.
	 * @return the row object that matched the query.
	 */
	public PolhistValidationModel selectByPrimaryKey(PolhistValidationModel model) {
		fixupSelectColumns(model);
		return (PolhistValidationModel) getSqlSession().selectOne("selectByPrimaryKeyFromPOLHIST_VALIDATION", model);
	}

	/**
	 * Query POLHIST_VALIDTION for 1 or many records. The query will be
	 * dynamically created based upon the populated attributes in the given
	 * model.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<PolhistValidationModel> selectListFromPOLHIST_VALIDATION(PolhistValidationModel model) {
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromPOLHIST_VALIDATION", model);
	}
	
	public List<PolhistValidationModel> selectListFromPOLHIST_VALIDATIONAndTOBRO(PolhistValidationModel model) {
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromPOLHIST_VALIDATION_TOBRO", model);
	}
}
