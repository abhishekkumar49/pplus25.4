package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.CPH;

import java.io.IOException;
import java.util.Date;
import java.util.ResourceBundle;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.copyobject.AgentChangeTransactionCopyObject;
import com.csc.fsg.life.pplus.policy.copyobject.AgentChangeTransactionTransactionInformationCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications: ENH1151 */

public class CsvProducerReplacement extends CsvEntity {
	
	private static final long serialVersionUID = 5113341811780613172L;
	private transient AgentChangeTransactionCopyObject agentChangeTransaction = null;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.policy.PolicyProducerReplacementCustom");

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
	public CsvProducerReplacement(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(CPH, lineNbr);
		setTrxType(ServiceManagerInput.EVENT_MODE_UPDATE);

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
		agentChangeTransaction = (AgentChangeTransactionCopyObject) beanFactory.getManagedBean("agentChangeTransaction");
		agentChangeTransaction.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);
		
		AgentChangeTransactionTransactionInformationCopyObject transactionInfo = (AgentChangeTransactionTransactionInformationCopyObject)agentChangeTransaction.getAgentChangeTransactionTransactionInformation();
		String compCode = values.getNextValue();
		agentChangeTransaction.setCompanyCode(compCode);
		setPropertyValue(transactionInfo, "companyCode", compCode, lineNbr, values.getLatest1BasedColumn());
		String polNum = values.getNextValue();
		agentChangeTransaction.setPolicyNumber(polNum);
		setPropertyValue(transactionInfo, "policyNumber",polNum , lineNbr, values.getLatest1BasedColumn());
		String effectiveDate = values.getNextValue();
		if (effectiveDate == null || effectiveDate.isEmpty())
			effectiveDate = DateHelper.toFormattedNumericString(new Date());
		setPropertyValue(agentChangeTransaction, "effectiveDate", effectiveDate, lineNbr, values.getLatest1BasedColumn());
		
		setPropertyValue(transactionInfo, "producerGroupCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());		
		setPropertyValue(transactionInfo, "level1AgentRoleCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "level1AgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "level1AgentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());	
			
		setPropertyValue(transactionInfo, "oldAgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "oldAgentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "oldAgentRoleCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "oldAgentHierarchyLevel", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());		
		setPropertyValue(transactionInfo, "newAgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "newAgentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "newAgentRoleCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "newAgentHierarchyLevel", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());				
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setHierarchyReplacementInd("N");
		agentChangeTransaction.setTrxCode("CPH");
		agentChangeTransaction.setSystemSourceCode("OL");
		agentChangeTransaction.setRecordType("D");
		agentChangeTransaction.setActionInd("A");
		if (!isStateFailed())
		checkAllRequiredValues(agentChangeTransaction);
	}
	
	protected void checkAllRequiredValues(AgentChangeTransactionCopyObject agentChangeTransaction) {
		if (agentChangeTransaction.getCompanyCode().isEmpty())
			indicateMissingRequiredValue("COMPANY-CODE");
		if (agentChangeTransaction.getPolicyNumber().isEmpty())
			indicateMissingRequiredValue("POLICY-NUMBER");
		if (agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentProfile() == null 
				|| agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentProfile().trim().equals(""))			
			indicateFailure(messages.getString("no_prod_prof"));		
		
		if (agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentId() == null 
				|| agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentId().trim().equals(""))
			indicateFailure(messages.getString("no_prod_id"));		
		
		if (agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentProfile() != null 
				&& agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentId() != null) {
			
				if (agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getOldAgentProfile()
						.equalsIgnoreCase(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentProfile()) 
						&& agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getOldAgentId().trim()
						.equalsIgnoreCase(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentId()))
					indicateFailure(messages.getString("same_prod_prof"));
		}
		
		if (agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentHierarchyLevel() == null 
				|| agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentHierarchyLevel() == 0)
			indicateFailure(messages.getString("no_prod_lvl"));	
		
		if (!(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getLevel1AgentRoleCode()
				.equals(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getOldAgentRoleCode())
				&& agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getOldAgentRoleCode()
				.equals(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentRoleCode())))
			indicateFailure(messages.getString("invalid_rolecode"));	
		super.checkAllRequiredValues(agentChangeTransaction);	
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
		return CPH;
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
		return agentChangeTransaction;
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
		return new BatchInputItem("E0316", getCopyObject(),getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (agentChangeTransaction != null)
			return agentChangeTransaction.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
