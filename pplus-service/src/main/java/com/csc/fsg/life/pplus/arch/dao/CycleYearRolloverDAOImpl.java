package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CycleYearRollOverModel;

/* Modifications: ENH1301 */

public class CycleYearRolloverDAOImpl extends BaseSqlSessionSupport implements CycleYearRolloverDAO{
	
	public CycleYearRolloverDAOImpl(UserContext context) {
		super(context);
	}

	public List<CycleYearRollOverModel> selectListFromCycleRollOver(CycleYearRollOverModel model) throws DataAccessException {
		return getSqlSession().selectList("selectListFromCycleRollOver", model);
	}
	
	public void insertRollOverRecords(CycleYearRollOverModel model) throws DataAccessException {
		getSqlSession().insert("insertRollOverRecords", model);
	}
	
	public void deleteRollOverRecordByCycleQualifier(String cycleQualifier) throws DataAccessException {
		getSqlSession().delete("deleteRollOverRecordByCycleQualifier", cycleQualifier);
	}
}
