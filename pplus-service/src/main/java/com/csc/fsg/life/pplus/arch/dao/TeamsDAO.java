package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.TeamsModel;

/* Modifications: ENH0789 */

public interface TeamsDAO {

	public List<TeamsModel> selectListFromTeams(TeamsModel model);

	public void insertTEAMS(TeamsModel model) throws DataAccessException;

	public void updateTEAMS(TeamsModel model) throws DataAccessException;

	public void deleteTEAMS(TeamsModel model) throws DataAccessException;
}
