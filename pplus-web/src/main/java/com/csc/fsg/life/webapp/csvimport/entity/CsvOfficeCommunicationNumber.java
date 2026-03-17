package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.OFCOMM;

import java.io.IOException;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.office.copyobject.AMIOfficeCommunicationNumberCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications: ENH1259, PPLUS-1035, PPLUS-1036 */

public class CsvOfficeCommunicationNumber
	extends CsvEntity
{
	private static final long serialVersionUID = 9015692934875295764L;

	private transient AMIOfficeCommunicationNumberCopyObject officeCommNumber = null;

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
	public CsvOfficeCommunicationNumber(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(OFCOMM, lineNbr);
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
		officeCommNumber = (AMIOfficeCommunicationNumberCopyObject) beanFactory.getManagedBean("amiOfficeCommunicationNumber");

		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(officeCommNumber, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(officeCommNumber, "agencyNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(officeCommNumber, "communicationType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(officeCommNumber, "communicationNum", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		checkAllRequiredValues(officeCommNumber);
	}
	
	private void checkAllRequiredValues(AMIOfficeCommunicationNumberCopyObject officeCommNumber)
			throws BusinessObjectException {
		
		if (officeCommNumber.getCompanyCode().isEmpty())
			indicateMissingRequiredValue("companyCode");
		
		if (officeCommNumber.getAgencyNumber().isEmpty())
			indicateMissingRequiredValue("agencyNumber");
		
		if (officeCommNumber.getCommunicationType().isEmpty())
			indicateMissingRequiredValue("communicationType");
		else
			checkAllowableValue("CommunicationType", "communicationType", officeCommNumber.getCommunicationType());
		
		super.checkAllRequiredValues(officeCommNumber);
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
		return OFCOMM;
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
		return officeCommNumber;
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
		return new BatchInputItem("E0324", getCopyObject(),getTrxType());
	}
	
	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (officeCommNumber != null)
			return officeCommNumber.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
