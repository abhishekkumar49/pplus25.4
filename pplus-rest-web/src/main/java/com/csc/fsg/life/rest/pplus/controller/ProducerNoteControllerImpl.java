package com.csc.fsg.life.rest.pplus.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.IanaLinkRelations;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.model.CollectionItem;
import com.csc.fsg.life.rest.model.CollectionResponse;
import com.csc.fsg.life.rest.model.CollectionResponse.Links;
import com.csc.fsg.life.rest.options.OptionsConstants.OptionsParams;
import com.csc.fsg.life.rest.options.OptionsFactory;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.id.NoteId;
import com.csc.fsg.life.rest.pplus.id.ProducerId;
import com.csc.fsg.life.rest.pplus.model.Note;
import com.csc.fsg.life.rest.pplus.model.NoteInput;
import com.csc.fsg.life.rest.pplus.model.RestOutput;
import com.csc.fsg.life.rest.pplus.response.ProducerNoteResponse;
import com.csc.fsg.life.rest.pplus.service.ProducerNoteRestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

/* Modifications: ENH1332 */

@RestController
@RequestMapping(value = "")
@Tag(name = "ProducerNote")
public class ProducerNoteControllerImpl extends PPlusBaseController implements ProducerNoteController {

	@Autowired
	private ProducerNoteRestService producerNoteRestService = null;
	
	private final String csr = "CSR_ROLE";
	private final String producer = "PRODUCER_ROLE";
	
	@GetMapping(value = "/producer/{producerId}/notes", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the notes details of a Producer for CSR")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
				@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = CollectionResponse.class)) }),
				@ApiResponse(responseCode = "400", description = "Bad Request", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "404", description = "Not Found", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<CollectionResponse<Note>> getProducerNotesForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerNoteControllerImpl.class).getProducerNotesForCSR(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<Note> response = fetchNotes(restParam, producerId, href, csr);
			
			HttpHeaders headers = new HttpHeaders();
			return ResponseEntity.ok().headers(headers).body(response);
			
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				String[] arrStr = errorMessage.split(" ");
				if (arrStr[0].trim().equals("S888") || arrStr[0].trim().equals("S088"))
					errorMessage = "Agent ID does not exist";

				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}
	
	@GetMapping(value = "/producers/{producerId}/notes", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Fetch the notes details of a Producer")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
				@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = CollectionResponse.class)) }),
				@ApiResponse(responseCode = "400", description = "Bad Request", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "404", description = "Not Found", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<CollectionResponse<Note>> getProducerNotes(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId){

		try {
			RestServiceParam restParam = init();
			String href = linkTo(methodOn(ProducerNoteControllerImpl.class).getProducerNotes(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			CollectionResponse<Note> response = fetchNotes(restParam, producerId, href, producer);
			
			HttpHeaders headers = new HttpHeaders();
			return ResponseEntity.ok().headers(headers).body(response);
			
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null) {
				String[] arrStr = errorMessage.split(" ");
				if (arrStr[0].trim().equals("S888") || arrStr[0].trim().equals("S088"))
					errorMessage = "Agent ID does not exist";

				throw new InternalServerErrorException(errorMessage);
			} else
				throw new InternalServerErrorException(e);
		}
	}

	public CollectionResponse<Note> buildNoteCollectionWrapper(String producerId, String role) {
		CollectionResponse<Note> response = new CollectionResponse<>();
		if (role == "PRODUCER_ROLE") {
			CollectionResponse.Links<Note> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(simplifyLink(linkTo(methodOn(ProducerNoteControllerImpl.class).getProducerNotes(producerId))
					.withRel(IanaLinkRelations.SELF_VALUE)));
			_links.setUp(simplifyLink(
					linkTo(methodOn(ProducerNoteControllerImpl.class).addNote(producerId, null)).withRel("add")));
		} else if (role == "CSR_ROLE") {
			CollectionResponse.Links<Note> _links = new CollectionResponse.Links<>();
			response.set_links(_links);
			_links.setSelf(
					simplifyLink(linkTo(methodOn(ProducerNoteControllerImpl.class).getProducerNotesForCSR(producerId))
							.withRel(IanaLinkRelations.SELF_VALUE)));
			_links.setUp(simplifyLink(
					linkTo(methodOn(ProducerNoteControllerImpl.class).addNoteForCSR(producerId, null)).withRel("add")));
		}

		return response;
	}
	
	private CollectionResponse<Note> fetchNotes(RestServiceParam restParam, String producerId, String href,
			String role) throws BusinessException, ClassNotFoundException, IOException {

		ProducerId decryptedKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedKey.getProducerId(), 10);
		ProducerNoteResponse noteResponse = producerNoteRestService.getProducerNotes(restParam, decryptedCompanyCode,
				decryptedProducerId);
		List<CollectionItem<Note>> items = new ArrayList<>();
		List<Note> notes = noteResponse.getNotes();
		CollectionResponse<Note> response = null;
		if (role == "PRODUCER_ROLE") {
			if (notes != null) {
				for (Note note : notes) {
					CollectionItem<Note> item = new CollectionItem<>();
					NoteId encryptNoteType = new NoteId(note.getNoteType());
					note.add(linkTo(methodOn(ProducerNoteControllerImpl.class).deleteNote(producerId,
							encryptNoteType.getEncryptedId())).withRel("delete"));
					note.add(linkTo(methodOn(ProducerNoteControllerImpl.class).updateNote(producerId, null))
							.withRel("update"));
					item.setSummary(note);
					items.add(item);
				}
			}
			response = buildNoteCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<Note> links = response.get_links();
			links.setItem(items);
			OptionsFactory optionsFactory = new OptionsFactory(restParam, href,
					Arrays.asList(RequestMethod.GET.name(), RequestMethod.POST.name()), Arrays.asList(null, null),
					Arrays.asList(Note.class, Note.class),
					Arrays.asList(OptionsParams.NOTE_INQUIRY, OptionsParams.NOTE_ADD));
			response.set_options(optionsFactory.getOptions());
			HttpHeaders headers = new HttpHeaders();
		} else if (role == "CSR_ROLE") {
			if (notes != null) {
				for (Note note : notes) {
					CollectionItem<Note> item = new CollectionItem<>();
					NoteId encryptNoteType = new NoteId(note.getNoteType());
					note.add(linkTo(methodOn(ProducerNoteControllerImpl.class).deleteNoteForCSR(producerId,
							encryptNoteType.getEncryptedId())).withRel("delete"));
					note.add(linkTo(methodOn(ProducerNoteControllerImpl.class).updateNote(producerId, null))
							.withRel("update"));
					item.setSummary(note);
					items.add(item);
				}
			}
			response = buildNoteCollectionWrapper(producerId, role);
			response.set_count(Integer.valueOf(items.size()));
			Links<Note> links = response.get_links();
			links.setItem(items);
			OptionsFactory optionsFactory = new OptionsFactory(restParam, href,
					Arrays.asList(RequestMethod.GET.name(), RequestMethod.POST.name()), Arrays.asList(null, null),
					Arrays.asList(Note.class, Note.class),
					Arrays.asList(OptionsParams.NOTE_INQUIRY, OptionsParams.NOTE_ADD));
			response.set_options(optionsFactory.getOptions());
			HttpHeaders headers = new HttpHeaders();
		}

		return response;
	}
	
	@PostMapping(value = "/producers/{producerId}/note", produces = { MediaTypes.HAL_JSON_VALUE },consumes = {MediaTypes.HAL_JSON_VALUE})
	@Operation(summary = "Add the note details of a Producer")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
				@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = RestOutput.class)) }),
				@ApiResponse(responseCode = "400", description = "Bad Request", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "404", description = "Not Found", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<RestOutput> addNote(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody NoteInput producerNote) {
		try {
			RestServiceParam restParam = init();
			ProducerId decryptedProducerId = new ProducerId(producerId);
			
			String href = linkTo(methodOn(ProducerNoteControllerImpl.class).addNote(producerId,null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return addNoteByRole(restParam, producerNote, decryptedProducerId, href, producer);
			
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null)
				throw new InternalServerErrorException(errorMessage);
			else
				throw new InternalServerErrorException(e);
		}
	}
	
	@PostMapping(value = "/producer/{producerId}/note", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Add the note details of a Producer for CSR")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
				@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = RestOutput.class)) }),
				@ApiResponse(responseCode = "400", description = "Bad Request", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "404", description = "Not Found", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<RestOutput> addNoteForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody NoteInput producerNote) {
		try {
			RestServiceParam restParam = init();
			ProducerId decryptedProducerId = new ProducerId(producerId);
			String href = linkTo(methodOn(ProducerNoteControllerImpl.class).addNoteForCSR(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return addNoteByRole(restParam, producerNote, decryptedProducerId, href, csr);
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null)
				throw new InternalServerErrorException(errorMessage);
			else
				throw new InternalServerErrorException(e);
		}
	}
	
	private ResponseEntity<RestOutput> addNoteByRole(RestServiceParam restParam, NoteInput producerNote,
			ProducerId decryptedProducerId, String href, String role)
			throws ClassNotFoundException, IOException, BusinessException {
		boolean status = producerNoteRestService.addNote(restParam, producerNote, decryptedProducerId.getCompanyCode(),
				decryptedProducerId.getProducerId());
		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();

		if (status) {
			messages.add("Producer Note Added successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerNoteControllerImpl.class).addNote(
						new ProducerId(decryptedProducerId.getCompanyCode(), decryptedProducerId.getProducerId())
								.getEncryptedId(),
						null)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerNoteControllerImpl.class).getProducerNotes(
						new ProducerId(decryptedProducerId.getCompanyCode(), decryptedProducerId.getProducerId())
								.getEncryptedId())).withRel("get"));
			} else if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerNoteControllerImpl.class).addNoteForCSR(
						new ProducerId(decryptedProducerId.getCompanyCode(), decryptedProducerId.getProducerId())
								.getEncryptedId(),
						null)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerNoteControllerImpl.class).getProducerNotesForCSR(
						new ProducerId(decryptedProducerId.getCompanyCode(), decryptedProducerId.getProducerId())
								.getEncryptedId())).withRel("get"));
			}

			OptionsFactory optionsFactory = new OptionsFactory(restParam, href, RequestMethod.POST.name(),
					Arrays.asList(null, null), Note.class, OptionsParams.NOTE_ADD);
			response.set_options(optionsFactory.getOptions());
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} else {
			messages.add("Fail To Add Producer Note");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}

	}
	
	@PatchMapping(value = "/producers/{producerId}/note", produces = { MediaTypes.HAL_JSON_VALUE },consumes = {MediaTypes.HAL_JSON_VALUE})
	@Operation(summary = "Update the note details of a Producer")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
				@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = RestOutput.class)) }),
				@ApiResponse(responseCode = "400", description = "Bad Request", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "404", description = "Not Found", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<RestOutput> updateNote(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody NoteInput producerNote) {
		try {
			RestServiceParam restParam = init();
			ProducerId decryptedProducerId = new ProducerId(producerId);
			String href = linkTo(methodOn(ProducerNoteControllerImpl.class).updateNote(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateNoteByRole(restParam, producerNote, decryptedProducerId, href, producer);
			
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null)
				throw new InternalServerErrorException(errorMessage);
			else
				throw new InternalServerErrorException(e);
		}
	}
	
	@PatchMapping(value = "/producer/{producerId}/note", produces = { MediaTypes.HAL_JSON_VALUE }, consumes = {
			MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Update the note details of a Producer for CSR")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
				@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = RestOutput.class)) }),
				@ApiResponse(responseCode = "400", description = "Bad Request", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "404", description = "Not Found", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public @ResponseBody ResponseEntity<RestOutput> updateNoteForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable(value = "producerId", required = true) String producerId,
			@RequestBody NoteInput producerNote) {
		try {
			RestServiceParam restParam = init();
			ProducerId decryptedProducerId = new ProducerId(producerId);
			String href = linkTo(methodOn(ProducerNoteControllerImpl.class).updateNoteForCSR(producerId, null))
					.withRel(IanaLinkRelations.SELF_VALUE).getHref();
			return updateNoteByRole(restParam, producerNote, decryptedProducerId, href, csr);

		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null)
				throw new InternalServerErrorException(errorMessage);
			else
				throw new InternalServerErrorException(e);
		}
	}
	
	private ResponseEntity<RestOutput> updateNoteByRole(RestServiceParam restParam,
			NoteInput producerNote, ProducerId decryptedProducerId, String href, String role)
			throws ClassNotFoundException, IOException, BusinessException {
		boolean status = producerNoteRestService.updateNote(restParam, producerNote,
				decryptedProducerId.getCompanyCode(), decryptedProducerId.getProducerId());

		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();
		if (status) {
			messages.add("Producer Note Updated successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerNoteControllerImpl.class).updateNote(
						new ProducerId(decryptedProducerId.getCompanyCode(), decryptedProducerId.getProducerId())
								.getEncryptedId(),
						null)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerNoteControllerImpl.class).addNote(
						new ProducerId(decryptedProducerId.getCompanyCode(), decryptedProducerId.getProducerId())
								.getEncryptedId(),
						null)).withRel("add"));
				response.add(linkTo(methodOn(ProducerNoteControllerImpl.class).getProducerNotes(
						new ProducerId(decryptedProducerId.getCompanyCode(), decryptedProducerId.getProducerId())
								.getEncryptedId())).withRel("get"));
			} else if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerNoteControllerImpl.class).updateNoteForCSR(
						new ProducerId(decryptedProducerId.getCompanyCode(), decryptedProducerId.getProducerId())
								.getEncryptedId(),
						null)).withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerNoteControllerImpl.class).addNoteForCSR(
						new ProducerId(decryptedProducerId.getCompanyCode(), decryptedProducerId.getProducerId())
								.getEncryptedId(),
						null)).withRel("add"));
				response.add(linkTo(methodOn(ProducerNoteControllerImpl.class).getProducerNotesForCSR(
						new ProducerId(decryptedProducerId.getCompanyCode(), decryptedProducerId.getProducerId())
								.getEncryptedId())).withRel("get"));
			}
			OptionsFactory optionsFactory = new OptionsFactory(restParam, href, RequestMethod.POST.name(),
					Arrays.asList(null, null), Note.class, OptionsParams.NOTE_ADD);
			response.set_options(optionsFactory.getOptions());
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			messages.add("Fail To Update Producer Note");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
	@DeleteMapping(value = "/producers/{producerId}/note/{noteId}", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete the note details of a Producer")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
				@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = RestOutput.class)) }),
				@ApiResponse(responseCode = "400", description = "Bad Request", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "404", description = "Not Found", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public ResponseEntity<RestOutput> deleteNote(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@Parameter(description = "Note Id", required = true) @PathVariable String noteId){
		try {
			RestServiceParam restParam = init();
			
			return deleteNoteByRole(restParam, producerId, noteId, producer);
			
		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null)
				throw new InternalServerErrorException(errorMessage);
			else
				throw new InternalServerErrorException(e);
		}
	}
	
	@DeleteMapping(value = "/producer/{producerId}/note/{noteId}", produces = { MediaTypes.HAL_JSON_VALUE })
	@Operation(summary = "Delete the note details of a Producer for CSR")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
				@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = RestOutput.class)) }),
				@ApiResponse(responseCode = "400", description = "Bad Request", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "401", description = "Unauthorized", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "404", description = "Not Found", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }),
				@ApiResponse(responseCode = "500", description = "Internal Server Error", content = {
						@Content(mediaType = MediaTypes.HAL_JSON_VALUE, schema = @Schema(implementation = ErrorDetails.class)) }) })
	public ResponseEntity<RestOutput> deleteNoteForCSR(
			@Parameter(description = "Producer Id", required = true) @PathVariable String producerId,
			@Parameter(description = "Note Id", required = true) @PathVariable String noteId){
		try {
			RestServiceParam restParam = init();

			return deleteNoteByRole(restParam, producerId, noteId, csr);

		} catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			String errorMessage = buildErrorMessage(e);
			if (errorMessage != null)
				throw new InternalServerErrorException(errorMessage);
			else
				throw new InternalServerErrorException(e);
		}
	}
	
	private ResponseEntity<RestOutput> deleteNoteByRole(RestServiceParam restParam,
			String producerId, String noteId, String role)
			throws ClassNotFoundException, IOException, BusinessException {
		ProducerId decryptedKey = new ProducerId(producerId);
		String decryptedCompanyCode = decryptedKey.getCompanyCode();
		String decryptedProducerId = DAOUtils.getJustifiedString(decryptedKey.getProducerId(), 10);
		String decryptedNoteType = new NoteId().decryption(noteId);

		boolean status = producerNoteRestService.deleteNote(restParam, decryptedCompanyCode, decryptedProducerId,
				decryptedNoteType);

		RestOutput response = new RestOutput();
		List<String> messages = new ArrayList<>();

		if (status) {
			messages.add("Producer Note deleted successfully");
			response.set_messages(messages);
			if (role == "PRODUCER_ROLE") {
				response.add(linkTo(methodOn(ProducerNoteControllerImpl.class).deleteNote(producerId, noteId))
						.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(
						linkTo(methodOn(ProducerNoteControllerImpl.class).addNote(producerId, null)).withRel("add"));
				response.add(
						linkTo(methodOn(ProducerNoteControllerImpl.class).getProducerNotes(producerId)).withRel("get"));
				response.add(linkTo(methodOn(ProducerNoteControllerImpl.class).updateNote(producerId, null))
						.withRel("update"));
			} else if (role == "CSR_ROLE") {
				response.add(linkTo(methodOn(ProducerNoteControllerImpl.class).deleteNoteForCSR(producerId, noteId))
						.withRel(IanaLinkRelations.SELF_VALUE));
				response.add(linkTo(methodOn(ProducerNoteControllerImpl.class).addNoteForCSR(producerId, null))
						.withRel("add"));
				response.add(linkTo(methodOn(ProducerNoteControllerImpl.class).getProducerNotesForCSR(producerId))
						.withRel("get"));
				response.add(linkTo(methodOn(ProducerNoteControllerImpl.class).updateNoteForCSR(producerId, null))
						.withRel("update"));
			}

			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			messages.add("Fail To Delete Producer Note");
			response.set_messages(messages);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
}
