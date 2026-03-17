package com.csc.fsg.life.rest.pplus.service;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.ContractModel;
import com.csc.fsg.life.pplus.arch.bo.Contracts;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.ContractsMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.AssetBasedCommissionInput;
import com.csc.fsg.life.rest.pplus.model.ProducerContract;
import com.csc.fsg.life.rest.pplus.model.ProducerContractAddInput;
import com.csc.fsg.life.rest.pplus.model.ProducerContractDeleteInput;
import com.csc.fsg.life.rest.pplus.model.ProducerContractUpdate;
import com.csc.fsg.life.rest.pplus.model.VestingOverridesInput;
import com.csc.fsg.life.rest.pplus.response.ContractResponse;
import com.csc.fsg.life.rest.util.RestDateHelper;

/* Modifications : ENH1359,ENH1371*/

@Service
public class ProducerContractRestServiceImpl extends PPlusBaseServiceImpl implements ProducerContractRestService {

	@Autowired
	CoreService coreService = null;

	@Autowired
	protected ContractsMaintenanceService service = null;

	@Autowired
	ProducerTemplateAddInitService producerTemplateAddInitService = null;

	List<ContractModel> contractList = new ArrayList<ContractModel>();
	
	@Override
	public boolean addProducerContract(RestServiceParam restParam, ProducerContractAddInput producerContractInput,
			String companyCode, String producerId) throws BusinessException, DataAccessException {
		Contracts contracts = (Contracts) getBean("contracts");
		boolean status = false;
	
		try {
			if (validateProducerContractAdd(restParam, producerContractInput, producerId)) {
				contracts = buildInputData(restParam, producerContractInput, producerId);
				restParam.getUserContext().setCompanyCode(producerContractInput.getCompanyCode().toUpperCase());
				service.add(restParam.getServiceParam(), contracts);
				status = true;
			} else {
				throw new RestServiceException(new ErrorDetails("Invalid Data", HttpStatus.BAD_REQUEST));
			}
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;

	}

	private boolean validateProducerContractAdd(RestServiceParam restParam,
			ProducerContractAddInput producerContractInput, String producerId) {
		boolean isValidData = true;
		if (producerContractInput.getContract().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field Contract ", HttpStatus.BAD_REQUEST));
		} 
		
		if (!producerContractInput.getContract().trim().equals("")) {
			String companyCode = producerContractInput.getCompanyCode();
			restParam.getUserContext().setCompanyCode(companyCode);
			if (!validateFieldValueFromAVM(restParam.getUserContext(), ProducerContractAddInput.class, "Contract",
					producerContractInput.getContract())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Contract Type Code", HttpStatus.BAD_REQUEST));
			}
		}
		
		if (producerContractInput.getCompanyCode().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field Company Code ", HttpStatus.BAD_REQUEST));
		} 

		if (producerContractInput.getEffectiveDate().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field Effective Date ", HttpStatus.BAD_REQUEST));
		}else if(!compareDate(producerContractInput.getEffectiveDate())) {
			throw new RestServiceException(
					new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
		}

		if (producerContractInput.getVestingOverridesInput().getVestingRules().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field Vesting Rules ", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), Contracts.class, "VestingRule",
				producerContractInput.getVestingOverridesInput().getVestingRules())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Vesting Rule", HttpStatus.BAD_REQUEST));
		}

		if (!producerContractInput.getContract().trim().equals("")) {
			contractList = fetchContract(restParam, producerContractInput, producerId);
			for (int i = 0; i < contractList.size(); i++) {
				ContractModel contract = (ContractModel) contractList.get(i);
				if (producerContractInput.getContract().equalsIgnoreCase(contract.getContractType())) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("C126 This type of Contract already exists", HttpStatus.BAD_REQUEST));
				}
			}
		}

		if (!producerContractInput.getVestingOverridesInput().getCommVestingCode().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), Contracts.class, "CommissionVestingCode",
					producerContractInput.getVestingOverridesInput().getCommVestingCode())) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid Commission Vesting Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerContractInput.getVestingOverridesInput().getAssetBasedCommission().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), Contracts.class, "AbcVestingCode",
					producerContractInput.getVestingOverridesInput().getAssetBasedCommission())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid ABC Vesting Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerContractInput.getVestingOverridesInput().getExpenseAllowance().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), Contracts.class, "ExpAllowanceVestingCode",
					producerContractInput.getVestingOverridesInput().getExpenseAllowance())) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid Expense Vesting Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerContractInput.getVestingOverridesInput().getServiceFees().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), Contracts.class, "ServiceFeeVestingCode",
					producerContractInput.getVestingOverridesInput().getServiceFees())) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid Service Fee Vesting Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (producerContractInput.getVestingOverridesInput().getCommVestingCode() != null
				&& !producerContractInput.getVestingOverridesInput().getCommVestingCode().trim().equals("")
				&& !producerContractInput.getVestingOverridesInput().getCommVestingCode().equalsIgnoreCase("N")
				&& producerContractInput.getVestingOverridesInput().getCommissionDuration() != null
				&& producerContractInput.getVestingOverridesInput().getCommissionDuration().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails(
					"Please Enter a valid value for Commission Vesting Duration", HttpStatus.BAD_REQUEST));
		}

		if (producerContractInput.getVestingOverridesInput().getServiceFees() != null
				&& !producerContractInput.getVestingOverridesInput().getServiceFees().trim().equals("")
				&& !producerContractInput.getVestingOverridesInput().getServiceFees().equalsIgnoreCase("N")
				&& producerContractInput.getVestingOverridesInput().getServiceFeesDuration() != null
				&& producerContractInput.getVestingOverridesInput().getServiceFeesDuration().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails(
					"Please Enter a valid value for Service Fee Vesting Duration", HttpStatus.BAD_REQUEST));
		}

		if (producerContractInput.getVestingOverridesInput().getExpenseAllowance() != null
				&& !producerContractInput.getVestingOverridesInput().getExpenseAllowance().trim().equals("")
				&& !producerContractInput.getVestingOverridesInput().getExpenseAllowance().equalsIgnoreCase("N")
				&& producerContractInput.getVestingOverridesInput().getExpenseAllowanceDuration() != null
				&& producerContractInput.getVestingOverridesInput().getExpenseAllowanceDuration().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails(
					"Please Enter a valid value for Expense Allowance Vesting Duration", HttpStatus.BAD_REQUEST));
		}

		if (producerContractInput.getVestingOverridesInput().getAssetBasedCommission() != null
				&& !producerContractInput.getVestingOverridesInput().getAssetBasedCommission().trim().equals("")
				&& !producerContractInput.getVestingOverridesInput().getAssetBasedCommission().equalsIgnoreCase("N")
				&& producerContractInput.getVestingOverridesInput().getAssetBasedCommissionDuration() != null
				&& producerContractInput.getVestingOverridesInput().getAssetBasedCommissionDuration().trim()
						.equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Please Enter a valid value for ABC Vesting Duration", HttpStatus.BAD_REQUEST));
		}

		if (producerContractInput.getVestingOverridesInput().getCommissionDuration() != null
				&& !producerContractInput.getVestingOverridesInput().getCommissionDuration().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), VestingOverridesInput.class,
					"CommissionDuration", producerContractInput.getVestingOverridesInput().getCommissionDuration())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Comm Duration", HttpStatus.BAD_REQUEST));
			}
		}

		if (producerContractInput.getVestingOverridesInput().getExpenseAllowanceDuration() != null
				&& !producerContractInput.getVestingOverridesInput().getExpenseAllowanceDuration()
						.equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), VestingOverridesInput.class,
					"ExpenseAllowanceDuration",
					producerContractInput.getVestingOverridesInput().getExpenseAllowanceDuration())) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid Expense Allowance Duration", HttpStatus.BAD_REQUEST));
			}
		}

		if (producerContractInput.getVestingOverridesInput().getServiceFeesDuration() != null
				&& !producerContractInput.getVestingOverridesInput().getServiceFeesDuration().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), VestingOverridesInput.class,
					"ServiceFeesDuration", producerContractInput.getVestingOverridesInput().getServiceFeesDuration())) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid Service Fee Duration", HttpStatus.BAD_REQUEST));
			}
		}

		if (producerContractInput.getVestingOverridesInput().getAssetBasedCommissionDuration() != null
				&& !producerContractInput.getVestingOverridesInput().getAssetBasedCommissionDuration()
						.equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), VestingOverridesInput.class,
					"AssetBasedCommissionDuration",
					producerContractInput.getVestingOverridesInput().getAssetBasedCommissionDuration())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid ABC Duration", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerContractInput.getVestingOverridesInput().getVestingRules().equalsIgnoreCase("4")) {
			if (producerContractInput.getVestingOverridesInput().getCommVestingCode() != null
					&& !producerContractInput.getVestingOverridesInput().getCommVestingCode().trim().equals("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Comm Vesting Code is not required", HttpStatus.BAD_REQUEST));
			}

			else if (producerContractInput.getVestingOverridesInput().getExpenseAllowance() != null
					&& !producerContractInput.getVestingOverridesInput().getExpenseAllowance().trim().equals("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Expense Allowance Code is not required", HttpStatus.BAD_REQUEST));
			} else if (producerContractInput.getVestingOverridesInput().getServiceFees() != null
					&& !producerContractInput.getVestingOverridesInput().getServiceFees().trim().equals("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Service Fees Code is not required", HttpStatus.BAD_REQUEST));
			} else if (producerContractInput.getVestingOverridesInput().getAssetBasedCommission() != null
					&& !producerContractInput.getVestingOverridesInput().getAssetBasedCommission().trim().equals("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("ABC Commission Code is not required", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerContractInput.getAssetBasedCommissionInput().getAbcQualifier().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), Contracts.class, "AbcQualifier",
					producerContractInput.getAssetBasedCommissionInput().getAbcQualifier())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid ABC Qualifier", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerContractInput.getAssetBasedCommissionInput().getAbcQualifier().equalsIgnoreCase("C")) {
			if (!producerContractInput.getAssetBasedCommissionInput().getNumberOfMonths().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid value entered for No Of Months", HttpStatus.BAD_REQUEST));
			}
		} else {
			if (producerContractInput.getAssetBasedCommissionInput().getNumberOfMonths().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field No Of Months", HttpStatus.BAD_REQUEST));
			}
		}

		if (producerContractInput.getAssetBasedCommissionInput().getAbcQualifier().equalsIgnoreCase("C")) {
			if (!producerContractInput.getAssetBasedCommissionInput().getNumberOfMonths().equalsIgnoreCase("")) {
				if (!validateFieldValueFromAVM(restParam.getUserContext(), AssetBasedCommissionInput.class, "NumberOfMonths",
						producerContractInput.getAssetBasedCommissionInput().getNumberOfMonths())) {
					isValidData = false;
					throw new RestServiceException(new ErrorDetails("The No Of Months must be 01 - 99", HttpStatus.BAD_REQUEST));
				}
			}

		}
		
		if (!producerContractInput.getAssetBasedCommissionInput().getAbcQualifier().equalsIgnoreCase("P")) {
			if (!producerContractInput.getAssetBasedCommissionInput().getNumberOfYears().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid value entered for No Of Years", HttpStatus.BAD_REQUEST));
			}
		} else {
			if (producerContractInput.getAssetBasedCommissionInput().getNumberOfYears().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field No Of Years", HttpStatus.BAD_REQUEST));
			}
		}

		if (producerContractInput.getAssetBasedCommissionInput().getAbcQualifier().equalsIgnoreCase("P")) {
			if (!producerContractInput.getAssetBasedCommissionInput().getNumberOfYears().equalsIgnoreCase("")) {
				if (!validateFieldValueFromAVM(restParam.getUserContext(), AssetBasedCommissionInput.class, "NumberOfYears",
						producerContractInput.getAssetBasedCommissionInput().getNumberOfYears())) {
					isValidData = false;
					throw new RestServiceException(new ErrorDetails("The No Of Years must be 01 - 99", HttpStatus.BAD_REQUEST));
				}
			}
		}

		return isValidData;
	}

	

	private List<ContractModel> fetchContract(RestServiceParam restParam,
			ProducerContractAddInput producerContractInput, String producerId) {
		try {

			ContractModel contModel = (ContractModel) getBean("contractModel");
			contModel.init(restParam.getUserContext());
			contModel.setCompanyCode(producerContractInput.getCompanyCode());
			contModel.setAgentId(producerId);
			contractList = (List<ContractModel>) service.selectListFromCONTRACT(restParam.getUserContext(), contModel);

		} catch (BusinessException e) {
			throw new InternalServerErrorException(e);
		} catch (Exception e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			throw new InternalServerErrorException(message);
		}
		return contractList;
	}

	private Contracts buildInputData(RestServiceParam param, ProducerContractAddInput producerContractInput,
			String producerId) throws BusinessException {
		Contracts contracts = (Contracts) getBean("contracts");
		contracts.setCompanyCode(producerContractInput.getCompanyCode());
		contracts.setAgentId(producerId);
		contracts.setContractType(producerContractInput.getContract());
		contracts.setTemplateInd("N");
		contracts.setStatusCode("A");
		contracts.setTemplateId(producerContractInput.getTemplateId());
		try {
			contracts.setEffectiveDate(RestDateHelper.toDate(producerContractInput.getEffectiveDate()));
		} catch (BusinessObjectException | ParseException e) {
			e.printStackTrace();
		}
		contracts.setVestingRule(producerContractInput.getVestingOverridesInput().getVestingRules());
		contracts.setAbcQualifier(producerContractInput.getAssetBasedCommissionInput().getAbcQualifier());
		
		if (producerContractInput.getVestingOverridesInput().getCommVestingCode() == null
				|| producerContractInput.getVestingOverridesInput().getCommVestingCode().trim().equals("")) {
			contracts.setCommissionVestingCode("N");
		} else {
			contracts.setCommissionVestingCode(producerContractInput.getVestingOverridesInput().getCommVestingCode());
		}

		if (producerContractInput.getVestingOverridesInput().getServiceFees() == null
				|| producerContractInput.getVestingOverridesInput().getServiceFees().trim().equals("")) {
			contracts.setServiceFeeVestingCode("N");
		} else {
			contracts.setServiceFeeVestingCode(producerContractInput.getVestingOverridesInput().getServiceFees());
		}

		if (producerContractInput.getVestingOverridesInput().getExpenseAllowance() == null
				|| producerContractInput.getVestingOverridesInput().getExpenseAllowance().trim().equals("")) {
			contracts.setExpAllowanceVestingCode("N");
		} else {
			contracts
					.setExpAllowanceVestingCode(producerContractInput.getVestingOverridesInput().getExpenseAllowance());
		}

		if (producerContractInput.getVestingOverridesInput().getAssetBasedCommission() == null
				|| producerContractInput.getVestingOverridesInput().getAssetBasedCommission().trim().equals("")) {
			contracts.setAbcVestingCode("N");
		} else {
			contracts.setAbcVestingCode(producerContractInput.getVestingOverridesInput().getAssetBasedCommission());
		}

		if (producerContractInput.getVestingOverridesInput().getCommVestingCode().equalsIgnoreCase("N")
				|| producerContractInput.getVestingOverridesInput().getCommVestingCode().equalsIgnoreCase("")) {
			contracts.setCommissionVestingDuration(new Long("00"));
		} else
			contracts.setCommissionVestingDuration(
					Long.valueOf(producerContractInput.getVestingOverridesInput().getCommissionDuration()));

		if (producerContractInput.getVestingOverridesInput().getServiceFees().equalsIgnoreCase("N")
				|| producerContractInput.getVestingOverridesInput().getServiceFees().equalsIgnoreCase("")) {
			contracts.setServiceFeeVestingDuration(new Long("00"));
		} else {
			contracts.setServiceFeeVestingDuration(
					Long.valueOf(producerContractInput.getVestingOverridesInput().getServiceFeesDuration()));
		}

		if (producerContractInput.getVestingOverridesInput().getExpenseAllowance().equalsIgnoreCase("N")
				|| producerContractInput.getVestingOverridesInput().getExpenseAllowance().equalsIgnoreCase("")) {
			contracts.setExpAllowanceVestingDuration(new Long("00"));
		} else
			contracts.setExpAllowanceVestingDuration(
					Long.valueOf(producerContractInput.getVestingOverridesInput().getExpenseAllowanceDuration()));

		if (producerContractInput.getVestingOverridesInput().getAssetBasedCommission().equalsIgnoreCase("N")
				|| producerContractInput.getVestingOverridesInput().getAssetBasedCommission().equalsIgnoreCase("")) {
			contracts.setAbcVestingDuration(new Long("00"));
		} else
			contracts.setAbcVestingDuration(
					Long.valueOf(producerContractInput.getVestingOverridesInput().getAssetBasedCommissionDuration()));

		if (producerContractInput.getAssetBasedCommissionInput().getAbcQualifier().equals("N")
				|| producerContractInput.getAssetBasedCommissionInput().getAbcQualifier().equals("I")) {
			contracts.setAbcFactor(new Long(0));
		}

		contracts.setAbcQualifier(producerContractInput.getAssetBasedCommissionInput().getAbcQualifier());
		if (producerContractInput.getAssetBasedCommissionInput().getAbcQualifier().equalsIgnoreCase("C")) {
			contracts.setAbcFactor(
					Long.valueOf(producerContractInput.getAssetBasedCommissionInput().getNumberOfMonths()));
		}

		if (producerContractInput.getAssetBasedCommissionInput().getAbcQualifier().equalsIgnoreCase("P"))
			contracts.setAbcFactor(
					Long.valueOf(producerContractInput.getAssetBasedCommissionInput().getNumberOfYears()));

		return contracts;
	}
	
	public boolean compareDate(String date) {
		try {
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
			Date dateStart = dateFormat.parse("1900-01-01");
			Date dateEnd = dateFormat.parse("9999-12-31");
			if (date != null) {
				Date enteredDate = dateFormat.parse(date);
				if (enteredDate.after(dateStart) && enteredDate.before(dateEnd))
					return true;
				else
					return false;

			}
		} catch (ParseException e) {
			throw new RestServiceException(new ErrorDetails("Please enter valid Date format", HttpStatus.BAD_REQUEST));
		}
		return false;
	}
	
	
	@Override
	public boolean deleteContract(RestServiceParam restParam, String decryptedCompanyCode, String decryptedProducerId,
			ProducerContractDeleteInput contractDeleteInput) throws ServiceManagerException, BusinessException {
		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = restParam.getUserContext();
		restParam.getUserContext().setCompanyCode(decryptedCompanyCode);
		boolean status = false;
		try {
			contractList.clear();
			ContractModel contModel = (ContractModel) getBean("contractModel");
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			contModel.init(restParam.getUserContext());
			contModel.setCompanyCode(decryptedCompanyCode);
			contModel.setAgentId(decryptedProducerId);
			contractList = (List<ContractModel>) service.selectListFromCONTRACT(restParam.getUserContext(), contModel);
			for (int i = 0; i < contractList.size(); i++) {
				ContractModel contract = (ContractModel) contractList.get(i);
				if (contractDeleteInput.getContractType().equalsIgnoreCase(contract.getContractType())) {
					inquiryRequest.setPplusTermDate(contract.getTerminationDte());
					break;
				}
			}

			inquiryRequest.init(userContext);
			inquiryRequest.setCompanyCode(decryptedCompanyCode);
			inquiryRequest.setAgentId(decryptedProducerId);
			if (contractDeleteInput.getContractType().trim().equals("")) {
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field Contract ", HttpStatus.BAD_REQUEST));
			} else if (!validateFieldValueFromAVM(restParam.getUserContext(), ProducerContractAddInput.class,
					"Contract", contractDeleteInput.getContractType())) {
				throw new RestServiceException(new ErrorDetails("Invalid Contract Type Code", HttpStatus.BAD_REQUEST));
			}

			inquiryRequest.setContractType(contractDeleteInput.getContractType());

			Contracts contracts = (Contracts) service.inquireContract(param, inquiryRequest);
			if (contracts != null) {
				param.getUserContext().setCompanyCode(contracts.getCompanyCode().toUpperCase());
				service.delete(param, contracts);
				status = true;
			}
			return status;

		} finally {
			userContext.setProductCode(null);
		}
	}
	
	public ContractResponse getProducerContractData(RestServiceParam restParam, String companyCode, String producerId)
			throws BusinessException {
		ContractResponse contractResponse = null;
		ContractModel contModel = (ContractModel) coreService.getBean("contractModel");
		contModel.init(restParam.getUserContext());
		contModel.setCompanyCode(companyCode);
		contModel.setAgentId(producerId);
		contractList = (List<ContractModel>) service.selectListFromCONTRACT(restParam.getUserContext(), contModel);
		contractResponse = buildData(contractList);

		return contractResponse;
	}

	private ContractResponse buildData(List<ContractModel> contractList) {
		ContractResponse contractResponse = new ContractResponse();
		List<ProducerContract> contractList1 = new ArrayList<ProducerContract>();
		for (ContractModel contractModel : contractList) {
			ProducerContract contractRecord = new ProducerContract();
			contractRecord.setContract(contractModel.getContractType());
			contractRecord.setCompanyCode(contractModel.getCompanyCode());
			contractRecord.setEffectiveDate(contractModel.getEffectiveDte());
			contractRecord.setLastChangeDte(contractModel.getLastChangeDte());
			contractRecord.setLastChangeOper(contractModel.getLastChgOperator());
			contractRecord.setTemplateId(contractModel.getTemplateId());
			contractRecord.setAgentId(contractModel.getAgentId());

			VestingOverridesInput vestingOverridesInput = new VestingOverridesInput();
			vestingOverridesInput.setCommVestingCode(contractModel.getCommVestingCode());
			vestingOverridesInput.setExpenseAllowance(contractModel.getExpAllowVestCde());
			vestingOverridesInput.setServiceFees(contractModel.getServFeeVestCde());
			vestingOverridesInput.setAssetBasedCommission(contractModel.getAbcVestingCode());
			if (contractModel.getCommVestingDur() < 10)
				vestingOverridesInput.setCommissionDuration("0" + contractModel.getCommVestingDur().toString());
			else
				vestingOverridesInput.setCommissionDuration(contractModel.getCommVestingDur().toString());

			if (contractModel.getExpAllowVestDur() < 10)
				vestingOverridesInput.setExpenseAllowanceDuration("0" + contractModel.getExpAllowVestDur().toString());
			else
				vestingOverridesInput.setExpenseAllowanceDuration(contractModel.getExpAllowVestDur().toString());

			if (contractModel.getServFeeVestDur() < 10)
				vestingOverridesInput.setServiceFeesDuration("0" + contractModel.getServFeeVestDur().toString());
			else
				vestingOverridesInput.setServiceFeesDuration(contractModel.getServFeeVestDur().toString());

			if (contractModel.getAbcVestingDur() < 10)
				vestingOverridesInput
						.setAssetBasedCommissionDuration("0" + contractModel.getAbcVestingDur().toString());
			else
				vestingOverridesInput.setAssetBasedCommissionDuration(contractModel.getAbcVestingDur().toString());

			vestingOverridesInput.setVestingRules(contractModel.getVestingRule());
			contractRecord.setVestingOverridesInput(vestingOverridesInput);

			AssetBasedCommissionInput assetBasedCommissionInput = new AssetBasedCommissionInput();
			assetBasedCommissionInput.setAbcQualifier(contractModel.getAbcQualifier());
			if (contractModel.getAbcQualifier().equalsIgnoreCase("C")) {
				if (contractModel.getAbcFactor() < 10)
					assetBasedCommissionInput.setNumberOfMonths("0" + contractModel.getAbcFactor().toString());
				else
					assetBasedCommissionInput.setNumberOfMonths(contractModel.getAbcFactor().toString());
			} else if (contractModel.getAbcQualifier().equalsIgnoreCase("P")) {
				if (contractModel.getAbcFactor() < 10)
					assetBasedCommissionInput.setNumberOfYears("0" + contractModel.getAbcFactor().toString());
				else
					assetBasedCommissionInput.setNumberOfYears(contractModel.getAbcFactor().toString());
			}

			contractRecord.setAssetBasedCommissionInput(assetBasedCommissionInput);

			contractList1.add(contractRecord);
		}
		contractResponse.setContractList(contractList1);
		return contractResponse;
	}
	
	@Override
	public boolean updateProducerContractRecord(RestServiceParam restParam,
			ProducerContractUpdate producerContractUpdate, String companyCode, String producerId)
			throws BusinessException {
		Contracts contracts = (Contracts) getBean("contracts");
		boolean status = false;
		try {
			if (validateProducerContractUpdate(restParam, producerContractUpdate, producerId)) {

				contracts = buildUpdateData(restParam, producerContractUpdate, producerId);
				restParam.getUserContext().setCompanyCode(producerContractUpdate.getCompanyCode().toUpperCase());
				service.update(restParam.getServiceParam(), contracts);
				status = true;
			} else {
				throw new RestServiceException(new ErrorDetails("Invalid Data", HttpStatus.BAD_REQUEST));
			}
		} finally {
			restParam.getUserContext().setProductCode(null);
		}
		return status;

	}

	private boolean validateProducerContractUpdate(RestServiceParam restParam,
			ProducerContractUpdate producerContractUpdate, String producerId) {
		boolean isValidData = true;
		if (producerContractUpdate.getContract().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field Contract ", HttpStatus.BAD_REQUEST));
		}

		if (!producerContractUpdate.getContract().trim().equals("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), ProducerContractAddInput.class, "Contract",
					producerContractUpdate.getContract())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Contract Type Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (producerContractUpdate.getCompanyCode().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field Company Code ", HttpStatus.BAD_REQUEST));
		}

		if (producerContractUpdate.getEffectiveDate().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field Effective Date ", HttpStatus.BAD_REQUEST));
		} else if (!compareDate(producerContractUpdate.getEffectiveDate())) {
			throw new RestServiceException(
					new ErrorDetails("Date must be between 01/01/1900 and 12/31/9999", HttpStatus.BAD_REQUEST));
		}

		if (producerContractUpdate.getVestingOverridesUpdate().getVestingRules().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Missing value in the field Vesting Rules ", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), Contracts.class, "VestingRule",
				producerContractUpdate.getVestingOverridesUpdate().getVestingRules())) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails("Invalid Vesting Rule", HttpStatus.BAD_REQUEST));
		}

		if (!producerContractUpdate.getContract().trim().equals("")) {
			contractList = fetchContractUpdate(restParam, producerContractUpdate, producerId);
			boolean isExist = true;
			if (contractList.size() > 0) {
				for (int i = 0; i < contractList.size(); i++) {
					ContractModel contract = (ContractModel) contractList.get(i);
					if (producerContractUpdate.getContract().equalsIgnoreCase(contract.getContractType())) {
						isExist = false;
						break;
					}
				}
				if (isExist) {
					isValidData = false;
					throw new RestServiceException(new ErrorDetails("Contract does not exist", HttpStatus.BAD_REQUEST));
				}
			}
		}

		if (!producerContractUpdate.getVestingOverridesUpdate().getCommVestingCode().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), Contracts.class, "CommissionVestingCode",
					producerContractUpdate.getVestingOverridesUpdate().getCommVestingCode())) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid Commission Vesting Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerContractUpdate.getVestingOverridesUpdate().getAssetBasedCommission().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), Contracts.class, "AbcVestingCode",
					producerContractUpdate.getVestingOverridesUpdate().getAssetBasedCommission())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid ABC Vesting Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerContractUpdate.getVestingOverridesUpdate().getExpenseAllowance().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), Contracts.class, "ExpAllowanceVestingCode",
					producerContractUpdate.getVestingOverridesUpdate().getExpenseAllowance())) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid Expense Vesting Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerContractUpdate.getVestingOverridesUpdate().getServiceFees().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), Contracts.class, "ServiceFeeVestingCode",
					producerContractUpdate.getVestingOverridesUpdate().getServiceFees())) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid Service Fee Vesting Code", HttpStatus.BAD_REQUEST));
			}
		}

		if (producerContractUpdate.getVestingOverridesUpdate().getCommVestingCode() != null
				&& !producerContractUpdate.getVestingOverridesUpdate().getCommVestingCode().trim().equals("")
				&& !producerContractUpdate.getVestingOverridesUpdate().getCommVestingCode().equalsIgnoreCase("N")
				&& producerContractUpdate.getVestingOverridesUpdate().getCommissionDuration() != null
				&& producerContractUpdate.getVestingOverridesUpdate().getCommissionDuration().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails(
					"Please Enter a valid value for Commission Vesting Duration", HttpStatus.BAD_REQUEST));
		}

		if (producerContractUpdate.getVestingOverridesUpdate().getServiceFees() != null
				&& !producerContractUpdate.getVestingOverridesUpdate().getServiceFees().trim().equals("")
				&& !producerContractUpdate.getVestingOverridesUpdate().getServiceFees().equalsIgnoreCase("N")
				&& producerContractUpdate.getVestingOverridesUpdate().getServiceFeesDuration() != null
				&& producerContractUpdate.getVestingOverridesUpdate().getServiceFeesDuration().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails(
					"Please Enter a valid value for Service Fee Vesting Duration", HttpStatus.BAD_REQUEST));
		}

		if (producerContractUpdate.getVestingOverridesUpdate().getExpenseAllowance() != null
				&& !producerContractUpdate.getVestingOverridesUpdate().getExpenseAllowance().trim().equals("")
				&& !producerContractUpdate.getVestingOverridesUpdate().getExpenseAllowance().equalsIgnoreCase("N")
				&& producerContractUpdate.getVestingOverridesUpdate().getExpenseAllowanceDuration() != null
				&& producerContractUpdate.getVestingOverridesUpdate().getExpenseAllowanceDuration().trim().equals("")) {
			isValidData = false;
			throw new RestServiceException(new ErrorDetails(
					"Please Enter a valid value for Expense Allowance Vesting Duration", HttpStatus.BAD_REQUEST));
		}

		if (producerContractUpdate.getVestingOverridesUpdate().getAssetBasedCommission() != null
				&& !producerContractUpdate.getVestingOverridesUpdate().getAssetBasedCommission().trim().equals("")
				&& !producerContractUpdate.getVestingOverridesUpdate().getAssetBasedCommission().equalsIgnoreCase("N")
				&& producerContractUpdate.getVestingOverridesUpdate().getAssetBasedCommissionDuration() != null
				&& producerContractUpdate.getVestingOverridesUpdate().getAssetBasedCommissionDuration().trim()
						.equals("")) {
			isValidData = false;
			throw new RestServiceException(
					new ErrorDetails("Please Enter a valid value for ABC Vesting Duration", HttpStatus.BAD_REQUEST));
		}

		if (producerContractUpdate.getVestingOverridesUpdate().getCommissionDuration() != null
				&& !producerContractUpdate.getVestingOverridesUpdate().getCommissionDuration().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), VestingOverridesInput.class,
					"CommissionDuration", producerContractUpdate.getVestingOverridesUpdate().getCommissionDuration())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid Comm Duration", HttpStatus.BAD_REQUEST));
			}
		}

		if (producerContractUpdate.getVestingOverridesUpdate().getExpenseAllowanceDuration() != null
				&& !producerContractUpdate.getVestingOverridesUpdate().getExpenseAllowanceDuration()
						.equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), VestingOverridesInput.class,
					"ExpenseAllowanceDuration",
					producerContractUpdate.getVestingOverridesUpdate().getExpenseAllowanceDuration())) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid Expense Allowance Duration", HttpStatus.BAD_REQUEST));
			}
		}

		if (producerContractUpdate.getVestingOverridesUpdate().getServiceFeesDuration() != null
				&& !producerContractUpdate.getVestingOverridesUpdate().getServiceFeesDuration().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), VestingOverridesInput.class,
					"ServiceFeesDuration",
					producerContractUpdate.getVestingOverridesUpdate().getServiceFeesDuration())) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid Service Fee Duration", HttpStatus.BAD_REQUEST));
			}
		}

		if (producerContractUpdate.getVestingOverridesUpdate().getAssetBasedCommissionDuration() != null
				&& !producerContractUpdate.getVestingOverridesUpdate().getAssetBasedCommissionDuration()
						.equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), VestingOverridesInput.class,
					"AssetBasedCommissionDuration",
					producerContractUpdate.getVestingOverridesUpdate().getAssetBasedCommissionDuration())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid ABC Duration", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerContractUpdate.getVestingOverridesUpdate().getVestingRules().equalsIgnoreCase("4")) {
			if (producerContractUpdate.getVestingOverridesUpdate().getCommVestingCode() != null
					&& !producerContractUpdate.getVestingOverridesUpdate().getCommVestingCode().trim().equals("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Comm Vesting Code is not required", HttpStatus.BAD_REQUEST));
			}

			else if (producerContractUpdate.getVestingOverridesUpdate().getExpenseAllowance() != null
					&& !producerContractUpdate.getVestingOverridesUpdate().getExpenseAllowance().trim().equals("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Expense Allowance Code is not required", HttpStatus.BAD_REQUEST));
			} else if (producerContractUpdate.getVestingOverridesUpdate().getServiceFees() != null
					&& !producerContractUpdate.getVestingOverridesUpdate().getServiceFees().trim().equals("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Service Fees Code is not required", HttpStatus.BAD_REQUEST));
			} else if (producerContractUpdate.getVestingOverridesUpdate().getAssetBasedCommission() != null
					&& !producerContractUpdate.getVestingOverridesUpdate().getAssetBasedCommission().trim()
							.equals("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("ABC Commission Code is not required", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerContractUpdate.getAssetBasedCommissionUpdate().getAbcQualifier().equalsIgnoreCase("")) {
			if (!validateFieldValueFromAVM(restParam.getUserContext(), Contracts.class, "AbcQualifier",
					producerContractUpdate.getAssetBasedCommissionUpdate().getAbcQualifier())) {
				isValidData = false;
				throw new RestServiceException(new ErrorDetails("Invalid ABC Qualifier", HttpStatus.BAD_REQUEST));
			}
		}

		if (!producerContractUpdate.getAssetBasedCommissionUpdate().getAbcQualifier().equalsIgnoreCase("C")) {
			if (!producerContractUpdate.getAssetBasedCommissionUpdate().getNumberOfMonths().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid value entered for No Of Months", HttpStatus.BAD_REQUEST));
			}
		} else {
			if (producerContractUpdate.getAssetBasedCommissionUpdate().getNumberOfMonths().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field No Of Months", HttpStatus.BAD_REQUEST));
			}
		}

		if (producerContractUpdate.getAssetBasedCommissionUpdate().getAbcQualifier().equalsIgnoreCase("C")) {
			if (!producerContractUpdate.getAssetBasedCommissionUpdate().getNumberOfMonths().equalsIgnoreCase("")) {
				if (!validateFieldValueFromAVM(restParam.getUserContext(), AssetBasedCommissionInput.class,
						"NumberOfMonths", producerContractUpdate.getAssetBasedCommissionUpdate().getNumberOfMonths())) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("The No Of Months must be 01 - 99", HttpStatus.BAD_REQUEST));
				}
			}

		}

		if (!producerContractUpdate.getAssetBasedCommissionUpdate().getAbcQualifier().equalsIgnoreCase("P")) {
			if (!producerContractUpdate.getAssetBasedCommissionUpdate().getNumberOfYears().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Invalid value entered for No Of Years", HttpStatus.BAD_REQUEST));
			}
		} else {
			if (producerContractUpdate.getAssetBasedCommissionUpdate().getNumberOfYears().equalsIgnoreCase("")) {
				isValidData = false;
				throw new RestServiceException(
						new ErrorDetails("Missing value in the field No Of Years", HttpStatus.BAD_REQUEST));
			}
		}

		if (producerContractUpdate.getAssetBasedCommissionUpdate().getAbcQualifier().equalsIgnoreCase("P")) {
			if (!producerContractUpdate.getAssetBasedCommissionUpdate().getNumberOfYears().equalsIgnoreCase("")) {
				if (!validateFieldValueFromAVM(restParam.getUserContext(), AssetBasedCommissionInput.class,
						"NumberOfYears", producerContractUpdate.getAssetBasedCommissionUpdate().getNumberOfYears())) {
					isValidData = false;
					throw new RestServiceException(
							new ErrorDetails("The No Of Years must be 01 - 99", HttpStatus.BAD_REQUEST));
				}
			}
		}

		return isValidData;
	}

	private Contracts buildUpdateData(RestServiceParam param, ProducerContractUpdate producerContractUpdate,
			String decryptedProducerId) throws BusinessException {
		Contracts contracts = (Contracts) getBean("contracts");
		contracts.setCompanyCode(producerContractUpdate.getCompanyCode());
		contracts.setAgentId(decryptedProducerId);
		contracts.setContractType(producerContractUpdate.getContract());
		contracts.setTemplateInd("N");
		contracts.setStatusCode("A");
		contracts.setTemplateId(producerContractUpdate.getTemplateId());
		try {
			contracts.setEffectiveDate(RestDateHelper.toDate(producerContractUpdate.getEffectiveDate()));
		} catch (BusinessObjectException | ParseException e) {
			e.printStackTrace();
		}
		contracts.setVestingRule(producerContractUpdate.getVestingOverridesUpdate().getVestingRules());
		contracts.setAbcQualifier(producerContractUpdate.getAssetBasedCommissionUpdate().getAbcQualifier());

		if (producerContractUpdate.getVestingOverridesUpdate().getCommVestingCode() == null
				|| producerContractUpdate.getVestingOverridesUpdate().getCommVestingCode().trim().equals("")) {
			contracts.setCommissionVestingCode("N");
		} else {
			contracts.setCommissionVestingCode(producerContractUpdate.getVestingOverridesUpdate().getCommVestingCode());
		}

		if (producerContractUpdate.getVestingOverridesUpdate().getServiceFees() == null
				|| producerContractUpdate.getVestingOverridesUpdate().getServiceFees().trim().equals("")) {
			contracts.setServiceFeeVestingCode("N");
		} else {
			contracts.setServiceFeeVestingCode(producerContractUpdate.getVestingOverridesUpdate().getServiceFees());
		}

		if (producerContractUpdate.getVestingOverridesUpdate().getExpenseAllowance() == null
				|| producerContractUpdate.getVestingOverridesUpdate().getExpenseAllowance().trim().equals("")) {
			contracts.setExpAllowanceVestingCode("N");
		} else {
			contracts.setExpAllowanceVestingCode(
					producerContractUpdate.getVestingOverridesUpdate().getExpenseAllowance());
		}

		if (producerContractUpdate.getVestingOverridesUpdate().getAssetBasedCommission() == null
				|| producerContractUpdate.getVestingOverridesUpdate().getAssetBasedCommission().trim().equals("")) {
			contracts.setAbcVestingCode("N");
		} else {
			contracts.setAbcVestingCode(producerContractUpdate.getVestingOverridesUpdate().getAssetBasedCommission());
		}

		if (producerContractUpdate.getVestingOverridesUpdate().getCommVestingCode().equalsIgnoreCase("N")
				|| producerContractUpdate.getVestingOverridesUpdate().getCommVestingCode().equalsIgnoreCase("")) {
			contracts.setCommissionVestingDuration(new Long("00"));
		} else
			contracts.setCommissionVestingDuration(
					Long.valueOf(producerContractUpdate.getVestingOverridesUpdate().getCommissionDuration()));

		if (producerContractUpdate.getVestingOverridesUpdate().getServiceFees().equalsIgnoreCase("N")
				|| producerContractUpdate.getVestingOverridesUpdate().getServiceFees().equalsIgnoreCase("")) {
			contracts.setServiceFeeVestingDuration(new Long("00"));
		} else {
			contracts.setServiceFeeVestingDuration(
					Long.valueOf(producerContractUpdate.getVestingOverridesUpdate().getServiceFeesDuration()));
		}

		if (producerContractUpdate.getVestingOverridesUpdate().getExpenseAllowance().equalsIgnoreCase("N")
				|| producerContractUpdate.getVestingOverridesUpdate().getExpenseAllowance().equalsIgnoreCase("")) {
			contracts.setExpAllowanceVestingDuration(new Long("00"));
		} else
			contracts.setExpAllowanceVestingDuration(
					Long.valueOf(producerContractUpdate.getVestingOverridesUpdate().getExpenseAllowanceDuration()));

		if (producerContractUpdate.getVestingOverridesUpdate().getAssetBasedCommission().equalsIgnoreCase("N")
				|| producerContractUpdate.getVestingOverridesUpdate().getAssetBasedCommission().equalsIgnoreCase("")) {
			contracts.setAbcVestingDuration(new Long("00"));
		} else
			contracts.setAbcVestingDuration(
					Long.valueOf(producerContractUpdate.getVestingOverridesUpdate().getAssetBasedCommissionDuration()));

		if (producerContractUpdate.getAssetBasedCommissionUpdate().getAbcQualifier().equals("N")
				|| producerContractUpdate.getAssetBasedCommissionUpdate().getAbcQualifier().equals("I")) {
			contracts.setAbcFactor(new Long(0));
		}

		contracts.setAbcQualifier(producerContractUpdate.getAssetBasedCommissionUpdate().getAbcQualifier());
		if (producerContractUpdate.getAssetBasedCommissionUpdate().getAbcQualifier().equalsIgnoreCase("C")) {
			contracts.setAbcFactor(
					Long.valueOf(producerContractUpdate.getAssetBasedCommissionUpdate().getNumberOfMonths()));
		}

		if (producerContractUpdate.getAssetBasedCommissionUpdate().getAbcQualifier().equalsIgnoreCase("P"))
			contracts.setAbcFactor(
					Long.valueOf(producerContractUpdate.getAssetBasedCommissionUpdate().getNumberOfYears()));

		if (contractList.size() > 0) {
			for (int i = 0; i < contractList.size(); i++) {
				ContractModel contract = (ContractModel) contractList.get(i);
				if (producerContractUpdate.getContract().equalsIgnoreCase(contract.getContractType())) {
					contracts.setTimeStamp(format(contract.getTimeStamp(), contract.getTimeStamp().getNanos()));
				}
			}
		}
		return contracts;
	}

	private List<ContractModel> fetchContractUpdate(RestServiceParam restParam,
			ProducerContractUpdate producerContractUpdate, String producerId) {
		try {

			ContractModel contModel = (ContractModel) getBean("contractModel");
			contModel.init(restParam.getUserContext());
			contModel.setCompanyCode(producerContractUpdate.getCompanyCode());
			contModel.setAgentId(producerId);
			contractList = (List<ContractModel>) service.selectListFromCONTRACT(restParam.getUserContext(), contModel);

		} catch (BusinessException e) {
			throw new InternalServerErrorException(e);
		} catch (Exception e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			throw new InternalServerErrorException(message);
		}
		return contractList;
	}

	private String format(Date date, int nanos) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd-HH.mm.ss");
		String[] zeroes = { "0", "0", "0", "0", "0", "0" };
		String zeroesString = "";
		char[] nanoSec = (date.toString().substring(date.toString().lastIndexOf(".") + 1)).toCharArray();

		for (int i = 0; i < nanoSec.length; i++)
			zeroes[i] = (nanoSec[i] + "").trim();

		for (int i = 0; i < zeroes.length; i++)
			zeroesString += zeroes[i];
		return dateFormat.format(date) + "." + zeroesString.trim();
	}
}
