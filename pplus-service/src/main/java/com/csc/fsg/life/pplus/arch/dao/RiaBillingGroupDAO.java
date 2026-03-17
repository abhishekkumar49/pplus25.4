package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.RiaBillingGroupModel;
import com.csc.fsg.life.pplus.arch.bo.RiaBillingGroupPolicyModel;

/* Modifications: ENH1322 */

public interface RiaBillingGroupDAO {

	public List<RiaBillingGroupModel> selectListFromRiaBillingGroupByCompanyCodeAndACR(RiaBillingGroupModel model)
			throws DataAccessException;

	public Long selectMaxGroupNumFromRiaBillingGroupByCompanyCode(RiaBillingGroupModel model)
			throws DataAccessException;
	
	public void insertRiaBillingGroupRecord(RiaBillingGroupModel model) throws DataAccessException;
	
	public void updateRiaBillingGroupRecordByCompCodeGroupNum(RiaBillingGroupModel model) throws DataAccessException;
	
	public void deleteRiaBillingGroupRecordByCompCodeGroupNum(RiaBillingGroupModel model) throws DataAccessException;
}
