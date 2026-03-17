package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CycleZeroCommDeleteModel;

/* Modifications: ENH1301 */

public class CycleZeroCommDeleteDAOImpl extends BaseSqlSessionSupport implements CycleZeroCommDeleteDAO {

	public CycleZeroCommDeleteDAOImpl(UserContext context) {
		super(context);
	}

	public void insertZeroCommRecord(CycleZeroCommDeleteModel model) throws DataAccessException {
		getSqlSession().insert("insertZeroCommDeleteRecord", model);
	}
	
	public void deleteZeroCommRecordByCycleQualifier(String cycleQualifier) throws DataAccessException {
		getSqlSession().delete("deleteZeroCommDeleteRecordByCycleQualifier", cycleQualifier);
	}

	public List<CycleZeroCommDeleteModel> selectZeroCommRecord(String model)
			throws DataAccessException {
		return getSqlSession().selectList("selectListFromCycleZeroComm", model);
	}
}
