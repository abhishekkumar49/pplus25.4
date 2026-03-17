package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.CPK;

import java.io.IOException;
import java.util.Date;
import java.util.ResourceBundle;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.copyobject.AgentPolicyCommissionAdjustmentCopyObject;
import com.csc.fsg.life.pplus.policy.copyobject.AgentPolicyCommissionAdjustmentTransactionDataCopyObject;
import com.csc.fsg.life.pplus.policy.copyobject.AgentPolicyCommissionAdjustmentTrxCommonAreaKeyCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications: ENH1151, PPREL14-681, PPLUSDEV-2604 ,PPLUSDEV-4983*/

public class CsvPolicyProducerCommissionAdjustment extends CsvEntity {
	
	private static final long serialVersionUID = 5113341811780613172L;
	private transient AgentPolicyCommissionAdjustmentCopyObject agentPolicyCommissionAdjustment = null;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.policy.PolicyAdjustmentsCustom");
	String commCategoryInd;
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
	public CsvPolicyProducerCommissionAdjustment(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(CPK, lineNbr);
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
		agentPolicyCommissionAdjustment = (AgentPolicyCommissionAdjustmentCopyObject) beanFactory.getManagedBean("agentPolicyCommissionAdjustment");
		agentPolicyCommissionAdjustment.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);
		AgentPolicyCommissionAdjustmentTrxCommonAreaKeyCopyObject trxCommon = (AgentPolicyCommissionAdjustmentTrxCommonAreaKeyCopyObject)agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey();
		AgentPolicyCommissionAdjustmentTransactionDataCopyObject transactionInfo = (AgentPolicyCommissionAdjustmentTransactionDataCopyObject)agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData();

		setPropertyValue(trxCommon, "companyCde", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(trxCommon, "policyNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(trxCommon, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(trxCommon, "agentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		String effectiveDate = values.getNextValue();
		if (effectiveDate == null || effectiveDate.isEmpty())
			effectiveDate = DateHelper.toFormattedNumericString(new Date());
		
		setPropertyValue(trxCommon, "effectiveDate", effectiveDate, lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(agentPolicyCommissionAdjustment, "fundNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());		
		setPropertyValue(transactionInfo, "producerGroup", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "writingAgentRoleCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		String writingAgentId = values.getNextValue();
		if (writingAgentId != null && !writingAgentId.isEmpty())
			setPropertyValue(transactionInfo, "writingAgentId", DAOUtils.getJustifiedString(writingAgentId, 10), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "writingAgentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());		
		setPropertyValue(transactionInfo, "commAdjAmt", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		commCategoryInd = values.getNextValue();
		if (!commCategoryInd.equalsIgnoreCase("E") && (commCategoryInd.equalsIgnoreCase("C1") || commCategoryInd.equalsIgnoreCase("C2") || commCategoryInd.equalsIgnoreCase("C3")))
			transactionInfo.setEraServiceFeeCode(" ");	
		else if (!commCategoryInd.equalsIgnoreCase("E") && (commCategoryInd.equalsIgnoreCase("S1") || commCategoryInd.equalsIgnoreCase("S2") || commCategoryInd.equalsIgnoreCase("S3")))
			transactionInfo.setEraServiceFeeCode("S");
		
		if (commCategoryInd.length() == 2)
			commCategoryInd = commCategoryInd.substring(1);
		else
			commCategoryInd = "";
		
		setPropertyValue(transactionInfo, "commCategoryInd", commCategoryInd, lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "dbCrInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		String durationInd = values.getNextValue();
		setPropertyValue(transactionInfo, "durationInd", durationInd.isEmpty()? "1" : durationInd, lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "reasonCodeInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "journalizationInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "sourceCodeInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "memoCodeInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "reportToStatementInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "adjEarningsInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "adjDescription", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "bwPlanId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
	
		trxCommon.setTrxCode("CPK");
		agentPolicyCommissionAdjustment.setSystemSourceCode("OL");
		agentPolicyCommissionAdjustment.setRecordType("D");
		agentPolicyCommissionAdjustment.setActionInd("A");
		checkAllRequiredValues(agentPolicyCommissionAdjustment);
		if (!isStateFailed())
		validate();
	}
	
	private void validate() {
		if (agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getCompanyCde().isEmpty())
			indicateMissingRequiredValue("COMPANY-CODE");
		if (agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getEffectiveDate().after(new Date()))
			 indicateFailure(messages.getString("invalid_eff_dte"));
		
		if (agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getProducerGroup().trim().equalsIgnoreCase(""))
			 indicateFailure(messages.getString("no_prod_group"));						
		
		if (agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getWritingAgentId() == null 
				|| agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getWritingAgentId().trim().equals("")) 
			 indicateFailure(messages.getString("no_wrt_prod"));			
		
		if (agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getWritingAgentProfile() == null 
				|| agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getWritingAgentProfile().trim().equals("")) 
			 indicateFailure(messages.getString("no_wrt_prod_prof"));			
		
		if (agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getAgentId() == null 
				|| agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getAgentId().trim().equals("")) 
			indicateFailure(messages.getString("no_adj_prod"));			
		
		if (agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getAgentProfile() == null 
				|| agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTrxCommonAreaKey().getAgentProfile().trim().equals("")) 
			indicateFailure(messages.getString("no_adj_prod_prof"));			
		
		if (agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getReportToStatementInd().equals("Y") 
				&& (agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getReasonCodeInd().equalsIgnoreCase("CV")
						||agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getReasonCodeInd().equalsIgnoreCase("AD"))) 
			indicateFailure(messages.getString("invalid_report_statement"));			
		
		if (agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getAdjEarningsInd().equalsIgnoreCase("Y")
				&& (agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getReasonCodeInd().equalsIgnoreCase("CV") 
						||agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getReasonCodeInd().equalsIgnoreCase("AD")))
			indicateFailure(messages.getString("invalid_adj_prod_earn"));
		
		if (agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getCommAdjAmt().intValue() == 0.0) 
			indicateFailure(messages.getString("no_amt"));
		
		/*if (agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getJournalizationInd().equalsIgnoreCase("Y")
				&& agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getSourceCodeInd().isEmpty()) 
			indicateFailure(messages.getString("no_source_code_ind"));
		
		if (agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getJournalizationInd().equalsIgnoreCase("Y")
				&& agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getMemoCodeInd().isEmpty()) 
			indicateFailure(messages.getString("no_memo_code_ind"));*/	
		
		if (!(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getJournalizationInd().equalsIgnoreCase("Y") 
				|| agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getJournalizationInd().equalsIgnoreCase("N")))
			indicateFailure(messages.getString("invalid_journ_ind"));
		
		if (!(agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getReportToStatementInd().equalsIgnoreCase("Y") 
				|| agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getReportToStatementInd().equalsIgnoreCase("N")))
			indicateFailure(messages.getString("invalid_ReportToStatementInd"));
		
		if (agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getDbCrInd() != null 
				&&  agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getDbCrInd().isEmpty()) 
			indicateFailure(messages.getString("invalid_DbCrInd"));
		
		if (agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getReasonCodeInd().equalsIgnoreCase("AB") 
				|| agentPolicyCommissionAdjustment.getAgentPolicyCommissionAdjustmentTransactionData().getReasonCodeInd().equalsIgnoreCase("CI")){
			if (!commCategoryInd.trim().equalsIgnoreCase("")){
				indicateFailure(messages.getString("invalid_cat"));
				
			}
		} else {
			if(commCategoryInd.trim().equalsIgnoreCase("")) {
				indicateFailure(messages.getString("no_cat"));
				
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
		return CPK;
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
		return agentPolicyCommissionAdjustment;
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
		return new BatchInputItem("E0319", getCopyObject(),getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (agentPolicyCommissionAdjustment != null)
			return agentPolicyCommissionAdjustment.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
