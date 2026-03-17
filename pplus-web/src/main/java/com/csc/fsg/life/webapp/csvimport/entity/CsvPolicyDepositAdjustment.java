package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.CPE;

import java.io.IOException;
import java.util.Date;
import java.util.ResourceBundle;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.copyobject.PaymentTransactionCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications: ENH1151 */

public class CsvPolicyDepositAdjustment extends CsvEntity {
	
	private static final long serialVersionUID = 5113341811780613172L;
	private transient PaymentTransactionCopyObject paymentTransactionCopyObject = null;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.policy.PolicyDepositsCustom");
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
	public CsvPolicyDepositAdjustment(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(CPE, lineNbr);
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
		paymentTransactionCopyObject = (PaymentTransactionCopyObject) beanFactory.getManagedBean("paymentTransaction");
		paymentTransactionCopyObject.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);	
		setPropertyValue(paymentTransactionCopyObject, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(paymentTransactionCopyObject, "policyNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());	
		setPropertyValue(paymentTransactionCopyObject, "trxCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		String effectiveDate = values.getNextValue();
		if (effectiveDate == null || effectiveDate.isEmpty())
			effectiveDate = DateHelper.toFormattedNumericString(new Date());
		
		setPropertyValue(paymentTransactionCopyObject, "effectiveDate", effectiveDate, lineNbr, values.getLatest1BasedColumn());
		String reversalCode = values.getNextValue();
		setPropertyValue(paymentTransactionCopyObject, "reversalCode", reversalCode, lineNbr, values.getLatest1BasedColumn());
		String trxAmount = values.getNextValue();
		setPropertyValue(paymentTransactionCopyObject, "trxAmount", trxAmount, lineNbr, values.getLatest1BasedColumn());	
		setPropertyValue(paymentTransactionCopyObject, "coverageSequenceNo", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(paymentTransactionCopyObject, "fundNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(paymentTransactionCopyObject, "premiumCategory", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(paymentTransactionCopyObject, "durationOverride", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());	
		setPropertyValue(paymentTransactionCopyObject, "trxDescription", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());	
	
		paymentTransactionCopyObject.setCommissionIndicator("Y");
		paymentTransactionCopyObject.setSystemSourceCode("OL");
		paymentTransactionCopyObject.setRecordType("D");
		paymentTransactionCopyObject.setActionInd("A");
			
		checkAllRequiredValues(paymentTransactionCopyObject);	
		if (!isStateFailed()) {
			if (trxAmount != null && !trxAmount.isEmpty()) 
				paymentTransactionCopyObject.setBasisAmount(Double.valueOf(trxAmount));	
			validate();
		}
	}	
	
	private void validate()	{		
		if (paymentTransactionCopyObject.getCompanyCode().isEmpty())
			indicateMissingRequiredValue("COMPANY-CODE");	
		
		if (paymentTransactionCopyObject.getEffectiveDate().after(new Date(System.currentTimeMillis())))
			indicateFailure(messages.getString("eff_dte_lt_curr_dte"));

		if (paymentTransactionCopyObject.getCoverageSequenceNo().trim().length() == 0)
			indicateFailure(messages.getString("no_cov_seq"));

		if (paymentTransactionCopyObject.getTrxAmount() == 0.0)
			indicateFailure(messages.getString("no_dep_amt"));

		if (paymentTransactionCopyObject.getPremiumCategory().trim().length() == 0)
			indicateFailure(messages.getString("no_dep_cat"));
		
		if (!(paymentTransactionCopyObject.getReversalCode().isEmpty() 
				|| paymentTransactionCopyObject.getReversalCode().equals("R")))
			indicateFailure(messages.getString("invalid_reversal_code"));	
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
		return CPE;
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
		return paymentTransactionCopyObject;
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
		return new BatchInputItem("E0321", getCopyObject(),getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (paymentTransactionCopyObject != null)
			return paymentTransactionCopyObject.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
