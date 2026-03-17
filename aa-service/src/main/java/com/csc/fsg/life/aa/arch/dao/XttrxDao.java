package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.XttrxModel;

public interface XttrxDao {

	public XttrxModel selectPolicyTerminationRecordByPrimaryKey(Long seqNumber) throws DataAccessException;

	public Long selectMaxSequenceNumber() throws DataAccessException;

	public List<XttrxModel> selectPolicyDeleteRecordsFromXTTRX(XttrxModel model);

	public void insertPolicyTerminationData(XttrxModel model) throws DataAccessException;

	public void updatePolicyTerminationData(XttrxModel selectedObj) throws DataAccessException;

	public void deletePolicyTerminationData(Long seqNumber) throws DataAccessException;

}
