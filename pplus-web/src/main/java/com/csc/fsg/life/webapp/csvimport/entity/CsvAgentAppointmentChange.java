package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.APTCHG;

import java.io.IOException;
import java.util.ResourceBundle;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.ApptModel;
import com.csc.fsg.life.pplus.arch.bo.ApptModelImpl;
import com.csc.fsg.life.pplus.arch.service.AuthorizationAppointmentService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.copyobject.AppointmentRecordCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/*Modifications: ENH1312, PPLUSDEV-11031 */

public class CsvAgentAppointmentChange
	extends CsvAgentAppointment
{

	private static final long serialVersionUID = -8022652949858856039L;
	private transient AppointmentRecordCopyObject appointment = null;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.producer.AuthorizationAppointmentCustom");

	private transient ApptModel apptList = null;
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
	public CsvAgentAppointmentChange(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(userContext, beanFactory, headers, inputLine, lineNbr);
		setTrxType(ServiceManagerInput.EVENT_MODE_UPDATE);
		if (isComment())
			return;

		try
		{
			buildBusinessTransaction(userContext, beanFactory, lineNbr);
		}
		catch (BusinessException e)
		{
			e.printStackTrace();
		}
	}

	@Override
	protected void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
			throws BusinessObjectException {
		appointment = (AppointmentRecordCopyObject) beanFactory.getManagedBean("appointmentRecord");
		appointment.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(appointment, "mstrCompanyCode", values.getNextValue(), lineNbr,
				values.getLatest1BasedColumn());
		setPropertyValue(appointment, "mstrAgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(appointment, "stateCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(appointment, "statutoryCompanyCode", values.getNextValue(), lineNbr,
				values.getLatest1BasedColumn());
		setPropertyValue(appointment, "appointmentType", values.getNextValue(), lineNbr,
				values.getLatest1BasedColumn());
		setPropertyValue(appointment, "corporateAgentId", values.getNextValue(), lineNbr,
				values.getLatest1BasedColumn());
		fetchAppointments();
		appointment.setRecordType("APPT");
		if (apptList != null && !apptList.equals(""))
			setNonKeyFields(values, lineNbr);
		else
			setPropertyValue(appointment, "userArea", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		checkAllRequiredValues();
		validate();
	}
		
	private void fetchAppointments() {
		ApptModel apptModel = (ApptModelImpl) getBean("apptModel");
		apptModel.setMstrAgentId(DAOUtils.getJustifiedString(appointment.getMstrAgentId().trim().toUpperCase(), 10));
		apptModel.setMstrCompanyCode(appointment.getMstrCompanyCode());
		apptModel.setStateCode(appointment.getStateCode());
		apptModel.setStatCompanyCode(appointment.getStatutoryCompanyCode());
		apptModel.setApptType(appointment.getAppointmentType());
		apptModel.setCorporateAgentId(appointment.getCorporateAgentId());

		try {
			apptList = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
					.getApptDetails1(apptModel, getUserContext());
		} catch (BusinessException e) {
			indicateFailure(e.getMessage());
			return;
		}
	}

	@SuppressWarnings("unused")
	private void setNonKeyFields(ValueTracker values, int lineNbr) {
		try {
			String usrArea = null;

			usrArea = values.getNextValue();
			if (usrArea.equals("*")) {
				appointment.setAmiUserAreaInd("N");
				setPropertyValue(appointment, "userArea", apptList.getUserArea(), lineNbr,
						values.getLatest1BasedColumn());
			} else {
				appointment.setAmiUserAreaInd("Y");
				setPropertyValue(appointment, "userArea", usrArea, lineNbr, values.getLatest1BasedColumn());
			}

		} catch (CopyObjectException e) {
			e.printStackTrace();
		}
	}

	protected void checkAllRequiredValues() throws BusinessObjectException {

		if (appointment.getMstrCompanyCode().isEmpty())
			indicateMissingRequiredValue("mstrCompanyCode");

		if (appointment.getMstrAgentId().isEmpty())
			indicateMissingRequiredValue("mstrAgentId");

		super.checkAllRequiredValues(appointment);
	}
	
	@Override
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

	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType() {
		return APTCHG;
	}

	@Override
	public boolean isRootCopybook()
	{
		return true;
	}
	
	@Override
	public CopyObject getCopyObject()
	{
		return appointment;
	}
	
	@Override
	public BatchInputItem getImportInputItem()
	{
		return new BatchInputItem("E0512", getCopyObject(),getTrxType());
	}
	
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
