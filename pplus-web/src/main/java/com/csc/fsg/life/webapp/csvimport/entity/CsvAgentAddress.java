package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.ADDR;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;

import org.primefaces.component.remotecommand.RemoteCommandRenderer;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.AddressTemplateMaintenanceService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;
import com.csc.fsg.life.pplus.producer.copyobject.AddressDetailCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;

/* Modifications : ENH1259, T0199, ENH1312 */

public class CsvAgentAddress
	extends CsvEntity
{
	private static final long serialVersionUID = -2392348234346897197L;

	private transient AddressDetailCopyObject address = null;
	private static final Collection<String> exemptProperties = Arrays.asList("addressLine1", "cityCode", "stateCode", "zipPostalCode", "countryCode");
	private FacesErrorUtil errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.template.AddressTemplateMaintenanceCustom");
	String referAddressId=null;
	String referRecordType=null;
	String refAddType=null;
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
	public CsvAgentAddress(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(ADDR, lineNbr);
		setTrxType(ServiceManagerInput.EVENT_MODE_ADD);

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
		throws BusinessObjectException
	{
		address = (AddressDetailCopyObject) beanFactory.getManagedBean("addressDetail");
		address.init(userContext);
		address.setLastChgOperator(userContext.getUserId8().toUpperCase());
		address.setLastChgDate(new Date());
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(address, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(address, "addressId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(address, "recordType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(address, "addressType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(address, "physicalRefer", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(address, "addressLine1", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(address, "addressLine2", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(address, "addressLine3", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(address, "addressLine4", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(address, "cityCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(address, "stateCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		
		StringBuffer buf = new StringBuffer(values.getNextValue());
		while (buf.length() < 5)
			buf.append(' ');
		String sufix = values.getNextValue().toString();
		buf.append(sufix);
		setPropertyValue(address, "zipPostalCode", buf.toString(), lineNbr, values.getLatest1BasedColumn());
		
		setPropertyValue(address, "countryCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		referAddressId = values.getNextValue();
		int referAddressIdColumnNo = values.getLatest1BasedColumn();

		referRecordType = values.getNextValue();
		int referRecordTypeColumnNo = values.getLatest1BasedColumn();
		
	
		if (referRecordType.equals("01") || referRecordType.equals("1")) {
			if (referAddressId.length() <= 10)
				referAddressId = DAOUtils.getJustifiedString(referAddressId, 10);
		} else if (referRecordType.equals("02") || referRecordType.equals("2")) {
			if (referAddressId.length() <= 6)
				referAddressId = DAOUtils.getJustifiedString(referAddressId, 10);
			else
				referAddressId = "referAddressId" + referAddressId;
		}
		if(referAddressId.equalsIgnoreCase("*")){
			setPropertyValue(address, "referAddressId", "", lineNbr, referAddressIdColumnNo);
		}else{
			setPropertyValue(address, "referAddressId", referAddressId, lineNbr, referAddressIdColumnNo);
		}
		
		if(referRecordType.equalsIgnoreCase("*")){
			setPropertyValue(address, "referRecordType", "", lineNbr, referRecordTypeColumnNo);
		}else{
			setPropertyValue(address, "referRecordType", referRecordType, lineNbr, referRecordTypeColumnNo);
		}
		
		
		refAddType = values.getNextValue();
		if(refAddType.equalsIgnoreCase("*")){
			setPropertyValue(address, "referAddressType", "", lineNbr, values.getLatest1BasedColumn());
		}else{
			setPropertyValue(address, "referAddressType", refAddType, lineNbr, values.getLatest1BasedColumn());
		}
		
		setPropertyValue(address, "invalidAddInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		address.setReferCompCode(address.getCompanyCode());
		
		AddressDetail addressDetail = null;
		try {
			addressDetail = fetchCurrentRecord(address.getCompanyCode(), address.getAddressId(), 
					address.getAddressType().toString(), address.getRecordType().toString());
			
		} catch (BusinessException e) {
			//indicateFailure(e.getMessage());
			//return;
		}
		if(addressDetail != null){
			setNonKeyFields(address, addressDetail);
		}
		if(!(address.getInvalidAddInd().trim().equalsIgnoreCase("Y") || address.getInvalidAddInd().trim().equalsIgnoreCase("N"))) {	
		indicateFailure(errorUtil.getMessage("invalid_addr_Ind"));
		}
		checkAllRequiredValues(address);
	}

	private void setNonKeyFields(AddressDetailCopyObject address, AddressDetail addressDetail) {
		String physicalRef = null;
	
		try {
			if (address.getPhysicalRefer().equals("*")) {
				address.setPhysicalReferInd("N");
				address.setPhysicalRefer(addressDetail.getPhysicalRefer());
			} else {
				address.setPhysicalReferInd("Y");
			}

			if (address.getPhysicalRefer().trim().equalsIgnoreCase("P"))
				setPhysicalAddressFields(address, addressDetail);
			else if (address.getPhysicalRefer().trim().equalsIgnoreCase("R"))
				setReferentialAddressFields(address, addressDetail);
			
			
		} catch (CopyObjectException e) {
			e.printStackTrace();
		}
	}

	private void setReferentialAddressFields(AddressDetailCopyObject address, AddressDetail addressDetail) {
		
		try {
			address.setAmiAddressLine1Ind("Y");
			address.setAddressLine1("");
			
			address.setAmiAddressLine2Ind("Y");
			address.setAddressLine2("");
			
			address.setAmiAddressLine3Ind("Y");
			address.setAddressLine3("");
			
			address.setAmiAddressLine4Ind("Y");
			address.setAddressLine4("");
			
			address.setCityInd("Y");
			address.setCityCode("");
			
			address.setStateInd("Y");
			address.setStateCode("");
			
			address.setZipCodeInd("Y");
			address.setZipPostalCode("");
			
			address.setCountryInd("Y");
			address.setCountryCode("");	
				
			if (referAddressId.equals("*")) {
				address.setRefAddressIdInd("N");
				address.setReferAddressId(addressDetail.getReferAddressId());
			} else {
				address.setRefAddressIdInd("Y");
			}
			
			if (referRecordType.equals("*")) {
				address.setRefRecordTypeInd("N");
				address.setReferAddressType(addressDetail.getReferRecordType());
				
			} else {
				address.setRefRecordTypeInd("Y");
			}
			
			if (refAddType.equals("*")) {
				address.setRefAddressTypeInd("N");
				address.setReferAddressType(addressDetail.getReferAddressType());
			} else {
				address.setRefAddressTypeInd("Y");
			}

			if (address.getInvalidAddInd().equals("*")) {
				address.setInvalidAmiAddInd("N");
				address.setInvalidAddInd(addressDetail.getInvalidAddInd());
			} else {
				address.setInvalidAmiAddInd("Y");
			}
		} catch (CopyObjectException e) {
			e.printStackTrace();
		}

	}

	private void setPhysicalAddressFields(AddressDetailCopyObject address, AddressDetail addressDetail) {
		try {
			if (address.getAddressLine1().equals("*")) {
				address.setAmiAddressLine1Ind("N");
				address.setAddressLine1(addressDetail.getAddressLine1());
			} else {
				address.setAmiAddressLine1Ind("Y");
			}
			
			if (address.getAddressLine2().equals("*")) {
				address.setAmiAddressLine2Ind("N");
				address.setAddressLine2(addressDetail.getAddressLine2());
			} else {
				address.setAmiAddressLine2Ind("Y");
			}
			
			if (address.getAddressLine3().equals("*")) {
				address.setAmiAddressLine3Ind("N");
				address.setAddressLine3(addressDetail.getAddressLine3());
			} else {
				address.setAmiAddressLine3Ind("Y");
			}
			
			if (address.getAddressLine4().equals("*")) {
				address.setAmiAddressLine4Ind("N");
				address.setAddressLine4(addressDetail.getAddressLine4());
			} else {
				address.setAmiAddressLine4Ind("Y");
			}
			
			if (address.getCityCode().equals("*")) {
				address.setCityInd("N");
				address.setCityCode(addressDetail.getCityCode());
			} else {
				address.setCityInd("Y");
			}
			
			if (address.getStateCode().equals("*")) {
				address.setStateInd("N");
				address.setStateCode(addressDetail.getStateCode());
			} else {
				address.setStateInd("Y");
			}

			if (address.getZipPostalCode().equals("*")) {
				address.setZipCodeInd("N");
				address.setZipPostalCode(addressDetail.getZipPostalCode());
			} else {
				address.setZipCodeInd("Y");
			}

			if (address.getCountryCode().equals("*")) {
				address.setCountryInd("N");
				address.setCountryCode(addressDetail.getCountryCode());
			} else {
				address.setCountryInd("Y");
			}
			
			// Set All Referential fields as blank
			if (referAddressId.equals("*") || !referAddressId.trim().equals("")) {
				indicateFailure(errorUtil.getMessage("ref_addr_id"));
			} else {
				address.setRefAddressIdInd("Y");
			}

			if (referRecordType.equals("*") || !referRecordType.trim().equals("")) {
				indicateFailure(errorUtil.getMessage("ref_rcrd_type"));
			} else {
				address.setRefRecordTypeInd("Y");
			}
			
			if (refAddType.equals("*") || !refAddType.trim().equals("")) {
				indicateFailure(errorUtil.getMessage("ref_addr_type"));
			} else {
				address.setRefAddressTypeInd("Y");
			}

			if (address.getInvalidAddInd().equals("*")) {
				address.setInvalidAmiAddInd("N");
				address.setInvalidAddInd(addressDetail.getInvalidAddInd());
			} else {
				address.setInvalidAmiAddInd("Y");
			}
		} catch (CopyObjectException e) {
			e.printStackTrace();
		}
	}
	
	private AddressDetail fetchCurrentRecord(String companyCode, String addrId, String addrType, String rcrdType)
			throws BusinessException {
		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		inquiryRequest.setCompanyCode(companyCode);
		inquiryRequest.setAddressId(DAOUtils.getJustifiedString(addrId, 10));
		inquiryRequest.setAddressType(new Long(addrType));
		inquiryRequest.setAddressRecordType(new Long("01"));
		
		return  (AddressDetail) getAddressTemplateMaintenanceService().inquire(param, inquiryRequest);

	}	

	/**
	 * Build default values, which are not maintained through AVM.
	 */
	@Override
	protected void buildCustomDefaultValues()
		throws BusinessObjectException
	{
		super.buildCustomDefaultValues();
		address.setEffectiveDate(new Date());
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
		// For referential addresses, the physical address information is not
		// required.
		if (address.getPhysicalRefer().equals("R"))
			if (exemptProperties.contains(propertyName))
				return true;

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
		return ADDR;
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
		return address;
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
		return new BatchInputItem("E0304", getCopyObject(), getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (address != null)
			return address.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
