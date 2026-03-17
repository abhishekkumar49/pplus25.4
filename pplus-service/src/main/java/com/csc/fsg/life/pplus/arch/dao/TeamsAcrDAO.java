package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.TeamsAcrModel;

/* Modifications: ENH0789 */

public interface TeamsAcrDAO {

	public void insertTeamsAcrData(TeamsAcrModel model)throws DataAccessException;
	
	public List<TeamsAcrModel> selectListFromTeams_Acr(TeamsAcrModel model);
	
	public void updateTeamsAcrData(TeamsAcrModel model) throws DataAccessException;
	
	public void deleteTeamsAcrData(TeamsAcrModel model) throws DataAccessException;
	
	public List<TeamsAcrModel> selectListFromTeamsAcrByHighestEffDate(TeamsAcrModel model) throws DataAccessException ;
	
	public void updateTeamsAcrByEffectiveDate(TeamsAcrModel model) throws DataAccessException ;
}
