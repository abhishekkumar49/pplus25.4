package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.OFFICE;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.office.copyobject.AgencyCBCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications: ENH1312 */

public class CsvOffice
	extends CsvEntity
{
	/**
	 * 
	 */
	private static final long serialVersionUID = -3340879931571257150L;
	private transient AgencyCBCopyObject office = null;
	private static final Collection<String> exemptProperties = Arrays.asList("agencyNumber", "effectiveDate", "agencyType", "agencyState", "agencyName",
																	"addressLine1", "cityCode", "stateCode", "zipPostalCode", "countryCode");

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
	public CsvOffice(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(OFFICE, lineNbr);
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
		
		String terminationDate = values.getNextValue();
		if(terminationDate != null && !terminationDate.trim().equalsIgnoreCase(""))
			setPropertyValue(office, "terminationDate", terminationDate, lineNbr, values.getLatest1BasedColumn());
		
		setPropertyValue(office, "dartTranslate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(office, "dartEffectiveDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(office, "dartTerminDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		String managementAgent = values.getNextValue();
		setPropertyValue(office, "managementAgent", DAOUtils.getJustifiedString(managementAgent.trim(), 10), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(office, "addressLine1", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(office, "addressLine2", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(office, "addressLine3", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(office, "addressLine4", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(office, "cityCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(office, "stateCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(office, "zipPrefix", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(office, "zipSuffix", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(office, "countryCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(office, "advanceInterestRateCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(office, "secondaryInterestRateCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(office, "userArea1", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		checkAllRequiredValues(office);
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
		return OFFICE;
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

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (office != null)
			return office.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
