package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.CPD;

import java.io.IOException;
import java.util.ResourceBundle;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.copyobject.AdvanceBalanceAdjustmentTrxCopyObject;
import com.csc.fsg.life.pplus.policy.copyobject.AdvanceBalanceAdjustmentTrxTransactionInformationCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications: ENH1151 */

public class CsvAdvanceBalanceAdjustment extends CsvEntity {
	
	private static final long serialVersionUID = 5113341811780613172L;
	private transient AdvanceBalanceAdjustmentTrxCopyObject advanceBalanceAdjustmentTrx = null;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.policy.PolicyAdvancesCustom");
	boolean createAdvance;
	boolean dateAdjustmentOnly;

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
	public CsvAdvanceBalanceAdjustment(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(CPD, lineNbr);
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
		advanceBalanceAdjustmentTrx = (AdvanceBalanceAdjustmentTrxCopyObject) beanFactory.getManagedBean("advanceBalanceAdjustmentTrx");
		advanceBalanceAdjustmentTrx.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);
		
		AdvanceBalanceAdjustmentTrxTransactionInformationCopyObject transactionInfo = (AdvanceBalanceAdjustmentTrxTransactionInformationCopyObject) advanceBalanceAdjustmentTrx.getAdvanceBalanceAdjustmentTrxTransactionInformation();

		setPropertyValue(advanceBalanceAdjustmentTrx, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(advanceBalanceAdjustmentTrx, "policyNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());		
		
		setPropertyValue(transactionInfo, "producerGroupCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "level1AgentRoleCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "level1AgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "level1AgentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		String agentId = values.getNextValue();
		setPropertyValue(transactionInfo, "agentId", agentId, lineNbr, values.getLatest1BasedColumn());
		String agentProfile = values.getNextValue();
		setPropertyValue(transactionInfo, "agentProfile", agentProfile, lineNbr, values.getLatest1BasedColumn());
		String coverageSequenceNo = values.getNextValue();
		setPropertyValue(transactionInfo, "coverageSequenceNo", coverageSequenceNo, lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "advanceEffectiveDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "trxAdjustmentAmount", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "trxDebitCredit", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "trxAdvanceDateAdjustment", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());		
		setPropertyValue(transactionInfo, "trxDescription", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		dateAdjustmentOnly = values.getNextValue().equalsIgnoreCase("Y") ? true: false;
		createAdvance = values.getNextValue().equalsIgnoreCase("Y") ? true: false;
		advanceBalanceAdjustmentTrx.getAdvanceBalanceAdjustmentTrxTransactionInformation().setCompanyCode(advanceBalanceAdjustmentTrx.getCompanyCode());
		advanceBalanceAdjustmentTrx.getAdvanceBalanceAdjustmentTrxTransactionInformation().setPolicyNumber(advanceBalanceAdjustmentTrx.getPolicyNumber());
		advanceBalanceAdjustmentTrx.setAgentId(agentId);
		advanceBalanceAdjustmentTrx.setAgentProfile(agentProfile);
		advanceBalanceAdjustmentTrx.setCoverageSequenceNo(coverageSequenceNo);
		advanceBalanceAdjustmentTrx.setTrxCode("CPD");
		advanceBalanceAdjustmentTrx.setSystemSourceCode("OL");
		advanceBalanceAdjustmentTrx.setRecordType("D");
		advanceBalanceAdjustmentTrx.setActionInd("A");
		checkAllRequiredValues(advanceBalanceAdjustmentTrx);
		if (!isStateFailed())
		validate();
	}

	private void validate() {
		if (advanceBalanceAdjustmentTrx.getCompanyCode().isEmpty())
			indicateMissingRequiredValue("COMPANY-CODE");
		if (dateAdjustmentOnly  && createAdvance) 
			indicateFailure(messages.getString("message_date_adjust_create_advance"));
		
		if (dateAdjustmentOnly && advanceBalanceAdjustmentTrx.getAdvanceBalanceAdjustmentTrxTransactionInformation().getTrxAdjustmentAmount() != 0.00)
			indicateFailure(messages.getString("trx_adv_date_adjust_amt_blank"));
		if (dateAdjustmentOnly && !advanceBalanceAdjustmentTrx.getAdvanceBalanceAdjustmentTrxTransactionInformation().getTrxDebitCredit().isEmpty())
			indicateFailure(messages.getString("trx_debit_credit_blank"));
		if (!dateAdjustmentOnly 
				&& !(advanceBalanceAdjustmentTrx.getAdvanceBalanceAdjustmentTrxTransactionInformation().getTrxDebitCredit().equalsIgnoreCase("C") 
						||advanceBalanceAdjustmentTrx.getAdvanceBalanceAdjustmentTrxTransactionInformation().getTrxDebitCredit().equalsIgnoreCase("D")))
			indicateFailure(messages.getString("valid_trx_debit_credit"));
		//if (createAdvance && advanceBalanceAdjustmentTrx.getAdvanceBalanceAdjustmentTrxTransactionInformation().getTrxAdvanceDateAdjustment() != null)
		//	indicateFailure(messages.getString("trx_adv_eff_dt_blank"));
		if (dateAdjustmentOnly && advanceBalanceAdjustmentTrx.getAdvanceBalanceAdjustmentTrxTransactionInformation().getTrxAdvanceDateAdjustment() == null)
			indicateFailure(messages.getString("missing_trx_adv_date_adjust"));
		//if (createAdvance && advanceBalanceAdjustmentTrx.getAdvanceBalanceAdjustmentTrxTransactionInformation().getAdvanceEffectiveDate() != null)
		//	indicateFailure(messages.getString("adv_eff_dt_blank"));
		if (!createAdvance && advanceBalanceAdjustmentTrx.getAdvanceBalanceAdjustmentTrxTransactionInformation().getAdvanceEffectiveDate() == null)
			indicateFailure(messages.getString("missing_adv_eff_date"));
		if (advanceBalanceAdjustmentTrx.getAdvanceBalanceAdjustmentTrxTransactionInformation().getTrxDebitCredit().equalsIgnoreCase("C") 
				|| advanceBalanceAdjustmentTrx.getAdvanceBalanceAdjustmentTrxTransactionInformation().getTrxDebitCredit().equalsIgnoreCase("D")) {
		
			if(advanceBalanceAdjustmentTrx.getAdvanceBalanceAdjustmentTrxTransactionInformation().getTrxAdjustmentAmount().equals(0.0))	{
				indicateFailure(messages.getString("no_adv_amt"));
			}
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
		return CPD;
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
		return advanceBalanceAdjustmentTrx;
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
		return new BatchInputItem("E0318", getCopyObject(),getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (advanceBalanceAdjustmentTrx != null)
			return advanceBalanceAdjustmentTrx.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
