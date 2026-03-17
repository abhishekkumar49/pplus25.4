package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CycleParmModel;

/* Modifications: ENH1301 */

public class CycleParmDAOImpl extends BaseSqlSessionSupport implements CycleParmDAO {

	public CycleParmDAOImpl(UserContext context) {
		super(context);
	}

	public List<CycleParmModel> selectListFromCycleParm(CycleParmModel model) throws DataAccessException {
		return getSqlSession().selectList("selectListFromCycleParm", model);
	}

	public void insert(CycleParmModel model) {
		getSqlSession().insert("insert", model);
	}
	
	public void updateActiveInd(CycleParmModel model) throws DataAccessException
	{
		getSqlSession().update("updateActiveInd", model);
	}
	
	public void update(CycleParmModel model) throws DataAccessException
	{
		getSqlSession().update("update", model);
	}
	
	@Override
	public void delete(String cycleQualifier) throws DataAccessException {
		getSqlSession().delete("delete", cycleQualifier);
	}
}
