package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.NatrxAgtModel;

public interface NatrxAgtDAO {

	public void insertPaymentCommissionData(NatrxAgtModel model) throws DataAccessException;
	
	public void deletePaymentCommissionData(Long seqNumber) throws DataAccessException;
	
	public List<NatrxAgtModel> selectRetCommissionRecordsFromNATRX_AGT(NatrxAgtModel model);
	
}
