package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.CAJX;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;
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
import com.csc.fsg.life.pplus.arch.bo.PcrModel;
import com.csc.fsg.life.pplus.arch.service.ProdAdjustmentsService;
import com.csc.fsg.life.pplus.arch.service.ProdPreCalcAdjustmentsService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustment;
import com.csc.fsg.life.pplus.producer.copyobject.PreCalculatedAdjustmentCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.PreCalculatedAdjustmentHeaderInfoCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.PreCalculatedAdjustmentTransactionDataCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.PreCalculatedAdjustmentTrxCommonAreaKeyCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1151, ENH1243, ENH1319 */

public class CsvProducerPreCalculatedAdjustment extends CsvEntity {
	
	private static final long serialVersionUID = 5125941814444613192L;

	private transient PreCalculatedAdjustmentCopyObject preCalculatedAdjustment = null;
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.financials.ProdAdjustmentsCustom");
	private static final ResourceBundle sqlErrorUtil = ResourceBundle.getBundle("com.csc.fsg.life.webapp.pplus.common.SQLErrorMessages");
	
	/**
	 * Gets the ProdPreCalcAdjustmentsService business service.
	 * @return The service.
	 */
	public ProdPreCalcAdjustmentsService getProdPreCalcAdjustmentsService()
	{
		return (ProdPreCalcAdjustmentsService)getService("prodPreCalcAdjustmentsService");
	}
	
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
	public CsvProducerPreCalculatedAdjustment(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(CAJX, lineNbr);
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
		preCalculatedAdjustment = (PreCalculatedAdjustmentCopyObject) beanFactory.getManagedBean("preCalculatedAdjustment");
		preCalculatedAdjustment.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);
		
		PreCalculatedAdjustmentTrxCommonAreaKeyCopyObject trxCommonArea = (PreCalculatedAdjustmentTrxCommonAreaKeyCopyObject) preCalculatedAdjustment
				.getPreCalculatedAdjustmentTrxCommonAreaKey();		
		PreCalculatedAdjustmentTransactionDataCopyObject preCalculatedAdjTransactionData = (PreCalculatedAdjustmentTransactionDataCopyObject) preCalculatedAdjustment
				.getPreCalculatedAdjustmentTransactionData();
		PreCalculatedAdjustmentHeaderInfoCopyObject preCalculatedAdjHeaderInfo = (PreCalculatedAdjustmentHeaderInfoCopyObject) preCalculatedAdjustment
				.getPreCalculatedAdjustmentHeaderInfo();

		setPropertyValue(trxCommonArea, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(trxCommonArea, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(trxCommonArea, "agentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		String effectiveDate = values.getNextValue();
		if (effectiveDate == null || effectiveDate.isEmpty())
			effectiveDate = DateHelper.toFormattedNumericString(new Date());
		setPropertyValue(trxCommonArea, "effectiveDate", effectiveDate, lineNbr, values.getLatest1BasedColumn());
		
		setPropertyValue(preCalculatedAdjTransactionData, "preCalculatedAmount", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "debitCreditCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "acctgGenerationInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "accountNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "earningsSourceR", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "businessCodeR", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "paymentIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "commissionType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "premiumAmount", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "writingAgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "writingAgentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "paidAgentLevel", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "insuredName", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "policyNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "policyDuration", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "planCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "commPercentSplit", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "commissionRate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "statutoryCompanyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "description", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "agentAccountId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "compElementOrGroup", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "productGroup", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "distMemoCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "batchControlNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "statementIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "updateCheckAmtInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "bwPlanId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(preCalculatedAdjTransactionData, "reasonCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		
		trxCommonArea.setTrxCode("CAJX");
		preCalculatedAdjHeaderInfo.setSystemSourceCode("OL");
		preCalculatedAdjHeaderInfo.setRecordType("D");
		preCalculatedAdjHeaderInfo.setActionInd("A");
		if (!isStateFailed())
		checkAllRequiredValues(preCalculatedAdjustment);
	}
	
	protected void checkAllRequiredValues(PreCalculatedAdjustmentCopyObject preCalculatedAdjustment) {
		
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getCompanyCode().isEmpty())
			indicateMissingRequiredValue("COMPANY-CODE");
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getAgentId().isEmpty())
			indicateMissingRequiredValue("AGENT-ID");
		
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getAgentAccountId().equals("")) {
			if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getProductGroup().equals("")){
				indicateFailure(messages.getString("missing_ProdGrp"));
			}
			
			if(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCompElementOrGroup().equals("")){
				indicateFailure(messages.getString("missing_CmpElmt"));
			}
			
			if (preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getAgentProfile() == null || preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getAgentProfile().trim().equals("")){
				indicateFailure(messages.getString("missing_AgentProfile"));
			}
		}
		
		if(!preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getBusinessCodeR().trim().equals("") && preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyDuration().equals(new Long(0)) ){
			indicateFailure(messages.getString("missing_PolDur"));
		}
		
		if(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyDuration() < 0){
			indicateFailure(messages.getString("invalid_PolDur"));
		}
		
		if ((preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyDuration() > 2 
				&& preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyDuration() <99) 
				&&  (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("11")
						||preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("12")))
			indicateFailure(messages.getString("invalid_EarnSrc_Dur0299"));
		
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyDuration().equals(new Long(1))
				&&  (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("13")
						||preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("14")))
			indicateFailure(messages.getString("invalid_EarnSrc_Dur01"));		
		
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPaidAgentLevel() < 1 
				||  preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPaidAgentLevel() > 98) {
			indicateFailure(messages.getString("invalid_PaidProdLvl"));			
		} else if( !preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPaidAgentLevel().equals(new Long(1)) 
				&&  preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("15")){
			indicateFailure(messages.getString("invalid_EarnSrc15_PaidProdLvl"));
		} else if( preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPaidAgentLevel().equals(new Long(1)) 
				&&  preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("16"))
			indicateFailure(messages.getString("invalid_EarnSrc16_PaidProdLvl"));		

		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getDebitCreditCode()== null 
				|| preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getDebitCreditCode().equals("")) 
			indicateFailure(messages.getString("missing_DebitCreditCode"));		
		
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getAcctgGenerationInd().equals("Y") 
				&& preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getAccountNumber().isEmpty()) 
			indicateFailure(messages.getString("missing_AccNo"));	
		
		if (!preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getAccountNumber().isEmpty() 
				&& !preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getAcctgGenerationInd().equals("Y"))
			indicateFailure(messages.getString("invalid_AcctgGenerationInd_accNo"));	
		
		if (!(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getAcctgGenerationInd().equals("N")
				|| preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getAcctgGenerationInd().equals("Y")))
			indicateFailure(messages.getString("invalid_AcctgGenerationInd"));	
		
		if (!preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getWritingAgentId().equals("") 
				&&  preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getWritingAgentProfile().equals(""))
			indicateFailure(messages.getString("C059"));		
		
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getWritingAgentId().equals("") 
				&&  !preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getWritingAgentProfile().equals(""))
			indicateFailure(messages.getString("missing_WritProdId"));	
		
		if ((preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommissionRate() > 100.000 
				|| preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommissionRate() <0.000)  )
			indicateFailure(messages.getString("invalid_CommRate"));
		
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPreCalculatedAmount().equals(new Double(0.0)))
			indicateFailure(messages.getString("missing_PreCalc"));		
		
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommissionType().equals("R")
				&& (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("15")
						||preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("16") ) )
			indicateFailure(messages.getString("invalid_EarnSrc_CommTyp"));
		
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommissionType().equalsIgnoreCase("T")
				&&!(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equalsIgnoreCase("15")
						||preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equalsIgnoreCase("16")))
			indicateFailure(messages.getString("missing_EarnSrc"));
		
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("") )
			indicateFailure(messages.getString("missing_EarnSrc"));
		
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSource() > 10 
				&& preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getBusinessCode() == 0)
			indicateFailure(messages.getString("invalid_EarnSrc_BusCde"));
		
		if (!(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPaymentIndicator().equalsIgnoreCase("Y")
				|| preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPaymentIndicator().equalsIgnoreCase("N")))
			indicateFailure(messages.getString("invalid_PaymentIndicator"));
		
		if (!(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getStatementIndicator().equalsIgnoreCase("Y")
				|| preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getStatementIndicator().equalsIgnoreCase("N")))
			indicateFailure(messages.getString("invalid_StatementIndicator"));
		
		if (!(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getUpdateCheckAmtInd().equalsIgnoreCase("Y")
				|| preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getUpdateCheckAmtInd().equalsIgnoreCase("N")))
			indicateFailure(messages.getString("invalid_UpdateCheckAmtInd"));
		
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommissionRate() != 0 
				&& (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommissionRate() < 1 
						||  preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommissionRate() > 100)) {
			indicateFailure(messages.getString("invalid_rate"));
		}	
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommPercentSplit() != 0 
				&& (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommPercentSplit() < 1 
						||  preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommPercentSplit() > 100)) {
			indicateFailure(messages.getString("invalid_split"));
		}
		
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getReasonCode().equalsIgnoreCase("01")) {
			indicateFailure(messages.getString("invalid_reason_code"));
		} 
	    paymentMethodDtccValidation(preCalculatedAdjustment);
		super.checkAllRequiredValues(preCalculatedAdjustment);
	}

	private void paymentMethodDtccValidation(PreCalculatedAdjustment preCalculatedAdjustment) {
		AprpfModel requestData = (AprpfModelImpl) getBean("aprpfModel");
		buildAprpfModelInput(requestData, preCalculatedAdjustment);
		try {
			AprpfModel apptloaModel = (AprpfModel) getProdPreCalcAdjustmentsService().getPaymentMethod(requestData,
					(PPlusUserContext) getUserContext());
			if (apptloaModel != null) {
				if (apptloaModel.getPaymentMethod().equalsIgnoreCase("D")) {
					if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyNumber()
							.trim().length() == 0) {
						indicateFailure(messages.getString("policy_require"));
					} else {
						PcrModel model = (PcrModel) getBean("pcrModel");
						buildPcrModel(model, preCalculatedAdjustment);
						List<PcrModel> pcrModelList = getProdPreCalcAdjustmentsService().selectListFromPCR(model,
								getUserContext());
						if (pcrModelList.size() == 0)
							indicateFailure(messages.getString("policy_not_exist"));

					}
				}
			}
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getString(sqlState));
				e.printStackTrace();
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
		}

	}
	
	private void buildAprpfModelInput(AprpfModel requestData,PreCalculatedAdjustment preCalculatedAdjustment){
		requestData.setCompanyCode(preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getCompanyCode());
		requestData.setAgentId(DAOUtils.getJustifiedString(preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getAgentId().trim(),10));
		requestData.setProductType("");
	}
	
	private void buildPcrModel(PcrModel pcrInData,PreCalculatedAdjustment preCalculatedAdjustment){
		pcrInData.setCompanyCode(preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getCompanyCode());
		pcrInData.setPolicyNumber(DAOUtils.getJustifiedString(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyNumber(), 15));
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
		return CAJX;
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
		return preCalculatedAdjustment;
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
		return new BatchInputItem("E0314", getCopyObject(),getTrxType());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (preCalculatedAdjustment != null)
			return preCalculatedAdjustment.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
