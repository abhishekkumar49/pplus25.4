package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.XatrxModel;

public interface XatrxDao {

	public List<XatrxModel> selectCostOfInsuranceRecordsFromXATRX(XatrxModel model)throws DataAccessException;

	public XatrxModel selectCostOfInsuranceRecordByPrimaryKey(Long seqNum) throws DataAccessException;
	
	public void insertCostOfInsuranceData(XatrxModel model) throws DataAccessException;

	public Long selectMaxSequenceNumber() throws DataAccessException;

	public void updateCostOfInsuranceData(XatrxModel selectedObj) throws DataAccessException;

	public void deleteCostOfInsuranceData(Long seqNumber) throws DataAccessException;
}
