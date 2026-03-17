package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.APTLOA;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;
import java.util.ResourceBundle;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.ApptloaModel;
import com.csc.fsg.life.pplus.arch.bo.ApptloaModelImpl;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.service.AuthorizationAppointmentService;
import com.csc.fsg.life.pplus.arch.service.CompanyRulesMaintenanceService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.copyobject.ProducerAppointmentLoaSegmentCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications: ENH1249, ENH1154, T0202, ENH1312 */

public class CsvAgentAppointmentLoa
	extends CsvEntity
{
	private static final long serialVersionUID = 5654631876541663484L;

	private transient ProducerAppointmentLoaSegmentCopyObject appointmentLoa = null;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.producer.AuthorizationAppointmentCustom");
	private String aloaTerminationDateStr;
	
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
	public CsvAgentAppointmentLoa(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(APTLOA, lineNbr);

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
		appointmentLoa = (ProducerAppointmentLoaSegmentCopyObject) beanFactory.getManagedBean("producerAppointmentLoaSegment");
		appointmentLoa.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);
		
		setPropertyValue(appointmentLoa, "mstrCompanyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(appointmentLoa, "mstrAgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(appointmentLoa, "stateCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(appointmentLoa, "statutoryCompanyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(appointmentLoa, "appointmentType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(appointmentLoa, "aloaCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(appointmentLoa, "aloaEffectiveDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(appointmentLoa, "aloaApptStatus", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(appointmentLoa, "userArea", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		setPropertyValue(appointmentLoa, "oldAloaTerminationDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		aloaTerminationDateStr = values.getNextValue();
		if (aloaTerminationDateStr != null && !aloaTerminationDateStr.equals("")
				&& !aloaTerminationDateStr.equals("*")) {
			setPropertyValue(appointmentLoa, "aloaTerminationDate", aloaTerminationDateStr, lineNbr,
					values.getLatest1BasedColumn());
		} else if (aloaTerminationDateStr.equals("*")) {
			setPropertyValue(appointmentLoa, "aloaTerminationDate", "", lineNbr, values.getLatest1BasedColumn());
		} else {
			try {
				appointmentLoa.setAloaTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		setPropertyValue(appointmentLoa, "aloaTerminationReason", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(appointmentLoa, "apptSubmitDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(appointmentLoa, "apptCompDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(appointmentLoa, "apptRequestStatus", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		appointmentLoa.setRecordType("APPTLOA");
		
		ApptloaModel apptloaModel = fetchRecordFromAptLoa(appointmentLoa);
		if (apptloaModel != null) {
			setNonKeyFields(apptloaModel);
			setOldValues();
		}
		checkAllRequiredValues(appointmentLoa);
		validate();
	}

	private void setNonKeyFields(ApptloaModel apptloaModel) throws BusinessObjectException {
		if (appointmentLoa.getAloaApptStatus().equalsIgnoreCase("*")) {
			appointmentLoa.setAmiApptloaStatusInd("N");
			appointmentLoa.setAloaApptStatus(apptloaModel.getApptLoaStatus());
		} else {
			appointmentLoa.setAmiApptloaStatusInd("Y");
		}
		if (appointmentLoa.getUserArea().equalsIgnoreCase("*")) {
			appointmentLoa.setAmiApptloaUserAreaInd("N");
			appointmentLoa.setUserArea(apptloaModel.getUserArea());
		} else {
			appointmentLoa.setAmiApptloaUserAreaInd("Y");
		}
		if (aloaTerminationDateStr.equalsIgnoreCase("*")) {
			appointmentLoa.setAmiApptloaTermDateInd("N");
			appointmentLoa.setAloaTerminationDate(apptloaModel.getApptLoaTermDt());
		} else {
			appointmentLoa.setAmiApptloaTermDateInd("Y");
		}
		if (appointmentLoa.getAloaTerminationReason().equalsIgnoreCase("*")) {
			appointmentLoa.setAmiApptloaTermReasonInd("N");
			appointmentLoa.setAloaTerminationReason(apptloaModel.getLoaTermReason());
		} else {
			appointmentLoa.setAmiApptloaTermReasonInd("Y");
		}
	}

	public ApptloaModel fetchRecordFromAptLoa(ProducerAppointmentLoaSegmentCopyObject appointmentLoa) {
		ApptloaModel requestData = (ApptloaModelImpl) getBean("apptloaModel");
		List<ApptloaModel> loaList = null;
		requestData.setMstrCompanyCode(appointmentLoa.getMstrCompanyCode());
		requestData.setMstrAgentId(appointmentLoa.getMstrAgentId());
		requestData.setStateCode(appointmentLoa.getStateCode());
		requestData.setStatCompanyCode(appointmentLoa.getStatutoryCompanyCode());
		requestData.setApptType(appointmentLoa.getAppointmentType());
		requestData.setLoaCode(appointmentLoa.getAloaCode());
		requestData.setApptLoaEffDt(appointmentLoa.getAloaEffectiveDate());
		requestData.setApptLoaTermDt(appointmentLoa.getOldAloaTerminationDate());
		try {
			loaList = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
					.getAppointmentIndex(requestData, (PPlusUserContext) getUserContext());
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (BusinessException e) {
			indicateFailure(e.getMessage());
		}
		if (loaList.size() > 0) {
			return loaList.get(0);
		} else {
			return null;
		}
	}
	
	private void setOldValues() throws BusinessObjectException {
		if (appointmentLoa.getOldAloaTerminationDate() != null
				&& !appointmentLoa.getOldAloaTerminationDate().equals("")) {
			appointmentLoa.setOldMstrCompanyCode(appointmentLoa.getMstrCompanyCode());
			appointmentLoa.setOldMstrAgentId(DAOUtils.getJustifiedString(appointmentLoa.getMstrAgentId(), 10));
			appointmentLoa.setOldStateCode(appointmentLoa.getStateCode());
			appointmentLoa.setOldAloaCode(appointmentLoa.getAloaCode());
			appointmentLoa.setOldAppointmentType(appointmentLoa.getAppointmentType());
			appointmentLoa.setOldStatutoryCompanyCode(appointmentLoa.getStatutoryCompanyCode());
		}
	}
	
	private void validate() {
		String apptInd = getAppointmentIndicator();
		if (apptInd != null && apptInd.equalsIgnoreCase("A")) {
			if (!appointmentLoa.getMstrCompanyCode().equals("TCC"))
				indicateFailure(messages.getString("master_company_code_not_valid"));
		} else if (apptInd != null && apptInd.equalsIgnoreCase("O")) {
			if (!appointmentLoa.getMstrCompanyCode().equals(((PPlusUserContext) getUserContext()).getCompanyCode()))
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
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType()
	{
		return APTLOA;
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
		return appointmentLoa;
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
		if (appointmentLoa != null)
			return appointmentLoa.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
