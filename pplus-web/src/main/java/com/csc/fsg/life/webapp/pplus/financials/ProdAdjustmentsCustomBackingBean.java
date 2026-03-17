package com.csc.fsg.life.webapp.pplus.financials;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jakarta.faces.model.SelectItem;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AprpfModel;
import com.csc.fsg.life.pplus.arch.bo.AprpfModelImpl;
import com.csc.fsg.life.pplus.arch.bo.PayeeModel;
import com.csc.fsg.life.pplus.arch.bo.PcrModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfaModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.ProdAdjustmentsService;
import com.csc.fsg.life.pplus.arch.service.ProdBalanceAdjustmentsService;
import com.csc.fsg.life.pplus.arch.service.ProdFinancialMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.ProdPreCalcAdjustmentsService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalPayInformation;
import com.csc.fsg.life.pplus.producer.bo.BalanceAdjustment;
import com.csc.fsg.life.pplus.producer.bo.FinancialMaintenance;
import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustment;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: T0177, T0180, PPREL14-622, PPREL14-682, PPREL14-979, PPLUS-602, ENH1243, T0202, T0199, PPLUS-2427, */
/*				  PPLUS-2537, PPLUS-2611, PPLUS-2535, ENH1319, ENH1543																*/

public class ProdAdjustmentsCustomBackingBean extends
		ProdAdjustmentsBackingBean {

	private String cpyCode;
	private String agentId;
	AgentPersonal agentPersonal;
	FacesErrorUtil errorUtil;

	private Object pendingEventTrxObject;
	private Object errorEventTrxObject;
	private String pendingEventTrxCode;
	private String errorEventTrxCode;
	
	private static String FINANCIAL_MAINTENANCE;
	private static String BALANCE_ADJUSTMENTS;
	private static String PRE_CALC_ADJUSTMENTS;
	
	public ProdAdjustmentsCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.financials.ProdAdjustmentsCustom");
	}

	/**
	 * @return the pendingEventTrxCode
	 */
	public String getPendingEventTrxCode() {
		return pendingEventTrxCode;
	}
	/**
	 * @param pendingEventTrxCode the pendingEventTrxCode to set
	 */
	public void setPendingEventTrxCode(String pendingEventTrxCode) {
		this.pendingEventTrxCode = pendingEventTrxCode;
	}
	/**
	 * @return the errorEventTrxCode
	 */
	public String getErrorEventTrxCode() {
		return errorEventTrxCode;
	}
	
	/**
	 * @param errorEventTrxCode the errorEventTrxCode to set
	 */
	public void setErrorEventTrxCode(String errorEventTrxCode) {
		this.errorEventTrxCode = errorEventTrxCode;
	}
	public Object getPendingEventTrxObject() { return pendingEventTrxObject; }
	public Object getErrorEventTrxObject() { return errorEventTrxObject; }
	
	public void setPendingEventTrxObject(Object trxObj) { pendingEventTrxObject = trxObj; }
	public void setErrorEventTrxObject(Object trxObj) { errorEventTrxObject = trxObj; }
	
	/**
	 * Gets the ProdAdjustmentsService business service.
	 * @return The service.
	 */
	public ProdAdjustmentsService getProdAdjustmentsService() {
		return (ProdAdjustmentsService)getService("prodAdjustmentsService");
	}
	
	public void init() throws BusinessException {
		// Call framework first.
		if(isInitialized())
			return;
		
		try {
			super.init();
		} catch (SecurityException ex) {
			initializePage(false);
			throw ex;
		}
		initializePage(true);
		
	}
	
	private void initializePage(boolean hasViewAuthority) throws BusinessException {
		
		if (!hasViewAuthority) {
			preCalculatedAdjustment = (PreCalculatedAdjustment)getBean("preCalculatedAdjustment");
			financialMaintenance = (FinancialMaintenance)getBean("financialMaintenance");
			balanceAdjustment =(BalanceAdjustment)getBean("balanceAdjustment");
			
			renderPreCalcRendered(false);
			renderFinancialMaintenanceRendered(false);
			renderBalanceAdjustmentsRendered(false);
			if (getErrorEventTrxObject() != null) {
				if (getErrorEventTrxCode().equalsIgnoreCase("cajx"))
					renderPreCalcRendered(true);
				else if (getErrorEventTrxCode().equalsIgnoreCase("cai"))
					renderFinancialMaintenanceRendered(true);
				else if (getErrorEventTrxCode().equalsIgnoreCase("caj"))
					renderBalanceAdjustmentsRendered(true);
			} else {
				if (getPendingEventTrxCode().equalsIgnoreCase("cajx"))
					renderPreCalcRendered(true);
				else if (getPendingEventTrxCode().equalsIgnoreCase("cai"))
					renderFinancialMaintenanceRendered(true);
				else if (getPendingEventTrxCode().equalsIgnoreCase("caj"))
					renderBalanceAdjustmentsRendered(true);
			}
		} else {
			FINANCIAL_MAINTENANCE = "0";
			BALANCE_ADJUSTMENTS   = "1";
			PRE_CALC_ADJUSTMENTS  = "2";

			if(FacesUtils.getSessionAttribute("selectedPanelIndex")==null)
				setSelectedPanelIndex(PRE_CALC_ADJUSTMENTS);
			else{
				setSelectedPanelIndex((String)FacesUtils.getSessionAttribute("selectedPanelIndex"));
				FacesUtils.removeSessionAttribute("selectedPanelIndex");
			}

			PPlusUserContext context = (PPlusUserContext) getUserContext();
		
			if (getOperationPreCalc() == null)
				setOperationPreCalc("ADD");

			if (getOperationMain() == null)
				setOperationMain("ADD");

			if (getOperationBalAdj() == null)
				setOperationBalAdj("ADD");
			
			checkPendingErrorEvents();

			if (preCalculatedAdjustment == null) {
				preCalculatedAdjustment = (PreCalculatedAdjustment)getBean("preCalculatedAdjustment");
				preCalculatedAdjustment.init(getUserContext());
				setAgtIdCpyCd(context);
				setUpdateCheckAmtInd(true);
				setPaymentIndicator(true);
				setStatementIndicator(true);
				setAccountGenerationInd(true);
				preCalculatedAdjustment.getPreCalculatedAdjustmentHeaderInfo().setOriginatorCode(context.getUserId());
				preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setPaidAgentLevelR("01");
			}
			
		     setPreCalTaxState(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getStateCode());			
			
			if(financialMaintenance==null){
				financialMaintenance = (FinancialMaintenance)getBean("financialMaintenance");
				financialMaintenance.init(getUserContext());
				setAgtIdCpyCd(context);
			}
			if(balanceAdjustment==null){
				balanceAdjustment =(BalanceAdjustment)getBean("balanceAdjustment");
				balanceAdjustment.init(getUserContext());
				setAgtIdCpyCd(context);
			}
			if (getOperationMain()!=null){
				if(!setFinMainAmounts())
					return;
			}
			if (getOperationBalAdj()!=null){
				setBalAdjAmounts();
			}
		} //End else
	}

	/**
	 * Set agentId and company Code.
	 * 
	 * @param context
	 */
	private void setAgtIdCpyCd(PPlusUserContext context) {
		Producer p = context.getCurrentProducer();
		cpyCode = p.getCompanyCode();
		agentId = p.getProducerId();
	}
	
	
	/**
	 * Check if the Pending/Error event data is to be rendered.
	 */
	private void checkPendingErrorEvents() {
		if(getPendingEventTrxObject() != null || getErrorEventTrxObject() != null){
			renderPreCalcRendered(false);
			renderFinancialMaintenanceRendered(false);
			renderBalanceAdjustmentsRendered(false);
			
			if(getErrorEventTrxObject() != null){
				if(getErrorEventTrxCode().equalsIgnoreCase("cajx"))
					preCalculatedAdjustment = (PreCalculatedAdjustment) getErrorEventTrxObject();
				else if(getErrorEventTrxCode().equalsIgnoreCase("cai"))
					financialMaintenance = (FinancialMaintenance) getErrorEventTrxObject();
				else if(getErrorEventTrxCode().equalsIgnoreCase("caj"))
					balanceAdjustment = (BalanceAdjustment) getErrorEventTrxObject();
			}else{
				if(getPendingEventTrxCode().equalsIgnoreCase("cajx"))
					preCalculatedAdjustment = (PreCalculatedAdjustment) getPendingEventTrxObject();
				else if(getPendingEventTrxCode().equalsIgnoreCase("cai"))
					financialMaintenance = (FinancialMaintenance) getPendingEventTrxObject();
				else if(getPendingEventTrxCode().equalsIgnoreCase("caj"))
					balanceAdjustment = (BalanceAdjustment) getPendingEventTrxObject();
			}
			if(preCalculatedAdjustment!=null){
				PRE_CALC_ADJUSTMENTS = "0";
				FINANCIAL_MAINTENANCE = "-1";
				BALANCE_ADJUSTMENTS   = "-1";
				setSelectedPanelIndex(PRE_CALC_ADJUSTMENTS);
				setPendingOrErrorEventTrxCode("CAJX");
				renderPreCalcRendered(true);
				cpyCode = preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getCompanyCode();
				agentId = preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getAgentId();
				if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPaymentIndicator().equals("Y"))
					setPaymentIndicator(true);
				else
					setPaymentIndicator(false);
				if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getStatementIndicator().equals("Y"))
					setStatementIndicator(true);
				else
					setStatementIndicator(false);
				if (preCalculatedAdjustment	.getPreCalculatedAdjustmentTransactionData().getUpdateCheckAmtInd().equals("Y"))
					setUpdateCheckAmtInd(true);
				else
					setUpdateCheckAmtInd(false);
				if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getAcctgGenerationInd().equals("Y"))
					setAccountGenerationInd(true);
				else
					setAccountGenerationInd(false);
				
				if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getReasonCode() != null

						&& preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getReasonCode().trim().equals("01")) {
					setOperationPreCalc("HIDE");
				} else {
					setOperationPreCalc("UPDATE");
				}
				
				setPreCalTaxState(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getStateCode());
				
				setOperationMain("HIDE");
				setOperationBalAdj("HIDE");
				
			}else if(financialMaintenance !=null){
				FINANCIAL_MAINTENANCE = "0";
				BALANCE_ADJUSTMENTS   = "-1";
				PRE_CALC_ADJUSTMENTS  = "-1";
				setSelectedPanelIndex(FINANCIAL_MAINTENANCE);
				setPendingOrErrorEventTrxCode("CAI");
				renderFinancialMaintenanceRendered(true);
				cpyCode = financialMaintenance.getCompanyCode();
				agentId = financialMaintenance.getAgentId();
				setOperationMain("UPDATE");
				setOperationPreCalc("HIDE");
				setOperationBalAdj("HIDE");
				
			}else{
				BALANCE_ADJUSTMENTS = "0";
				FINANCIAL_MAINTENANCE = "-1";
				PRE_CALC_ADJUSTMENTS  = "-1";
				setSelectedPanelIndex(BALANCE_ADJUSTMENTS);
				setPendingOrErrorEventTrxCode("CAJ");
				renderBalanceAdjustmentsRendered(true);
				cpyCode = balanceAdjustment.getCompanyCode();
				agentId = balanceAdjustment.getAgentId();
				
				if(balanceAdjustment.getAcctgGenerationInd().equals("Y"))
					setAcctgGenerationInd(true);
				else
					setAcctgGenerationInd(false);
				
				if (balanceAdjustment.getReasonCode() != null && balanceAdjustment.getReasonCode().trim().equals("01")) {
					setOperationBalAdj("HIDE");
				} else {
					setOperationBalAdj("UPDATE");
				}
				
				setTaxState(balanceAdjustment.getStateCode());

				setOperationPreCalc("HIDE");
				setOperationMain("HIDE");
			}
		}
	}
	
	/**
	 * Set Amounts for Financial Maintenance
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean setFinMainAmounts() 
		throws BusinessObjectException
	{
		try {
			if (((PPlusUserContext) getUserContext()).hasCurrentAgentPersonal(agentId))
				agentPersonal = ((PPlusUserContext) getUserContext()).getCurrentAgentPersonal();
			else
				agentPersonal = getAgentPersonalInfo(getUserContext().getCompanyCode(), agentId);
			
			if (!agentPersonal.getAgentPersonalPayInformation().isEmpty()) {
				AgentPersonalPayInformation apayInformation = agentPersonal.getAgentPersonalPayInformation().get(0);
				setPrimaryAccountBalance(apayInformation.getPrimaryAccountBalance());
			}
			else {
				setPrimaryAccountBalance(new Double(0d));
			}
			
			setAccountBalance1(agentPersonal.getAccountBalance1());
			setAccountBalance2(agentPersonal.getAccountBalance2());
			setAccountBalance(agentPersonal.getAgentPersonalDeferredCommissionArea().getAccountBalance());
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return false;
		} finally {
			if (agentPersonal == null) {
				agentPersonal = (AgentPersonal) getBean("agentPersonal");
				agentPersonal.init(getUserContext());
			}
		}
		
		return true;
	}

	/**
	 * Set Amounts for Financial Maintenance.
	 */
	private void setBalAdjAmounts() 
	{
		if (agentPersonal == null)
		{
			setPrimaryAccountBalance0(new Double(0d));
			setAccountBalance10(new Double(0d));
			setAccountBalance20(new Double(0d));
			setAccountBalance0(new Double(0d));
		}
		else
		{
			if (!agentPersonal.getAgentPersonalPayInformation().isEmpty())
			{
				AgentPersonalPayInformation apayInformation = agentPersonal.getAgentPersonalPayInformation().get(0);
				setPrimaryAccountBalance0(apayInformation.getPrimaryAccountBalance());
			}
			else
			{
				setPrimaryAccountBalance0(new Double(0d));
			}
			
			setAccountBalance10(agentPersonal.getAccountBalance1());
			setAccountBalance20(agentPersonal.getAccountBalance2());
			setAccountBalance0(agentPersonal.getAgentPersonalDeferredCommissionArea().getAccountBalance());
		}
	}

	/**
	 * Validate the PreCalc data.
	 */
	private void validatePreCalc() {
		//if(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getBwPlanId()==null||preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getBwPlanId().trim().length()==0)
			//FacesUtils.addErrorMessage("mainform:PreCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataBwPlanId",errorUtil.getMessage("no_plan"));
		
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getEffectiveDate()== null || preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getEffectiveDate().equals(""))
			FacesUtils.addErrorMessage("mainform:preCalculatedAdjustmentPreCalculatedAdjustmentTrxCommonAreaKeyEffectiveDate",errorUtil.getMessage("missing_Date"));
		
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("") )
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataEarningsSourceR",errorUtil.getMessage("missing_EarnSrc"));

		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommissionType()== null || preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommissionType().equals("") )
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataEarningsSourceR",errorUtil.getMessage("missing_CommSrc"));
		
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getAgentAccountId().equals("")) {
			if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getProductGroup().equals("")){
				FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataCompElementOrGroup",errorUtil.getMessage("missing_ProdGrp"));
			}
			
			if(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCompElementOrGroup().equals("")){
				FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataCompElementOrGroup",errorUtil.getMessage("missing_CmpElmt"));
			}
			
			if (preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getAgentProfile() == null || preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getAgentProfile().trim().equals("")){
				FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTrxCommonAreaKeyAgentProfile",errorUtil.getMessage("missing_AgentProfile"));
			}
		}
		
		if(getAccountGenerationInd() && preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getAccountNumber().equals("")){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataAccountNumber",errorUtil.getMessage("missing_AccNo"));
		}
		
		if( preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommissionType().equals("R")&& (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("15")||preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("16") ) ){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataEarningsSourceR",errorUtil.getMessage("invalid_EarnSrc_CommTyp"));
		}
		
		if(!preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getBusinessCodeR().trim().equals("") && preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyDuration().equals(new Long(0)) ){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataPolicyDuration" ,errorUtil.getMessage("missing_PolDur"));
		}
		
		if(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyDuration() < 0){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataPolicyDuration",errorUtil.getMessage("invalid_PolDur"));
		}
		
		if( preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPreCalculatedAmount().equals(new Double(0.0)) ){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataPreCalculatedAmount",errorUtil.getMessage("missing_PreCalc"));
		}
		
		if(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR()!= null && !preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("") ){
			if(new Long(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR()) > 10 && preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getBusinessCodeR().equals("")){
				FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataEarningsSourceR",errorUtil.getMessage("invalid_EarnSrc_BusCde"));
			}
		}
		
		if( (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyDuration() > 2 && preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyDuration() <99) &&  (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("11")||preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("12") ) ){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataEarningsSourceR",errorUtil.getMessage("invalid_EarnSrc_Dur0299"));
		}
		
		if( preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyDuration().equals(new Long(1)) &&  (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("13")||preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("14") ) ){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataEarningsSourceR",errorUtil.getMessage("invalid_EarnSrc_Dur01"));
		}
		
		if( preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPaidAgentLevel() < 1 ||  preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPaidAgentLevel() > 98){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataPaidAgentLevelR",errorUtil.getMessage("invalid_PaidProdLvl"));
		}		
		else if( !preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPaidAgentLevel().equals(new Long(1)) &&  preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("15")){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataPaidAgentLevelR",errorUtil.getMessage("invalid_EarnSrc15_PaidProdLvl"));
		}
		else if( preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPaidAgentLevel().equals(new Long(1)) &&  preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("16")){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataPaidAgentLevelR",errorUtil.getMessage("invalid_EarnSrc16_PaidProdLvl"));
		}
		
		if (!preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getWritingAgentId().equals("") &&  preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getWritingAgentProfile().equals("")	){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataWritingAgentId",errorUtil.getMessage("C059"));
		}
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getWritingAgentId().equals("") &&  !preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getWritingAgentProfile().equals("")	){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataWritingAgentId",errorUtil.getMessage("missing_WritProdId"));
		}
		if (!preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getWritingAgentId().equalsIgnoreCase("")&& !preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getWritingAgentProfile().equalsIgnoreCase("")){
			
			AcrModel acr = (AcrModel)getBean("acrModel");
			try {
				acr.init(getUserContext());
			} catch (BusinessObjectException e) {
				e.printStackTrace();
			}
			acr.setCompanyCode(getUserContext().getCompanyCode());
			acr.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
			acr.setAgentProfile(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getWritingAgentProfile());
			List<AcrModel> profileList = null;
			try 
			{
				profileList = getProdPreCalcAdjustmentsService().selectAgentProfileFromACR(getUserContext(), acr);
			}
			catch (DataAccessException e) {
				if (e.getCause() instanceof SQLException) {
					String sqlState = ((SQLException) e.getCause()).getSQLState();
					FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				} else {
					e.printStackTrace();
					FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
				}
			} catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
			}
			
			if(profileList!=null&& profileList.size()==0){
				FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataWritingAgentId", errorUtil.getMessage("invalid_WritProdId"));
			}
		}
				
		if( (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommissionRate() > 100.000 || preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommissionRate() <0.000)  ){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataCommissionRate",errorUtil.getMessage("invalid_CommRate"));
		}
		if( preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getDebitCreditCode()== null || preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getDebitCreditCode().equals("")){
            FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataDebitCreditCode" ,errorUtil.getMessage("missing_DebitCreditCode"));
		}
		if(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommissionType().equalsIgnoreCase("T")&&
				!(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equalsIgnoreCase("15")||preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equalsIgnoreCase("16")	))
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataEarningsSourceR",errorUtil.getMessage("missing_EarnSrc"));
		
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getReasonCode().equalsIgnoreCase("01")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_reason_code"));
		}
	}

	/**
	 * Validate the Financial Maintenance data.
	 */
	private void validateFinMain() {
		if(financialMaintenance.getEffectiveDate()==null || financialMaintenance.getEffectiveDate().toString().trim().length() == 0)
			FacesUtils.addErrorMessage("mainform:financialMaintenanceEffectiveDate",errorUtil.getMessage("missing_Date"));

		int emptyFieldCount=0;

		if(financialMaintenance.getPrimaryAccount().compareTo(0.0D)==0)
			if(!getZeroField().contains("financialMaintenancePrimaryAccount"))
				emptyFieldCount++;
		if(financialMaintenance.getSecondary1Account().compareTo(0.0D)==0)
			if(!getZeroField().contains("financialMaintenanceSecondary1Account"))
				emptyFieldCount++;
		if (financialMaintenance.getSecondary2Account().compareTo(0.0D)==0)
			if(!getZeroField().contains("financialMaintenanceSecondary2Account"))
				emptyFieldCount++;
		if (financialMaintenance.getDeferredAccount().compareTo(0.0D)==0)
			if(!getZeroField().contains("financialMaintenanceDeferredAccount"))
				emptyFieldCount++;
		if(emptyFieldCount>2){			//if there are more than 2 empty fields
			errorUtil.addBundleMessage("missing_Amt");
			return;
		}	
		
		//All changed amounts must add up to 0
		double netChange = new Double("0");
		if(!financialMaintenance.getPrimDbCrCode().equalsIgnoreCase("")){
			if(financialMaintenance.getPrimDbCrCode().equalsIgnoreCase("D"))	//Debit
				netChange -= financialMaintenance.getPrimaryAccount().doubleValue();
			else																//Credit	
				netChange += financialMaintenance.getPrimaryAccount().doubleValue();
		}
		if(!financialMaintenance.getSec1DbCrCode().equalsIgnoreCase("")){
			if(financialMaintenance.getSec1DbCrCode().equalsIgnoreCase("D"))	//Debit
				netChange -= financialMaintenance.getSecondary1Account().doubleValue();
			else																//Credit	
				netChange += financialMaintenance.getSecondary1Account().doubleValue();
		}
		if(!financialMaintenance.getSec2DbCrCode().equalsIgnoreCase("")){
			if(financialMaintenance.getSec2DbCrCode().equalsIgnoreCase("D"))	//Debit
				netChange -= financialMaintenance.getSecondary2Account().doubleValue();
			else																//Credit	
				netChange += financialMaintenance.getSecondary2Account().doubleValue();
		}
		if(!financialMaintenance.getDeffDbCrCode().equalsIgnoreCase("")){
			if(financialMaintenance.getDeffDbCrCode().equalsIgnoreCase("D"))	//Debit
				netChange -= financialMaintenance.getDeferredAccount().doubleValue();
			else																//Credit	
				netChange += financialMaintenance.getDeferredAccount().doubleValue();
		}
		
		if(new Double(netChange).compareTo(0.0D)!=0)
			errorUtil.addBundleMessage("C207");
	}

	/**
	 * Validate the Balance Adjustment data.
	 */
	private void validateBalAdj() {
		
		if(balanceAdjustment.getAccountAffected().equals("ASSN") && (balanceAdjustment.getAssigneeTaxNumber().trim().equals(""))){
			FacesUtils.addErrorMessage("balanceAdjustmentAssigneeTaxNumber" ,errorUtil.getMessage("missing_AssgTaxId"));
		}
		
		if( balanceAdjustment.getEffectiveDate() == null) {
			FacesUtils.addErrorMessage("mainform:balanceAdjustmentEffectiveDate" ,errorUtil.getMessage("missing_Date"));
		}
		if((balanceAdjustment.getCheckDate() != null) &&  balanceAdjustment.getCheckNumber() == 0) {
	        FacesUtils.addErrorMessage("balanceAdjustmentCheckNumber" ,errorUtil.getMessage("missing_ChkNo"));
		}
		if(balanceAdjustment.getCheckNumber() != 0 && (balanceAdjustment.getCheckDate() == null)){
            FacesUtils.addErrorMessage("mainform:balanceAdjustmentCheckDate" ,errorUtil.getMessage("missing_ChkDte"));
		}

		if(balanceAdjustment.getAccountAffected().equals("")){
            FacesUtils.addErrorMessage("balanceAdjustmentAccountAffected" ,errorUtil.getMessage("missing_Acct"));
		}
		
		if(balanceAdjustment.getAdjustmentAmount().equals(new Double(0.0))){
            FacesUtils.addErrorMessage("balanceAdjustmentAdjustmentAmount" ,errorUtil.getMessage("missing_AdjAmt"));
		}
		
		if(balanceAdjustment.getAdjustmentAmount().isNaN()){
            FacesUtils.addErrorMessage("balanceAdjustmentAdjustmentAmount" ,errorUtil.getMessage("invalid_Amt"));
		}
		
		if(balanceAdjustment.getEarningsSourceR()== null ||balanceAdjustment.getEarningsSourceR().equals("") ){
            FacesUtils.addErrorMessage("balanceAdjustmentEarningsSourceR" ,errorUtil.getMessage("missing_EarnSrc"));
		}
		
		if(getAcctgGenerationInd()){
			if(balanceAdjustment.getOffsetAccountNumber().equals(""))
            FacesUtils.addErrorMessage("balanceAdjustmentOffsetAccountNumber" ,errorUtil.getMessage("missing_AccNo"));
		}else if(!balanceAdjustment.getOffsetAccountNumber().equals("") ){
            FacesUtils.addErrorMessage("balanceAdjustmentOffsetAccountNumber" ,errorUtil.getMessage("invalid_AcctNo"));
		}
		
		if(balanceAdjustment.getEarningsSourceR()!= null && !balanceAdjustment.getEarningsSourceR().trim().equals("") ){
			if (balanceAdjustment.getEarningsSource() >= 11
					&& balanceAdjustment.getEarningsSource() <= 22
					&& balanceAdjustment.getBusinessCodeR().trim().equals("")) {
				FacesUtils.addErrorMessage("balanceAdjustmentBusinessCodeR" ,errorUtil.getMessage("missing_BusCde"));
			}
		}
		 		
		if( balanceAdjustment.getDebitCreditCode()== null || balanceAdjustment.getDebitCreditCode().equals("")){
            FacesUtils.addErrorMessage("balanceAdjustmentDebitCreditCode" ,errorUtil.getMessage("missing_DebCredInd"));
		}
		
		if (balanceAdjustment.getReasonCode().equalsIgnoreCase("01")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_reason_code"));
		}
	}

	/**
	 * Manipulate the PreCalc data before submit.
	 */
	private void preSubmitHookPreCalc() throws BusinessException {

		if (getPaymentIndicator())
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setPaymentIndicator("Y");
		else
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setPaymentIndicator("N");
		if (getStatementIndicator())
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setStatementIndicator("Y");
		else
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setStatementIndicator("N");
		if (getUpdateCheckAmtInd())
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setUpdateCheckAmtInd("Y");
		else
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setUpdateCheckAmtInd("N");
		if (getAccountGenerationInd())
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setAcctgGenerationInd("Y");
		else
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setAcctgGenerationInd("N");
		
		if(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPaidAgentLevelR().length()<2)
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setPaidAgentLevelR("0" + preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPaidAgentLevelR());
				
		String tempAccounntNumber = preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getAccountNumber();
		preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setAccountNumber(getLeftJustifiedString(tempAccounntNumber.trim(), 11));
			
		if(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyNumber()!=null){
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setPolicyNumber(DAOUtils.getJustifiedString(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyNumber(), 15));
			} 	
	}
	
	private String getLeftJustifiedString(String str, int size) {
		if (str == null)
			return "";
     else {
         StringBuffer justifyString = new StringBuffer();
         int adjustmentLength = size - str.trim().length();
         for (int i=0; i<adjustmentLength; i++)
             justifyString.append(' ');
			return  str.trim()+ justifyString.toString() ;
		}
	}

	/**
	 * Manipulate the BalAdj data before submit.
	 */
	private void preSubmitHookBalAdj() throws BusinessException{
		
		balanceAdjustment.setDecreaseTaxInc("N");
		
		if(getAcctgGenerationInd())
			balanceAdjustment.setAcctgGenerationInd("Y");
		else
			balanceAdjustment.setAcctgGenerationInd("N");	
		
	    balanceAdjustment.setStateCode(getTaxState());
	}

	/**
	 * Respond to a click on the <em>Delete</em> button.
	 * 
	 * Invoke the business service to perform the delete transaction.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processDelete(){
		boolean processed=true;
		if (getSelectedPanelIndex().equals(PRE_CALC_ADJUSTMENTS)) {
			processed = processPreCalcDelete();
		} else if (getSelectedPanelIndex().equals(FINANCIAL_MAINTENANCE)) {
			processed = processFinMainDelete();
		} else if (getSelectedPanelIndex().equals(BALANCE_ADJUSTMENTS)) {
			processed = processBalAdjDelete();
		}
	
		if(processed)
			((PPlusUserContext)getUserContext()).setProdAdjFromPending_ErrorEvent(false);
		
		return "PRODADJUSTMENT";
	}
	
	/**
	 * Delete the PreCalc data after submit.
	 */
	private boolean processPreCalcDelete() {
		try {
			if(getPendingEventTrxObject() != null)
				preCalculatedAdjustment = (PreCalculatedAdjustment)getPendingEventTrxObject();
			else if(getErrorEventTrxObject() != null){
				preCalculatedAdjustment = (PreCalculatedAdjustment)getErrorEventTrxObject();
				preCalculatedAdjustment.getPreCalculatedAdjustmentHeaderInfo().setRecordType("R");
			}
			preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().setTrxCode("CAJX");
			preCalculatedAdjustment.getPreCalculatedAdjustmentHeaderInfo().setActionInd("D");
			
			return deletePreCalc();
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage("Error ocurred while processing: " + e.getMessage());
			return false;
		}
	}
	
	/**
	 * Delete the Financial Maintenance data after submit.
	 */
	private boolean processFinMainDelete() {
		try {
 			if(getPendingEventTrxObject() != null)
 				financialMaintenance = (FinancialMaintenance)getPendingEventTrxObject();
			else if(getErrorEventTrxObject() != null){
				financialMaintenance = (FinancialMaintenance)getErrorEventTrxObject();
				financialMaintenance.setRecordType("R");
			}
 			financialMaintenance.setTrxCode("CAI");
 			financialMaintenance.setActionInd("D");
 			
			return deleteFinMain();
		 } catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage("Error ocurred while processing: " + e.getMessage());
			return false;
		}
	 }

	/**
	 * Delete the BalAdj data after submit.
	 */
	private boolean processBalAdjDelete() {
		try {
 			if(getPendingEventTrxObject() != null)
 				balanceAdjustment = (BalanceAdjustment)getPendingEventTrxObject();
			else if(getErrorEventTrxObject() != null){
				balanceAdjustment = (BalanceAdjustment)getErrorEventTrxObject();
				balanceAdjustment.setRecordType("R");
			}
 			balanceAdjustment.setTrxCode("CAJ");
 			balanceAdjustment.setActionInd("D");
			return deleteBalAdj();
		 } catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage("Error ocurred while processing: " + e.getMessage());
			return false;
		}
	 }

	/**
	 * Build list of choices for
	 * preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataAgentAccountId
	 * .
	 * @return the list of choices.
	 */
	public List<SelectItem> getPreCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataAgentAccountIdOptions() {
		ProdfaModel prodfa = (ProdfaModel)getBean("prodfaModel");
		prodfa.setCompanyCode(cpyCode);
		prodfa.setProducerId(DAOUtils.getJustifiedString(agentId, 10));
		
		List<ProdfaModel> accountList = null;
		try {
			accountList = getProdPreCalcAdjustmentsService().selectListFromPRODFA(prodfa, getUserContext());
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
         } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
         }
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
		}

		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem(" ", " "));
		if (accountList != null) {
			for (int i = 0; i < accountList.size(); i++) {
				ProdfaModel prodfaModel = (ProdfaModel) accountList.get(i);
				if (prodfaModel.getAgtAcctId() != null) {
					String coreValues = prodfaModel.getAgtAcctId();
					String displayValue = prodfaModel.getAgtAcctId();
					selectItemsList.add(new SelectItem(coreValues, displayValue));
				}
			}
		}

		return selectItemsList;
	}

	/**
	 * Build list of choices for
	 * preCalculatedAdjustmentPreCalculatedAdjustmentTrxCommonAreaKeyAgentProfile.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getPreCalculatedAdjustmentPreCalculatedAdjustmentTrxCommonAreaKeyAgentProfileOptions() {
		AcrModel acr = (AcrModel) getBean("acrModel");
		acr.setCompanyCode(cpyCode);
		acr.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
		List<AcrModel> profileList = new ArrayList<AcrModel>();
		try {
			profileList = getProdPreCalcAdjustmentsService().selectAgentProfileFromACR(getUserContext(), acr);
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
         } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
         }
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
		}
		
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem(" ", " "));
		for (int i = 0; i < profileList.size(); i++) {
			AcrModel acrModel = (AcrModel) profileList.get(i);
			if (acrModel.getAgentProfile() != null) {
				String coreValues = acrModel.getAgentProfile();
				String displayValue = acrModel.getAgentProfile();
				selectItemsList.add(new SelectItem(coreValues, displayValue));
			}
		}
		
		return selectItemsList;
	}

	/**
	 * Build list of choices for balanceAdjustmentAssigneeTaxNumber.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getBalanceAdjustmentAssigneeTaxNumberOptions()
	{
		PayeeModel payee = (PayeeModel)getBean("payeeModel");
		payee.setCompanyCode(cpyCode);
		payee.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
		
		List<PayeeModel> payeeList =new ArrayList<PayeeModel>();
		try 
		{
			payeeList = getProdBalanceAdjustmentsService().inquirePAYEE(payee, getUserContext());
		}
		catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
		}
	
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		for (int i = 0; i < payeeList.size(); i++) {
			PayeeModel pAYEEModel = (PayeeModel) payeeList.get(i);
			if(pAYEEModel.getPayeeTaxId() != null && pAYEEModel.getPayeeStatus().equalsIgnoreCase("A"))
			{
			String coreValues = pAYEEModel.getPayeeTaxId();
			String displayValue = pAYEEModel.getPayeeTaxId();
			selectItemsList.add(new SelectItem(coreValues, displayValue));
			}
		}
		selectItemsList.add(new SelectItem("", ""));
		return selectItemsList;
	}

	/**
	 * Respond to a click on the <em>Cancel</em> button.
	 * 
	 * Cancel any changes and change the state of the page to its initial State
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("ProdAdjustmentsBackingBean");
		return "PRODADJUSTMENT";
	}
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * Invoke the business service to perform the add or update transaction.
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws BusinessException 
	 */
	public String processSubmit() {
		boolean processed=true;
		if (getSelectedPanelIndex().equals(PRE_CALC_ADJUSTMENTS))
			processed = processPreCalcSubmit();
		else if (getSelectedPanelIndex().equals(FINANCIAL_MAINTENANCE))
			processed = processFinMainSubmit();
		else if (getSelectedPanelIndex().equals(BALANCE_ADJUSTMENTS))
			processed = processBalAdjSubmit();
		

		if(processed){
			FacesUtils.setSessionAttribute("selectedPanelIndex", getSelectedPanelIndex());
			FacesUtils.resetManagedBean("ProdAdjustmentsBackingBean");
			((PPlusUserContext)getUserContext()).setProdAdjFromPending_ErrorEvent(false);
		}
		
		return "PRODADJUSTMENT";
	}
	
	/**
	 * Add/update the PreCalc data after submit.
	 * @throws BusinessException 
	 */
	private boolean processPreCalcSubmit() {


			validatePreCalc();
			paymentMethodDtccValidation("CAJX");
			if(FacesUtils.hasErrorMessages())
				return false;
			try {
				preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setStateCode(getPreCalTaxState());
				preSubmitHookPreCalc();
				preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().setTrxCode("CAJX");
				if (getOperationPreCalc().equals("ADD")) {
					preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().setCompanyCode(cpyCode);
					preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().setAgentId(DAOUtils.getJustifiedString(agentId, 10));
					preCalculatedAdjustment.getPreCalculatedAdjustmentHeaderInfo().setActionInd("A");
					return addPreCalc();
				} else {
					if (getErrorEventTrxObject() != null) {
						preCalculatedAdjustment.getPreCalculatedAdjustmentHeaderInfo().setRecordType("R");
					}
					preCalculatedAdjustment.getPreCalculatedAdjustmentHeaderInfo().setActionInd("R");
					return updatePreCalc();
				}
			} catch (Exception e) {
				e.printStackTrace();
				FacesUtils.addErrorMessage("Error ocurred while processing: " + e.getMessage());
				return false;
			}		
	}

	private void paymentMethodDtccValidation(String trx) {
		AprpfModel requestData = (AprpfModelImpl) getBean("aprpfModel");
		buildAprpfModelInput(requestData);
		try {
			AprpfModel apptloaModel = (AprpfModel) getProdPreCalcAdjustmentsService().getPaymentMethod(requestData,
					(PPlusUserContext) getUserContext());
			if (apptloaModel != null) {
				if (apptloaModel.getPaymentMethod() != null && apptloaModel.getPaymentMethod().equalsIgnoreCase("D")) {
					if (trx != null && trx.equalsIgnoreCase("CAJ")) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("caj_policy_require"));
					} else {
						if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyNumber().trim()
								.length() == 0) {
							FacesUtils.addErrorMessage(errorUtil.getMessage("policy_require"));
						} else {
							PcrModel pcrInData = (PcrModel) getBean("pcrModel");
							buildPcrModel(pcrInData);
							List<PcrModel> pcrModelList = getProdPreCalcAdjustmentsService()
									.selectListFromPCR(pcrInData, getUserContext());
							if (pcrModelList.size() == 0)
								FacesUtils.addErrorMessage(errorUtil.getMessage("policy_not_exist"));

						}
					}

				}
			}
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}
	}
	
	private void buildAprpfModelInput(AprpfModel requestData){
		requestData.setCompanyCode(preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getCompanyCode());
		requestData.setAgentId(DAOUtils.getJustifiedString(preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getAgentId().trim(),10));
		requestData.setProductType("");
		if(requestData.getCompanyCode().equalsIgnoreCase(""))
			requestData.setCompanyCode(cpyCode);
		if(requestData.getAgentId().equalsIgnoreCase("          "))
			requestData.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
	}
	private void buildPcrModel(PcrModel pcrInData){
		pcrInData.setCompanyCode(cpyCode);
		pcrInData.setPolicyNumber(DAOUtils.getJustifiedString(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyNumber(), 15));
	}
	
	/**
	 * Add/update the Financial Maintenance data after submit.
	 */
	private boolean processFinMainSubmit() {
		
		try {			
			validateFinMain();
			if(FacesUtils.hasErrorMessages())
				return false;
			
			financialMaintenance.setTrxCode("CAI");

			if (getOperationMain().equals("ADD")){
	 			financialMaintenance.setCompanyCode(cpyCode);
	 			financialMaintenance.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
	 			financialMaintenance.setReversalCode("");
	 			financialMaintenance.setActionInd("A");
				return addFinMain();			
			}else{
				if (getErrorEventTrxObject() != null) {
					financialMaintenance.setRecordType("R");
				} else
					financialMaintenance.setRecordType("D");
	 			financialMaintenance.setActionInd("R");
	 			return updateFinMain();
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage("Error ocurred while processing: " + e.getMessage());
			return false;
		}
	}
	
	/**
	 * Add/update the BalAdj data after submit.
	 */
	private boolean processBalAdjSubmit() {
		
		validateBalAdj();
		paymentMethodDtccValidation("CAJ");
		if(FacesUtils.hasErrorMessages())
			return false; 
		try {
			preSubmitHookBalAdj();
			balanceAdjustment.setTrxCode("CAJ");
			if (getOperationBalAdj().equals("ADD")){
	 			balanceAdjustment.setCompanyCode(cpyCode);
	 			balanceAdjustment.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
	 			balanceAdjustment.setActionInd("A");
	 			return addBalAdj();
			} else {
				if (getErrorEventTrxObject() != null) {
					balanceAdjustment.setRecordType("R");
				} 
	 			balanceAdjustment.setActionInd("R");
				return updateBalAdj();
			}
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage("Error ocurred while processing: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Invoke the business service to perform the add.
	 * 
	 * @return 'false' on error, and 'true' on success.
	 */
	private boolean addFinMain() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			getProdFinancialMaintenanceService().addFinMain(param, financialMaintenance);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("add_pending"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return false;
		} catch (Exception e) {
			e.printStackTrace();
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return false;
		}
		return true;
	}
	
	/**
	 * Invoke the business service to perform the update.
	 * 
	 * @return 'false' on error, and 'true' on success.
	 */
	private boolean updateFinMain() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			getProdFinancialMaintenanceService().updateFinMain(param, financialMaintenance);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			if (getPendingEventTrxObject() != null) {
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 			FacesUtils.addInfoMessage(errorUtil.getMessage("approv_remov"));
	 		}
			else{
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("Record_Updated"));
			}
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return false;
		} catch (Exception e) {
			e.printStackTrace();
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return false;
		}
		return true;
	}

	/**
	 * Invoke the business service to perform the delete.
	 * 
	 * @return 'false' on error, and 'true' on success.
	 */
	private boolean deleteFinMain() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			getProdFinancialMaintenanceService().deleteFinMain(param, financialMaintenance);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("deletion_pending"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return false;
		} catch (Exception e) {
			e.printStackTrace();
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return false;
		}
		return true;
	}

	/**
	 * Invoke the business service to perform the add.
	 * 
	 * @return 'false' on error, and 'true' on success.
	 */
	private boolean addPreCalc() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			getProdPreCalcAdjustmentsService().addPreCalc(param, preCalculatedAdjustment);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("add_pending"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return false;
		} catch (Exception e) {
			e.printStackTrace();
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return false;
		}
		return true;
	}

	/**
	 * Invoke the business service to perform the update.
	 * 
	 * @return 'false' on error, and 'true' on success.
	 */
	private boolean updatePreCalc() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			getProdPreCalcAdjustmentsService().updatePreCalc(param, preCalculatedAdjustment);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			if (getPendingEventTrxObject() != null) {
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 			FacesUtils.addInfoMessage(errorUtil.getMessage("approv_remov"));
	 		}
			else{
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("Record_Updated"));
			}
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return false;
		} catch (Exception e) {
			e.printStackTrace();
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return false;
		}
		return true;
	}

	/**
	 * Invoke the business service to perform the delete for Pre Calc.
	 * 
	 * @return 'false' on error, and 'true' on success.
	 */
	private boolean deletePreCalc() {
		
		// delegate to business service for delete processing
 		try {
 			ServiceParam param = buildServiceParam();
 			getProdPreCalcAdjustmentsService().deletePreCalc(param, preCalculatedAdjustment);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("deletion_pending"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return false;
		} catch (Exception e) {
			e.printStackTrace();
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return false;
		}
		return true;
	}
	
	/**
	 * Invoke the business service to perform the add.
	 * 
	 * @return 'false' on error, and 'true' on success.
	 */
	private boolean addBalAdj() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			getProdBalanceAdjustmentsService().addBalAdj(param, balanceAdjustment);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("add_pending"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return false;
		} catch (Exception e) {
			e.printStackTrace();
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return false;
		}
		return true;
	}
	
	/**
	 * Invoke the business service to perform the update.
	 * 
	 * @return 'false' on error, and 'true' on success.
	 */
	private boolean updateBalAdj() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			getProdBalanceAdjustmentsService().updateBalAdj(param, balanceAdjustment);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			if (getPendingEventTrxObject() != null) {
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 			FacesUtils.addInfoMessage(errorUtil.getMessage("approv_remov"));
	 		}
			else{
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("Record_Updated"));
			}
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return false;
		} catch (Exception e) {
			e.printStackTrace();
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return false;
		}
		return true;
	}

	/**
	 * Invoke the business service to perform the delete
	 * 
	 * @return 'false' on error, and 'true' on success.
	 */
	private boolean deleteBalAdj() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			getProdBalanceAdjustmentsService().deleteBalAdj(param, balanceAdjustment);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("deletion_pending"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return false;
		} catch (Exception e) {
			e.printStackTrace();
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return false;
		}
 		
		return true;
	}
	
	/**
	 * Gets the ProdFinancialMaintenanceService business service.
	 * @return The service.
	 */
	public ProdBalanceAdjustmentsService getProdBalanceAdjustmentsService()
	{
		return (ProdBalanceAdjustmentsService)getService("prodBalanceAdjustmentsService");
	}
	
	/**
	 * Gets the ProdFinancialMaintenanceService business service.
	 * @return The service.
	 */
	public ProdFinancialMaintenanceService getProdFinancialMaintenanceService()
	{
		return (ProdFinancialMaintenanceService)getService("prodFinancialMaintenanceService");
	}

	/**
	 * Gets the ProdPreCalcAdjustmentsService business service.
	 * @return The service.
	 */
	public ProdPreCalcAdjustmentsService getProdPreCalcAdjustmentsService()
	{
		return (ProdPreCalcAdjustmentsService)getService("prodPreCalcAdjustmentsService");
	}
}
