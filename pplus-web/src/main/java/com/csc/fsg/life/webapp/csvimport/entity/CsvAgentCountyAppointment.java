package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.COUNTY;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;
import java.util.ResourceBundle;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.ApptctyModel;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.service.CompanyRulesMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.ProducerAuthorizationCountyService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerCountyAppointmentSegment;
import com.csc.fsg.life.pplus.producer.copyobject.ProducerCountyAppointmentSegmentCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications: ENH1154, T0202, ENH1312 */

public class CsvAgentCountyAppointment
	extends CsvEntity
{
	private static final long serialVersionUID = -5687610806540317970L;

	private transient ProducerCountyAppointmentSegmentCopyObject countyAppointment = null;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.producer.ProducerAuthorizationCountyCustom");
	private String countyTermDateStr;
	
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
	public CsvAgentCountyAppointment(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(COUNTY, lineNbr);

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
	 * Gets the CountyService business service.
	 * @return The service.
	 */
	public ProducerAuthorizationCountyService getProducerAuthorizationCountyService() {
		return (ProducerAuthorizationCountyService) getService("producerAuthorizationCountyService");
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
		setPropertyValue(countyAppointment, "countyEffDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		setPropertyValue(countyAppointment, "countyStatus", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(countyAppointment, "userArea", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(countyAppointment, "oldCountyTermDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		countyTermDateStr = values.getNextValue();
		if (countyTermDateStr.equals("*"))
			setPropertyValue(countyAppointment, "countyTermDate", "", lineNbr, values.getLatest1BasedColumn());
		else
			setPropertyValue(countyAppointment, "countyTermDate", countyTermDateStr, lineNbr,
					values.getLatest1BasedColumn());

		setPropertyValue(countyAppointment, "countyTermReasonCode", values.getNextValue(), lineNbr,
				values.getLatest1BasedColumn());
		try {
			ApptctyModel currentData = fetchCurrentRecord(countyAppointment);
			if (currentData != null) {
				setOldValues(currentData);
				setNonKeyFields(currentData);
			}
		} catch (BusinessException e) {
			indicateFailure(e.getMessage());
			return;
		}
		checkAllRequiredValues();
		validate();
	}
	
	private void setOldValues(ApptctyModel apptctyModelData) throws CopyObjectException {
		countyAppointment.setOldMstrCompanyCode(apptctyModelData.getMstrCompanyCode());
		countyAppointment.setOldMstrAgentId(DAOUtils.getJustifiedString(apptctyModelData.getMstrAgentId(), 10));
		countyAppointment.setOldStateCode(apptctyModelData.getStateCode());
		countyAppointment.setOldStatutoryCompanyCode(apptctyModelData.getStatCompanyCode());
		countyAppointment.setOldCountyCode(apptctyModelData.getCountyCode());
		countyAppointment.setOldAppointmentType(apptctyModelData.getApptType());
		countyAppointment.setOldCountyTermDate(apptctyModelData.getCountyTermDt());

	}

	private ApptctyModel fetchCurrentRecord(ProducerCountyAppointmentSegment county) throws BusinessException {
		ApptctyModel model = (ApptctyModel) getBean("apptctyModel");
		model.setMstrCompanyCode(county.getMstrCompanyCode());
		model.setMstrAgentId(DAOUtils.getJustifiedString(county.getMstrAgentId(), 10));
		model.setStatCompanyCode(county.getStatutoryCompanyCode());
		model.setStateCode(county.getStateCode());
		model.setApptType(county.getAppointmentType());
		model.setCountyCode(county.getCountyCode());
		model.setCountyEffDt(county.getCountyEffDate());
		model.setCountyTermDt(county.getOldCountyTermDate());
		List<ApptctyModel> apptctyList = getProducerAuthorizationCountyService().inquireSelectListFromAPPTCTY(model,
				getUserContext());
		if (apptctyList.size() > 0)
			return apptctyList.get(0);
		else
			return null;
	}

	private void setNonKeyFields(ApptctyModel fetchedRecord) {

		try {
			if (countyAppointment.getCountyStatus().equals("*")) {
				countyAppointment.setAmiCountyStatusInd("N");
				countyAppointment.setCountyStatus(fetchedRecord.getCountyStatus());
			} else {
				countyAppointment.setAmiCountyStatusInd("Y");
			}

			if (countyAppointment.getUserArea().equals("*")) {
				countyAppointment.setAmiUserAreaInd("N");
				countyAppointment.setUserArea(fetchedRecord.getUserArea());
			} else {
				countyAppointment.setAmiUserAreaInd("Y");
			}

			if (countyTermDateStr.equals("*")) {
				countyAppointment.setAmiCountyTermDateInd("N");
				countyAppointment.setCountyTermDate(fetchedRecord.getCountyTermDt());
			} else {
				countyAppointment.setAmiCountyTermDateInd("Y");
				if (!countyTermDateStr.trim().equals(""))
					countyAppointment.setCountyTermDate(DateHelper.parseDate9s(countyTermDateStr, "yyyyMMdd"));
				else
					countyAppointment.setCountyTermDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			}
			countyTermDateStr = null;

			if (countyAppointment.getCountyTermReasonCode().equals("*")) {
				countyAppointment.setAmiCountyTermReasonInd("N");
				countyAppointment.setCountyTermReasonCode(fetchedRecord.getCountyTermReason());
			} else {
				countyAppointment.setAmiCountyTermReasonInd("Y");
			}
		} catch (CopyObjectException e) {
			e.printStackTrace();
		} catch (ParseException e) {
			e.printStackTrace();
		}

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
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType()
	{
		return COUNTY;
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
