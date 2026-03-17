/* Modifications: ENH1151 */
package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.CPW;

import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.WritingAgentChangeTransactionNewProducerCtr;
import com.csc.fsg.life.pplus.policy.copyobject.WritingAgentChangeTransactionCopyObject;
import com.csc.fsg.life.pplus.policy.copyobject.WritingAgentChangeTransactionNewProducerCtrCopyObject;
import com.csc.fsg.life.pplus.policy.copyobject.WritingAgentChangeTransactionOldProducerCtrCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

public class CsvProducerGroupChange extends CsvEntity {
	
	private static final long serialVersionUID = 5113341811780613172L;
	private transient WritingAgentChangeTransactionCopyObject writingAgentChangeTransaction = null;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.policy.PolicyProducerChangeCustom");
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
	public CsvProducerGroupChange(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(CPW, lineNbr);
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
		writingAgentChangeTransaction =  (WritingAgentChangeTransactionCopyObject) beanFactory.getManagedBean("writingAgentChangeTransaction");
		writingAgentChangeTransaction.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);		
		setPropertyValue(writingAgentChangeTransaction, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(writingAgentChangeTransaction, "policyNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		String effectiveDate = values.getNextValue();
		if (effectiveDate == null || effectiveDate.isEmpty())
			effectiveDate = DateHelper.toFormattedNumericString(new Date());
		setPropertyValue(writingAgentChangeTransaction, "effectiveDate", effectiveDate, lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(writingAgentChangeTransaction, "producerGroupCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		String roleCode = values.getNextValue();
		WritingAgentChangeTransactionOldProducerCtrCopyObject oldProducer = (WritingAgentChangeTransactionOldProducerCtrCopyObject) writingAgentChangeTransaction.createWritingAgentChangeTransactionOldProducerCtr();
		//Load 1st occurrence only from ROLE-CODE field on CSV file
		oldProducer.setOldAgentRoleCode(roleCode);
		writingAgentChangeTransaction.getWritingAgentChangeTransactionOldProducerCtr().add(oldProducer);
		setPropertyValue(writingAgentChangeTransaction, "specialCaseIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());		
					
		for (int index = 0 ; index < 10 ; index++) {	
			WritingAgentChangeTransactionNewProducerCtrCopyObject newProducer = (WritingAgentChangeTransactionNewProducerCtrCopyObject) writingAgentChangeTransaction.createWritingAgentChangeTransactionNewProducerCtr();
			//Load from ROLE-CODE field on CSV file for each occurrence of the following fields that are loaded from the CSV file
			newProducer.setNewAgentRoleCode(roleCode);
			setPropertyValue(newProducer, "newAgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(newProducer, "newAgentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(newProducer, "newAgent1stComm", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());		
			setPropertyValue(newProducer, "newAgent1stProd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(newProducer, "newAgentRnlComm", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(newProducer, "newAgentRnlProd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(newProducer, "hierarchyIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());	
			
			if (index == 0 ? newProducer.isWritingAgentChangeTransactionNewProducerCtrPopulated() : true)
				writingAgentChangeTransaction.getWritingAgentChangeTransactionNewProducerCtr().add(newProducer);
		}
		writingAgentChangeTransaction.setTrxCode("CPW");
		writingAgentChangeTransaction.setSystemSourceCode("OL");
		writingAgentChangeTransaction.setRecordType("D");
		writingAgentChangeTransaction.setActionInd("A");
		if (!isStateFailed())
		checkAllRequiredValues(writingAgentChangeTransaction);
	}
	
	protected void checkAllRequiredValues(WritingAgentChangeTransactionCopyObject writingAgentChangeTransaction) {
		if (writingAgentChangeTransaction.getCompanyCode().isEmpty())
			indicateMissingRequiredValue("COMPANY-CODE");
		if (writingAgentChangeTransaction.getPolicyNumber().isEmpty())
			indicateMissingRequiredValue("POLICY-NUMBER");
		if (!(writingAgentChangeTransaction.getSpecialCaseIndicator().isEmpty() 
				|| writingAgentChangeTransaction.getSpecialCaseIndicator().equalsIgnoreCase("Y")))
			indicateFailure(messages.getString("invalid_specialCaseInd"));
		
		List<WritingAgentChangeTransactionNewProducerCtr> newWritingAgents = writingAgentChangeTransaction.getWritingAgentChangeTransactionNewProducerCtr();
		double commSplit1stTotal = 0, commSplitRenTotal = 0, prodSplit1stTotal = 0, prodSplitRenTotal = 0;			
		
		for (int count1 = 0; count1<newWritingAgents.size(); count1++) {
			WritingAgentChangeTransactionNewProducerCtr newAgent = newWritingAgents.get(count1);
			
			commSplit1stTotal += newAgent.getNewAgent1stComm();
			commSplitRenTotal += newAgent.getNewAgentRnlComm();
			prodSplit1stTotal += newAgent.getNewAgent1stProd();
			prodSplitRenTotal += newAgent.getNewAgentRnlProd();
			if (!newAgent.getNewAgentId().isEmpty())
				for (int count2 = count1+1; count2<newWritingAgents.size(); count2++) {
					WritingAgentChangeTransactionNewProducerCtr nextNewAgent = newWritingAgents.get(count2);
					if(!nextNewAgent.getNewAgentId().isEmpty() && nextNewAgent.getNewAgentId().equalsIgnoreCase(newAgent.getNewAgentId()) &&
							nextNewAgent.getNewAgentProfile().equalsIgnoreCase(newAgent.getNewAgentProfile()))				
						indicateFailure(messages.getString("duplicate_prod_prof_error"));				
				}
		} 
		
		if (commSplit1stTotal != 100.00 || commSplitRenTotal != 100.00 
				|| prodSplit1stTotal != 100.00 || prodSplitRenTotal != 100.00)		
			indicateFailure(messages.getString("splits_lt_100_error"));	
		
		for (int noOfAgent = 0; noOfAgent<newWritingAgents.size(); noOfAgent++) {
			WritingAgentChangeTransactionNewProducerCtr newAgent = newWritingAgents.get(noOfAgent);	
			
			if (!(newAgent.getHierarchyIndicator().isEmpty() 
					|| newAgent.getHierarchyIndicator().equalsIgnoreCase("Y")))
				indicateFailure(messages.getString("invalid_HierarchyIndicator"));
			
			if (newAgent.getNewAgentId().isEmpty() && !newAgent.getNewAgentProfile().isEmpty())			
				indicateFailure(messages.getString("no_agt_id"));				
			
			if(	newAgent.getNewAgentProfile().isEmpty() && !newAgent.getNewAgentId().isEmpty())			
				indicateFailure(messages.getString("no_agt_prof"));				
		}
		super.checkAllRequiredValues(writingAgentChangeTransaction);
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
		return CPW;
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
		return writingAgentChangeTransaction;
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
		return new BatchInputItem("E0315", getCopyObject(),getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (writingAgentChangeTransaction != null)
			return writingAgentChangeTransaction.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
