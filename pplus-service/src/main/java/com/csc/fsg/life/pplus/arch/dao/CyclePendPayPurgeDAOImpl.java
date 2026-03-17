package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CyclePendPayPurgeModel;

/* Modifications: ENH1301 */

public class CyclePendPayPurgeDAOImpl extends BaseSqlSessionSupport implements CyclePendPayPurgeDAO {

	public CyclePendPayPurgeDAOImpl(UserContext context) {
		super(context);
	}

	public List<CyclePendPayPurgeModel> selectListFromCyclePendPayPurge(CyclePendPayPurgeModel model)
			throws DataAccessException {
		return getSqlSession().selectList("selectListFromCyclePendPayPurge", model);
	}

	public void insertPendPayPurgeRecord(CyclePendPayPurgeModel model) throws DataAccessException {
		getSqlSession().insert("insertPendPayPurgeRecord", model);
	}

	public void deletePendPayPurgeRecordByCycleQualifier(String cycleQualifier) throws DataAccessException {
		getSqlSession().delete("deletePendPayPurgeRecordByCycleQualifier", cycleQualifier);
	}

}
