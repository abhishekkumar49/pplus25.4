package com.csc.fsg.life.pplus.arch.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.TeamsAcrModel;
import com.csc.fsg.life.pplus.arch.bo.TeamsModel;
import com.csc.fsg.life.pplus.arch.dao.AcrDAO;
import com.csc.fsg.life.pplus.arch.dao.AcrDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.AprDAO;
import com.csc.fsg.life.pplus.arch.dao.AprDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TeamsAcrDAO;
import com.csc.fsg.life.pplus.arch.dao.TeamsAcrDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TeamsDAO;
import com.csc.fsg.life.pplus.arch.dao.TeamsDAOImpl;

/* Modifications: ENH0789 */

@Service("teamsService")
public class TeamsServiceImpl extends BusinessService implements TeamsService {
	
	@Override
	public List<TeamsModel> getTeamsData(UserContext context,
			TeamsModel requestModel) throws BusinessException, DataAccessException {
		TeamsDAO dao = new TeamsDAOImpl(context);
		return dao.selectListFromTeams(requestModel);
	}
	
	@Override
	public void updateTEAMS(TeamsModel model, UserContext context) throws BusinessException,DataAccessException {
		TeamsDAO dao = new TeamsDAOImpl(context);
		dao.updateTEAMS(model);
	}
	
	@Override
	public void insertTEAMS(TeamsModel model, UserContext context) throws BusinessException,DataAccessException {
		TeamsDAO dao = new TeamsDAOImpl(context);
		dao.insertTEAMS(model);
	}
	
	@Override
	public void deleteTEAMS(TeamsModel model, UserContext context) throws BusinessException,DataAccessException {
		TeamsDAO dao = new TeamsDAOImpl(context);
		dao.deleteTEAMS(model);
	}
	
	@Override
	public AprModel inquireProducerNameFromAPR(AprModel requestModel,UserContext context) throws BusinessException, DataAccessException {
		AprDAO dao = new AprDAOImpl(context);
		return dao.selectAgentNameFromAPR(requestModel);
	}
	
	@Override
	public List<AcrModel> selectListFromACR(AcrModel acrModel, UserContext userContext)
			throws BusinessException, DataAccessException {
		List<AcrModel> result = null;
		AcrDAO acrDao = new AcrDAOImpl(userContext);
		result  = acrDao.selectListFromACR(acrModel);
		if (result == null)
			result = new ArrayList<AcrModel>();
		return result;
	}
	
	@Override
	public void insertTeamsAcr(UserContext context, TeamsAcrModel model) throws DataAccessException {
		TeamsAcrDAO dao = new TeamsAcrDAOImpl(context);
		dao.insertTeamsAcrData(model);
	}
	
	@Override
	public List<TeamsAcrModel> selectListFromTeams_Acr(TeamsAcrModel model, UserContext userContext)
			throws BusinessException, DataAccessException {
		List<TeamsAcrModel> result = null;
		TeamsAcrDAO teamsAcrDao = new TeamsAcrDAOImpl(userContext);
		result  = teamsAcrDao.selectListFromTeams_Acr(model);
		if (result == null)
			result = new ArrayList<TeamsAcrModel>();
		return result;
	}
	
	@Override
	public void updateTeamsAcr(UserContext context, TeamsAcrModel model) throws DataAccessException {
		TeamsAcrDAO dao = new TeamsAcrDAOImpl(context);
		dao.updateTeamsAcrData(model);
	}
	@Override
    public void deleteTeamsAcrData(UserContext context, TeamsAcrModel model)
            throws DataAccessException, BusinessException {
        TeamsAcrDAO teamsAcrDao = new TeamsAcrDAOImpl(context);
        teamsAcrDao.deleteTeamsAcrData(model);
    }
	
	@Override
	public List<TeamsAcrModel> selectListFromTeamsAcrByHighestEffDate(TeamsAcrModel model, UserContext userContext)
			throws BusinessException, DataAccessException {
		List<TeamsAcrModel> result = null;
		TeamsAcrDAO teamsAcrDao = new TeamsAcrDAOImpl(userContext);
		result  = teamsAcrDao.selectListFromTeamsAcrByHighestEffDate(model);
		if (result == null)
			result = new ArrayList<TeamsAcrModel>();
		return result;
	}
	
	@Override
	public void updateTeamsAcrByEffectiveDate(UserContext context, TeamsAcrModel model)
			throws DataAccessException {
		TeamsAcrDAO dao = new TeamsAcrDAOImpl(context);
		dao.updateTeamsAcrByEffectiveDate(model);
	}
}
