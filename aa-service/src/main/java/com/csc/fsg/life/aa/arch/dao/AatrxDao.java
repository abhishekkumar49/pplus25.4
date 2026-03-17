package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.AatrxModel;

public interface AatrxDao {

	public List<AatrxModel> selectAdvanceRecordsFromAATRX(AatrxModel model);

	public AatrxModel selectAdvanceRecordByPrimaryKey(Long seqNumber) throws DataAccessException;
	
	public void insertAdvanceData(AatrxModel model) throws DataAccessException;
	
	public void updateAdvanceData(AatrxModel selectedObj) throws DataAccessException;

	public void deleteAdvanceData(Long seqNumber) throws DataAccessException;

	public Long selectMaxSequenceNumber() throws DataAccessException;
	
	public void batchInsertAdvanceDataFromQuickTrx(final List<AatrxModel> rowList) throws DataAccessException;
}
