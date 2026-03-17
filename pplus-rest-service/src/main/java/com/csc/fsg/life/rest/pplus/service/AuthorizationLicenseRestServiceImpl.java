package com.csc.fsg.life.rest.pplus.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.avm.RulesManagerAvmImpl;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.config.ApplicationEnvironmentBean;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.ApptModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprModelImpl;
import com.csc.fsg.life.pplus.arch.bo.LicenseLoaModel;
import com.csc.fsg.life.pplus.arch.bo.LicenseModel;
import com.csc.fsg.life.pplus.arch.bo.LicloaModel;
import com.csc.fsg.life.pplus.arch.bo.Tob8oModel;
import com.csc.fsg.life.pplus.arch.bo.TobfoModel;
import com.csc.fsg.life.pplus.arch.service.ProducerAuthorizationLicenseService;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;
import com.csc.fsg.life.pplus.producer.bo.ProducerLicenseLoaSegment;
import com.csc.fsg.life.pplus.producer.bo.ProducerLicenseSegment;
import com.csc.fsg.life.rest.exception.ErrorDetails;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.exception.NotFoundException;
import com.csc.fsg.life.rest.exception.RestServiceException;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.model.License;
import com.csc.fsg.life.rest.pplus.model.LicenseDeleteInput;
import com.csc.fsg.life.rest.pplus.model.LicenseInput;
import com.csc.fsg.life.rest.pplus.model.LicenseLoaInput;
import com.csc.fsg.life.rest.pplus.response.LicenseResponse;
import com.csc.fsg.life.rest.util.RestDateHelper;
import com.csc.fsg.life.rules.IRulesManager;

/* Modifications: ENH1323 */

@Service
public class AuthorizationLicenseRestServiceImpl extends PPlusBaseServiceImpl
		implements AuthorizationLicenseRestService {

	Map<String, String> dropDownValues = new TreeMap<String, String>();
	
	@Autowired
	private ProducerAuthorizationLicenseService producerAuthorizationLicenseService = null;
	
	@Override
	public LicenseResponse getProducerLicenses(RestServiceParam restParam, String companyCode, String producerId)
			throws DataAccessException, BusinessException {

		ServiceParam param = restParam.getServiceParam();
		UserContext userContext = param.getUserContext();
		AprModel request = (AprModelImpl) getBean("aprModel");
		request.setCompanyCode(companyCode);
		request.setAgentId(producerId);
		// try {
		AprModel aprModel = producerAuthorizationLicenseService.inquireAPRByCompanyCodeAgentId(request,
				param.getUserContext());
		if (aprModel == null)
			throw new NotFoundException("APR not found");
		else {
			LicenseLoaModel licLoaReq = (LicenseLoaModel) getBean("licenseLoaModel");

			String masterCompanyCode = aprModel.getMstrCompanyCode();
			String masterAgentId = DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10);

			licLoaReq.setMstrCompanyCode(masterCompanyCode);
			licLoaReq.setMstrAgentId(masterAgentId);
			List<LicenseLoaModel> indexList = null;
			indexList = producerAuthorizationLicenseService.selectListFromLicenseLoa(licLoaReq, userContext);
			if (indexList == null || indexList.size() == 0)
				throw new NotFoundException("License List Details not found");
			else {
				LicenseResponse licenseData = new LicenseResponse();
				licenseData.setLicenseList(new ArrayList<License>());
				for (LicenseLoaModel model : indexList) {
					License license = new License();
						license.setStateCode(model.getStateCode());
						license.setLicenseType(model.getLicenseType());
						license.setLicenseNumber(model.getLicenseNumber());
						license.setCorporateAgentId(model.getCorporateAgentId());
						license.setCountryCode(model.getCountryCode());
						license.setResidentInd(model.getResidentInd());
						license.setLicExpirationDate(model.getLicExpirationDte());
						license.setLicUserArea(model.getUserArea());
						license.setLicLastChangeOperator(model.getLastChgOperator());
						license.setLicLastChangeDate(model.getLastChangeDte());
						license.setLicLOA(model.getLicenseLoa());
						license.setLicLoaStatus(model.getLicenseLoaStatus());
						license.setLicLoaEffectiveDate(model.getLicLoaEffDt());
						license.setLicLoaTermDate(model.getLicLoaTermDt());
						license.setLoaTermReason(model.getTermLoaReason());
						license.setLoaUserArea(model.getLoaUserArea());
						license.setLoaLastChangeDate(model.getLoaLastChangeDte());
						license.setLoaLastChangeOperator(model.getLastChangeOper());
						licenseData.getLicenseList().add(license);
				}
				return licenseData;
			}
		}
	}
	
	@Override
	public boolean addProducerLicenseAndAllLoas(RestServiceParam restParam, LicenseInput license, String companyCode,
			String producerId) throws DataAccessException, BusinessException {
		ServiceParam param = restParam.getServiceParam();
		boolean isAddSuccessful = false;

		AprModel request = (AprModelImpl) getBean("aprModel");
		request.setCompanyCode(companyCode);
		request.setAgentId(producerId);
		AprModel aprModel = producerAuthorizationLicenseService.inquireAPRByCompanyCodeAgentId(request,
				param.getUserContext());
		if (aprModel == null)
			throw new NotFoundException("APR not found");

		try {
			if (license != null) {
				LicenseModel licRequest = validate(restParam, license, aprModel);
				List<LicenseModel> licenseList = producerAuthorizationLicenseService
						.inquireSelectListFromLICENSE(licRequest, param.getUserContext());
				if (licenseList.size() != 0) {
					throw new RestServiceException(
							new ErrorDetails("License Record already exist", HttpStatus.BAD_REQUEST));
				}
				
				if (license.getAction().equals("1")) {
					Map<String, String> loaDropdownRecords = getLicLOADropDownValue(license, restParam);
					ArrayList<String> keyList = new ArrayList<String>(loaDropdownRecords.keySet());
					license.setLoaInputList(buildAllLoas(license, keyList));
					ProducerLicenseSegment producerLicense = buildLicenseInput(restParam, license, aprModel);
					List<ProducerLicenseLoaSegment> producerLicenseLoaList = buildLicenseLoaInput(restParam, license,
							aprModel);
					param.getUserContext().setCompanyCode(companyCode.toUpperCase());
					producerAuthorizationLicenseService.addLicense(param, producerLicense, producerLicenseLoaList);
					isAddSuccessful = true;
				} else if (license.getAction().equals("2")) {
					ProducerLicenseSegment producerLicense = buildLicenseInput(restParam, license, aprModel);
					List<ProducerLicenseLoaSegment> producerLicenseLoaList = buildLicenseLoaInput(restParam, license,
							aprModel);
					param.getUserContext().setCompanyCode(companyCode.toUpperCase());
					producerAuthorizationLicenseService.addLicense(param, producerLicense, producerLicenseLoaList);
					isAddSuccessful = true;
				} else if (license.getAction().equals("7")) {
					ProducerLicenseLoaSegment producerLicenseLoa = buildLoaInput(restParam, license, aprModel);
					param.getUserContext().setCompanyCode(companyCode.toUpperCase());
					producerAuthorizationLicenseService.addLoa(param, producerLicenseLoa);
					isAddSuccessful = true;
				}
			}
		} finally {
			param.getUserContext().setProductCode(null);
		}
		return isAddSuccessful;
	}
	
	private List<LicenseLoaInput> buildAllLoas(LicenseInput license, ArrayList<String> keyList) {
		List<LicenseLoaInput> loaList = new ArrayList<>();
		for (String loa : keyList) {
			LicenseLoaInput loaData = new LicenseLoaInput();
			loaData.setLoaCode(loa);
			loaData.setLicenseStatus(license.getLoaInputList().get(0).getLicenseStatus());
			if (license.getLoaInputList().get(0).getLicenseEffectiveDate() != null)
				loaData.setLicenseEffectiveDate(license.getLoaInputList().get(0).getLicenseEffectiveDate());
			else
				loaData.setLicenseEffectiveDate("");
			if (license.getLoaInputList().get(0).getLoaUserArea() != null)
				loaData.setLoaUserArea(license.getLoaInputList().get(0).getLoaUserArea());
			else
				loaData.setLoaUserArea("");
			if (license.getLoaInputList().get(0).getLoaTermReason() != null)
				loaData.setLoaTermReason(license.getLoaInputList().get(0).getLoaTermReason());
			else
				loaData.setLoaTermReason("");
			if (license.getLoaInputList().get(0).getTerminationDate() != null)
				loaData.setTerminationDate(license.getLoaInputList().get(0).getTerminationDate());
			else
				loaData.setTerminationDate("");
			loaList.add(loaData);
		}
		return loaList;
	}
	
	@Override
	public LicenseResponse getAllLicenseLOAs(RestServiceParam restParam, String companyCode, String producerId,
			String stateCode) throws BusinessException, DataAccessException {

		ServiceParam param = restParam.getServiceParam();
		LicenseResponse licenseData = new LicenseResponse();
		AprModel request = (AprModelImpl) getBean("aprModel");
		request.setCompanyCode(companyCode);
		request.setAgentId(producerId);
		AprModel aprModel = producerAuthorizationLicenseService.inquireAPRByCompanyCodeAgentId(request,
				param.getUserContext());
		if (aprModel == null)
			throw new NotFoundException("APR not found");

		if (stateCode != null) {
			if (validateFieldValueFromAVM(restParam.getUserContext(), AddressDetail.class, "StateCode", stateCode)) {
				LicenseInput licRequest = new LicenseInput();
				licRequest.setStateCode(stateCode);
				Map<String, String> allLoaValues = getAllLicLoas(licRequest, param);
				licenseData.setLoaList(allLoaValues);
			} else {
				throw new RestServiceException(new ErrorDetails("Invalid State Code", HttpStatus.BAD_REQUEST));
			}
		}
		return licenseData;
	}
	
	private LicenseModel validate(RestServiceParam restParam, LicenseInput license, AprModel aprModel) {
		LicenseModel licRequest = (LicenseModel) getBean("licenseModel");
		if (license.getAction().trim().equals("")) {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Action ", HttpStatus.BAD_REQUEST));
		}
		if (license.getCountryCode().trim().equals("")) {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Country Code ", HttpStatus.BAD_REQUEST));
		}
		licRequest.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		licRequest.setMstrAgentId(aprModel.getMstrAgentId());
		if (license.getLicenseNumber().trim().equals(""))
			throw new RestServiceException(new ErrorDetails("Missing Value in the Field License Number ", HttpStatus.BAD_REQUEST));
		else
			licRequest.setLicenseNumber(license.getLicenseNumber());

		if (license.getLicenseType().trim().equals(""))
			throw new RestServiceException(new ErrorDetails("Missing Value in the Field License Type ", HttpStatus.BAD_REQUEST));
		else if (validateFieldValueFromAVM(restParam.getUserContext(), ProducerLicenseSegment.class, "LicenseType",
				license.getLicenseType()))
			licRequest.setLicenseType(license.getLicenseType());
		else {
			throw new RestServiceException(new ErrorDetails("Invalid License Type", HttpStatus.BAD_REQUEST));
		}
		
		if (license.getStateCode().trim().equals("")){
			throw new RestServiceException(new ErrorDetails("Missing Value in the Field State Code ", HttpStatus.BAD_REQUEST));
		}
		else if (validateFieldValueFromAVM(restParam.getUserContext(), AddressDetail.class, "StateCode",
				license.getStateCode()))
			licRequest.setStateCode(license.getStateCode());
		else {
			throw new RestServiceException(new ErrorDetails("Invalid State Code", HttpStatus.BAD_REQUEST));
		}
		
		return licRequest;
	}
	
	private ProducerLicenseSegment buildLicenseInput(RestServiceParam restParam, LicenseInput license, 
			AprModel aprModel) throws DataAccessException, BusinessException {
		ProducerLicenseSegment producerLicense = (ProducerLicenseSegment) getBean("producerLicenseSegment");

		if (validateFieldValueFromAVM(restParam.getUserContext(), ProducerLicenseSegment.class, "CountryCode",
				license.getCountryCode()))
			producerLicense.setCountryCode(license.getCountryCode());
		else {
			throw new RestServiceException(new ErrorDetails("Invalid Country Code", HttpStatus.BAD_REQUEST));
		}
		
		if (!license.getLicRenewalDate().trim().equals("")) {
			try {
				producerLicense.setLicExpirationDate(RestDateHelper.toDate(license.getLicRenewalDate()));
			} catch (ParseException e) {
				throw new RestServiceException(new ErrorDetails(
						"Please enter a valid  date  format in the field Renewal Date", HttpStatus.BAD_REQUEST));
			}
		} else {
			throw new RestServiceException(
					new ErrorDetails("missing value in the field Renewal date", HttpStatus.BAD_REQUEST));
		}

		producerLicense.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		producerLicense.setMstrAgentId(aprModel.getMstrAgentId());
		if (license.getLicenseType().isEmpty()) {
			if (license.getLicenseType().equalsIgnoreCase("S")) {
				throw new RestServiceException(
						new ErrorDetails("Please enter a Corporate Agent Id", HttpStatus.BAD_REQUEST));
			} else
				producerLicense.setCorporateAgentId("");
		} else {
			producerLicense.setCorporateAgentId(license.getCorporateAgentId());
		}
		producerLicense.setLicenseNumber(license.getLicenseNumber());
		producerLicense.setResidentInd(license.getResidentInd());
		producerLicense.setLicenseType(license.getLicenseType());
		producerLicense.setStateCode(license.getStateCode());
		producerLicense.setRecordType("LICENSE");
		producerLicense.setUserArea(license.getLicUserArea());
		return producerLicense;
	}
	
	private List<ProducerLicenseLoaSegment> buildLicenseLoaInput(RestServiceParam restParam,
			LicenseInput license, AprModel aprModel) throws DataAccessException, BusinessException {
		List<ProducerLicenseLoaSegment> producerLicenseLoaList = new ArrayList<>();
		for (LicenseLoaInput licenseLoa:license.getLoaInputList()) {
			ProducerLicenseLoaSegment producerLicenseLoa = (ProducerLicenseLoaSegment) getBean(
					"producerLicenseLoaSegment");
			producerLicenseLoa.setMstrCompanyCode(aprModel.getMstrCompanyCode());
			producerLicenseLoa.setMstrAgentId(aprModel.getMstrAgentId());
			producerLicenseLoa.setRecordType("LICLOA");
			producerLicenseLoa.setLicenseLoa(licenseLoa.getLoaCode());
			producerLicenseLoa.setStateCode(license.getStateCode());
			producerLicenseLoa.setLicenseType(license.getLicenseType());

			if (!licenseLoa.getLicenseEffectiveDate().equals("")){
				try{
					producerLicenseLoa.setLicLoaEffDate(RestDateHelper.toDate(licenseLoa.getLicenseEffectiveDate()));
				}catch (ParseException e) {
					 throw new InternalServerErrorException(e);
				}
			}
			else
				producerLicenseLoa.setLicLoaEffDate(new Date());
			
			producerLicenseLoa.setLicenseLoaStatus(licenseLoa.getLicenseStatus());

			if (licenseLoa.getLoaTermReason().isEmpty()) {
				if (licenseLoa.getLicenseStatus().equalsIgnoreCase("T")) {
					throw new RestServiceException(
							new ErrorDetails("Please enter a Termination Reason", HttpStatus.BAD_REQUEST));
				} else
					producerLicenseLoa.setLoaTermReason("");
			} else
				producerLicenseLoa.setLoaTermReason(licenseLoa.getLoaTermReason());

			if (licenseLoa.getTerminationDate().equals("") || licenseLoa.getTerminationDate() == null) {
				if (!licenseLoa.getLicenseStatus().equalsIgnoreCase("T")) {
					try {
						producerLicenseLoa.setLicLoaTermDate(DateHelper.parseDate9s("99991231", "yyyyMMdd"));
					} catch (ParseException e) {
						throw new InternalServerErrorException(e);
					}
				} else
					throw new RestServiceException(
							new ErrorDetails("Please enter a Termination Date", HttpStatus.BAD_REQUEST));
			} else {
				try {
					producerLicenseLoa.setLicLoaTermDate(RestDateHelper.toDate(licenseLoa.getTerminationDate()));
				} catch (ParseException e) {
					throw new InternalServerErrorException(e);
				}
			}
			if (licenseLoa.getLoaUserArea().equals(""))
				producerLicenseLoa.setUserArea("");
			else
				producerLicenseLoa.setUserArea(licenseLoa.getLoaUserArea());
			
			producerLicenseLoa.setLastChangeOperator(restParam.getUserContext().getUserId());
			producerLicenseLoa.setLastChangeDate(new Date());
			producerLicenseLoaList.add(producerLicenseLoa);
		}
		return producerLicenseLoaList;
	}
	
	private ProducerLicenseLoaSegment buildLoaInput(RestServiceParam restParam,
			LicenseInput license, AprModel aprModel) throws DataAccessException, BusinessException {
		ProducerLicenseLoaSegment producerLicenseLoa = (ProducerLicenseLoaSegment) getBean("producerLicenseLoaSegment");
		for (int i = 0; i < license.getLoaInputList().size(); i++) {
			producerLicenseLoa.setMstrCompanyCode(aprModel.getMstrCompanyCode());
			producerLicenseLoa.setMstrAgentId(aprModel.getMstrAgentId());
			producerLicenseLoa.setRecordType("LICLOA");
			producerLicenseLoa.setLicenseLoa(license.getLoaInputList().get(i).getLoaCode());
			producerLicenseLoa.setStateCode(license.getStateCode());
			producerLicenseLoa.setLicenseType(license.getLicenseType());

			if (!license.getLoaInputList().get(i).getLicenseEffectiveDate().equals("")) {
				try {
					producerLicenseLoa.setLicLoaEffDate(
							RestDateHelper.toDate(license.getLoaInputList().get(i).getLicenseEffectiveDate()));
				} catch (ParseException e) {
					throw new InternalServerErrorException(e);
				}
			} else
				producerLicenseLoa.setLicLoaEffDate(new Date());
			producerLicenseLoa.setLastChangeOperator(restParam.getUserContext().getLogDetail());
			producerLicenseLoa.setLicenseLoaStatus(license.getLoaInputList().get(i).getLicenseStatus());

			if (license.getLoaInputList().get(i).getLoaTermReason().isEmpty()) {
				if (license.getLoaInputList().get(i).getLicenseStatus().equalsIgnoreCase("T")) {
					throw new RestServiceException(
							new ErrorDetails("Please enter a Termination Reason", HttpStatus.BAD_REQUEST));
				} else
					producerLicenseLoa.setLoaTermReason("");
			} else
				producerLicenseLoa.setLoaTermReason(license.getLoaInputList().get(i).getLoaTermReason());

			if (license.getLoaInputList().get(i).getTerminationDate().equals("")) {
				if (!license.getLoaInputList().get(i).getLicenseStatus().equalsIgnoreCase("T")) {
					try {
						producerLicenseLoa.setLicLoaTermDate(DateHelper.parseDate9s("99991231", "yyyyMMdd"));
					} catch (ParseException e) {
						throw new InternalServerErrorException(e);
					}
				} else
					throw new RestServiceException(
							new ErrorDetails("Please enter a Termination Date", HttpStatus.BAD_REQUEST));
			} else {
				try {
					producerLicenseLoa.setLicLoaTermDate(
							RestDateHelper.toDate(license.getLoaInputList().get(i).getTerminationDate()));
				} catch (ParseException e) {
					throw new InternalServerErrorException(e);
				}
			}

			producerLicenseLoa.setUserArea(license.getLoaInputList().get(i).getLoaUserArea());
			producerLicenseLoa.setLastChangeOperator(restParam.getUserContext().getUserId());
			producerLicenseLoa.setLastChangeDate(new Date());
		}
		return producerLicenseLoa;
	}
	
	private Map<String, String> getLicLOADropDownValue(LicenseInput licenseInput,RestServiceParam restParam) 
			throws DataAccessException, BusinessException {
		ServiceParam param = restParam.getServiceParam();
		dropDownValues.clear();
		if (licenseInput.getAction() != null) {
			if (licenseInput.getAction().equalsIgnoreCase("1") || licenseInput.getAction().equalsIgnoreCase("2")
					|| licenseInput.getAction().equalsIgnoreCase("7")) {
				dropDownValues = getAllLicLoas(licenseInput, param);
			}
		}
		return dropDownValues;
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	private Map<String, String> getAllLicLoas(LicenseInput licenseInput,ServiceParam param) 
			throws DataAccessException, BusinessException {
		Tob8oModel request = (Tob8oModel) getBean("tob8oModel");
		List<TobfoModel> listTobfo = new ArrayList<TobfoModel>();
		dropDownValues.clear();

		if (!licenseInput.getStateCode().trim().equalsIgnoreCase("")) {
			request.setStateCode(licenseInput.getStateCode());

			List<Tob8oModel> listTob8o = producerAuthorizationLicenseService.getListFromTOB8OByStateCode(request,
					param.getUserContext());
			if (listTob8o.size() != 0) {
				for (int i = 0; i < listTob8o.size(); i++) {
					TobfoModel req = (TobfoModel) getBean("tobfoModel");
					req.setStateCode(licenseInput.getStateCode());
					if (listTob8o.get(i).getLicenseLloa1Code() != null)
						if (!listTob8o.get(i).getLicenseLloa1Code().trim().equalsIgnoreCase("")) {
							req.setStateCode(licenseInput.getStateCode());
							req.setTableSubset(listTob8o.get(i).getLicenseLloa1Code());
							List<TobfoModel> listModel = producerAuthorizationLicenseService
									.inquireSelectListFromTOBFO(req, param.getUserContext());
							listTobfo.addAll(listModel);
						}
					if (listTob8o.get(i).getLicenseLloa2Code() != null)
						if (!listTob8o.get(i).getLicenseLloa2Code().trim().equalsIgnoreCase("")) {
							req.setStateCode(licenseInput.getStateCode());
							req.setTableSubset(listTob8o.get(i).getLicenseLloa2Code());
							listTobfo.addAll(producerAuthorizationLicenseService.inquireSelectListFromTOBFO(req,
									param.getUserContext()));
						}
					if (listTob8o.get(i).getLicenseLloa3Code() != null)
						if (!listTob8o.get(i).getLicenseLloa3Code().trim().equalsIgnoreCase("")) {
							req.setStateCode(licenseInput.getStateCode());
							req.setTableSubset(listTob8o.get(i).getLicenseLloa3Code());
							listTobfo.addAll(producerAuthorizationLicenseService.inquireSelectListFromTOBFO(req,
									param.getUserContext()));
						}
					if (listTob8o.get(i).getLicenseLloa4Code() != null)
						if (!listTob8o.get(i).getLicenseLloa4Code().trim().equalsIgnoreCase("")) {
							req.setStateCode(licenseInput.getStateCode());
							req.setTableSubset(listTob8o.get(i).getLicenseLloa4Code());
							listTobfo.addAll(producerAuthorizationLicenseService.inquireSelectListFromTOBFO(req,
									param.getUserContext()));
						}
					if (listTob8o.get(i).getLicenseLloa5Code() != null)
						if (!listTob8o.get(i).getLicenseLloa5Code().trim().equalsIgnoreCase("")) {
							req.setStateCode(licenseInput.getStateCode());
							req.setTableSubset(listTob8o.get(i).getLicenseLloa5Code());
							listTobfo.addAll(producerAuthorizationLicenseService.inquireSelectListFromTOBFO(req,
									param.getUserContext()));
						}

				}
				SortedSet<String> ddlist = new TreeSet<String>();
				for (int i = 0; i < listTobfo.size(); i++) {
					if (!ddlist.contains(listTobfo.get(i).getLicenseLoa())) {
						ddlist.add(listTobfo.get(i).getLicenseLoa());
					}
				}
				if (ddlist.size() != 0) {
					Map<String, String> keys = AllowableValuesHelper.createKeys(param.getUserContext(), false);
					IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
					Map<String, String> coreAndDisplayDomain = rulesManager.getCoreAndDisplayValues("LobCode", keys);

					Iterator j = ddlist.iterator();
					while (j.hasNext()) {
						String str = j.next().toString();
						Iterator i = coreAndDisplayDomain.entrySet().iterator();
						while (i.hasNext()) {
							Map.Entry<String, String> me = (Map.Entry) i.next();
							if (me.getKey().toString().equalsIgnoreCase(str)) {
								dropDownValues.put(str, me.getValue().toString());
							}
						}
					}
				} else {
					List<TobfoModel> tobfoList = new ArrayList<TobfoModel>();
					TobfoModel req = (TobfoModel) getBean("tobfoModel");
					ApplicationEnvironmentBean environment = ApplicationEnvironmentBean.getEnvironment();
					String str1 = "";
					str1 = str1.concat(environment.getHighValueChar() + "" + environment.getHighValueChar() + ""
							+ environment.getHighValueChar());
					req.setStateCode(str1);
					tobfoList.addAll(producerAuthorizationLicenseService.inquireSelectListFromTOBFO(req,
							param.getUserContext()));
					SortedSet<String> listdd = new TreeSet<String>();
					for (int i = 0; i < tobfoList.size(); i++) {
						if (!listdd.contains(tobfoList.get(i).getLicenseLoa())) {
							listdd.add(tobfoList.get(i).getLicenseLoa());
						}
					}
					if (listdd.size() != 0) {
						Map<String, String> keys = AllowableValuesHelper.createKeys(param.getUserContext(), false);
						// get the RulesManagerImpl from the Current Context
						IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
						Map<String, String> coreAndDisplayDomain = rulesManager.getCoreAndDisplayValues("LobCode",
								keys);

						Iterator j = listdd.iterator();
						while (j.hasNext()) {
							String str = j.next().toString();
							Iterator i = coreAndDisplayDomain.entrySet().iterator();
							while (i.hasNext()) {
								Map.Entry<String, String> me = (Map.Entry) i.next();
								if (me.getKey().toString().equalsIgnoreCase(str)) {
									dropDownValues.put(str, me.getValue().toString());
								}
							}
						}
					} else
						throw new NotFoundException("TOBFO not found");
				}
			} else {
				Tob8oModel tob80Model = (Tob8oModel) getBean("tob8oModel");
				TobfoModel tobf0Model = (TobfoModel) getBean("tobfoModel");
				List<String> tob80DefaultLoa = new ArrayList<String>();
				List<TobfoModel> tobf0StateEntered = new ArrayList<TobfoModel>();
				ApplicationEnvironmentBean environment = ApplicationEnvironmentBean.getEnvironment();
				String str1 = "";
				str1 = str1.concat(environment.getHighValueChar() + "" + environment.getHighValueChar() + ""
						+ environment.getHighValueChar());

				tob80Model.setStateCode(str1);
				List<Tob8oModel> tob8oDefault = producerAuthorizationLicenseService
						.inquireSelectListFromTOB8O(tob80Model, param.getUserContext());
				for (int i = 0; i < tob8oDefault.size(); i++) {
					if (!tob80DefaultLoa.contains(tob8oDefault.get(i).getLicenseLloa1Code())) {
						tob80DefaultLoa.add(tob8oDefault.get(i).getLicenseLloa1Code());
					}
					if (!tob80DefaultLoa.contains(tob8oDefault.get(i).getLicenseLloa2Code())) {
						tob80DefaultLoa.add(tob8oDefault.get(i).getLicenseLloa2Code());
					}
					if (!tob80DefaultLoa.contains(tob8oDefault.get(i).getLicenseLloa3Code())) {
						tob80DefaultLoa.add(tob8oDefault.get(i).getLicenseLloa3Code());
					}
					if (!tob80DefaultLoa.contains(tob8oDefault.get(i).getLicenseLloa4Code())) {
						tob80DefaultLoa.add(tob8oDefault.get(i).getLicenseLloa4Code());
					}
					if (!tob80DefaultLoa.contains(tob8oDefault.get(i).getLicenseLloa5Code())) {
						tob80DefaultLoa.add(tob8oDefault.get(i).getLicenseLloa5Code());
					}
				}
				for (int i = 0; i < tob80DefaultLoa.size(); i++) {
					tobf0Model.setStateCode(licenseInput.getStateCode());
					tobf0Model.setTableSubset(tob80DefaultLoa.get(i));
					tobf0StateEntered.addAll(producerAuthorizationLicenseService.inquireSelectListFromTOBFO(tobf0Model,
							param.getUserContext()));
				}
				if (tobf0StateEntered.size() != 0) {
					// fetch loa and dropdown
					SortedSet<String> ddlist = new TreeSet<String>();
					for (int i = 0; i < tobf0StateEntered.size(); i++) {
						if (!ddlist.contains(tobf0StateEntered.get(i).getLicenseLoa())) {
							ddlist.add(tobf0StateEntered.get(i).getLicenseLoa());
						}
					}

					Map<String, String> keys = AllowableValuesHelper.createKeys(param.getUserContext(), false);
					IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
					Map<String, String> coreAndDisplayDomain = rulesManager.getCoreAndDisplayValues("LobCode", keys);

					Iterator j = ddlist.iterator();
					while (j.hasNext()) {
						String str = j.next().toString();
						Iterator i = coreAndDisplayDomain.entrySet().iterator();
						while (i.hasNext()) {
							Map.Entry<String, String> me = (Map.Entry) i.next();
							if (me.getKey().toString().equalsIgnoreCase(str)) {
								dropDownValues.put(str, me.getValue().toString());
							}
						}
					}
				} else {
					tobf0StateEntered.clear();
					for (int i = 0; i < tob80DefaultLoa.size(); i++) {
						tobf0Model.setStateCode(str1);
						tobf0Model.setTableSubset(tob80DefaultLoa.get(i));
						tobf0StateEntered.addAll(producerAuthorizationLicenseService
								.inquireSelectListFromTOBFO(tobf0Model, param.getUserContext()));
					}
					if (tobf0StateEntered.size() == 0) {
						throw new NotFoundException("TOBFO not found");
					} else {
						SortedSet<String> ddlist = new TreeSet<String>();
						for (int i = 0; i < tobf0StateEntered.size(); i++) {
							if (!ddlist.contains(tobf0StateEntered.get(i).getLicenseLoa())) {
								ddlist.add(tobf0StateEntered.get(i).getLicenseLoa());
							}
						}

						Map<String, String> keys = AllowableValuesHelper.createKeys(param.getUserContext(), false);
						IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
						Map<String, String> coreAndDisplayDomain = rulesManager.getCoreAndDisplayValues("LobCode",
								keys);

						Iterator j = ddlist.iterator();
						while (j.hasNext()) {
							String str = j.next().toString();
							Iterator i = coreAndDisplayDomain.entrySet().iterator();
							while (i.hasNext()) {
								Map.Entry<String, String> me = (Map.Entry) i.next();
								if (me.getKey().toString().equalsIgnoreCase(str)) {
									dropDownValues.put(str, me.getValue().toString());
								}
							}
						}
					}
				}
			}
		}
		return dropDownValues;
	}
	
	@SuppressWarnings("unused")
	@Override
	public boolean deleteProducerLicenseLoa(RestServiceParam restParam, String companyCode, String producerId,
			LicenseDeleteInput deleteInput) throws DataAccessException, BusinessException {
		ServiceParam param = restParam.getServiceParam();
		boolean isDeleteStatus = false;
		AprModel aprModel = getProducerData(restParam, companyCode, producerId);
		validateDeleteInput(deleteInput);
		if (deleteInput.getAction().equals("8")) {
			ApptModel requestApptData = (ApptModel) getBean("apptModel");
			List<ApptModel> apptModel = null;
			requestApptData.setMstrCompanyCode(aprModel.getMstrCompanyCode());
			requestApptData
					.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
			requestApptData.setStateCode(deleteInput.getStateCode());
			requestApptData.setApptType(deleteInput.getLicenseType());

			try {
				apptModel = producerAuthorizationLicenseService.inquireAPPT(requestApptData,
						restParam.getUserContext());
				if (apptModel.size() == 0) {
					LicloaModel loaRequest = (LicloaModel) getBean("licloaModel");

					loaRequest.setMstrCompanyCode(aprModel.getMstrCompanyCode());// aprModel.getMstrCompanyCode());
					loaRequest.setMstrAgentId(
							DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));// aprModel.getMstrAgentId());
					loaRequest.setStateCode(deleteInput.getStateCode());
					loaRequest.setLicenseType(deleteInput.getLicenseType());
					List<LicloaModel> licloaList = producerAuthorizationLicenseService
							.inquireSelectListFromLICLOA(loaRequest, restParam.getUserContext());
					isDeleteStatus = deleteLicense(restParam, aprModel, companyCode, deleteInput);
				} else {
					throw new RestServiceException(new ErrorDetails("Cannot Delete License", HttpStatus.BAD_REQUEST));
				}
			} finally {
				param.getUserContext().setProductCode(null);
			}
		} else if (deleteInput.getAction().equals("9")) {
			try {
				isDeleteStatus = deleteLoa(restParam, aprModel, companyCode, deleteInput);
			} finally {
				param.getUserContext().setProductCode(null);
			}
		}
		return isDeleteStatus;
	}
	
	private AprModel getProducerData(RestServiceParam restParam, String companyCode, String producerId)
			throws DataAccessException, BusinessException {
		ServiceParam param = restParam.getServiceParam();
		AprModel request = (AprModelImpl)getBean("aprModel");
		request.setCompanyCode(companyCode);
		request.setAgentId(DAOUtils.getJustifiedString(producerId.trim().toUpperCase(), 10));
		AprModel aprResult = null;
		aprResult = producerAuthorizationLicenseService.inquireAPRByCompanyCodeAgentId(request, param.getUserContext());

		if (aprResult == null || aprResult.getMstrAgentId() == null) {
			throw new RestServiceException(new ErrorDetails("Producer does not exist", HttpStatus.BAD_REQUEST));
		} else
			return aprResult;
	}
	
	private boolean deleteLicense(RestServiceParam restParam, AprModel aprModel, String decryptCompanycode,
			LicenseDeleteInput deleteInput) throws DataAccessException, BusinessException {
		boolean isDeleteLicense = false;
		LicenseModel licRequest = (LicenseModel) getBean("licenseModel");
		licRequest.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		licRequest.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));// aprModel.getMstrAgentId());
		licRequest.setStateCode(deleteInput.getStateCode());
		licRequest.setLicenseType(deleteInput.getLicenseType());
		List<LicenseModel> licenseModel = producerAuthorizationLicenseService.inquireSelectListFromLICENSE(licRequest,
				restParam.getUserContext());
		if (licenseModel.size() != 0) {
			ProducerLicenseSegment producerLicenseSegment = (ProducerLicenseSegment) getBean("producerLicenseSegment");
			producerLicenseSegment.setMstrCompanyCode(licenseModel.get(0).getMstrCompanyCode());
			producerLicenseSegment.setMstrAgentId(licenseModel.get(0).getMstrAgentId());
			producerLicenseSegment.setStateCode(licenseModel.get(0).getStateCode());
			producerLicenseSegment.setLicenseType(licenseModel.get(0).getLicenseType());
			producerLicenseSegment.setLicExpirationDate(licenseModel.get(0).getLicExpirationDte());
			producerLicenseSegment.setLicenseNumber(licenseModel.get(0).getLicenseNumber());
			producerLicenseSegment.setResidentInd(licenseModel.get(0).getResidentInd());
			producerLicenseSegment.setCountryCode(licenseModel.get(0).getCountryCode());
			producerLicenseSegment.setCorporateAgentId(licenseModel.get(0).getCorporateAgentId());
			producerLicenseSegment.setUserArea(licenseModel.get(0).getUserArea());
			producerLicenseSegment.setLastChangeDate(licenseModel.get(0).getLastChangeDte());
			producerLicenseSegment.setLastChangeOperator(licenseModel.get(0).getLastChgOperator());
			producerLicenseSegment.setRecordType("LICENSE");
			producerLicenseSegment.setTimeStamp(
					format(licenseModel.get(0).getTimeStamp(), licenseModel.get(0).getTimeStamp().getNanos()));
			restParam.getUserContext().setCompanyCode(decryptCompanycode.toUpperCase());
			producerAuthorizationLicenseService.deleteLicense(restParam.getServiceParam(), producerLicenseSegment);
			isDeleteLicense = true;
		} else {
			throw new RestServiceException(new ErrorDetails("Record Not Found", HttpStatus.BAD_REQUEST));
		}
		return isDeleteLicense;
	}
	
	private boolean deleteLoa(RestServiceParam restParam, AprModel aprModel, String decryptCompanycode,
			LicenseDeleteInput deleteInput) throws DataAccessException, BusinessException {
		boolean isDeleteLoa = false;
		LicloaModel loaRequest = (LicloaModel) getBean("licloaModel");
		loaRequest.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		loaRequest.setMstrAgentId(aprModel.getMstrAgentId());
		loaRequest.setStateCode(deleteInput.getStateCode());
		loaRequest.setLicenseType(deleteInput.getLicenseType());

		List<LicloaModel> licloaList = producerAuthorizationLicenseService.inquireSelectListFromLICLOA(loaRequest,
				restParam.getUserContext());
		if (licloaList.size() > 1) {
			for (int i = 0; i < licloaList.size(); i++) {
				if (licloaList.get(i).getLicenseLoa().equalsIgnoreCase(deleteInput.getLoa())) {
					ProducerLicenseLoaSegment producerLicenseLoaSegment = (ProducerLicenseLoaSegment) getBean(
							"producerLicenseLoaSegment");
					producerLicenseLoaSegment.setRecordType("LICLOA");
					producerLicenseLoaSegment.setMstrCompanyCode(licloaList.get(i).getMstrCompanyCode());
					producerLicenseLoaSegment.setMstrAgentId(licloaList.get(i).getMstrAgentId());
					producerLicenseLoaSegment.setLicenseType(licloaList.get(i).getLicenseType());
					producerLicenseLoaSegment.setStateCode(licloaList.get(i).getStateCode());
					producerLicenseLoaSegment.setLicenseLoa(licloaList.get(i).getLicenseLoa());
					producerLicenseLoaSegment.setLicLoaEffDate(licloaList.get(i).getLicLoaEffDt());
					producerLicenseLoaSegment.setLicenseLoaStatus(licloaList.get(i).getLicenseLoaStatus());
					producerLicenseLoaSegment.setLicLoaTermDate(licloaList.get(i).getLicLoaTermDt());
					producerLicenseLoaSegment.setLoaTermReason(licloaList.get(i).getTermLoaReason());
					producerLicenseLoaSegment.setUserArea(licloaList.get(i).getUserArea());
					producerLicenseLoaSegment.setLastChangeDate(licloaList.get(i).getLastChangeDte());
					producerLicenseLoaSegment.setLastChangeOperator(licloaList.get(i).getLastChangeOper());
					producerLicenseLoaSegment.setTimeStamp(
							format(licloaList.get(i).getTimeStamp(), licloaList.get(i).getTimeStamp().getNanos()));
					restParam.getUserContext().setCompanyCode(decryptCompanycode.toUpperCase());
					producerAuthorizationLicenseService.deleteLoa(restParam.getServiceParam(),
							producerLicenseLoaSegment);
					isDeleteLoa = true;
				}
			}
			if (!isDeleteLoa) {
				throw new RestServiceException(new ErrorDetails("Loa Record Not Found", HttpStatus.BAD_REQUEST));
			}
		} else if (licloaList.size() == 0) {
			throw new RestServiceException(new ErrorDetails("Loa Record Not Found", HttpStatus.BAD_REQUEST));
		} else {
			throw new RestServiceException(
					new ErrorDetails("License should have at least one Loa", HttpStatus.BAD_REQUEST));
		}
		return isDeleteLoa;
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
	
	private void validateDeleteInput(LicenseDeleteInput deleteInput) {
		if (deleteInput.getAction().equals("")) {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Action", HttpStatus.BAD_REQUEST));
		}
		if (deleteInput.getAction().equalsIgnoreCase("8")|| deleteInput.getAction().equalsIgnoreCase("9")) {
			if (deleteInput.getLicenseType().equals("")) {
				throw new RestServiceException(
						new ErrorDetails("Missing Value in the Field License type", HttpStatus.BAD_REQUEST));
			}
			if (deleteInput.getStateCode().equals("")) {
				throw new RestServiceException(
						new ErrorDetails("Missing Value in the Field State Code", HttpStatus.BAD_REQUEST));
			}
		} if (deleteInput.getAction().equalsIgnoreCase("9")) {
			if (deleteInput.getLoa().equals("")) {
				throw new RestServiceException(
						new ErrorDetails("Missing Value in the Field LOA Type", HttpStatus.BAD_REQUEST));
			}
		}
	}
	
	@Override
	public boolean updateProducerLicenseAndLoa(RestServiceParam restParam, String companyCode, String producerId,
			LicenseInput license) throws DataAccessException, BusinessException {
		ServiceParam param = restParam.getServiceParam();
		boolean isUpdateSuccessful = false;
		AprModel aprModel = getProducerData(restParam, companyCode, producerId);
		try {
			if (license != null) {
				validateUpdateInput(restParam, license);
				if (license.getAction().equals("3")) {
					ProducerLicenseSegment producerLicense = updateLicenseInput(restParam, license, aprModel);
					param.getUserContext().setCompanyCode(companyCode.toUpperCase());
					producerAuthorizationLicenseService.updateLicense(param, producerLicense);
					isUpdateSuccessful = true;
				} else if (license.getAction().equals("4")) {
					ProducerLicenseLoaSegment producerLicenseLoa = updateLoaInput(restParam, license, aprModel);
					restParam.getUserContext().setCompanyCode(companyCode
							.toUpperCase());
					producerAuthorizationLicenseService.updateLoa(restParam.getServiceParam(), producerLicenseLoa);
					isUpdateSuccessful = true;
				} else if (license.getAction().equals("5")) {
					if (license.getLicenseType().equalsIgnoreCase("S")) {
						ProducerLicenseSegment producerLicense = updateLicenseInput(restParam, license, aprModel);
						restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
						producerAuthorizationLicenseService.updateLicense(param, producerLicense);
						isUpdateSuccessful = true;
					} else {
						isUpdateSuccessful = terminateLicense(restParam, aprModel, license, companyCode);
					}
				} else if (license.getAction().equals("6")) {
					ProducerLicenseLoaSegment producerLicenseLoa = updateLoaInput(restParam, license, aprModel);
					restParam.getUserContext().setCompanyCode(companyCode.toUpperCase());
					producerAuthorizationLicenseService.updateLoa(param, producerLicenseLoa);
					isUpdateSuccessful = true;
				}
			}
		} finally {
			param.getUserContext().setProductCode(null);
		}
		return isUpdateSuccessful;
	}
	
	private List<LicenseModel> fetchLicenseRecords(RestServiceParam restParam, LicenseInput license, AprModel aprModel)
			throws DataAccessException, BusinessException {
		LicenseModel licRequest = (LicenseModel) getBean("licenseModel");
		licRequest.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		licRequest.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));// aprModel.getMstrAgentId());
		licRequest.setStateCode(license.getStateCode());
		licRequest.setLicenseType(license.getLicenseType());
		List<LicenseModel> licenseModelList = producerAuthorizationLicenseService
				.inquireSelectListFromLICENSE(licRequest, restParam.getUserContext());
		return licenseModelList;
	}
	
	private List<LicloaModel> fetchLoaRecords(RestServiceParam restParam, LicenseInput license, AprModel aprModel)
			throws DataAccessException, BusinessException {
		LicloaModel loaSelectedReq = (LicloaModel) getBean("licloaModel");

		loaSelectedReq.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		loaSelectedReq.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim(), 10));
		loaSelectedReq.setStateCode(license.getStateCode());
		loaSelectedReq.setLicenseType(license.getLicenseType());
		loaSelectedReq.setLicenseLoa(license.getLoaInputList().get(0).getLoaCode());

		List<LicloaModel> loaRecordList = null;
		loaRecordList = producerAuthorizationLicenseService.inquireSelectListFromLICLOA(loaSelectedReq,
				restParam.getUserContext());
		return loaRecordList;
	}
	
	private boolean terminateLicense(RestServiceParam restParam, AprModel aprModel,
			LicenseInput license, String companyCode) throws DataAccessException, BusinessException {
		boolean isTerminate = false;
		ServiceParam param = restParam.getServiceParam();
		List<LicenseModel> licenseModel = fetchLicenseRecords(restParam, license, aprModel);
		LicloaModel loaRequest = (LicloaModel) getBean("licloaModel");

		loaRequest.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		loaRequest.setMstrAgentId(aprModel.getMstrAgentId());
		loaRequest.setStateCode(license.getStateCode());
		loaRequest.setLicenseType(license.getLicenseType());
		List<LicloaModel> licloaList = producerAuthorizationLicenseService.inquireSelectListFromLICLOA(loaRequest,
				restParam.getUserContext());
		if (licloaList.size() == 0) {
			throw new RestServiceException(new ErrorDetails("Record Not Found", HttpStatus.BAD_REQUEST));
		}
		ProducerLicenseLoaSegment producerLicenseLoaSegment = (ProducerLicenseLoaSegment) getBean(
				"producerLicenseLoaSegment");
		producerLicenseLoaSegment.setOldLicenseType(licenseModel.get(0).getLicenseType());
		producerLicenseLoaSegment.setOldMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
		producerLicenseLoaSegment.setOldMstrCompanyCode(aprModel.getMstrCompanyCode());
		producerLicenseLoaSegment.setOldStateCode(licenseModel.get(0).getStateCode());

		List<ProducerLicenseLoaSegment> producerLoaList = new ArrayList<ProducerLicenseLoaSegment>();
		for (int i = 0; i < licloaList.size(); i++) {
			producerLicenseLoaSegment.setLicenseLoa(licloaList.get(i).getLicenseLoa());
			producerLicenseLoaSegment.setOldLicenseLoa(licloaList.get(i).getLicenseLoa());
			producerLicenseLoaSegment.setLicenseType(licloaList.get(i).getLicenseType());
			producerLicenseLoaSegment.setLicLoaEffDate(licloaList.get(i).getLicLoaEffDt());
			ProducerLicenseLoaSegment temp = (ProducerLicenseLoaSegment) getBean("producerLicenseLoaSegment");
			temp.setOldLicenseLoa(licloaList.get(i).getLicenseLoa());
			temp.setOldLicenseType(licloaList.get(i).getLicenseType());
			temp.setOldLicLoaTermDate(licloaList.get(i).getLicLoaTermDt());
			temp.setOldMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
			temp.setOldMstrCompanyCode(aprModel.getMstrCompanyCode());
			temp.setOldStateCode(licloaList.get(i).getStateCode());
			temp.setLicenseLoa(licloaList.get(i).getLicenseLoa());
			temp.setStateCode(licloaList.get(i).getStateCode());
			temp.setLicenseLoaStatus("T");
			temp.setLicenseType(licloaList.get(i).getLicenseType());
			
			if (license.getLoaInputList().get(0).getLicenseEffectiveDate().equals(""))
				temp.setLicLoaEffDate(new Date());
			else {
				try {
					temp.setLicLoaEffDate(
							RestDateHelper.toDate(license.getLoaInputList().get(0).getLicenseEffectiveDate()));
				} catch (ParseException e) {
					throw new InternalServerErrorException(e);
				}
			}
			if (license.getLoaInputList().get(0).getTerminationDate().equals("")) {
				temp.setLicLoaTermDate(new Date());
			} else{
				try {
					temp.setLicLoaTermDate(RestDateHelper.toDate(license.getLoaInputList().get(0).getTerminationDate()));
				} catch (ParseException e) {
					throw new InternalServerErrorException(e);
				}
			}
			if (license.getLoaInputList().get(0).getLoaTermReason().equals("")) {
				throw new RestServiceException(
						new ErrorDetails("Missing Value in the Field Term Reason", HttpStatus.BAD_REQUEST));
			} else
				temp.setLoaTermReason(license.getLoaInputList().get(0).getLoaTermReason());

			temp.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
			temp.setMstrCompanyCode(licloaList.get(i).getMstrCompanyCode());
			temp.setRecordType("LICLOA");
			temp.setTimeStamp(format(licloaList.get(i).getTimeStamp(), licloaList.get(i).getTimeStamp().getNanos()));
			
			if (license.getLoaInputList().get(0).getLoaUserArea().equals(""))
				temp.setUserArea(licloaList.get(i).getUserArea());
			else
				temp.setUserArea(license.getLoaInputList().get(0).getLoaUserArea());
			temp.setLastChangeDate(new Date());
			temp.setLastChangeOperator(restParam.getUserContext().getUserId());
			producerLoaList.add(temp);
		}
		ProducerLicenseSegment producerLicenseSegment = (ProducerLicenseSegment) getBean("producerLicenseSegment");
		producerLicenseSegment.setRecordType("LICENSE");
		producerLicenseSegment.setMstrCompanyCode(aprModel.getMstrCompanyCode());
		producerLicenseSegment
				.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10));
		producerLicenseSegment.setStateCode(license.getStateCode());
		producerLicenseSegment.setLicenseType(license.getLicenseType());
		producerLicenseSegment.setLicenseNumber(license.getLicenseNumber());
		producerLicenseSegment.setCorporateAgentId(license.getCorporateAgentId());
		producerLicenseSegment.setCountryCode(license.getCountryCode());
		producerLicenseSegment.setResidentInd(license.getResidentInd());
		try {
			producerLicenseSegment.setLicExpirationDate(RestDateHelper.toDate(license.getLicRenewalDate()));
		} catch (ParseException e) {
			throw new InternalServerErrorException(e);
		}
		producerLicenseSegment.setLastChangeDate(new Date());
		producerLicenseSegment.setLastChangeOperator(restParam.getUserContext().getUserId());
		producerLicenseSegment.setUserArea(license.getLicUserArea());
		producerLicenseSegment.setTimeStamp(
				format(licenseModel.get(0).getTimeStamp(), licenseModel.get(0).getTimeStamp().getNanos()));

		if (license.getLicUserArea().equals(licenseModel.get(0).getUserArea())) {                 
			param.getUserContext().setCompanyCode(companyCode.toUpperCase());
			producerAuthorizationLicenseService.updateLicense(param, producerLoaList);
			isTerminate = true;
		} else {
			param.getUserContext().setCompanyCode(companyCode.toUpperCase());
			producerAuthorizationLicenseService.updateLicense(param, producerLoaList, producerLicenseSegment);
			isTerminate = true;
		}
		return isTerminate;
	}
	
	private ProducerLicenseSegment updateLicenseInput(RestServiceParam restParam, LicenseInput license,
			AprModel aprModel) throws DataAccessException, BusinessException {
		ProducerLicenseSegment producerLicense = (ProducerLicenseSegment) getBean("producerLicenseSegment");
		List<LicenseModel> licenseModel = fetchLicenseRecords(restParam, license, aprModel);
		if (licenseModel.size() != 0) {

			if (validateFieldValueFromAVM(restParam.getUserContext(), ProducerLicenseSegment.class, "CountryCode",
					license.getCountryCode()))
				producerLicense.setCountryCode(license.getCountryCode());
			else {
				throw new RestServiceException(new ErrorDetails("Invalid Country Code", HttpStatus.BAD_REQUEST));
			}
			if (!license.getLicRenewalDate().equals("")) {
				try {
					producerLicense.setLicExpirationDate(RestDateHelper.toDate(license.getLicRenewalDate()));
				} catch (ParseException e) {
					throw new RestServiceException(new ErrorDetails(
							"Please enter a valid  date  format in the field Renewal Date", HttpStatus.BAD_REQUEST));
				}
			} else {
				throw new RestServiceException(
						new ErrorDetails("missing value in the field Renewal date", HttpStatus.BAD_REQUEST));
			}

			producerLicense.setMstrCompanyCode(aprModel.getMstrCompanyCode());
			producerLicense.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim(), 10));
			producerLicense.setCorporateAgentId(licenseModel.get(0).getCorporateAgentId());
			producerLicense.setLicenseNumber(license.getLicenseNumber());
			producerLicense.setResidentInd(license.getResidentInd());
			producerLicense.setLicenseType(licenseModel.get(0).getLicenseType());
			producerLicense.setStateCode(licenseModel.get(0).getStateCode());
			producerLicense.setRecordType("LICENSE");
			producerLicense.setUserArea(license.getLicUserArea());
			producerLicense.setTimeStamp(
					format(licenseModel.get(0).getTimeStamp(), licenseModel.get(0).getTimeStamp().getNanos()));
		} else if (licenseModel.size() == 0) {
			throw new RestServiceException(new ErrorDetails("Record Not Found", HttpStatus.BAD_REQUEST));
		}
		return producerLicense;
	}
	
	private ProducerLicenseLoaSegment updateLoaInput(RestServiceParam restParam, LicenseInput license,
			AprModel aprModel) throws DataAccessException, BusinessException {
		ProducerLicenseLoaSegment producerLicenseLoa = (ProducerLicenseLoaSegment) getBean("producerLicenseLoaSegment");
		List<LicloaModel> loaModel = fetchLoaRecords(restParam, license, aprModel);
		if (loaModel.size() != 0) {
			producerLicenseLoa.setOldMstrCompanyCode(aprModel.getMstrCompanyCode());
			producerLicenseLoa.setOldMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim(), 10));
			producerLicenseLoa.setOldStateCode(loaModel.get(0).getStateCode());
			producerLicenseLoa.setOldLicenseType(loaModel.get(0).getLicenseType());
			producerLicenseLoa.setOldLicenseLoa(loaModel.get(0).getLicenseLoa());
			producerLicenseLoa.setOldLicLoaTermDate(loaModel.get(0).getLicLoaTermDt());
			producerLicenseLoa.setMstrCompanyCode(aprModel.getMstrCompanyCode());
			producerLicenseLoa.setMstrAgentId(DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim(), 10));
			producerLicenseLoa.setRecordType("LICLOA");
			producerLicenseLoa.setLicenseLoa(loaModel.get(0).getLicenseLoa());
			producerLicenseLoa.setStateCode(loaModel.get(0).getStateCode());
			producerLicenseLoa.setLicenseType(loaModel.get(0).getLicenseType());
			producerLicenseLoa.setLicLoaEffDate(loaModel.get(0).getLicLoaEffDt());
			producerLicenseLoa.setLastChangeOperator(restParam.getUserContext().getUserId());

			if (license.getAction().equals("4"))
				producerLicenseLoa.setLicenseLoaStatus(license.getLoaInputList().get(0).getLicenseStatus());
			else if (license.getAction().equals("6"))
				producerLicenseLoa.setLicenseLoaStatus("T");

			if (loaModel.get(0).getLicenseLoaStatus().equals("T")) {
				producerLicenseLoa.setLoaTermReason("");
			} else if (license.getLoaInputList().get(0).getLoaTermReason().isEmpty()) {
				if (license.getLoaInputList().get(0).getLicenseStatus().equalsIgnoreCase("T")) {
					throw new RestServiceException(
							new ErrorDetails("Please enter a Termination Reason", HttpStatus.BAD_REQUEST));
				} else
					producerLicenseLoa.setLoaTermReason(loaModel.get(0).getTermLoaReason());
			} else
				producerLicenseLoa.setLoaTermReason(license.getLoaInputList().get(0).getLoaTermReason());
			if (loaModel.get(0).getLicenseLoaStatus().equals("T")) {
				try {
					producerLicenseLoa.setLicLoaTermDate(DateHelper.parseDate9s("99991231", "yyyyMMdd"));
				} catch (ParseException e) {
					throw new InternalServerErrorException(e);
				}
			} else if (license.getLoaInputList().get(0).getTerminationDate().equals("")) {
				if (!license.getLoaInputList().get(0).getLicenseStatus().equalsIgnoreCase("T")) {
					try {
						producerLicenseLoa.setLicLoaTermDate(DateHelper.parseDate9s("99991231", "yyyyMMdd"));
					} catch (ParseException e) {
						throw new InternalServerErrorException(e);
					}
				} else
					producerLicenseLoa.setLicLoaTermDate(loaModel.get(0).getLicLoaTermDt());
			} else {
				try {
					producerLicenseLoa.setLicLoaTermDate(
							RestDateHelper.toDate(license.getLoaInputList().get(0).getTerminationDate()));
				} catch (ParseException e) {
					throw new InternalServerErrorException(e);
				}
			}
			if (license.getLoaInputList().get(0).getLoaUserArea().equals(""))
				producerLicenseLoa.setUserArea(loaModel.get(0).getUserArea());
			else
				producerLicenseLoa.setUserArea(license.getLoaInputList().get(0).getLoaUserArea());
			producerLicenseLoa.setLastChangeOperator(restParam.getUserContext().getUserId());
			producerLicenseLoa.setLastChangeDate(new Date());
			producerLicenseLoa
					.setTimeStamp(format(loaModel.get(0).getTimeStamp(), loaModel.get(0).getTimeStamp().getNanos()));

		} else if (loaModel.size() == 0) {
			throw new RestServiceException(new ErrorDetails("Record Not Found", HttpStatus.BAD_REQUEST));
		}
		return producerLicenseLoa;
	}
	
	private void validateUpdateInput(RestServiceParam restParam, LicenseInput licenseInput) {
		if (licenseInput.getAction().equals("")) {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Action", HttpStatus.BAD_REQUEST));
		}
		if (licenseInput.getStateCode().equals("")) {
			throw new RestServiceException(new ErrorDetails("Missing Value in the State Code", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), AddressDetail.class, "StateCode",
				licenseInput.getStateCode())) {
			throw new RestServiceException(new ErrorDetails("Invalid State Code", HttpStatus.BAD_REQUEST));
		}
		if (licenseInput.getLicenseType().equals("")) {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the License Type", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), ProducerLicenseSegment.class, "LicenseType",
				licenseInput.getLicenseType())) {
			throw new RestServiceException(new ErrorDetails("Invalid License Type", HttpStatus.BAD_REQUEST));
		}
		if (licenseInput.getCountryCode().equals("")) {
			throw new RestServiceException(
					new ErrorDetails("Missing Value in the Field Country Code", HttpStatus.BAD_REQUEST));
		} else if (!validateFieldValueFromAVM(restParam.getUserContext(), ProducerLicenseSegment.class, "CountryCode",
				licenseInput.getCountryCode())) {
			throw new RestServiceException(new ErrorDetails("Invalid Country Code", HttpStatus.BAD_REQUEST));
		}
		if (licenseInput.getAction().equalsIgnoreCase("4")) {
			if (licenseInput.getLoaInputList().get(0).getLicenseStatus().equals("")) {
				throw new RestServiceException(
						new ErrorDetails("Missing Value in the Field Status Type", HttpStatus.BAD_REQUEST));
			}
			if (licenseInput.getLoaInputList().get(0).getLoaCode().equals("")) {
				throw new RestServiceException(
						new ErrorDetails("Missing Value in the Field Loa Type", HttpStatus.BAD_REQUEST));
			}
			if (licenseInput.getLoaInputList().get(0).getLicenseStatus().equals("T")) {
				if (licenseInput.getLoaInputList().get(0).getTerminationDate().equals("")) {
					throw new RestServiceException(
							new ErrorDetails("Missing Value in the Field Termination Date", HttpStatus.BAD_REQUEST));
				}
			}
		}
		if (licenseInput.getAction().equalsIgnoreCase("5") || licenseInput.getAction().equalsIgnoreCase("6")) {
			if (licenseInput.getLoaInputList().get(0).getTerminationDate().equals("")) {
				throw new RestServiceException(
						new ErrorDetails("Missing Value in the Field Termination Date", HttpStatus.BAD_REQUEST));
			}
		}
	}
}
