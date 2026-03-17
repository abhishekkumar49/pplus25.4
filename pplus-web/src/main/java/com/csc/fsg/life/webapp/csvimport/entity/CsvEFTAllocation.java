package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.EFTALL;

import java.io.IOException;
import java.util.ResourceBundle;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.copyobject.AMIEFTAllocationAreaCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications : ENH1275, PPLUS-4072, ENH1312*/

public class CsvEFTAllocation extends CsvEntity {
	
	private static final long serialVersionUID = 948432145642323490L;
	private transient AMIEFTAllocationAreaCopyObject eftAllocation = null;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.producer.ProducerAddCustom");
	private boolean isAllocationAmountNotNumeric = false;
	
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
	public CsvEFTAllocation(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(EFTALL, lineNbr);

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
		eftAllocation = (AMIEFTAllocationAreaCopyObject) beanFactory.getManagedBean("amiEFTAllocationArea");
		eftAllocation.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(eftAllocation, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(eftAllocation, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(eftAllocation, "eftPriorityNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setNonKeyFields(values,lineNbr);
		validate(isAllocationAmountNotNumeric);
		checkAllRequiredValues(eftAllocation);
	}
	
	private void setNonKeyFields(ValueTracker values, int lineNbr) {
		try {
			String allocationType = null;
			String allocationAmountstr = null;
			String eftAccountType = null;
			String transRouteNum = null;
			String accountNum = null;
			String eftStatus = null;
			
			allocationType = values.getNextValue();
			if (allocationType.equals("*")) {
				eftAllocation.setAmiAllocationTypeInd("N");
				setPropertyValue(eftAllocation, "allocationType", "P", lineNbr, values.getLatest1BasedColumn());
			} else {
				eftAllocation.setAmiAllocationTypeInd("Y");
				setPropertyValue(eftAllocation, "allocationType", allocationType, lineNbr, values.getLatest1BasedColumn());
			}
			allocationAmountstr = values.getNextValue();
			if(!allocationAmountstr.trim().equals("")) {
			try {
				Double.valueOf(allocationAmountstr);
			} catch (NumberFormatException nfe) {
				isAllocationAmountNotNumeric = true;
			}
			}
			if (allocationAmountstr.equals("*")) {
				eftAllocation.setAmiAllocationAmountInd("N");
				eftAllocation.setAllocationAmount(0.00);
			} else {
				eftAllocation.setAmiAllocationAmountInd("Y");
				setPropertyValue(eftAllocation, "allocationAmount", allocationAmountstr, lineNbr, values.getLatest1BasedColumn());
			}
			eftAccountType = values.getNextValue();
			if (eftAccountType.equals("*")) {
				eftAllocation.setAmiEftAccountTypeInd("N");
				setPropertyValue(eftAllocation, "eftAccountType", "S", lineNbr, values.getLatest1BasedColumn());
			} else {
				eftAllocation.setAmiEftAccountTypeInd("Y");
				setPropertyValue(eftAllocation, "eftAccountType", eftAccountType, lineNbr, values.getLatest1BasedColumn());
			}
			transRouteNum = values.getNextValue();
			if (transRouteNum.equals("*")) {
				eftAllocation.setAmiTransRouteNumInd("N");
				setPropertyValue(eftAllocation, "transRouteNum", "000000000", lineNbr, values.getLatest1BasedColumn());
			} else {
				eftAllocation.setAmiTransRouteNumInd("Y");
				setPropertyValue(eftAllocation, "transRouteNum", transRouteNum, lineNbr, values.getLatest1BasedColumn());
			}
			accountNum = values.getNextValue();
			if (accountNum.equals("*")) {
				eftAllocation.setAmiAccountNumberInd("N");
				setPropertyValue(eftAllocation, "accountNum", "00", lineNbr, values.getLatest1BasedColumn());
			} else {
				eftAllocation.setAmiAccountNumberInd("Y");
				setPropertyValue(eftAllocation, "accountNum", accountNum, lineNbr, values.getLatest1BasedColumn());
			}
			eftStatus = values.getNextValue();
			if (eftStatus.equals("*")) {
				eftAllocation.setAmiEftStatusInd("N");
				setPropertyValue(eftAllocation, "eftStatus", "I", lineNbr, values.getLatest1BasedColumn());
			} else {
				eftAllocation.setAmiEftStatusInd("Y");
				setPropertyValue(eftAllocation, "eftStatus", eftStatus, lineNbr, values.getLatest1BasedColumn());
			}
		} catch (CopyObjectException e) {
			e.printStackTrace();
		}
	}

	private void validate(boolean isAllocationAmountNotNumeric) {
		
		if(!eftAllocation.getCompanyCode().isEmpty())
			checkAllowableValue("CompanyCode", "companyCode", eftAllocation.getCompanyCode());
		
		if (eftAllocation.getAgentId().trim().equals("")) {
			indicateMissingRequiredValue("agentId");
		} 
		
		if (eftAllocation.getEftPriorityNumber().equals(0L)) 
			indicateMissingRequiredValue("eftPriorityNumber");
		else if ((Double.valueOf(String.valueOf(eftAllocation.getEftPriorityNumber()))).isNaN())
			indicateFailure(messages.getString("invalid_priority_num"));
		else {
			checkAllowableValue("EFT_Priority_Number", "eftPriorityNumber", eftAllocation.getEftPriorityNumber().toString());
		}
		
		if (eftAllocation.getEftAccountType().trim().equals("")) {
			indicateMissingRequiredValue("eftAccountType");
		} else {
			checkAllowableValue("EFT_ACCOUNT_TYPE", "eftAccountType", eftAllocation.getEftAccountType());
		}

		if (eftAllocation.getAllocationType().trim().equals("")) {
			indicateMissingRequiredValue("allocationType");
		} else {
			checkAllowableValue("PayeeDefinitionCode", "allocationType", eftAllocation.getAllocationType());
		}

		if (!isAllocationAmountNotNumeric && eftAllocation.getAllocationAmount().equals(0.0))
			indicateFailure(messages.getString("no_amount"));
			
		if (eftAllocation.getAllocationType().equalsIgnoreCase("A")) {
			if (eftAllocation.getAllocationAmount() < 0.0)
				indicateFailure(messages.getString("allocation_amt_ngt"));
		}
		
		if (eftAllocation.getTransRouteNum().trim().equals("") || eftAllocation.getTransRouteNum().equals("0")) {
			indicateMissingRequiredValue("transRouteNum");
		}
		
		if (eftAllocation.getAccountNum().trim().equals("")) {
			indicateMissingRequiredValue("accountNumber");
		}
		
		if (eftAllocation.getTransRouteNum().trim().length() > 0) {
			if (eftAllocation.getTransRouteNum().trim().length() != 9)
				indicateFailure(messages.getString("invalid_routing_numbers"));
			else if (!eftAllocation.getTransRouteNum().matches("[0-9]+"))
				indicateFailure(messages.getString("invalid_routing_num"));
		}
		if (eftAllocation.getEftStatus() == null || eftAllocation.getEftStatus().trim().length() == 0) {
			indicateMissingRequiredValue("eftStatus");
		} else if (eftAllocation.getEftStatus() != null && eftAllocation.getEftStatus().trim().length() != 0) {
			checkAllowableValue("EFT_STATUS", "eftStatus", eftAllocation.getEftStatus());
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
		return EFTALL;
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
		return eftAllocation;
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
		return new BatchInputItem("E0326", getCopyObject(),getTrxType());
	}
	
	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (eftAllocation != null)
			return eftAllocation.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
