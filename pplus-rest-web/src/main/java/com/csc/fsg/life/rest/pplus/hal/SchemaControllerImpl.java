/*package com.csc.fsg.life.rest.pplus.hal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.NotFoundException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.options.Options;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.controller.WmaBaseController;
import com.csc.fsg.life.rest.wma.arch.id.ContractId;
import com.csc.fsg.life.rest.wma.arch.model.BeneficiaryResource;
import com.csc.fsg.life.rest.wma.arch.model.BeneficiarySummary;
import com.csc.fsg.life.rest.wma.arch.model.ContractResource;
import com.csc.fsg.life.rest.wma.arch.model.ContractSummary;
import com.csc.fsg.life.rest.wma.arch.model.CoverageResource;
import com.csc.fsg.life.rest.wma.arch.model.CoverageSummary;
import com.csc.fsg.life.rest.wma.arch.model.InsuredResource;
import com.csc.fsg.life.rest.wma.arch.model.InsuredSummary;
import com.csc.fsg.life.rest.wma.arch.model.OwnerResource;
import com.csc.fsg.life.rest.wma.arch.model.PartyResource;
import com.csc.fsg.life.rest.wma.arch.model.PartySummary;
import com.csc.fsg.life.rest.wma.hal.service.SchemaService;
import com.csc.fsg.life.wma.arch.bo.PolicySummary;
import com.csc.fsg.life.wma.arch.service.DetailedSearchService;
import com.csc.fsg.life.wma.context.WMAUserContext;
import com.fasterxml.jackson.module.jsonSchema.JsonSchema;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

@RestController
@RequestMapping(value = "/schemas")
@Api(tags = { "Schema" })
public class SchemaControllerImpl
	extends PPlusBaseController
	implements SchemaController
{
	@Autowired
	private DetailedSearchService detailedSearchService = null;

	@Autowired
	private SchemaService schemaService = null;

	@GetMapping(value = "/contracts", produces = { MediaTypes.HAL_JSON_VALUE })
	@ApiOperation(value = "Get JSON Schema of a collection of Contract resources", response = JsonSchema.class)
	@ApiResponses(value = {
			@ApiResponse(code = 200, response = Options.class, message = "Success"),
			@ApiResponse(code = 400, response = ErrorDetails.class, message = "Bad Request"),
			@ApiResponse(code = 401, response = ErrorDetails.class, message = "Unauthorized"),
			@ApiResponse(code = 404, response = ErrorDetails.class, message = "Not Found"),
			@ApiResponse(code = 500, response = ErrorDetails.class, message = "Internal Server Error") 
	})
	public @ResponseBody ResponseEntity<JsonSchema> getContractCollectionSchema()
	{
		try {
			RestServiceParam restParam = init();
			JsonSchema schema = schemaService.getCollectionResourceSchema(restParam, ContractSummary.class, true);
			return new ResponseEntity<>(schema, HttpStatus.OK);
		}
		catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new InternalServerErrorException(e);
		}
	}

	@GetMapping(value = "/contracts/{contractId}", produces = { MediaTypes.HAL_JSON_VALUE })
	@ApiOperation(value = "Get JSON Schema of a Contract resource", response = JsonSchema.class)
	@ApiResponses(value = {
			@ApiResponse(code = 200, response = Options.class, message = "Success"),
			@ApiResponse(code = 400, response = ErrorDetails.class, message = "Bad Request"),
			@ApiResponse(code = 401, response = ErrorDetails.class, message = "Unauthorized"),
			@ApiResponse(code = 404, response = ErrorDetails.class, message = "Not Found"),
			@ApiResponse(code = 500, response = ErrorDetails.class, message = "Internal Server Error") 
	})
	public @ResponseBody ResponseEntity<JsonSchema> getContractSchema(
				@ApiParam(value = "Contract Id", required = true) @PathVariable String contractId)
	{
		try {
			RestServiceParam restParam = init();
			establishFullContractInformation(restParam, contractId);
			JsonSchema schema = schemaService.getDocumentResourceSchema(restParam, ContractResource.class);
			return new ResponseEntity<>(schema, HttpStatus.OK);
		}
		catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new InternalServerErrorException(e);
		}
	}

	@GetMapping(value = "/contracts/{contractId}/coverages", produces = { MediaTypes.HAL_JSON_VALUE })
	@ApiOperation(value = "Get JSON Schema of a collection of Coverage resources", response = JsonSchema.class)
	@ApiResponses(value = {
			@ApiResponse(code = 200, response = Options.class, message = "Success"),
			@ApiResponse(code = 400, response = ErrorDetails.class, message = "Bad Request"),
			@ApiResponse(code = 401, response = ErrorDetails.class, message = "Unauthorized"),
			@ApiResponse(code = 404, response = ErrorDetails.class, message = "Not Found"),
			@ApiResponse(code = 500, response = ErrorDetails.class, message = "Internal Server Error") 
	})
	public @ResponseBody ResponseEntity<JsonSchema> getCoverageCollectionSchema(
				@ApiParam(value = "Contract Id", required = true) @PathVariable String contractId)
	{
		try {
			RestServiceParam restParam = init();
			establishBasicContractInformation(restParam, contractId);
			JsonSchema schema = schemaService.getCollectionResourceSchema(restParam, CoverageSummary.class);
			return new ResponseEntity<>(schema, HttpStatus.OK);
		}
		catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new InternalServerErrorException(e);
		}
	}

	@GetMapping(value = "/contracts/{contractId}/coverage", produces = { MediaTypes.HAL_JSON_VALUE })
	@ApiOperation(value = "Get JSON Schema of a Coverage resource", response = JsonSchema.class)
	@ApiResponses(value = {
			@ApiResponse(code = 200, response = Options.class, message = "Success"),
			@ApiResponse(code = 400, response = ErrorDetails.class, message = "Bad Request"),
			@ApiResponse(code = 401, response = ErrorDetails.class, message = "Unauthorized"),
			@ApiResponse(code = 404, response = ErrorDetails.class, message = "Not Found"),
			@ApiResponse(code = 500, response = ErrorDetails.class, message = "Internal Server Error") 
	})
	public @ResponseBody ResponseEntity<JsonSchema> getCoverageSchema(
				@ApiParam(value = "Contract Id", required = true) @PathVariable String contractId)
	{
		try {
			RestServiceParam restParam = init();
			establishBasicContractInformation(restParam, contractId);
			JsonSchema schema = schemaService.getDocumentResourceSchema(restParam, CoverageResource.class);
			return new ResponseEntity<>(schema, HttpStatus.OK);
		}
		catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new InternalServerErrorException(e);
		}
	}

	@GetMapping(value = "/contracts/{contractId}/beneficiaries", produces = { MediaTypes.HAL_JSON_VALUE })
	@ApiOperation(value = "Get JSON Schema of a collection of Beneficiary resources", response = JsonSchema.class)
	@ApiResponses(value = {
			@ApiResponse(code = 200, response = Options.class, message = "Success"),
			@ApiResponse(code = 400, response = ErrorDetails.class, message = "Bad Request"),
			@ApiResponse(code = 401, response = ErrorDetails.class, message = "Unauthorized"),
			@ApiResponse(code = 404, response = ErrorDetails.class, message = "Not Found"),
			@ApiResponse(code = 500, response = ErrorDetails.class, message = "Internal Server Error") 
	})
	public @ResponseBody ResponseEntity<JsonSchema> getBeneficiaryCollectionSchema(
				@ApiParam(value = "Contract Id", required = true) @PathVariable String contractId)
	{
		try {
			RestServiceParam restParam = init();
			establishBasicContractInformation(restParam, contractId);
			JsonSchema schema = schemaService.getCollectionResourceSchema(restParam, BeneficiarySummary.class);
			return new ResponseEntity<>(schema, HttpStatus.OK);
		}
		catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new InternalServerErrorException(e);
		}
	}

	@GetMapping(value = "/contracts/{contractId}/beneficiary", produces = { MediaTypes.HAL_JSON_VALUE })
	@ApiOperation(value = "Get JSON Schema of a Beneficiary resource", response = JsonSchema.class)
	@ApiResponses(value = {
			@ApiResponse(code = 200, response = Options.class, message = "Success"),
			@ApiResponse(code = 400, response = ErrorDetails.class, message = "Bad Request"),
			@ApiResponse(code = 401, response = ErrorDetails.class, message = "Unauthorized"),
			@ApiResponse(code = 404, response = ErrorDetails.class, message = "Not Found"),
			@ApiResponse(code = 500, response = ErrorDetails.class, message = "Internal Server Error") 
	})
	public @ResponseBody ResponseEntity<JsonSchema> getBeneficiarySchema(
				@ApiParam(value = "Contract Id", required = true) @PathVariable String contractId)
	{
		try {
			RestServiceParam restParam = init();
			establishBasicContractInformation(restParam, contractId);
			JsonSchema schema = schemaService.getDocumentResourceSchema(restParam, BeneficiaryResource.class);
			return new ResponseEntity<>(schema, HttpStatus.OK);
		}
		catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new InternalServerErrorException(e);
		}
	}

	@GetMapping(value = "/contracts/{contractId}/insureds", produces = { MediaTypes.HAL_JSON_VALUE })
	@ApiOperation(value = "Get JSON Schema of a collection of Insured resources", response = JsonSchema.class)
	@ApiResponses(value = {
			@ApiResponse(code = 200, response = Options.class, message = "Success"),
			@ApiResponse(code = 400, response = ErrorDetails.class, message = "Bad Request"),
			@ApiResponse(code = 401, response = ErrorDetails.class, message = "Unauthorized"),
			@ApiResponse(code = 404, response = ErrorDetails.class, message = "Not Found"),
			@ApiResponse(code = 500, response = ErrorDetails.class, message = "Internal Server Error") 
	})
	public @ResponseBody ResponseEntity<JsonSchema> getInsuredCollectionSchema(
				@ApiParam(value = "Contract Id", required = true) @PathVariable String contractId)
	{
		try {
			RestServiceParam restParam = init();
			establishBasicContractInformation(restParam, contractId);
			JsonSchema schema = schemaService.getCollectionResourceSchema(restParam, InsuredSummary.class);
			return new ResponseEntity<>(schema, HttpStatus.OK);
		}
		catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new InternalServerErrorException(e);
		}
	}

	@GetMapping(value = "/contracts/{contractId}/insured", produces = { MediaTypes.HAL_JSON_VALUE })
	@ApiOperation(value = "Get JSON Schema of an Insured resource", response = JsonSchema.class)
	@ApiResponses(value = {
			@ApiResponse(code = 200, response = Options.class, message = "Success"),
			@ApiResponse(code = 400, response = ErrorDetails.class, message = "Bad Request"),
			@ApiResponse(code = 401, response = ErrorDetails.class, message = "Unauthorized"),
			@ApiResponse(code = 404, response = ErrorDetails.class, message = "Not Found"),
			@ApiResponse(code = 500, response = ErrorDetails.class, message = "Internal Server Error") 
	})
	public @ResponseBody ResponseEntity<JsonSchema> getInsuredSchema(
				@ApiParam(value = "Contract Id", required = true) @PathVariable String contractId)
	{
		try {
			RestServiceParam restParam = init();
			establishBasicContractInformation(restParam, contractId);
			JsonSchema schema = schemaService.getDocumentResourceSchema(restParam, InsuredResource.class);
			return new ResponseEntity<>(schema, HttpStatus.OK);
		}
		catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new InternalServerErrorException(e);
		}
	}

	@GetMapping(value = "/contracts/{contractId}/owner", produces = { MediaTypes.HAL_JSON_VALUE })
	@ApiOperation(value = "Get JSON Schema of a Contract Owner resource", response = JsonSchema.class)
	@ApiResponses(value = {
			@ApiResponse(code = 200, response = Options.class, message = "Success"),
			@ApiResponse(code = 400, response = ErrorDetails.class, message = "Bad Request"),
			@ApiResponse(code = 401, response = ErrorDetails.class, message = "Unauthorized"),
			@ApiResponse(code = 404, response = ErrorDetails.class, message = "Not Found"),
			@ApiResponse(code = 500, response = ErrorDetails.class, message = "Internal Server Error") 
	})
	public @ResponseBody ResponseEntity<JsonSchema> getContractOwnerSchema(
				@ApiParam(value = "Contract Id", required = true) @PathVariable String contractId)
	{
		try {
			RestServiceParam restParam = init();
			establishBasicContractInformation(restParam, contractId);
			JsonSchema schema = schemaService.getDocumentResourceSchema(restParam, OwnerResource.class);
			return new ResponseEntity<>(schema, HttpStatus.OK);
		}
		catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new InternalServerErrorException(e);
		}
	}

	@GetMapping(value = "/owner", produces = { MediaTypes.HAL_JSON_VALUE })
	@ApiOperation(value = "Get JSON Schema of an Owner resource", response = JsonSchema.class)
	@ApiResponses(value = {
			@ApiResponse(code = 200, response = Options.class, message = "Success"),
			@ApiResponse(code = 400, response = ErrorDetails.class, message = "Bad Request"),
			@ApiResponse(code = 401, response = ErrorDetails.class, message = "Unauthorized"),
			@ApiResponse(code = 404, response = ErrorDetails.class, message = "Not Found"),
			@ApiResponse(code = 500, response = ErrorDetails.class, message = "Internal Server Error") 
	})
	public @ResponseBody ResponseEntity<JsonSchema> getOwnerSchema()
	{
		return getContractOwnerSchema(null);
	}

	@GetMapping(value = "/parties", produces = { MediaTypes.HAL_JSON_VALUE })
	@ApiOperation(value = "Get JSON Schema of a collection of Party resources", response = JsonSchema.class)
	@ApiResponses(value = {
			@ApiResponse(code = 200, response = Options.class, message = "Success"),
			@ApiResponse(code = 400, response = ErrorDetails.class, message = "Bad Request"),
			@ApiResponse(code = 401, response = ErrorDetails.class, message = "Unauthorized"),
			@ApiResponse(code = 404, response = ErrorDetails.class, message = "Not Found"),
			@ApiResponse(code = 500, response = ErrorDetails.class, message = "Internal Server Error") 
	})
	public @ResponseBody ResponseEntity<JsonSchema> getPartyCollectionSchema()
	{
		try {
			RestServiceParam restParam = init();
			JsonSchema schema = schemaService.getCollectionResourceSchema(restParam, PartySummary.class);
			return new ResponseEntity<>(schema, HttpStatus.OK);
		}
		catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new InternalServerErrorException(e);
		}
	}	

	@GetMapping(value = "/party", produces = { MediaTypes.HAL_JSON_VALUE })
	@ApiOperation(value = "Get JSON Schema of a Party resource", response = JsonSchema.class)
	@ApiResponses(value = {
			@ApiResponse(code = 200, response = Options.class, message = "Success"),
			@ApiResponse(code = 400, response = ErrorDetails.class, message = "Bad Request"),
			@ApiResponse(code = 401, response = ErrorDetails.class, message = "Unauthorized"),
			@ApiResponse(code = 404, response = ErrorDetails.class, message = "Not Found"),
			@ApiResponse(code = 500, response = ErrorDetails.class, message = "Internal Server Error") 
	})
	public @ResponseBody ResponseEntity<JsonSchema> getPartySchema()
	{
		try {
			RestServiceParam restParam = init();
			JsonSchema schema = schemaService.getDocumentResourceSchema(restParam, PartyResource.class);
			return new ResponseEntity<>(schema, HttpStatus.OK);
		}
		catch (RestServiceException e) {
			e.printStackTrace();
			throw e;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new InternalServerErrorException(e);
		}
	}

	*//**
	 * This method is used to establish current Contract information in User
	 * Context. This is necessary when producing schema, where Allowable Values
	 * are obtained from Business Rules. In such cases contract information,
	 * such as Plan Code and Product Code, is typically used.
	 * <p>
	 * This method prepares the stage for construction of Allowable Values using
	 * AVM as well.
	 *//*
	private void establishFullContractInformation(RestServiceParam restParam, String contractId)
		throws BusinessException
	{
		ServiceParam param = restParam.getServiceParam();
		ContractId id = new ContractId(contractId);

		PolicySummary searchInput = (PolicySummary) getBean("policySummary");
		searchInput.setProductCode(id.getProductCode());
		searchInput.setCompanyCode(id.getCompanyCode());
		searchInput.setMasterId(id.getMasterId());

		PolicySummary policy = detailedSearchService.getPolicySummary(param, searchInput);
		if (policy == null) {
			throw new NotFoundException("Contract not found");
		}
		else {
			WMAUserContext userContext = (WMAUserContext) restParam.getUserContext();
			userContext.setPolicySummary(policy);
		}
	}

	*//**
	 * This method is used to establish basic Contractinformation in User
	 * Context, as required to support construction of Allowable Values using
	 * AVM.
	 *//*
	private void establishBasicContractInformation(RestServiceParam restParam, String contractId)
	{
		if (contractId != null) {
			ServiceParam param = restParam.getServiceParam();
			UserContext userContext = param.getUserContext();

			ContractId id = new ContractId(contractId);
			userContext.setProductCode(id.getProductCode());
			userContext.setCompanyCode(id.getCompanyCode());
		}
	}
}
*/