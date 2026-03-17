package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.ParticipantNumberModel;

/* Modifications: ENH1319 */

public class ParticipantNumberDAOImpl extends BaseSqlSessionSupport implements ParticipantNumberDAO {

	public ParticipantNumberDAOImpl(UserContext context) {
		super(context);
	}

	public List<ParticipantNumberModel> selectParticipantRecords(ParticipantNumberModel participantNumberModel)
			throws DataAccessException {
		return getSqlSession().selectList("selectPaticipantNumbers", participantNumberModel);
	}

	public void delete(ParticipantNumberModel participantNumberModel) throws DataAccessException {
		getSqlSession().delete("deletePaticipantNumberData", participantNumberModel);
	}

	public void add(ParticipantNumberModel participantNumberModel) throws DataAccessException {
		getSqlSession().insert("insertPaticipantNumberData", participantNumberModel);
	}

	public void update(ParticipantNumberModel participantNumberModel) throws DataAccessException {
		getSqlSession().update("updatePaticipantNumberData", participantNumberModel);
	}
}
