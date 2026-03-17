package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.CycleYearRollOverModel;

/* Modifications: ENH1301 */

public interface CycleYearRolloverDAO {
	
	public List <CycleYearRollOverModel> selectListFromCycleRollOver(CycleYearRollOverModel model)
			throws DataAccessException;

	public void insertRollOverRecords(CycleYearRollOverModel model)throws DataAccessException;
	 
	public void deleteRollOverRecordByCycleQualifier(String cycleQualifier) throws DataAccessException;
}
