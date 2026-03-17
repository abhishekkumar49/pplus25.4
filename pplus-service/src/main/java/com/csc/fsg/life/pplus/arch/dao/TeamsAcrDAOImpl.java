package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TeamsAcrModel;

/* Modifications: ENH0789 */

public class TeamsAcrDAOImpl extends BaseSqlSessionSupport implements TeamsAcrDAO {

	public TeamsAcrDAOImpl(UserContext context) {
		super(context);
	}

	public void insertTeamsAcrData(TeamsAcrModel model) throws DataAccessException {
		getSqlSession().insert("insertTeamsAcr", model);
	}

	public List<TeamsAcrModel> selectListFromTeams_Acr(TeamsAcrModel model) throws DataAccessException {
		return getSqlSession().selectList("selectListFromTeams_Acr", model);
	}
	
	public void updateTeamsAcrData(TeamsAcrModel model) throws DataAccessException {
		getSqlSession().update("updateTEAMS_ACR", model);
	}
	
	public void deleteTeamsAcrData(TeamsAcrModel model) throws DataAccessException {
        getSqlSession().delete("deleteTEAMS_ACR", model);
    }

	public List<TeamsAcrModel> selectListFromTeamsAcrByHighestEffDate(TeamsAcrModel model)
			throws DataAccessException {
		return getSqlSession().selectList("selectListFromTEAMS_ACRByHighestEffDate", model);
	}

	public void updateTeamsAcrByEffectiveDate(TeamsAcrModel model) throws DataAccessException {
		getSqlSession().update("updateTEAMS_ACRByEffectiveDate", model);
	}
}
