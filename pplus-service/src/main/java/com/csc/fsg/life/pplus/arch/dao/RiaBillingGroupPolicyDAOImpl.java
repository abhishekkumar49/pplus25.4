package com.csc.fsg.life.pplus.arch.dao;

import java.util.Iterator;
import java.util.List;

import org.apache.ibatis.session.ExecutorType;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.biz.dao.DuplicateMessageKeyException;
import com.csc.fsg.life.biz.dao.SqlSessionTemplateDelegate;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.CycleYearRollOverModel;
import com.csc.fsg.life.pplus.arch.bo.Prhis1Model;
import com.csc.fsg.life.pplus.arch.bo.RiaBillingGroupModel;
import com.csc.fsg.life.pplus.arch.bo.RiaBillingGroupPolicyModel;

/* Modifications: ENH1322 */

public class RiaBillingGroupPolicyDAOImpl extends BaseSqlSessionSupport implements RiaBillingGroupPolicyDAO {

	/**
	 * Creates a new RiaBillingGroupPolicyDAOImpl for the specified user context.
	 * 
	 * @param context The user context.
	 **/
	public RiaBillingGroupPolicyDAOImpl(UserContext context) {
		super(context);
	}
	
	/**
	 * Build an RiaBillingGroupPolicyDAOImpl class from a UserContext and
	 * ExecutorType.
	 * 
	 * @param context      The User Context
	 * @param executorType Type of Executor Simple or Batch
	 */
	public RiaBillingGroupPolicyDAOImpl(UserContext context, ExecutorType executorType) {
		super(context, executorType);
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

	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model The object to fixup values in.
	 */
	private void fixupSelectColumns(RiaBillingGroupPolicyModel model) {
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String policyNumber = model.getPolicyNumber();
		if (StringUtils.hasText(policyNumber))
			model.setPolicyNumber(DAOUtils.getJustifiedString(policyNumber.trim(), 15).toUpperCase());

	}

	@Override
	public List<RiaBillingGroupPolicyModel> selectPolicyByCompanyCodeACR(RiaBillingGroupModel model)
			throws DataAccessException {
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectPolicyFromPCR_POLHIER_RIA_BILLING_GROUP_POLICY_ByCompanyCodeACR", model);
	}
	
	@Override
	public void insertRiaBillingGroupPolicyRecord(RiaBillingGroupPolicyModel model) throws DataAccessException {
		fixupSelectColumns(model);
		getSqlSession().insert("insertRIA_BILLING_GROUP_POLICY", model);
	}
	
	/**
     *  Batch insert of records into RIA_BILLING_GROUP_POLICY utilizing the given list of models.
     */
	public void insertRiaBillingGroupPolicyRecords(List<RiaBillingGroupPolicyModel> policyList)
			throws DataAccessException {
		try {
			batchInsertRiaBillingGroupPolicyRecords(policyList);
		} catch (DataIntegrityViolationException e) {
			// Duplicate key condition detected in DB2/UDB
			throw new DuplicateMessageKeyException(e.getMessage(), e);
		}
	}

	private void batchInsertRiaBillingGroupPolicyRecords(List<RiaBillingGroupPolicyModel> policyList) {
		SqlSessionTemplateDelegate sqlSessionTemplateDelegate = getSqlSessionTemplateDelegate();
		Iterator<RiaBillingGroupPolicyModel> itr = policyList.iterator();

		try {
			sqlSessionTemplateDelegate.beginBatch();
			while (itr.hasNext()) {
				RiaBillingGroupPolicyModel model = itr.next();
				fixupSelectColumns(model);
				sqlSessionTemplateDelegate.insert("insertRIA_BILLING_GROUP_POLICY", model);
			}
		} finally {
			sqlSessionTemplateDelegate.endBatch();
		}
	}
    
    @Override
	public void deleteFromRiaBillingGroupPolicyByCompCodeGroupNum(RiaBillingGroupPolicyModel model) throws DataAccessException {
		fixupSelectColumns(model);
		getSqlSession().delete("deleteRIA_BILLING_GROUP_POLICY", model);
	}
    
    @Override
	public void deleteFromRiaBillingGroupPolicyByCompCodeGroupNumPolicyNum(RiaBillingGroupPolicyModel model) throws DataAccessException {
		fixupSelectColumns(model);
		getSqlSession().delete("deleteRIA_BILLING_GROUP_POLICY_ByCompCodeGroupNumPolicyNum", model);
	}
    
    /**
     *  Batch delete of records from RIA_BILLING_GROUP_POLICY utilizing the given list of models.
     */
	public void deleteRecordsFromRiaBillingGroupPolicyByCompCodeGroupNumPolicyNum(List<RiaBillingGroupPolicyModel> policyList)
			throws DataAccessException {
		try {
			batchDeleteRiaBillingGroupPolicyRecords(policyList);
		} catch (DataIntegrityViolationException e) {
			// Duplicate key condition detected in DB2/UDB
			throw new DuplicateMessageKeyException(e.getMessage(), e);
		}
	}

	private void batchDeleteRiaBillingGroupPolicyRecords(List<RiaBillingGroupPolicyModel> policyList) {
		SqlSessionTemplateDelegate sqlSessionTemplateDelegate = getSqlSessionTemplateDelegate();
		Iterator<RiaBillingGroupPolicyModel> itr = policyList.iterator();

		try {
			sqlSessionTemplateDelegate.beginBatch();
			while (itr.hasNext()) {
				RiaBillingGroupPolicyModel model = itr.next();
				fixupSelectColumns(model);
				sqlSessionTemplateDelegate.delete("deleteRIA_BILLING_GROUP_POLICY_ByCompCodeGroupNumPolicyNum", model);
			}
		} finally {
			sqlSessionTemplateDelegate.endBatch();
		}
	}

	@Override
	public List<RiaBillingGroupPolicyModel> selectPolicyByCompanyCodeGroupNum(RiaBillingGroupPolicyModel model)
			throws DataAccessException {
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromRIA_BILLING_GROUP_POLICY_ByCompanyCodeAndGroupNum", model);

	}

	@Override
	public List<RiaBillingGroupPolicyModel> selectAllPolicies() throws DataAccessException {
		return getSqlSession().selectList("selectListFromRIA_BILLING_GROUP_POLICY");
	}
}
