package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;


import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CycleABCExtractModel;

/* Modifications: ENH1301 */

public class CycleABCExtractDAOImpl extends BaseSqlSessionSupport implements CycleABCExtractDAO{
	
	public CycleABCExtractDAOImpl(UserContext context) {
		super(context);
	}

	public List<CycleABCExtractModel> selectListFromCycleABCExtract(CycleABCExtractModel model) throws DataAccessException {
		return getSqlSession().selectList("selectListFromCycleABCExtract", model);
	}
	
	public void insertAbcExtractRecord(CycleABCExtractModel model) throws DataAccessException {
		getSqlSession().insert("insertAbcExtractRecord", model);
	}
	
	public void deleteAbcRecordByCycleQualifier(String cycleQualifier) throws DataAccessException {
		getSqlSession().delete("deleteAbcRecordByCycleQualifier", cycleQualifier);
	}

}
