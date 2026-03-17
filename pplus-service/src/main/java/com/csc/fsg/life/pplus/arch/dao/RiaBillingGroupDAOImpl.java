package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.RiaBillingGroupModel;

/* Modifications: ENH1322 */

public class RiaBillingGroupDAOImpl extends BaseSqlSessionSupport implements RiaBillingGroupDAO {

	/**
	 * Creates a new RiaBillingGroupDAOImpl for the specified user context.
	 * 
	 * @param context The user context.
	 **/
	public RiaBillingGroupDAOImpl(UserContext context) {
		super(context);
	}

	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model The object to fixup values in.
	 */
	private void fixupSelectColumns(RiaBillingGroupModel model) {
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());

		String agentPro = model.getAgentProfile();
		if (StringUtils.hasText(agentPro))
			model.setAgentProfile(agentPro.toUpperCase());

	}

	@Override
	public List<RiaBillingGroupModel> selectListFromRiaBillingGroupByCompanyCodeAndACR(RiaBillingGroupModel model)
			throws DataAccessException {
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromRiaBillingGroupByCompanyCodeAndACR", model);
	}

	@Override
	public Long selectMaxGroupNumFromRiaBillingGroupByCompanyCode(RiaBillingGroupModel model)
			throws DataAccessException {
		fixupSelectColumns(model);
		Long maxGroup =  getSqlSession().selectOne("selectMaxGroupNumFromRiaBillingGroupByCompanyCode", model);
		if (maxGroup == null)
			maxGroup = 0l;
		return maxGroup;
	}
	
	@Override
	public void insertRiaBillingGroupRecord(RiaBillingGroupModel model) throws DataAccessException {
		fixupSelectColumns(model);
		getSqlSession().insert("insertRIA_BILLING_GROUP", model);
	}

	@Override
	public void updateRiaBillingGroupRecordByCompCodeGroupNum(RiaBillingGroupModel model) throws DataAccessException {
		fixupSelectColumns(model);
		getSqlSession().update("updateRIA_BILLING_GROUP", model);
		
	}

	@Override
	public void deleteRiaBillingGroupRecordByCompCodeGroupNum(RiaBillingGroupModel model)
			throws DataAccessException {
		fixupSelectColumns(model);
		getSqlSession().delete("deleteRIA_BILLING_GROUP", model);
		
	}

}
