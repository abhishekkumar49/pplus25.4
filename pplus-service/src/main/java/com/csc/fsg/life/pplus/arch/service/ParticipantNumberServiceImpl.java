package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.ParticipantNumberModel;
import com.csc.fsg.life.pplus.arch.dao.ParticipantNumberDAO;
import com.csc.fsg.life.pplus.arch.dao.ParticipantNumberDAOImpl;

/* Modifications: ENH1319 */

@Service("participantNumberService")
public class ParticipantNumberServiceImpl extends BusinessService implements ParticipantNumberService {
	
	private ParticipantNumberDAO getParticipantNumberDAO(UserContext context) {
		return (new ParticipantNumberDAOImpl(context));
	}

	@Override
	public List<ParticipantNumberModel> getParticipantNumberList(UserContext context,
			ParticipantNumberModel participantNumberModel) throws DataAccessException {

		return getParticipantNumberDAO(context).selectParticipantRecords(participantNumberModel);

	}

	@Override
	public void deleteParticipantNumber(UserContext context, ParticipantNumberModel participantNumberModel)
			throws DataAccessException {
		getParticipantNumberDAO(context).delete(participantNumberModel);
	}
	
	@Override
	public void addParticipantNumber(UserContext context, ParticipantNumberModel participantNumberModel)
			throws BusinessException, DataAccessException {
		getParticipantNumberDAO(context).add(participantNumberModel);

	}
	
	@Override
	public void updateParticipantNumber(UserContext context, ParticipantNumberModel participantNumberModel)
			throws BusinessException, DataAccessException {
		getParticipantNumberDAO(context).update(participantNumberModel);

	}
}
