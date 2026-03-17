package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.OFFICECHG;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.AddressTemplateMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.OfficeService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.office.copyobject.AgencyCBCopyObject;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;

/* Modifications: ENH1312 */

public class CsvOfficeChange
	extends CsvEntity
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1733461764451301893L;
	private transient AgencyCBCopyObject office = null;
	private static final Collection<String> exemptProperties = Arrays.asList("agencyNumber", "effectiveDate", "agencyType", "agencyState", "agencyName",
																	"addressLine1", "cityCode", "stateCode", "zipPostalCode", "countryCode");
	private FacesErrorUtil  errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.organization.OfficeCustom");

	private String zPrefix="";
	private String zSuffix="";
	
	/**
	 * Gets the OfficeService business service.
	 * @return The service.
	 */
	public OfficeService getOfficeService() {
		return (OfficeService)getService("officeService");
	}

	/**
	 * Gets the AddressTemplateMaintenanceService business service.
	 * @return The service.
	 */
	public AddressTemplateMaintenanceService getAddressTemplateMaintenanceService() {
		return (AddressTemplateMaintenanceService)getService("addressTemplateMaintenanceService");
	}
	
	/**
	 * Constructor.
	 * 
	 * @param userContext
	 *        Encapsulation of user-related information in the current session.
	 * 
	 * @param beanFactory
	 *        An object, which facilitates access to the framework-provided
	 *        managed bean functionality.
	 * 
	 * @param headers
	 *        An array of strings, whose values reflect column headers, as
	 *        specified in the first line of the input csv file.<br>
	 *        Length of this array represents number of columns in the imported
	 *        file.
	 * 
	 * @param inputLine
	 *        A text line holding a series of comma-separated values, which will
	 *        be used to populate fields of this Entity.
	 * 
	 * @param lineNbr
	 *        Line number indicating current position in the input csv file.
	 * 
	 * @exception IOException
	 */
	public CsvOfficeChange(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(OFFICECHG, lineNbr);
		setTrxType(ServiceManagerInput.EVENT_MODE_UPDATE);

		if (isComment())
			return;

		try
		{
			buildBusinessTransaction(userContext, beanFactory, lineNbr);
		}
		catch (BusinessObjectException e)
		{
			e.printStackTrace();
		}
	}

	/**
	 * Create an instance of the business object, which will be submitted to the
	 * Service Manager as a representation of the corresponding line in the
	 * input file.
	 * 
	 * @param userContext
	 *        Encapsulation of user-related information in the current session.
	 * 
	 * @param beanFactory
	 *        An object, which provides access to the framework-provided managed
	 *        bean functionality.
	 * 
	 * @param lineNbr
	 *        Line number indicating position of <em>inputLine</em> in the input
	 *        csv file.
	 */
	private void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
			throws BusinessObjectException {
		office = (AgencyCBCopyObject) beanFactory.getManagedBean("agencyCB");
		office.init(userContext);
		office.setLastChangeOperator(userContext.getUserId8());
		office.setLastChangeDate(new Date());
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(office, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(office, "agencyNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		setPropertyValue(office, "agencyName", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(office, "agencyType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		setPropertyValue(office, "effectiveDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		try {
			AgencyModel agency=fetchMprRecord(office);
			if(agency != null){
				setNonKeyFields(values, lineNbr,agency);
				checkAllRequiredValues(office);
			}
			else{
				indicateFailure(errorUtil.getMessage("No_Agency_Found"));
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (BusinessException e) {
			indicateFailure(e.getMessage());
			return;
		}
	}

	private void setNonKeyFields(ValueTracker values, int lineNbr, AgencyModel agency) {
		String terminationDate = null;
		String dartTranslate = null;
		String dartEffectiveDate = null;
		String dartTerminDate = null;
		String managementAgent = null;
		String addressLine1 = null;
		String addressLine2 = null;
		String addressLine3 = null;
		String addressLine4 = null;
		String cityCode = null;
		String stateCode = null;
		String zipPrefix = null;
		String zipSuffix = null;
		String countryCode = null;
		String advanceInterestRateCode = null;
		String secondaryInterestRateCode = null;
		String userArea1 = null;
		try {
			if (office.getAgencyName().equals("*")) {
				office.setAgencyNameInd("N");
				office.setAgencyName(agency.getAgencyName());
			} else {
				office.setAgencyNameInd("Y");
			}

			if (office.getAgencyType().equals("*")) {
				office.setAgencyTypeInd("N");
				office.setAgencyType(agency.getAgencyType());
			} else {
				office.setAgencyTypeInd("Y");
			}
			
			terminationDate = values.getNextValue();
			if (terminationDate.equals("*")) {
				office.setTerminationDateInd("N");
				setPropertyValue(office, "terminationDate", formatDate(agency.getTerminationDte()), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				office.setTerminationDateInd("Y");
				if (terminationDate != null && !terminationDate.trim().equals(""))
					setPropertyValue(office, "terminationDate", terminationDate, lineNbr,
							values.getLatest1BasedColumn());
			}

			dartTranslate = values.getNextValue();
			if (dartTranslate.equals("*")) {
				office.setDartTranslateInd("N");
				setPropertyValue(office, "dartTranslate", agency.getDartTranslate(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				office.setDartTranslateInd("Y");
				setPropertyValue(office, "dartTranslate", dartTranslate, lineNbr, values.getLatest1BasedColumn());
			}

			dartEffectiveDate = values.getNextValue();
			if (dartEffectiveDate.equals("*")) {
				office.setDartEffectiveDateInd("N");
				setPropertyValue(office, "dartEffectiveDate", formatDate(agency.getDartEffectiveDte()), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				office.setDartEffectiveDateInd("Y");
				setPropertyValue(office, "dartEffectiveDate", dartEffectiveDate, lineNbr,
						values.getLatest1BasedColumn());
			}

			dartTerminDate = values.getNextValue();
			if (dartTerminDate.equals("*")) {
				office.setDartTerminDateInd("N");
				setPropertyValue(office, "dartTerminDate", formatDate(agency.getDartTerminDte()), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				office.setDartTerminDateInd("Y");
				setPropertyValue(office, "dartTerminDate", dartTerminDate, lineNbr, values.getLatest1BasedColumn());
			}

			managementAgent = values.getNextValue();
			if (managementAgent.equals("*")) {
				office.setManagementAgentInd("N");
				setPropertyValue(office, "managementAgent",  DAOUtils.getJustifiedString(agency.getManagementAgent().trim(), 10), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				office.setManagementAgentInd("Y");
				setPropertyValue(office, "managementAgent",  DAOUtils.getJustifiedString(managementAgent.trim(), 10), lineNbr, values.getLatest1BasedColumn());
			}
			// fetch ADDR
			AddressDetail addressDetail = null;

			try {
				addressDetail = fetchAddrCurrentRecord(office.getCompanyCode(), office.getAgencyNumber());
				if (addressDetail != null) {
					addressLine1 = values.getNextValue();
					if (addressLine1.equals("*")) {
						setPropertyValue(office, "addressLine1", addressDetail.getAddressLine1(), lineNbr,
								values.getLatest1BasedColumn());
					} else {
						setPropertyValue(office, "addressLine1", addressLine1, lineNbr, values.getLatest1BasedColumn());
					}

					addressLine2 = values.getNextValue();
					if (addressLine2.equals("*")) {
						setPropertyValue(office, "addressLine2", addressDetail.getAddressLine2(), lineNbr,
								values.getLatest1BasedColumn());
					} else {
						setPropertyValue(office, "addressLine2", addressLine2, lineNbr, values.getLatest1BasedColumn());
					}

					addressLine3 = values.getNextValue();
					if (addressLine3.equals("*")) {
						setPropertyValue(office, "addressLine3", addressDetail.getAddressLine3(), lineNbr,
								values.getLatest1BasedColumn());
					} else {
						setPropertyValue(office, "addressLine3", addressLine3, lineNbr, values.getLatest1BasedColumn());
					}

					addressLine4 = values.getNextValue();
					if (addressLine4.equals("*")) {
						setPropertyValue(office, "addressLine4", addressDetail.getAddressLine4(), lineNbr,
								values.getLatest1BasedColumn());
					} else {
						setPropertyValue(office, "addressLine4", addressLine4, lineNbr, values.getLatest1BasedColumn());
					}

					cityCode = values.getNextValue();
					if (cityCode.equals("*")) {
						setPropertyValue(office, "cityCode", addressDetail.getCityCode(), lineNbr,
								values.getLatest1BasedColumn());
					} else {
						setPropertyValue(office, "cityCode", cityCode, lineNbr, values.getLatest1BasedColumn());
					}

					stateCode = values.getNextValue();
					if (stateCode.equals("*")) {
						setPropertyValue(office, "stateCode", addressDetail.getStateCode(), lineNbr,
								values.getLatest1BasedColumn());
					} else {
						setPropertyValue(office, "stateCode", stateCode, lineNbr, values.getLatest1BasedColumn());
					}

					// split Zip
					splitZip(addressDetail.getZipPostalCode());

					zipPrefix = values.getNextValue();
					if (zipPrefix.equals("*")) {

						setPropertyValue(office, "zipPrefix", zPrefix.trim(), lineNbr, values.getLatest1BasedColumn());
					} else {
						setPropertyValue(office, "zipPrefix", zipPrefix, lineNbr, values.getLatest1BasedColumn());
					}

					zipSuffix = values.getNextValue();
					if (zipSuffix.equals("*")) {
						setPropertyValue(office, "zipSuffix", zSuffix.trim(), lineNbr, values.getLatest1BasedColumn());
					} else {
						setPropertyValue(office, "zipSuffix", zipSuffix, lineNbr, values.getLatest1BasedColumn());
					}
					zPrefix="";
					zSuffix="";
					
					countryCode = values.getNextValue();
					if (countryCode.equals("*")) {
						setPropertyValue(office, "countryCode", addressDetail.getCountryCode(), lineNbr,
								values.getLatest1BasedColumn());
					} else {
						setPropertyValue(office, "countryCode", countryCode, lineNbr, values.getLatest1BasedColumn());
					}
				} else {
					indicateFailure(errorUtil.getMessage("No_Agent_Addr"));
				}
			} catch (BusinessException e) {
				e.printStackTrace();
			}

			advanceInterestRateCode = values.getNextValue();
			if (advanceInterestRateCode.equals("*")) {
				office.setAdvanceInterestRateInd("N");
				setPropertyValue(office, "advanceInterestRateCode", agency.getAdvIntRateCode(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				office.setAdvanceInterestRateInd("Y");
				setPropertyValue(office, "advanceInterestRateCode", advanceInterestRateCode, lineNbr,
						values.getLatest1BasedColumn());
			}

			secondaryInterestRateCode = values.getNextValue();
			if (secondaryInterestRateCode.equals("*")) {
				office.setSecondaryInterestRateInd("N");
				setPropertyValue(office, "secondaryInterestRateCode", agency.getSecIntRateCode(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				office.setSecondaryInterestRateInd("Y");
				setPropertyValue(office, "secondaryInterestRateCode", secondaryInterestRateCode, lineNbr,
						values.getLatest1BasedColumn());
			}

			userArea1 = values.getNextValue();
			if (userArea1.equals("*")) {
				office.setUserArea1Ind("N");
				setPropertyValue(office, "userArea1", agency.getUserArea1(), lineNbr, values.getLatest1BasedColumn());
			} else {
				office.setUserArea1Ind("Y");
				setPropertyValue(office, "userArea1", userArea1, lineNbr, values.getLatest1BasedColumn());
			}

		} catch (CopyObjectException e) {
			e.printStackTrace();
		}
	}
	
	private void splitZip(String zipPostalCode) {
		char[] charArr = zipPostalCode.toCharArray();
		for (int i = 0; i <= charArr.length - 1; i++) {
			if (i <= 4) {
				zPrefix = zPrefix + charArr[i];
			} else {
				zSuffix = zSuffix + charArr[i];
			}
		}
	}

	public AgencyModel fetchMprRecord(AgencyCBCopyObject offc) throws DataAccessException, BusinessException {
		AgencyModel requestData = (AgencyModel) getBean("agencyModel");
		requestData.setCompanyCode(offc.getCompanyCode());
		requestData.setAgencyNumber(offc.getAgencyNumber());
		requestData.setEffectiveDte(offc.getEffectiveDate());

		List<AgencyModel> agencyData = getOfficeService().getAgencyList(getUserContext(), requestData);
		if (agencyData.size() > 0)
			return agencyData.get(0);
		else
			return null;
	}

	private AddressDetail fetchAddrCurrentRecord(String companyCode, String addrId) throws BusinessException {
		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAddressId(DAOUtils.getJustifiedString(addrId, 10));
		inquiryRequest.setAddressType(new Long("01"));
		inquiryRequest.setAddressRecordType(new Long("02"));

		return (AddressDetail) getAddressTemplateMaintenanceService().inquire(param, inquiryRequest);

	}	
	/**
	 * Build default values, which are not maintained through AVM.
	 */
	@Override
	protected void buildCustomDefaultValues()
		throws BusinessObjectException
	{
		super.buildCustomDefaultValues();
		office.setEffectiveDate(new Date());
	}

	/**
	 * This method, is used to override the edit for value of a required field.
	 * Such override can be useful if a field is marked as required, but only in
	 * a specific context of other values held by the copy object.<br>
	 * In such cases a custom implementation of the method may be provided in a
	 * subclass, and provide finer granularity of the edit.
	 * 
	 * @param propertyName
	 *        Name of the property representing the potentially required field.
	 * 
	 * @return A flag indicating whether the property indicated by
	 *         <em>propertyName</em> should be exempted from the regular edit.
	 *         The default value is <em>false</em>.
	 * 
	 */
	@Override
	protected boolean isExemptFromBeingRequired(String propertyName)
	{
		return super.isExemptFromBeingRequired(propertyName);
	}

	/**
	 * Indicate whether copy object in this Entity represents root level of the
	 * corresponding copybook. Only copy object from root-level Entities are
	 * directly submitted to Service Manager. Copy objects from other Entities
	 * may be submitted only when referenced as child objects of root-level copy
	 * objects.
	 * 
	 * @return A flag indicating whether the copy object in this Entity is at
	 *         root level of the copybook.
	 */
	@Override
	public boolean isRootCopybook()
	{
		return true;
	}

	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType()
	{
		return OFFICECHG;
	}

	/**
	 * This method is used to obtain the instance of copy object of applicable
	 * type, populated with data extracted from the csv file line corresponding
	 * to this object.
	 * 
	 * @return The initialized and populated value of the copy object.
	 */
	@Override
	public CopyObject getCopyObject()
	{
		return office;
	}

	/**
	 * This method is used to obtain the output of the method
	 * <code>getCopyObject()</code> wrapped in a container object, along with
	 * associated data, such as Event Id.
	 * 
	 * @return The container with copy object and associated data.
	 */
	@Override
	public BatchInputItem getImportInputItem()
	{
		return new BatchInputItem("E0300", getCopyObject(), getTrxType());
	}

	public String formatDate(Date date) {
		String dateStr = "";
		if (date != null) {
			DateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");
			dateStr = dateFormat.format(date);
			return dateStr;
		}
		return dateStr;
	}
	
}