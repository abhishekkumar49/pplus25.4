package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.EatrxModel;

public interface EatrxDAO {

	public List<EatrxModel> selectPolicyAddRecordsFromEATRX(EatrxModel model);
	
	public List<EatrxModel> selectPolicyAddRecordsFromEATRXandEATRX_AGT(EatrxModel model);
	
	public EatrxModel selectPolicyAddRecordByPrimaryKey(Long seqNumber)throws DataAccessException;
	
	public void insertPolicyAddData(EatrxModel model)throws DataAccessException;
	
	public void updatePolicyAddData(EatrxModel selectedObj) throws DataAccessException;
	
	public void deletePolicyAddData(Long seqNumber)throws DataAccessException;
	
	public Long selectMaxSequenceNumber()throws DataAccessException;

	
}
