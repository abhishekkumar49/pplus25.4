package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.AGTMASCRED;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.ProducerAddService;
import com.csc.fsg.life.pplus.arch.service.ProducerAddServiceImpl;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.office.bo.CompanyRules;
import com.csc.fsg.life.pplus.producer.copyobject.MassCredentialsRecordCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications : ENH1391 */

public class CsvAgentMassCredentials extends CsvEntity {
	/**
	 * 
	 */
	private static final long serialVersionUID = -2019737731315134115L;
	private transient MassCredentialsRecordCopyObject massCredCpyObject = null;
	private static final Collection<String> exemptProperties = Arrays.asList("taxNumber", "oldCompanyCode",
			"oldAgentId", "newCompanyCode", "newAgentId", "effDate", "agencyNum", "regionCode",
			"addressLine1", "addressLine2", "addressLine3", "addressLine4", "addressLine5", "cityCode", "stateCode", "zipPrefix",
			"zipSuffix", "countryCode", "terminateOldAg", "revertTo","revAgentId","revAgentProf");

	/**
	 * Constructor.
	 * 
	 * @param userContext Encapsulation of user-related information in the current
	 *                    session.
	 * 
	 * @param beanFactory An object, which facilitates access to the
	 *                    framework-provided managed bean functionality.
	 * 
	 * @param headers     An array of strings, whose values reflect column headers,
	 *                    as specified in the first line of the input csv file.<br>
	 *                    Length of this array represents number of columns in the
	 *                    imported file.
	 * 
	 * @param inputLine   A text line holding a series of comma-separated values,
	 *                    which will be used to populate fields of this Entity.
	 * 
	 * @param lineNbr     Line number indicating current position in the input csv
	 *                    file.
	 * 
	 * @exception IOException
	 */
	public CsvAgentMassCredentials(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers,
			String inputLine, int lineNbr) throws IOException {
		super(headers, inputLine);
		logParseActivity(AGTMASCRED, lineNbr);
		setTrxType(ServiceManagerInput.EVENT_MODE_ADD);

		if (isComment())
			return;

		try {
			buildBusinessTransaction(userContext, beanFactory, lineNbr);
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create an instance of the business object, which will be submitted to the
	 * Service Manager as a representation of the corresponding line in the input
	 * file.
	 * 
	 * @param userContext Encapsulation of user-related information in the current
	 *                    session.
	 * 
	 * @param beanFactory An object, which provides access to the framework-provided
	 *                    managed bean functionality.
	 * 
	 * @param lineNbr     Line number indicating position of <em>inputLine</em> in
	 *                    the input csv file.
	 */
	private void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
			throws BusinessObjectException {
		massCredCpyObject = (MassCredentialsRecordCopyObject) beanFactory.getManagedBean("massCredentialsRecord");
		massCredCpyObject.init(userContext);
		buildCustomDefaultValues();
		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(massCredCpyObject, "taxNumber", values.getNextValue() , lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(massCredCpyObject, "oldCompanyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(massCredCpyObject, "oldAgentId", values.getNextValue(),  lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(massCredCpyObject, "newCompanyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(massCredCpyObject, "newAgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		String effectiveDate = values.getNextValue();
		if(effectiveDate.trim().length()!= 0 ) 
			setPropertyValue(massCredCpyObject, "effDate", effectiveDate, lineNbr, values.getLatest1BasedColumn());
		else 
			indicateFailure("Please Enter Effective Date");
		String agencyNumber = values.getNextValue();
		if(agencyNumber.trim().length()!=0)
			agencyNumber= DAOUtils.getJustifiedString(agencyNumber.trim(), 6);

		setPropertyValue(massCredCpyObject, "agencyNum", agencyNumber, lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(massCredCpyObject, "regionCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(massCredCpyObject, "addressLine1", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(massCredCpyObject, "addressLine2", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(massCredCpyObject, "addressLine3", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(massCredCpyObject, "addressLine4", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(massCredCpyObject, "cityCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(massCredCpyObject, "stateCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(massCredCpyObject, "zipPrefix", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		 setPropertyValue(massCredCpyObject, "zipSuffix", values.getNextValue(),lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(massCredCpyObject, "countryCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(massCredCpyObject, "terminateOldAg", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(massCredCpyObject, "revertTo", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		String revAgentId = values.getNextValue();
		if(revAgentId.trim().length()!=0)
			revAgentId= DAOUtils.getJustifiedString(revAgentId.trim(), 10);

		setPropertyValue(massCredCpyObject, "revAgentId", revAgentId, lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(massCredCpyObject, "revAgentProf", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		checkAllRequiredValues(massCredCpyObject);
		validate(massCredCpyObject);
	}

	private void validate(MassCredentialsRecordCopyObject massCredCpyObject) throws BusinessObjectException {
		if (massCredCpyObject.getTaxNumber().trim().length() == 0)
			indicateFailure("Please Enter Tax Number");
		else 
			//massCredCpyObject.setTaxNumber(DAOUtils.getJustifiedString(massCredCpyObject.getTaxNumber().trim(), 15));
			massCredCpyObject.setTaxNumber(massCredCpyObject.getTaxNumber());
		if (massCredCpyObject.getNewAgentId() == null || massCredCpyObject.getNewAgentId().trim().length() == 0) {
			CompanyRules companyRules = (CompanyRules) getBean("companyRules");
			companyRules.init(getUserContext());
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(massCredCpyObject.getNewCompanyCode());
			ProducerAddService producerAddService = new ProducerAddServiceImpl();
			try {
				companyRules = (CompanyRules) producerAddService.inquireNextAvailableAgentId(buildServiceParam(),
						inquiryRequest);
			} catch (ServiceManagerException e) {
				e.printStackTrace();
			} catch (BusinessException e) {
				e.printStackTrace();
			}
			String agentId = companyRules.getNextAvailablePid().toString();
			// Auto generated Agent ID should be of 10 digits with leading
			// zeroes in case its not of 10 digits
			massCredCpyObject.setNewAgentId(getLeadingZeroFilledString(agentId, 10));
		}
		else 
			massCredCpyObject.setNewAgentId(DAOUtils.getJustifiedString(massCredCpyObject.getNewAgentId().trim(), 10));		
		if (massCredCpyObject.getOldAgentId().trim().length() == 0)
			indicateFailure("Please Enter Old Agent Id");
		else 
			massCredCpyObject.setOldAgentId(DAOUtils.getJustifiedString(massCredCpyObject.getOldAgentId().trim(), 10));
	
		if (massCredCpyObject.getOldCompanyCode().trim().length() == 0)
			indicateFailure("Please Enter Old Company Code");
		if (massCredCpyObject.getNewCompanyCode().trim().length()== 0)
			indicateFailure("Please Enter New Company Code");
		if (massCredCpyObject.getAgencyNum().trim().length() == 0) 
			indicateFailure("Please Enter Agency Number");
		if (massCredCpyObject.getRegionCode().trim().length() == 0)
			indicateFailure("Please Enter Region Code");
		else
			checkAllowableValue("RegionCode", "regionCode", massCredCpyObject.getRegionCode());
		if (massCredCpyObject.getAddressLine1().trim().length() == 0)
			indicateFailure("Please Enter Address Line1");
		if (massCredCpyObject.getCityCode().trim().length() == 0)
			indicateFailure("Please Enter City Code");
		if (massCredCpyObject.getStateCode().trim().length() == 0)
			indicateFailure("Please Enter State Code");
		else
			checkAllowableValue("StateCode", "stateCode", massCredCpyObject.getStateCode());
		if (massCredCpyObject.getZipPrefix().trim().length() == 0) 
			indicateFailure("Please Enter Zip Prefix Code");
		if (massCredCpyObject.getZipSuffix().trim().length() == 0) 
			indicateFailure("Please Enter Zip Suffix Code");
		if (massCredCpyObject.getCountryCode().trim().length() == 0)
			indicateFailure("Please Enter Country Code");
		else
			checkAllowableValue("CountryCode", "countryCode", massCredCpyObject.getCountryCode());
		if (massCredCpyObject.getTerminateOldAg().trim().length() == 0)
			indicateFailure("Please Enter Terminate Old Agent Id");
		if (massCredCpyObject.getRevertTo().trim().length() == 0)
			indicateFailure("Please Enter Revert-To Value");
		if ((massCredCpyObject.getCountryCode().trim().equalsIgnoreCase("US"))
				&& (!massCredCpyObject.getZipPrefix().matches("[0-9]+") || massCredCpyObject.getZipPrefix().trim().length()!=5)) {
			indicateFailure("Please Enter Valid Zip Code");
		}
		if((massCredCpyObject.getTerminateOldAg().equals("Y") && massCredCpyObject.getRevertTo().equals("AP"))
				&& (massCredCpyObject.getRevAgentId().isEmpty() || massCredCpyObject.getRevAgentProf().isEmpty())) {
			indicateFailure(" Rev agent id or revAgent profile cant be empty ");
		}
	}

	/**
	 * Fills leading zeroes in a string to the specified size.
	 **/
	public static String getLeadingZeroFilledString(String str, int size) {
		if (str == null)
			return "";
		else {
			StringBuffer justifyString = new StringBuffer();
			int adjustmentLength = size - str.trim().length();
			for (int i = 0; i < adjustmentLength; i++)
				justifyString.append('0');
			return justifyString.toString() + str.trim();
		}
	}
	
	/**
	 * Indicate whether copy object in this Entity represents root level of the
	 * corresponding copybook. Only copy object from root-level Entities are
	 * directly submitted to Service Manager. Copy objects from other Entities may
	 * be submitted only when referenced as child objects of root-level copy
	 * objects.
	 * 
	 * @return A flag indicating whether the copy object in this Entity is at root
	 *         level of the copybook.
	 */
	@Override
	public boolean isRootCopybook() {
		return true;
	}

	/**
	 * This method, is used to override the edit for value of a required field. Such
	 * override can be useful if a field is marked as required, but only in a
	 * specific context of other values held by the copy object.<br>
	 * In such cases a custom implementation of the method may be provided in a
	 * subclass, and provide finer granularity of the edit.
	 * 
	 * @param propertyName Name of the property representing the potentially
	 *                     required field.
	 * 
	 * @return A flag indicating whether the property indicated by
	 *         <em>propertyName</em> should be exempted from the regular edit. The
	 *         default value is <em>false</em>.
	 * 
	 */
	@Override
	protected boolean isExemptFromBeingRequired(String propertyName) {
		if (exemptProperties.contains(propertyName))
			return true;

		return super.isExemptFromBeingRequired(propertyName);
	}

	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */

	@Override
	public CsvEntityType getEntityType() {
		return AGTMASCRED;
	}

	/**
	 * This method is used to obtain the instance of copy object of applicable type,
	 * populated with data extracted from the csv file line corresponding to this
	 * object.
	 * 
	 * @return The initialized and populated value of the copy object.
	 */
	@Override
	public CopyObject getCopyObject() {
		return massCredCpyObject;
	}

	/**
	 * This method is used to obtain the output of the method
	 * <code>getCopyObject()</code> wrapped in a container object, along with
	 * associated data, such as Event Id.
	 * 
	 * @return The container with copy object and associated data.
	 */
	@Override
	public BatchInputItem getImportInputItem() {
		return new BatchInputItem("E0517", getCopyObject(), getTrxType());
	}

	/**
	 * A custom implementation for setting default values, if user is not passing
	 * any data
	 * 
	 * @throws BusinessObjectException
	 */
	@Override
	protected void buildCustomDefaultValues() throws BusinessObjectException {
		//massCredCpyObject.setRevertTo("NA");
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily for
	 * debugging.
	 */
	@Override
	public String toString() {
		if (massCredCpyObject != null)
			return massCredCpyObject.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}

}
