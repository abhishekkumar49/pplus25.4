package com.csc.fsg.life.rest.pplus.controller;

import org.springframework.http.ResponseEntity;

import com.csc.fsg.life.rest.model.CollectionResponse;
import com.csc.fsg.life.rest.pplus.model.Note;
import com.csc.fsg.life.rest.pplus.model.NoteInput;
import com.csc.fsg.life.rest.pplus.model.RestOutput;

/* Modifications: ENH1332 */

public interface ProducerNoteController {

	public ResponseEntity<CollectionResponse<Note>> getProducerNotesForCSR(String producerId);
	
	public ResponseEntity<CollectionResponse<Note>> getProducerNotes(String producerId);

	public ResponseEntity<RestOutput> addNoteForCSR(String producerIdCompanyCode, NoteInput noteInput);
	
	public ResponseEntity<RestOutput> addNote(String producerIdCompanyCode, NoteInput noteInput);
	
	public ResponseEntity<RestOutput> updateNoteForCSR(String producerIdCompanyCode, NoteInput noteInput);

	public ResponseEntity<RestOutput> updateNote(String producerIdCompanyCode, NoteInput noteInput);
	
	public ResponseEntity<RestOutput> deleteNoteForCSR(String producerId, String noteType);

	public ResponseEntity<RestOutput> deleteNote(String producerId, String noteType);
}
