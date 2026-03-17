package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.BetrxModel;

public interface BetrxDAO {

	public List<BetrxModel> selectPolicyDeleteRecordsFromBETRX(BetrxModel model);

	public void insertPolicyDeleteData(BetrxModel model) throws DataAccessException;

	public void updatePolicyDeleteData(BetrxModel selectedObj) throws DataAccessException;

	void deletePolicyDeleteData(Long seqNumber) throws DataAccessException;

	BetrxModel selectPolicyDeleteRecordByPrimaryKey(Long seqNumber) throws DataAccessException;

	Long selectMaxSequenceNumber() throws DataAccessException;
}
