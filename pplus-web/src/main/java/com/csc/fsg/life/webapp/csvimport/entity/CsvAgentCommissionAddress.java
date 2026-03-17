package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.ACRADDR;

import java.io.IOException;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.pplus.arch.service.AddressTemplateMaintenanceService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.copyobject.AMICommissionAddressCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications: PPLUS-2602, ENH1312, PPLUSDEV-10670 */

public class CsvAgentCommissionAddress
	extends CsvEntity
{
	private static final long serialVersionUID = -5466579851654017410L;

	private transient AMICommissionAddressCopyObject commissionAddress = null;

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
	public CsvAgentCommissionAddress(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(ACRADDR, lineNbr);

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
		commissionAddress = (AMICommissionAddressCopyObject) beanFactory.getManagedBean("amiCommissionAddress");
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(commissionAddress, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionAddress, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionAddress, "agentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		String terminationDate = values.getNextValue();
		if(terminationDate != null && !terminationDate.trim().equals(""))
			setPropertyValue(commissionAddress, "terminationDate", terminationDate, lineNbr, values.getLatest1BasedColumn());
		
		setPropertyValue(commissionAddress, "addressType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setNonKeyFields(values,lineNbr);
		checkAllRequiredValues(commissionAddress);
		validate();

	}
	
	private void setNonKeyFields(ValueTracker values, int lineNbr) {
		String refCompCd = null;
		String refAddrId = null;
		String refRcrdType = null;
		String refAddrtype = null;
		try {
			refCompCd = values.getNextValue();
			if (refCompCd.equalsIgnoreCase("*")) {
				commissionAddress.setAmiReferCompCodeInd("N");
				setPropertyValue(commissionAddress, "referCompCode", "", lineNbr, values.getLatest1BasedColumn());
			} else {
				commissionAddress.setAmiReferCompCodeInd("Y");
				setPropertyValue(commissionAddress, "referCompCode", refCompCd, lineNbr,
						values.getLatest1BasedColumn());
			}

			refAddrId = values.getNextValue();
			if (refAddrId.equalsIgnoreCase("*")) {
				commissionAddress.setAmiReferAddressIdInd("N");
				setPropertyValue(commissionAddress, "referAddressId", "", lineNbr, values.getLatest1BasedColumn());
			} else {
				commissionAddress.setAmiReferAddressIdInd("Y");
				setPropertyValue(commissionAddress, "referAddressId", refAddrId, lineNbr,
						values.getLatest1BasedColumn());
			}

			refRcrdType = values.getNextValue();
			if (refRcrdType.equalsIgnoreCase("*")) {
				commissionAddress.setAmiReferRecordTypeInd("N");
				setPropertyValue(commissionAddress, "referRecordType", "", lineNbr, values.getLatest1BasedColumn());
			} else {
				commissionAddress.setAmiReferRecordTypeInd("Y");
				setPropertyValue(commissionAddress, "referRecordType", refRcrdType, lineNbr,
						values.getLatest1BasedColumn());
			}

			refAddrtype = values.getNextValue();
			if (refAddrtype.equalsIgnoreCase("*")) {
				commissionAddress.setAmiReferAddressTypeInd("N");
				setPropertyValue(commissionAddress, "referAddressType", "", lineNbr, values.getLatest1BasedColumn());
			} else {
				commissionAddress.setAmiReferAddressTypeInd("Y");
				setPropertyValue(commissionAddress, "referAddressType", refAddrtype, lineNbr,
						values.getLatest1BasedColumn());
			}
		} catch (CopyObjectException e) {
			e.printStackTrace();
		}
	}
	
	private void validate() {
		checkAllowableValue("AddressType", "addressType", commissionAddress.getAddressTypeAlfa());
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
		return ACRADDR;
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
		return commissionAddress;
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
		return new BatchInputItem("E0312", getCopyObject(),getTrxType());
	}
	
	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (commissionAddress != null)
			return commissionAddress.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
