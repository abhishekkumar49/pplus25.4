package com.csc.fsg.life.webapp.pplus.policy;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecords;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordsPolicyHierarchy;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroupsProducerRecord;
import com.csc.fsg.life.pplus.policy.bo.ValidationWarningErrorRecords;
import com.csc.fsg.life.pplus.policy.bo.ValidationWarningErrorRecordsErrorDataArea;
import com.csc.fsg.life.pplus.producer.bo.AgentHierarchyChangeTrx;
import com.csc.fsg.life.pplus.producer.bo.AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence;
import com.csc.fsg.life.pplus.producer.bo.AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence;
import com.csc.fsg.life.pplus.producer.bo.CngTrnAgentOccurrence;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: PPREL14-264, T0202, T0199, PPLUS-2537, ENH1273, PPLUS-3667, PPLUS-3744, PPLUS-2698,
 *  PPLUSDEV-5873, PPLUSDEV-6283, PPLUSDEV-6285, PPLUSDEV-6284, PPLUSDEV-6285, PPLUSDEV-6344,
 *   PPLUSDEV-6433, PPLUSDEV-6797, PPLUSDEV-6988, PPLUSDEV-366, ENH1504 */

public class PolicyHierarchyReplacementCustomBackingBean extends
		PolicyHierarchyReplacementBackingBean {
	
	PolicyCommission pol;
	PolicyHierarchyRecordsPolicyHierarchy cngTrnAgent;
	AgentHierarchyChangeTrx agentHierarchyChangeTrx;
	private FacesErrorUtil errorUtil = null;
	String requestdprocess = null;
	/**
	 * Default constructor.
	 */
	public PolicyHierarchyReplacementCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.PolicyHierarchyReplacementCustom");
	}
	
	private PolicyProducerBackingBean policyProducerBackingBean ;
	public PolicyProducerBackingBean getPolicyProducerBackingBean() { return policyProducerBackingBean; }
	public void setPolicyProducerBackingBean(PolicyProducerBackingBean policyProdBackingBean) { policyProducerBackingBean = policyProdBackingBean; }
	
	private Object pendingEventTrxObject;
	private Object errorEventTrxObject;
	private Object historyTrxObject;
	
	public Object getPendingEventTrxObject() { return pendingEventTrxObject; }
	public Object getErrorEventTrxObject() { return errorEventTrxObject; }
	public Object getHistoryTrxObject() { return historyTrxObject; }
	
	public void setPendingEventTrxObject(Object trxObj) { pendingEventTrxObject = trxObj; }
	public void setErrorEventTrxObject(Object trxObj) { errorEventTrxObject = trxObj; }
	public void setHistoryTrxObject(Object trxObj) { historyTrxObject = trxObj; }
	
	private static final String CONTINUE_SUBMIT = "CS";
	private static final String DISPLAY_ERRORS_AND_SUBMIT = "DS";
	private static final String DISPLAY_ERRORS_AND_CANCEL = "DC";
	
	
	public void init() throws BusinessException {
		// Call framework first.
		if (isInitialized()) {
			return;
		}
		super.init();
		fetchRecords();
		validationWarningErrorRecords = (ValidationWarningErrorRecords)getBean("validationWarningErrorRecords");
		validationWarningErrorRecords.init(getUserContext());
	}
	
	private void fetchRecords() throws BusinessObjectException {
		pol = ((PPlusUserContext)getUserContext()).getCurrentPolicy();
		policyHierarchyRecords= (PolicyHierarchyRecords)getBean("policyHierarchyRecords");
		policyHierarchyRecords.init(getUserContext());		
		policyHierarchyRecords.init(getUserContext());
		setArchiveDate(pol.getArchiveDate());
		
		if (getPendingEventTrxObject() != null || getErrorEventTrxObject() != null || getHistoryTrxObject() != null) {
			setRequestedFrom("DataCollect");
			setOperation("INQUIRY");
			
			if(getErrorEventTrxObject() != null)
				agentHierarchyChangeTrx = (AgentHierarchyChangeTrx) getErrorEventTrxObject();
			else if(getPendingEventTrxObject() != null)
				agentHierarchyChangeTrx = (AgentHierarchyChangeTrx)getPendingEventTrxObject();
			else {
				agentHierarchyChangeTrx = (AgentHierarchyChangeTrx)getHistoryTrxObject();
				setRequestedFrom("History");
				setOperation("INQUIRY");
			}
			setProducerGp(agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().getProducerGroupCode());
			setRole(agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().getLevel1AgentRoleCode());
			setRevFileCode(agentHierarchyChangeTrx.getReversalCode());
			setEffDate(agentHierarchyChangeTrx.getEffectiveDate());
			setProcessDate(agentHierarchyChangeTrx.getProcessDate());
		}
		else {
			setRequestedFrom("Online");
			setOperation("INQUIRY");
			setErrorMsg("yes");
			policyHierarchyRecords= (PolicyHierarchyRecords)getBean("policyHierarchyRecords");
			policyHierarchyRecords.init(getUserContext());
			agentHierarchyChangeTrx  = (AgentHierarchyChangeTrx)getBean("agentHierarchyChangeTrx");
			agentHierarchyChangeTrx.init(getUserContext());
		}
		try {
			fetchProducerHierarchyRecords();
		} catch (BusinessException e) {
			e.printStackTrace();
		}
	}

	private String fetchProducerHierarchyRecords() throws BusinessException {
		ServiceParam param = buildServiceParam();
		ProducerGroupRecordsProducerGroupsProducerRecord selectedGroupRecord = policyProducerBackingBean.getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject();
		policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().clear();	
		try {
			if (getOperation().equalsIgnoreCase("INQUIRY") && getPendingEventTrxObject() == null
					&& getErrorEventTrxObject() == null && getHistoryTrxObject() == null) {
				setProducerGp(selectedGroupRecord.getProdRecProdGroupCode());
				setRole(selectedGroupRecord.getProdRecAgentRoleCode());
			
				InquiryRequest inquiryRequest;
				inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
				inquiryRequest.init(getUserContext());
				inquiryRequest.setCompanyCode(pol.getCompanyCode());
				inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(pol.getPolicyNumber().trim(), 15));
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(selectedGroupRecord.getProdRecAgentId().trim(), 10));
				inquiryRequest.setAgentProfile(selectedGroupRecord.getProdRecAgentProfile());
				inquiryRequest.setProducerGrp(selectedGroupRecord.getProdRecProdGroupCode());
				inquiryRequest.setRoleCode(selectedGroupRecord.getProdRecAgentRoleCode());
				inquiryRequest.setPplusDateKey(selectedGroupRecord.getProdRecTerminationDate());
			
				policyHierarchyRecords = (PolicyHierarchyRecords)getPolicyHierarchyReplacementService().inquireProducerHierarchy(param, inquiryRequest);
				
				for(PolicyHierarchyRecordsPolicyHierarchy record : policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy()) {
					AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence historyAgentData = (AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence)getBean("agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence");
					historyAgentData.setHistoryAgentId(DAOUtils.getJustifiedString(record.getAgentId(),10));
					historyAgentData.setHistoryAgentProfile(record.getAgentProfile());
					historyAgentData.setHistoryCommRateOvride(Double.valueOf(record.getCommissionRateOr().toString()));
					historyAgentData.setHistoryContractType(record.getContractTypeCode());
					historyAgentData.setHistoryHierarchyLevel(Long.valueOf(record.getHierarchyLevel().trim().equalsIgnoreCase("")? "0" : record.getHierarchyLevel().trim()));
					historyAgentData.setHistoryOverrideIndicator(record.getOverrideIndicator());
					agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().getAgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence().add(historyAgentData);
				}
			} else {
				setProducerGp(agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().getProducerGroupCode());
				if (this.getDisplayOrigProducers() == false) {
					for (AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence record : agentHierarchyChangeTrx
							.getAgentHierarchyChangeTrxTransactionInformation().getAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence()) {
						cngTrnAgent = (PolicyHierarchyRecordsPolicyHierarchy)getBean("policyHierarchyRecordsPolicyHierarchy");
						cngTrnAgent.setAgentId(record.getCngTrnAgentId());
						cngTrnAgent.setAgentProfile(record.getCngTrnAgentProfile());
						cngTrnAgent.setCommissionRateOr(record.getCngTrnCommRateOvride());
						cngTrnAgent.setTableEntryOr(record.getCngTrnTableEntryOverride());
						cngTrnAgent.setHierarchyLevel(record.getCngTrnHierarchyLevel().toString());
						cngTrnAgent.setOverrideIndicator(record.getCngTrnOverrideIndicator());
						cngTrnAgent.setContractTypeCode(record.getCngTrnContractType());
						cngTrnAgent.setHierarchyEffectiveDate(agentHierarchyChangeTrx.getEffectiveDate());
						cngTrnAgent.setCorporateName(fetchAgentName(record.getCngTrnAgentId()));
						policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().add(cngTrnAgent);
					}
				} else {
					for (AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence record : agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation()
							.getAgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence()) {
						cngTrnAgent = (PolicyHierarchyRecordsPolicyHierarchy)getBean("policyHierarchyRecordsPolicyHierarchy");
						cngTrnAgent.setAgentId(record.getHistoryAgentId());
						cngTrnAgent.setAgentProfile(record.getHistoryAgentProfile());
						cngTrnAgent.setCommissionRateOr(record.getHistoryCommRateOvride());
						cngTrnAgent.setTableEntryOr(record.getHistoryTableEntryOverride());
						cngTrnAgent.setHierarchyLevel(record.getHistoryHierarchyLevel().toString());
						cngTrnAgent.setOverrideIndicator(record.getHistoryOverrideIndicator());
						cngTrnAgent.setContractTypeCode(record.getHistoryContractType());
						cngTrnAgent.setCorporateName(fetchAgentName(record.getHistoryAgentId()));
						policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().add(cngTrnAgent);
					}
				}
			}
			// setting the agent name
			for (PolicyHierarchyRecordsPolicyHierarchy record : policyHierarchyRecords
					.getPolicyHierarchyRecordsPolicyHierarchy()) {
				if (record.getCorporateName() == null
						|| record.getCorporateName().equals("")) {
					record.setCorporateName(record.getFirstName() + " " + record.getLastName());
				}				
			}
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		}
		return "success";
	}	
	
	private String fetchAgentName(String agentId) {
		try {
			AprModel request = (AprModel) getBean("aprModel");
			request.setCompanyCode(getUserContext().getCompanyCode());
			request.setAgentId(agentId);

			request = getPolicyHierarchyReplacementService().selectAgentNameFromAPR(request, getUserContext());

			if (request != null) {
				if (request.getSexCode().equalsIgnoreCase("E"))
					return (request.getCorporateName());
				else
					return (request.getFirstName() + " " + request.getLastName());
			}
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	
	public void policyHierarchyRecordsPolicyHierarchySelectedRowChanged(
			ValueChangeEvent event) throws ServiceManagerException, BusinessException {
		setErrorMsg("yes");
		setAfterDeleteInd(false);
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		setOperation("UPDATE");
		if (getPolicyHierarchyRecordsPolicyHierarchySelectedObject() != null && getDisplayOrigProducers() == false) {
			if (agentHierarchyChangeTrx.getActionInd().equalsIgnoreCase("D")) {
				setAfterDeleteInd(true);
			}
			fetchData(getPolicyHierarchyRecordsPolicyHierarchySelectedObject());

		}

		if (event.getNewValue().equals("")) {
			setPolicyHierarchyRecordsPolicyHierarchySelectedRows(String.valueOf(event.getOldValue()));
		}
		
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "HierarchyReplacement");
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	public void fetchData(
			PolicyHierarchyRecordsPolicyHierarchy policyHierarchyRecordsPolicyHierarchy) {
		if (policyHierarchyRecordsPolicyHierarchy.getHierarchyLevel().equals("01")
				|| policyHierarchyRecordsPolicyHierarchy.getHierarchyLevel().equals("1")) {
			if (getAfterDeleteInd() == false) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("lvl_01_sel_for_replacement_error"));
				setAgentId("");
				setAgentProfile("");
				setCommissionRateOr(0.0);
				setTableEntryOr("");
			} else {
				setAgentId("");
				setAgentProfile("");
				setCommissionRateOr(0.0);
				setTableEntryOr("");
			}
		} else {
			setAgentProfile(policyHierarchyRecordsPolicyHierarchy.getAgentProfile());
			setAgentId(policyHierarchyRecordsPolicyHierarchy.getAgentId());
			setCommissionRateOr(Double.valueOf(policyHierarchyRecordsPolicyHierarchy.getCommissionRateOr().toString()));
			setTableEntryOr(policyHierarchyRecordsPolicyHierarchy.getTableEntryOr());
		}
	}
	
	public void addProducer() {
		setPolicyHierarchyRecordsPolicyHierarchySelectedRows("");
		setOperation("ADD");
		setErrorMsg("yes");
		setAgentProfile("");
		setAgentId("");
		setCommissionRateOr(Double.valueOf(0));
		setTableEntryOr("");
		setProcessAs(SelectHelper.getDefaultValue(getUserContext(), "RealTimeAction"));
	}
	
	public String removeProducer() {
		setOperation("ADD");
		setRemoveOperation("yes");
		PolicyHierarchyRecordsPolicyHierarchy obj =  getPolicyHierarchyRecordsPolicyHierarchySelectedObject();

		if(obj.getHierarchyLevel().equals("01") || obj.getHierarchyLevel().equals("1")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("lvl_01_sel_for_deletion_error"));
			setProcessAs(SelectHelper.getDefaultValue(getUserContext(), "RealTimeAction"));
			return "HierarchyReplacement";
		} else {
			policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().remove(obj);
			setAgentProfile("");
			setAgentId("");
			setCommissionRateOr(Double.valueOf(0));
			setTableEntryOr("");
		}
		setPolicyHierarchyRecordsPolicyHierarchySelectedRows("");
		setErrorMsg("no");
		setProcessAs(SelectHelper.getDefaultValue(getUserContext(), "RealTimeAction"));
		return "HierarchyReplacement";
	}
	
	public String refresh() {
		if (validateAdd()) {
			setErrorMsg("yes");
			setOperation("ADD");
			setRefreshOperation("yes");
			setProcessAs(SelectHelper.getDefaultValue(getUserContext(), "RealTimeAction"));
			ServiceParam param = buildServiceParam();
			
			int flag = 0;
			if (getAgentId().equals("") || getAgentProfile().equals("")) {
				if (getAgentId().equals(""))
					FacesUtils.addErrorMessage("agentId",errorUtil.getMessage("no_prod_id"));
				if (getAgentProfile().equals(""))
					FacesUtils.addErrorMessage("agentProfile",errorUtil.getMessage("no_profile"));
			} else {
				if (getPolicyHierarchyRecordsPolicyHierarchySelectedObject() == null) {
					if (policyHierarchyRecords != null) {
						for (int i = 0; i < policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().size(); i++) {
							if (policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getAgentId().trim().equalsIgnoreCase(getAgentId())
									&& policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy()
											.get(i).getAgentProfile().trim().equalsIgnoreCase(getAgentProfile())) {
								FacesUtils.addErrorMessage("agentId",errorUtil.getMessage("duplicate_prod"));
								FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"HierarchyReplacement");
								return "HierarchyReplacement";
							}
						}
					}
				}
				try {
					InquiryRequest inquiryRequest;
					inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
					inquiryRequest.init(getUserContext());
					inquiryRequest.setCompanyCode(pol.getCompanyCode());
					inquiryRequest.setAgentId(this.getAgentId());
					inquiryRequest.setAgentProfile(this.getAgentProfile());
					inquiryRequest.setAddressRecordType(Long.valueOf("0"));
					
					CngTrnAgentOccurrence newAgent = (CngTrnAgentOccurrence)getBean("cngTrnAgentOccurrence");
					newAgent = (CngTrnAgentOccurrence)getPolicyHierarchyReplacementService().inquireChangeAgent(param, inquiryRequest);
					if (newAgent != null) {
						String agentName = "";
						agentName = fetchAgentName(this.getAgentId());
						PolicyHierarchyRecordsPolicyHierarchy obj = (PolicyHierarchyRecordsPolicyHierarchy)getBean("policyHierarchyRecordsPolicyHierarchy");
						String level = newAgent.getEditAgentLevel().toString();
						if (level.length() == 1) {
							level = "0"+level;
						}
						for (int i = 0; i < policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().size(); i++) {
							if (policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getAgentId().equalsIgnoreCase(getAgentId())
									&& policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getAgentProfile().equalsIgnoreCase(getAgentProfile())) {
								policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).setCommissionRateOr(Double.valueOf(this.getCommissionRateOr()));
								policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).setTableEntryOr(this.getTableEntryOr().toString());
								flag = 1;
							} else if (policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getHierarchyLevel().equalsIgnoreCase(level)) {
								FacesUtils.addErrorMessage(errorUtil.getMessage("duplicate_prod_in_same_lvl"));
								i=policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().size();
								flag = 1;
							}
						}
						if (flag == 0) {
							obj.setAgentId(getAgentId());
							obj.setCorporateName(agentName);
							obj.setAgentProfile(getAgentProfile());
							obj.setHierarchyEffectiveDate(getEffDate());
							
							if (newAgent.getEditAgentLevel().toString().length() == 1)
								obj.setHierarchyLevel("0"+newAgent.getEditAgentLevel().toString());
							else
								obj.setHierarchyLevel(newAgent.getEditAgentLevel().toString());
							
							obj.setContractTypeCode(newAgent.getEditContractType());
							
							if (!getCommissionRateOr().toString().equalsIgnoreCase(""))
								obj.setCommissionRateOr(Double.valueOf(getCommissionRateOr()));
							
							if (!getTableEntryOr().equalsIgnoreCase(""))
								obj.setTableEntryOr(getTableEntryOr().toString());
							
							policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().add(obj);
						}
					}
				} catch (BusinessException e) {
					e.printStackTrace();
					FacesUtils.addErrorMessages(e);
					return "HierarchyReplacement";
				} catch (Exception e) {
					e.printStackTrace();
					FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
				}
				setAgentProfile("");
				setAgentId("");
				setCommissionRateOr(Double.valueOf(0));
				setTableEntryOr("");
			}
		}
		if (!FacesUtils.hasErrorMessages())
			setErrorMsg("no");
		return "HierarchyReplacement";
	}
	
	private boolean validateAdd() {
		if (tableEntryOr != null && !tableEntryOr.isEmpty() && commissionRateOr != null && commissionRateOr > 0.0) {
			FacesUtils.addErrorMessage("tableEntryOr", errorUtil.getMessage("tableEntryOrcommissionRateOr"));
			return false;
		}
		return true;
	}
	
	/**
	 * Returns the JSF UI component for the ValidationWarningErrorRecordsErrorDataArea table.
	 * @return the JSF UI component for the ValidationWarningErrorRecordsErrorDataArea table.
	 */
	@Override
	public CustomHtmlDataTable getValidationWarningErrorRecordsErrorDataAreaTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("validationWarningErrorRecordsModalDialogForm:ValidationWarningErrorRecordsErrorDataArea"); 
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
			requestdprocess=null;	
		} else if (isValidationWarningErrorRecordsDialogVisible) {
			isValidationWarningErrorRecordsDialogVisible = false;
			setComponentsToRerender(":mainform:hiddenPanelGroup");
			
			if (validationErrorsProcessAction.equals(DISPLAY_ERRORS_AND_SUBMIT))
				validationErrorsProcessAction = CONTINUE_SUBMIT;
			else 
				validationErrorsProcessAction = null;
			
		} else if(isRealtimeValidationErrorsWarningMessageDialogVisible){
			isRealtimeValidationErrorsWarningMessageDialogVisible = false;
			setComponentsToRerender(":mainform:hiddenPanelGroup");
			if (validationErrorsSelectedAction.equals("CONT")){
				validationErrorsProcessAction = CONTINUE_SUBMIT;
			}else if(validationErrorsSelectedAction.equals("ECAN")){
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_CANCEL;
				isValidationWarningErrorRecordsDialogVisible = true;
			}else if(validationErrorsSelectedAction.equals("ECON")){
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_SUBMIT;
				isValidationWarningErrorRecordsDialogVisible = true;
			}
		}else if(isRealtimeValidationWarningMessageDialogVisible){
			isRealtimeValidationWarningMessageDialogVisible = false;
			setComponentsToRerender(":mainform:hiddenPanelGroup");
			if (validationErrorsSelectedAction.equals("CONT")){
				validationErrorsProcessAction = CONTINUE_SUBMIT;
			}else if(validationErrorsSelectedAction.equals("ECAN")){
				validationErrorsProcessAction = DISPLAY_ERRORS_AND_CANCEL;
				isValidationWarningErrorRecordsDialogVisible = true;
			}else if(validationErrorsSelectedAction.equals("ECON")){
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
		} else if(isRealtimeValidationErrorsWarningMessageDialogVisible){
			isRealtimeValidationErrorsWarningMessageDialogVisible=false;
		} else if(isRealtimeValidationWarningMessageDialogVisible){
			isRealtimeValidationWarningMessageDialogVisible = false;
		} 
		requestdprocess=null;
		return "success";
	}
	
	public String processSubmit() throws BusinessObjectException {
		setErrorMsg("no");
		ServiceParam param = buildServiceParam();
		String result = null;
		String eventId = null;
		if(requestdprocess == null){
			requestdprocess = getProcessAs();
		}
		try {
			if (getRequestedFrom().equalsIgnoreCase("History")) {
				if (getReverseEvent()) {
					agentHierarchyChangeTrx.setActionInd("A");
					agentHierarchyChangeTrx.setReversalCode("R");
					//getPolicyHierarchyReplacementService().update(param,agentHierarchyChangeTrx );
					if(requestdprocess.equalsIgnoreCase("1")){
						eventId = "REALT";
						System.out.println("REALT");
						/*validationWarningErrorRecords = (ValidationWarningErrorRecords) */
						getPolicyHierarchyReplacementService().dynamicAdd(param, eventId, agentHierarchyChangeTrx);
					}else if(requestdprocess.equalsIgnoreCase("2")){
						eventId = "E0190";
						/*System.out.println("normal");
						validationWarningErrorRecords = (ValidationWarningErrorRecords)*/
						getPolicyHierarchyReplacementService().dynamicAdd(param, eventId, agentHierarchyChangeTrx);
					}else if(requestdprocess.equalsIgnoreCase("3")){
						System.out.println("what If condition not determined");
					}
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("Reversal_Processed"));
				}
				else
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("Reversal_Not_Processed"));
				
				return "POLHISTORY";
			} else {
				
				if (validationErrorsProcessAction == null || validationErrorsProcessAction.equals("")) {
					result = validate();
					preSubmitHook();
				}
				
				if ((result != null && result.equalsIgnoreCase("success")) || (validationErrorsProcessAction != null
						&& validationErrorsProcessAction.equalsIgnoreCase(CONTINUE_SUBMIT))) {
					
					if (validationErrorsProcessAction != null && validationErrorsProcessAction.equalsIgnoreCase(CONTINUE_SUBMIT)) {
						agentHierarchyChangeTrx.setProcessInd("Y");
					} else if (result != null && result.equalsIgnoreCase("success")) {
						agentHierarchyChangeTrx.setProcessInd("N");
					}
					
					try {
						if (operation.equalsIgnoreCase("ADD")) {
								//validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyHierarchyReplacementService().add(param, agentHierarchyChangeTrx);
							if(requestdprocess.equalsIgnoreCase("1")){
								eventId = "REALT";
								System.out.println("REALT");
								validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyHierarchyReplacementService().dynamicAdd(param, eventId, agentHierarchyChangeTrx);
							}else if(requestdprocess.equalsIgnoreCase("2")){
								eventId = "E0190";
								System.out.println("normal");
								validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyHierarchyReplacementService().dynamicAdd(param, eventId, agentHierarchyChangeTrx);
							}else if(requestdprocess.equalsIgnoreCase("3"))
								System.out.println("what If condition not determined");
							
						} else{
							//validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyHierarchyReplacementService().update(param, agentHierarchyChangeTrx);
							if(requestdprocess.equalsIgnoreCase("1")){
								eventId = "REALT";
								System.out.println("REALT");
								validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyHierarchyReplacementService().dynamicUpdate(param, eventId, agentHierarchyChangeTrx);
							}else if(requestdprocess.equalsIgnoreCase("2")){
								eventId = "E0190";
								System.out.println("normal");
								validationWarningErrorRecords = (ValidationWarningErrorRecords) getPolicyHierarchyReplacementService().dynamicUpdate(param, eventId, agentHierarchyChangeTrx);
							}else if(requestdprocess.equalsIgnoreCase("3"))
								System.out.println("what If condition not determined");
						}	
						if (validationWarningErrorRecords == null
								|| validationWarningErrorRecords.getValidationWarningErrorRecordsErrorDataArea() == null
								|| validationWarningErrorRecords.getValidationWarningErrorRecordsErrorDataArea().size() == 0) {
							
							setAgentId("");
							setAgentProfile("");
							setCommissionRateOr(0.0);
							setTableEntryOr("");
							setSuccessful(true);
							setFieldChangeInd(false);
							setProcessAs(SelectHelper.getDefaultValue(getUserContext(), "RealTimeAction"));
							validationErrorsProcessAction = null;
							FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
							
							if (getRequestedFrom().equalsIgnoreCase("DataCollect")) {
								if (getPendingEventTrxObject() != null) {
									FacesUtils.addInfoMessage(errorUtil.getMessage("approv_remov"));
								}
								return "HierarchyReplacement";
							}
							
						} else if (validationWarningErrorRecords != null
								&& validationWarningErrorRecords.getValidationWarningErrorRecordsErrorDataArea() != null
								&& validationWarningErrorRecords.getValidationWarningErrorRecordsErrorDataArea().size() > 0) {
							
							getValidationWarningErrorRecordsErrorDataAreaTableComponent().setFirst(0);
							if(getProcessAs().equalsIgnoreCase("1")){
									if(validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("W")){
										validationErrorsSelectedAction = "CONT"; // Set Default Action
										isRealtimeValidationWarningMessageDialogVisible = true;
									}else if(validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("E")){
										validationErrorsSelectedAction = "CONT"; // Set Default Action 
										isRealtimeValidationErrorsWarningMessageDialogVisible=true; //isValidationErrorsWarningMessageDialogVisible
									}else if(validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("C")){
									validationErrorsSelectedAction = "CONT"; // Set Default Action
									isRealtimeValidationErrorsWarningMessageDialogVisible=true;
								}else if(validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("E")){
									validationErrorsSelectedAction = "CONT"; // Set Default Action
									isRealtimeValidationErrorsWarningMessageDialogVisible=true;
								}
							}else{
									if (validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("W")) {
										validationErrorsSelectedAction = "CONT"; // Set Default Action
										isValidationErrorsWarningMessageDialogVisible = true;
									} else if (validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("E")) {
										isValidationErrorsMessageDialogVisible = true;
									} else if (!getProcessAs().equalsIgnoreCase("1") && validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("E")){
										isValidationErrorsMessageDialogVisible = true;
									}else if(validationWarningErrorRecords.getErrorWarningProcessInd().equalsIgnoreCase("C")){
									validationErrorsSelectedAction = "CONT"; // Set Default Action
									//isValidationWarningErrorRecordsDialogVisible = true;
									isRealtimeValidationErrorsWarningMessageDialogVisible=true;
								}
							}	
								
					  } 
					} catch (BusinessException e) {
						e.printStackTrace();
						FacesUtils.addErrorMessages(e);
					} catch (Exception e) {
						e.printStackTrace();
						FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
					}
				}
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			saveMessages();
		}
		setFieldChangeInd(false);
		//setEffDate(null);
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
		return "HierarchyReplacement";
	}
	
	public String processDelete() {
		// delegate to business service for add processing
		try {
			ServiceParam param = buildServiceParam();
			setAfterDeleteInd(false);
			if (getPendingEventTrxObject() != null)
				agentHierarchyChangeTrx = (AgentHierarchyChangeTrx) getPendingEventTrxObject();
			else if (getErrorEventTrxObject() != null) {
				agentHierarchyChangeTrx = (AgentHierarchyChangeTrx) getErrorEventTrxObject();
				agentHierarchyChangeTrx.setRecordType("R");
			}
			agentHierarchyChangeTrx.setActionInd("D");
			getPolicyHierarchyReplacementService().update(param, agentHierarchyChangeTrx);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			setProcessAs(SelectHelper.getDefaultValue(getUserContext(), "RealTimeAction"));
			if(agentHierarchyChangeTrx.getActionInd().equalsIgnoreCase("D"))
				setAfterDeleteInd(true);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("deletion_pending"));
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			setProcessAs(SelectHelper.getDefaultValue(getUserContext(), "RealTimeAction"));
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
		}
		setInitialized(false);
		return "HierarchyReplacement";
	}
	
	public String processCancel() {
		try {
			setAgentId("");
			setAgentProfile("");
			setTableEntryOr("");
			setCommissionRateOr(new Double(0.0));
			setOperation("INQUIRY");
			setPolicyHierarchyRecordsPolicyHierarchySelectedRows("");
			fetchRecords();
		} catch (BusinessException e) {
			e.printStackTrace();
		}
		return "HierarchyReplacement";
	}
	
	public void displayOrigProducersOnChange(ValueChangeEvent event)
			throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		fetchProducerHierarchyRecords();
		if (event.getNewValue().equals("")) {
			setPolicyHierarchyRecordsPolicyHierarchySelectedRows(String.valueOf(event.getOldValue()));
		}
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "HierarchyReplacement");
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	private void preSubmitHook() {
		try {
			agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().getAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence().removeAll(agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().getAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence());
			if (getRequestedFrom().equalsIgnoreCase("DataCollect")) {
				agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().getAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence().removeAll(agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().getAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence());
				agentHierarchyChangeTrx.setActionInd("R");
				if (getErrorEventTrxObject() != null) {
					agentHierarchyChangeTrx.setRecordType("R");
				}
			}
			agentHierarchyChangeTrx.setEffectiveDate(this.getEffDate());
			agentHierarchyChangeTrx.setProcessDate(processDate);
			long counter = policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().size();
			
			for(int i=0;i<policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().size();i++) {
				AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence trxChangeInfo = (AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence)getBean("agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence");
			
				trxChangeInfo.setCngTrnAgentId(DAOUtils.getJustifiedString(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getAgentId(),10));
				trxChangeInfo.setCngTrnAgentProfile(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getAgentProfile());
				trxChangeInfo.setCngTrnAgentRoleCode(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getLevel1AgentRoleCode());
				trxChangeInfo.setCngTrnCommRateOvride(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getCommissionRateOr());
				trxChangeInfo.setCngTrnContractType(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getContractTypeCode());
				trxChangeInfo.setCngTrnHierarchyLevel(Long.valueOf(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getHierarchyLevel()));
				trxChangeInfo.setCngTrnLicenseStatus("A");
				trxChangeInfo.setCngTrnOverrideIndicator(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getOverrideIndicator());
				trxChangeInfo.setCngTrnTableEntryOverride(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getTableEntryOr());
				trxChangeInfo.setCngTrnSkipCalculationsInd(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getSkipCalculationsInd());
				agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().getAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence().add(trxChangeInfo);
			}
			
			if (!getRequestedFrom().equalsIgnoreCase("DataCollect")) {			
				agentHierarchyChangeTrx.setTrxCode("CHR");
				agentHierarchyChangeTrx.setReversalCode("");
				agentHierarchyChangeTrx.setActionInd("A");
				agentHierarchyChangeTrx.setCompanyCode(pol.getCompanyCode());
				agentHierarchyChangeTrx.setPolicyNumber(DAOUtils.getJustifiedString(pol.getPolicyNumber().trim(), 15));
				agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().setPolicyNumber(DAOUtils.getJustifiedString(pol.getPolicyNumber().trim(), 15));
				if(getProducerGp() != null && !getProducerGp().equals(""))
					agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().setProducerGroupCode(getProducerGp());
				else
					agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().setProducerGroupCode("01");
				
				agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().setLevel1AgentRoleCode(getRole());
				agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().setLevel1AgentId(DAOUtils.getJustifiedString(policyProducerBackingBean.getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentId().trim(), 10));
				agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().setRecoupmentOccurredInd("");
				agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().setCompanyCode(pol.getCompanyCode());
				agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().setLevel1AgentProfile(policyProducerBackingBean.getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentProfile());
				agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().setPplusCngTranOccCtr(counter);
			}
			
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
		}
	}
	
	private String validate() {
		if(getCommissionRateOr() != null && getCommissionRateOr() >= 100){
			FacesUtils.addErrorMessage("CommissionRateOr", errorUtil.getMessage("Commission_Rate_Or"));
			return "failure";
		}
		if (getEffDate() == null) {
			FacesUtils.addErrorMessage("EffDate", errorUtil.getMessage("no_eff_dte"));
			return "failure";
		}
		if (effDate.compareTo(pol.getPolicyEffectiveDate()) < 0 ) {
			FacesUtils.addErrorMessage("EffDate", errorUtil.getMessage("CHR_A149"));
			return "failure";
		}
		if (getProcessDate() != null && processDate.compareTo(pol.getPolicyEffectiveDate()) < 0 ) {
			FacesUtils.addErrorMessage("ProcessDate", errorUtil.getMessage("pro_dte"));
			return "failure";
		}
		if (operation.equals("ADD") && !validateAdd())
			return "failure";
		return "success";
	}
	
	@Override
	public String generateExcelFileToExportValidationWarningErrorRecordsErrorDataAreaData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("ValidationWarningError");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "CHR_WarningError Data.xlsx");
			workbook.write(os);
			os.flush();
			os.close();
			FacesContext.getCurrentInstance().responseComplete();
		} catch (IOException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "success";
	}

	/**
	 * Add columns in the excel sheet.
	 * 
	 * @param sheet
	 * @param rowNum
	 *            row number in which columns need to be added.
	 */
	private void addColumnsInExcelSheet(Sheet sheet, int rowNum) {
		List<String> columnNames = new ArrayList<String>();
		columnNames.add("Producer Group");
		columnNames.add("Level 1 Role");
		columnNames.add("Level 1 Producer");
		columnNames.add("Level 1 Profile");
		columnNames.add("Producer ID");
		columnNames.add("Profile");
		columnNames.add("Level");
		columnNames.add("Error Code");
		columnNames.add("Error Message");
		columnNames.add("State");
		columnNames.add("Validation Date");
		columnNames.add("Lic LOA");
		columnNames.add("Appt LOA");
		columnNames.add("County Code");
		columnNames.add("Finra Series Code");
		columnNames.add("Product Training");
		columnNames.add("Company Code");
		columnNames.add("Policy Number");

		Cell cell = null;
		Row row = sheet.createRow(rowNum++);
		for (int i = 0; i < columnNames.size(); i++) {
			cell = row.createCell(i);
			cell.setCellValue(columnNames.get(i));
		}
	}

	/**
	 * Add rows in the excel sheet.
	 * 
	 * @param sheet
	 * @param rowNum
	 *            Starting index of row from which all rows need to be added.
	 */
	private void addRowsInExcelSheet(Sheet sheet, int rowNum) {

		List<ValidationWarningErrorRecordsErrorDataArea> validationWarnningErrorList = validationWarningErrorRecords
				.getValidationWarningErrorRecordsErrorDataArea();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < validationWarnningErrorList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getProducerGroup());
			
			cell = row.createCell(colNum++);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "RoleCode",
					validationWarnningErrorList.get(i).getLevel1AgentRoleCd()));

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getLevel1AgentId());

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getLevel1AgentProfile());

			cell = row.createCell(colNum++);
			cell.setCellValue(
					((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i)).getAgentId());

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getAgentProfile());

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getHierarchyLevel());

			cell = row.createCell(colNum++);
			cell.setCellValue(
					((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i)).getErrorCode());

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getErrorDescription());

			cell = row.createCell(colNum++);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "LicenseStateCode",
					validationWarnningErrorList.get(i).getStateCode()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellValue(DateHelper.toFormattedString(validationWarnningErrorList.get(i).getValidationDate()));

			cell = row.createCell(colNum++);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "LobCode", validationWarnningErrorList.get(i).getLicenseLoa())
					.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "LobCode", validationWarnningErrorList.get(i).getApptLoa())
					.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "IssueCounty",
					validationWarnningErrorList.get(i).getCountyCode()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getFinraSeriesCode());

			cell = row.createCell(colNum++);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "ProductTraining",
					validationWarnningErrorList.get(i).getProductTraining()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellValue(
					((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i)).getCompanyCode());

			cell = row.createCell(colNum++);
			cell.setCellValue(((ValidationWarningErrorRecordsErrorDataArea) validationWarnningErrorList.get(i))
					.getPolicyNumber());
		}
	}
}
