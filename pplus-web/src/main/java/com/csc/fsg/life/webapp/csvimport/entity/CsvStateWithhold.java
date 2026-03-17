package com.csc.fsg.life.webapp.csvimport.entity;

/* Modifications: ENH1280 PPLUSDEV-4825, ENH1312 */

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.STATEWITHHOLD;

import java.io.IOException;
import java.text.ParseException;
import java.util.ResourceBundle;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.StateTaxExemptionsModel;
import com.csc.fsg.life.pplus.arch.service.StateTaxExemptionsService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.StateTaxExemptions;
import com.csc.fsg.life.pplus.producer.copyobject.StateTaxExemptionsCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

public class CsvStateWithhold extends CsvEntity {
	private static final long serialVersionUID = -5466579851654054674L;
	private static final ResourceBundle messages = ResourceBundle
			.getBundle("com.csc.fsg.life.webapp.pplus.producer.AgreementInquiryMaintenanceCustom");
	private transient StateTaxExemptionsCopyObject stateTaxExemptions = null;
	
	/**
	 * Gets the AddressTemplateMaintenanceService business service.
	 * @return The service.
	 */
	public StateTaxExemptionsService getStateTaxExemptionsService() {
		return (StateTaxExemptionsService)getService("stateTaxExemptionsService");
	}

	/**
	 * Constructor.
	 * 
	 * @param userContext
	 *            Encapsulation of user-related information in the current
	 *            session.
	 * 
	 * @param beanFactory
	 *            An object, which facilitates access to the framework-provided
	 *            managed bean functionality.
	 * 
	 * @param headers
	 *            An array of strings, whose values reflect column headers, as
	 *            specified in the first line of the input csv file.<br>
	 *            Length of this array represents number of columns in the
	 *            imported file.
	 * 
	 * @param inputLine
	 *            A text line holding a series of comma-separated values, which
	 *            will be used to populate fields of this Entity.
	 * 
	 * @param lineNbr
	 *            Line number indicating current position in the input csv file.
	 * 
	 * @exception IOException
	 * @throws ParseException 
	 */
	public CsvStateWithhold(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers,
			String inputLine, int lineNbr) throws IOException{
		super(headers, inputLine);
		logParseActivity(STATEWITHHOLD, lineNbr);
		setTrxType(ServiceManagerInput.EVENT_MODE_UPDATE);

		if (isComment())
			return;

		try {
			buildBusinessTransaction(userContext, beanFactory, lineNbr);
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create an instance of the business object, which will be submitted to the
	 * Service Manager as a representation of the corresponding line in the
	 * input file.
	 * 
	 * @param userContext
	 *            Encapsulation of user-related information in the current
	 *            session.
	 * 
	 * @param beanFactory
	 *            An object, which provides access to the framework-provided
	 *            managed bean functionality.
	 * 
	 * @param lineNbr
	 *            Line number indicating position of <em>inputLine</em> in the
	 *            input csv file.
	 * @throws ParseException 
	 */
	private void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
			throws BusinessObjectException{
		stateTaxExemptions = (StateTaxExemptionsCopyObject) beanFactory.getManagedBean("stateTaxExemptions");
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(stateTaxExemptions, "companyCode", values.getNextValue(), lineNbr,values.getLatest1BasedColumn());
		setPropertyValue(stateTaxExemptions, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(stateTaxExemptions, "stateCode", values.getNextValue(), lineNbr,
				values.getLatest1BasedColumn());
		try {
			StateTaxExemptionsModel currentData = fetchCurrentRecord(stateTaxExemptions);
			setNonKeyFields(values, lineNbr, currentData);
		} catch (BusinessException e) {
			indicateFailure(e.getMessage());
			return;
		}
		checkAllRequiredValues(stateTaxExemptions);
		validate();

	}
	
	private StateTaxExemptionsModel fetchCurrentRecord(StateTaxExemptions stateTaxExecmption)
			throws BusinessException {
		StateTaxExemptionsModel model = (StateTaxExemptionsModel) getBean("stateTaxExemptionsModel");
		model.setCompanyCode(stateTaxExecmption.getCompanyCode());
		model.setAgentId(DAOUtils.getJustifiedString(stateTaxExecmption.getAgentId(),10));
		return  (StateTaxExemptionsModel) getStateTaxExemptionsService().getStateTaxExemptionsRecord(getUserContext(), model);
	}
	
	private void setNonKeyFields(ValueTracker values, int lineNbr, StateTaxExemptionsModel currentData) {
		try {
			String stateExemptIndicator = null;
			String overridePercent = null;
			String exemptionTermDate = null;

			stateExemptIndicator = values.getNextValue();
			if (stateExemptIndicator.equals("*")) {
				stateTaxExemptions.setAmiStateExemptInd("N");
				if (stateTaxExemptions != null) {
					setPropertyValue(stateTaxExemptions, "stateExemptIndicator", currentData.getStateExempt(), lineNbr,
							values.getLatest1BasedColumn());
				} else
					setPropertyValue(stateTaxExemptions, "stateExemptIndicator", "", lineNbr,
							values.getLatest1BasedColumn());
			} else {
				stateTaxExemptions.setAmiStateExemptInd("Y");
				setPropertyValue(stateTaxExemptions, "stateExemptIndicator", stateExemptIndicator, lineNbr,
						values.getLatest1BasedColumn());
			}

			overridePercent = values.getNextValue();
			if (overridePercent.equals("*")) {
				stateTaxExemptions.setAmiOverridePercentInd("N");
				setPropertyValue(stateTaxExemptions, "overridePercent", "", lineNbr, values.getLatest1BasedColumn());
			} else {
				stateTaxExemptions.setAmiOverridePercentInd("Y");
				setPropertyValue(stateTaxExemptions, "overridePercent", overridePercent, lineNbr,
						values.getLatest1BasedColumn());
			}

			exemptionTermDate = values.getNextValue();
			if (exemptionTermDate.equals("*")) {
				stateTaxExemptions.setAmiExemptionTermDateInd("N");
				setPropertyValue(stateTaxExemptions, "exemptionTermDate", "", lineNbr, values.getLatest1BasedColumn());
			} else {
				stateTaxExemptions.setAmiExemptionTermDateInd("Y");
				setPropertyValue(stateTaxExemptions, "exemptionTermDate", exemptionTermDate, lineNbr,
						values.getLatest1BasedColumn());
			}
		} catch (CopyObjectException e) {
			e.printStackTrace();
		}
	}

	private void validate() {

		if (!stateTaxExemptions.getCompanyCode().isEmpty())
			checkAllowableValue("CompanyCode", "companyCode", stateTaxExemptions.getCompanyCode());

		if (stateTaxExemptions.getCompanyCode().trim().equals("")) {
			indicateMissingRequiredValue("companyCode");
		}
		if (!stateTaxExemptions.getStateCode().isEmpty())
			checkAllowableValue("StateCode", "stateCodes", stateTaxExemptions.getStateCode());

		if (stateTaxExemptions.getAgentId().trim().equals("")) {
			indicateMissingRequiredValue("agentId");
		}
		if (stateTaxExemptions.getStateCode().equalsIgnoreCase("") || stateTaxExemptions.getStateCode() == null) {
			indicateFailure(messages.getString("state_code"));
		}
		if (stateTaxExemptions.getStateExemptIndicator().equalsIgnoreCase("")
				|| stateTaxExemptions.getStateExemptIndicator() == null
				|| (!stateTaxExemptions.getStateExemptIndicator().equalsIgnoreCase("Y")
						&& !stateTaxExemptions.getStateExemptIndicator().equalsIgnoreCase("N"))) {
			indicateFailure(messages.getString("exemption_indicator"));
		}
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
	public boolean isRootCopybook() {
		return true;
	}

	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType() {
		return STATEWITHHOLD;
	}

	/**
	 * This method is used to obtain the instance of copy object of applicable
	 * type, populated with data extracted from the csv file line corresponding
	 * to this object.
	 * 
	 * @return The initialized and populated value of the copy object.
	 */
	@Override
	public CopyObject getCopyObject() {
		return stateTaxExemptions;
	}

	/**
	 * This method is used to obtain the output of the method
	 * <code>getCopyObject()</code> wrapped in a container object, along with
	 * associated data, such as Event Id.
	 * 
	 * @return The container with copy object and associated data.
	 */
	@Override
	public BatchInputItem getImportInputItem() {
		return new BatchInputItem("E0290", getCopyObject(), getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString() {
		if (stateTaxExemptions != null)
			return stateTaxExemptions.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
