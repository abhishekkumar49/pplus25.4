package com.csc.fsg.life.rest.pplus.controller;

import org.springframework.http.ResponseEntity;

import com.csc.fsg.life.rest.model.CollectionResponse;
import com.csc.fsg.life.rest.pplus.model.Contact;
import com.csc.fsg.life.rest.pplus.model.ContactInput;
import com.csc.fsg.life.rest.pplus.model.RestOutput;

/* Modifications: ENH1332 */

public interface ProducerContactController {

	public ResponseEntity<CollectionResponse<Contact>> getProducerContactsForCSR(String agentId);

	public ResponseEntity<RestOutput> addProducerContactForCSR(String agentId, ContactInput contact);

	public ResponseEntity<RestOutput> updateContactForCSR(String agentId, ContactInput contact);

	public ResponseEntity<RestOutput> deleteContactForCSR(String agentId, String contactId);
	
	public ResponseEntity<CollectionResponse<Contact>> getProducerContacts(String agentId);
	
	public ResponseEntity<RestOutput> addProducerContact(String agentId, ContactInput contact);
	
	public ResponseEntity<RestOutput> updateProducerContact(String agentId, ContactInput contact);
	
	public ResponseEntity<RestOutput> deleteProducerContact(String agentId, String contactId);

}
