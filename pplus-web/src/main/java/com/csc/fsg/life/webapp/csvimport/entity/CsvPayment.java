package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.PAY;

import java.io.IOException;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.copyobject.PaymentTransactionCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.CsvRealTimeFinancialEntity;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;
import com.csc.fsg.life.webapp.csvimport.exception.CsvDataParseException;

/* Modifications: PPLUSDEV-19220, PPLUSDEV-19236 */

public class CsvPayment
	extends CsvRealTimeFinancialEntity
{
	private static final long serialVersionUID = -6472351009934280994L;

	private transient PaymentTransactionCopyObject payment = null;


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
	 * @throws CsvDataParseException 
	 */
	public CsvPayment(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException 
	{
		super(headers, inputLine);
		logParseActivity(PAY, lineNbr);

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
	 * @throws CsvDataParseException 
	
	 */
	
	Date effectiveDate = null;
	
	private void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
		throws BusinessObjectException
	{
		payment = (PaymentTransactionCopyObject) beanFactory.getManagedBean("paymentTransaction");
		payment.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(payment, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "policyNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "trxCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		if(values.getNextValue()!= null) 
			setPropertyValue(payment, "effectiveDate", values.getLatestValue() , lineNbr, values.getLatest1BasedColumn());
		else
			indicateMissingRequiredValue("effectiveDate");
		setPropertyValue(payment, "groupProcessIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "originatorCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "onlineDeletedRevisedInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		if(values.getNextValue()!= null)
			setPropertyValue(payment, "processDate", values.getLatestValue(), lineNbr, values.getLatest1BasedColumn());
		else
			indicateMissingRequiredValue("processDate");
		setPropertyValue(payment, "systemSourceCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "reversalCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "reversalDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "trxAmount", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "adminSequenceNo", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "coverageSequenceNo", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "productCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "fundNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "insuredLastName", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "policyStatus", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "coverageQualifier", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "premiumCategory", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "commissionIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "multiplePymtInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "_1035Indicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "initialPaymentIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "percentOverride", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "durationOverride", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "durationAdjustment", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "surrenderedAmount", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "surrdByFileCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "userArea1", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "userArea2", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "trxDescription", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "percentOverrideIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "specialClassCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "premiumClassCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "sequenceCapIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "planFirstDepositDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "premiumRateFactor", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "contraPremiumInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "commRteVarCdeA", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "commRteVarCdeB", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "commRteVarCdeC", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "nonStandardIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "specialClassCommissionCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "specialClassCommissionInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "specialClassPremium", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "ratingFactorCommissionCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "ratingFactorCommissionInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "ratingFactorPremium", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "basisAmount", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "priorPaidToDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "paidToDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "confirmationIdInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payment, "confirmationId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		buildSortProperties(payment);
		checkAllRequiredValues(payment);
		validate(payment);
	}
	
	private void validate(PaymentTransactionCopyObject payment) {
		if (!payment.getSystemSourceCode().isEmpty()|| payment.getSystemSourceCode().trim().equals("")) {
			checkAllowableValue("SystemSourceCode", "systemSourceCode", payment.getSystemSourceCode());
		}
		if (payment.get_1035Indicator().isEmpty()|| !payment.get_1035Indicator().equals("")) {
			checkAllowableValue("Indicator1035", "_1035Indicator", payment.get_1035Indicator());
		}
		if (payment.getTrxCode().trim().equals("")) {
			indicateMissingRequiredValue("trxCode");
		} else {
			checkAllowableValue("AAPayTrx", "trxCode", payment.getTrxCode());
		}
		if (payment.getCompanyCode().equals(""))
			indicateMissingRequiredValue("companyCode");
		if (payment.getPolicyNumber().equals(""))
			indicateMissingRequiredValue("policyNumber");
		if (payment.getInsuredLastName().equals(""))
			indicateMissingRequiredValue("insuredLastName");
		if (payment.getPremiumCategory().trim().equals("")) 
			indicateMissingRequiredValue("premiumCategory");
		 else 
			checkAllowableValue("PremiumCategory", "premiumCategory", payment.getPremiumCategory());
		if (!payment.getProductCode().trim().isEmpty()) 
			checkAllowableValue("ProductCode", "productCode", payment.getProductCode());
		if (!payment.getPolicyStatus().trim().isEmpty()) 
			checkAllowableValue("PolicyStatus", "policyStatus", payment.getPolicyStatus());
		
		if (!payment.getPremiumClassCode().trim().isEmpty()) 
			checkAllowableValue("PREMIUM_CLASS_CODE", "premiumClassCode", payment.getPremiumClassCode());
	
		if (payment.getGroupProcessIndicator().isEmpty()||!payment.getGroupProcessIndicator().equals("")) 
			checkAllowableValue("GroupProcessIndicator", "groupProcessIndicator", payment.getGroupProcessIndicator());
		if(!(payment.getReversalCode().equals("R") || payment.getReversalCode().equals("S") || payment.getReversalCode().isEmpty()) ){
			indicateFailure("Invalid value for ReversalCode");
		}
		if(!(payment.getCommissionIndicator().equals("Y") || payment.getCommissionIndicator().equals("N") || payment.getCommissionIndicator().isEmpty()) ){
			indicateFailure("Invalid value for CommissionIndicator");
		}
		if(!(payment.getPercentOverrideIndicator().equals("Y") || payment.getPercentOverrideIndicator().equals("N")
				|| payment.getPercentOverrideIndicator().isEmpty()) ){
			indicateFailure("Invalid value for PercentOverrideIndicator");
		}
		if(!(payment.getConfirmationIdInd().equals("Y") || payment.getConfirmationIdInd().equals("N") ||
				payment.getConfirmationIdInd().isEmpty()) ){
			indicateFailure("Invalid value for ConfirmationIdInd");
		}
		if(!(payment.getInitialPaymentIndicator().equals("Y") || payment.getInitialPaymentIndicator().equals("N")
				|| payment.getInitialPaymentIndicator().isEmpty()) ){
			indicateFailure("Invalid value for InitialPaymentIndicator");
		}
		if(!(payment.getContraPremiumInd().equals("Y") || payment.getContraPremiumInd().equals("N")
			|| payment.getContraPremiumInd().isEmpty()) ){
			indicateFailure("Invalid value for ContraPremiumInd");
		}
		if(!(payment.getNonStandardIndicator().equals("Y") || payment.getNonStandardIndicator().equals("N")
				|| payment.getNonStandardIndicator().isEmpty()) ){
			indicateFailure("Invalid value for NonStandardIndicator");
		}
		if(!(payment.getRatingFactorCommissionInd().equals("Y") || payment.getRatingFactorCommissionInd().equals("N")
				|| payment.getRatingFactorCommissionInd().isEmpty()) ){
			indicateFailure("Invalid value for RatingFactorCommissionInd");
		}
		if(!(payment.getSequenceCapIndicator().equals("Y") || payment.getSequenceCapIndicator().equals("N")
			||	payment.getSequenceCapIndicator().isEmpty()) ){
			indicateFailure("Invalid value for SequenceCapIndicator");
		}
		if(!(payment.getSpecialClassCommissionInd().equals("Y") || payment.getSpecialClassCommissionInd().equals("N")
				|| payment.getSpecialClassCommissionInd().isEmpty()) ){
			indicateFailure("Invalid value for SpecialClassCommissionInd");
		}
		if(!(payment.getOnlineDeletedRevisedInd().equals("Y") || payment.getOnlineDeletedRevisedInd().equals("N")
				|| payment.getOnlineDeletedRevisedInd().isEmpty()) ){
			indicateFailure("Invalid value for OnlineDeletedRevisedInd");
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
		return PAY;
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
		return payment;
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
		// TODO: Get Event ID here.
		return new BatchInputItem("REALT", getCopyObject());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (payment != null)
			return payment.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
