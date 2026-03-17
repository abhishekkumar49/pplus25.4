package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.CycleABCExtractModel;

/* Modifications: ENH1301 */

public interface CycleABCExtractDAO {

	public List <CycleABCExtractModel> selectListFromCycleABCExtract(CycleABCExtractModel model)
			throws DataAccessException;

	public void insertAbcExtractRecord(CycleABCExtractModel model)throws DataAccessException;
	 
	public void deleteAbcRecordByCycleQualifier(String cycleQualifier) throws DataAccessException;
}
