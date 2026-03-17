/* Modifications: ENH1151 ,PPLUSDEV-2618 */
package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.CHR;

import java.io.IOException;
import java.text.ParseException;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.copyobject.AgentHierarchyChangeTrxCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.AgentHierarchyChangeTrxTransactionInformationCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

public class CsvHierarchyReplacement extends CsvEntity {
	
	private static final long serialVersionUID = 5113341811780613172L;
	private transient AgentHierarchyChangeTrxCopyObject agentHierarchyChangeTrx = null;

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
	public CsvHierarchyReplacement(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(CHR, lineNbr);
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
		agentHierarchyChangeTrx = (AgentHierarchyChangeTrxCopyObject) beanFactory.getManagedBean("agentHierarchyChangeTrx");
		agentHierarchyChangeTrx.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);
		
		AgentHierarchyChangeTrxTransactionInformationCopyObject transactionInfo = (AgentHierarchyChangeTrxTransactionInformationCopyObject)agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation();
		agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().setHierarchyLevel(1L);
		try {
			agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().setTerminationDate(DateHelper.parseDate9s("99999999", DateHelper.NUMERIC_FORMAT));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String compCode = values.getNextValue();
		agentHierarchyChangeTrx.setCompanyCode(compCode);
		setPropertyValue(transactionInfo, "companyCode", compCode, lineNbr, values.getLatest1BasedColumn());
		String polNum = DAOUtils.getJustifiedString(values.getNextValue().trim(), 15);		
		agentHierarchyChangeTrx.setPolicyNumber(polNum);
		setPropertyValue(transactionInfo, "policyNumber",polNum , lineNbr, values.getLatest1BasedColumn());
		String effectiveDate = values.getNextValue();
		if (effectiveDate == null || effectiveDate.isEmpty())
			indicateMissingRequiredValue("EFFECTIVE-DATE");
			//effectiveDate = DateHelper.toFormattedNumericString(new Date());
		setPropertyValue(agentHierarchyChangeTrx, "effectiveDate", effectiveDate, lineNbr, values.getLatest1BasedColumn());
		
		setPropertyValue(transactionInfo, "producerGroupCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());		
		setPropertyValue(transactionInfo, "level1AgentRoleCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "level1AgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInfo, "level1AgentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		double commRateOvride = 0;		
		for (int index = 0 ; index < 98 ; index++) {			
			AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject trnAgent = (AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject) transactionInfo.createAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence();
			String cngTrnAgentId = values.getNextValue() ;
			if (cngTrnAgentId != null && !cngTrnAgentId.isEmpty())
				setPropertyValue(trnAgent, "cngTrnAgentId", DAOUtils.getJustifiedString(cngTrnAgentId, 10), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(trnAgent, "cngTrnAgentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			String cngTrnCommRateOvride = values.getNextValue();
			setPropertyValue(trnAgent, "cngTrnCommRateOvride", cngTrnCommRateOvride, lineNbr, values.getLatest1BasedColumn());
			String cngTrnTableEntryOverride = values.getNextValue();
			setPropertyValue(trnAgent, "cngTrnTableEntryOverride", cngTrnTableEntryOverride, lineNbr, values.getLatest1BasedColumn());
			if (!cngTrnCommRateOvride.isEmpty() && !cngTrnTableEntryOverride.isEmpty()) {				
				indicateFailure("BOTH CNG-TRN-COMM-RATE-OVRIDE- "+(index + 1)+" AND CNG-TRN-TABLE-ENTRY-OVERRIDE-"+ (index + 1) +" CANNOT BE ENTERED");
			} else if (!cngTrnCommRateOvride.isEmpty() && cngTrnTableEntryOverride.isEmpty()) {
				trnAgent.setCngTrnOverrideIndicator("R");
			} else if (!cngTrnTableEntryOverride.isEmpty() && cngTrnCommRateOvride.isEmpty()) {
				trnAgent.setCngTrnOverrideIndicator("T");
			}	
			commRateOvride += trnAgent.getCngTrnCommRateOvride();		
			transactionInfo.getAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence().add(trnAgent);
		}
		if (commRateOvride > 100) 
			indicateFailure("CNG-TRN-COMM-RATE-OVRIDE can not be more than 100%");
		agentHierarchyChangeTrx.setTrxCode("CHR");
		agentHierarchyChangeTrx.setSystemSourceCode("OL");
		agentHierarchyChangeTrx.setRecordType("D");
		agentHierarchyChangeTrx.setActionInd("A");	
		if (agentHierarchyChangeTrx.getCompanyCode().isEmpty())
			indicateMissingRequiredValue("COMPANY-CODE");
		if (!isStateFailed())
		checkAllRequiredValues(agentHierarchyChangeTrx);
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
		return CHR;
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
		return agentHierarchyChangeTrx;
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
		return new BatchInputItem("E0317", getCopyObject(),getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (agentHierarchyChangeTrx != null)
			return agentHierarchyChangeTrx.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
