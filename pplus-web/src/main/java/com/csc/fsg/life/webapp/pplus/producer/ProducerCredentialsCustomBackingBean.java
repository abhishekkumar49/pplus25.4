package com.csc.fsg.life.webapp.pplus.producer;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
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
import com.csc.fsg.life.biz.meta.MaskingMetadata;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AppointmentApptLoaMprLicenseModel;
import com.csc.fsg.life.pplus.arch.bo.AppointmentApptLoaMprLicenseModelExtension;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.ContedMprModel;
import com.csc.fsg.life.pplus.arch.bo.ContedMprModelExtension;
import com.csc.fsg.life.pplus.arch.bo.LicenseLicLoaMprModel;
import com.csc.fsg.life.pplus.arch.bo.LicenseLicLoaMprModelExtension;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.ProducerCredentialsService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.security.SecurityManager;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.MaskingHelper;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: ENH1246, PPLUS-314, PPLUS-323, T0199, ENH1267, ENH1220P, PPLUS-2492, PPLUS-2337, ENH1291, PPLUSDEV-8397 */

public class ProducerCredentialsCustomBackingBean extends
		ProducerCredentialsBackingBean {
	
	private FacesErrorUtil errorUtil = null;
	public static final String ACCORDION_PANEL_ID = "reportPanel";
	private String page = FIRST_PAGE;
	
	private static final String FIRST_PAGE = "F";
	private static final String NEXT_PAGE = "N";
	private static final String PREVIOUS_PAGE = "P";
	
	/**
	 * Constructor
	 */
	public ProducerCredentialsCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerCredentialsCustom");
	}
	
	public void init() throws BusinessException {
		if (isInitialized()) {
			return;
		} else {
			super.init();
			setIdType("T"); // Set Tax ID as a default value of Id Type 
			renderApptIndexGrp(false);
			renderContedIndexGrp(true);
			renderLicIndexGrp(false);
		}
	}
	
	public List<SelectItem> getIdTypeOptions() {
		List<SelectItem> idTypeList = new ArrayList<SelectItem>();
		SelectItem prodId = new SelectItem("P", "Producer ID");
		SelectItem taxId = new SelectItem("T", "Tax ID");
		idTypeList.add(prodId);
		idTypeList.add(taxId);
		return idTypeList;
	}

	public List<SelectItem> getTypeOfDateOptions() {
		List<SelectItem> dateTypeList = new ArrayList<SelectItem>();
		SelectItem effDateItem = new SelectItem("EFF", "Effective Date");
		SelectItem endDateItem = new SelectItem("END", "End Date");
		dateTypeList.add(effDateItem);
		dateTypeList.add(endDateItem);
		return dateTypeList;
	}
	
	/**
	 * Inquires by radio button search all options
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	public void ReportSearchOptionChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		resetValues();
		if (event.getNewValue().equals("A")) {
			if (getReportType().equalsIgnoreCase("C")) {
				contedMprModelDataClearSelectedPage();
				getContedMprModelTableComponent().initDataScroller();
				buildContedReport();
			} else if (getReportType().equalsIgnoreCase("L")) {
				licenseLicLoaMprModelDataClearSelectedPage();
				getLicenseLicLoaMprModelTableComponent().initDataScroller();
				buildLicenseReport();
			} else if (getReportType().equalsIgnoreCase("A")) {
				appointmentApptLoaMprLicenseModelDataClearSelectedPage();
				getAppointmentApptLoaMprLicenseModelTableComponent().initDataScroller();
				buildAppointmentReport();
			}
		} else {
			clearIndexListBoxes();
		}

		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "ProducerCredentials");
		FacesContext.getCurrentInstance().renderResponse();
	}

	private void resetValues() {
		setIdType("T");
		setId(null);
		setTypeOfDate(null);
		setState("");
		setStatus("");
		setStatutoryCompany("");
		setFromDate(null);
		setToDate(null);
		setResidentLicense("");
		setLicenseLoa("");
		setLicenseNumber("");
		setLicenseType("");
		setAppointmentLoa("");
		setAppointmentType("");
		setContinuingEducationType("");
		page = FIRST_PAGE;
		enableNextBtn = null;
		enablePrevBtn = null;
	}

	public void ReportOptionChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		resetValues();
		clearIndexListBoxes();
		if (getReportType().equalsIgnoreCase("C")) {
			renderApptIndexGrp(false);
			renderContedIndexGrp(true);
			renderLicIndexGrp(false);
		} else if (getReportType().equalsIgnoreCase("L")) {
			renderApptIndexGrp(false);
			renderContedIndexGrp(false);
			renderLicIndexGrp(true);
		} else if (getReportType().equalsIgnoreCase("A")) {
			renderApptIndexGrp(true);
			renderContedIndexGrp(false);
			renderLicIndexGrp(false);
		}

		if (getSearchType() != null && getSearchType().equals("A")) {
			if (getReportType().equalsIgnoreCase("C")) {
				buildContedReport();
			} else if (getReportType().equalsIgnoreCase("L")) {
				buildLicenseReport();
			} else if (getReportType().equalsIgnoreCase("A")) {
				buildAppointmentReport();
			}
		}
		FacesContext
		.getCurrentInstance()
		.getApplication()
		.getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, "ProducerCredentials");
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * @return the JSF UI component for the ContedMprModel table.
	 */
	@Override
	public CustomHtmlDataTable getContedMprModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:" + ACCORDION_PANEL_ID + ":ContedMprModel"); 
	}

	/**
	 * @return the JSF UI component for the LicenseLicLoaMprModel table.
	 */
	@Override
	public CustomHtmlDataTable getLicenseLicLoaMprModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:" + ACCORDION_PANEL_ID + ":LicenseLicLoaMprModel"); 
	}
	
	/**
	 * @return the JSF UI component for the AppointmentApptLoaMprLicenseModel table.
	 */
	@Override
	public CustomHtmlDataTable getAppointmentApptLoaMprLicenseModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:" + ACCORDION_PANEL_ID + ":AppointmentApptLoaMprLicenseModel"); 
	}
	
	private void clearIndexListBoxes() {
		contedMprModel.clear();
		licenseLicLoaMprModel.clear();
		appointmentApptLoaMprLicenseModel.clear();
	}
	
	/**
	 * Inquires by search button
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	public String processSearch() {

		if (validate().equalsIgnoreCase("success")) {
			if (page.equalsIgnoreCase(FIRST_PAGE)) {
				enableNextBtn = null;
				enablePrevBtn = null;
			}
				
			if (getReportType().equalsIgnoreCase("C")) {
				contedMprModelDataClearSelectedPage();
				getContedMprModelTableComponent().initDataScroller();
				buildContedReport();
			} else if (getReportType().equalsIgnoreCase("L")) {
				licenseLicLoaMprModelDataClearSelectedPage();
				getLicenseLicLoaMprModelTableComponent().initDataScroller();
				buildLicenseReport();
			} else if (getReportType().equalsIgnoreCase("A")) {
				appointmentApptLoaMprLicenseModelDataClearSelectedPage();
				getAppointmentApptLoaMprLicenseModelTableComponent().initDataScroller();
				buildAppointmentReport();
			}
		}
		return null;
	}
	
	private String validate() {

		if (getTypeOfDate() != null) {
			if (getTypeOfDate().equalsIgnoreCase("EFF") || getTypeOfDate().equalsIgnoreCase("END")) {
				if (getFromDate() == null && getToDate() == null) {
					FacesUtils.addErrorMessage("startDate", errorUtil.getMessage("invalid_from_dte_to_dte"));
					return "failure";
				}
				if (getFromDate() != null && getToDate() != null) {
					if (getToDate().compareTo(getFromDate()) < 0) {
						FacesUtils.addErrorMessage("startDate", errorUtil.getMessage("to_dte_lt_from_dte"));
						return "failure";
					}
				}
			}
		}
		return "success";
	}
	
	public String getNextSetOfRecords() {
		page = NEXT_PAGE;
		return this.processSearch();
	}
	
	public String getPreviousSetOfRecords() {
		page = PREVIOUS_PAGE;
		return this.processSearch();
	}
	
	public String processCancel(){
		contedMprModel.clear();
		licenseLicLoaMprModel.clear();
		appointmentApptLoaMprLicenseModel.clear();
		resetValues();
		
		return "ProducerCredentials";
	}
	
	/**
	 * Build the Continuing Education Index box
	 */
	private void buildContedReport() {

		// delegate to business service for fetch processing
		renderApptIndexGrp(false);
		renderContedIndexGrp(true);
		renderLicIndexGrp(false);

		contedMprModel = fetchContedData(false);
		if (contedMprModel != null && contedMprModel.size() > 0) {
			if (contedMprModel.size() > 400) {
				contedMprModel.remove(contedMprModel.size() - 1);
				if (page.equalsIgnoreCase(FIRST_PAGE)) {
					errorUtil.addBundleMessage("search_refinement_required");
					enablePrevBtn = "N";
				} else
					enablePrevBtn = "Y";
					
				enableNextBtn = "Y";
			} else {
				if (page.equalsIgnoreCase(FIRST_PAGE)) {
					enablePrevBtn = "N";
					enableNextBtn = "N";
				} else if (page.equalsIgnoreCase(NEXT_PAGE)) {
					enablePrevBtn = "Y";
					enableNextBtn = "N";
				} else if (page.equalsIgnoreCase(PREVIOUS_PAGE)) {
					enablePrevBtn = "N";
					enableNextBtn = "Y";
				}
			}
			
			// Reverse the list, since previous page records are fetched by descending order of key columns.
			if (page.equalsIgnoreCase(PREVIOUS_PAGE)) {
				Collections.reverse(contedMprModel);
			}

			for (int i = 0; i < contedMprModel.size(); i++) {
				updateContedRecord((ContedMprModel)contedMprModel.get(i));
			}
		} else {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_records"));
			if (contedMprModel == null)
				contedMprModel = new ArrayList();
		}
		page = FIRST_PAGE;
	}
	
	private void updateContedRecord(ContedMprModel model) {
		String taxId = model.getMstrAgentId();
		if (taxId.length() > 9)
			model.setMstrAgentId(model.getMstrAgentId().substring(0, 9));
		else
			model.setMstrAgentId(model.getMstrAgentId());
		model.setStateCode(model.getStateCode());
		
		if (model.getPayNameCode() != null) {
			if (model.getPayNameCode().equalsIgnoreCase("I")) {
				String firstName = model.getFirstName() != null ? model.getFirstName().trim()
						: model.getFirstName();
				String lastName = model.getLastName() != null ? model.getLastName().trim()
						: model.getLastName();
				String fullname = lastName + "  " + firstName;
				model.setAgentName(fullname);
			} else if (model.getPayNameCode().equalsIgnoreCase("C") || model.getPayNameCode().equalsIgnoreCase("N")) {
				model.setAgentName(model.getCorporateName().trim());
			}
		}
		model.setNationalProdNo(model.getNationalProdNo());
		model.setProductTraining(model.getProductTraining());
		model.setCeuEffectiveDt(model.getCeuEffectiveDt());
		model.setCeuExpirationDt(model.getCeuExpirationDt());
		model.setRegistrationStatus(model.getRegistrationStatus());
		model.setRegSubmitDate(model.getRegSubmitDate());
		model.setCourCompDate(model.getCourCompDate());
	}
	
	/**
	 * Fetch Continuing Education data based on the selected search criteria.
	 * 
	 * @return List containing the Continuing Education records.
	 */
	private List<ContedMprModel> fetchContedData(boolean exportAllBtnClicked) {
		
		List<ContedMprModel> contedList = null;
		ContedMprModel contedMprModelObj = (ContedMprModel) getBean("contedMprModel");
		
		if (getSearchType().equalsIgnoreCase("B")) {
			
			if (getIdType() != null && getIdType().equalsIgnoreCase("P")) { // Producer Id
				if (getId() != null && !getId().trim().equals(""))
					contedMprModelObj.setMstrAgentId(fetchMasterAgentIdByCompanyCodeAgentId(getId()));
			} else if (getIdType() != null && getIdType().equalsIgnoreCase("T")) { // Tax Id
				if (getId() != null && !getId().trim().equals(""))
					contedMprModelObj.setMstrAgentId(DAOUtils.getJustifiedString(getId(), 10));
			}

			if (getContinuingEducationType() != null && !getContinuingEducationType().trim().equals(""))
				contedMprModelObj.setProductTraining(getContinuingEducationType());
			
			if (getState() != null && !getState().trim().equals(""))
				contedMprModelObj.setStateCode(getState());

			if (getTypeOfDate() != null && getTypeOfDate().equalsIgnoreCase("EFF")) {
				contedMprModelObj.setStartCeuEffectiveDt(getFromDate());
				contedMprModelObj.setEndCeuEffectiveDt(getToDate());
			} else if (getTypeOfDate() != null && getTypeOfDate().equalsIgnoreCase("END")) {
				contedMprModelObj.setStartCeuExpirationDt(getFromDate());
				contedMprModelObj.setEndCeuExpirationDt(getToDate());
			}
		}
		contedMprModelObj.setMstrCompanyCode("TCC");
		setContedPagingKeys(contedMprModelObj);
		if (exportAllBtnClicked)
			contedMprModelObj.setPage("A");
		else
			contedMprModelObj.setPage(page);
			
		try {
			contedList = ((ProducerCredentialsService) getService("producerCredentialsService"))
					.getContedReport(contedMprModelObj, (PPlusUserContext) getUserContext());
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		return contedList;
	}
	
	private void setContedPagingKeys(ContedMprModel contedMprModelObj) {
		if (contedMprModel != null && contedMprModel.size() > 0) {
			if (page.equalsIgnoreCase(NEXT_PAGE)) {
				ContedMprModel lastContedMprRecord = (ContedMprModel)contedMprModel.get(contedMprModel.size() - 1);
				contedMprModelObj.setMstrAgentIdPagingKey(lastContedMprRecord.getMstrAgentId());
				contedMprModelObj.setStateCodePagingKey(lastContedMprRecord.getStateCode());
				contedMprModelObj.setProductTrainingPagingKey(lastContedMprRecord.getProductTraining());
				contedMprModelObj.setCeuEffectiveDtPagingKey(lastContedMprRecord.getCeuEffectiveDt());
			} else if (page.equalsIgnoreCase(PREVIOUS_PAGE)) {
				ContedMprModel firstContedMprRecord = (ContedMprModel)contedMprModel.get(0);
				contedMprModelObj.setMstrAgentIdPagingKey(firstContedMprRecord.getMstrAgentId());
				contedMprModelObj.setStateCodePagingKey(firstContedMprRecord.getStateCode());
				contedMprModelObj.setProductTrainingPagingKey(firstContedMprRecord.getProductTraining());
				contedMprModelObj.setCeuEffectiveDtPagingKey(firstContedMprRecord.getCeuEffectiveDt());
			}
			contedMprModel.clear();
		}
	}

	/**
	 * Build the License Index box
	 */
	private void buildLicenseReport() {

		renderApptIndexGrp(false);
		renderContedIndexGrp(false);
		renderLicIndexGrp(true);
		
		licenseLicLoaMprModel = fetchLicenseData(false);

		if (licenseLicLoaMprModel != null && licenseLicLoaMprModel.size() > 0) {
			if (licenseLicLoaMprModel.size() > 400) {
				licenseLicLoaMprModel.remove(licenseLicLoaMprModel.size() - 1);
				if (page.equalsIgnoreCase(FIRST_PAGE)) {
					errorUtil.addBundleMessage("search_refinement_required");
					enablePrevBtn = "N";
				} else
					enablePrevBtn = "Y";
					
				enableNextBtn = "Y";
			} else {
				if (page.equalsIgnoreCase(FIRST_PAGE)) {
					enablePrevBtn = "N";
					enableNextBtn = "N";
				} else if (page.equalsIgnoreCase(NEXT_PAGE)) {
					enablePrevBtn = "Y";
					enableNextBtn = "N";
				} else if (page.equalsIgnoreCase(PREVIOUS_PAGE)) {
					enablePrevBtn = "N";
					enableNextBtn = "Y";
				}
			}
			
			// Reverse the list, since previous page records are fetched by descending order of key columns.
			if (page.equalsIgnoreCase(PREVIOUS_PAGE)) {
				Collections.reverse(licenseLicLoaMprModel);
			}
				
			for (int i = 0; i < licenseLicLoaMprModel.size(); i++) {
				updateLicenseRecord((LicenseLicLoaMprModel)licenseLicLoaMprModel.get(i));
			}
		} else {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_records"));
			if (licenseLicLoaMprModel == null)
				licenseLicLoaMprModel = new ArrayList();
		}
		page = FIRST_PAGE;
	}
	
	private void updateLicenseRecord(LicenseLicLoaMprModel model) {

		if (model.getPayNameCode() != null) {
			if (model.getPayNameCode().equalsIgnoreCase("I")) {
				String firstName = model.getFirstName() != null ? model.getFirstName().trim()
						: model.getFirstName();
				String lastName =model.getLastName() != null ? model.getLastName().trim()
						: model.getLastName();
				String fullname = lastName + "  " + firstName;
				model.setAgentName(fullname);
			} else if (model.getPayNameCode().equalsIgnoreCase("C") || model.getPayNameCode().equalsIgnoreCase("N")) {
				model.setAgentName(model.getCorporateName().trim());
			}
		}
		
		String taxId = model.getMstrAgentId(); 
		if (taxId.length() > 9)
			model.setMstrAgentId(model.getMstrAgentId().substring(0, 9));
		else
			model.setMstrAgentId(model.getMstrAgentId());
		model.setStateCode(model.getStateCode());
		model.setNationalProdNo(model.getNationalProdNo());
		model.setLicenseType(model.getLicenseType());
		model.setLicenseNumber(model.getLicenseNumber());
		model.setLicenseLoaStatus(model.getLicenseLoaStatus());
		model.setLicenseLoa(model.getLicenseLoa());
		model.setResidentInd(model.getResidentInd());
		model.setLicLoaEffDt(model.getLicLoaEffDt());
		model.setLicLoaTermDt(model.getLicLoaTermDt());
		model.setLicExpirationDte(model.getLicExpirationDte());
	
	}
	/**
	 * Fetch License data based on the selected search criteria.
	 * 
	 * @return List containing the License records.
	 */
	private List<LicenseLicLoaMprModel> fetchLicenseData(boolean exportAllBtnClicked) {

		List<LicenseLicLoaMprModel> licenseList = null;
		LicenseLicLoaMprModel licenseLicLoaMprModelObj = (LicenseLicLoaMprModel) getBean("licenseLicLoaMprModel");

		if (getSearchType().equalsIgnoreCase("B")) {
			
			if (getIdType() != null && getIdType().equalsIgnoreCase("P")) { // Producer Id
				if (getId() != null && !getId().trim().equals(""))
					licenseLicLoaMprModelObj.setMstrAgentId(fetchMasterAgentIdByCompanyCodeAgentId(getId()));
			} else if (getIdType() != null && getIdType().equalsIgnoreCase("T")) { // Tax Id
				if (getId() != null && !getId().trim().equals(""))
					licenseLicLoaMprModelObj.setMstrAgentId(DAOUtils.getJustifiedString(getId(), 10));
			}
			
			if (getStatutoryCompany() != null && !getStatutoryCompany().trim().equals(""))
				licenseLicLoaMprModelObj.setStatCompanyCode(getStatutoryCompany());
			
			if (getLicenseNumber() != null && !getLicenseNumber().trim().equals(""))
				licenseLicLoaMprModelObj.setLicenseNumber(getLicenseNumber().toUpperCase());
			
			if (getState() != null && !getState().trim().equals(""))
				licenseLicLoaMprModelObj.setStateCode(getState());
			
			if (getStatus() != null && !getStatus().trim().equals(""))
				licenseLicLoaMprModelObj.setLicenseLoaStatus(getStatus());

			if (getLicenseLoa() != null && !getLicenseLoa().trim().equals(""))
				licenseLicLoaMprModelObj.setLicenseLoa(getLicenseLoa());
			
			if (getLicenseType() != null && !getLicenseType().trim().equals(""))
				licenseLicLoaMprModelObj.setLicenseType(getLicenseType());

			if (getTypeOfDate() != null && getTypeOfDate().equalsIgnoreCase("EFF")) {
				licenseLicLoaMprModelObj.setStartLicLoaEffDt(getFromDate());
				licenseLicLoaMprModelObj.setEndLicLoaEffDt(getToDate());
			} else if (getTypeOfDate() != null && getTypeOfDate().equalsIgnoreCase("END")) {
				licenseLicLoaMprModelObj.setStartLicExpirationDte(getFromDate());
				licenseLicLoaMprModelObj.setEndLicExpirationDte(getToDate());
			}
			if (getResidentLicense() != null && !getResidentLicense().trim().equals(""))
				licenseLicLoaMprModelObj.setResidentInd(getResidentLicense());
		}
		licenseLicLoaMprModelObj.setMstrCompanyCode("TCC");
		setLicensePagingKeys(licenseLicLoaMprModelObj);
		
		if (exportAllBtnClicked)
			licenseLicLoaMprModelObj.setPage("A");
		else
			licenseLicLoaMprModelObj.setPage(page);
		
		try {
			licenseList = ((ProducerCredentialsService) getService("producerCredentialsService"))
					.getLicenseReport(licenseLicLoaMprModelObj, getUserContext());
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		return licenseList;
	}
	
	private void setLicensePagingKeys(LicenseLicLoaMprModel licenseLicLoaMprModelObj) {
		if (licenseLicLoaMprModel != null && licenseLicLoaMprModel.size() > 0) {
			if (page.equalsIgnoreCase(NEXT_PAGE)) {
				LicenseLicLoaMprModel lastRecord = (LicenseLicLoaMprModel)licenseLicLoaMprModel.get(licenseLicLoaMprModel.size() - 1);
				licenseLicLoaMprModelObj.setMstrAgentIdPagingKey(lastRecord.getMstrAgentId());
				licenseLicLoaMprModelObj.setStateCodePagingKey(lastRecord.getStateCode());
				licenseLicLoaMprModelObj.setLicenseTypePagingKey(lastRecord.getLicenseType());
				licenseLicLoaMprModelObj.setLicLoaPagingKey(lastRecord.getLicenseLoa());
				licenseLicLoaMprModelObj.setLicLoaTermDatePagingKey(lastRecord.getLicLoaTermDt());
			} else if (page.equalsIgnoreCase(PREVIOUS_PAGE)) {
				LicenseLicLoaMprModel firstRecord = (LicenseLicLoaMprModel)licenseLicLoaMprModel.get(0);
				licenseLicLoaMprModelObj.setMstrAgentIdPagingKey(firstRecord.getMstrAgentId());
				licenseLicLoaMprModelObj.setStateCodePagingKey(firstRecord.getStateCode());
				licenseLicLoaMprModelObj.setLicenseTypePagingKey(firstRecord.getLicenseType());
				licenseLicLoaMprModelObj.setLicLoaPagingKey(firstRecord.getLicenseLoa());
				licenseLicLoaMprModelObj.setLicLoaTermDatePagingKey(firstRecord.getLicLoaTermDt());
			}
			licenseLicLoaMprModel.clear();
		}
	}
	
	/**
	 * Build the Appointment Index box
	 */
	private void buildAppointmentReport() {
		
		renderApptIndexGrp(true);
		renderContedIndexGrp(false);
		renderLicIndexGrp(false);
		
		appointmentApptLoaMprLicenseModel = fetchAppointmentData(false);
		
		if (appointmentApptLoaMprLicenseModel != null && appointmentApptLoaMprLicenseModel.size() > 0) {
			if (appointmentApptLoaMprLicenseModel.size() > 400) {
				appointmentApptLoaMprLicenseModel.remove(appointmentApptLoaMprLicenseModel.size() - 1);
				if (page.equalsIgnoreCase(FIRST_PAGE)) {
					errorUtil.addBundleMessage("search_refinement_required");
					enablePrevBtn = "N";
				} else
					enablePrevBtn = "Y";
					
				enableNextBtn = "Y";
			} else {
				if (page.equalsIgnoreCase(FIRST_PAGE)) {
					enablePrevBtn = "N";
					enableNextBtn = "N";
				} else if (page.equalsIgnoreCase(NEXT_PAGE)) {
					enablePrevBtn = "Y";
					enableNextBtn = "N";
				} else if (page.equalsIgnoreCase(PREVIOUS_PAGE)) {
					enablePrevBtn = "N";
					enableNextBtn = "Y";
				}
			}
			
			// Reverse the list, since previous page records are fetched by descending order of key columns.
			if (page.equalsIgnoreCase(PREVIOUS_PAGE)) {
				Collections.reverse(appointmentApptLoaMprLicenseModel);
			}
			
			for (int i = 0; i < appointmentApptLoaMprLicenseModel.size(); i++) {
				updateAppointmentRecord((AppointmentApptLoaMprLicenseModel)appointmentApptLoaMprLicenseModel.get(i));
			}			
		} else {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_records"));
			if (appointmentApptLoaMprLicenseModel == null)
				appointmentApptLoaMprLicenseModel = new ArrayList();
		}
		page = FIRST_PAGE;
	}
	
	private void updateAppointmentRecord(AppointmentApptLoaMprLicenseModel model) {
		if (model.getPayNameCode() != null) {
			if (model.getPayNameCode().equalsIgnoreCase("I")) {
				String firstName = model.getFirstName() != null ? model.getFirstName().trim() : model.getFirstName();
				String lastName = model.getLastName() != null ? model.getLastName().trim() : model.getLastName();
				String fullname = lastName + "  " + firstName;
				model.setAgentName(fullname);
			} else if (model.getPayNameCode().equalsIgnoreCase("C") || model.getPayNameCode().equalsIgnoreCase("N")) {
				model.setAgentName(model.getCorporateName().trim());
			}
		}

		String taxId = model.getMstrAgentId();
		if (taxId.length() > 9)
			model.setMstrAgentId(model.getMstrAgentId().substring(0, 9));
		else
			model.setMstrAgentId(model.getMstrAgentId());

		model.setStateCode(model.getStateCode());
		model.setNationalProdNo(model.getNationalProdNo());
		model.setApptType(model.getApptType());
		model.setApptLoaStatus(model.getApptLoaStatus());
		model.setLoaCode(model.getLoaCode());
		model.setApptLoaEffDate(model.getApptLoaEffDate());
		model.setApptLoaTermDate(model.getApptLoaTermDate());
		model.setLicExpirationDte(model.getLicExpirationDte());

	}
	
	/**
	 * Fetch Appointment data based on the selected search criteria.
	 * 
	 * @return List containing the Appointment records.
	 */
	private List<AppointmentApptLoaMprLicenseModel> fetchAppointmentData(boolean exportAllBtnClicked) {
		
		List<AppointmentApptLoaMprLicenseModel> apptList = null;
		AppointmentApptLoaMprLicenseModel appointmentApptLoaMprLicenseModelObj = (AppointmentApptLoaMprLicenseModel) getBean("appointmentApptLoaMprLicenseModel");

		if (getSearchType().equalsIgnoreCase("B")) {
			
			if (getIdType() != null && getIdType().equalsIgnoreCase("P")) { // Producer Id
				if (getId() != null && !getId().trim().equals(""))
					appointmentApptLoaMprLicenseModelObj.setMstrAgentId(fetchMasterAgentIdByCompanyCodeAgentId(getId()));
			} else if (getIdType() != null && getIdType().equalsIgnoreCase("T")) { // Tax Id
				if (getId() != null && !getId().trim().equals(""))
					appointmentApptLoaMprLicenseModelObj.setMstrAgentId(DAOUtils.getJustifiedString(getId(), 10));
			}

			if (getStatutoryCompany() != null&& !getStatutoryCompany().trim().equals(""))
				appointmentApptLoaMprLicenseModelObj.setStatCompanyCode(getStatutoryCompany());
			
			if (getLicenseNumber() != null && !getLicenseNumber().trim().equals(""))
				appointmentApptLoaMprLicenseModelObj.setLicenseNumber(getLicenseNumber());
			
			if (getState() != null && !getState().trim().equals(""))
				appointmentApptLoaMprLicenseModelObj.setStateCode(getState());
			
			if (getStatus() != null && !getStatus().trim().equals(""))
				appointmentApptLoaMprLicenseModelObj.setApptLoaStatus(getStatus());

			if (getAppointmentType() != null && !getAppointmentType().trim().equals(""))
				appointmentApptLoaMprLicenseModelObj.setApptType(getAppointmentType());
			
			if (getAppointmentLoa() != null && !getAppointmentLoa().trim().equals(""))
				appointmentApptLoaMprLicenseModelObj.setLoaCode(getAppointmentLoa());

			if (getTypeOfDate() != null && getTypeOfDate().equalsIgnoreCase("EFF")) {
				appointmentApptLoaMprLicenseModelObj.setStartApptLoaEffDate(getFromDate());
				appointmentApptLoaMprLicenseModelObj.setEndApptLoaEffDate(getToDate());
			} else if (getTypeOfDate() != null && getTypeOfDate().equalsIgnoreCase("END")) {
				appointmentApptLoaMprLicenseModelObj.setStartApptLoaTermDate(getFromDate());
				appointmentApptLoaMprLicenseModelObj.setEndApptLoaTermDate(getToDate());
			}
		}
		appointmentApptLoaMprLicenseModelObj.setMstrCompanyCode("TCC");
		setAppointmentPagingKeys(appointmentApptLoaMprLicenseModelObj);
		
		if (exportAllBtnClicked)
			appointmentApptLoaMprLicenseModelObj.setPage("A");
		else
			appointmentApptLoaMprLicenseModelObj.setPage(page);
			
		try {
			apptList = ((ProducerCredentialsService) getService("producerCredentialsService"))
					.getAppointmentReport(appointmentApptLoaMprLicenseModelObj, (PPlusUserContext) getUserContext());
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		return apptList;
		
	}
	
	private void setAppointmentPagingKeys(AppointmentApptLoaMprLicenseModel appointmentApptLoaMprLicenseModelObj) {
		if (appointmentApptLoaMprLicenseModel != null && appointmentApptLoaMprLicenseModel.size() > 0) {
			if (page.equalsIgnoreCase(NEXT_PAGE)) {
				AppointmentApptLoaMprLicenseModel lastRecord = (AppointmentApptLoaMprLicenseModel)appointmentApptLoaMprLicenseModel.get(appointmentApptLoaMprLicenseModel.size() - 1);
				appointmentApptLoaMprLicenseModelObj.setMstrCompanyCodePagingKey(lastRecord.getMstrCompanyCode());
				appointmentApptLoaMprLicenseModelObj.setMstrAgentIdPagingKey(lastRecord.getMstrAgentId());
				appointmentApptLoaMprLicenseModelObj.setStateCodePagingKey(lastRecord.getStateCode());
				appointmentApptLoaMprLicenseModelObj.setStatCompanyCodePagingKey(lastRecord.getStatCompanyCode());
				appointmentApptLoaMprLicenseModelObj.setApptTypePagingKey(lastRecord.getApptType());
				appointmentApptLoaMprLicenseModelObj.setLoaCodePagingKey(lastRecord.getLoaCode());
				appointmentApptLoaMprLicenseModelObj.setApptLoaTermDatePagingKey(lastRecord.getApptLoaTermDate());
			} else if (page.equalsIgnoreCase(PREVIOUS_PAGE)) {
				AppointmentApptLoaMprLicenseModel firstRecord = (AppointmentApptLoaMprLicenseModel)appointmentApptLoaMprLicenseModel.get(0);
				appointmentApptLoaMprLicenseModelObj.setMstrCompanyCodePagingKey(firstRecord.getMstrCompanyCode());
				appointmentApptLoaMprLicenseModelObj.setMstrAgentIdPagingKey(firstRecord.getMstrAgentId());
				appointmentApptLoaMprLicenseModelObj.setStateCodePagingKey(firstRecord.getStateCode());
				appointmentApptLoaMprLicenseModelObj.setStatCompanyCodePagingKey(firstRecord.getStatCompanyCode());
				appointmentApptLoaMprLicenseModelObj.setApptTypePagingKey(firstRecord.getApptType());
				appointmentApptLoaMprLicenseModelObj.setLoaCodePagingKey(firstRecord.getLoaCode());
				appointmentApptLoaMprLicenseModelObj.setApptLoaTermDatePagingKey(firstRecord.getApptLoaTermDate());
			}
			appointmentApptLoaMprLicenseModel.clear();
		}
	}
	
	private String fetchMasterAgentIdByCompanyCodeAgentId(String agentId) {
		try {
			AprModel aprModel = (AprModel) getBean("aprModel");
			aprModel.setCompanyCode(((PPlusUserContext) getUserContext()).getCompanyCode());
			aprModel.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
			aprModel = ((DetailedSearchService) getService("detailedSearchService"))
					.inquireAPRByCompanyCodeAgentId(aprModel, getUserContext());
			if (aprModel != null && aprModel.getMstrAgentId() != null)
				return aprModel.getMstrAgentId();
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
	
	private String maskMasterAgentId(String typeOfData, String masterAgentId) {
		Method accessMethod = null;
		MaskingMetadata maskingMetadata = null;
		int fullLength = -1;
		
		if (typeOfData.equals("C")) {
			accessMethod = getMasterAgentIdAccessMethodForContend();
		} else if (typeOfData.equals("L")) {
			accessMethod = getMasterAgentIdAccessMethodForLicense();
		} else if (typeOfData.equals("A")) {
			accessMethod = getMasterAgentIdAccessMethodForAppointment();
		}
		
		if (accessMethod != null) {
			maskingMetadata = accessMethod.getAnnotation(MaskingMetadata.class);
			fullLength = accessMethod.getAnnotation(MetaData.class).size();
			if (fullLength < masterAgentId.trim().length())
				fullLength = masterAgentId.trim().length();
		}
		
		if (maskingMetadata != null && fullLength >= 0) {
			UserContext userContext = FacesUtils.getSessionData().getUserContext();
			SecurityManager secManager = userContext.getSecurityManager();
			if (secManager.isDataMaskingRequired(userContext, maskingMetadata.maskRole()))
				return MaskingHelper.maskStringValue(masterAgentId, maskingMetadata, fullLength);
		}
		return masterAgentId;
	}
	
	private Method getMasterAgentIdAccessMethodForContend() {
		Method accessMethod = null;
		try {
			accessMethod = ContedMprModelExtension.class.getDeclaredMethod("getMstrAgentId", (Class<?>[]) null);
		} catch (NoSuchMethodException | SecurityException e) {
			log.error("Unable to establish masterAgentId masking attributes for Conted; MasterAgentId will remain unmasked", e);
		}
		return accessMethod;
	}
	
	private Method getMasterAgentIdAccessMethodForLicense() {
		Method accessMethod = null;
		try {
			accessMethod = LicenseLicLoaMprModelExtension.class.getDeclaredMethod("getMstrAgentId", (Class<?>[]) null);
		} catch (NoSuchMethodException | SecurityException e) {
			log.error("Unable to establish masterAgentId masking attributes for License; MasterAgentId will remain unmasked", e);
		}
		return accessMethod;
	}
	
	private Method getMasterAgentIdAccessMethodForAppointment() {
		Method accessMethod = null;
		try {
			accessMethod = AppointmentApptLoaMprLicenseModelExtension.class.getDeclaredMethod("getMstrAgentId", (Class<?>[]) null);
		} catch (NoSuchMethodException | SecurityException e) {
			log.error("Unable to establish masterAgentId masking attributes for Appointment; MasterAgentId will remain unmasked", e);
		}
		return accessMethod;
	}
	
	public String exportAllRecords() {
		if (getReportType().equalsIgnoreCase("C")) {
			List<ContedMprModel> contedList = fetchContedData(true);
			if (contedList != null && contedList.size() > 0) {
				for (int i = 0; i < contedList.size(); i++) {
					updateContedRecord(contedList.get(i));
				}
			}
			createExcelSheetForContedData(contedList);
			
		} else if (getReportType().equalsIgnoreCase("L")) {
			List<LicenseLicLoaMprModel> licenseList = fetchLicenseData(true);
			if (licenseList != null && licenseList.size() > 0) {
				for (int i = 0; i < licenseList.size(); i++) {
					updateLicenseRecord(licenseList.get(i));
				}
			}
			createExcelSheetForLicenseData(licenseList);
			
		}  else if (getReportType().equalsIgnoreCase("A")) {
			List<AppointmentApptLoaMprLicenseModel> apptList = fetchAppointmentData(true);
			if (apptList != null && apptList.size() > 0) {
				for (int i = 0; i < apptList.size(); i++) {
					updateAppointmentRecord(apptList.get(i));
				}
			}
			createExcelSheetForAppointmentData(apptList);
		}
		return null;
	}

	@Override
	public String generateExcelFileToExportContedMprModelData() {
		createExcelSheetForContedData(getContedMprModelTableModel());
		return "success";
	}
	
	private void createExcelSheetForContedData(List<ContedMprModel> contedList) {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Continuity Education");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1, contedList);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Continuity Education Data.xlsx");
			workbook.write(os);
			os.flush();
			os.close();
			FacesContext.getCurrentInstance().responseComplete();
		} catch (IOException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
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
		columnNames.add("State");
		columnNames.add("Tax Id");
		columnNames.add("Producer Name");
		columnNames.add("NPN");
		columnNames.add("Product Training");
		columnNames.add("Effective Date");
		columnNames.add("Expiration Date");
		columnNames.add("Registration Status");
		columnNames.add("Submit Date");
		columnNames.add("Completion Date");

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
	private void addRowsInExcelSheet(Sheet sheet, int rowNum, List<ContedMprModel> contedMprList) {

		Row row = null;
		Cell cell = null;
		for (int i = 0; i < contedMprList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "StateCode", contedMprList.get(i).getStateCode()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ContedMprModel) contedMprList.get(i)).getMstrAgentId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ContedMprModel) contedMprList.get(i)).getAgentName());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ContedMprModel) contedMprList.get(i)).getNationalProdNo());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "ProductTraining", contedMprList.get(i).getProductTraining())
					.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(contedMprList.get(i).getCeuEffectiveDt()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(contedMprList.get(i).getCeuExpirationDt()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "RegistrationStatus", contedMprList.get(i).getRegistrationStatus())
					.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(contedMprList.get(i).getRegSubmitDate()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(contedMprList.get(i).getCourCompDate()));
		}
	}

	@Override
	public String generateExcelFileToExportAppointmentApptLoaMprLicenseModelData() {
		createExcelSheetForAppointmentData(getAppointmentApptLoaMprLicenseModelTableModel());
		return "success";
	}
	
	private void createExcelSheetForAppointmentData(List<AppointmentApptLoaMprLicenseModel> apptList) {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Appointment");
		addColumnsInApptExcelSheet(sheet, 0);
		addRowsInApptExcelSheet(sheet, 1, apptList);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Appointment Data.xlsx");
			workbook.write(os);
			os.flush();
			os.close();
			FacesContext.getCurrentInstance().responseComplete();
		} catch (IOException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}

	}
	
	/**
	 * Add columns in the excel sheet.
	 * 
	 * @param sheet
	 * @param rowNum
	 *            row number in which columns need to be added.
	 */
	private void addColumnsInApptExcelSheet(Sheet sheet, int rowNum) {
		List<String> columnNames = new ArrayList<String>();
		columnNames.add("State");
		columnNames.add("Tax Id");
		columnNames.add("Producer Name");
		columnNames.add("NPN");
		columnNames.add("Appointment Type");
		columnNames.add("Status");
		columnNames.add("LOA");
		columnNames.add("LOA Effective Date");
		columnNames.add("LOA Term Date");
		columnNames.add("Lic Ren Date");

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
	private void addRowsInApptExcelSheet(Sheet sheet, int rowNum, List<AppointmentApptLoaMprLicenseModel> appointmentMprList) {

		Row row = null;
		Cell cell = null;
		for (int i = 0; i < appointmentMprList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "StateCode", appointmentMprList.get(i).getStateCode())
					.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AppointmentApptLoaMprLicenseModel) appointmentMprList.get(i)).getMstrAgentId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AppointmentApptLoaMprLicenseModel) appointmentMprList.get(i)).getAgentName());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AppointmentApptLoaMprLicenseModel) appointmentMprList.get(i)).getNationalProdNo());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "LicenseType", appointmentMprList.get(i).getApptType())
					.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "LicenseStatus", appointmentMprList.get(i).getApptLoaStatus())
					.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(
					SelectHelper.getDisplayValue(getUserContext(), "LobCode", appointmentMprList.get(i).getLoaCode())
							.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(appointmentMprList.get(i).getApptLoaEffDate()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(appointmentMprList.get(i).getApptLoaTermDate()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(appointmentMprList.get(i).getLicExpirationDte()));
		}
	}
	
	@Override
	public String generateExcelFileToExportLicenseLicLoaMprModelData() {
		createExcelSheetForLicenseData(getLicenseLicLoaMprModelTableModel());

		return "success";
	}
	
	private void createExcelSheetForLicenseData(List<LicenseLicLoaMprModel> licenseList){
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("License");
		addColumnsInLicenseExcelSheet(sheet, 0);
		addRowsInLicenseExcelSheet(sheet, 1, licenseList);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "License Data.xlsx");
			workbook.write(os);
			os.flush();
			os.close();
			FacesContext.getCurrentInstance().responseComplete();
		} catch (IOException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
	}
	/**
	 * Add columns in the excel sheet.
	 * 
	 * @param sheet
	 * @param rowNum
	 *            row number in which columns need to be added.
	 */
	private void addColumnsInLicenseExcelSheet(Sheet sheet, int rowNum) {
		List<String> columnNames = new ArrayList<String>();
		columnNames.add("State");
		columnNames.add("Tax Id");
		columnNames.add("Producer Name");
		columnNames.add("NPN");
		columnNames.add("License Type");
		columnNames.add("License Number");
		columnNames.add("Status");
		columnNames.add("LOA");
		columnNames.add("Resident License");
		columnNames.add("LOA Eff. Date");
		columnNames.add("LOA Term. Date");
		columnNames.add("Lic Ren Date");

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
	private void addRowsInLicenseExcelSheet(Sheet sheet, int rowNum, List<LicenseLicLoaMprModel> licenseMprList) {

		Row row = null;
		Cell cell = null;
		for (int i = 0; i < licenseMprList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(
					SelectHelper.getDisplayValue(getUserContext(), "StateCode", licenseMprList.get(i).getStateCode())
							.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((LicenseLicLoaMprModel) licenseMprList.get(i)).getMstrAgentId());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((LicenseLicLoaMprModel) licenseMprList.get(i)).getAgentName());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((LicenseLicLoaMprModel) licenseMprList.get(i)).getNationalProdNo());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "LicenseType", licenseMprList.get(i).getLicenseType())
					.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((LicenseLicLoaMprModel) licenseMprList.get(i)).getLicenseNumber());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "LicenseStatus", licenseMprList.get(i).getLicenseLoaStatus())
					.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "LobCode", licenseMprList.get(i).getLicenseLoa()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((LicenseLicLoaMprModel) licenseMprList.get(i)).getResidentInd());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(licenseMprList.get(i).getLicLoaEffDt()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(licenseMprList.get(i).getLicLoaTermDt()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(licenseMprList.get(i).getLicExpirationDte()));
		}
	}
}