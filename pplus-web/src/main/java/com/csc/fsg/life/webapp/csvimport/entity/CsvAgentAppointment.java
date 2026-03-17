package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.APT;

import java.io.IOException;
import java.util.ResourceBundle;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.service.CompanyRulesMaintenanceService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.copyobject.AppointmentRecordCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications: ENH1154, PPLUS-1512, T0202, ENH1312 */

public class CsvAgentAppointment
	extends CsvEntity
{
	private static final long serialVersionUID = 939484387239483760L;

	private transient AppointmentRecordCopyObject appointment = null;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.producer.AuthorizationAppointmentCustom");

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
	public CsvAgentAppointment(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(APT, lineNbr);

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
	protected void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
		throws BusinessObjectException
	{
		appointment = (AppointmentRecordCopyObject) beanFactory.getManagedBean("appointmentRecord");
		appointment.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);
		
		setPropertyValue(appointment, "mstrCompanyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(appointment, "mstrAgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(appointment, "stateCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(appointment, "statutoryCompanyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(appointment, "appointmentType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(appointment, "corporateAgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(appointment, "userArea", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		appointment.setRecordType("APPT");

		checkAllRequiredValues();
		validate();
	}
	
	protected void checkAllRequiredValues() throws BusinessObjectException {
		
		if (appointment.getMstrCompanyCode().isEmpty())
			indicateMissingRequiredValue("mstrCompanyCode");
		
		if (appointment.getMstrAgentId().isEmpty())
			indicateMissingRequiredValue("mstrAgentId");
		
		super.checkAllRequiredValues(appointment);
	}
	
	protected void validate() {
		String apptInd = getAppointmentIndicator();
		if (apptInd != null && apptInd.equalsIgnoreCase("A")) {
			if (!appointment.getMstrCompanyCode().equals("TCC"))
				indicateFailure(messages.getString("master_company_code_not_valid"));
		} else if (apptInd != null && apptInd.equalsIgnoreCase("O")) {
			if (!appointment.getMstrCompanyCode().equals(((PPlusUserContext) getUserContext()).getCompanyCode()))
				indicateFailure(messages.getString("master_company_code_not_valid"));
		}
	}
	
	protected String getAppointmentIndicator() {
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
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType()
	{
		return APT;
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
		return appointment;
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
		return new BatchInputItem("E0512", getCopyObject(),getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (appointment != null)
			return appointment.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
