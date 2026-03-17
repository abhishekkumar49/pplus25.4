package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.CyclePendPayPurgeModel;

/* Modifications: ENH1301 */

public interface CyclePendPayPurgeDAO {

	public List<CyclePendPayPurgeModel> selectListFromCyclePendPayPurge(CyclePendPayPurgeModel model)
			throws DataAccessException;

	public void insertPendPayPurgeRecord(CyclePendPayPurgeModel model) throws DataAccessException;

	public void deletePendPayPurgeRecordByCycleQualifier(String cycleQualifier) throws DataAccessException;

}
