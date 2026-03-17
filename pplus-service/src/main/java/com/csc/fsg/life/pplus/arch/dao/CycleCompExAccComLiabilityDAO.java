package com.csc.fsg.life.pplus.arch.dao;

/* Modifications: ENH1301 */

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.CycleCompExAccComLiabilityModel;

public interface CycleCompExAccComLiabilityDAO {

	public List<CycleCompExAccComLiabilityModel> selectListFromCycleCompExAccLiability(
			CycleCompExAccComLiabilityModel model) throws DataAccessException;

	public void insertCompExAccLiabilityRecord(CycleCompExAccComLiabilityModel model) throws DataAccessException;

	public void deleteCompExAccLiabilityRecordByCycleQualifier(String cycleQualifier) throws DataAccessException;

}
