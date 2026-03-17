package com.csc.fsg.life.aa.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.GstrxAgtModel;

public interface GstrxAgtDAO {

	public List<GstrxAgtModel> selectCoverageAddRecordsFromGSTRX_AGT(GstrxAgtModel model);
	
	public void insertCoverageAddAgentData(GstrxAgtModel model) throws DataAccessException;
	
	public void deleteCoverageAddAgentData(Long seqNum) throws DataAccessException;
}
