package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.*;

import java.io.*;
import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.pplus.arch.copyobject.*;
import com.csc.fsg.life.pplus.context.*;
import com.csc.fsg.life.webapp.csvimport.engine.*;

/* Modifications: PPLUS-2570, PPLUSDEV-2619, ENH1312 */

public class CsvAgentContract
	extends CsvEntity
{
	private static final long serialVersionUID = 56478212450228798L;

	private transient ContractsCopyObject contract = null;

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
	public CsvAgentContract(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(CTRT, lineNbr);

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
	protected void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
		throws BusinessObjectException
	{
		contract = (ContractsCopyObject) beanFactory.getManagedBean("contracts");
		contract.init(userContext);
		contract.setLastChangeOperator(userContext.getUserId8());
		contract.setLastChangeDate(new Date());
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(contract, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contract, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contract, "contractType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contract, "effectiveDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contract, "statusCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contract, "abcQualifier", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contract, "abcFactor", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contract, "vestingRule", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contract, "commissionVestingCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contract, "commissionVestingDuration", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contract, "serviceFeeVestingCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contract, "serviceFeeVestingDuration", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contract, "expAllowanceVestingCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contract, "expAllowanceVestingDuration", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contract, "abcVestingCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contract, "abcVestingDuration", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		checkAllRequiredValues(contract);
		//VALIDATE
		validate();
	}
	
	protected void validate() {
		if (!contract.getCompanyCode().isEmpty())
			checkAllowableValue("CompanyCode", "companyCode", contract.getCompanyCode());
	}
	
	protected void checkAllRequiredValues(ContractsCopyObject contract)
			throws BusinessObjectException {
		
		checkAllowableValue("ContractTypeCode", "contractType", contract.getContractType());
		super.checkAllRequiredValues(contract);
	}

	/**
	 * Build default values, which are not maintained through AVM.
	 */
	@Override
	protected void buildCustomDefaultValues()
		throws BusinessObjectException
	{
		super.buildCustomDefaultValues();
		contract.setTemplateInd("N");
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
		return CTRT;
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
		return contract;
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
		return new BatchInputItem("E0303", getCopyObject(),getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (contract != null)
			return contract.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
