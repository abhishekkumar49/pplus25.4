package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.CycleZeroCommDeleteModel;

/* Modifications: ENH1301 */

public interface CycleZeroCommDeleteDAO {
	
	public List<CycleZeroCommDeleteModel> selectZeroCommRecord(String model)throws DataAccessException;
	
	public void insertZeroCommRecord(CycleZeroCommDeleteModel model)throws DataAccessException;
	 
	public void deleteZeroCommRecordByCycleQualifier(String cycleQualifier) throws DataAccessException;

}
