package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.EatrxAgtModel;

public interface EatrxAgtDAO {
	
	public List<EatrxAgtModel> selectPolicyAddRecordsFromEATRX_AGT(EatrxAgtModel model);
	
	public void insertPolicyAddAgentData(EatrxAgtModel model) throws DataAccessException;
	
	public void deletePolicyAddAgentData(Long seqNumber) throws DataAccessException;
}
