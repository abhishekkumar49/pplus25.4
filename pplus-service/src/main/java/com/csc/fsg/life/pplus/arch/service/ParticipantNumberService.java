package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.ParticipantNumberModel;

/*Modifications: ENH1319 */

@ServiceMetaData(functionalId = "rules.maintenance.participantNumberService")
public interface ParticipantNumberService extends Service {

	@ServiceMetaData(serviceEventType = ServiceEventType.INQUIRY)
	public List<ParticipantNumberModel> getParticipantNumberList(UserContext context, ParticipantNumberModel ParticipantNumberModel)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.DELETE)
	public void deleteParticipantNumber(UserContext context, ParticipantNumberModel ParticipantNumberModel)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.ADD)
	public void addParticipantNumber(UserContext context, ParticipantNumberModel ParticipantNumberModel)
			throws BusinessException, DataAccessException;

	@ServiceMetaData(serviceEventType = ServiceEventType.UPDATE)
	public void updateParticipantNumber(UserContext context, ParticipantNumberModel ParticipantNumberModel)
			throws BusinessException, DataAccessException;

}
