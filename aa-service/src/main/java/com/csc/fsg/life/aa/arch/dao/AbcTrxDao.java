package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.AbcTrxModel;

public interface AbcTrxDao {

	public List<AbcTrxModel> selectAbcRecordsFromABCTRX(AbcTrxModel model) throws DataAccessException;

	public AbcTrxModel selectAbcRecordByPrimaryKey(Long seqNum) throws DataAccessException;

	public void insertAssetBasedCommissionData(AbcTrxModel model) throws DataAccessException;

	public Long selectMaxSequenceNumber() throws DataAccessException;

	public void updateAssetBasedCommissionData(AbcTrxModel selectedObj) throws DataAccessException;

	public void deleteAssetBasedCommissionData(Long seqNumber) throws DataAccessException;
}
