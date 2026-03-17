package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.COUNTYDEL;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.ResourceBundle;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.service.CompanyRulesMaintenanceService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.copyobject.ProducerCountyAppointmentSegmentCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications : PPLUS-1779, T0202 */

public class CsvAgentCountyAppointmentDelete
	extends CsvEntity
{
	private static final long serialVersionUID = -5488655070534513245L;

	private transient ProducerCountyAppointmentSegmentCopyObject countyAppointment = null;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.producer.ProducerAuthorizationCountyCustom");
	private static final Collection<String> exemptProperties = Arrays.asList("countyStatus");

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
	public CsvAgentCountyAppointmentDelete(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(COUNTYDEL, lineNbr);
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
		countyAppointment = (ProducerCountyAppointmentSegmentCopyObject) beanFactory.getManagedBean("producerCountyAppointmentSegment");
		countyAppointment.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(countyAppointment, "mstrCompanyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(countyAppointment, "mstrAgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(countyAppointment, "stateCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(countyAppointment, "statutoryCompanyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(countyAppointment, "appointmentType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(countyAppointment, "countyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(countyAppointment, "countyTermDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		checkAllRequiredValues();
		validate();
	}
	
	private void checkAllRequiredValues() throws BusinessObjectException {
		
		if (countyAppointment.getMstrCompanyCode().isEmpty())
			indicateMissingRequiredValue("mstrCompanyCode");
		
		if (countyAppointment.getMstrAgentId().isEmpty())
			indicateMissingRequiredValue("mstrAgentId");
		
		super.checkAllRequiredValues(countyAppointment);
	}
	
	private void validate() {
		String apptInd = getAppointmentIndicator();
		if (apptInd != null && apptInd.equalsIgnoreCase("A")) {
			if (!countyAppointment.getMstrCompanyCode().equals("TCC"))
				indicateFailure(messages.getString("master_company_code_not_valid"));
		} else if (apptInd != null && apptInd.equalsIgnoreCase("O")) {
			if (!countyAppointment.getMstrCompanyCode().equals(((PPlusUserContext) getUserContext()).getCompanyCode()))
				indicateFailure(messages.getString("master_company_code_not_valid"));
		}
	}
	
	private String getAppointmentIndicator() {
		CompModel compModel = (CompModel) getBean("compModel");
		compModel.setCompanyCd(((PPlusUserContext) getUserContext()).getCompanyCode());
		try {
			compModel = ((CompanyRulesMaintenanceService) getService("companyRulesMaintenanceService"))
					.getAppointmentIndicator((PPlusUserContext) getUserContext(), compModel);
			if (compModel != null) {
				return compModel.getApptInd();
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			indicateFailure(e.getMessage());
		} catch (BusinessException e) {
			e.printStackTrace();
			indicateFailure(e.getMessage());
		}

		return null;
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
		if (exemptProperties.contains(propertyName))
			return true;

		return super.isExemptFromBeingRequired(propertyName);
	}

	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType()
	{
		return COUNTYDEL;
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
		return countyAppointment;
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
		return new BatchInputItem("E0513", getCopyObject(), getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (countyAppointment != null)
			return countyAppointment.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
