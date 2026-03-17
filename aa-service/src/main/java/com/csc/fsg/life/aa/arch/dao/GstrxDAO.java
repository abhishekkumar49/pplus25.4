package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.GstrxModel;

public interface GstrxDAO {

	public List<GstrxModel> selectCoverageAddRecordsFromGSTRX(GstrxModel model);
	
	public List<GstrxModel> selectCoverageAddRecordsFromGSTRXandGSTRX_AGT(GstrxModel model);
	
	public GstrxModel selectCoverageAddRecordByPrimaryKey(Long seqNumber)throws DataAccessException;
	
	public void deleteCoverageAddData(Long seqNumber)throws DataAccessException;
	
	public void insertCoverageAddData(GstrxModel model)throws DataAccessException;
	
	public Long selectMaxSequenceNumber()throws DataAccessException;
	
	public void updateCoverageAddData(GstrxModel selectedObj) throws DataAccessException;
}
