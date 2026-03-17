package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.RiaBillingGroupModel;
import com.csc.fsg.life.pplus.arch.bo.RiaBillingGroupPolicyModel;

/* Modifications: ENH1322 */

public interface RiaBillingGroupPolicyDAO {

	public List<RiaBillingGroupPolicyModel> selectPolicyByCompanyCodeACR(RiaBillingGroupModel model)
			throws DataAccessException;

	public void insertRiaBillingGroupPolicyRecord(RiaBillingGroupPolicyModel model) throws DataAccessException;

	public void insertRiaBillingGroupPolicyRecords(List<RiaBillingGroupPolicyModel> policyList)
			throws DataAccessException;

	public void deleteFromRiaBillingGroupPolicyByCompCodeGroupNum(RiaBillingGroupPolicyModel model)
			throws DataAccessException;

	public void deleteFromRiaBillingGroupPolicyByCompCodeGroupNumPolicyNum(RiaBillingGroupPolicyModel model)
			throws DataAccessException;

	public void deleteRecordsFromRiaBillingGroupPolicyByCompCodeGroupNumPolicyNum(
			List<RiaBillingGroupPolicyModel> policyList) throws DataAccessException;

	public List<RiaBillingGroupPolicyModel> selectPolicyByCompanyCodeGroupNum(RiaBillingGroupPolicyModel model)
			throws DataAccessException;
	
	public List<RiaBillingGroupPolicyModel> selectAllPolicies()throws DataAccessException;
}
