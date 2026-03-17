package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.ParticipantNumberModel;

/* Modifications: ENH1319 */

public interface ParticipantNumberDAO {
	
	public List<ParticipantNumberModel> selectParticipantRecords(ParticipantNumberModel participantNumberModel)
			throws DataAccessException;

	public void delete(ParticipantNumberModel participantNumberModel) throws DataAccessException;

	public void add(ParticipantNumberModel participantNumberModel) throws DataAccessException;

	public void update(ParticipantNumberModel participantNumberModel) throws DataAccessException;

}
