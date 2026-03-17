package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TeamsModel;

/* Modifications: ENH0789 */

public class TeamsDAOImpl extends BaseSqlSessionSupport implements TeamsDAO {

	public TeamsDAOImpl(UserContext context) {
		super(context);
	}

	public List<TeamsModel> selectListFromTeams(TeamsModel model) {
		return getSqlSession().selectList("selectTeamsRecords", model);
	}
	
	public void insertTEAMS(TeamsModel model) throws DataAccessException {
		getSqlSession().insert("insertTEAMS", model);
	}

	public void updateTEAMS(TeamsModel model) throws DataAccessException {
		getSqlSession().update("updateTEAMS", model);
	}

	public void deleteTEAMS(TeamsModel model) throws DataAccessException {
		getSqlSession().delete("deleteTEAMS", model);
	}
}
