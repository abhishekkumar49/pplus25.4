package com.csc.fsg.life.rest.pplus.service;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.OfficeNotepadService;
import com.csc.fsg.life.pplus.arch.service.ProducerNotepadService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.Notepad;
import com.csc.fsg.life.pplus.producer.bo.NotepadMain;
import com.csc.fsg.life.pplus.producer.bo.NotepadMainNotepadArea;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.NotFoundException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.Note;
import com.csc.fsg.life.rest.pplus.model.NoteInput;
import com.csc.fsg.life.rest.pplus.response.ProducerNoteResponse;
import com.csc.fsg.life.rest.util.AvHelper;
import com.csc.fsg.life.rest.util.RestDateHelper;

/* Modifications: ENH1332 */

@Service
public class ProducerNoteRestServiceImpl extends PPlusBaseServiceImpl implements ProducerNoteRestService {
	@Autowired
	CoreService coreService = null;

	@Autowired
	protected OfficeNotepadService officeNotepadService;

	@Autowired
	protected ProducerNotepadService producerNotePadService;

	@Autowired
	private ProducerTemplateAddInitService service;

	DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd");
	
	public ProducerNoteResponse getProducerNotes(RestServiceParam restParam, String companyCode, String producerId)
			throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();

		InquiryRequest inquiryRequest = (InquiryRequest) coreService.getBean("inquiryRequest");
		inquiryRequest.init(userContext);
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAgentId(producerId);

		NotepadMain notepadMain = (NotepadMain) officeNotepadService.inquireNotepads(param, inquiryRequest);

		if (notepadMain == null || notepadMain.getNotepadMainNotepadArea() == null
				|| notepadMain.getNotepadMainNotepadArea().size() == 0)
			throw new NotFoundException("Notes List Details not found");
		try {
			ProducerNoteResponse noteData = new ProducerNoteResponse();
			noteData.setCompanyCode(companyCode);
			noteData.setProducerID(producerId);
			noteData.setNotes(new ArrayList<Note>());

			for (NotepadMainNotepadArea notepadMainNotepadArea : notepadMain.getNotepadMainNotepadArea()) {

				Note note = new Note();
				note.setAgencyNumber(notepadMainNotepadArea.getAgencyNumber());

				if (notepadMainNotepadArea.getBeginDate() != null)
					note.setBeginDate(dateFormatter.format(notepadMainNotepadArea.getBeginDate()).toString());
				else
					note.setBeginDate("");

				if (notepadMainNotepadArea.getChangedDate() != null){
					note.setChangeDate(dateFormatter.format(notepadMainNotepadArea.getChangedDate()).toString());
				}else{
					note.setChangeDate("");
				}
				
				if (notepadMainNotepadArea.getEndDate() != null)
					note.setEndDate(dateFormatter.format(notepadMainNotepadArea.getEndDate()).toString());
				else
					note.setEndDate("");
				note.setNoteResolution(notepadMainNotepadArea.getNoteResolution());
				note.setNoteSeverity(notepadMainNotepadArea.getNoteSeverity());
				note.setNoteType(notepadMainNotepadArea.getNoteType());
				note.setTextArea(notepadMainNotepadArea.getTextArea());
				noteData.getNotes().add(note);
			}
			return noteData;
		} finally {
			userContext.setProductCode(null);
		}
	}

	@Override
	public boolean addNote(RestServiceParam restParam, NoteInput noteInput, String companyCode, String agentId)
			throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		boolean counter = false;
		try {
			InquiryRequest commKey = (InquiryRequest) coreService.getBean("inquiryRequest");
			commKey.init(userContext);
			commKey.setCompanyCode(companyCode.trim());
			commKey.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10));
			AgentPersonal agentPersonal = (AgentPersonal) service.inquireAgent(param, commKey);
			if (agentPersonal != null) {
				Notepad notepad = (Notepad) coreService.getBean("notepad");
				buildNoteDataForInsertion(param, noteInput, notepad, companyCode,DAOUtils.getJustifiedString(agentId.trim(), 10));
				param.getUserContext().setCompanyCode(notepad.getCompanyCode());
				notepad.setChangedOperid(param.getUserContext().getUserId());
				officeNotepadService.add(param, notepad);
				counter = true;
			} else
				throw new NotFoundException("APR does not exist.");
		} finally {
			userContext.setProductCode(null);
		}
		return counter;
	}

	@Override
	public boolean updateNote(RestServiceParam restParam, NoteInput noteInput, String companyCode, String agentId)
			throws BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		boolean counter = false;
		try {
			Notepad notepad = null;
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(userContext);

			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10));
			inquiryRequest.setNoteType(noteInput.getNoteType());
			inquiryRequest.setDistTableId(noteInput.getDistTableId());

			notepad = (Notepad) producerNotePadService.inquireNotepad(param, inquiryRequest);
			buildNoteDataForUpdation(param, noteInput, notepad,companyCode,DAOUtils.getJustifiedString(agentId.trim(), 10));
			param.getUserContext().setCompanyCode(notepad.getCompanyCode());

			notepad.setChangedOperid(param.getUserContext().getUserId());
			officeNotepadService.update(param, notepad);
			counter = true;
		} finally {
			userContext.setProductCode(null);
		}
		return counter;
	}

	@Override
	public boolean deleteNote(RestServiceParam restParam, String companyCode, String producerId, String noteTypes)
			throws BusinessException {

		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		boolean counter = false;
		try {
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(userContext);

			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(producerId);
			inquiryRequest.setNoteType(noteTypes);

			Notepad notepad = (Notepad) producerNotePadService.inquireNotepad(param, inquiryRequest);

			param.getUserContext().setCompanyCode(notepad.getCompanyCode());
			officeNotepadService.delete(param, notepad);
			counter = true;

		} finally {
			userContext.setProductCode(null);
		}
		return counter;
	}

	public void buildNoteDataForInsertion(ServiceParam param, NoteInput noteInput, Notepad notePad, String companyCode, String agentId)
			throws BusinessObjectException {
		if (agentId != null && !agentId.trim().equals(""))
			notePad.setAgentId(agentId);
		else
			notePad.setAgentId("");

		if (companyCode != null && !companyCode.isEmpty())
			notePad.setCompanyCode(companyCode);
		else
			notePad.setCompanyCode("");

		if (noteInput.getEndDate() != null && !noteInput.getEndDate().isEmpty()) {
			try {
				notePad.setEndDate(RestDateHelper.toDate(noteInput.getEndDate()));
			} catch (ParseException e) {
				throw new RestServiceException(new ErrorDetails("Please enter a valid  date  format", HttpStatus.BAD_REQUEST));
			}
		} else {
			/*try {
				notePad.setEndDate(RestDateHelper.toDate("31-12-9999"));
			} catch (ParseException e) {
				e.printStackTrace();
			}*/
			throw new RestServiceException(new ErrorDetails("Please enter a valid end date", HttpStatus.BAD_REQUEST));
		}

		/*if (noteInput.getChangeDate() != null && !noteInput.getChangeDate().isEmpty()) {
			try {
				notePad.setChangedDate(RestDateHelper.toDate(noteInput.getChangeDate()));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		} else {
			notePad.setChangedDate(new Date());
		}*/

		notePad.setNoteOrigination("P");
		/* notePad.setBeginDate(new Date()); */
		notePad.setOriginalDate(new Date());

		if (noteInput.getBeginDate() != null && !noteInput.getBeginDate().isEmpty()) {
			try {
				notePad.setBeginDate(RestDateHelper.toDate(noteInput.getBeginDate()));
			} catch (ParseException e) {
				throw new RestServiceException(new ErrorDetails("Please enter a valid  date  format", HttpStatus.BAD_REQUEST));
			}
		} else {
			throw new RestServiceException(new ErrorDetails("Please enter a valid begin date", HttpStatus.BAD_REQUEST));
		}

		if (noteInput.getNoteResolution() != null && !noteInput.getNoteResolution().isEmpty())
			notePad.setNoteResolution(noteInput.getNoteResolution());
		else
			throw new RestServiceException(new ErrorDetails("Notes Resolution is required", HttpStatus.BAD_REQUEST));

		if (noteInput.getNoteSeverity() != null && !noteInput.getNoteSeverity().isEmpty())
			notePad.setNoteSeverity(noteInput.getNoteSeverity());
		else
			throw new RestServiceException(new ErrorDetails("Please enter a valid note severity", HttpStatus.BAD_REQUEST));

		if (noteInput.getNoteType() != null && !noteInput.getNoteType().isEmpty()) {
			notePad.setNoteType(noteInput.getNoteType());
			if (notePad.getNoteType().equalsIgnoreCase("DIST")) {
				if (noteInput.getDistTableId() != null && !noteInput.getDistTableId().isEmpty()) {
					notePad.setDistTableId(noteInput.getDistTableId());
				} else {
					throw new RestServiceException(new ErrorDetails("Please enter a valid Dist Id", HttpStatus.BAD_REQUEST));
				}
			}
		} else {
			throw new RestServiceException(new ErrorDetails("Please enter a valid note type", HttpStatus.BAD_REQUEST));
		}

		/*if (noteInput.getOriginalOperId() != null && !noteInput.getOriginalOperId().isEmpty())
			notePad.setOriginalOperid(noteInput.getOriginalOperId());
		else
			notePad.setOriginalOperid("");*/

		notePad.setPolicyNumber("");

		if (noteInput.getTextArea() != null && !noteInput.getTextArea().isEmpty())
			notePad.setTextArea(noteInput.getTextArea());
		else
			throw new RestServiceException(new ErrorDetails("Please enter the valid text", HttpStatus.BAD_REQUEST));
		
		/*if (noteInput.getTimeStamp() != null && !noteInput.getTimeStamp().isEmpty())
			notePad.setTimeStamp(noteInput.getTimeStamp());
		else
			notePad.setTimeStamp("");*/
		
		validateNoteInputData(param,notePad);
		
	}

	public void buildNoteDataForUpdation(ServiceParam param, NoteInput noteInput, Notepad notePad,String companyCode,String agentId) throws BusinessObjectException {

		if (agentId != null && !agentId.isEmpty()) {
			if (agentId.equals(notePad.getAgentId()))
				notePad.setAgentId(notePad.getAgentId());
			else
				notePad.setAgentId(agentId);
		} else {
			notePad.setAgentId("");
		}

		if (noteInput.getBeginDate() != null && !noteInput.getBeginDate().isEmpty()) {
			try {
				notePad.setBeginDate(RestDateHelper.toDate(noteInput.getBeginDate()));
			} catch (ParseException e) {
				throw new RestServiceException(new ErrorDetails("Please enter a valid  date  format", HttpStatus.BAD_REQUEST));
			}
		} else {
			throw new RestServiceException(new ErrorDetails("Please enter a valid begin date", HttpStatus.BAD_REQUEST));
		}

		if (companyCode != null && !companyCode.isEmpty()) {
			if (companyCode.equals(notePad.getCompanyCode())) {
				notePad.setCompanyCode(notePad.getCompanyCode());
			} else {
				notePad.setCompanyCode(companyCode);
			}
		} else {
			notePad.setCompanyCode("");
		}

		if (noteInput.getEndDate() != null && !noteInput.getEndDate().isEmpty()) {
			try {
				notePad.setEndDate(RestDateHelper.toDate(noteInput.getEndDate()));
			} catch (ParseException e) {
				throw new RestServiceException(new ErrorDetails("Please enter a valid  date  format", HttpStatus.BAD_REQUEST));
			}
		} else {
			/*try {
				notePad.setEndDate(RestDateHelper.toDate("31-12-9999"));
			} catch (ParseException e) {
				e.printStackTrace();
			}*/
			throw new RestServiceException(new ErrorDetails("Please enter a valid end date", HttpStatus.BAD_REQUEST));
		}

		notePad.setChangedDate(new Date());
		notePad.setNoteOrigination("P");

		if (noteInput.getNoteResolution() != null && !noteInput.getNoteResolution().trim().equals("")) {
			if (noteInput.getNoteResolution().equals(notePad.getNoteResolution())) {
				notePad.setNoteResolution(notePad.getNoteResolution());
			} else {
				notePad.setNoteResolution(noteInput.getNoteResolution());
			}
		} else {
			throw new RestServiceException(new ErrorDetails("Resolution is required", HttpStatus.BAD_REQUEST));
		}
		
		if (noteInput.getNoteSeverity() != null && !noteInput.getNoteSeverity().isEmpty()) {
			if (noteInput.getNoteSeverity().equals(notePad.getNoteSeverity())) {
				notePad.setNoteSeverity(notePad.getNoteSeverity());
			} else {
				notePad.setNoteSeverity(noteInput.getNoteSeverity());
			}
		} else
			throw new RestServiceException(new ErrorDetails("Please enter a valid severity", HttpStatus.BAD_REQUEST));

		if (noteInput.getNoteType() != null && !noteInput.getNoteType().isEmpty()) {
			if (noteInput.getNoteType().equals(notePad.getNoteType())) {
				notePad.setNoteType(notePad.getNoteType());
			} else {
				notePad.setNoteType(noteInput.getNoteType());
			}

			if (notePad.getNoteType().equalsIgnoreCase("DIST")) {
				if (noteInput.getDistTableId() != null && !noteInput.getDistTableId().isEmpty()) {
					notePad.setDistTableId(noteInput.getDistTableId());
				} else {
					throw new RestServiceException(new ErrorDetails("Please enter a valid dist id", HttpStatus.BAD_REQUEST));
				}
			}
		} else {
			throw new RestServiceException(new ErrorDetails("Please enter a valid note type", HttpStatus.BAD_REQUEST));
		}

		/*if (noteInput.getOriginalOperId() != null && !noteInput.getOriginalOperId().isEmpty()) {
			if (noteInput.getOriginalOperId().equals(notePad.getOriginalOperid())) {
				notePad.setOriginalOperid(notePad.getOriginalOperid());
			} else {
				notePad.setOriginalOperid(noteInput.getOriginalOperId());
			}
		} else {
			notePad.setOriginalOperid("");
		}*/

		if (noteInput.getTextArea() != null && !noteInput.getTextArea().isEmpty()) {
			if (noteInput.getTextArea().equals(notePad.getTextArea())) {
				notePad.setTextArea(notePad.getTextArea());
			} else {
				notePad.setTextArea(noteInput.getTextArea());
			}
		} else
			throw new RestServiceException(new ErrorDetails("Please enter the valid text", HttpStatus.BAD_REQUEST));
		
		if (notePad.getBeginDate().after(notePad.getEndDate())) {
			throw new RestServiceException(
					new ErrorDetails("End date should be greater than or equal to begin date", HttpStatus.BAD_REQUEST));
		}
		validateNoteInputData(param,notePad);
		
	}

	public void validateNoteInputData(ServiceParam param, Notepad notePad) {
		/*if (!validateFieldValueFromAVM(param.getUserContext(), Notepad.class, "Notetype", notePad.getNoteType())) {
			throw new RestServiceException(new ErrorDetails("Please enter a valid note type", HttpStatus.BAD_REQUEST));
		}
		if (!validateFieldValueFromAVM(param.getUserContext(), Notepad.class, "Noteseverity", notePad.getNoteSeverity())) {
			throw new RestServiceException(new ErrorDetails("Please enter a valid severity", HttpStatus.BAD_REQUEST));
		}*/
		if(notePad.getBeginDate().after(notePad.getEndDate())){
			throw new RestServiceException(new ErrorDetails("End date should be greater than or equal to begin date", HttpStatus.BAD_REQUEST));
		}
		if (AvHelper.getDisplayValue(param.getUserContext(), "Notetype", notePad.getNoteType().trim()).length() <= 4) {
			throw new RestServiceException(new ErrorDetails("Please enter a valid note type", HttpStatus.BAD_REQUEST));
		}
		if (AvHelper.getDisplayValue(param.getUserContext(), "Noteseverity", notePad.getNoteSeverity().trim())
				.length() == 1) {
			throw new RestServiceException(new ErrorDetails("Please enter a valid severity", HttpStatus.BAD_REQUEST));
		}
	}

}
