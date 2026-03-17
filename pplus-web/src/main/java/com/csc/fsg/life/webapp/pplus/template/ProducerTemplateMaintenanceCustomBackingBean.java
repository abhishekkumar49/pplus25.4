package com.csc.fsg.life.webapp.pplus.template;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.PhaseId;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.AgencyImpl;
import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;
import com.csc.fsg.life.pplus.arch.bo.CascadingErrorRecord;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateMaintenanceService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplatePayInformation;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplateUpdate;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplateUpdateAgentData;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplateUpdatePayInformation;
import com.csc.fsg.life.pplus.producer.copyobject.AgentTemplateCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.AgentTemplatePayInformationCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.AgentTemplateUpdateCopyObject;
import com.csc.fsg.life.pplus.template.bo.TemplateErrorRecords;
import com.csc.fsg.life.pplus.template.bo.TemplateErrorRecordsErrorDataArea;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;


/* Modifications: ENH1260, ENH1243, T0202, ENH1290, T0241,ENH1454,ENH1446  , ENH1447, ENH1445, ENH1537*/




/**
 * Basic backing bean for the ProducerTemplateMaintenance event.
 */
public class ProducerTemplateMaintenanceCustomBackingBean 
    extends ProducerTemplateMaintenanceBackingBean 
    
{
	
	InquiryRequest inquiryRequest;
	
	private AgentTemplate agentTemplateOld;
	private AgentTemplateUpdate agentTemplateUpdateObj;
	private static final String CONTINUE_SUBMIT = "CS";
	private static final String VIEW_FILTER_PAGE = "FP";
	private static final String SHOW_PARENT_PAGE = "SPP";
	private TemplateErrorRecords templateErrorRecords;
	Long totalNoOfRecords;
	
	private FacesErrorUtil errorUtil = null;
	
	
	/**
	 * Default constructor.
	 */
	public ProducerTemplateMaintenanceCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.template.ProducerTemplateMaintenanceCustom");
	}
	
	public void init() throws BusinessException {
		
		if (isInitialized())
			return;
		if (operation == null || operation.trim().equals("") || operation.equalsIgnoreCase("Inquiry")) {
			super.init();
			PPlusUserContext pplusContext = (PPlusUserContext) getUserContext() ;
			fetchTemplate(pplusContext.getCurrentAgentTemplate().getAgentId() , pplusContext.getCompanyCode());
			setOperation("Inquiry");
			cacheAgentTemplateData();
			setInitialized(true);
			templateErrorRecords = (TemplateErrorRecords)getBean("templateErrorRecords");
			templateErrorRecords.init(getUserContext());
		}
	}
	
	private boolean fetchTemplate(String templateId , String companyCode) throws BusinessObjectException {
		
		try{
			ServiceParam param = buildServiceParam();
			
			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(templateId.trim(),10));
			
			agentTemplate = (AgentTemplate)getProducerTemplateMaintenanceService().inquireTemplate(param, inquiryRequest);
			
			if(agentTemplate != null)
				initializePageElements();
		}
		catch (BusinessException e)
		{
			String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
			if(errorCode == null || !errorCode.equalsIgnoreCase("D211"))
				FacesUtils.addErrorMessages(e);
			else if(errorCode.equalsIgnoreCase("D211"))
				FacesUtils.addErrorMessage("agentId",errorUtil.getMessage("non_existing_temp_id"));
			return false;
		}
		catch (Exception e)
		{
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return false;
		}
		finally{
			if (agentTemplate == null) {				
				agentTemplate = (AgentTemplate)getBean("agentTemplate");				
			}
		}
		return true ;
	}
	
	private void initializePageElements()
	{
		if(agentTemplate.getNetCommissionInd().equalsIgnoreCase("Y"))
			setNetCommissionInd(true);
		else
			setNetCommissionInd(false);
		
		if(agentTemplate.getEmployeeInd().equalsIgnoreCase("Y"))
			setEmployeeInd(true);
		else
			setEmployeeInd(false);
		
		if (agentTemplate.getPodExclusion().equalsIgnoreCase("Y"))
			setPodExclusion(true);
		else
			setPodExclusion(false);
		
		AgentTemplatePayInformation agentTemplatePayInformation = agentTemplate.getAgentTemplatePayInformation().get(0);
		setPaymentMethod(agentTemplatePayInformation.getPaymentMethod());
		setStatementMethod(agentTemplatePayInformation.getStatementMethod());
		setFrequencyCode(agentTemplatePayInformation.getFrequencyCode());
	}
	
	private void cacheAgentTemplateData() throws BusinessException {
		agentTemplateOld = new AgentTemplateCopyObject();
		agentTemplateOld.setAgentType(agentTemplate.getAgentType());
		agentTemplateOld.setAgencyNumber(agentTemplate.getAgencyNumber());
		agentTemplateOld.setRegionCode(agentTemplate.getRegionCode());
		agentTemplateOld.setMaximumAdvanceBalance(agentTemplate.getMaximumAdvanceBalance());
		agentTemplateOld.setAdvanceInterestRateCode(agentTemplate.getAdvanceInterestRateCode());
		agentTemplateOld.setNetCommissionInd(agentTemplate.getNetCommissionInd());
		agentTemplateOld.setNetCommEligibilityDate(agentTemplate.getNetCommEligibilityDate());
		agentTemplateOld.setProtectedCommissionLimit(agentTemplate.getProtectedCommissionLimit());
		agentTemplateOld.setMinCheckOverride(agentTemplate.getMinCheckOverride());
		agentTemplateOld.setMinCheckOverrideInd(agentTemplate.getMinCheckOverrideInd());
		agentTemplateOld.setMinEftOverride(agentTemplate.getMinEftOverride());
		agentTemplateOld.setMinEftOverrideInd(agentTemplate.getMinEftOverrideInd());
		agentTemplateOld.setHoldCode(agentTemplate.getHoldCode());
		agentTemplateOld.setEmployeeInd(agentTemplate.getEmployeeInd());
		agentTemplateOld.setUserArea2(agentTemplate.getUserArea2());
		agentTemplateOld.setStatementInd(agentTemplate.getStatementInd());
		agentTemplateOld.setOriginalCompCode(agentTemplate.getOriginalCompCode());
		agentTemplateOld.setMaxPolAdvAmt(agentTemplate.getMaxPolAdvAmt());
		agentTemplateOld.setDoNotMail(agentTemplate.getDoNotMail());
		
		AgentTemplatePayInformation agentTemplatePayInformation = new AgentTemplatePayInformationCopyObject();
		agentTemplatePayInformation.setPaymentMethod(paymentMethod);
		agentTemplatePayInformation.setStatementMethod(statementMethod);
		agentTemplatePayInformation.setFrequencyCode(frequencyCode);
		agentTemplateOld.getAgentTemplatePayInformation().add(agentTemplatePayInformation);
		
	}
	
	public String processSubmit()
	{
		ServiceParam param = buildServiceParam();
		
		if (currentPage != null && currentPage.equalsIgnoreCase("ProducerFilter")) {
			try {
				buildSelectedProducerList();
				agentTemplateUpdateObj.setCascadeInd("S");
				return updateProducerTemplateData(buildServiceParam());
			} catch (BusinessObjectException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
				saveMessages();
				return "failure";
			}
		} else if (operation != null && operation.equalsIgnoreCase(CONTINUE_SUBMIT)) {
			operation = null;
			return updateProducerTemplateData(buildServiceParam());
		} else if (operation != null && operation.equals(VIEW_FILTER_PAGE)) {
			operation = null;
			currentPage = "ProducerFilter";
			return  "ProducerFilter";
		} else if(operation != null && operation.equals(SHOW_PARENT_PAGE)){
			operation = null;
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("ProducerTemplateMaintenanceBackingBean");
			return "TEMPLATE_MAINT_PRODUCER";
		}
		
		setOperation("UPDATE");
		if(validate().equalsIgnoreCase("pass")) {
			try {
				if (agentTemplateUpdateObj == null) {
					agentTemplateUpdateObj = (AgentTemplateUpdateCopyObject)getBean("agentTemplateUpdate");
					agentTemplateUpdateObj.init(getUserContext());
				}
				
				preSubmitHook();
				
				if (isCascadingAllowed()) {
					this.isCascadingDialogVisible = true;
					return "";
				} else
					return updateProducerTemplateData(param);
				
			} catch (BusinessException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
				saveMessages();
				return "failure";
			}
			
		}
		return "failure" ;	
	}
	
	private void buildSelectedProducerList() throws BusinessObjectException {
		agentTemplateUpdateObj.getAgentTemplateUpdateAgentData().clear();
		for (int i = 0; i < aprAprPfContractAcrAddrModel.size(); i++) {
			AprAprPfContractAcrAddrModel model = (AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModel.get(i);
			if (model.isProducerSelected()) {
				AgentTemplateUpdateAgentData selectedAgent = agentTemplateUpdateObj.createAgentTemplateUpdateAgentData();
				selectedAgent.setSelcAgentId(DAOUtils.getJustifiedString(model.getProducerId().trim(), 10).toUpperCase());
				agentTemplateUpdateObj.getAgentTemplateUpdateAgentData().add(selectedAgent);
			}
		}
	}
	
	private String updateProducerTemplateData(ServiceParam param) {
		try {
			if (getCascadingAction().equalsIgnoreCase("DONOT")) {
				getProducerTemplateMaintenanceService().updateTemplateForDonot(param, agentTemplateUpdateObj);
				// transaction processed successfully
				setFieldChangeInd(false);
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("ProducerTemplateMaintenanceBackingBean");
			} else if (getCascadingAction().equalsIgnoreCase("VIEW")
					|| getCascadingAction().equalsIgnoreCase("WITHOUTVIEW")) {
				templateErrorRecords = (TemplateErrorRecords) getProducerTemplateMaintenanceService()
						.updateTemplate(param, agentTemplateUpdateObj);
			}
			
			if (templateErrorRecords != null) {
				this.isCascadingUpdateReportDialogVisible = true;
				cascadingErrorRecord.clear();
				setCurrentPage("");
				totalNoOfRecords = templateErrorRecords.getTotalCount() - templateErrorRecords.getTotalErrCount();
				setSuccessfulRecords(totalNoOfRecords);
				setSuccessfulRecordMessage(getSuccessfulRecords() + " " + "record(s) updated successfully");
				setTotalErrCount(templateErrorRecords.getTotalErrCount());
				setErrorRecordMessage(getTotalErrCount() + " " + "record(s) in error");
				if (getTotalErrCount() >= 01 && templateErrorRecords.getTemplateErrorRecordsErrorDataArea() != null) {
					for (int i = 0; i < templateErrorRecords.getTemplateErrorRecordsErrorDataArea().size(); i++) {
						CascadingErrorRecord errorRecord = (CascadingErrorRecord)getBean("cascadingErrorRecord");
						TemplateErrorRecordsErrorDataArea templateDataRecord = templateErrorRecords
								.getTemplateErrorRecordsErrorDataArea().get(i);
						errorRecord.setErrorMessage(templateDataRecord.getCompanyCode() + "-" + " "
								+ templateDataRecord.getAgentId() + " " + templateDataRecord.getErrorCode() + " "
								+ templateDataRecord.getErrorDescription());
						cascadingErrorRecord.add(errorRecord);
					}
				}
			} 
		} catch (ServiceManagerException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		}
		return "TEMPLATE_MAINT_PRODUCER";
	}
	
	public String processDelete()
	{
		ServiceParam param = buildServiceParam();
		
		try {
			PPlusUserContext pplusContext = (PPlusUserContext) getUserContext() ;
			agentTemplate = pplusContext.getCurrentAgentTemplate();
			
			getProducerTemplateMaintenanceService().deleteTemplate(param, agentTemplate);
			
			// transaction processed successfully
			FacesUtils.addInfoMessage(agentTemplate.getAgentId() + baseErrorUtil.getMessage("template_delete_successful"));
			
		} catch (ServiceManagerException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return "failure" ;
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure" ;
		}
		//FacesUtils.resetManagedBean("ProducerTemplateMaintenanceBackingBean");
		return "DETAILED_SEARCH" ;
		
	}
	
	public String processCancel() {
		if (currentPage != null && currentPage.equalsIgnoreCase("ProducerFilter")) {
			searchType = "B";
			resetSearchCriteria();
			aprAprPfContractAcrAddrModel.clear();
			resetCounts();
			return "ProducerFilter";
		} else {
			FacesUtils.resetManagedBean("ProducerTemplateMaintenanceBackingBean");
			return "TEMPLATE_MAINT_PRODUCER";
		}
	}
	
	private void preSubmitHook() throws BusinessObjectException
	{
		if(getNetCommissionInd())
			agentTemplate.setNetCommissionInd("Y");
		else
			agentTemplate.setNetCommissionInd("N");
		
		if(getEmployeeInd())
			agentTemplate.setEmployeeInd("Y");
		else
			agentTemplate.setEmployeeInd("N");
		
		if(getPodExclusion())
			agentTemplate.setPodExclusion("Y");
		else
			agentTemplate.setPodExclusion("N");
		
		
		
		agentTemplate.setAgencyNumber(DAOUtils.getJustifiedString(agentTemplate.getAgencyNumber(), 6));
		buildUpdateObjectBeforeSubmit();
		
	}
	
	private boolean isCascadingAllowed() throws BusinessObjectException {
		boolean cascadingAllowed = false;
	
		if (!agentTemplateOld.getDoNotMail().equalsIgnoreCase(agentTemplate.getDoNotMail())) {
			agentTemplateUpdateObj.setDoNotMail("Y");
			cascadingAllowed = true;
		} else {
			agentTemplateUpdateObj.setDoNotMail("N");
		}
		
		if (!agentTemplateOld.getAgentType().equalsIgnoreCase(agentTemplate.getAgentType())) {
			agentTemplateUpdateObj.setAgentTypeInd("Y");
			cascadingAllowed = true;
		} else {
			agentTemplateUpdateObj.setAgentTypeInd("N");
		}
		
		if (!agentTemplateOld.getAgencyNumber().equalsIgnoreCase(agentTemplate.getAgencyNumber())) {
			agentTemplateUpdateObj.setAgencyNumberInd("Y");
			cascadingAllowed = true;
		} else {
			agentTemplateUpdateObj.setAgencyNumberInd("N");
		}
		
		if (!agentTemplateOld.getRegionCode().equalsIgnoreCase(agentTemplate.getRegionCode())) {
			agentTemplateUpdateObj.setRegionCodeInd("Y");
			cascadingAllowed = true;
		} else {
			agentTemplateUpdateObj.setRegionCodeInd("N");
		}
		
		if (!agentTemplateOld.getMaximumAdvanceBalance().equals(agentTemplate.getMaximumAdvanceBalance())) {
			agentTemplateUpdateObj.setMaximumAdvanceBalanceInd("Y");
			cascadingAllowed = true;
		} else {
			agentTemplateUpdateObj.setMaximumAdvanceBalanceInd("N");
		}
		
		if (!agentTemplateOld.getMaxPolAdvAmt().equals(agentTemplate.getMaxPolAdvAmt())) {
			agentTemplateUpdateObj.setMaxPolAdvAmtInd("Y");
			cascadingAllowed = true;
		} else {
			agentTemplateUpdateObj.setMaxPolAdvAmtInd("N");
		}
		
		if (!agentTemplateOld.getAdvanceInterestRateCode().equalsIgnoreCase(agentTemplate.getAdvanceInterestRateCode())) {
			agentTemplateUpdateObj.setAdvanceInterestRateCodeInd("Y");
			cascadingAllowed = true;
		} else {
			agentTemplateUpdateObj.setAdvanceInterestRateCodeInd("N");
		}
		if(agentTemplate.getNetCommEligibilityDate() != null || agentTemplateOld.getNetCommEligibilityDate() != null){
			if ((!agentTemplateOld.getNetCommissionInd().equalsIgnoreCase(agentTemplate.getNetCommissionInd()))
					|| (!agentTemplateOld.getNetCommEligibilityDate().equals(agentTemplate.getNetCommEligibilityDate()))) {
				agentTemplateUpdateObj.setNetCommiInd("Y");
				cascadingAllowed = true;
			} else {
				agentTemplateUpdateObj.setNetCommiInd("N");
			}
		}else{
			agentTemplateUpdateObj.setNetCommiInd("N");
		}
		if (agentTemplateOld.getNetCommEligibilityDate() == null && agentTemplate.getNetCommEligibilityDate() != null) {
			agentTemplateUpdateObj.setNetCommEligidateInd("Y");
			cascadingAllowed = true;
		} else if (agentTemplateOld.getNetCommEligibilityDate() != null && !agentTemplateOld.getNetCommEligibilityDate().equals(agentTemplate.getNetCommEligibilityDate())) {
			agentTemplateUpdateObj.setNetCommEligidateInd("Y");
			cascadingAllowed = true;
		} else {
			agentTemplateUpdateObj.setNetCommEligidateInd("N");
		}
		
		if (!agentTemplateOld.getProtectedCommissionLimit().equals(agentTemplate.getProtectedCommissionLimit())) {
			agentTemplateUpdateObj.setProtCommLimitInd("Y");
			cascadingAllowed = true;
		} else {
			agentTemplateUpdateObj.setProtCommLimitInd("N");
		}
		
		if (!agentTemplateOld.getMinCheckOverride().equals(agentTemplate.getMinCheckOverride())) {
			agentTemplateUpdateObj.setMinCheckOverInd("Y");
			cascadingAllowed = true;
		} else {
			agentTemplateUpdateObj.setMinCheckOverInd("N");
		}
		
		if (!agentTemplateOld.getMinEftOverride().equals(agentTemplate.getMinEftOverride())) {
			agentTemplateUpdateObj.setMinEftOverInd("Y");
			cascadingAllowed = true;
		} else {
			agentTemplateUpdateObj.setMinEftOverInd("N");
		}
		
		if (!agentTemplateOld.getMinCheckOverrideInd().equalsIgnoreCase(agentTemplate.getMinCheckOverrideInd())) {
			agentTemplateUpdateObj.setMinCheckOverrInd("Y");
			cascadingAllowed = true;
		} else {
			agentTemplateUpdateObj.setMinCheckOverrInd("N");
		}
	
		if (!agentTemplateOld.getMinEftOverrideInd().equalsIgnoreCase(agentTemplate.getMinEftOverrideInd())) {
			agentTemplateUpdateObj.setMinEftOverrInd("Y");
			cascadingAllowed = true;
		} else {
			agentTemplateUpdateObj.setMinEftOverrInd("N");
		}
			
		if (!agentTemplateOld.getHoldCode().equalsIgnoreCase(agentTemplate.getHoldCode())) {
			agentTemplateUpdateObj.setHoldCodInd("Y");
			cascadingAllowed = true;
		} else {
			agentTemplateUpdateObj.setHoldCodInd("N");
		}
		
		if (!agentTemplateOld.getEmployeeInd().equalsIgnoreCase(agentTemplate.getEmployeeInd())) {
			agentTemplateUpdateObj.setEmployeInd("Y");
			cascadingAllowed = true;
		} else {
			agentTemplateUpdateObj.setEmployeInd("N");
		}
		
		if (!agentTemplateOld.getUserArea2().equalsIgnoreCase(agentTemplate.getUserArea2())) {
			agentTemplateUpdateObj.setUserArea2Ind("Y");
			cascadingAllowed = true;
		} else {
			agentTemplateUpdateObj.setUserArea2Ind("N");
		}

		if (!agentTemplateOld.getStatementInd().equalsIgnoreCase(agentTemplate.getStatementInd())) {
			agentTemplateUpdateObj.setStatemntInd("Y");
			cascadingAllowed = true;
		} else {
			agentTemplateUpdateObj.setStatemntInd("N");
		}
		
		if (!agentTemplateOld.getOriginalCompCode().equalsIgnoreCase(agentTemplate.getOriginalCompCode())) {
			agentTemplateUpdateObj.setOriginalCompCodeInd("Y");
			cascadingAllowed = true;
		} else {
			agentTemplateUpdateObj.setOriginalCompCodeInd("N");
		}
		
		if (!agentTemplateOld.getAgentTemplatePayInformation().get(0).getStatementMethod()
				.equalsIgnoreCase(getStatementMethod())) {
			agentTemplateUpdateObj.setStatementMethodInd("Y");
			cascadingAllowed = true;
		} else {
			agentTemplateUpdateObj.setStatementMethodInd("N");
		}
		
		if (!agentTemplateOld.getAgentTemplatePayInformation().get(0).getFrequencyCode()
				.equalsIgnoreCase(getFrequencyCode())) {
			agentTemplateUpdateObj.setFrequencyCodeInd("Y");
			cascadingAllowed = true;
		} else {
			agentTemplateUpdateObj.setFrequencyCodeInd("N");
		}
		if(agentTemplateUpdateObj.getMinCheckOverride() >  Double.parseDouble("0")){
			agentTemplateUpdateObj.setMinCheckOverrInd("Y");
			agentTemplateUpdateObj.setMinCheckOverrideInd("Y");
		}else{
			agentTemplateUpdateObj.setMinCheckOverrInd("N");
			agentTemplateUpdateObj.setMinCheckOverrideInd("N");
		}
		if(agentTemplateUpdateObj.getMinEftOverride() >  Double.parseDouble("0")){
			agentTemplateUpdateObj.setMinEftOverrInd("Y");
			agentTemplateUpdateObj.setMinEftOverrideInd("Y");
		}else{
			agentTemplateUpdateObj.setMinEftOverrInd("N");
		    agentTemplateUpdateObj.setMinEftOverrideInd("N");
		}
		return cascadingAllowed;
	}
	
	private String validate()
	{
		String result = "pass" ;
		if(agentTemplate.getEffectiveDate() == null)
		{
			FacesUtils.addErrorMessage("agentTemplateEffectiveDate", errorUtil.getMessage("no_eff_dte"));
			result = "fail";
		}
		
		if(agentTemplate.getAgentType().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("agentTemplateAgentType", errorUtil.getMessage("no_product_type"));
			result = "fail";
		}
		
		if(agentTemplate.getAgencyNumber().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("agentTemplateAgencyNumber", errorUtil.getMessage("no_ofc_id"));
			result = "fail";
		}
		
		if(agentTemplate.getAgencyNumber().trim() != null){
			if(inquireAgency().equalsIgnoreCase("failure")){
				result= "fail";
			}
		}
		
		if(agentTemplate.getRegionCode().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("agentTemplateRegionCode",errorUtil.getMessage("no_region") );
			result = "fail";
		}
		
		if(getPaymentMethod().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("paymentMethod", errorUtil.getMessage("invalid_pay_meth"));
			result = "fail";
		}
		
		if(getFrequencyCode().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("frequencyCode", errorUtil.getMessage("invalid_freq_cde"));
			result = "fail";
		}
		
		if(getNetCommissionInd()){
			if(agentTemplate.getNetCommEligibilityDate()==null){
				FacesUtils.addErrorMessage("agentTemplateNetCommEligibilityDate",errorUtil.getMessage("no_net_comm_dte"));
				result = "fail";
			}
			
			if(agentTemplate.getNetCommEligibilityDate()!=null && agentTemplate.getEffectiveDate()!= null){
				if(agentTemplate.getNetCommEligibilityDate().before(agentTemplate.getEffectiveDate())){
					FacesUtils.addErrorMessage("agentTemplateNetCommEligibilityDate",errorUtil.getMessage("net_comm_dte_lt_eff_dte"));
					result = "fail";
				}
			}
		}
		
		if(!getPodExclusion() && !getPaymentMethod().equalsIgnoreCase("E")){
			FacesUtils.addErrorMessage("podExclusion", errorUtil.getMessage("invalid_payment_method"));
			result = "fail";
		}
		
		if(!(agentTemplate.getStatementInd().equals("A")|| agentTemplate.getStatementInd().equals("M") || agentTemplate.getStatementInd().equals("S") || 
			     agentTemplate.getStatementInd().equals(""))) 
			{
						FacesUtils.addErrorMessage("agentTemplateStatementInd",errorUtil.getMessage("invalid_statement_ind"));
						result = "fail";
			}
		return result ;
	}
	
	private ProducerTemplateMaintenanceService getProducerTemplateMaintenanceService() {
		return (ProducerTemplateMaintenanceService)getService("producerTemplateMaintenanceService");
	}
	
	public String submitModalDialog() throws BusinessObjectException {
		if (isCascadingDialogVisible) {
			isCascadingDialogVisible = false;
			// Add only those components which needs to be rerendered on
			// submitting the Cascading Modal Dialog.
			setComponentsToRerender(":mainform:hiddenPanelGroup");
			if (cascadingAction != null && cascadingAction.equalsIgnoreCase("View")) {
				setOperation(VIEW_FILTER_PAGE);
				setProducerType("");
				setPaymentMode("");
			} else {
				setOperation(CONTINUE_SUBMIT);
				if (cascadingAction != null && cascadingAction.equalsIgnoreCase("DONOT"))
					agentTemplateUpdateObj.setCascadeInd("D");
				else if (cascadingAction != null && cascadingAction.equalsIgnoreCase("WITHOUTVIEW"))
					agentTemplateUpdateObj.setCascadeInd("A");
			}
		} else if (isCascadingUpdateReportDialogVisible) {
			isCascadingUpdateReportDialogVisible = false;
			setOperation(SHOW_PARENT_PAGE);
		}
		return "success";
	}
	
	public String cancelModalDialog() {
		isCascadingDialogVisible = false;
		if(isCascadingUpdateReportDialogVisible){
			isCascadingUpdateReportDialogVisible = false;
			if (cascadingAction != null && cascadingAction.equalsIgnoreCase("View")){
				setCurrentPage("ProducerFilter");
			}
		}
		return "success";
	}
	
	@Override
	public List<SelectItem> getPaymentModeOptions() {
		List<SelectItem> paymentModeItems = SelectHelper.setUpSelectItem(getUserContext(), "PaymentMethod");
		SelectItem blankItem = new SelectItem("", "");
		paymentModeItems.add(0, blankItem);
		return paymentModeItems;
	}
	
	public void searchTypeChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		resetCounts();
		setSelectAll(false);
		if (aprAprPfContractAcrAddrModel != null && aprAprPfContractAcrAddrModel.size() > 0)
			aprAprPfContractAcrAddrModel.clear();
		
		if (event.getNewValue().equals("A")) {
			resetSearchCriteria();
			search();
			setFieldChangeInd(true);
		} 
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "ProducerFilter");
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	private void resetSearchCriteria() {
		setProducerIdFrom("");
		setProducerIdTo("");
		setRegion("");
		setEffDateFrom(null);
		setEffDateTo(null);
		setPaymentMethod("");
		setStatus("");
		setContractType("");
		setProducerType("");
		setHierarchyLevel("");
		setOfficeId("");
	}
	
	private void resetCounts() {
		setTotalRecordCount(0l);
		setSelectedRecordCount(0l);
	}
	
	private String validateSearch() {
		if ((getProducerIdFrom() == null || getProducerIdFrom().trim().equals("")) && getProducerIdTo() != null
				&& !getProducerIdTo().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_prod_id_from"));
			return "failure";
		}

		if ((getProducerIdFrom() != null && !getProducerIdFrom().trim().equals(""))
				&& (getProducerIdTo() == null || getProducerIdTo().trim().equals(""))) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_prod_id_to"));
			return "failure";
		}

		if ((getProducerIdFrom() != null && !getProducerIdFrom().trim().equals(""))
				&& (getProducerIdTo() != null && !getProducerIdTo().trim().equals(""))) {
			int compareProd = getProducerIdFrom().trim().compareToIgnoreCase(getProducerIdTo().trim());
			if (compareProd > 0) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_prod_num_range"));
				return "failure";
			}
		}

		if (getEffDateFrom() == null && getEffDateTo() != null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_eff_dte_from"));
			return "failure";
		}

		if (getEffDateTo() == null && getEffDateFrom() != null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_eff_dte_to"));
			return "failure";
		}

		if (getEffDateTo() != null && getEffDateFrom() != null) {
			if (getEffDateTo().before(getEffDateFrom())) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("eff_dte_to_bef_frm"));
				return "failure";
			}
		}
		
		return "success";
	}
	
	public String search() {
		
		if (aprAprPfContractAcrAddrModel != null && aprAprPfContractAcrAddrModel.size() > 0)
			aprAprPfContractAcrAddrModel.clear();
		getAprAprPfContractAcrAddrModelTableComponent().setFirst(0);
		selectedRecordCount = 0l;
		setSelectAll(false);
		
		AprAprPfContractAcrAddrModel model = (AprAprPfContractAcrAddrModel) getBean("aprAprPfContractAcrAddrModel");
		model.setCompanyCode(((PPlusUserContext) getUserContext()).getCompanyCode());
		model.setTemplateId(((PPlusUserContext) getUserContext()).getCurrentAgentTemplate().getAgentId());
		
		if (searchType != null && !searchType.equalsIgnoreCase("A")) {
			if (validateSearch().equalsIgnoreCase("success")) {
				if (getProducerIdFrom() != null && !getProducerIdFrom().trim().isEmpty()) {
					model.setProducerIdFrom(DAOUtils.getJustifiedString(getProducerIdFrom().trim(), 10).toUpperCase());
				}
				if (getProducerIdTo() != null && !getProducerIdTo().trim().isEmpty()) {
					model.setProducerIdTo(DAOUtils.getJustifiedString(getProducerIdTo().trim(), 10).toUpperCase());
				}
				if (getEffDateFrom() != null && getEffDateTo() != null) {
					model.setEffectiveDteFrom(getEffDateFrom());
					model.setEffectiveDteTo(getEffDateTo());
				}
				if (getRegion() != null && !getRegion().trim().isEmpty()) {
					model.setRegion(getRegion());
				}
				if (getPaymentMode() != null && !getPaymentMode().trim().isEmpty()) {
					model.setPaymentMethod(getPaymentMode());
				}
				if (getStatus() != null && !getStatus().trim().isEmpty()) {
					model.setAgentStatus(getStatus());
				}
				if (getProducerType() != null && !getProducerType().trim().isEmpty()) {
					model.setProducerType(getProducerType());
				}
				if (getOfficeId() != null && !getOfficeId().trim().isEmpty()) {
					model.setOfficeId(DAOUtils.getJustifiedString(getOfficeId().trim(), 6).toUpperCase());
				}
			} else {
				return "failure";
			}
		}
		try {
			aprAprPfContractAcrAddrModel = getProducerTemplateMaintenanceService().getProducerList(model, (PPlusUserContext) getUserContext());
			if (aprAprPfContractAcrAddrModel != null && aprAprPfContractAcrAddrModel.size() > 0) {
				totalRecordCount = Integer.valueOf(aprAprPfContractAcrAddrModel.size()).longValue();
			} else {
				totalRecordCount = 0l;
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_record"));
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
			FacesUtils.addErrorMessages(e);
		}
		
		return "success";
	}
	
	public void selectAllChanged(ValueChangeEvent event) throws BusinessObjectException {
		if (event.getPhaseId() == PhaseId.ANY_PHASE) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
		}

		if (event.getPhaseId() == PhaseId.UPDATE_MODEL_VALUES) {
			if (selectAllClicked != null && selectAllClicked.equals("Y")) {
				if (event.getNewValue() != null && !event.getNewValue().toString().trim().equals("")) {
					if (event.getNewValue().equals(true)) {
						for (int i = 0; i < aprAprPfContractAcrAddrModel.size(); i++) {
							AprAprPfContractAcrAddrModel model = (AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModel.get(i);
							model.setProducerSelected(true);
						}
						selectedRecordCount = Integer.valueOf(aprAprPfContractAcrAddrModel.size()).longValue();
					}
					if (event.getOldValue() != null && event.getOldValue().equals(true)
							&& event.getNewValue().equals(false)) {
						for (int i = 0; i < aprAprPfContractAcrAddrModel.size(); i++) {
							AprAprPfContractAcrAddrModel model = (AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModel.get(i);
							model.setProducerSelected(false);
						}
						selectedRecordCount = 0l;
					}
					selectAllClicked = null;
				}
			}
		}
	}
	
	public void producerSelected(ValueChangeEvent event) throws BusinessObjectException {

		if (event.getNewValue() != null && !event.getNewValue().toString().trim().equals("")) {
			if (event.getNewValue().equals(true))
				selectedRecordCount = selectedRecordCount + 1;

			if (event.getOldValue() != null && event.getOldValue().equals(true) && event.getNewValue().equals(false))
				selectedRecordCount = selectedRecordCount - 1;

			if (selectedRecordCount == totalRecordCount)
				setSelectAll(true);
			else
				setSelectAll(false);

		}
	}
	
	public String inquireAgency() {
		ServiceParam param = buildServiceParam();
		Agency requestModel = new AgencyImpl();
		requestModel.setAgencyNumber(agentTemplate.getAgencyNumber());
		requestModel.setCompanyCode(agentTemplate.getCompanyCode());

		try {
			Agency agencyName = getProducerTemplateMaintenanceService().inquireAgency(param, requestModel);
			if (agencyName == null) {
				FacesUtils.addErrorMessage("agentTemplateAgentType", errorUtil.getMessage("invalid_agency"));
				return "failure";
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
		}
		return "success";
	}
	
	private AgentTemplateUpdate buildUpdateObjectBeforeSubmit() throws BusinessObjectException {
		
		List<Method> getterMethods = null;
		try {
			getterMethods = getSourceClassGetterMethods(agentTemplate);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		if (getterMethods != null && getterMethods.size() > 0) {
			for (Method method : getterMethods) {
				try {
					String propertyName = method.getName().replace("get", "");
					Class retType = method.getReturnType();
					Object valueReturned = method.invoke(agentTemplate, null);
			    	Method setterMethod = getDestinationObjectSetterMethod(propertyName, agentTemplateUpdateObj, retType);
				    setterMethod.invoke(agentTemplateUpdateObj, valueReturned);
			    } catch (Exception ex) {
			    	// ByPass any exception
			    }
			}
		}
		AgentTemplateUpdatePayInformation agentTemplateUpdatePayInformation = agentTemplateUpdateObj.createAgentTemplateUpdatePayInformation();
		agentTemplateUpdatePayInformation.setFrequencyCode(getFrequencyCode());
		agentTemplateUpdatePayInformation.setPaymentMethod(getPaymentMethod());
		agentTemplateUpdatePayInformation.setStatementMethod(getStatementMethod());
		agentTemplateUpdateObj.getAgentTemplateUpdatePayInformation().clear();
		agentTemplateUpdateObj.getAgentTemplateUpdatePayInformation().add(agentTemplateUpdatePayInformation);
		agentTemplateUpdateObj.setCascadeInd("D");
		return agentTemplateUpdateObj;
	}
	
	private List<Method> getSourceClassGetterMethods(Object sourceObject)
			throws NoSuchMethodException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
		Method[] allMethods = sourceObject.getClass().getMethods();
		List<Method> getterMethods = new ArrayList<Method>();
		for (Method m : allMethods) {
			if (m.getName().startsWith("get")) {
				getterMethods.add(m);
			}
		}
		return getterMethods;
	}
	
	private Method getDestinationObjectSetterMethod(String propertyName, Object destObject, Class parameterType) throws NoSuchMethodException {
		// Build setter method name
		StringBuffer buf = new StringBuffer("set");
		buf.append(Character.toUpperCase(propertyName.charAt(0)));
		buf.append(propertyName.substring(1));
		String setterMethodName = buf.toString();

		// Get a reference to the setter method
		return destObject.getClass().getMethod(setterMethodName, parameterType);
	}
	
	/**
	 * Returns the JSF UI component for the CascadingErrorRecord table.
	 * @return the JSF UI component for the CascadingErrorRecord table.
	 */
	@Override
	public CustomHtmlDataTable getCascadingErrorRecordTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("cascadingUpdateReportModalDialogForm:CascadingErrorRecord"); 
	}
	
	@Override
	public String generateExcelFileToExportAprAprPfContractAcrAddrModelData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("ProducerFilter");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Producer Filter Data.xlsx");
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
		columnNames.add("Producer ID");
		columnNames.add("Producer Name");
		columnNames.add("Tax ID");
		columnNames.add("Producer Effective Date");
		columnNames.add("Producer Status");
		columnNames.add("Producer Type");
		columnNames.add("Office ID");
		columnNames.add("Contract Type");
		columnNames.add("Profile");
		columnNames.add("Hierarchy Level");
		columnNames.add("State Code");

		Cell cell = null;
		Row row = sheet.createRow(rowNum++);
		for (int i = 0; i < columnNames.size(); i++) {
			cell = row.createCell(i);
			cell.setCellType(CellType.STRING);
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

		@SuppressWarnings("unchecked")
		List<AprAprPfContractAcrAddrModel> aprAprPfContractAcrAddrModelList = getAprAprPfContractAcrAddrModel();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < aprAprPfContractAcrAddrModelList.size(); i++) {
			if(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).isProducerSelected() == true){
				int colNum = 0;
				row = sheet.createRow(rowNum++);
				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getProducerId());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getProducerName());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getTaxId());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(DateHelper.toFormattedString(aprAprPfContractAcrAddrModelList.get(i).getEffectiveDte()));

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "StatusCode", aprAprPfContractAcrAddrModelList.get(i).getAgentStatus()).toUpperCase());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "AgentType", aprAprPfContractAcrAddrModelList.get(i).getProducerType()).toUpperCase());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getOfficeId());

			}
			
		}
	}
}