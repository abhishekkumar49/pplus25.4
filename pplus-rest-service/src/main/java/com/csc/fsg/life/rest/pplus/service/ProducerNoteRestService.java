package com.csc.fsg.life.rest.pplus.service;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.NoteInput;
import com.csc.fsg.life.rest.pplus.response.ProducerNoteResponse;

/* Modifications: ENH1332 */

public interface ProducerNoteRestService {

	public ProducerNoteResponse getProducerNotes(RestServiceParam restParam, String companyCode, String producerId)
			throws BusinessException;

	public boolean addNote(RestServiceParam restParam, NoteInput noteInput, String companyCode, String agentId)
			throws BusinessException;

	public boolean updateNote(RestServiceParam restParam, NoteInput noteInput, String companyCode, String agentId)
			throws BusinessException;

	public boolean deleteNote(RestServiceParam restParam, String companyCode, String producerId, String noteTypes)
			throws BusinessException;
}
