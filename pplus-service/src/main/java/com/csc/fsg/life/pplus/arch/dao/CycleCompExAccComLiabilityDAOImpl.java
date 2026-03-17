package com.csc.fsg.life.pplus.arch.dao;

/* Modifications: ENH1301 */

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CycleCompExAccComLiabilityModel;

public class CycleCompExAccComLiabilityDAOImpl extends BaseSqlSessionSupport implements CycleCompExAccComLiabilityDAO {

	public CycleCompExAccComLiabilityDAOImpl(UserContext context) {
		super(context);
	}

	@Override
	public List<CycleCompExAccComLiabilityModel> selectListFromCycleCompExAccLiability(
			CycleCompExAccComLiabilityModel model) throws DataAccessException {
		return getSqlSession().selectList("selectListFromCycleCompExAccLiability", model);
	}

	@Override
	public void insertCompExAccLiabilityRecord(CycleCompExAccComLiabilityModel model) throws DataAccessException {
		getSqlSession().insert("insertCompExAccLiabilityRecord", model);
	}

	@Override
	public void deleteCompExAccLiabilityRecordByCycleQualifier(String cycleQualifier) throws DataAccessException {
		getSqlSession().delete("deleteCompExAccLiabilityRecordByCycleQualifier", cycleQualifier);
	}

}
