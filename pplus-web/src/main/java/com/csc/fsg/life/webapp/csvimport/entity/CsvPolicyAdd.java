package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.POLADD;

import java.io.IOException;
import java.util.List;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrxTransactionInformationProducerInfo;
import com.csc.fsg.life.pplus.producer.copyobject.PolicyAddTrxCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.PolicyAddTrxTransactionInformationCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.PolicyAddTrxTransactionInformationProducerInfoCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.CsvRealTimeFinancialEntity;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications: PPLUSDEV-4417, ENH0789, PPLUSDEV-19247 */

public class CsvPolicyAdd
	extends CsvRealTimeFinancialEntity
{
	private static final long serialVersionUID = -8393848723451004341L;

	private transient PolicyAddTrxCopyObject policyAdd = null;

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
	public CsvPolicyAdd(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(POLADD, lineNbr);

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
		policyAdd = (PolicyAddTrxCopyObject) beanFactory.getManagedBean("policyAddTrx");
		policyAdd.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(policyAdd, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyAdd, "policyNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyAdd, "trxCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		if(values.getNextValue()!= null) 
			setPropertyValue(policyAdd, "effectiveDate", values.getLatestValue(), lineNbr, values.getLatest1BasedColumn());
		else
			indicateMissingRequiredValue("effectiveDate");
		setPropertyValue(policyAdd, "groupProcessIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyAdd, "originatorCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		if(values.getNextValue()!= null) 
			setPropertyValue(policyAdd, "processDate", values.getLatestValue(), lineNbr, values.getLatest1BasedColumn());
		else
			indicateMissingRequiredValue("processDate");
		setPropertyValue(policyAdd, "systemSourceCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyAdd, "reversalCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyAdd, "trxAmount", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyAdd, "adminSequenceNo", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyAdd, "coverageSequenceNo", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyAdd, "productCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyAdd, "fundNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		PolicyAddTrxTransactionInformationCopyObject transactionInformation = (PolicyAddTrxTransactionInformationCopyObject) policyAdd.getPolicyAddTrxTransactionInformation();
		setPropertyValue(transactionInformation, "insuredLastName", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "anticipatedAnnualPrem", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "modalPremium", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "coverageFaceAmount", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "issueState", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		if(values.getNextValue()!= null)
			setPropertyValue(transactionInformation, "issueDate", values.getLatestValue(), lineNbr, values.getLatest1BasedColumn());
		else
			indicateMissingRequiredValue("issueDate");
		setPropertyValue(transactionInformation, "policyStatus", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "statutoryCompanyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "productCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "commissionIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "advanceIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "billingClientNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "billingFrequency", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "billOptionCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "userArea1", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "userArea2", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "issueAge", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "coveragePlanCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		List<PolicyAddTrxTransactionInformationProducerInfo> producerInfoList = transactionInformation.getPolicyAddTrxTransactionInformationProducerInfo();
		for (int i = 0; i < 10; i++)
		{
			PolicyAddTrxTransactionInformationProducerInfoCopyObject producerInfo = (PolicyAddTrxTransactionInformationProducerInfoCopyObject) transactionInformation.createPolicyAddTrxTransactionInformationProducerInfo();
			setPropertyValue(producerInfo, "level1AgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(producerInfo, "level1AgentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(producerInfo, "commissionPercent1st", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(producerInfo, "commissionPercentRnl", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(producerInfo, "productionPercent1st", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(producerInfo, "productionPercentRnl", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(producerInfo, "salesGroup", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

			if (producerInfo.isPolicyAddTrxTransactionInformationProducerInfoPopulated())
				producerInfoList.add(producerInfo);
		}

		setPropertyValue(transactionInformation, "lineOfBusinessCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "servicingAgencyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "servicingAgent", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "servicingAgentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		if(values.getNextValue()!= null)
			setPropertyValue(transactionInformation, "applicationSignedDate", values.getLatestValue(), lineNbr, values.getLatest1BasedColumn());
		else
			indicateMissingRequiredValue("applicationSignedDate");
		setPropertyValue(transactionInformation, "marketGroupCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "commissionMethod", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "specialCaseIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "participationCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "pensionCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "qualificationCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "groupIndividualCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "targetIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "insuredSex", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "numberOfLives", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "jointInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "premiumClassCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "specialClassCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "replacementType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "coverageQualifier", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "nonStandardInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "specialClassCommissionCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "ratingFactorCommissionCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "paidToDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "underwritingStatusCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "agentConflictOverrideInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "deleteOriginationCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "residentState", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "issueCounty", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "adminPolicyNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "planEffectiveDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		if(values.getNextValue()!= null)
			setPropertyValue(transactionInformation, "underwritingAcceptDate", values.getLatestValue(), lineNbr, values.getLatest1BasedColumn());
		else
			indicateMissingRequiredValue("underwritingAcceptDate");
		setPropertyValue(transactionInformation, "planName", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "admnClassCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "insuredDob", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "signingAgent", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "planId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "concurrencyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "commOptionCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		if(values.getNextValue()!= null)
			setPropertyValue(transactionInformation, "pcrHoRecvdDate", values.getLatestValue(), lineNbr, values.getLatest1BasedColumn());
		else
			indicateMissingRequiredValue("pcrHoRecvdDate");
		setPropertyValue(transactionInformation, "pcrApplnState", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "pcrDeliveryState", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		/*
		 * values.getNextValue(); values.getNextValue();
		 */
		setPropertyValue(policyAdd, "confirmationIdInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyAdd, "confirmationId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "teamId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		for (PolicyAddTrxTransactionInformationProducerInfo producerInfo : transactionInformation.getPolicyAddTrxTransactionInformationProducerInfo())
			checkAllRequiredValues((PolicyAddTrxTransactionInformationProducerInfoCopyObject) producerInfo);
		transactionInformation.setPlanId(DAOUtils.getJustifiedString(transactionInformation.getPlanId().trim(), 15));
		transactionInformation.setTeamId(DAOUtils.getJustifiedString(transactionInformation.getTeamId().trim(), 10));
		buildSortProperties(policyAdd);

		checkAllRequiredValues(transactionInformation);
		checkAllRequiredValues(policyAdd);
		validate(policyAdd,transactionInformation);
	}
	
	private void validate(PolicyAddTrxCopyObject policyAdd,PolicyAddTrxTransactionInformationCopyObject transactionInformation) {
		if (!policyAdd.getSystemSourceCode().isEmpty()|| policyAdd.getSystemSourceCode().trim().equals("")) {
			checkAllowableValue("SystemSourceCode", "systemSourceCode", policyAdd.getSystemSourceCode());
		}
		if (!policyAdd.getPolicyAddTrxTransactionInformation().getIssueState().isEmpty()) {
			checkAllowableValue("StateCode", "issueState", policyAdd.getPolicyAddTrxTransactionInformation().getIssueState());
		}
		if (!policyAdd.getPolicyAddTrxTransactionInformation().getResidentState().isEmpty()) {
			checkAllowableValue("StateCode", "residentState", policyAdd.getPolicyAddTrxTransactionInformation().getResidentState());
		}
		if (!policyAdd.getPolicyAddTrxTransactionInformation().getPcrDeliveryState().isEmpty()) {
			checkAllowableValue("StateCode", "pcrDeliveryState", policyAdd.getPolicyAddTrxTransactionInformation().getPcrDeliveryState());
		}
		if (!policyAdd.getPolicyAddTrxTransactionInformation().getPcrApplnState().isEmpty()) {
			checkAllowableValue("StateCode", "pcrAppInState", policyAdd.getPolicyAddTrxTransactionInformation().getPcrApplnState());
		}
		if (!policyAdd.getPolicyAddTrxTransactionInformation().getIssueCounty().isEmpty()) {
			checkAllowableValue("IssueCounty", "issueCounty", policyAdd.getPolicyAddTrxTransactionInformation().getIssueCounty());
		}
		if (policyAdd.getTrxCode().trim().equals("")) {
			indicateMissingRequiredValue("trxCode");
		} else {
			checkAllowableValue("AAPolAddTrx", "trxCode", policyAdd.getTrxCode());
		}
		if (policyAdd.getCompanyCode().equals(""))
			indicateMissingRequiredValue("companyCode");
		if (policyAdd.getPolicyNumber().equals(""))
			indicateMissingRequiredValue("policyNumber");
		if (policyAdd.getPolicyAddTrxTransactionInformation().getInsuredLastName().equals(""))
			indicateMissingRequiredValue("insuredLastName");
		if (policyAdd.getPolicyAddTrxTransactionInformation().getLineOfBusinessCode().equals(""))
			indicateMissingRequiredValue("lineOfBusinessCode");
		//if (policyAdd.getPolicyAddTrxTransactionInformation().getCoveragePlanCode().trim().equals("")) 
			//indicateMissingRequiredValue("coveragePlanCode");
		 //else 
			//checkAllowableValue("PremiumCategory", "premiumCategory", policyAdd.getPremiumCategory());
		if (!policyAdd.getProductCode().trim().isEmpty()) 
			checkAllowableValue("ProductCode", "productCode", policyAdd.getProductCode());
		if (!policyAdd.getPolicyAddTrxTransactionInformation().getParticipationCode().isEmpty()) 
			checkAllowableValue("ParticipationCode", "participationCode", policyAdd.getPolicyAddTrxTransactionInformation().getParticipationCode());
		if (!policyAdd.getPolicyAddTrxTransactionInformation().getQualificationCode().isEmpty()) 
			checkAllowableValue("QualificationCode", "qualificationCode", policyAdd.getPolicyAddTrxTransactionInformation().getQualificationCode());
		
		if (!policyAdd.getPolicyAddTrxTransactionInformation().getPolicyStatus().isEmpty()) 
			checkAllowableValue("PolicyStatus", "policyStatus", policyAdd.getPolicyAddTrxTransactionInformation().getPolicyStatus());
		
		if (!policyAdd.getPolicyAddTrxTransactionInformation().getPremiumClassCode().isEmpty()) 
			checkAllowableValue("PREMIUM_CLASS_CODE", "premiumClassCode", policyAdd.getPolicyAddTrxTransactionInformation().getPremiumClassCode());
	
		if (!policyAdd.getPolicyAddTrxTransactionInformation().getPensionCode().isEmpty()) 
			checkAllowableValue("PensionCode", "pensionCode", policyAdd.getPolicyAddTrxTransactionInformation().getPensionCode());
		if (!policyAdd.getPolicyAddTrxTransactionInformation().getGroupIndividualCode().isEmpty()) 
			checkAllowableValue("GroupIndividualCode", "groupIndividualCode", policyAdd.getPolicyAddTrxTransactionInformation().getGroupIndividualCode());
		if (!policyAdd.getPolicyAddTrxTransactionInformation().getBillingFrequency().isEmpty()) 
			checkAllowableValue("BillingFrequency", "billingFrequency", policyAdd.getPolicyAddTrxTransactionInformation().getBillingFrequency());
		if (!policyAdd.getPolicyAddTrxTransactionInformation().getBillOptionCode().isEmpty()) 
			checkAllowableValue("BillOptionCode", "billOptionCode", policyAdd.getPolicyAddTrxTransactionInformation().getBillOptionCode());
		if (!policyAdd.getPolicyAddTrxTransactionInformation().getTargetIndicator().isEmpty()) 
			checkAllowableValue("TargetPolicy", "targetIndicator", policyAdd.getPolicyAddTrxTransactionInformation().getTargetIndicator());
		if (policyAdd.getGroupProcessIndicator().isEmpty()||!policyAdd.getGroupProcessIndicator().equals("")) 
			checkAllowableValue("GroupProcessIndicator", "groupProcessIndicator", policyAdd.getGroupProcessIndicator());
		if(!(transactionInformation.getSpecialCaseIndicator().equals("Y") || transactionInformation.getSpecialCaseIndicator().equals("N")
				||	transactionInformation.getSpecialCaseIndicator().isEmpty()) ){
				indicateFailure("Invalid value for SpecialCaseIndicator");
			}
		if(!(policyAdd.getConfirmationIdInd().equals("Y") || policyAdd.getConfirmationIdInd().equals("N")
				||	policyAdd.getConfirmationIdInd().isEmpty()) ){
				indicateFailure("Invalid value for ConfirmationIdIndicator");
			}
		if(!(transactionInformation.getJointInd().equals("Y") || transactionInformation.getJointInd().equals("N")
				||	transactionInformation.getJointInd().isEmpty()) ){
				indicateFailure("Invalid value for JointInd");
			}
		if(!(transactionInformation.getAdvanceIndicator().equals("Y") || transactionInformation.getAdvanceIndicator().equals("N")
				||	transactionInformation.getAdvanceIndicator().isEmpty()) ){
				indicateFailure("Invalid value for AdvanceIndicator");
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
		return POLADD;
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
		return policyAdd;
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
		if (policyAdd != null)
			return policyAdd.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
