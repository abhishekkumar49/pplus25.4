package com.csc.fsg.life.rest.pplus.hal;

import org.springframework.http.ResponseEntity;

import com.fasterxml.jackson.module.jsonSchema.JsonSchema;

public interface SchemaController
{
	public ResponseEntity<JsonSchema> getContractCollectionSchema();

	public ResponseEntity<JsonSchema> getContractSchema(String contractId);

	public ResponseEntity<JsonSchema> getCoverageCollectionSchema(String contractId);

	public ResponseEntity<JsonSchema> getCoverageSchema(String contractId);

	public ResponseEntity<JsonSchema> getBeneficiaryCollectionSchema(String contractId);

	public ResponseEntity<JsonSchema> getBeneficiarySchema(String contractId);

	public ResponseEntity<JsonSchema> getInsuredCollectionSchema(String contractId);

	public ResponseEntity<JsonSchema> getInsuredSchema(String contractId);

	public ResponseEntity<JsonSchema> getContractOwnerSchema(String contractId);

	public ResponseEntity<JsonSchema> getOwnerSchema();

	public ResponseEntity<JsonSchema> getPartyCollectionSchema();

	public ResponseEntity<JsonSchema> getPartySchema();
}
