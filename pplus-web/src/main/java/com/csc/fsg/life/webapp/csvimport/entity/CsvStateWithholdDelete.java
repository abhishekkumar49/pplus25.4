package com.csc.fsg.life.webapp.csvimport.entity;

/* Modifications: ENH1280 */
import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.STATEWITHHOLDDEL;

import java.io.IOException;
import java.util.ResourceBundle;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.copyobject.AMICommissionOverrideCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.StateTaxExemptionsCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

public class CsvStateWithholdDelete extends CsvEntity {
	private static final long serialVersionUID = -5466579851654054674L;
	private static final ResourceBundle messages = ResourceBundle
			.getBundle("com.csc.fsg.life.webapp.pplus.producer.AgreementInquiryMaintenanceCustom");
	private transient StateTaxExemptionsCopyObject stateTaxExemptions = null;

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
	 */
	public CsvStateWithholdDelete(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers,
			String inputLine, int lineNbr) throws IOException {
		super(headers, inputLine);
		logParseActivity(STATEWITHHOLDDEL, lineNbr);
		setTrxType(ServiceManagerInput.EVENT_MODE_DELETE);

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
	 */
	private void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
			throws BusinessObjectException {
		stateTaxExemptions = (StateTaxExemptionsCopyObject) beanFactory.getManagedBean("stateTaxExemptions");
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(stateTaxExemptions, "companyCode", values.getNextValue(), lineNbr,
				values.getLatest1BasedColumn());
		setPropertyValue(stateTaxExemptions, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(stateTaxExemptions, "stateCode", values.getNextValue(), lineNbr,
				values.getLatest1BasedColumn());

		checkAllRequiredValues(stateTaxExemptions);
		validate();

	}

	private void validate() {

		if (!stateTaxExemptions.getCompanyCode().isEmpty())
			checkAllowableValue("CompanyCode", "companyCode", stateTaxExemptions.getCompanyCode());

		if (stateTaxExemptions.getCompanyCode().trim().equals("")) {
			indicateMissingRequiredValue("companyCode");
		}
		if (stateTaxExemptions.getAgentId().trim().equals("")) {
			indicateMissingRequiredValue("agentId");
		}
		if (stateTaxExemptions.getStateCode().equalsIgnoreCase("") || stateTaxExemptions.getStateCode() == null) {
			indicateFailure(messages.getString("state_code"));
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
		return STATEWITHHOLDDEL;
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
