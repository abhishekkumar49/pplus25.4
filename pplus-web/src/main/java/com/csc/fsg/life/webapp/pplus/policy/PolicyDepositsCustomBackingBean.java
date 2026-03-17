package com.csc.fsg.life.webapp.pplus.policy;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import jakarta.faces.model.SelectItem;
/* jakarta.mail.internet.ParseException removed */
//import jakarta.mail.internet.ParseException;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.CovcommModel;
import com.csc.fsg.life.pplus.arch.bo.Pcrs1Model;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PaymentTransaction;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.ValidationWarningErrorRecords;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;


/* Modifications: T0202, T0199, PPLUS-2537, PPLUS-2487, PPLUSDEV-5871, PPLUSDEV-6279, PPLUSDEV-6424, ENH1292,
 * ENH1518, ENH1481 */

/**
 * Basic backing bean for the PolicyDeposits event.
 */
public class PolicyDepositsCustomBackingBean 
    extends PolicyDepositsBackingBean
{
	private Object pendingEventTrxObject;
	private Object errorEventTrxObject;
	private Object historyTrxObject;
	private PolicyCommission policyCommission;
	private FacesErrorUtil errorUtil = null;
	boolean realTimeProcessType = false;

	private static final String CONTINUE_SUBMIT = "CS";
	private static final String DISPLAY_ERRORS_AND_SUBMIT = "DS";
	private static final String DISPLAY_ERRORS_AND_CANCEL = "DC";
	/**
	 * Default constructor.
	 */
	public PolicyDepositsCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.PolicyDepositsCustom");
	}
	
	public Object getPendingEventTrxObject() { return pendingEventTrxObject; }
	public Object getErrorEventTrxObject() { return errorEventTrxObject; }
	public Object getHistoryTrxObject() { return historyTrxObject; }
	
	public void setPendingEventTrxObject(Object trxObj) { pendingEventTrxObject = trxObj; }
	public void setErrorEventTrxObject(Object trxObj) { errorEventTrxObject = trxObj; }
	public void setHistoryTrxObject(Object trxObj) { historyTrxObject = trxObj; }
	
	public void init()
	throws BusinessException
	{
		if(isInitialized())
			return ;
		
		super.init();
		PPlusUserContext pplusContext = (PPlusUserContext) getUserContext();
		policyCommission = pplusContext.getCurrentPolicy();
		requestedFromHistory = "N" ;
		setArchiveDate(policyCommission.getArchiveDate());
		validationWarningErrorRecords = (ValidationWarningErrorRecords)getBean("validationWarningErrorRecords");
		validationWarningErrorRecords.init(getUserContext());
		
		if(getPendingEventTrxObject() != null || getErrorEventTrxObject() != null || getHistoryTrxObject() != null)
		{
			if(getErrorEventTrxObject() != null)
				paymentTransaction = (PaymentTransaction) getErrorEventTrxObject();
			else if(getPendingEventTrxObject() != null)
				paymentTransaction = (PaymentTransaction) getPendingEventTrxObject();
			else{
				paymentTransaction = (PaymentTransaction) getHistoryTrxObject();
				requestedFromHistory = "Y" ;
			}
				
			operation = "DELETE/UPDATE" ;
			initializeTrxSection();
		}
		else
		{
			paymentTransaction = (PaymentTransaction)getBean("paymentTransaction");
			paymentTransaction.init(getUserContext());
			
			operation = "ADD" ;
		}
	}
	private void initializeTrxSection() throws BusinessException
	{
		// initializing eventType dropDown
		if(paymentTransaction != null)
		{
			if(paymentTransaction.getTrxCode().equalsIgnoreCase("Na"))
			{
				if(paymentTransaction.getReversalCode().equalsIgnoreCase("R"))
					setEventType("RDR");
				else
					setEventType("RD");
					
			}
			else if(paymentTransaction.getTrxCode().equalsIgnoreCase("Ma"))
			{
				if(paymentTransaction.getReversalCode().equalsIgnoreCase("R"))
					setEventType("DDR");
				else
					setEventType("DD");
			}
			else if (paymentTransaction.getTrxCode().equalsIgnoreCase("nd")) {
				if (paymentTransaction.getReversalCode().equalsIgnoreCase("R")) {
					setEventType("NDR");
				} else {
					setEventType("ND");
				}
			} else if (paymentTransaction.getTrxCode().equalsIgnoreCase("ra")) {
				if (paymentTransaction.getReversalCode().equalsIgnoreCase("R")) {
					setEventType("RAR");
				} else {
					setEventType("RA");
				}
			}
		}
		
		if (paymentTransaction.getFundNumber().equalsIgnoreCase("000")
				|| paymentTransaction.getFundNumber().equalsIgnoreCase(""))
			paymentTransaction.setFundNumber("");
	}

	public List<SelectItem> getPaymentTransactionCoverageSequenceNoOptions()
	{			
	
	CovcommModel covcommModel = (CovcommModel)getBean("covcommModel");
	covcommModel.setCompanyCode(getUserContext().getCompanyCode());
	covcommModel.setPolicyNumber(DAOUtils.getJustifiedString(policyCommission.getPolicyNumber().trim() , 15));
	Pcrs1Model pcrs1Model = (Pcrs1Model)getBean("pcrs1Model");
	pcrs1Model.setCompanyCode(getUserContext().getCompanyCode());
	pcrs1Model.setPolicyNumber(DAOUtils.getJustifiedString(policyCommission.getPolicyNumber().trim() , 15));
	List<Pcrs1Model> pcrs1List = new ArrayList<Pcrs1Model>();	
	List<SelectItem> selectItems = new ArrayList<SelectItem>();		
	List<CovcommModel> covcommList = new ArrayList<CovcommModel>();
	selectItems.add(new SelectItem("" , "Select"));
	try{		
		covcommList = getPolicyDepositsService().inquireCOVCOMM(covcommModel, getUserContext());
		pcrs1List = getPolicyDepositsService().inquirePCRS1(pcrs1Model, getUserContext());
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
	
	if(policyCommission.getPremiumIndicator().equalsIgnoreCase("P")){
		for (Iterator<Pcrs1Model> iterator = pcrs1List.iterator(); iterator.hasNext();) {
			Pcrs1Model object = iterator.next();
			selectItems.add(new SelectItem("0"+object.getSequenceNumber().toString()));		
		 }
		
	}else if(policyCommission.getPremiumIndicator().equalsIgnoreCase("C")){	
		
		for (Iterator<CovcommModel> iterator = covcommList.iterator(); iterator.hasNext();) {
			CovcommModel object = iterator.next();
			selectItems.add(new SelectItem(object.getCoveragePhase()));
		 }
	}	
	return selectItems ;
  }	
	
	public String processSubmit() {
		String validationResult = null;
		
		if(getProcessAs().equalsIgnoreCase("1"))
			realTimeProcessType = true;
		try {
			if (getRequestedFromHistory().equalsIgnoreCase("Y")) {
				ServiceParam param = buildServiceParam();
				if (getProcessAs().equalsIgnoreCase("1")) {
					getPolicyDepositsService().updateRealTime(param, paymentTransaction);
				} else if (getProcessAs().equalsIgnoreCase("2")) {
					getPolicyDepositsService().update(param, paymentTransaction);
					;
				} else if (getProcessAs().equalsIgnoreCase("3")) {
					getPolicyDepositsService().update(param, paymentTransaction);
				}
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("Reversal_Processed"));

				return "POLHISTORY";
			} else {
				if (validationErrorsProcessAction == null || validationErrorsProcessAction.trim().equals("")) {
					preSubmitHook();
					validationResult = validate();
					if (validationResult.equalsIgnoreCase("fail"))
						return FacesUtils.getCurrentViewId();
				}

				if ((validationResult != null && validationResult.equalsIgnoreCase("pass"))
						|| (validationErrorsProcessAction != null
								&& validationErrorsProcessAction.equalsIgnoreCase(CONTINUE_SUBMIT))) {
					// delegate to business service for add processing
					try {
						
							if (validationErrorsProcessAction != null
									&& validationErrorsProcessAction.equalsIgnoreCase(CONTINUE_SUBMIT)) {
								paymentTransaction.setProcessInd("Y");
							} else if (validationResult != null && validationResult.equalsIgnoreCase("pass")) {
								paymentTransaction.setProcessInd("N");
							}

						if (operation.equalsIgnoreCase("ADD"))
							processAdd();
						else if (operation.equalsIgnoreCase("DELETE/UPDATE"))
							processUpdate();

						if (validationWarningErrorRecords == null
								|| validationWarningErrorRecords.getValidationWarningErrorRecordsErrorDataArea() == null
								|| validationWarningErrorRecords.getValidationWarningErrorRecordsErrorDataArea().size() == 0) {
							validationErrorsProcessAction = null;
							operation = "";
							// transaction processed successfully
							setSuccessful(true);
							setFieldChangeInd(false);
							realTimeProcessType = false;
							FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
							if (getPendingEventTrxObject() != null) {
								FacesUtils.addInfoMessage(errorUtil.getMessage("approv_remov"));
							}
						} else if (validationWarningErrorRecords != null
								&& validationWarningErrorRecords.getValidationWarningErrorRecordsErrorDataArea() != null
								&& validationWarningErrorRecords.getValidationWarningErrorRecordsErrorDataArea().size() > 0) {
							getValidationWarningErrorRecordsErrorDataAreaTableComponent().setFirst(0);
							if (getProcessAs().equalsIgnoreCase("1")) {
								// Realt
								if ((validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("W"))
										&& !paymentTransaction.getReversalCode().equalsIgnoreCase("R")) {
									validationErrorsSelectedAction = "CONT";
									isRealtimeValidationWarningMessageDialogVisible = true;
								} else if (validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("E")) {
									validationErrorsSelectedAction = "CONT"; // Set Default Action
									isRealtimeValidationErrorsWarningMessageDialogVisible = true;
								} else if (validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("C")) {
									validationErrorsSelectedAction = "CONT"; // Set Default Action
									isRealtimeValidationErrorsWarningMessageDialogVisible = true;
								}
							} else {
								// pending pay
								if (validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("W")
										&& !paymentTransaction.getReversalCode().equalsIgnoreCase("R")) {
									validationErrorsSelectedAction = "CONT"; // Set Default Action
									// isValidationErrorsMessageDialogVisible=true;
									isValidationErrorsWarningMessageDialogVisible = true;
								} else if (validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("C")) {
									validationErrorsSelectedAction = "CONT"; // Set Default Action
									isValidationErrorsMessageDialogVisible = true;
								} else if (validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("E")) {
									validationErrorsSelectedAction = "CONT"; // Set Default Action
									isValidationErrorsMessageDialogVisible = true;
								}
							}
						}

					} catch (BusinessException e) {
						FacesUtils.addErrorMessages(e);
						saveMessages();
						return "failure";
					} catch (Exception e) {
						e.printStackTrace();
						FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
						saveMessages();
						return "failure";
					}
				}
			}

		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			saveMessages();
		}
		validationErrorsProcessAction = null;
		if (validationWarningErrorRecords == null) {
			validationWarningErrorRecords = (ValidationWarningErrorRecords) getBean("validationWarningErrorRecords");
			try {
				validationWarningErrorRecords.init(getUserContext());
			} catch (BusinessObjectException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
			}
		}

		return "success";
	}

	/**
	 * Returns the JSF UI component for the ValidationWarningErrorRecordsErrorDataArea table.
	 * 
	 * @return the JSF UI component for the
	 *         ValidationWarningErrorRecordsErrorDataArea table.
	 */
	@Override
	public CustomHtmlDataTable getValidationWarningErrorRecordsErrorDataAreaTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("validationWarningErrorRecordsModalDialogForm:ValidationWarningErrorRecordsErrorDataArea");
	}

	public String processDelete()
	{
		try{
			if(getPendingEventTrxObject() != null){
				paymentTransaction = (PaymentTransaction) getPendingEventTrxObject();
			}else if(getErrorEventTrxObject() != null){
				paymentTransaction = (PaymentTransaction)getErrorEventTrxObject();
				paymentTransaction.setRecordType("R");
			}
			
			ServiceParam param = buildServiceParam();
			paymentTransaction.setActionInd("D");
			getPolicyDepositsService().update(param, paymentTransaction);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("deletion_pending"));
			setSuccessful(true);
			setProcessAs(SelectHelper.getDefaultValue(getUserContext(), "RealTimeAction"));
		}
		catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
	        saveMessages();
	 		return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			return "failure";
		}

		return "DEPOSITS";
	}
	
	public String processCancel()
	{
		if(super.isInitialized())
			FacesUtils.resetManagedBean("PolicyDepositsBackingBean");
		
		if(getPendingEventTrxObject() != null)
			return "PendingEvents" ;
		else
			return "DEPOSITS";
	}
	
	private void processAdd()throws ServiceManagerException, BusinessException
	{
		ServiceParam param = buildServiceParam();
		if (getProcessAs().equalsIgnoreCase("1") || realTimeProcessType)
			validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyDepositsService()
					.addRealTime(param, paymentTransaction);
		else
			validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyDepositsService()
					.add(param, paymentTransaction);
	}
	
	private void processUpdate()throws ServiceManagerException, BusinessException
	{
		ServiceParam param = buildServiceParam();
		if (getProcessAs().equalsIgnoreCase("1") || realTimeProcessType)
			validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyDepositsService()
					.updateRealTime(param, paymentTransaction);
		else
			validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyDepositsService()
					.update(param, paymentTransaction);
	
	}

	private void preSubmitHook()throws BusinessObjectException
	{
		if(operation.equalsIgnoreCase("ADD"))
		{
			paymentTransaction.setActionInd("A");
			paymentTransaction.setCompanyCode(policyCommission.getCompanyCode());
			paymentTransaction.setPolicyNumber(DAOUtils.getJustifiedString(policyCommission.getPolicyNumber().trim() , 15));
			paymentTransaction.setProductCode(policyCommission.getProductPrefix() + policyCommission.getProductSuffix());
			
			if(getEventType().equals("RD"))
			{
				paymentTransaction.setTrxCode("Na");
				paymentTransaction.setReversalCode(" ");
			}else if(getEventType().equals("RDR"))
			{
				paymentTransaction.setTrxCode("Na");
				paymentTransaction.setReversalCode("R");
			}
			else if(getEventType().equals("DD"))
			{
				paymentTransaction.setTrxCode("Ma");
				paymentTransaction.setReversalCode(" ");
			}
			else if(getEventType().equals("DDR"))
			{
				paymentTransaction.setTrxCode("Ma");
				paymentTransaction.setReversalCode("R");
			}
			else if(getEventType().equals("ND")) {
				paymentTransaction.setTrxCode("Nd");
				paymentTransaction.setReversalCode(" ");
			} else if(getEventType().equals("NDR")) {
				paymentTransaction.setTrxCode("Nd");
				paymentTransaction.setReversalCode("R");
			} else if(getEventType().equals("RA")) {
				paymentTransaction.setTrxCode("Ra");
				paymentTransaction.setReversalCode(" ");
			} else if(getEventType().equals("RAR")) {
				paymentTransaction.setTrxCode("Ra");
				paymentTransaction.setReversalCode("R");
			}
			try {
				if ((paymentTransaction.getProcessDate() == null)
				 || paymentTransaction.getProcessDate().before(DateHelper.parseDate9s("19010101", "yyyyMMdd"))
				 || paymentTransaction.getProcessDate().equals(DateHelper.parseDate9s("19010101", "yyyyMMdd"))
				 || paymentTransaction.getProcessDate().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd")))
					paymentTransaction.setProcessDate(new Date(System.currentTimeMillis()));
			} catch (Exception e) {
			}
		}
			
		else{
			if(requestedFromHistory.equalsIgnoreCase("Y"))
				paymentTransaction.setActionInd("A");
			else
				paymentTransaction.setActionInd("R");
		}
		
			if (getErrorEventTrxObject() != null)
				paymentTransaction.setRecordType("R");
	
			if (operation.equalsIgnoreCase("UPDATE")) {
				paymentTransaction.setActionInd("R");
			}
		
		paymentTransaction.setBasisAmount(paymentTransaction.getTrxAmount());
		//paymentTransaction.setProcessDate(new Date(System.currentTimeMillis()));
		
	}
	
	private String validate()
	throws CopyObjectException, BusinessObjectException
	{
		String validationResult = "pass" ;
			
		if(paymentTransaction.getEffectiveDate() == null)
		{
			FacesUtils.addErrorMessage("paymentTransactionEffectiveDate",errorUtil.getMessage("no_eff_dte"));
			validationResult = "fail" ;
		}
		/*
		 * else if(paymentTransaction.getEffectiveDate().after(new
		 * Date(System.currentTimeMillis()))) {
		 * FacesUtils.addErrorMessage("paymentTransactionEffectiveDate",errorUtil.
		 * getMessage("eff_dte_lt_curr_dte")); validationResult = "fail" ; }
		 */
		else if(paymentTransaction.getEffectiveDate().before(policyCommission.getPolicyEffectiveDate()))
		{
			FacesUtils.addErrorMessage("paymentTransactionEffectiveDate",errorUtil.getMessage("eff_dte_lt_pol_eff_dte"));
			validationResult = "fail" ;
		}
		if(paymentTransaction.getCoverageSequenceNo().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("paymentTransactionCoverageSequenceNo",errorUtil.getMessage("no_cov_seq"));
			validationResult = "fail" ;
		}
		
		if(getEventType().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("eventType",errorUtil.getMessage("no_event"));
			validationResult = "fail" ;
		}
		
		if(paymentTransaction.getTrxAmount() == 0.0)
		{
			FacesUtils.addErrorMessage("paymentTransactionTrxAmount",errorUtil.getMessage("no_dep_amt"));
			validationResult = "fail" ;
		}
				
		if(paymentTransaction.getPremiumCategory().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("paymentTransactionPremiumCategory",errorUtil.getMessage("no_dep_cat"));
			validationResult = "fail" ;
		}
		
		return validationResult;
	}
	
	public String submitModalDialog() throws BusinessObjectException {
		if (isValidationErrorsWarningMessageDialogVisible) {
			isValidationErrorsWarningMessageDialogVisible = false;
			setComponentsToRerender(":mainform:hiddenPanelGroup");

			if (validationErrorsSelectedAction.equals("CONT")) {
				validationErrorsProcessAction = CONTINUE_SUBMIT;
			} else if (validationErrorsSelectedAction.equals("ECAN")) {
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_CANCEL;
				isValidationWarningErrorRecordsDialogVisible = true;
			} else if (validationErrorsSelectedAction.equals("ECON")) {
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_SUBMIT;
				isValidationWarningErrorRecordsDialogVisible = true;
			}
		} else if (isValidationErrorsMessageDialogVisible) {
			isValidationErrorsMessageDialogVisible = false;
			setComponentsToRerender(":mainform:hiddenPanelGroup");
			validationErrorsProcessAction = DISPLAY_ERRORS_AND_CANCEL;
			isValidationWarningErrorRecordsDialogVisible = true;

		} else if (isValidationWarningErrorRecordsDialogVisible) {
			isValidationWarningErrorRecordsDialogVisible = false;
			setComponentsToRerender(":mainform:hiddenPanelGroup");

			if (validationErrorsProcessAction.equals(DISPLAY_ERRORS_AND_SUBMIT))
				validationErrorsProcessAction = CONTINUE_SUBMIT;
			else
				validationErrorsProcessAction = null;

		} else if (isRealtimeValidationErrorsWarningMessageDialogVisible) {
			isRealtimeValidationErrorsWarningMessageDialogVisible = false;
			setComponentsToRerender(":mainform:hiddenPanelGroup");
			if (validationErrorsSelectedAction.equals("CONT")) {
				validationErrorsProcessAction = CONTINUE_SUBMIT;
			} else if (validationErrorsSelectedAction.equals("ECAN")) {
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_CANCEL;
				isValidationWarningErrorRecordsDialogVisible = true;
			} else if (validationErrorsSelectedAction.equals("ECON")) {
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_SUBMIT;
				isValidationWarningErrorRecordsDialogVisible = true;
			}
		} else if (isRealtimeValidationWarningMessageDialogVisible) {
			isRealtimeValidationWarningMessageDialogVisible = false;
			setComponentsToRerender(":mainform:hiddenPanelGroup");
			if (validationErrorsSelectedAction.equals("CONT")) {
				validationErrorsProcessAction = CONTINUE_SUBMIT;
			} else if (validationErrorsSelectedAction.equals("ECAN")) {
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_CANCEL;
				isValidationWarningErrorRecordsDialogVisible = true;
			} else if (validationErrorsSelectedAction.equals("ECON")) {
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_SUBMIT;
				isValidationWarningErrorRecordsDialogVisible = true;
			}
		}
		return "success";
	}

	public String cancelModalDialog() {
		if (isValidationErrorsWarningMessageDialogVisible) {
			isValidationErrorsWarningMessageDialogVisible = false;
		} else if (isValidationErrorsMessageDialogVisible) {
			isValidationErrorsMessageDialogVisible = false;
		} else if (isValidationWarningErrorRecordsDialogVisible) {
			isValidationWarningErrorRecordsDialogVisible = false;
			if (validationErrorsProcessAction.equals(DISPLAY_ERRORS_AND_SUBMIT))
				validationErrorsProcessAction = CONTINUE_SUBMIT;
			else
				validationErrorsProcessAction = null;
		} else if (isRealtimeValidationErrorsWarningMessageDialogVisible) {
			isRealtimeValidationErrorsWarningMessageDialogVisible = false;
		} else if (isRealtimeValidationWarningMessageDialogVisible) {
			isRealtimeValidationWarningMessageDialogVisible = false;
		}

		return "success";
	}
}
