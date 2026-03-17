package com.csc.fsg.life.rest.pplus.controller;

import org.springframework.http.ResponseEntity;

import com.csc.fsg.life.rest.model.CollectionResponse;
import com.csc.fsg.life.rest.pplus.model.Address;
import com.csc.fsg.life.rest.pplus.model.ProducerAddressInput;
import com.csc.fsg.life.rest.pplus.model.RestOutput;

/* Modifications: ENH1332 */

public interface ProducerAddressController {

	public ResponseEntity<CollectionResponse<Address>> getProducerAddressesForCSR(String producerId);

	public ResponseEntity<RestOutput> addProducerAddressForCSR(String producerId, ProducerAddressInput producerAddress);

	public ResponseEntity<RestOutput> updateProducerAddressForCSR(String producerId, ProducerAddressInput producerAddress);

	public ResponseEntity<RestOutput> deleteProducerAddressForCSR(String producerId, String addressType);

	public ResponseEntity<CollectionResponse<Address>> getProducerAddresses(String producerId);

	public ResponseEntity<RestOutput> addProducerAddress(String producerId, ProducerAddressInput producerAddress);

	public ResponseEntity<RestOutput> updateProducerAddress(String producerId, ProducerAddressInput producerAddress);

	public ResponseEntity<RestOutput> deleteProducerAddress(String producerId, String addressType);

}
