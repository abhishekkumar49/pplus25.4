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
import com.csc.fsg.life.pplus.arch.bo.OnlineMaintenanceHistoryModel;
import com.csc.fsg.life.pplus.arch.bo.RiaBillingGroupPolicyModel;

/*Modifications: ENH-1322*/
public class OnlineMaintenanceHistoryDaoImpl extends BaseSqlSessionSupport implements OnlineMaintenanceHistoryDao{

	public OnlineMaintenanceHistoryDaoImpl(UserContext context) {
		super(context);
	}

	/**
	 * Build an OnlineMaintenanceHistoryDaoImpl class from a UserContext and
	 * ExecutorType.
	 * 
	 * @param context      The User Context
	 * @param executorType Type of Executor Simple or Batch
	 */
	public OnlineMaintenanceHistoryDaoImpl(UserContext context, ExecutorType executorType) {
		super(context, executorType);
	}
	
	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model The object to fixup values in.
	 */
	private void fixupSelectColumns(OnlineMaintenanceHistoryModel model) {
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
	public void insertOnlineMaintenanceHistoryRecord(OnlineMaintenanceHistoryModel model) throws DataAccessException {
		fixupSelectColumns(model);
		getSqlSession().insert("insertONLINE_MAINTENANCE_HISTORY", model);
	}
	
	/**
     *  Batch insert of records into ONLINE_MAINTENANCE_HISTORY utilizing the given list of models.
     */
	public void insertOnlineMaintenanceHistoryRecords(List<OnlineMaintenanceHistoryModel> policyList)
			throws DataAccessException {
		try {
			batchInsertOnlineHistoryRecords(policyList);
		} catch (DataIntegrityViolationException e) {
			// Duplicate key condition detected in DB2/UDB
			throw new DuplicateMessageKeyException(e.getMessage(), e);
		}
	}

	private void batchInsertOnlineHistoryRecords(List<OnlineMaintenanceHistoryModel> policyList) {
		SqlSessionTemplateDelegate sqlSessionTemplateDelegate = getSqlSessionTemplateDelegate();
		Iterator<OnlineMaintenanceHistoryModel> itr = policyList.iterator();

		try {
			sqlSessionTemplateDelegate.beginBatch();
			while (itr.hasNext()) {
				OnlineMaintenanceHistoryModel model = itr.next();
				fixupSelectColumns(model);
				sqlSessionTemplateDelegate.insert("insertONLINE_MAINTENANCE_HISTORY", model);
			}
		} finally {
			sqlSessionTemplateDelegate.endBatch();
		}
	}
	
	/*
	 * @Override public void
	 * deleteFromOnlineMaintenancehistoryPolicyByCompCodeGroupNum(
	 * OnlineMaintenanceHistoryModel model) throws DataAccessException {
	 * fixupSelectColumns(model);
	 * getSqlSession().delete("deleteONLINE_MAINTENANCE_HISTORY", model); }
	 */
	 
	
	 /**
     *  Batch delete of records from ONLINE_MAINTENANCE_HISTORY utilizing the given list of models.
     */
		/*
		 * public void
		 * deleteRecordsFromOnlineMaintenanceHistoryPolicyByCompCodePolicyNum(List<
		 * OnlineMaintenanceHistoryModel> policyList) throws DataAccessException { try {
		 * batchDeleteOnlineMaintenanceHistoryPolicyRecords(policyList); } catch
		 * (DataIntegrityViolationException e) { // Duplicate key condition detected in
		 * DB2/UDB throw new DuplicateMessageKeyException(e.getMessage(), e); } }
		 */
		/*
		 * private void batchDeleteOnlineMaintenanceHistoryPolicyRecords(List<
		 * OnlineMaintenanceHistoryModel> policyList) { SqlSessionTemplateDelegate
		 * sqlSessionTemplateDelegate = getSqlSessionTemplateDelegate();
		 * Iterator<OnlineMaintenanceHistoryModel> itr = policyList.iterator();
		 * 
		 * try { sqlSessionTemplateDelegate.beginBatch(); while (itr.hasNext()) {
		 * OnlineMaintenanceHistoryModel model = itr.next(); fixupSelectColumns(model);
		 * sqlSessionTemplateDelegate.delete(
		 * "deleteONLINE_MAINTENANCE_HISTORY_ByCompCodePolicyNum", model); } } finally {
		 * sqlSessionTemplateDelegate.endBatch(); } }
		 */

	@Override
	public List<OnlineMaintenanceHistoryModel> selectPoliciesFromOnlineHistory(OnlineMaintenanceHistoryModel model)
			throws DataAccessException {
		fixupSelectColumns(model);
		return getSqlSession().selectList("selectListFromONLINE_MAINTENANCE_HISTORY_byBillingFrequency", model);
	}


	
}
