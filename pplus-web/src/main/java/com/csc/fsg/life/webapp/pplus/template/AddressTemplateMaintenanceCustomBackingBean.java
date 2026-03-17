package com.csc.fsg.life.webapp.pplus.template;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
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
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;
import com.csc.fsg.life.pplus.arch.bo.CascadingErrorRecord;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.AddressTemplateMaintenanceService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;
import com.csc.fsg.life.pplus.producer.bo.AddressDetailUpdate;
import com.csc.fsg.life.pplus.producer.bo.AddressDetailUpdateAgentData;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.pplus.producer.copyobject.AddressDetailCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.AddressDetailUpdateCopyObject;
import com.csc.fsg.life.pplus.template.bo.TemplateErrorRecords;
import com.csc.fsg.life.pplus.template.bo.TemplateErrorRecordsErrorDataArea;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: PPLUS-668, PPLUS-1824, T0199, ENH1290, PPLSDEV-7061, PPLUSDEV-7077, PPLUSDEV-7076, 
 * 				  PPLUSDEV-7141, PPLUSDEV-6962, PPLUSDEV-7326, PPLUSDEV-7333, PPLUSDEV-7334, T0241, ENH1372, ENH1416 , ENH1447 */
/**
 * Basic backing bean for the AddressTemplateMaintenance event.
 */
public class AddressTemplateMaintenanceCustomBackingBean 
    extends AddressTemplateMaintenanceBackingBean 
    
{
	private AgentTemplate agentTemplate;
	private FacesErrorUtil errorUtil = null;
	private AddressDetail addressDetailOld;
	private AddressDetailUpdate addressDetailUpdateObj;
	private static final String CONTINUE_SUBMIT = "CS";
	private static final String VIEW_FILTER_PAGE  = "FP";
	boolean isBlank = false;
	private static final String SHOW_PARENT_PAGE = "SPP";
	private TemplateErrorRecords templateErrorRecords;
	Long totalNoOfRecords;
	
	/**
	 * Default constructor.
	 */
	public AddressTemplateMaintenanceCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.template.AddressTemplateMaintenanceCustom");
	}

	public AgentTemplate getAgentTemplate() { return agentTemplate; }
	public void AgentTemplate(AgentTemplate value) { agentTemplate = value; }	

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	public void init() throws BusinessException
	{
		if (isInitialized())
			return;
		
		super.init();
		PPlusUserContext pplusContext = (PPlusUserContext) getUserContext() ;
		agentTemplate = pplusContext.getCurrentAgentTemplate();
		if(!FacesUtils.hasErrorMessages()){
			if(fetchAndSetAddressDetail().equalsIgnoreCase("failure"))
			{
				addressDetail = (AddressDetail)getBean("addressDetail");
			}
		}
		templateErrorRecords = (TemplateErrorRecords)getBean("templateErrorRecords");
		templateErrorRecords.init(getUserContext());
	}

	public String fetchAndSetAddressDetail()throws CopyObjectException, BusinessException
	{
		ServiceParam param = buildServiceParam();

		InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
		inquiryRequest.setCompanyCode(agentTemplate.getCompanyCode());
		inquiryRequest.setAddressId(DAOUtils.getJustifiedString(agentTemplate.getAgentId(), 10));
		inquiryRequest.setAddressType(new Long("01"));
		inquiryRequest.setAddressRecordType(new Long("01"));
		
		try {
			addressDetail = (AddressDetail)getAddressTemplateMaintenanceService().inquire(param, inquiryRequest);
			if(addressDetail!=null){
				if(addressDetail.getZipPostalCode().length()>5){
					setZipSuffix(addressDetail.getZipPostalCode().substring(5));
					addressDetail.setZipPostalCode(addressDetail.getZipPostalCode().substring(0, 5));
				}
				if(addressDetail.getDoNotMail().equalsIgnoreCase("Y")) {
					setDoNotMail(true);
				}
				else if(addressDetail.getDoNotMail().equalsIgnoreCase("N")) {
					setDoNotMail(false);
				}
				cacheAgentTemplateData();
			}
		} catch (BusinessException e) {
			// e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure" ;
		} catch (Exception e) {
			// e.printStackTrace();
			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure" ;
		}
		
		return "success" ;
		
	}
	
	public String processSubmit() throws BusinessObjectException
	{
		// delegate to business service for update processing
		try {
			if (currentPage != null && currentPage.equalsIgnoreCase("ProducerFilter")) {
				try {
					buildSelectedProducerList();
					return updateAddressTemplateData(buildServiceParam());
				} catch (BusinessObjectException e) {
					e.printStackTrace();
					FacesUtils.addErrorMessages(e);
					saveMessages();
					return "failure";
				}
			} else if (operation != null && operation.equalsIgnoreCase(CONTINUE_SUBMIT)) {
				operation = null;
				return updateAddressTemplateData(buildServiceParam());
			} else if (operation != null && operation.equals(VIEW_FILTER_PAGE)) {
				operation = null;
				currentPage = "ProducerFilter";
				return "AddressTemplateProducerFilter";
			} else if(operation != null && operation.equals(SHOW_PARENT_PAGE)){
				operation = null;
				setFieldChangeInd(false);
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("AddressTemplateMaintenanceBackingBean");
				return "TEMPLATE_MAINT_ADDRESS";
			}
			
			if(validate().equalsIgnoreCase("success")){
				if (addressDetailUpdateObj == null) {
					addressDetailUpdateObj = (AddressDetailUpdateCopyObject)getBean("addressDetailUpdate");
					addressDetailUpdateObj.init(getUserContext());
				}
				buildUpdateObjectBeforeSubmit();
				ServiceParam param = buildServiceParam();
				addressDetailUpdateObj.setAddressId(DAOUtils.getJustifiedString(agentTemplate.getAgentId(), 10));
				addressDetailUpdateObj.setInvalidAddInd("N");
				addressDetailUpdateObj.setLastChgDate(new Date(System.currentTimeMillis()));
				addressDetailUpdateObj.setLastChgOperator(getUserContext().getUserId().toUpperCase());
				if(getZipSuffix()!=null && !getZipSuffix().trim().equalsIgnoreCase("")){
					addressDetailUpdateObj.setZipPostalCode(addressDetail.getZipPostalCode().concat(getZipSuffix()));
				}
				 
				if(getDoNotMail() == true) {
  				    addressDetail.setDoNotMail("Y");
				}
				
				else if(getDoNotMail() == false){
					addressDetail.setDoNotMail("N");
				}
								
			
				if (isCascadingAllowed()) { 
					this.isCascadingDialogVisible = true;
					return "";
				}
				else{
					return updateAddressTemplateData(param);
					}
				}
			
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			addressDetail.setZipPostalCode(addressDetail.getZipPostalCode().substring(0, 5));
			return "TEMPLATE_MAINT_ADDRESS";
		} catch (Exception e) {
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();
			return "TEMPLATE_MAINT_ADDRESS";
		}
		return "success";
	}
	
	private void buildSelectedProducerList() throws BusinessObjectException {
		addressDetailUpdateObj.getAddressDetailUpdateAgentData().clear();
		for (int i = 0; i < aprAprPfContractAcrAddrModel.size(); i++) {
			AprAprPfContractAcrAddrModel model = (AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModel.get(i);
			if (model.isProducerSelected()) {
				AddressDetailUpdateAgentData selectedAgent = addressDetailUpdateObj.createAddressDetailUpdateAgentData();
				//change need 
				selectedAgent.setSelcAgentId(DAOUtils.getJustifiedString(model.getProducerId().trim(), 10).toUpperCase());
				addressDetailUpdateObj.getAddressDetailUpdateAgentData().add(selectedAgent);
			}
		}
	}
	private String updateAddressTemplateData(ServiceParam param) {
		try {
			
			addressDetailUpdateObj.setInvalidAddInd("N");
			if (getCascadingAction().equalsIgnoreCase("DONOT")) {
				getAddressTemplateMaintenanceService().updateTemplateForDonot(param, addressDetailUpdateObj);
				// transaction processed successfully
				setFieldChangeInd(false);
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("AddressTemplateMaintenanceBackingBean");
			} else if (getCascadingAction().equalsIgnoreCase("VIEW")
					|| getCascadingAction().equalsIgnoreCase("WITHOUTVIEW")) {
				templateErrorRecords = (TemplateErrorRecords) getAddressTemplateMaintenanceService()
						.updateTemplate(param, addressDetailUpdateObj);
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
		return "TEMPLATE_MAINT_ADDRESS";
	}
	
	public String validate(){
		if (addressDetail.getZipPostalCode() != null) {
			if ((addressDetail.getCountryCode().trim().equalsIgnoreCase("US")) &&
					(!addressDetail.getZipPostalCode().trim().matches("[0-9]+")
							|| addressDetail.getZipPostalCode().trim().equals("00000"))) {
				FacesUtils.addErrorMessage("addressDetailZipPostalCode", errorUtil.getMessage("invalid_Zip_Code"));
			} else if ((addressDetail.getCountryCode().trim().equalsIgnoreCase("US"))
					&& (addressDetail.getZipPostalCode().trim().equals("")
							|| addressDetail.getZipPostalCode().trim().length() != 5)) {
				FacesUtils.addErrorMessage("addressDetailZipPostalCode", errorUtil.getMessage("invalid_Zip_Code"));
			}
		}

		if (FacesUtils.hasErrorMessages())
			return "failure";
	    return "success";
	}
	
	public void cacheAgentTemplateData() throws BusinessException {
		addressDetailOld = new AddressDetailCopyObject();
		addressDetailOld.setCompName(addressDetail.getCompName());
		addressDetailOld.setAddressLine1(addressDetail.getAddressLine1());
		addressDetailOld.setAddressLine2(addressDetail.getAddressLine2());
		addressDetailOld.setAddressLine3(addressDetail.getAddressLine3());
		addressDetailOld.setAddressLine4(addressDetail.getAddressLine4());
		addressDetailOld.setZipPostalCode(addressDetail.getZipPostalCode());
		addressDetailOld.setCityCode(addressDetail.getCityCode());
		addressDetailOld.setStateCode(addressDetail.getStateCode());
		addressDetailOld.setDoNotMail(addressDetail.getDoNotMail());
       
	}
	
	private boolean isCascadingAllowed() throws BusinessObjectException {
		boolean isCascadeAllowed = false;
		if (!addressDetailOld.getAddressLine1().equalsIgnoreCase(addressDetail.getAddressLine1())) {
			addressDetailUpdateObj.setAddressLine1Ind("Y");
			isCascadeAllowed = true;
		} else {
			addressDetailUpdateObj.setAddressLine1Ind("N");
		}
		if (!addressDetailOld.getAddressLine2().equalsIgnoreCase(addressDetail.getAddressLine2())) {
			addressDetailUpdateObj.setAddressLine2Ind("Y");
			isCascadeAllowed = true;
		} else {
			addressDetailUpdateObj.setAddressLine2Ind("N");
		}
		if (!addressDetailOld.getAddressLine3().equalsIgnoreCase(addressDetail.getAddressLine3())) {
			addressDetailUpdateObj.setAddressLine3Ind("Y");
			isCascadeAllowed = true;
		} else {
			addressDetailUpdateObj.setAddressLine3Ind("N");
		}
		if (!addressDetailOld.getAddressLine4().equalsIgnoreCase(addressDetail.getAddressLine4())) {
			addressDetailUpdateObj.setAddressLine4Ind("Y");
			isCascadeAllowed = true;
		} else {
			addressDetailUpdateObj.setAddressLine4Ind("N");
		}
		if (!addressDetailOld.getZipPostalCode().equalsIgnoreCase(addressDetail.getZipPostalCode())) {
			addressDetailUpdateObj.setZipPostalCodeInd("Y");
			isCascadeAllowed = true;
		} else {
			addressDetailUpdateObj.setZipPostalCodeInd("N");
		}
		if (!addressDetailOld.getCityCode().equalsIgnoreCase(addressDetail.getCityCode())) {
			addressDetailUpdateObj.setCityCodeInd("Y");
			isCascadeAllowed = true;
		} else {
			addressDetailUpdateObj.setCityCodeInd("N");
		}
		if (!addressDetailOld.getStateCode().equalsIgnoreCase(addressDetail.getStateCode())) {
			addressDetailUpdateObj.setStateCodeInd("Y");
			isCascadeAllowed = true;
		} else {
			addressDetailUpdateObj.setStateCodeInd("N");
		}
		
		if (!addressDetailOld.getDoNotMail().equalsIgnoreCase(addressDetail.getDoNotMail())) {
			addressDetailUpdateObj.setDoNotMailInd("Y");
			isCascadeAllowed = true;
		} 
		else {
			addressDetailUpdateObj.setDoNotMailInd("N");
		}
		if(addressDetail.getDoNotMail().equalsIgnoreCase("N")) {
			addressDetailUpdateObj.setDoNotMail("N");
		}
		else {
		    addressDetailUpdateObj.setDoNotMail("Y");		
		}
			
		
		return isCascadeAllowed;
	}
	
	public String submitModalDialog() throws BusinessObjectException{
		if (isCascadingDialogVisible) {
			isCascadingDialogVisible = false;
			// Add only those components which needs to be rerendered on
			// submitting the Cascading Modal Dialog.
			setComponentsToRerender(":mainform:hiddenPanelGroup");
			if (cascadingAction != null && cascadingAction.equalsIgnoreCase("View")) {
				addressDetailUpdateObj.setCascadeInd("S");
				setOperation(VIEW_FILTER_PAGE);
				setProducerType("");
				setPaymentMode("");
			} else{
				setOperation(CONTINUE_SUBMIT);
			if (cascadingAction != null && cascadingAction.equalsIgnoreCase("DONOT"))
				addressDetailUpdateObj.setCascadeInd("D");
			else if (cascadingAction != null && cascadingAction.equalsIgnoreCase("WITHOUTVIEW"))
				addressDetailUpdateObj.setCascadeInd("A");
			}
		} else if (isCascadingUpdateReportDialogVisible) {
			isCascadingUpdateReportDialogVisible = false;
			setOperation(SHOW_PARENT_PAGE);
		}
		return "success";
	}

	public String cancelModalDialog() throws BusinessObjectException {
		if (isCascadingDialogVisible) {
			isCascadingDialogVisible = false;
		}else if(isCascadingUpdateReportDialogVisible){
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
	
	public void searchTypeChanged(ValueChangeEvent event) throws DataAccessException, BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (aprAprPfContractAcrAddrModel != null && aprAprPfContractAcrAddrModel.size() > 0)
			aprAprPfContractAcrAddrModel.clear();
		
		setSelectAll(false);
		searchType = (String) event.getNewValue();
		if (event.getNewValue().equals("A")) {
			resetSearchCriteria();
			PPlusUserContext userContext = (PPlusUserContext) getUserContext();
			AprAprPfContractAcrAddrModel requestData = (AprAprPfContractAcrAddrModel) getBean(
					"aprAprPfContractAcrAddrModel");
			requestData.setCompanyCode(userContext.getCompanyCode());
			String templateIdAll = userContext.getCurrentAgentTemplate().getAgentId();
			requestData.setTemplateId(DAOUtils.getJustifiedString(templateIdAll.trim(), 10).toUpperCase());

			aprAprPfContractAcrAddrModel = ((AddressTemplateMaintenanceService) getAddressTemplateMaintenanceService())
					.updateProducerAddressFilter(userContext, requestData);

			if (aprAprPfContractAcrAddrModel == null || aprAprPfContractAcrAddrModel.size() == 0)
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_record"));
		} 
		if (aprAprPfContractAcrAddrModel != null && aprAprPfContractAcrAddrModel.size() > 0) {
			totalRecordCount = Integer.valueOf(aprAprPfContractAcrAddrModel.size()).longValue();
		} else {
			totalRecordCount = 0l;
		}
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "AddressTemplateProducerFilter");
		FacesContext.getCurrentInstance().renderResponse();
	}

	private void resetSearchCriteria() {
		setProducerIdFrom("");
		setProducerIdTo("");
		setRegion("");
		setEffDateFrom(null);
		setEffDateTo(null);
		setPaymentMode("");
		setAgentStatus("");
		setContractType("");
		setProducerType("");
		setHierarchyLevel("");
		setOfficeId("");
	}
	

	/**
	 * Executed when the user clicks "Search" button
	 */
	public String search() {

		if (aprAprPfContractAcrAddrModel != null && aprAprPfContractAcrAddrModel.size() > 0)
			aprAprPfContractAcrAddrModel.clear();
		getAprAprPfContractAcrAddrModelTableComponent().setFirst(0);
		selectedRecordsCount = 0l;
		setSelectAll(false);
		
		PPlusUserContext userContext = (PPlusUserContext) getUserContext();
		AprAprPfContractAcrAddrModel model = (AprAprPfContractAcrAddrModel) getBean("aprAprPfContractAcrAddrModel");
		model.setCompanyCode(userContext.getCompanyCode());
		String templateId = userContext.getCurrentAgentTemplate().getAgentId();
		model.setTemplateId(DAOUtils.getJustifiedString(templateId.trim(), 10).toUpperCase());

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

				if (getAgentStatus() != null && !getAgentStatus().trim().isEmpty()) {
					model.setAgentStatus(getAgentStatus());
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
			aprAprPfContractAcrAddrModel = ((AddressTemplateMaintenanceService) getAddressTemplateMaintenanceService())
					.updateProducerAddressFilter(userContext, model);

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

	public void selectAllCheckBoxChanged(ValueChangeEvent event) throws BusinessObjectException {
		if (event.getPhaseId() == PhaseId.ANY_PHASE) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
		}
		if (event.getPhaseId() == PhaseId.UPDATE_MODEL_VALUES) {
			if (selectAllClicked != null && selectAllClicked.equals("Y")) {
				if (event.getNewValue() != null && !event.getNewValue().toString().trim().equals("")) {
					if (event.getNewValue().equals(true)) {
						for (int i = 0; i < aprAprPfContractAcrAddrModel.size(); i++) {
							AprAprPfContractAcrAddrModel model = (AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModel
									.get(i);
							model.setProducerSelected(true);
						}
						selectedRecordsCount = Integer.valueOf(aprAprPfContractAcrAddrModel.size()).longValue();
					}
					if (event.getOldValue().equals(true) && event.getNewValue().equals(false)) {
						for (int i = 0; i < aprAprPfContractAcrAddrModel.size(); i++) {
							AprAprPfContractAcrAddrModel model = (AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModel
									.get(i);
							model.setProducerSelected(false);
						}
						selectedRecordsCount = 0l;
					}
					selectAllClicked = null;
				}
			}
		}
	}

	public void producerSelectedToAdd(ValueChangeEvent event) throws BusinessObjectException {
		if(selectedRecordsCount == null)	
			selectedRecordsCount = (long) 0;
		
		if (event.getNewValue() != null && !event.getNewValue().toString().trim().equals("")) {
			if (event.getNewValue().equals(true))
				selectedRecordsCount = selectedRecordsCount + 1;

			if (event.getOldValue() != null && event.getOldValue().equals(true) && event.getNewValue().equals(false))
				selectedRecordsCount = selectedRecordsCount - 1;

			if (selectedRecordsCount == totalRecordCount)
				setSelectAll(true);
			else
				setSelectAll(false);

		}
		
	}

	public String processCancel() {
		resetSearchCriteria();
		aprAprPfContractAcrAddrModel.clear();
		selectedRecordsCount = 0l;
		totalRecordCount = 0l;
		setSearchType("B");
		setSelectAll(false);
		return "AddressTemplateProducerFilter";
	}
	
	public String processDelete() throws BusinessObjectException {
		FacesUtils.addErrorMessage(errorUtil.getMessage("no_primary_addr_del"));
		return "TEMPLATE_MAINT_ADDRESS";
	}
private AddressDetailUpdate buildUpdateObjectBeforeSubmit() throws BusinessObjectException {
		
		List<Method> getterMethods = null;
		try {
			getterMethods = getSourceClassGetterMethods(addressDetail);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		if (getterMethods != null && getterMethods.size() > 0) {
			for (Method method : getterMethods) {
				try {
					String propertyName = method.getName().replace("get", "");
					Class retType = method.getReturnType();
					Object valueReturned = method.invoke(addressDetail, null);
			    	Method setterMethod = getDestinationObjectSetterMethod(propertyName, addressDetailUpdateObj, retType);
				    setterMethod.invoke(addressDetailUpdateObj, valueReturned);
			    } catch (Exception ex) {
			    	// ByPass any exception
			    }
			}
		}
		addressDetailUpdateObj.setCascadeInd("D");
		return addressDetailUpdateObj;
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
	@Override
	public String generateExcelFileToExportAprAprPfContractAcrAddrModelData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("AddressFilter");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Address Filter Data.xlsx");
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
				
				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getContractType());
				
				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getProfile());
				
				if(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getHierarchyLevel() != null ){
					cell = row.createCell(colNum++);
					cell.setCellType(CellType.STRING);
					cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getHierarchyLevel());
					}else{
						cell = row.createCell(colNum++);
						cell.setCellType(CellType.STRING);
						cell.setCellValue("");
					}
				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getStateCode());

			}
			
		}
	}
}
