package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.LICLOADEL;

import java.io.IOException;
import java.text.ParseException;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.copyobject.ProducerLicenseLoaSegmentCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications : PPLUS-1779 */

public class CsvAgentLicenseLoaDelete
	extends CsvEntity
{
	private static final long serialVersionUID = -466871349782458116L;
	private transient ProducerLicenseLoaSegmentCopyObject licenseLoa = null;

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
	public CsvAgentLicenseLoaDelete(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(LICLOADEL, lineNbr);
		setTrxType(ServiceManagerInput.EVENT_MODE_DELETE);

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
		licenseLoa = (ProducerLicenseLoaSegmentCopyObject) beanFactory.getManagedBean("producerLicenseLoaSegment");
		licenseLoa.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(licenseLoa, "mstrAgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(licenseLoa, "stateCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(licenseLoa, "licenseType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(licenseLoa, "licenseLoa", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		String licLoaTermDate = values.getNextValue();
		if(licLoaTermDate != null && !licLoaTermDate.trim().equalsIgnoreCase(""))
			setPropertyValue(licenseLoa, "licLoaTermDate", licLoaTermDate , lineNbr, values.getLatest1BasedColumn());
		else{
			try {
				licenseLoa.setLicLoaTermDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		licenseLoa.setRecordType("LICLOA");
		licenseLoa.setMstrCompanyCode("TCC");
		checkAllRequiredValues(licenseLoa);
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
		return LICLOADEL;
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
		return licenseLoa;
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
		return new BatchInputItem("E0511", getCopyObject(),getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (licenseLoa != null)
			return licenseLoa.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
