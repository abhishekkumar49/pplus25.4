package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.NatrxModel;

public interface NatrxDAO {
	
	public List<NatrxModel> selectPaymentRecordsfromNATRX( NatrxModel natrxModel);
	
	public List<NatrxModel> selectPaymentRecordsfromNATRXandNATR_AGT(NatrxModel natrxModel);
	
	public List<NatrxModel> selectQuickTrxRecordfromNATRX( NatrxModel natrxModel);
	
	public NatrxModel selectPaymentRecordByPrimeryKey(Long seqNum);

	public void insertPaymentData(NatrxModel model)throws DataAccessException;
	
	public Long selectMaxSequenceNumber()throws DataAccessException;
	
	public void updatePaymentData(NatrxModel selectedObj) throws DataAccessException;
	
	public void deletePaymentData(Long seqNumber)throws DataAccessException;

	public void batchInsertPaymentDataFromQuickTrx(final List<NatrxModel> rowList);
}
