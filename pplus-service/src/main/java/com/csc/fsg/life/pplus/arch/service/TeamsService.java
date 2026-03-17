package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.TeamsAcrModel;
import com.csc.fsg.life.pplus.arch.bo.TeamsModel;

/* Modifications: ENH0789 */

@ServiceMetaData(functionalId = "organization.maintenance.teamsService")
public interface TeamsService extends Service {

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<TeamsModel> getTeamsData(UserContext context,
			TeamsModel requestModel) throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateTEAMS(TeamsModel model, UserContext context) throws BusinessException,DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void insertTEAMS(TeamsModel model, UserContext context) throws BusinessException,DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteTEAMS(TeamsModel model, UserContext context) throws BusinessException,DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public AprModel inquireProducerNameFromAPR(AprModel requestModel,UserContext context)throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<AcrModel> selectListFromACR(AcrModel acrModel, UserContext userContext)throws BusinessException, DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void insertTeamsAcr(UserContext context,TeamsAcrModel model) throws DataAccessException ;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<TeamsAcrModel> selectListFromTeams_Acr(TeamsAcrModel model, UserContext userContext)throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateTeamsAcr(UserContext context, TeamsAcrModel model) throws DataAccessException;
	
	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteTeamsAcrData(UserContext context, TeamsAcrModel model) throws DataAccessException, BusinessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<TeamsAcrModel> selectListFromTeamsAcrByHighestEffDate(TeamsAcrModel model, UserContext userContext)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateTeamsAcrByEffectiveDate(UserContext context, TeamsAcrModel model) throws DataAccessException;

}
