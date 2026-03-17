package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.OnlineMaintenanceHistoryModel;
import com.csc.fsg.life.pplus.arch.bo.RiaBillingGroupPolicyModel;

/* Modifications: ENH1322 */
public interface OnlineMaintenanceHistoryDao {
	
	public void insertOnlineMaintenanceHistoryRecord(OnlineMaintenanceHistoryModel model) throws DataAccessException;

	public void insertOnlineMaintenanceHistoryRecords(List<OnlineMaintenanceHistoryModel> list) throws DataAccessException;

	/*
	 * public void deleteFromOnlineMaintenancehistoryPolicyByCompCodeGroupNum(
	 * OnlineMaintenanceHistoryModel model) throws DataAccessException;
	 * 
	 * public void
	 * deleteRecordsFromOnlineMaintenanceHistoryPolicyByCompCodePolicyNum(List<
	 * OnlineMaintenanceHistoryModel> policyList) throws DataAccessException;
	 */
	public List<OnlineMaintenanceHistoryModel> selectPoliciesFromOnlineHistory(OnlineMaintenanceHistoryModel model) throws DataAccessException;
}
