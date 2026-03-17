package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.LIC;
import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.LICCHG;

import java.io.IOException;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.copyobject.ProducerLicenseSegmentCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications: ENH1312 */

public class CsvAgentLicenseChange
	extends CsvEntity
{
	private static final long serialVersionUID = -2898822727966025195L;
	private transient ProducerLicenseSegmentCopyObject license = null;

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
	public CsvAgentLicenseChange(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
			throws IOException
	{
		super(headers, inputLine);
		logParseActivity(LIC, lineNbr);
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
	
	private void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
			throws BusinessObjectException
	{
		license = (ProducerLicenseSegmentCopyObject) beanFactory.getManagedBean("producerLicenseSegment");
		license.init(userContext);
		license.setLastChangeOperator(userContext.getUserId8());
		license.setLastChangeDate(new Date());
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(license, "mstrAgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(license, "stateCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(license, "licenseType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setNonKeyFields(values, lineNbr);
		license.setRecordType("LICENSE");
		license.setMstrCompanyCode("TCC");
		checkAllRequiredValues(license);
	}
	
	private void setNonKeyFields(ValueTracker values, int lineNbr) {
		try {
			String licNumber = null;
			String corporateAgentId = null;
			String licRenewalDate = null;
			String countryCode = null;
			String residentInd = null;
			String userArea1 = null;

			licNumber = values.getNextValue();
			if (licNumber.equals("*")) {
				license.setLicenseNumberInd("N");
				setPropertyValue(license, "licenseNumber", "", lineNbr, values.getLatest1BasedColumn());
			} else {
				license.setLicenseNumberInd("Y");
				setPropertyValue(license, "licenseNumber", licNumber, lineNbr, values.getLatest1BasedColumn());
			}

			corporateAgentId = values.getNextValue();
			if (corporateAgentId.equals("*")) {
				license.setCorporateAgentIdInd("N");
				setPropertyValue(license, "corporateAgentId", "", lineNbr, values.getLatest1BasedColumn());
			} else {
				license.setCorporateAgentIdInd("Y");
				setPropertyValue(license, "corporateAgentId", corporateAgentId, lineNbr,
						values.getLatest1BasedColumn());
			}

			licRenewalDate = values.getNextValue();
			if (licRenewalDate.equals("*")) {
				license.setLicExpirationDateInd("N");
				licRenewalDate = "99991231";
				setPropertyValue(license, "licExpirationDate", licRenewalDate, lineNbr, values.getLatest1BasedColumn());
			} else {
				license.setLicExpirationDateInd("Y");
				setPropertyValue(license, "licExpirationDate", licRenewalDate, lineNbr, values.getLatest1BasedColumn());
			}

			countryCode = values.getNextValue();
			if (countryCode.equals("*")) {
				license.setCountryCodeInd("N");
				setPropertyValue(license, "countryCode", "", lineNbr, values.getLatest1BasedColumn());
			} else {
				license.setCountryCodeInd("Y");
				setPropertyValue(license, "countryCode", countryCode, lineNbr, values.getLatest1BasedColumn());
			}

			residentInd = values.getNextValue();
			if (residentInd.equals("*")) {
				license.setResidentAmiInd("N");
				setPropertyValue(license, "residentInd", "", lineNbr, values.getLatest1BasedColumn());
			} else {
				license.setResidentAmiInd("Y");
				setPropertyValue(license, "residentInd", residentInd, lineNbr, values.getLatest1BasedColumn());
			}

			userArea1 = values.getNextValue();
			if (userArea1.equals("*")) {
				license.setUserAreaInd("N");
				setPropertyValue(license, "userArea", "", lineNbr, values.getLatest1BasedColumn());
			} else {
				license.setUserAreaInd("Y");
				setPropertyValue(license, "userArea", userArea1, lineNbr, values.getLatest1BasedColumn());
			}
		} catch (CopyObjectException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public boolean isRootCopybook()
	{
		return true;
	}
	
	@Override
	public CopyObject getCopyObject()
	{
		return license;
	}

	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType()
	{
		return LICCHG;
	}
	
	@Override
	public BatchInputItem getImportInputItem()
	{
		return new BatchInputItem("E0511", getCopyObject(),getTrxType());
	}

}
