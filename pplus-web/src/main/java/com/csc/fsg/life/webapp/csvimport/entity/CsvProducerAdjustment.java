package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.CAJ;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Date;
import java.util.ResourceBundle;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprpfModel;
import com.csc.fsg.life.pplus.arch.bo.AprpfModelImpl;
import com.csc.fsg.life.pplus.arch.service.ProdPreCalcAdjustmentsService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.copyobject.BalanceAdjustmentCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1151, PPREL14-622, ENH1243, ENH1319*/

public class CsvProducerAdjustment
	extends CsvEntity
{
	private static final long serialVersionUID = 5174641816521613422L;

	private transient BalanceAdjustmentCopyObject balanceAdjustment = null;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.financials.ProdAdjustmentsCustom");	
	private static final ResourceBundle sqlErrorUtil = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.common.SQLErrorMessages");
	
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
	public CsvProducerAdjustment(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(CAJ, lineNbr);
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
		balanceAdjustment = (BalanceAdjustmentCopyObject) beanFactory.getManagedBean("balanceAdjustment");
		balanceAdjustment.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(balanceAdjustment, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		String effectiveDate = values.getNextValue();
		if (effectiveDate == null || effectiveDate.isEmpty())
			effectiveDate = DateHelper.toFormattedNumericString(new Date());
		setPropertyValue(balanceAdjustment, "effectiveDate", effectiveDate, lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "description", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "accountAffected", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());		
		setPropertyValue(balanceAdjustment, "offsetAccountNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "adjustmentAmount", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "checkDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "checkNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "debitCreditCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());		
		setPropertyValue(balanceAdjustment, "acctgGenerationInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());		
		setPropertyValue(balanceAdjustment, "earningsSourceR", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "businessCodeR", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "assigneeTaxNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "reasonCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		balanceAdjustment.setTrxCode("CAJ");
		balanceAdjustment.setSystemSourceCode("OL");
		balanceAdjustment.setRecordType("D");
		balanceAdjustment.setActionInd("A");
		// avoid double edits on the same field
		if (!isStateFailed())
		checkAllRequiredValues(balanceAdjustment);
	}
	
	protected void checkAllRequiredValues(BalanceAdjustmentCopyObject balanceAdjustment) {
		if (balanceAdjustment.getCompanyCode().isEmpty())
			indicateMissingRequiredValue("COMPANY-CODE");
		if (balanceAdjustment.getAgentId().isEmpty())
			indicateMissingRequiredValue("AGENT-ID");
		paymentMethodDtccValidation(balanceAdjustment);
		if (balanceAdjustment.getAcctgGenerationInd().equals("Y")) {
			if (balanceAdjustment.getOffsetAccountNumber().equals(""))
				indicateFailure(messages.getString("missing_AccNo"));
		} else if (!balanceAdjustment.getOffsetAccountNumber().equals("") ) {
			indicateFailure(messages.getString("invalid_AcctNo"));
		}
		if (balanceAdjustment.getCheckNumber() != 0 && balanceAdjustment.getCheckDate() == null) 
			indicateFailure(messages.getString("missing_ChkDte"));
		
		if (balanceAdjustment.getCheckDate() != null &&  balanceAdjustment.getCheckNumber() == 0) 
			indicateFailure(messages.getString("missing_ChkNo"));
		
		if (balanceAdjustment.getAccountAffected().equals("ASSN") 
				&& (balanceAdjustment.getAssigneeTaxNumber().trim().equals(""))) 
			indicateFailure(messages.getString("missing_AssgTaxId"));
		
		if (balanceAdjustment.getEarningsSourceR() == null || balanceAdjustment.getEarningsSourceR().equals("")) 
			indicateFailure(messages.getString("missing_EarnSrc"));
		
		if (balanceAdjustment.getEarningsSourceR() != null && !balanceAdjustment.getEarningsSourceR().equals("")) {
			
			if (balanceAdjustment.getEarningsSource() >= 1  
					&& balanceAdjustment.getEarningsSource() <= 10 
					&& !balanceAdjustment.getBusinessCodeR().trim().equals("")) 
				indicateFailure(messages.getString("invalid_BusCde"));
			else if (balanceAdjustment.getEarningsSource() >= 11  
					&& balanceAdjustment.getEarningsSource() <= 22 
					&& balanceAdjustment.getBusinessCodeR().equals("")) 
				indicateFailure(messages.getString("missing_BusCde"));
			
		}
		if (balanceAdjustment.getDebitCreditCode()== null || balanceAdjustment.getDebitCreditCode().equals("")) 
			indicateFailure(messages.getString("missing_DebCredInd"));
		if (!(balanceAdjustment.getAcctgGenerationInd() == null 
				|| balanceAdjustment.getAcctgGenerationInd().equalsIgnoreCase("Y") 
				|| balanceAdjustment.getAcctgGenerationInd().equalsIgnoreCase("N")))
			indicateFailure(messages.getString("invalid_AcctgGenerationInd"));
		
		if (balanceAdjustment.getReasonCode().equalsIgnoreCase("01")) {
			indicateFailure(messages.getString("invalid_reason_code"));
		}
		
		super.checkAllRequiredValues(balanceAdjustment);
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
		return CAJ;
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
		return balanceAdjustment;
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
		return new BatchInputItem("E0313", getCopyObject(),getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (balanceAdjustment != null)
			return balanceAdjustment.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}

	/**
	 * Gets the ProdPreCalcAdjustmentsService business service.
	 * @return The service.
	 */
	public ProdPreCalcAdjustmentsService getProdPreCalcAdjustmentsService()
	{
		return (ProdPreCalcAdjustmentsService)getService("prodPreCalcAdjustmentsService");
	}
	
	private void paymentMethodDtccValidation(BalanceAdjustmentCopyObject balanceAdjustment) {
		AprpfModel requestData = (AprpfModelImpl) getBean("aprpfModel");
		requestData.setCompanyCode(balanceAdjustment.getCompanyCode());
		requestData.setAgentId(DAOUtils.getJustifiedString(balanceAdjustment.getAgentId().trim(), 10));
		requestData.setProductType("");
		try {
			AprpfModel apptloaModel = (AprpfModel) getProdPreCalcAdjustmentsService().getPaymentMethod(requestData,
					(PPlusUserContext) getUserContext());
			if (apptloaModel != null) {
				if (apptloaModel.getPaymentMethod() != null && apptloaModel.getPaymentMethod().equalsIgnoreCase("D")) {
					indicateFailure(messages.getString("caj_policy_require"));
				}
			}
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getString(sqlState));
			} else {
				e.printStackTrace();
			}
		} catch (BusinessException e) {
			e.printStackTrace();
		}
	}
}
