package com.csc.fsg.life.webapp.pplus.rules;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import org.primefaces.model.DualListModel;
import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.common.config.ApplicationEnvironmentBean;
import com.csc.fsg.life.common.config.CommonApplicationConfigBean;
import com.csc.fsg.life.dao.exceptions.BusinessObjectException;
import com.csc.fsg.life.pplus.arch.bo.Cycle1099TaxModel;
import com.csc.fsg.life.pplus.arch.bo.CycleABCExtractModel;
import com.csc.fsg.life.pplus.arch.bo.CycleCompExAccComLiabilityModel;
import com.csc.fsg.life.pplus.arch.bo.CycleParmModel;
import com.csc.fsg.life.pplus.arch.bo.CyclePendPayPurgeModel;
import com.csc.fsg.life.pplus.arch.bo.CycleYearRollOverModel;
import com.csc.fsg.life.pplus.arch.bo.CycleZeroCommDeleteModel;
import com.csc.fsg.life.pplus.arch.service.CycleControlsService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: ENH1301, PPLUSDEV-11490 */

public class CycleControlsCustomBackingBean extends CycleControlsBackingBean {

	private FacesErrorUtil errorUtil = null;
	private static final String OPERATION_ADD = "ADD";
	private static final String OPERATION_UPDATE = "UPDATE";
	private static final String OPERATION_CLONE = "CLONE";
	private String target = null;
	private String source = null;
	private String sourceIndex = null;
	private String targetIndex = null;
	private List<CycleParmModel> indexList = new ArrayList<CycleParmModel>();
	private List<CycleYearRollOverModel> originalRollOverList = new ArrayList<CycleYearRollOverModel>();
	private List<CycleYearRollOverModel> updatedRollOverList = new ArrayList<CycleYearRollOverModel>();
	private boolean  isRollOverListUpdated = false;
	private boolean isRollOverListAddedUpdated = false;
	private boolean isRollOverChecked = false;
	private boolean isUpdatedDeleted = true;
	private List<Cycle1099TaxModel> originalTaxReportList = new ArrayList<Cycle1099TaxModel>();
	private List<Cycle1099TaxModel> updatedTaxReportList = new ArrayList<Cycle1099TaxModel>();
	private boolean isTaxReportListUpdated = false;
	private boolean isTaxReportListAddedUpdated = false;
	private boolean isTaxReportChecked = false;
	private boolean isTaxReportUpdatedDeleted = true;
	private List<CycleABCExtractModel> originalAbcExtractList = new ArrayList<CycleABCExtractModel>();
	private List<CycleABCExtractModel> updatedAbcExtractList = new ArrayList<CycleABCExtractModel>();
	private boolean isAbcListUpdated = false;
	private boolean isAbcListAddedUpdated = false;
	private boolean isABCIndChecked = false;
	private boolean isUpdatedDeletedAbcRecord = true;
	private List<CycleCompExAccComLiabilityModel> originalExAcList = new ArrayList<CycleCompExAccComLiabilityModel>();
	private List<CycleCompExAccComLiabilityModel> updatedExActList = new ArrayList<CycleCompExAccComLiabilityModel>();
	private boolean isExAcListUpdated = false;
	private boolean isExAcListAddedUpdated = false;
	private boolean isExAcChecked = false;
	private boolean isExAcUpdatedDeleted = true;
	private List<CyclePendPayPurgeModel> originalPendPayPurgeList = new ArrayList<CyclePendPayPurgeModel>();
	private List<CyclePendPayPurgeModel> updatedPendPayPurgeList = new ArrayList<CyclePendPayPurgeModel>();
	private boolean isPendPayListUpdated = false;
	private boolean isPendPayListAddedUpdated = false;
	private boolean isPendingPayIndChecked = false;
	private boolean isUpdatedDeletedPendPayRecord = true;

	private boolean abcProductCodeDisabled = true;

	private boolean isZeroCommDeleteModalDialogModified;
	// private ArrayList<String> selectCompanyCode = new ArrayList<String>();
	// private ArrayList<String> companyCodeList = new ArrayList<String>();

	private boolean rollOverDateChange = false;
	private boolean taxReportDateChange = false;
	private boolean abcDateChange = false;
	private boolean liabilityDateChange = false;
	private boolean pendingPurgeDateChange = false;
	
	private boolean visitedRollover = false;
	private boolean visitedTaxReport = false;
	private boolean visitedAbc = false;
	private boolean visitedLiability = false;
	private boolean visitedPendingPurge = false;
	
	public CycleControlsCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.rules.CycleControlsCustom");
	}

	public void init() throws BusinessException {
		if (isInitialized()) {
			if (getOperation().equalsIgnoreCase("UPDATE") || getOperation().equalsIgnoreCase("CLONE")) {
				List<SelectItem> events = getCycleQualifierOptions();
				for (SelectItem selectedEvent : events) {
					if (getOperation().equalsIgnoreCase("UPDATE")) {
						if (selectedEvent.getLabel()
								.equalsIgnoreCase(getCycleParmModelSelectedObject().getCycleQualifier())) {
							setCycleQualifier(selectedEvent.getValue().toString());
						}
					} else if (getOperation().equalsIgnoreCase("CLONE")) {
						if (selectedEvent.getLabel().equalsIgnoreCase(getCycleQualifier())) {
							setCycleQualifier(selectedEvent.getValue().toString());
						}
					}
				}
				if (getOperation().equalsIgnoreCase("UPDATE") && getCycleQualifier().equals(""))
					setCycleQualifier(getCycleParmModelSelectedObject().getCycleQualifier());
				
			}
			return;
		}
		((PPlusUserContext) getUserContext()).clearContext();
		super.init();
		setCycleControlsIndex();
		abcProductCodeDualList = new DualListModel<String>();
		abcProductCodeDualList.getSource().add("");
		abcProductCodeDualList.getTarget().add("");
	}
	
	/**
	 * on cycle date change value for update
	 */
	public void cycleDateChange() {
		if (getOperation().equalsIgnoreCase("UPDATE") || getOperation().equalsIgnoreCase("CLONE")) {
			rollOverDateChange = true;
			taxReportDateChange = true;
			abcDateChange = true;
			liabilityDateChange = true;
			pendingPurgeDateChange = true;
		}
	}

	/**
	 * Sets CycleControls Index List box with the current records from the
	 * CYCLE_PARM Table
	 */
	@SuppressWarnings("unchecked")
	private void setCycleControlsIndex() {
		CycleParmModel cycleParmModel1 = (CycleParmModel) getBean("cycleParmModel");
		// cycleParmModel1.setMasterCompanyCode("TCC");
		setCycleParmModelSelectedRows("");
		try {
			this.cycleParmModel = getCycleControlsService().getCycleControlsData(getUserContext(), cycleParmModel1);
			if (cycleParmModel != null) {
				List<CycleParmModel> valuesBO = getCycleParmModel();
				for (int i = 0; i < valuesBO.size(); i++) {
					CycleParmModel cycleParm = valuesBO.get(i);
					List<SelectItem> sourceDBOptions = getSourceDBOptions();
					List<SelectItem> targetDBOptions = getTargetDBOptions();
					for (SelectItem selectedEvent : sourceDBOptions) {
						if (selectedEvent.getValue() != null
								&& selectedEvent.getValue().equals(cycleParm.getSourceDB())) {
							cycleParm.setSourceDB(selectedEvent.getLabel());
							break;
						}
					}
					for (SelectItem selectedEvent : targetDBOptions) {
						if (selectedEvent.getValue() != null
								&& selectedEvent.getValue().equals(cycleParm.getTargetDB())) {
							cycleParm.setTargetDB(selectedEvent.getLabel());
							break;
						}
					}
					cycleParm.setCycleQualifier(SelectHelper
							.getDisplayValue(getUserContext(), "CYCLEQUALIFIER", cycleParm.getCycleQualifier())
							.toUpperCase());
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
			FacesUtils.addErrorMessages(e);
		}
	}

	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void cycleParmModelSelectedRowChanged(ValueChangeEvent event)
			throws ServiceManagerException, BusinessException {
		if (event.getNewValue() != null && !event.getNewValue().toString().equals("")) {
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}

			if (getCycleParmModelSelectedObject() != null)
				populateDetailFields(getCycleParmModelSelectedObject());

			setOperation(OPERATION_UPDATE);
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "CycleControls");

			FacesContext.getCurrentInstance().renderResponse();
		}
	}

	/**
	 * Populate the data entry fields on the selection of particular row on the
	 * Cycle Controls List box
	 * 
	 * @param cycleParmModel
	 *            Model corresponding to the Table CYCLE_PARM
	 * @throws BusinessException 
	 * @throws DataAccessException 
	 */
	private void populateDetailFields(CycleParmModel model) throws DataAccessException, BusinessException {
		if (model.getActiveInd().equalsIgnoreCase("Y"))
			setActiveInd(true);
		else
			setActiveInd(false);

		List<SelectItem> events = getCycleQualifierOptions();
		for (SelectItem selectedEvent : events) {
			if (selectedEvent.getLabel().equalsIgnoreCase(model.getCycleQualifier())) {
				setCycleQualifier(selectedEvent.getValue().toString());
				sourceIndex = selectedEvent.getValue().toString();
				break;
			}
		}
		setCycleDate(model.getCycleDate());

		List<SelectItem> sourceDBOptions = getSourceDBOptions();
		for (SelectItem selectedEvent : sourceDBOptions) {
			if (selectedEvent.getValue() == null) {
				setSourceDB(null);
			} else if (selectedEvent.getLabel().equals(model.getSourceDB())) {
				setSourceDB(selectedEvent.getValue().toString());
				break;
			}
		}

		List<SelectItem> targetDBOptions = getTargetDBOptions();
		for (SelectItem selectedEvent : targetDBOptions) {
			if (selectedEvent.getValue() == null) {
				setTargetDB(null);
			} else if (selectedEvent.getLabel().equals(model.getTargetDB())) {
				setTargetDB(selectedEvent.getValue().toString());
				break;
			}
		}
		setCompRuleSource(model.getCompRuleSource());
		setAlmostAdminFile(model.getAlmostAdminFile());
		if (model.getPayInd().equalsIgnoreCase("Y"))
			setRunPayProcess(true);
		else
			setRunPayProcess(false);

		if (model.getRolloverInd().equalsIgnoreCase("Y")) {
			setRunRollOverProcess(true);
			isRollOverChecked = true;
		} else
			setRunRollOverProcess(false);

		if (model.getTax1099Ind().equalsIgnoreCase("Y")) {
			setRunTaxReportingProcess(true);
			isTaxReportChecked = true;
		} else
			setRunTaxReportingProcess(false);

		if (model.getAssetBasedCommInd().equalsIgnoreCase("Y")) {
			setRunAbcProcess(true);
			isABCIndChecked = true;
		} else
			setRunAbcProcess(false);

		if (model.getPendingPayPurgeInd().equalsIgnoreCase("Y")) {
			setRunPendingPayProcess(true);
			isPendingPayIndChecked = true;
		} else
			setRunPendingPayProcess(false);

		if (model.getAccuredCommOrLiabilityExp().equalsIgnoreCase("Y")) {
			setRunAccurredLiabilityExpense(true);
			isExAcChecked = true;
		} else
			setRunAccurredLiabilityExpense(false);

		if (model.getZeroCommDelInd().equalsIgnoreCase("Y")) {
			setRunZeroCommDelete(true);
			loadZeroComDelRecords(model);
		}
		else
			setRunZeroCommDelete(false);

	/*	if (model.getContEdConsolidInd().equalsIgnoreCase("Y"))
			setRunEducationCourse(true);
		else
			setRunEducationCourse(false);

		if (model.getContEdExtInd().equalsIgnoreCase("Y"))
			setRunEducationExtract(true);
		else
			setRunEducationExtract(false);

		if (model.getApptExtractInd().equalsIgnoreCase("Y"))
			setRunAppointmentExtract(true);
		else
			setRunAppointmentExtract(false);

		if (model.getBgCheckInd().equalsIgnoreCase("Y"))
			setRunBackgroundExtract(true);
		else
			setRunBackgroundExtract(false);*/

		setOriginatorCode(model.getLastChgOperator());
		setLastChangeDte(model.getLastChangeDte());
	}
	
	private void loadZeroComDelRecords(CycleParmModel model) throws DataAccessException, BusinessException{
		List<CycleZeroCommDeleteModel> modelList = getCycleControlsService().getZeroCommData(getUserContext(),
				sourceIndex);
		if (zeroCommCompanyCodes == null) {
			zeroCommCompanyCodes = new ArrayList<String>();
		} else {
			zeroCommCompanyCodes.clear();
		}
		if (modelList != null && modelList.size() > 0) {
			for (CycleZeroCommDeleteModel cyclezeroDelmod : modelList)
				zeroCommCompanyCodes.add(cyclezeroDelmod.getZeroCommCompanyCode());
		}
	}

	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws BusinessObjectException
	 */
	public String processSubmit() throws BusinessObjectException {

		if (validateData()) {
			boolean result = true;
			autoPopulateCycleDate();
			if (operation.equalsIgnoreCase(OPERATION_ADD))
				result = processMainAdd();
			else if (operation.equalsIgnoreCase(OPERATION_CLONE))
				result = processClone();
			else if (operation.equalsIgnoreCase(OPERATION_UPDATE))
				result = processUpdate();

			if (result) {
				setFieldChangeInd(false);
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("CycleControlsBackingBean");
			}
		}
		visitedRollover = false;
		visitedTaxReport = false;
		visitedAbc = false;
		visitedLiability = false;
		visitedPendingPurge = false;
		return "CycleControls";
	}
	
	private void autoPopulateCycleDate() {
		if (operation.equalsIgnoreCase(OPERATION_CLONE) || operation.equalsIgnoreCase(OPERATION_UPDATE)) {
			CycleParmModel selectedObject = getCycleParmModelSelectedObject();
			if (selectedObject.getRolloverInd().equalsIgnoreCase("Y") && rollOverDateChange) {
				getRollOverRecords();
				originalRollOverList = getCycleYearRollOverModelTableModel();
				for (CycleYearRollOverModel rolloverModel : originalRollOverList) {
					rolloverModel.setRolloverDate(getCycleDate());
				}
			}
			if (selectedObject.getTax1099Ind().equalsIgnoreCase("Y") && taxReportDateChange) {
				getTaxReportRecords();
				originalTaxReportList = getCycle1099TaxModelTableModel();
				for (Cycle1099TaxModel taxModel : originalTaxReportList) {
					taxModel.setTaxReportEndDate(getCycleDate());
				}
			}
			if (selectedObject.getAssetBasedCommInd().equalsIgnoreCase("Y") && abcDateChange) {
				getAbcExtractRecords();
				originalAbcExtractList = getCycleABCExtractModelTableModel();
				for (CycleABCExtractModel abcModel : originalAbcExtractList) {
					abcModel.setValuationEndDate(getCycleDate());
				}
			}
			if (selectedObject.getAccuredCommOrLiabilityExp().equalsIgnoreCase("Y") && liabilityDateChange) {
				getExAccLiabilityRecords();
				originalExAcList = getCycleCompExAccComLiabilityModelTableModel();
				for (CycleCompExAccComLiabilityModel liabilityModel : originalExAcList) {
					liabilityModel.setProcessDate(getCycleDate());
				}
			}
			if (selectedObject.getPendingPayPurgeInd().equalsIgnoreCase("Y") && pendingPurgeDateChange) {
				getPendingPayRecords();
				originalPendPayPurgeList = getCyclePendPayPurgeModelTableModel();
				for (CyclePendPayPurgeModel pendingPurgeModel : originalPendPayPurgeList) {
					pendingPurgeModel.setPurgeDate(getCycleDate());
				}
			}
			rollOverDateChange = false;
			taxReportDateChange = false;
			abcDateChange = false;
			liabilityDateChange = false;
			pendingPurgeDateChange = false;
		}
	}

	/**
	 * Set the page to perform Add operation
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processAddRecord() {

		setOperation(OPERATION_ADD);
		setCycleParmModelSelectedRows("");
		setActiveInd(false);
		setCycleQualifier(null);
		setCycleDate(null);
		setSourceDB("");
		setTargetDB("");
		setCompRuleSource("");
		setAlmostAdminFile("");
		setRunPayProcess(false);
		setRunRollOverProcess(false);
		setRunTaxReportingProcess(false);
		setRunAbcProcess(false);
		setRunPendingPayProcess(false);
		setRunAccurredLiabilityExpense(false);
		setRunZeroCommDelete(false);
		/*setRunEducationCourse(false);
		setRunEducationExtract(false);
		setRunAppointmentExtract(false);
		setRunBackgroundExtract(false);*/
		setOriginatorCode("");
		setLastChangeDte(null);
		setFieldChangeInd(false);
		cycleYearRollOverModel.clear();
		return "CycleControls";
	}

	public void processCloneRecord() {
		setOperation(OPERATION_CLONE);
		List<SelectItem> events = getCycleQualifierOptions();
		CycleParmModel selectedObject = getCycleParmModelSelectedObject();
		for (SelectItem selectedEvent : events) {
			if (selectedEvent.getLabel().equalsIgnoreCase(selectedObject.getCycleQualifier())) {
				setCycleQualifier(selectedEvent.getValue().toString());
				break;
			}
		}
	}

	/**
	 * validate the entered data
	 * 
	 * @return boolean
	 */
	private boolean validateData() {

		List<CycleParmModel> valuesBO = getCycleParmModel();
		for (int i = 0; i < valuesBO.size(); i++) {
			String cycleQualifierValue = null;
			CycleParmModel cycleParm = valuesBO.get(i);
			List<SelectItem> events = getCycleQualifierOptions();
			for (SelectItem selectedEvent : events) {
				if (selectedEvent.getLabel().equalsIgnoreCase(cycleParm.getCycleQualifier())) {
					cycleQualifierValue = selectedEvent.getValue().toString();
					break;
				}
			}
			if (getCycleQualifier().equalsIgnoreCase(cycleQualifierValue))
				FacesUtils.addErrorMessage(errorUtil.getMessage("same_cycl_qualifier"));
		}

		if (getOperation().equalsIgnoreCase(OPERATION_ADD) || getOperation().equalsIgnoreCase(OPERATION_CLONE)) {
			if (getCycleQualifier().trim().length() == 0) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("field_missing"));
				return false;
			}
		}

		if ((getSourceDB().equalsIgnoreCase("") && getSourceDB().isEmpty())
				|| getTargetDB().equalsIgnoreCase("") && getTargetDB().isEmpty()) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("field_missing"));
			return false;
		}

		if (getCompRuleSource().trim().length() == 0) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("field_missing"));
			return false;
		}

		if (FacesUtils.hasErrorMessages())
			return false;

		return true;
	}

	private boolean validateModalDialogsData(CycleParmModel cycleParmModel) {
		boolean result = true;
		if (cycleParmModel.getRolloverInd().equalsIgnoreCase("Y")
				&& (getCycleYearRollOverModel() == null || getCycleYearRollOverModel().isEmpty())) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("rollOver_record"));
			result = false;
		}
		if (cycleParmModel.getTax1099Ind().equalsIgnoreCase("Y")
				&& (getCycle1099TaxModel() == null || getCycle1099TaxModel().isEmpty())) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("taxreport_record"));
			result = false;
		}
		if (cycleParmModel.getAssetBasedCommInd().equalsIgnoreCase("Y")
				&& (getCycleABCExtractModel() == null || getCycleABCExtractModel().isEmpty())) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("abc_record"));
			result = false;
		}
		if (cycleParmModel.getPendingPayPurgeInd().equalsIgnoreCase("Y")
				&& (getCyclePendPayPurgeModel() == null || getCyclePendPayPurgeModel().isEmpty())) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("peanding_pay_record"));
			result = false;
		}
		if (cycleParmModel.getAccuredCommOrLiabilityExp().equalsIgnoreCase("Y")
				&& (getCycleCompExAccComLiabilityModel() == null || getCycleCompExAccComLiabilityModel().isEmpty())) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("liability_record"));
			result = false;
		}
		if (cycleParmModel.getZeroCommDelInd().equalsIgnoreCase("Y")
				&& (getZeroCommCompanyCodes() == null || getZeroCommCompanyCodes().isEmpty())) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("zero_comm_record"));
			result = false;
		}

		return result;
	}

	/**
	 * Execute Add new record process in the Table CYCLE_PARM
	 * 
	 * @return boolean to indicate whether Add process is successful or not
	 */
	private boolean processMainAdd() {
		boolean result = false;
		CycleParmModel cycleParmModel = (CycleParmModel) getBean("cycleParmModel");
		buildInputData(cycleParmModel);
		try {
			if (validateModalDialogsData(cycleParmModel)) {
				getCycleControlsService().addCycleControlsRecord(getUserContext(), cycleParmModel);
				if (cycleParmModel.getActiveInd().equalsIgnoreCase("Y")) {
					List<CycleParmModel> valuesBO = getCycleParmModelTableModel();
					indexList.addAll(valuesBO);
					updateActiveInd(cycleParmModel);
				}
				if (cycleParmModel.getRolloverInd().equalsIgnoreCase("Y")) {
					CycleYearRollOverModel batchYearModel = (CycleYearRollOverModel) getBean("cycleYearRollOverModel");
					// cycleYearRollOverModel.clear();
					if (cycleYearRollOverModel != null && cycleYearRollOverModel.size() > 0) {
						batchYearModel.setRollOverList(cycleYearRollOverModel);
						getCycleControlsService().addRollOverRecords(getUserContext(), batchYearModel);
						isUpdatedDeleted = false;
					}
				}
				if (cycleParmModel.getTax1099Ind().equalsIgnoreCase("Y")) {
					Cycle1099TaxModel taxReportModel = (Cycle1099TaxModel) getBean("cycle1099TaxModel");
					if (cycle1099TaxModel != null && cycle1099TaxModel.size() > 0) {
						taxReportModel.setTaxReportList(cycle1099TaxModel);
						getCycleControlsService().addTaxReportRecord(getUserContext(), taxReportModel);
						isTaxReportUpdatedDeleted = false;
					}
				}

				if (cycleParmModel.getAssetBasedCommInd().equalsIgnoreCase("Y")) {
					CycleABCExtractModel cycleAbcRecord = (CycleABCExtractModel) getBean("cycleABCExtractModel");
					if (cycleABCExtractModel != null) {
						for (int i = 0; i < cycleABCExtractModel.size(); i++) {
							cycleAbcRecord = (CycleABCExtractModel) getCycleABCExtractModel().get(i);
							cycleAbcRecord.setCycleQualifier(cycleParmModel.getCycleQualifier());
							getProductCodeCoreValue(cycleAbcRecord);
							getCycleControlsService().addAbcExtractRecord(getUserContext(), cycleAbcRecord);
							isUpdatedDeletedAbcRecord = false;
						}
					}

				}
				if (cycleParmModel.getAccuredCommOrLiabilityExp().equalsIgnoreCase("Y")) {
					CycleCompExAccComLiabilityModel compExAcModel = (CycleCompExAccComLiabilityModel) getBean(
							"cycleCompExAccComLiabilityModel");
					if (cycleCompExAccComLiabilityModel != null && cycleCompExAccComLiabilityModel.size() > 0) {
						compExAcModel.setLiabilityList(cycleCompExAccComLiabilityModel);
						getCycleControlsService().addCompExAccComLiabilityRecord(getUserContext(), compExAcModel);
						isExAcUpdatedDeleted = false;
					}
				}

				if (cycleParmModel.getPendingPayPurgeInd().equalsIgnoreCase("Y")) {
					CyclePendPayPurgeModel cyclePendPayModel = (CyclePendPayPurgeModel) getBean(
							"cyclePendPayPurgeModel");
					if (cyclePendPayPurgeModel != null) {
						for (int i = 0; i < cyclePendPayPurgeModel.size(); i++) {
							cyclePendPayModel = (CyclePendPayPurgeModel) getCyclePendPayPurgeModel().get(i);
							getCycleControlsService().addPendPayPurgeRecord(getUserContext(), cyclePendPayModel);
							isUpdatedDeletedPendPayRecord = false;
						}
					}

				}
				if (cycleParmModel.getZeroCommDelInd().equalsIgnoreCase("Y")) {
					CycleZeroCommDeleteModel zeroCommModel = (CycleZeroCommDeleteModel) getBean(
							"cycleZeroCommDeleteModel");
					if (getZeroCommCompanyCodes() != null && getZeroCommCompanyCodes().size() > 0) {
						zeroCommModel.setCycleQualifier(cycleParmModel.getCycleQualifier());
						zeroCommModel.setMasterCompanyCode(cycleParmModel.getMasterCompanyCode());
						for (String companyCode : getZeroCommCompanyCodes()) {
							zeroCommModel.setZeroCommCompanyCode(companyCode);
							getCycleControlsService().addZeroCommRecord(getUserContext(), zeroCommModel);
						}
						/*zeroCommModel.setZeroCommDeleteList(cycleZeroCommDeleteModel);
						getCycleControlsService().addZeroCommRecord(getUserContext(), zeroCommModel);*/
					}
				}
			} else {
				return false;
			}
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
			cycleParmModel = null;
		} catch (Exception e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			cycleParmModel = null;
		}
		if (cycleParmModel != null)
			result = true;

		indexList.clear();
		setRolloverOperation("");
		setTax1099Operation("");
		return result;
	}

	public void updateActiveInd(CycleParmModel cycleParmModel) {
		List<SelectItem> sourceDBOptions = getSourceDBOptions();
		for (SelectItem selectedEvent : sourceDBOptions) {
			if (selectedEvent.getValue() == null) {
				source = null;
			} else if (selectedEvent.getValue().equals(cycleParmModel.getSourceDB()))
				source = selectedEvent.getValue().toString();

			if (selectedEvent.getValue() == null) {
				target = null;
			} else if (selectedEvent.getValue().equals(cycleParmModel.getTargetDB()))
				target = selectedEvent.getValue().toString();
			if (source != null && target != null)
				break;
		}
		for (int i = 0; i < indexList.size(); i++) {
			sourceIndex = null;
			targetIndex = null;
			List<SelectItem> targetDBOptions = getTargetDBOptions();
			for (SelectItem selectedEvent : targetDBOptions) {
				CycleParmModel cycleParm = indexList.get(i);
				if (selectedEvent.getLabel() == null) {
					sourceIndex = null;
				} else if (selectedEvent.getLabel().equals(cycleParm.getSourceDB()))
					sourceIndex = selectedEvent.getValue().toString();

				if (selectedEvent.getLabel() == null) {
					targetIndex = null;
				} else if (selectedEvent.getLabel().equals(cycleParm.getTargetDB()))
					targetIndex = selectedEvent.getValue().toString();

				if (sourceIndex != null && targetIndex != null)
					break;
			}

			if (source != null && sourceIndex != null && target != null && targetIndex != null) {
				CycleParmModel cycleParm = indexList.get(i);
				if (sourceIndex.equalsIgnoreCase(source) && targetIndex.equalsIgnoreCase(target)) {
					if (cycleParmModel.getActiveInd().equalsIgnoreCase("Y")
							&& cycleParm.getActiveInd().equalsIgnoreCase("Y")) {
						List<SelectItem> events = getCycleQualifierOptions();
						for (SelectItem selectedEvent : events) {
							if (selectedEvent.getLabel().equalsIgnoreCase(cycleParm.getCycleQualifier())) {
								cycleParm.setCycleQualifier(selectedEvent.getValue().toString());
								break;
							}
						}
						if (!cycleParmModel.getCycleQualifier().equalsIgnoreCase(cycleParm.getCycleQualifier())) {
							cycleParm.setActiveInd("N");
						}
						cycleParm.setTargetDB(targetIndex);
						cycleParm.setSourceDB(sourceIndex);
						try {
							getCycleControlsService().updateActiveInd(getUserContext(), cycleParm);
						} catch (DataAccessException e) {
							if (e.getCause() instanceof SQLException) {
								String sqlState = ((SQLException) e.getCause()).getSQLState();
								FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
							} else {
								e.printStackTrace();
								FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
							}
						} catch (BusinessException e) {
							String message = "Error ocurred while processing: " + e.getMessage();
							FacesUtils.addInfoMessage(message);
						}
					}
				}
			}
		}
	}

	private boolean processClone() throws BusinessObjectException {
		boolean result = true;
		CycleParmModel cycleParmModel = (CycleParmModel) getBean("cycleParmModel");
		buildInputData(cycleParmModel);
		try {
			getCycleControlsService().addCycleControlsRecord(getUserContext(), cycleParmModel);
			if (cycleParmModel.getActiveInd().equalsIgnoreCase("Y")) {
				List<CycleParmModel> valuesBO = getCycleParmModelTableModel();
				indexList.addAll(valuesBO);
				updateActiveInd(cycleParmModel);
			}
			if (cycleParmModel.getRolloverInd().equalsIgnoreCase("Y")) {
				CycleYearRollOverModel batchYearModel = (CycleYearRollOverModel) getBean("cycleYearRollOverModel");
				if (originalRollOverList.size() == 0) {
					isUpdatedDeleted = true;
					getRollOverRecords();
					originalRollOverList.addAll(cycleYearRollOverModel);
				}
				if (originalRollOverList != null && originalRollOverList.size() > 0) {
					batchYearModel.setCycleQualifier(cycleParmModel.getCycleQualifier());
					getCycleControlsService().deleteRollOverRecordByCycleQualifier(getUserContext(),
							cycleParmModel.getCycleQualifier());
				}
				if (cycleYearRollOverModel != null && cycleYearRollOverModel.size() > 0) {
					List<CycleYearRollOverModel> cycleRollOverModelList = new ArrayList<CycleYearRollOverModel>();
					CycleYearRollOverModel batchYearModel1 = (CycleYearRollOverModel) getBean("cycleYearRollOverModel");
					for (int i = 0; i < cycleYearRollOverModel.size(); i++) {
						CycleYearRollOverModel model = (CycleYearRollOverModel) cycleYearRollOverModel.get(i);
						model.setCycleQualifier(cycleParmModel.getCycleQualifier());
						cycleRollOverModelList.add(model);

					}
					batchYearModel1.setRollOverList(cycleRollOverModelList);
					getCycleControlsService().addRollOverRecords(getUserContext(), batchYearModel1);
				} else {
					FacesUtils.addErrorMessage(errorUtil.getMessage("rollOver_record"));
					result = false;
				}
			} else if (cycleParmModel.getRolloverInd().equalsIgnoreCase("N")) {
				getRollOverRecords();
				if (cycleYearRollOverModel.size() > 0) {
					for (int i = 0; i < cycleYearRollOverModel.size(); i++) {
						CycleYearRollOverModel batchYearModel = (CycleYearRollOverModel) getBean(
								"cycleYearRollOverModel");
						batchYearModel = (CycleYearRollOverModel) cycleYearRollOverModel.get(i);
						batchYearModel.setCycleQualifier(cycleParmModel.getCycleQualifier());
						getCycleControlsService().deleteRollOverRecordByCycleQualifier(getUserContext(),
								batchYearModel.getCycleQualifier());
					}
				}
			}
			if (cycleParmModel.getTax1099Ind().equalsIgnoreCase("Y")) {
				Cycle1099TaxModel taxReportModel = (Cycle1099TaxModel) getBean("cycle1099TaxModel");
				if (originalTaxReportList.size() == 0) {
					isTaxReportUpdatedDeleted = true;
					getTaxReportRecords();
					originalTaxReportList = getCycle1099TaxModelTableModel();
				}

				if (originalTaxReportList != null && originalTaxReportList.size() > 0) {
					taxReportModel.setCycleQualifier(cycleParmModel.getCycleQualifier());
				/*	getCycleControlsService().deleteRollOverRecordByCycleQualifier(getUserContext(),
							taxReportModel.getCycleQualifier());*/
					getCycleControlsService().deleteTaxReportRecordsByCycleQualifier(getUserContext(),
							taxReportModel.getCycleQualifier());
				}

				if (cycle1099TaxModel != null && cycle1099TaxModel.size() > 0) {
					List<Cycle1099TaxModel> cycle1099TaxModelList = new ArrayList<Cycle1099TaxModel>();
					Cycle1099TaxModel taxReportModel1 = (Cycle1099TaxModel) getBean("cycle1099TaxModel");
					taxReportModel1.setCycleQualifier(cycleParmModel.getCycleQualifier());
					for (int i = 0; i < cycle1099TaxModel.size(); i++) {
						Cycle1099TaxModel model = (Cycle1099TaxModel) cycle1099TaxModel.get(i);
						model.setCycleQualifier(cycleParmModel.getCycleQualifier());
						cycle1099TaxModelList.add(model);
					}
					taxReportModel1.setTaxReportList(cycle1099TaxModelList);
					getCycleControlsService().addTaxReportRecord(getUserContext(), taxReportModel1);
				} else {
					FacesUtils.addErrorMessage(errorUtil.getMessage("taxreport_record"));
					result = false;
				}
			}

			else if (cycleParmModel.getTax1099Ind().equalsIgnoreCase("N")) {
				getTaxReportRecords();
				if (cycle1099TaxModel.size() > 0) {
					for (int i = 0; i < cycle1099TaxModel.size(); i++) {
						Cycle1099TaxModel taxReportModel = (Cycle1099TaxModel) getBean("cycle1099TaxModel");
						taxReportModel = (Cycle1099TaxModel) cycle1099TaxModel.get(i);
						taxReportModel.setCycleQualifier(cycleParmModel.getCycleQualifier());
						/*getCycleControlsService().deleteRollOverRecordByCycleQualifier(getUserContext(),
								taxReportModel.getCycleQualifier());*/
						getCycleControlsService().deleteTaxReportRecordsByCycleQualifier(getUserContext(),
								taxReportModel.getCycleQualifier());
					}
				}
			}

			if (cycleParmModel.getAssetBasedCommInd().equalsIgnoreCase("Y")) {
				CycleABCExtractModel abcExtractModel = (CycleABCExtractModel) getBean("cycleABCExtractModel");
				if (originalAbcExtractList.size() == 0) {
					isUpdatedDeletedAbcRecord = true;
					getAbcExtractRecords();
					originalAbcExtractList.addAll(getCycleABCExtractModelTableModel());
				}

				for (int i = 0; i < originalAbcExtractList.size(); i++) {
					abcExtractModel = originalAbcExtractList.get(i);
					abcExtractModel.setCycleQualifier(cycleParmModel.getCycleQualifier());
					List<SelectItem> events1 = getCycleQualifierOptions();
					for (SelectItem selectedEvent : events1) {
						if (selectedEvent.getLabel().equalsIgnoreCase(abcExtractModel.getCycleQualifier())) {
							abcExtractModel.setCycleQualifier(selectedEvent.getValue().toString());
							break;
						}
					}
					getCycleControlsService().deleteAbcExtractRecordByCycleQualifier(getUserContext(),
							abcExtractModel.getCycleQualifier());

				}

				if (cycleABCExtractModelTableModel != null && cycleABCExtractModelTableModel.size() > 0) {
					CycleABCExtractModel abcExtractModel1 = (CycleABCExtractModel) getBean("cycleABCExtractModel");
					for (int i = 0; i < cycleABCExtractModelTableModel.size(); i++) {
						abcExtractModel1 = (CycleABCExtractModel) cycleABCExtractModelTableModel.get(i);
						abcExtractModel1.setCycleQualifier(cycleParmModel.getCycleQualifier());
						getProductCodeCoreValue(abcExtractModel1);
						clearAbcDetailFields();
						getCycleControlsService().addAbcExtractRecord(getUserContext(), abcExtractModel1);

					}
				} else {
					FacesUtils.addErrorMessage(errorUtil.getMessage("abc_record"));
					result = false;
				}

			} else if (cycleParmModel.getAssetBasedCommInd().equalsIgnoreCase("N")) {
				getAbcExtractRecords();
				if (cycleABCExtractModel.size() > 0) {
					for (int i = 0; i < cycleABCExtractModel.size(); i++) {
						CycleABCExtractModel abcExtractModel = (CycleABCExtractModel) getBean("cycleABCExtractModel");
						abcExtractModel = (CycleABCExtractModel) cycleABCExtractModel.get(i);
						abcExtractModel.setCycleQualifier(cycleParmModel.getCycleQualifier());
						getCycleControlsService().deleteAbcExtractRecordByCycleQualifier(getUserContext(),
								abcExtractModel.getCycleQualifier());
					}
				}
			}
			if (cycleParmModel.getAccuredCommOrLiabilityExp().equalsIgnoreCase("Y")) {
				CycleCompExAccComLiabilityModel liabilityModel = (CycleCompExAccComLiabilityModel) getBean(
						"cycleCompExAccComLiabilityModel");
				if (originalExAcList.size() == 0) {
					isExAcUpdatedDeleted = true;
					getExAccLiabilityRecords();
					originalExAcList = getCycleCompExAccComLiabilityModelTableModel();
				}

				if (originalExAcList != null && originalExAcList.size() > 0) {
					liabilityModel.setCycleQualifier(cycleParmModel.getCycleQualifier());
					getCycleControlsService().deleteCompExAccComLiabilityRecordByCycleQualifier(getUserContext(),
							liabilityModel.getCycleQualifier());
				}

				if (cycleCompExAccComLiabilityModel != null && cycleCompExAccComLiabilityModel.size() > 0) {
					List<CycleCompExAccComLiabilityModel> liabilityModelList = new ArrayList<CycleCompExAccComLiabilityModel>();
					CycleCompExAccComLiabilityModel liabilityModel1 = (CycleCompExAccComLiabilityModel) getBean(
							"cycleCompExAccComLiabilityModel");
					liabilityModel1.setCycleQualifier(cycleParmModel.getCycleQualifier());
					for (int i = 0; i < cycleCompExAccComLiabilityModel.size(); i++) {
						CycleCompExAccComLiabilityModel model = (CycleCompExAccComLiabilityModel) cycleCompExAccComLiabilityModel
								.get(i);
						model.setCycleQualifier(cycleParmModel.getCycleQualifier());
						liabilityModelList.add(model);
					}
					liabilityModel1.setLiabilityList(cycleCompExAccComLiabilityModel);
					getCycleControlsService().addCompExAccComLiabilityRecord(getUserContext(), liabilityModel1);
				} else {
					FacesUtils.addErrorMessage(errorUtil.getMessage("liability_record"));
					result = false;
				}

			} else if (cycleParmModel.getAccuredCommOrLiabilityExp().equalsIgnoreCase("N")) {
				getExAccLiabilityRecords();
				if (cycleCompExAccComLiabilityModel.size() > 0) {
					for (int i = 0; i < cycleCompExAccComLiabilityModel.size(); i++) {
						CycleCompExAccComLiabilityModel liabilityModel = (CycleCompExAccComLiabilityModel) getBean(
								"cycleCompExAccComLiabilityModel");
						liabilityModel = (CycleCompExAccComLiabilityModel) cycleCompExAccComLiabilityModel.get(i);
						getCycleControlsService().deleteCompExAccComLiabilityRecordByCycleQualifier(getUserContext(),
								liabilityModel.getCycleQualifier());
					}
				}
			}
			if (cycleParmModel.getPendingPayPurgeInd().equalsIgnoreCase("Y")) {
				CyclePendPayPurgeModel cyclePendPayModel = (CyclePendPayPurgeModel) getBean("cyclePendPayPurgeModel");
				if (originalPendPayPurgeList.size() == 0) {
					isUpdatedDeletedPendPayRecord = true;
					getPendingPayRecords();
					originalPendPayPurgeList.addAll(cyclePendPayPurgeModel);
				}

				for (int i = 0; i < originalPendPayPurgeList.size(); i++) {
					cyclePendPayModel = originalPendPayPurgeList.get(i);
					cyclePendPayModel.setCycleQualifier(cycleParmModel.getCycleQualifier());
					getCycleControlsService().deletePendPayPurgeRecordByCycleQualifier(getUserContext(),
							cyclePendPayModel.getCycleQualifier());
				}

				if (cyclePendPayPurgeModel != null && cyclePendPayPurgeModel.size() > 0) {
					CyclePendPayPurgeModel cyclePendPayModel1 = (CyclePendPayPurgeModel) getBean(
							"cyclePendPayPurgeModel");
					for (int i = 0; i < cyclePendPayPurgeModel.size(); i++) {
						cyclePendPayModel1 = (CyclePendPayPurgeModel) cyclePendPayPurgeModel.get(i);
						cyclePendPayModel1.setCycleQualifier(cycleParmModel.getCycleQualifier());
						getCycleControlsService().addPendPayPurgeRecord(getUserContext(), cyclePendPayModel1);
					}
				} else {
					FacesUtils.addErrorMessage(errorUtil.getMessage("peanding_pay_record"));
					result = false;
				}

			} else if (cycleParmModel.getPendingPayPurgeInd().equalsIgnoreCase("N")) {
				getPendingPayRecords();
				if (cyclePendPayPurgeModel.size() > 0) {
					for (int i = 0; i < cyclePendPayPurgeModel.size(); i++) {
						CyclePendPayPurgeModel cyclePendPayModel = (CyclePendPayPurgeModel) getBean(
								"cyclePendPayPurgeModel");
						cyclePendPayModel = (CyclePendPayPurgeModel) cyclePendPayPurgeModel.get(i);
						cyclePendPayModel.setCycleQualifier(cycleParmModel.getCycleQualifier());
						getCycleControlsService().deletePendPayPurgeRecordByCycleQualifier(getUserContext(),
								cyclePendPayModel.getCycleQualifier());
					}
				}
			}
			if (cycleParmModel.getZeroCommDelInd().equalsIgnoreCase("Y")) {
				CycleZeroCommDeleteModel zeroCommModel = (CycleZeroCommDeleteModel) getBean("cycleZeroCommDeleteModel");
				zeroCommModel.setCycleQualifier(cycleParmModel.getCycleQualifier());
				zeroCommModel.setMasterCompanyCode(cycleParmModel.getMasterCompanyCode());
				if (zeroCommCompanyCodes != null && !zeroCommCompanyCodes.isEmpty()) {
					getCycleControlsService().deleteZeroCommRecordByCycleQualifier(getUserContext(),
							zeroCommModel.getCycleQualifier());
				}

				if (zeroCommCompanyCodes != null && !zeroCommCompanyCodes.isEmpty()) {
					for (String companyCode : zeroCommCompanyCodes) {
						zeroCommModel.setZeroCommCompanyCode(companyCode);
						getCycleControlsService().addZeroCommRecord(getUserContext(), zeroCommModel);
					}
				} else {
					FacesUtils.addErrorMessage(errorUtil.getMessage("zero_comm_record"));
					result = false;
				}

			} else if (cycleParmModel.getZeroCommDelInd().equalsIgnoreCase("N")) {
				CycleZeroCommDeleteModel zeroCommModel = (CycleZeroCommDeleteModel) getBean("cycleZeroCommDeleteModel");
				zeroCommModel.setCycleQualifier(cycleParmModel.getCycleQualifier());
				zeroCommModel.setMasterCompanyCode(cycleParmModel.getMasterCompanyCode());
				getCycleControlsService().deleteZeroCommRecordByCycleQualifier(getUserContext(),
						zeroCommModel.getCycleQualifier());

			}
			if (!result) {
				processDelete(cycleParmModel.getCycleQualifier());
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
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
		indexList.clear();
		return result;
	}
	

	/**
	 * Execute Update existing record process in the Table CYCLE_PARM
	 * 
	 * @return boolean to indicate whether Update process is successful or not
	 * @throws BusinessObjectException
	 * @throws BusinessException
	 */
	private boolean processUpdate() throws BusinessObjectException {
		CycleParmModel cycleParmModel = (CycleParmModel) getBean("cycleParmModel");
		boolean boolUpdate = true;
		CycleParmModel selectedObject = getCycleParmModelSelectedObject();
		buildInputData(cycleParmModel);
		List<SelectItem> events = getCycleQualifierOptions();
		for (SelectItem selectedEvent : events) {
			if (selectedEvent.getLabel().equalsIgnoreCase(selectedObject.getCycleQualifier())) {
				cycleParmModel.setCycleQualifier(selectedEvent.getValue().toString());
				break;
			} 
		}
		
		if (cycleParmModel.getCycleQualifier()!= null && cycleParmModel.getCycleQualifier().equalsIgnoreCase("")) {
			for (SelectItem selectedEvent : events) {
				if (selectedEvent.getValue().toString().equalsIgnoreCase(selectedObject.getCycleQualifier())) {
					cycleParmModel.setCycleQualifier(selectedEvent.getValue().toString());
					break;
				}
			}
		}
		try {
			getCycleControlsService().updateCycleControlsRecord(getUserContext(), cycleParmModel);
			if (cycleParmModel.getActiveInd().equalsIgnoreCase("Y")) {
				List<CycleParmModel> valuesBO = getCycleParmModelTableModel();
				indexList.addAll(valuesBO);
				updateActiveInd(cycleParmModel);
			}
			if (cycleParmModel.getRolloverInd().equalsIgnoreCase("Y")) {
				if (originalRollOverList.size() == 0) {
					isUpdatedDeleted = true;
					getRollOverRecords();
					originalRollOverList = getCycleYearRollOverModelTableModel();
				}

				if (originalRollOverList != null && originalRollOverList.size() > 0) {
					getCycleControlsService().deleteRollOverRecordByCycleQualifier(getUserContext(),
							originalRollOverList.get(0).getCycleQualifier().toUpperCase());
				}
				
				if (cycleYearRollOverModel != null && cycleYearRollOverModel.size() > 0) {
					CycleYearRollOverModel batchYearModel = (CycleYearRollOverModel) getBean("cycleYearRollOverModel");
					batchYearModel.setRollOverList(cycleYearRollOverModel);
					getCycleControlsService().addRollOverRecords(getUserContext(), batchYearModel);
				} else {
					FacesUtils.addErrorMessage(errorUtil.getMessage("rollOver_record"));
					boolUpdate = false;
				}

			} else if (cycleParmModel.getRolloverInd().equalsIgnoreCase("N")) {
				getRollOverRecords();
				if (cycleYearRollOverModel.size() > 0) {
					for (int i = 0; i < cycleYearRollOverModel.size(); i++) {
						CycleYearRollOverModel batchYearModel = (CycleYearRollOverModel) getBean(
								"cycleYearRollOverModel");
						batchYearModel = (CycleYearRollOverModel) cycleYearRollOverModel.get(i);
						List<SelectItem> events2 = getCycleQualifierOptions();
						for (SelectItem selectedEvent : events2) {
							if (selectedEvent.getLabel().equalsIgnoreCase(batchYearModel.getCycleQualifier())) {
								batchYearModel.setCycleQualifier(selectedEvent.getValue().toString());
								break;
							}
						}
						getCycleControlsService().deleteRollOverRecordByCycleQualifier(getUserContext(),
								batchYearModel.getCycleQualifier());
					}
				}
			}
			if (cycleParmModel.getTax1099Ind().equalsIgnoreCase("Y")) {
				Cycle1099TaxModel taxReportModel = (Cycle1099TaxModel) getBean("cycle1099TaxModel");
				if (originalTaxReportList.size() == 0) {
					isTaxReportUpdatedDeleted = true;
					getTaxReportRecords();
					originalTaxReportList = getCycle1099TaxModelTableModel();
				}
				if (cycle1099TaxModel != null && cycle1099TaxModel.size() > 0) {
					getCycleControlsService().deleteTaxReportRecordsByCycleQualifier(getUserContext(),
							originalTaxReportList.get(0).getCycleQualifier().toUpperCase());
				}

				if (cycle1099TaxModel != null && cycle1099TaxModel.size() > 0) {
					Cycle1099TaxModel taxReportList = (Cycle1099TaxModel) getBean("cycle1099TaxModel");
					taxReportList.setTaxReportList(cycle1099TaxModel);
					getCycleControlsService().addTaxReportRecord(getUserContext(), taxReportList);
				} else {
					FacesUtils.addErrorMessage(errorUtil.getMessage("taxreport_record"));
					boolUpdate = false;
				}

			} else if (cycleParmModel.getTax1099Ind().equalsIgnoreCase("N")) {
				getTaxReportRecords();
				if (cycle1099TaxModel.size() > 0) {
					for (int i = 0; i < cycle1099TaxModel.size(); i++) {
						Cycle1099TaxModel taxReportModel = (Cycle1099TaxModel) getBean("cycle1099TaxModel");
						taxReportModel = (Cycle1099TaxModel) cycle1099TaxModel.get(i);
						List<SelectItem> events2 = getCycleQualifierOptions();
						for (SelectItem selectedEvent : events2) {
							if (selectedEvent.getLabel().equalsIgnoreCase(taxReportModel.getCycleQualifier())) {
								taxReportModel.setCycleQualifier(selectedEvent.getValue().toString());
								break;
							}
						}
						getCycleControlsService().deleteTaxReportRecordsByCycleQualifier(getUserContext(),
								taxReportModel.getCycleQualifier());
					}
				}
			}

			if (cycleParmModel.getAssetBasedCommInd().equalsIgnoreCase("Y")) {
				CycleABCExtractModel abcExtractModel = (CycleABCExtractModel) getBean("cycleABCExtractModel");
				if (originalAbcExtractList.size() == 0) {
					isUpdatedDeletedAbcRecord = true;
					getAbcExtractRecords();
					originalAbcExtractList.addAll(getCycleABCExtractModelTableModel());
				}

				for (int i = 0; i < originalAbcExtractList.size(); i++) {
					abcExtractModel = originalAbcExtractList.get(i);
					List<SelectItem> events1 = getCycleQualifierOptions();
					for (SelectItem selectedEvent : events1) {
						if (selectedEvent.getLabel().equalsIgnoreCase(abcExtractModel.getCycleQualifier())) {
							abcExtractModel.setCycleQualifier(selectedEvent.getValue().toString());
							break;
						}
					}
					getCycleControlsService().deleteAbcExtractRecordByCycleQualifier(getUserContext(),
							abcExtractModel.getCycleQualifier());

				}

				if (cycleABCExtractModel != null && !cycleABCExtractModel.isEmpty()) {
					CycleABCExtractModel abcExtractModel1 = (CycleABCExtractModel) getBean("cycleABCExtractModel");
					for (int i = 0; i < cycleABCExtractModel.size(); i++) {
						abcExtractModel1 = (CycleABCExtractModel) cycleABCExtractModel.get(i);
						getProductCodeCoreValue(abcExtractModel1);
						clearAbcDetailFields();
						getCycleControlsService().addAbcExtractRecord(getUserContext(), abcExtractModel1);

					}
				} else {
					FacesUtils.addErrorMessage(errorUtil.getMessage("abc_record"));
					boolUpdate = false;
				}

			} else if (cycleParmModel.getAssetBasedCommInd().equalsIgnoreCase("N")) {
				getAbcExtractRecords();
				if (cycleABCExtractModel.size() > 0) {
					for (int i = 0; i < cycleABCExtractModel.size(); i++) {
						CycleABCExtractModel abcExtractModel = (CycleABCExtractModel) getBean("cycleABCExtractModel");
						abcExtractModel = (CycleABCExtractModel) cycleABCExtractModel.get(i);
						getCycleControlsService().deleteAbcExtractRecordByCycleQualifier(getUserContext(),
								abcExtractModel.getCycleQualifier());
					}
				}
			}
			if (cycleParmModel.getAccuredCommOrLiabilityExp().equalsIgnoreCase("Y")) {
				CycleCompExAccComLiabilityModel liabilityModel = (CycleCompExAccComLiabilityModel) getBean(
						"cycleCompExAccComLiabilityModel");
				if (originalExAcList.size() == 0) {
					isExAcUpdatedDeleted = true;
					getExAccLiabilityRecords();
					originalExAcList = getCycleCompExAccComLiabilityModelTableModel();
				}
				if (cycleCompExAccComLiabilityModel != null && cycleCompExAccComLiabilityModel.size() > 0) {
					getCycleControlsService().deleteCompExAccComLiabilityRecordByCycleQualifier(getUserContext(),
							originalExAcList.get(0).getCycleQualifier().toUpperCase());
				}
				if (cycleCompExAccComLiabilityModel != null && cycleCompExAccComLiabilityModel.size() > 0) {
					CycleCompExAccComLiabilityModel liabilityModel1 = (CycleCompExAccComLiabilityModel) getBean(
							"cycleCompExAccComLiabilityModel");
					liabilityModel1.setLiabilityList(cycleCompExAccComLiabilityModel);
					getCycleControlsService().addCompExAccComLiabilityRecord(getUserContext(), liabilityModel1);
				} else {
					FacesUtils.addErrorMessage(errorUtil.getMessage("liability_record"));
					boolUpdate = false;
				}

			} else if (cycleParmModel.getAccuredCommOrLiabilityExp().equalsIgnoreCase("N")) {
				getExAccLiabilityRecords();
				if (cycleCompExAccComLiabilityModel.size() > 0) {
					for (int i = 0; i < cycleCompExAccComLiabilityModel.size(); i++) {
						CycleCompExAccComLiabilityModel liabilityModel = (CycleCompExAccComLiabilityModel) getBean(
								"cycleCompExAccComLiabilityModel");
						liabilityModel = (CycleCompExAccComLiabilityModel) cycleCompExAccComLiabilityModel.get(i);
						List<SelectItem> events2 = getCycleQualifierOptions();
						for (SelectItem selectedEvent : events2) {
							if (selectedEvent.getLabel().equalsIgnoreCase(liabilityModel.getCycleQualifier())) {
								liabilityModel.setCycleQualifier(selectedEvent.getValue().toString());
								break;
							}
						}
						liabilityModel.setCycleQualifier(cycleParmModel.getCycleQualifier());
						getCycleControlsService().deleteCompExAccComLiabilityRecordByCycleQualifier(getUserContext(),
								liabilityModel.getCycleQualifier());
					}
				}
			}

			if (cycleParmModel.getPendingPayPurgeInd().equalsIgnoreCase("Y")) {
				CyclePendPayPurgeModel cyclePendPayModel = (CyclePendPayPurgeModel) getBean("cyclePendPayPurgeModel");
				if (originalPendPayPurgeList.size() == 0) {
					isUpdatedDeletedPendPayRecord = true;
					getPendingPayRecords();
					originalPendPayPurgeList.addAll(getCyclePendPayPurgeModelTableModel());
				}

				for (int i = 0; i < originalPendPayPurgeList.size(); i++) {
					cyclePendPayModel = originalPendPayPurgeList.get(i);
					getCycleControlsService().deletePendPayPurgeRecordByCycleQualifier(getUserContext(),
							cyclePendPayModel.getCycleQualifier());
				}

				if (cyclePendPayPurgeModel != null && !cyclePendPayPurgeModel.isEmpty()) {
					CyclePendPayPurgeModel cyclePendPayModel1 = (CyclePendPayPurgeModel) getBean(
							"cyclePendPayPurgeModel");
					for (int i = 0; i < cyclePendPayPurgeModel.size(); i++) {
						cyclePendPayModel1 = (CyclePendPayPurgeModel) cyclePendPayPurgeModel.get(i);
						getCycleControlsService().addPendPayPurgeRecord(getUserContext(), cyclePendPayModel1);
					}
				} else {
					FacesUtils.addErrorMessage(errorUtil.getMessage("peanding_pay_record"));
					boolUpdate = false;
				}

			} else if (cycleParmModel.getPendingPayPurgeInd().equalsIgnoreCase("N")) {
				getPendingPayRecords();
				if (cyclePendPayPurgeModel.size() > 0) {
					for (int i = 0; i < cyclePendPayPurgeModel.size(); i++) {
						CyclePendPayPurgeModel cyclePendPayModel = (CyclePendPayPurgeModel) getBean(
								"cyclePendPayPurgeModel");
						cyclePendPayModel = (CyclePendPayPurgeModel) cyclePendPayPurgeModel.get(i);
						List<SelectItem> events2 = getCycleQualifierOptions();
						for (SelectItem selectedEvent : events2) {
							if (selectedEvent.getLabel().equalsIgnoreCase(cyclePendPayModel.getCycleQualifier())) {
								cyclePendPayModel.setCycleQualifier(selectedEvent.getValue().toString());
								break;
							}
						}
						getCycleControlsService().deletePendPayPurgeRecordByCycleQualifier(getUserContext(),
								cyclePendPayModel.getCycleQualifier());
					}
				}
			}
			if (cycleParmModel.getZeroCommDelInd().equalsIgnoreCase("Y")) {
				CycleZeroCommDeleteModel zeroCommModel = (CycleZeroCommDeleteModel) getBean("cycleZeroCommDeleteModel");
				zeroCommModel.setCycleQualifier(cycleParmModel.getCycleQualifier());
				zeroCommModel.setMasterCompanyCode(cycleParmModel.getMasterCompanyCode());
				if (zeroCommCompanyCodes != null && !zeroCommCompanyCodes.isEmpty()) {
					getCycleControlsService().deleteZeroCommRecordByCycleQualifier(getUserContext(),
							zeroCommModel.getCycleQualifier());
				}

				if (zeroCommCompanyCodes != null && !zeroCommCompanyCodes.isEmpty()) {
					for (String companyCode : zeroCommCompanyCodes) {
						zeroCommModel.setZeroCommCompanyCode(companyCode);
						getCycleControlsService().addZeroCommRecord(getUserContext(), zeroCommModel);
					}
				} else {
					FacesUtils.addErrorMessage(errorUtil.getMessage("zero_comm_record"));
					boolUpdate = false;
				}

			} else if (cycleParmModel.getZeroCommDelInd().equalsIgnoreCase("N")) {
				CycleZeroCommDeleteModel zeroCommModel = (CycleZeroCommDeleteModel) getBean("cycleZeroCommDeleteModel");
				zeroCommModel.setCycleQualifier(cycleParmModel.getCycleQualifier());
				zeroCommModel.setMasterCompanyCode(cycleParmModel.getMasterCompanyCode());
				getCycleControlsService().deleteZeroCommRecordByCycleQualifier(getUserContext(),
						zeroCommModel.getCycleQualifier());
			}
		} catch (DataAccessException de) {
			if (de.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) de.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				de.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + de.getMessage());
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}
		indexList.clear();
		setRolloverOperation("");
		setTax1099Operation("");
		return boolUpdate;
	}

	public void getProductCodeCoreValue(CycleABCExtractModel abcExtractModel1) {
		List<SelectItem> s1 = new ArrayList<SelectItem>();
		s1.addAll(SelectHelper.setUpSelectItem(getUserContext(), "ProductCode"));
		Iterator<SelectItem> envItt = s1.iterator();
		while (envItt.hasNext()) {
			SelectItem key = envItt.next();
			String key1 = key.getValue().toString();
			String value = key.getLabel();
			if (abcExtractModel1.getProductCode1() != null) {
				if (abcExtractModel1.getProductCode1().equalsIgnoreCase(value)) {
					abcExtractModel1.setProductCode1(key1);
				}
			}
			if (abcExtractModel1.getProductCode2() != null) {
				if (abcExtractModel1.getProductCode2().equalsIgnoreCase(value)) {
					abcExtractModel1.setProductCode2(key1);
				}
			} else
				abcExtractModel1.setProductCode2("");

			if (abcExtractModel1.getProductCode3() != null) {
				if (abcExtractModel1.getProductCode3().equalsIgnoreCase(value)) {
					abcExtractModel1.setProductCode3(key1);
				}
			} else
				abcExtractModel1.setProductCode3("");

			if (abcExtractModel1.getProductCode4() != null) {
				if (abcExtractModel1.getProductCode4().equalsIgnoreCase(value)) {
					abcExtractModel1.setProductCode4(key1);
				}
			} else
				abcExtractModel1.setProductCode4("");

			if (abcExtractModel1.getProductCode5() != null) {
				if (abcExtractModel1.getProductCode5().equalsIgnoreCase(value)) {
					abcExtractModel1.setProductCode5(key1);
				}
			} else
				abcExtractModel1.setProductCode5("");

			if (abcExtractModel1.getProductCode6() != null) {
				if (abcExtractModel1.getProductCode6().equalsIgnoreCase(value)) {
					abcExtractModel1.setProductCode6(key1);
				}
			} else
				abcExtractModel1.setProductCode6("");

			if (abcExtractModel1.getProductCode7() != null) {
				if (abcExtractModel1.getProductCode7().equalsIgnoreCase(value)) {
					abcExtractModel1.setProductCode7(key1);
				}
			} else
				abcExtractModel1.setProductCode7("");

			if (abcExtractModel1.getProductCode8() != null) {
				if (abcExtractModel1.getProductCode8().equalsIgnoreCase(value)) {
					abcExtractModel1.setProductCode8(key1);
				}
			} else
				abcExtractModel1.setProductCode8("");

			if (abcExtractModel1.getProductCode9() != null) {
				if (abcExtractModel1.getProductCode9().equalsIgnoreCase(value)) {
					abcExtractModel1.setProductCode9(key1);
				}
			} else
				abcExtractModel1.setProductCode9("");

			if (abcExtractModel1.getProductCode10() != null) {
				if (abcExtractModel1.getProductCode10().equalsIgnoreCase(value)) {
					abcExtractModel1.setProductCode10(key1);
				}
			} else
				abcExtractModel1.setProductCode10("");

		}
	}

	public void getProductDisplayCoreValue(CycleABCExtractModel selectedObj) {
		List<SelectItem> s1 = new ArrayList<SelectItem>();
		s1.addAll(SelectHelper.setUpSelectItem(getUserContext(), "ProductCode"));
		Iterator<SelectItem> envItt = s1.iterator();
		while (envItt.hasNext()) {
			SelectItem key = envItt.next();
			String key1 = key.getValue().toString();
			String value = key.getLabel();
			if (selectedObj.getProductCode1() != null) {
				if (getAbcExtractOperation().equalsIgnoreCase("UPDATE")) {
					if (selectedObj.getProductCode1().equalsIgnoreCase(value)) {
						abcProductCodeDualList.getTarget().add(value);
						abcProductCodeDualList.getSource().remove(value);
					}
				} else {
					if (selectedObj.getProductCode1().equalsIgnoreCase(key1)) {
						abcProductCodeDualList.getTarget().add(value);
						abcProductCodeDualList.getSource().remove(value);
					}
				}

			}
			if (selectedObj.getProductCode2() != null) {
				if (getAbcExtractOperation().equalsIgnoreCase("UPDATE")) {

					if (selectedObj.getProductCode2().equalsIgnoreCase(value)) {
						abcProductCodeDualList.getTarget().add(value);
						abcProductCodeDualList.getSource().remove(value);
					}
				} else {
					if (selectedObj.getProductCode2().equalsIgnoreCase(key1)) {
						abcProductCodeDualList.getTarget().add(value);
						abcProductCodeDualList.getSource().remove(value);
					}
				}
			}
			if (selectedObj.getProductCode3() != null) {
				if (getAbcExtractOperation().equalsIgnoreCase("UPDATE")) {
					if (selectedObj.getProductCode3().equalsIgnoreCase(value)) {
						abcProductCodeDualList.getTarget().add(value);
						abcProductCodeDualList.getSource().remove(value);
					}
				} else {
					if (selectedObj.getProductCode3().equalsIgnoreCase(key1)) {
						abcProductCodeDualList.getTarget().add(value);
						abcProductCodeDualList.getSource().remove(value);
					}
				}
			}

			if (selectedObj.getProductCode4() != null) {
				if (getAbcExtractOperation().equalsIgnoreCase("UPDATE")) {
					if (selectedObj.getProductCode4().equalsIgnoreCase(value)) {
						abcProductCodeDualList.getTarget().add(value);
						abcProductCodeDualList.getSource().remove(value);
					}
				} else {
					if (selectedObj.getProductCode4().equalsIgnoreCase(key1)) {
						abcProductCodeDualList.getTarget().add(value);
						abcProductCodeDualList.getSource().remove(value);
					}
				}
			}
			if (selectedObj.getProductCode5() != null) {
				if (getAbcExtractOperation().equalsIgnoreCase("UPDATE")) {
					if (selectedObj.getProductCode5().equalsIgnoreCase(value)) {
						abcProductCodeDualList.getTarget().add(value);
						abcProductCodeDualList.getSource().remove(value);
					}
				} else {
					if (selectedObj.getProductCode5().equalsIgnoreCase(key1)) {
						abcProductCodeDualList.getTarget().add(value);
						abcProductCodeDualList.getSource().remove(value);
					}
				}
			}
			if (selectedObj.getProductCode6() != null) {
				if (getAbcExtractOperation().equalsIgnoreCase("UPDATE")) {
					if (selectedObj.getProductCode6().equalsIgnoreCase(value)) {
						abcProductCodeDualList.getTarget().add(value);
						abcProductCodeDualList.getSource().remove(value);
					}
				} else {
					if (selectedObj.getProductCode6().equalsIgnoreCase(key1)) {
						abcProductCodeDualList.getTarget().add(value);
						abcProductCodeDualList.getSource().remove(value);
					}
				}
			}
			if (selectedObj.getProductCode7() != null) {
				if (getAbcExtractOperation().equalsIgnoreCase("UPDATE")) {
					if (selectedObj.getProductCode7().equalsIgnoreCase(value)) {
						abcProductCodeDualList.getTarget().add(value);
						abcProductCodeDualList.getSource().remove(value);
					}
				} else {
					if (selectedObj.getProductCode7().equalsIgnoreCase(key1)) {
						abcProductCodeDualList.getTarget().add(value);
						abcProductCodeDualList.getSource().remove(value);
					}
				}
			}
			if (selectedObj.getProductCode8() != null) {
				if (getAbcExtractOperation().equalsIgnoreCase("UPDATE")) {
					if (selectedObj.getProductCode8().equalsIgnoreCase(value)) {
						abcProductCodeDualList.getTarget().add(value);
						abcProductCodeDualList.getSource().remove(value);
					}
				} else {
					if (selectedObj.getProductCode8().equalsIgnoreCase(key1)) {
						abcProductCodeDualList.getTarget().add(value);
						abcProductCodeDualList.getSource().remove(value);
					}
				}
			}
			if (selectedObj.getProductCode9() != null) {
				if (getAbcExtractOperation().equalsIgnoreCase("UPDATE")) {
					if (selectedObj.getProductCode9().equalsIgnoreCase(value)) {
						abcProductCodeDualList.getTarget().add(value);
						abcProductCodeDualList.getSource().remove(value);
					}
				} else {
					if (selectedObj.getProductCode9().equalsIgnoreCase(key1)) {
						abcProductCodeDualList.getTarget().add(value);
						abcProductCodeDualList.getSource().remove(value);
					}
				}
			}
			if (selectedObj.getProductCode10() != null) {
				if (getAbcExtractOperation().equalsIgnoreCase("UPDATE")) {
					if (selectedObj.getProductCode10().equalsIgnoreCase(value)) {
						abcProductCodeDualList.getTarget().add(value);
						abcProductCodeDualList.getSource().remove(value);
					}
				} else {
					if (selectedObj.getProductCode10().equalsIgnoreCase(key1)) {
						abcProductCodeDualList.getTarget().add(value);
						abcProductCodeDualList.getSource().remove(value);
					}
				}
			}
		}
	}

	/**
	 * Respond to a click on the <em>Delete</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processDelete() {
		try {
			getCycleControlsService().deleteRollOverRecordByCycleQualifier(getUserContext(), sourceIndex);
			getCycleControlsService().deleteTaxReportRecordsByCycleQualifier(getUserContext(), sourceIndex);
			getCycleControlsService().deleteAbcExtractRecordByCycleQualifier(getUserContext(), sourceIndex);
			getCycleControlsService().deleteCompExAccComLiabilityRecordByCycleQualifier(getUserContext(), sourceIndex);
			getCycleControlsService().deletePendPayPurgeRecordByCycleQualifier(getUserContext(), sourceIndex);
			getCycleControlsService().deleteZeroCommRecordByCycleQualifier(getUserContext(), sourceIndex);
			getCycleControlsService().deleteCycleControlsRecord(getUserContext(), sourceIndex);
			setOperation("");
			setRolloverOperation("");
			setTax1099Operation("");
			setLiabilityOperation("");
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("CycleControlsBackingBean");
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
		sourceIndex = null;
		return "CycleControls";
	}
	
	public void processDelete(String cycleQualifier) {
		try {
			getCycleControlsService().deleteRollOverRecordByCycleQualifier(getUserContext(), cycleQualifier);
			getCycleControlsService().deleteTaxReportRecordsByCycleQualifier(getUserContext(), cycleQualifier);
			getCycleControlsService().deleteAbcExtractRecordByCycleQualifier(getUserContext(), cycleQualifier);
			getCycleControlsService().deleteCompExAccComLiabilityRecordByCycleQualifier(getUserContext(), cycleQualifier);
			getCycleControlsService().deletePendPayPurgeRecordByCycleQualifier(getUserContext(), cycleQualifier);
			getCycleControlsService().deleteZeroCommRecordByCycleQualifier(getUserContext(), cycleQualifier);
			getCycleControlsService().deleteCycleControlsRecord(getUserContext(), cycleQualifier);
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
	}

	/**
	 * Build the input data to be added/updated to the Table CYCLE_PARM
	 * 
	 */
	private void buildInputData(CycleParmModel cycleParmModel) {
		cycleParmModel.setCycleQualifier(getCycleQualifier());

		if (getActiveInd())
			cycleParmModel.setActiveInd("Y");
		else
			cycleParmModel.setActiveInd("N");

		cycleParmModel.setCycleDate(getCycleDate());
		cycleParmModel.setSourceDB(getSourceDB());
		cycleParmModel.setTargetDB(getTargetDB());
		cycleParmModel.setCompRuleSource(getCompRuleSource());
		cycleParmModel.setAlmostAdminFile(getAlmostAdminFile());
		if (getRunPayProcess())
			cycleParmModel.setPayInd("Y");
		else
			cycleParmModel.setPayInd("N");

		if (getRunRollOverProcess())
			cycleParmModel.setRolloverInd("Y");
		else
			cycleParmModel.setRolloverInd("N");

		if (getRunTaxReportingProcess())
			cycleParmModel.setTax1099Ind("Y");
		else
			cycleParmModel.setTax1099Ind("N");

		if (getRunAbcProcess())
			cycleParmModel.setAssetBasedCommInd("Y");
		else
			cycleParmModel.setAssetBasedCommInd("N");

		if (getRunPendingPayProcess())
			cycleParmModel.setPendingPayPurgeInd("Y");
		else
			cycleParmModel.setPendingPayPurgeInd("N");

		if (getRunAccurredLiabilityExpense())
			cycleParmModel.setAccuredCommOrLiabilityExp("Y");
		else
			cycleParmModel.setAccuredCommOrLiabilityExp("N");

		if (getRunZeroCommDelete())
			cycleParmModel.setZeroCommDelInd("Y");
		else
			cycleParmModel.setZeroCommDelInd("N");

		/*if (getRunEducationCourse())
			cycleParmModel.setContEdConsolidInd("Y");
		else
			cycleParmModel.setContEdConsolidInd("N");

		if (getRunEducationExtract())
			cycleParmModel.setContEdExtInd("Y");
		else
			cycleParmModel.setContEdExtInd("N");

		if (getRunAppointmentExtract())
			cycleParmModel.setApptExtractInd("Y");
		else
			cycleParmModel.setApptExtractInd("N");

		if (getRunBackgroundExtract())
			cycleParmModel.setBgCheckInd("Y");
		else
			cycleParmModel.setBgCheckInd("N");*/

		cycleParmModel.setLastChangeDte(new Date());
		cycleParmModel.setLastChgOperator(((PPlusUserContext) getUserContext()).getUserId().toUpperCase());
		cycleParmModel.setMasterCompanyCode("TCC");
	}

	@Override
	public List<SelectItem> getSourceDBOptions() {
		return getAllEnvironments();
	}

	@Override
	public List<SelectItem> getTargetDBOptions() {
		return getAllEnvironments();
	}

	private List<SelectItem> getAllEnvironments() {
		List<SelectItem> envOptions = new ArrayList<SelectItem>();
		List<String> envOptions1 = new ArrayList<String>();
		CommonApplicationConfigBean appContext = (CommonApplicationConfigBean) getBean("AppConfigContext");
		Map<String, ApplicationEnvironmentBean> environments = appContext.getEnvironments();
		Set<String> finalDatabaseIds = new HashSet<String>();
		Iterator<String> envItt = environments.keySet().iterator();
		while (envItt.hasNext()) {
			String key = envItt.next();
			ApplicationEnvironmentBean value = environments.get(key);
			if (value.getDataBaseId() != null && value.getDataBaseId().trim().length() > 0) {
				key = value.getDataBaseId() + ":"+ key;
			} else 
				key = key + ":"+ key;
			
			finalDatabaseIds.add(key);
		}
		finalDatabaseIds.add(null);
		envOptions1.addAll(finalDatabaseIds);
		envOptions1.sort(Comparator.nullsFirst(Comparator.naturalOrder()));
		String display = null;
		ApplicationEnvironmentBean value1 = null;
		for (String key1 : envOptions1) {
			if (key1 == null) {
				display = null;
				envOptions.add(new SelectItem(key1, display));
			} else {
				String keys[] = key1.split(":");
				value1 = environments.get(keys[1]);
				display = value1.getDisplayName();
				envOptions.add(new SelectItem(keys[0], display));
			}
		}
		return envOptions;
	}

	/**
	 * Respond to a click on the <em>Cancel</em> button. Reset the page to its
	 * initial state
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("CycleControlsBackingBean");
		return "CycleControls";
	}

	@SuppressWarnings("unchecked")
	public String showRollOverParameterModalDialog() throws BusinessObjectException {
		if (validateData())
			setIsRollOverParametersDialogVisible(true);
		else
			return "CycleControls";

		if (getRunRollOverProcess())
			isRollOverChecked = true;

		clearRollOverDetailFields();
		setCycleYearRollOverModelSelectedRows("");
		isRollOverListUpdated = false;
		getRollOverRecords();
		if (getRolloverOperation() != null && getRolloverOperation().trim().equals("")) {
			originalRollOverList = getCycleYearRollOverModelTableModel();
			if ((getOperation().equalsIgnoreCase("CLONE") || getOperation().equalsIgnoreCase("UPDATE"))
					&& (rollOverDateChange || visitedRollover)) {
				for (CycleYearRollOverModel rolloverModel : originalRollOverList) {
					rolloverModel.setRolloverDate(getCycleDate());
					visitedRollover = true;
				}
			}
		}
		setFieldChangeInd(false);
		isRollOverChecked = false;
		rollOverDateChange = false;
		return "CycleControls";
	}

	public String getRollOverRecords() {
		CycleYearRollOverModel batchYearModel = (CycleYearRollOverModel) getBean("cycleYearRollOverModel");
		setCycleYearRollOverModelSelectedRows("");
		if (isRollOverChecked
				&& (getOperation().equalsIgnoreCase("UPDATE") || getOperation().equalsIgnoreCase("CLONE"))) {
			if (isUpdatedDeleted) {
				batchYearModel.setMasterCompanyCode(getCycleParmModelSelectedObject().getMasterCompanyCode());
				List<SelectItem> events = getCycleQualifierOptions();
				for (SelectItem selectedEvent : events) {
					String cyc = getCycleParmModelSelectedObject().getCycleQualifier();
					if (getOperation().equalsIgnoreCase("UPDATE")) {
						if (selectedEvent.getValue().toString().equalsIgnoreCase(cyc)) {
							batchYearModel.setCycleQualifier(selectedEvent.getValue().toString());
							break;
						}
					} else if (getOperation().equalsIgnoreCase("CLONE")) {
						if (selectedEvent.getValue().toString().equalsIgnoreCase(cyc)) {
							batchYearModel.setCycleQualifier(selectedEvent.getValue().toString());
							//batchYearModel.setRolloverDate(getCycleDate());
							break;
						}
					} 
				}
				if ((getOperation().equalsIgnoreCase("CLONE") || getOperation().equalsIgnoreCase("UPDATE"))
						&& batchYearModel.getCycleQualifier() == null) {
					for (SelectItem selectedEvent : events) {
						String cyc = getCycleParmModelSelectedObject().getCycleQualifier();
						if (selectedEvent.getLabel().equalsIgnoreCase(cyc)) {
							batchYearModel.setCycleQualifier(selectedEvent.getValue().toString());
							break;
						}
					}
				}

				try {
					cycleYearRollOverModel = getCycleControlsService().getRollOverData(getUserContext(),
							batchYearModel);
					
					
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
			}
		}
		return "cycleYearRollOverModel";
	}

	public String addRollOverRecord() throws BusinessObjectException {
		clearRollOverDetailFields();
		setRolloverOperation("ADD");
		setCycleYearRollOverModelSelectedRows("");
		setRunDate(getCycleDate());
		return "CycleControls";
	}

	@SuppressWarnings("unchecked")
	public String updateRollOverRecord() throws BusinessObjectException {
		CycleYearRollOverModel batchYearModel = (CycleYearRollOverModel) getBean("cycleYearRollOverModel");
		String rowIndex = null;
		if (getRolloverOperation() != null && getRolloverOperation().equalsIgnoreCase("UPDATE")) {
			rowIndex = parseSelectedTableRowIds(getCycleYearRollOverModelSelectedRows());
		}

		if (getRolloverOperation() != null && getRolloverOperation().equalsIgnoreCase("ADD")) {
			if (getCompanyCode() != null && !getCompanyCode().trim().equals(""))
				batchYearModel.setCompanyCode(getCompanyCode());

			if (getRunDate() != null)
				batchYearModel.setRolloverDate(getRunDate());

			batchYearModel.setMasterCompanyCode("TCC");
			if (getCycleQualifier().length() == 0) {
				batchYearModel.setCycleQualifier(getCycleParmModelSelectedObject().getCycleQualifier());
				List<SelectItem> events = getCycleQualifierOptions();
				for (SelectItem selectedEvent : events) {
					if (selectedEvent.getLabel().equalsIgnoreCase(batchYearModel.getCycleQualifier())) {
						batchYearModel.setCycleQualifier(selectedEvent.getValue().toString());
						break;
					}
				}
			} else
				batchYearModel.setCycleQualifier(getCycleQualifier());

			if (!validateRollOverData(batchYearModel, rowIndex)) {
				return "CycleControls";
			} else {
				try {
					getCycleYearRollOverModel().add(batchYearModel);
					isRollOverListUpdated = true;
					isUpdatedDeleted = false;
				} catch (ArrayIndexOutOfBoundsException e) {
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				} catch (Exception e) {
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
			}
		} else if (getRolloverOperation() != null && getRolloverOperation().equalsIgnoreCase("UPDATE")) {
			if (getRunDate() != null)
				batchYearModel.setRolloverDate(getRunDate());
			else {
				FacesUtils.addErrorMessage(errorUtil.getMessage("field_missing"));
				return "failure";
			}

			batchYearModel.setMasterCompanyCode("TCC");
			batchYearModel.setCycleQualifier(getCycleYearRollOverModelSelectedObject().getCycleQualifier());
			batchYearModel.setCompanyCode(getCycleYearRollOverModelSelectedObject().getCompanyCode());
			try {
				getCycleYearRollOverModel().remove(new Integer(rowIndex).intValue());
				getCycleYearRollOverModel().add(new Integer(rowIndex).intValue(), batchYearModel);
				isRollOverListUpdated = true;
				isUpdatedDeleted = false;
			} catch (Exception e) {
				baseErrorUtil.addBundleMessage("table_overflow");
				return "failure";
			}
		}

		clearRollOverDetailFields();
		setCycleYearRollOverModelSelectedRows("");
		setRolloverOperation("");
		setDeleteOperation("N");
		visitedRollover = false;
		return "CycleControls";

	}

	private boolean validateRollOverData(CycleYearRollOverModel batchYearModel, String rowIndex) {

		if (batchYearModel.getCompanyCode() == null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("field_missing"));
			return false;
		}

		if (getCycleYearRollOverModelTableModel() != null) {
			List<CycleYearRollOverModel> rolloverList = getCycleYearRollOverModelTableModel();

			for (int i = 0; i < rolloverList.size(); i++) {
				if (batchYearModel.getCompanyCode().equalsIgnoreCase(rolloverList.get(i).getCompanyCode())) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("same_cycl_qualifier"));
					return false;
				}
			}
		}

		if (batchYearModel.getRolloverDate() == null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("field_missing"));
			return false;
		}

		return true;
	}

	public void cycleYearRollOverModelSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (event.getNewValue() != null && event.getNewValue().toString().trim().length() > 0) {
			CycleYearRollOverModel selectedObj = getCycleYearRollOverModelSelectedObject();

			if (selectedObj != null) {
				setCompanyCode(selectedObj.getCompanyCode());
				setRunDate(selectedObj.getRolloverDate());
				setRolloverOperation("UPDATE");
				setDeleteOperation("Y");
			}
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "CycleControls");
			FacesContext.getCurrentInstance().renderResponse();
		}
	}

	public String deleteRollOverRecord() throws BusinessObjectException {

		String rowIndex = parseSelectedTableRowIds(getCycleYearRollOverModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_record"));
			FacesUtils.getCurrentViewId();
		}
		cycleYearRollOverModel.remove(new Integer(rowIndex).intValue());
		clearRollOverDetailFields();
		setRolloverOperation("DELETE");
		setDeleteOperation("N");
		isRollOverListUpdated = true;
		isUpdatedDeleted = false;
		setFieldChangeInd(true);
		getCycleYearRollOverModelTableComponent().setFirst(0);
		;
		setCycleYearRollOverModelSelectedRows("");
		return "CycleControls";

	}

	public String submitModalDialog() throws BusinessObjectException {
		if (getIsRollOverParametersDialogVisible()) {
			setIsRollOverParametersDialogVisible(false);
			if (isRollOverListUpdated) {
				updatedRollOverList.clear();
				updatedRollOverList.addAll(getCycleYearRollOverModel());
			}
			setComponentsToRerender(":mainform");
			setCycleYearRollOverModelSelectedRows("");
			setFieldChangeInd(true);
			isRollOverListAddedUpdated = true;
		}
		if (getIsTaxReportParametersDialogVisible()) {
			setIsTaxReportParametersDialogVisible(false);
			if (isTaxReportListUpdated) {
				updatedTaxReportList.clear();
				updatedTaxReportList.addAll(getCycle1099TaxModel());
			}
			setComponentsToRerender(":mainform");
			setCycle1099TaxModelSelectedRows("");
			setFieldChangeInd(true);
			isTaxReportListAddedUpdated = true;
		}
		if (getIsAbcParametersDialogVisible()) {
			setIsAbcParametersDialogVisible(false);
			if (isAbcListUpdated) {
				updatedAbcExtractList.clear();
				updatedAbcExtractList.addAll(getCycleABCExtractModel());
			}
			setComponentsToRerender(":mainform");
			setCycleABCExtractModelSelectedRows("");
			setFieldChangeInd(true);
			isAbcListAddedUpdated = true;
		}
		if (getIsEcAcLiabilityParametersDialogVisible()) {
			setIsEcAcLiabilityParametersDialogVisible(false);
			if (isExAcListUpdated) {
				updatedExActList.clear();
				updatedExActList.addAll(getCycleYearRollOverModel());
			}
			setComponentsToRerender(":mainform");
			setCycleCompExAccComLiabilityModelSelectedRows("");
			setFieldChangeInd(true);
			isExAcListAddedUpdated = true;
		}

		if (getIsPendPayParametersDialogVisible()) {
			setIsPendPayParametersDialogVisible(false);
			if (isPendPayListUpdated) {
				updatedPendPayPurgeList.clear();
				updatedPendPayPurgeList.addAll(getCyclePendPayPurgeModel());
			}
			setComponentsToRerender(":mainform");
			setCyclePendPayPurgeModelSelectedRows("");
			setFieldChangeInd(true);
			isPendPayListAddedUpdated = true;
		}
		if (getIsZeroCommDeleteParametersDialogVisible()) {
			if (zeroCommCompanyCodeValidate()) {
				setIsZeroCommDeleteParametersDialogVisible(false);
				isZeroCommDeleteModalDialogModified = true;
				setFieldChangeInd(true);
			}
			setComponentsToRerender(":mainform");
		}
		return "CycleControls";
	}

	public String cancelModalDialog() {
		if (getIsRollOverParametersDialogVisible()) {
			setIsRollOverParametersDialogVisible(false);
			if ((isRollOverListUpdated && isRollOverListAddedUpdated) ||  (!isRollOverListUpdated && isRollOverListAddedUpdated)) {
				getCycleYearRollOverModel().clear();
				getCycleYearRollOverModel().addAll(updatedRollOverList);
			} else if (isRollOverListUpdated && !isRollOverListAddedUpdated) {
				getCycleYearRollOverModel().clear();
				getCycleYearRollOverModel().addAll(originalRollOverList);
			}
			setFieldChangeInd(true);
			setCycleYearRollOverModelSelectedRows("");
			//isUpdatedDeleted = true;
			isRollOverListAddedUpdated = false;
		}
		if (getIsTaxReportParametersDialogVisible()) {
			setIsTaxReportParametersDialogVisible(false);
			if (isTaxReportListUpdated && isTaxReportListAddedUpdated) {
				getCycle1099TaxModel().clear();
				getCycle1099TaxModel().addAll(updatedTaxReportList);
			} else if (isTaxReportListUpdated && !isTaxReportListAddedUpdated) {
				getCycle1099TaxModel().clear();
				getCycle1099TaxModel().addAll(originalTaxReportList);
			}
			setFieldChangeInd(true);
			setCycle1099TaxModelSelectedRows("");
			isTaxReportListAddedUpdated = false;
		}

		if (getIsAbcParametersDialogVisible()) {
			setIsAbcParametersDialogVisible(false);
			if (isAbcListUpdated && isAbcListAddedUpdated) {
				getCycleABCExtractModel().clear();
				getCycleABCExtractModel().addAll(updatedAbcExtractList);
			} else if (isAbcListUpdated && !isAbcListAddedUpdated) {
				getCycleABCExtractModel().clear();
				getCycleABCExtractModel().addAll(originalAbcExtractList);
			}
			setFieldChangeInd(true);
			setCycleABCExtractModelSelectedRows("");
			isAbcListAddedUpdated = false;
		}
		if (getIsEcAcLiabilityParametersDialogVisible()) {
			setIsEcAcLiabilityParametersDialogVisible(false);
			if (isExAcListUpdated && isExAcListAddedUpdated) {
				getCycleCompExAccComLiabilityModel().clear();
				getCycleCompExAccComLiabilityModel().addAll(updatedExActList);
			} else if (isExAcListUpdated && !isExAcListAddedUpdated) {
				getCycleCompExAccComLiabilityModel().clear();
				getCycleCompExAccComLiabilityModel().addAll(originalExAcList);
			}
			setFieldChangeInd(true);
			setCycleCompExAccComLiabilityModelSelectedRows("");
			isExAcListAddedUpdated = false;
		}

		if (getIsPendPayParametersDialogVisible()) {
			setIsPendPayParametersDialogVisible(false);
			if (isPendPayListUpdated && isPendPayListAddedUpdated) {
				getCyclePendPayPurgeModel().clear();
				getCyclePendPayPurgeModel().addAll(updatedPendPayPurgeList);
			} else if (isPendPayListUpdated && !isPendPayListAddedUpdated) {
				getCyclePendPayPurgeModel().clear();
				getCyclePendPayPurgeModel().addAll(originalPendPayPurgeList);
			}
			setFieldChangeInd(true);
			setCyclePendPayPurgeModelSelectedRows("");
			isPendPayListAddedUpdated = false;
		}

		if (getIsZeroCommDeleteParametersDialogVisible()) {
			setIsZeroCommDeleteParametersDialogVisible(false);
			// if(getZeroCommCompanyCodes()!=null )
			setFieldChangeInd(true);
		}
		return "CycleControls";
	}

	public void clearRollOverDetailFields() throws BusinessObjectException {
		setCompanyCode("");
		setRunDate(null);
	}

	public String showTaxReportParameterModalDailog() throws BusinessObjectException {
		if (validateData())
			setIsTaxReportParametersDialogVisible(true);
		else
			return "CycleControls";

		clearTaxReportDetailFields();
		setCycle1099TaxModelSelectedRows("");
		isTaxReportListUpdated = false;
		getTaxReportRecords();
		if (getTax1099Operation() != null && getTax1099Operation().trim().equals("")) {
			originalTaxReportList = getCycle1099TaxModelTableModel();
			if ((getOperation().equalsIgnoreCase("CLONE")||getOperation().equalsIgnoreCase("UPDATE")) 
					&& (taxReportDateChange || visitedTaxReport)) {
				for (Cycle1099TaxModel taxModel : originalTaxReportList) {
					taxModel.setTaxReportEndDate(getCycleDate());
					visitedTaxReport = true;
				}
			}
		}
		setFieldChangeInd(false);
		isTaxReportChecked = false;
		taxReportDateChange = false;
		return "CycleControls";
	}

	public String getTaxReportRecords() {
		Cycle1099TaxModel taxReportModel = (Cycle1099TaxModel) getBean("cycle1099TaxModel");
		setCycle1099TaxModelSelectedRows("");
		if (isTaxReportChecked
				&& (getOperation().equalsIgnoreCase("UPDATE") || getOperation().equalsIgnoreCase("CLONE"))) {
			if (isTaxReportUpdatedDeleted) {
				taxReportModel.setMasterCompanycode(getCycleParmModelSelectedObject().getMasterCompanyCode());
				List<SelectItem> events = getCycleQualifierOptions();
				for (SelectItem selectedEvent : events) {
					if (getOperation().equalsIgnoreCase("UPDATE")) {
						if (selectedEvent.getValue().toString()
								.equalsIgnoreCase(getCycleParmModelSelectedObject().getCycleQualifier())) {
							taxReportModel.setCycleQualifier(selectedEvent.getValue().toString());
							break;
						}
					} else if (getOperation().equalsIgnoreCase("CLONE")) {
						if (selectedEvent.getValue().toString()
								.equalsIgnoreCase(getCycleParmModelSelectedObject().getCycleQualifier())) {
							taxReportModel.setCycleQualifier(selectedEvent.getValue().toString());
							break;
						}
					}
				}
				if ((getOperation().equalsIgnoreCase("CLONE") || getOperation().equalsIgnoreCase("UPDATE"))
						&& taxReportModel.getCycleQualifier() == null) {
					for (SelectItem selectedEvent : events) {
						String cyc = getCycleParmModelSelectedObject().getCycleQualifier();
						if (selectedEvent.getLabel().equalsIgnoreCase(cyc)) {
							taxReportModel.setCycleQualifier(selectedEvent.getValue().toString());
							break;
						}
					}
				}
				try {
					cycle1099TaxModel = getCycleControlsService().getTaxReportData(getUserContext(), taxReportModel);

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
			}
		}
		return "cycle1099TaxModel";

	}

	public String addTaxRecord() throws BusinessObjectException {
		clearTaxReportDetailFields();
		setTax1099Operation("ADD");
		setCycle1099TaxModelSelectedRows("");
		setTaxReportEndDate(getCycleDate());
		return "CycleControls";
	}

	@SuppressWarnings("unchecked")
	public String updateTaxRecord() throws BusinessObjectException {
		Cycle1099TaxModel taxReportModel = (Cycle1099TaxModel) getBean("cycle1099TaxModel");
		String rowIndex = null;
		if (getTax1099Operation() != null && getTax1099Operation().equalsIgnoreCase("UPDATE")) {
			rowIndex = parseSelectedTableRowIds(getCycle1099TaxModelSelectedRows());
		}

		if (getTax1099Operation() != null && getTax1099Operation().equalsIgnoreCase("ADD")) {
			if (getCompanyCd() != null && !getCompanyCd().trim().equals(""))
				taxReportModel.setCompanyCd(getCompanyCd());

			if (getTaxReportEndDate() != null)
				taxReportModel.setTaxReportEndDate(getCycleDate());

			taxReportModel.setMasterCompanycode("TCC");

			if (getCycleQualifier().length() == 0) {
				taxReportModel.setCycleQualifier(getCycleParmModelSelectedObject().getCycleQualifier());
				List<SelectItem> events = getCycleQualifierOptions();
				for (SelectItem selectedEvent : events) {
					if (selectedEvent.getLabel().equalsIgnoreCase(taxReportModel.getCycleQualifier())) {
						taxReportModel.setCycleQualifier(selectedEvent.getValue().toString());
						break;
					}
				}
			} else
				taxReportModel.setCycleQualifier(getCycleQualifier());

			buildInputTaxData(taxReportModel);
			if (!validateTaxReportData(taxReportModel, rowIndex)) {
				return "CycleControls";
			} else {
				try {
					getCycle1099TaxModel().add(taxReportModel);
					isTaxReportListUpdated = true;
					isTaxReportUpdatedDeleted = false;
				} catch (ArrayIndexOutOfBoundsException e) {
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				} catch (Exception e) {
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
			}
		} else if (getTax1099Operation() != null && getTax1099Operation().equalsIgnoreCase("UPDATE")) {
			if (getTaxReportEndDate() != null)
				taxReportModel.setTaxReportEndDate(getTaxReportEndDate());
			else {
				FacesUtils.addErrorMessage(errorUtil.getMessage("field_missing"));
				return "failure";
			}

			taxReportModel.setMasterCompanycode("TCC");
			taxReportModel.setCycleQualifier(getCycle1099TaxModelSelectedObject().getCycleQualifier());
			buildInputTaxData(taxReportModel);
			try {
				getCycle1099TaxModel().remove(new Integer(rowIndex).intValue());
				getCycle1099TaxModel().add(new Integer(rowIndex).intValue(), taxReportModel);
				isTaxReportListUpdated = true;
				isTaxReportUpdatedDeleted = false;
			} catch (Exception e) {
				baseErrorUtil.addBundleMessage("table_overflow");
				return "failure";
			}
		}

		clearTaxReportDetailFields();
		setCycle1099TaxModelSelectedRows("");
		/*setTax1099Operation("UPDATE");*/
		setTax1099Operation("");
		setDeleteOperation("N");
		visitedTaxReport = false;
		return "CycleControls";

	}

	private boolean validateTaxReportData(Cycle1099TaxModel taxReportModel, String rowIndex) {

		if (taxReportModel.getCompanyCd() == null || taxReportModel.getCompanyCd().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("field_missing"));
			return false;
		}

		if (getCycle1099TaxModelTableModel() != null) {
			List<Cycle1099TaxModel> taxList = getCycle1099TaxModelTableModel();

			for (int i = 0; i < taxList.size(); i++) {
				if (taxReportModel.getCompanyCd().equalsIgnoreCase(taxList.get(i).getCompanyCd())) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("same_cycl_qualifier"));
					return false;
				}
			}
		}
		if (taxReportModel.getTaxReportEndDate() == null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("field_missing"));
			return false;
		}

		return true;
	}

	public void cycle1099TaxModelSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (event.getNewValue() != null && event.getNewValue().toString().trim().length() > 0) {
			if (getCycle1099TaxModelSelectedObject() != null) {
				populateTax1099DetailFields(getCycle1099TaxModelSelectedObject());
				setTax1099Operation("UPDATE");
				setDeleteOperation("Y");
			}
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "CycleControls");
			FacesContext.getCurrentInstance().renderResponse();
		}
	}

	public String deleteTaxRecord() throws BusinessObjectException {
		String rowIndex = parseSelectedTableRowIds(getCycle1099TaxModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_record"));
			FacesUtils.getCurrentViewId();
		}
		cycle1099TaxModel.remove(new Integer(rowIndex).intValue());
		clearTaxReportDetailFields();
		/*setTax1099Operation("DELETE");*/
		setTax1099Operation("");
		setDeleteOperation("N");
		isTaxReportListUpdated = true;
		isTaxReportUpdatedDeleted = false;
		setFieldChangeInd(true);
		getCycle1099TaxModelTableComponent().setFirst(0);
		setCycle1099TaxModelSelectedRows("");
		return "CycleControls";
	}

	public void clearTaxReportDetailFields() {
		setCompanyCd("");
		setTaxReportEndDate(null);
		setExtractReportInd("");
		setTransactionCode("");
		setProductCodes("");
		setControlDate(null);
		setSycFileCode("");
		setExtractW2(false);
		setExtractW2G(false);
		setExtract1024S(false);
		setPrint1099IForm(false);
		setPrint1099ITape(false);
		setPrint1099MForm(false);
		setPrint1099MTape(false);
		setPrint1099RForm(false);
		setPrint1099RTape(false);
		setPrint5498Form(false);
		setPrint5498Tape(false);
		setProcessFromDate(null);
		setProcessToDate(null);
		setTaxYear("");
		setCombineInd("");
		setPayerCntrlNum("");
		setServBureauInd(false);
		setTestCorrectInd("");
		setTransactionInd("");
		setWithHoldDateInd("");
		setTransmitterName("");
		setTransmitterId("");
		setTransmitterCode("");
		setTransmitterAddr("");
		setTransmitterCity("");
		setTransmitterState("");
		setTransmitterZip("");
		setFilerReturnName("");
		setFilerReturnAddr("");
		setFilerReturnCity("");
		setFilerReturnState("");
		setFilerReturnZip("");
	}

	private void buildInputTaxData(Cycle1099TaxModel taxModel) {
		//taxModel.setCycleQualifier(getCycleQualifier());
		taxModel.setCompanyCd(getCompanyCd());
		// taxModel.setTaxReportEndDate(getTaxReportEndDate()!= null
		// ?getTaxReportEndDate() : new Date());
		taxModel.setTaxReportEndDate(getTaxReportEndDate());
		taxModel.setExtractReportInd(getExtractReportInd());
		taxModel.setTransactionCode(getTransactionCode().toUpperCase());
		taxModel.setProductCodes(getProductCodes());
		taxModel.setControlDate(getControlDate() != null ? getControlDate() : new Date());
		taxModel.setSycFileCode(getSycFileCode());
		if (getExtractW2())
			taxModel.setExtractW2("Y");
		else
			taxModel.setExtractW2("N");

		if (getExtractW2G())
			taxModel.setExtractW2G("Y");
		else
			taxModel.setExtractW2G("N");

		if (getExtract1024S())
			taxModel.setExtract1024S("Y");
		else
			taxModel.setExtract1024S("N");

		if (getPrint1099IForm())
			taxModel.setPrint1099IForm("Y");
		else
			taxModel.setPrint1099IForm("N");

		if (getPrint1099ITape())
			taxModel.setPrint1099ITape("Y");
		else
			taxModel.setPrint1099ITape("N");

		if (getPrint1099MForm())
			taxModel.setPrint1099MForm("Y");
		else
			taxModel.setPrint1099MForm("N");

		if (getPrint1099MTape())
			taxModel.setPrint1099MTape("Y");
		else
			taxModel.setPrint1099MTape("N");

		if (getPrint1099RForm())
			taxModel.setPrint1099RForm("Y");
		else
			taxModel.setPrint1099RForm("N");

		if (getPrint1099RTape())
			taxModel.setPrint1099RTape("Y");
		else
			taxModel.setPrint1099RTape("N");

		if (getPrint5498Form())
			taxModel.setPrint5498Form("Y");
		else
			taxModel.setPrint5498Form("N");

		if (getPrint5498Tape())
			taxModel.setPrint5498Tape("Y");
		else
			taxModel.setPrint5498Tape("N");

		taxModel.setProcessFromDate(getProcessFromDate() != null ? getProcessFromDate() : new Date());
		taxModel.setProcessToDate(getProcessToDate() != null ? getProcessToDate() : new Date());
		taxModel.setTaxYear(getTaxYear());
		taxModel.setCombineInd(getCombineInd());
		taxModel.setPayerCntrlNum("VTG1");
		if (getServBureauInd())
			taxModel.setServBureauInd("1");
		else
			taxModel.setServBureauInd(" ");
		taxModel.setTestCorrectInd(getTestCorrectInd());
		taxModel.setTransactionInd(getTransactionInd());
		taxModel.setWithHoldDateInd(getWithHoldDateInd());
		taxModel.setTransmitterName(getTransmitterName());
		taxModel.setTransmitterId(getTransmitterId());
		taxModel.setTransmitterCode("CODE1");
		taxModel.setTransmitterAddr(getTransmitterAddr());
		taxModel.setTransmitterCity(getTransmitterCity());
		taxModel.setTransmitterState(getTransmitterState());
		taxModel.setTransmitterZip(getTransmitterZip());
		taxModel.setFilerReturnName(getFilerReturnName());
		taxModel.setFilerReturnAddr(getFilerReturnAddr());
		taxModel.setFilerReturnCity(getFilerReturnCity());
		taxModel.setFilerReturnState(getFilerReturnState());
		taxModel.setFilerReturnZip(getFilerReturnZip());
	}

	private void populateTax1099DetailFields(Cycle1099TaxModel model) {
		setCompanyCd(model.getCompanyCd());
		setTaxReportEndDate(model.getTaxReportEndDate());
		setExtractReportInd(model.getExtractReportInd());
		setTransactionCode(model.getTransactionCode());
		setProductCodes(model.getProductCodes());
		setControlDate(model.getControlDate());
		setSycFileCode(model.getSycFileCode());
		if (model.getExtractW2().equalsIgnoreCase("Y"))
			setExtractW2(true);
		else
			setExtractW2(false);

		if (model.getExtractW2G().equalsIgnoreCase("Y"))
			setExtractW2G(true);
		else
			setExtractW2G(false);

		if (model.getExtract1024S().equalsIgnoreCase("Y"))
			setExtract1024S(true);
		else
			setExtract1024S(false);

		if (model.getPrint1099IForm().equalsIgnoreCase("Y"))
			setPrint1099IForm(true);
		else
			setPrint1099IForm(false);

		if (model.getPrint1099ITape().equalsIgnoreCase("Y"))
			setPrint1099ITape(true);
		else
			setPrint1099ITape(false);

		if (model.getPrint1099MForm().equalsIgnoreCase("Y"))
			setPrint1099MForm(true);
		else
			setPrint1099MForm(false);

		if (model.getPrint1099MTape().equalsIgnoreCase("Y"))
			setPrint1099MTape(true);
		else
			setPrint1099MTape(false);

		if (model.getPrint1099RForm().equalsIgnoreCase("Y"))
			setPrint1099RForm(true);
		else
			setPrint1099RForm(false);

		if (model.getPrint1099RTape().equalsIgnoreCase("Y"))
			setPrint1099RTape(true);
		else
			setPrint1099RTape(false);

		if (model.getPrint5498Form().equalsIgnoreCase("Y"))
			setPrint5498Form(true);
		else
			setPrint5498Form(false);

		if (model.getPrint5498Tape().equalsIgnoreCase("Y"))
			setPrint5498Tape(true);
		else
			setPrint5498Tape(false);

		setProcessFromDate(model.getProcessFromDate());
		setProcessToDate(model.getProcessToDate());
		setTaxYear(model.getTaxYear());
		setCombineInd(model.getCombineInd());
		setPayerCntrlNum(model.getPayerCntrlNum());
		if (model.getServBureauInd().equalsIgnoreCase("1"))
			setServBureauInd(true);
		else
			setServBureauInd(false);
		setTestCorrectInd(model.getTestCorrectInd());
		setTransactionInd(model.getTransactionInd());
		setWithHoldDateInd(model.getWithHoldDateInd());
		setTransmitterName(model.getTransmitterName());
		setTransmitterId(model.getTransmitterId());
		setTransmitterCode(model.getTransmitterCode());
		setTransmitterAddr(model.getTransmitterAddr());
		setTransmitterCity(getTransmitterCity());
		setTransmitterState(model.getTransmitterState());
		setTransmitterZip(model.getTransmitterZip());
		setFilerReturnName(model.getFilerReturnName());
		setFilerReturnAddr(model.getFilerReturnAddr());
		setFilerReturnCity(model.getFilerReturnCity());
		setFilerReturnState(model.getFilerReturnState());
		setFilerReturnZip(model.getFilerReturnZip());

	}

	public String showABCParameterModalDialog() throws BusinessObjectException {
		if (validateData())
			setIsAbcParametersDialogVisible(true);
		else
			return "CycleControls";

		abcProductCodeDualList = new DualListModel<String>();
		getAbcProductList();
		clearAbcDetailFields();
		setCycleABCExtractModelSelectedRows("");
		if (getRunAbcProcess())
			isABCIndChecked = true;

		isAbcListUpdated = false;
		getAbcExtractRecords();
		if (getAbcExtractOperation() != null && getAbcExtractOperation().trim().equals("")) {
			originalAbcExtractList.addAll(getCycleABCExtractModelTableModel());
			if ((getOperation().equalsIgnoreCase("CLONE")||getOperation().equalsIgnoreCase("UPDATE")) 
					&& (abcDateChange || visitedAbc)) {
				for (CycleABCExtractModel abcModel : originalAbcExtractList) {
					abcModel.setValuationEndDate(getCycleDate());
					visitedAbc = true;
				}
			}
		}
		setFieldChangeInd(false);
		isABCIndChecked = false;
		abcProductCodeDisabled = true;
		abcDateChange= false;
		return "CycleControls";
	}

	public String addAbcExtractRecord() throws BusinessObjectException {
		clearAbcDetailFields();
		setAbcExtractOperation("ADD");
		setCycleABCExtractModelSelectedRows("");
		setValuationEndDate(getCycleDate());
		abcProductCodeDualList.getSource().clear();
		getAbcProductList();
		abcProductCodeDisabled = false;
		return "CycleControls";
	}

	@SuppressWarnings("unchecked")
	public String updateAbcExtractRecord() throws BusinessObjectException {
		CycleABCExtractModel abcExtractModel = (CycleABCExtractModel) getBean("cycleABCExtractModel");
		String rowIndex = null;
		if (getAbcExtractOperation() != null && getAbcExtractOperation().equalsIgnoreCase("UPDATE")) {
			rowIndex = parseSelectedTableRowIds(getCycleABCExtractModelSelectedRows());
		}

		if (getAbcExtractOperation() != null && getAbcExtractOperation().equalsIgnoreCase("ADD")) {
			buildAbcExtractFields(abcExtractModel);
			if (getAbcCompanyCode() != null && !getAbcCompanyCode().trim().equals(""))
				abcExtractModel.setAbcCompanyCode(getAbcCompanyCode());

			abcExtractModel.setMasterCompanyCode("TCC");
			if (getCycleQualifier().length() == 0) {
				abcExtractModel.setCycleQualifier(getCycleParmModelSelectedObject().getCycleQualifier());
				List<SelectItem> events = getCycleQualifierOptions();
				for (SelectItem selectedEvent : events) {
					if (selectedEvent.getLabel().equalsIgnoreCase(abcExtractModel.getCycleQualifier())) {
						abcExtractModel.setCycleQualifier(selectedEvent.getValue().toString());
						break;
					}
				}
			} else
				abcExtractModel.setCycleQualifier(getCycleQualifier());

			if (!validateAbcExtractData(abcExtractModel)) {
				return "CycleControls";
			} else {
				try {
					getCycleABCExtractModel().add(abcExtractModel);
					isAbcListUpdated = true;
					isUpdatedDeletedAbcRecord = false;
				} catch (ArrayIndexOutOfBoundsException e) {
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				} catch (Exception e) {
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
			}
		} else if (getAbcExtractOperation() != null && getAbcExtractOperation().equalsIgnoreCase("UPDATE")) {
			buildAbcExtractFields(abcExtractModel);
			abcExtractModel.setMasterCompanyCode("TCC");
			abcExtractModel.setCycleQualifier(getCycleABCExtractModelSelectedObject().getCycleQualifier());
			abcExtractModel.setAbcCompanyCode(getCycleABCExtractModelSelectedObject().getAbcCompanyCode());

			if (!validateAbcExtractData(abcExtractModel)) {
				return "CycleControls";
			} else {

				try {
					getCycleABCExtractModel().remove(new Integer(rowIndex).intValue());
					getCycleABCExtractModel().add(new Integer(rowIndex).intValue(), abcExtractModel);
					isAbcListUpdated = true;
					isUpdatedDeletedAbcRecord = false;
				} catch (Exception e) {
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
			}
		}
		clearAbcDetailFields();
		setCycleABCExtractModelSelectedRows("");
		/*setAbcExtractOperation("UPDATE");*/
		setAbcExtractOperation("");
		// setDeleteOperation("N");
		setAbcUpdate(false);
		abcProductCodeDisabled = true;
		visitedAbc = false;
		return "CycleControls";
	}

	public String deleteAbcExtractRecord() throws BusinessObjectException {
		String rowIndex = parseSelectedTableRowIds(getCycleABCExtractModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_record"));
			FacesUtils.getCurrentViewId();
		}
		cycleABCExtractModel.remove(new Integer(rowIndex).intValue());
		clearAbcDetailFields();
		setAbcExtractOperation("DELETE");
		setDeleteOperation("N");
		isAbcListUpdated = true;
		isUpdatedDeletedAbcRecord = false;
		setFieldChangeInd(true);
		abcProductCodeDisabled = true;
		getCycleABCExtractModelTableComponent().setFirst(0);
		setCycleABCExtractModelSelectedRows("");
		return "CycleControls";

	}

	private boolean validateAbcExtractData(CycleABCExtractModel abcExtractModel) {

		if (abcExtractModel.getAbcCompanyCode().trim().length() == 0) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("field_missing"));
			return false;
		}

		if (!getAbcExtractOperation().equalsIgnoreCase("UPDATE")) {
			if (getCycleABCExtractModelTableModel() != null) {
				List<CycleABCExtractModel> abcList = getCycleABCExtractModelTableModel();

				for (int i = 0; i < abcList.size(); i++) {
					if (getAbcCompanyCode().equalsIgnoreCase(abcList.get(i).getAbcCompanyCode())) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("same_cycl_qualifier"));
						return false;
					}
				}
			}
		}

		if (getLimitFileDateInd()) {
			if (getFileDate() == null) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("field_missing"));
				return false;
			}
		}

		if (abcProductCodeDualList.getTarget().size() == 0) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("field_missing"));
			return false;
		}

		if (abcExtractModel.getValuationBeginDate() != null && abcExtractModel.getValuationEndDate() != null) {
			Date d = abcExtractModel.getValuationBeginDate();
			Date d1 = abcExtractModel.getValuationEndDate();
			if (d1.before(d)) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("enddt_less_th_begidt"));
				return false;
			}
		}

		return true;
	}

	public void cycleABCExtractModelSelectedRowChanged(ValueChangeEvent event)

	{
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		populateAbcFields();
		setAbcExtractOperation("UPDATE");
		// setDeleteOperation("Y");
		setAbcUpdate(true);
		abcProductCodeDisabled = false;

		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "CycleControls");
		FacesContext.getCurrentInstance().renderResponse();
	}

	private void populateAbcFields() {
		CycleABCExtractModel selectedObj = getCycleABCExtractModelSelectedObject();
		if (selectedObj != null) {
			setAbcCompanyCode(selectedObj.getAbcCompanyCode());
			if (selectedObj.getLimitFileDateInd().equalsIgnoreCase("Y")){
				setLimitFileDateInd(true);
				setFileDate(selectedObj.getFileDate());
			}
			else
				setLimitFileDateInd(false);

			setValuationBeginDate(selectedObj.getValuationBeginDate());
			setValuationEndDate(selectedObj.getValuationEndDate());
			getProductDisplayCoreValue(selectedObj);
		}
	}

	private void buildAbcExtractFields(CycleABCExtractModel abcExtractRecord) {
		abcExtractRecord.setAbcCompanyCode(getAbcCompanyCode());
		if (getLimitFileDateInd())
			abcExtractRecord.setLimitFileDateInd("Y");
		else
			abcExtractRecord.setLimitFileDateInd("N");

		if (getFileDate() == null)
			abcExtractRecord.setFileDate(new Date());
		else
			abcExtractRecord.setFileDate(getFileDate());

		if (getValuationBeginDate() == null)
			abcExtractRecord.setValuationBeginDate(new Date());
		else
			abcExtractRecord.setValuationBeginDate(getValuationBeginDate());

		if (getValuationEndDate() == null)
			abcExtractRecord.setValuationEndDate(new Date());
		else
			abcExtractRecord.setValuationEndDate(getValuationEndDate());

		if (abcProductCodeDualList.getTarget() != null) {
			for (int i = 0; i < abcProductCodeDualList.getTarget().size(); i++) {
				String object = abcProductCodeDualList.getTarget().get(i).toString();
				if (i == 0)
					abcExtractRecord.setProductCode1(object);
				else if (i == 1)
					abcExtractRecord.setProductCode2(object);
				else if (i == 2)
					abcExtractRecord.setProductCode3(object);
				else if (i == 3)
					abcExtractRecord.setProductCode4(object);
				else if (i == 4)
					abcExtractRecord.setProductCode5(object);
				else if (i == 5)
					abcExtractRecord.setProductCode6(object);
				else if (i == 6)
					abcExtractRecord.setProductCode7(object);
				else if (i == 7)
					abcExtractRecord.setProductCode8(object);
				else if (i == 8)
					abcExtractRecord.setProductCode9(object);
				else if (i == 9)
					abcExtractRecord.setProductCode10(object);
			}
		}
	}

	public void clearAbcDetailFields() throws BusinessObjectException {
		setAbcCompanyCode("");
		setFileDate(null);
		setValuationBeginDate(null);
		setValuationEndDate(null);
		setLimitFileDateInd(false);
		abcProductCodeDualList.getTarget().clear();
	}

	public String getAbcExtractRecords() {

		CycleABCExtractModel abcExtractModel = (CycleABCExtractModel) getBean("cycleABCExtractModel");
		setCycleABCExtractModelSelectedRows("");
		if (isABCIndChecked
				&& (getOperation().equalsIgnoreCase("UPDATE") || getOperation().equalsIgnoreCase("CLONE"))) {
			if (isUpdatedDeletedAbcRecord) {
				abcExtractModel.setMasterCompanyCode(getCycleParmModelSelectedObject().getMasterCompanyCode());
				List<SelectItem> events = getCycleQualifierOptions();
				for (SelectItem selectedEvent : events) {
					if (getOperation().equalsIgnoreCase("UPDATE")) {
						if (selectedEvent.getValue().toString()
								.equalsIgnoreCase(getCycleParmModelSelectedObject().getCycleQualifier())) {
							abcExtractModel.setCycleQualifier(selectedEvent.getValue().toString());
							break;
						}
					} else if (getOperation().equalsIgnoreCase("CLONE")) {
						if (selectedEvent.getValue().toString()
								.equalsIgnoreCase(getCycleParmModelSelectedObject().getCycleQualifier())) {
							abcExtractModel.setCycleQualifier(selectedEvent.getValue().toString());
							break;
						}
					}
				}
				
				if ((getOperation().equalsIgnoreCase("CLONE") || getOperation().equalsIgnoreCase("UPDATE"))
						&& abcExtractModel.getCycleQualifier() == null) {
					for (SelectItem selectedEvent : events) {
						String cyc = getCycleParmModelSelectedObject().getCycleQualifier();
						if (selectedEvent.getLabel().equalsIgnoreCase(cyc)) {
							abcExtractModel.setCycleQualifier(selectedEvent.getValue().toString());
							break;
						}
					}
				}
				try {
					cycleABCExtractModel = getCycleControlsService().getAbcExtractData(getUserContext(),
							abcExtractModel);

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
			}
		}
		return "cycleABCExtractModel";
	}

	/**
	 * @return the newFormulaDisabled
	 */
	public boolean isAbcProductCodeDisabled() {
		return abcProductCodeDisabled;
	}

	public void getAbcProductList() {
		List<SelectItem> s1 = new ArrayList<SelectItem>();
		List<SelectItem> s2 = new ArrayList<SelectItem>();
		s1.addAll(SelectHelper.setUpSelectItem(getUserContext(), "ProductCode"));
		Iterator<SelectItem> envItt = s1.iterator();
		while (envItt.hasNext()) {
			SelectItem key = envItt.next();
			String value = key.getLabel();
			String core = key.getValue().toString();
			if (!core.equalsIgnoreCase(" ")) {
				s2.add(new SelectItem(key, value));
				abcProductCodeDualList.getSource().add(value);
			}
		}
	}

	public String showLiabilityParameterModalDailog() throws BusinessObjectException {
		if (validateData())
			setIsEcAcLiabilityParametersDialogVisible(true);
		else
			return "CycleControls";

		if (getRunAccurredLiabilityExpense())
			isExAcChecked = true;

		setLiabilityOperation("");
		clearCompExAccLiabilityDetailFields();
		setCycleCompExAccComLiabilityModelSelectedRows("");
		isExAcListUpdated = false;
		getExAccLiabilityRecords();
		if (getLiabilityOperation() != null && getLiabilityOperation().trim().equals("")) {
			originalExAcList = getCycleCompExAccComLiabilityModelTableModel();
			if ((getOperation().equalsIgnoreCase("CLONE")||getOperation().equalsIgnoreCase("UPDATE")) 
					&& (liabilityDateChange || visitedLiability)) {
				for (CycleCompExAccComLiabilityModel liabilityModel : originalExAcList) {
					liabilityModel.setProcessDate(getCycleDate());
					visitedLiability = true;
				}
			}
		}
		setFieldChangeInd(false);
		isExAcChecked = false;
		liabilityDateChange = false;
		return "CycleControls";
	}

	public String getExAccLiabilityRecords() {

		CycleCompExAccComLiabilityModel liabilityModel = (CycleCompExAccComLiabilityModel) getBean(
				"cycleCompExAccComLiabilityModel");
		setCycleCompExAccComLiabilityModelSelectedRows("");
		if (isExAcChecked && (getOperation().equalsIgnoreCase("UPDATE") || getOperation().equalsIgnoreCase("CLONE"))) {
			if (isExAcUpdatedDeleted) {
				liabilityModel.setMasterCompanyCode(getCycleParmModelSelectedObject().getMasterCompanyCode());
				List<SelectItem> events = getCycleQualifierOptions();
				for (SelectItem selectedEvent : events) {
					String cyc = getCycleParmModelSelectedObject().getCycleQualifier();
					if (getOperation().equalsIgnoreCase("UPDATE")){
						if (selectedEvent.getValue().toString()
								.equalsIgnoreCase(cyc)) {
							liabilityModel.setCycleQualifier(selectedEvent.getValue().toString());
							break;
						}
					} else if (getOperation().equalsIgnoreCase("CLONE")) {
						if (selectedEvent.getValue().toString()
								.equalsIgnoreCase(cyc)) {
							liabilityModel.setCycleQualifier(selectedEvent.getValue().toString());
							break;
						}
					}
				}
				
				if ((getOperation().equalsIgnoreCase("CLONE") || getOperation().equalsIgnoreCase("UPDATE"))
						&& liabilityModel.getCycleQualifier() == null) {
					for (SelectItem selectedEvent : events) {
						String cyc = getCycleParmModelSelectedObject().getCycleQualifier();
						if (selectedEvent.getLabel().equalsIgnoreCase(cyc)) {
							liabilityModel.setCycleQualifier(selectedEvent.getValue().toString());
							break;
						}
					}
				}
				try {
					cycleCompExAccComLiabilityModel = getCycleControlsService()
							.getCompExAccComLiabilityData(getUserContext(), liabilityModel);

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
			}
		}
		return "cycleYearRollOverModel";
	}

	public String addLiabilityRecord() throws BusinessObjectException {
		clearCompExAccLiabilityDetailFields();
		setLiabilityOperation("ADD");
		setCycleCompExAccComLiabilityModelSelectedRows("");
		setProcessDate(getCycleDate());
		return "CycleControls";
	}

	@SuppressWarnings("unchecked")
	public String updateLiabilityRecord() throws BusinessObjectException {
		CycleCompExAccComLiabilityModel liabilityModel = (CycleCompExAccComLiabilityModel) getBean(
				"cycleCompExAccComLiabilityModel");
		String rowIndex = null;
		if (getLiabilityOperation() != null && getLiabilityOperation().equalsIgnoreCase("UPDATE")) {
			rowIndex = parseSelectedTableRowIds(getCycleCompExAccComLiabilityModelSelectedRows());
		}

		if (getLiabilityOperation() != null && getLiabilityOperation().equalsIgnoreCase("ADD")) {
			if (getCompanyCD() != null && !getCompanyCD().trim().equals(""))
				liabilityModel.setCompanyCD(getCompanyCD());

			if (getProcessDate() != null)
				liabilityModel.setProcessDate(getProcessDate());

			liabilityModel.setMasterCompanyCode("TCC");
			liabilityModel.setProcessReqType(getProcessReqType());
			if (getCycleQualifier().length() == 0) {
				liabilityModel.setCycleQualifier(getCycleParmModelSelectedObject().getCycleQualifier());
				List<SelectItem> events = getCycleQualifierOptions();
				for (SelectItem selectedEvent : events) {
					if (selectedEvent.getLabel().equalsIgnoreCase(liabilityModel.getCycleQualifier())) {
						liabilityModel.setCycleQualifier(selectedEvent.getValue().toString());
						break;
					}
				}
			} else
				liabilityModel.setCycleQualifier(getCycleQualifier());

			if (!validateLiabilityData(liabilityModel, rowIndex)) {
				return "CycleControls";
			} else {
				try {
					getCycleCompExAccComLiabilityModel().add(liabilityModel);
					isExAcListUpdated = true;
					isExAcUpdatedDeleted = false;
				} catch (ArrayIndexOutOfBoundsException e) {
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				} catch (Exception e) {
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
			}
		} else if (getLiabilityOperation() != null && getLiabilityOperation().equalsIgnoreCase("UPDATE")) {
			if (getProcessDate() != null)
				liabilityModel.setProcessDate(getProcessDate());
			else {
				FacesUtils.addErrorMessage(errorUtil.getMessage("field_missing"));
				return "failure";
			}

			liabilityModel.setMasterCompanyCode("TCC");
			liabilityModel.setCycleQualifier(getCycleCompExAccComLiabilityModelSelectedObject().getCycleQualifier());
			liabilityModel.setCompanyCD(getCycleCompExAccComLiabilityModelSelectedObject().getCompanyCD());
			liabilityModel.setProcessReqType(getProcessReqType());
			try {
				getCycleCompExAccComLiabilityModel().remove(new Integer(rowIndex).intValue());
				getCycleCompExAccComLiabilityModel().add(new Integer(rowIndex).intValue(), liabilityModel);
				isExAcListUpdated = true;
				isExAcUpdatedDeleted = false;
			} catch (Exception e) {
				baseErrorUtil.addBundleMessage("table_overflow");
				return "failure";
			}
		}

		clearCompExAccLiabilityDetailFields();
		setCycleCompExAccComLiabilityModelSelectedRows("");
		setLiabilityOperation("");
		/* setLiabilityUpdate(false); */
		setDeleteOperation("N");
		visitedLiability = false;
		return "CycleControls";

	}

	private boolean validateLiabilityData(CycleCompExAccComLiabilityModel liabilityModel, String rowIndex) {

		if (liabilityModel.getCompanyCD() == null || liabilityModel.getCompanyCD().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("field_missing"));
			return false;
		}

		if (getCycleCompExAccComLiabilityModelTableModel() != null) {
			List<CycleCompExAccComLiabilityModel> liabilityList = getCycleCompExAccComLiabilityModelTableModel();
			for (int i = 0; i < liabilityList.size(); i++) {
				if (liabilityModel.getCompanyCD().equalsIgnoreCase(liabilityList.get(i).getCompanyCD())) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("same_cycl_qualifier"));
					return false;
				}
			}
		}
		if (liabilityModel.getProcessDate() == null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("field_missing"));
			return false;
		}

		return true;
	}

	public void cycleCompExAccComLiabilityModelSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (event.getNewValue() != null && event.getNewValue().toString().trim().length() > 0) {
			CycleCompExAccComLiabilityModel selectedObj = getCycleCompExAccComLiabilityModelSelectedObject();

			if (selectedObj != null) {
				setCompanyCD(selectedObj.getCompanyCD());
				setProcessDate(selectedObj.getProcessDate());
				setProcessReqType(selectedObj.getProcessReqType());
				setLiabilityOperation("UPDATE");
				/* setLiabilityUpdate(true); */
				setDeleteOperation("Y");
			}
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "CycleControls");
			FacesContext.getCurrentInstance().renderResponse();
		}
	}

	public String deleteLiabilityRecord() throws BusinessObjectException {

		String rowIndex = parseSelectedTableRowIds(getCycleCompExAccComLiabilityModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_record"));
			FacesUtils.getCurrentViewId();
		}
		cycleCompExAccComLiabilityModel.remove(new Integer(rowIndex).intValue());
		clearCompExAccLiabilityDetailFields();
		/*setLiabilityOperation("DELETE");*/
		setLiabilityOperation("");
		setDeleteOperation("N");
		isExAcListUpdated = true;
		isExAcUpdatedDeleted = false;
		/* setLiabilityUpdate(false); */
		setFieldChangeInd(true);
		getCycleCompExAccComLiabilityModelTableComponent().setFirst(0);
		setCycleCompExAccComLiabilityModelSelectedRows("");
		return "CycleControls";

	}

	public void clearCompExAccLiabilityDetailFields() throws BusinessObjectException {
		setCompanyCD("");
		setProcessDate(null);
		setProcessReqType("");
	}

	public String showPendPayPurgeModalDialog() throws BusinessObjectException {
		if (validateData())
			setIsPendPayParametersDialogVisible(true);
		else
			return "CycleControls";

		clearPendingPayPurgeFields();
		setCyclePendPayPurgeModelSelectedRows("");
		if (getRunPendingPayProcess())
			isPendingPayIndChecked = true;

		isPendPayListUpdated = false;
		getPendingPayRecords();
		if (getPendingPayOperation() != null && getPendingPayOperation().trim().equals("")) {
			originalPendPayPurgeList.addAll(getCyclePendPayPurgeModelTableModel());
			if ((getOperation().equalsIgnoreCase("CLONE")||getOperation().equalsIgnoreCase("UPDATE")) 
					&& (pendingPurgeDateChange || visitedPendingPurge)) {
				for (CyclePendPayPurgeModel pendingPurgeModel : originalPendPayPurgeList) {
					pendingPurgeModel.setPurgeDate(getCycleDate());
					visitedPendingPurge = true;
				}
			}
		}
		setFieldChangeInd(false);
		isPendingPayIndChecked = false;
		pendingPurgeDateChange = false;
		return "CycleControls";
	}

	public void clearPendingPayPurgeFields() throws BusinessObjectException {
		setPendPayCompanyCode("");
		setPurgeDate(null);
	}

	public String getPendingPayRecords() {
		CyclePendPayPurgeModel pendPayPurgeModel = (CyclePendPayPurgeModel) getBean("cyclePendPayPurgeModel");
		setCyclePendPayPurgeModelSelectedRows("");
		if (isPendingPayIndChecked
				&& (getOperation().equalsIgnoreCase("UPDATE") || getOperation().equalsIgnoreCase("CLONE"))) {
			if (isUpdatedDeletedPendPayRecord) {
				pendPayPurgeModel.setMasterCompanyCode(getCycleParmModelSelectedObject().getMasterCompanyCode());
				List<SelectItem> events = getCycleQualifierOptions();
				for (SelectItem selectedEvent : events) {
					String cyc = getCycleParmModelSelectedObject().getCycleQualifier();
					if (getOperation().equalsIgnoreCase("UPDATE")) {
						if (selectedEvent.getValue().toString().equalsIgnoreCase(cyc)) {
							pendPayPurgeModel.setCycleQualifier(selectedEvent.getValue().toString());
							break;
						}
					} else if (getOperation().equalsIgnoreCase("CLONE")) {
						if (selectedEvent.getValue().toString().equalsIgnoreCase(cyc)) {
							pendPayPurgeModel.setCycleQualifier(selectedEvent.getValue().toString());
							break;
						}
					} 
				}
				
				if ((getOperation().equalsIgnoreCase("CLONE") || getOperation().equalsIgnoreCase("UPDATE"))
						&& pendPayPurgeModel.getCycleQualifier() == null) {
					for (SelectItem selectedEvent : events) {
						String cyc = getCycleParmModelSelectedObject().getCycleQualifier();
						if (selectedEvent.getLabel().equalsIgnoreCase(cyc)) {
							pendPayPurgeModel.setCycleQualifier(selectedEvent.getValue().toString());
							break;
						}
					}
				}
				try {
					cyclePendPayPurgeModel = getCycleControlsService().getPendPayPurgeData(getUserContext(),
							pendPayPurgeModel);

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
			}
		}
		return "cyclePendPayPurgeModel";
	}

	public String addPendingPayPurgeRecord() throws BusinessObjectException {
		clearPendingPayPurgeFields();
		setPendingPayOperation("ADD");
		setCyclePendPayPurgeModelSelectedRows("");
		setPurgeDate(getCycleDate());
		return "CycleControls";
	}

	@SuppressWarnings("unchecked")
	public String updatePendingPayPurgeRecord() throws BusinessObjectException {
		CyclePendPayPurgeModel pendPayPurgeModel = (CyclePendPayPurgeModel) getBean("cyclePendPayPurgeModel");
		String rowIndex = null;
		if (getPendingPayOperation() != null && getPendingPayOperation().equalsIgnoreCase("UPDATE")) {
			rowIndex = parseSelectedTableRowIds(getCyclePendPayPurgeModelSelectedRows());
		}

		if (getPendingPayOperation() != null && getPendingPayOperation().equalsIgnoreCase("ADD")) {
			if (getPendPayCompanyCode() != null && !getPendPayCompanyCode().trim().equals(""))
				pendPayPurgeModel.setPendPayCompanyCode(getPendPayCompanyCode());

			if (getPurgeDate() != null)
				pendPayPurgeModel.setPurgeDate(getPurgeDate());

			pendPayPurgeModel.setMasterCompanyCode("TCC");
			if (getCycleQualifier().length() == 0) {
				pendPayPurgeModel.setCycleQualifier(getCycleParmModelSelectedObject().getCycleQualifier());
				List<SelectItem> events = getCycleQualifierOptions();
				for (SelectItem selectedEvent : events) {
					if (selectedEvent.getLabel().equalsIgnoreCase(pendPayPurgeModel.getCycleQualifier())) {
						pendPayPurgeModel.setCycleQualifier(selectedEvent.getValue().toString());
						break;
					}
				}
			} else
				pendPayPurgeModel.setCycleQualifier(getCycleQualifier());

			if (!validatePendPayData(pendPayPurgeModel)) {
				return "CycleControls";
			} else {
				try {
					getCyclePendPayPurgeModel().add(pendPayPurgeModel);
					isPendPayListUpdated = true;
					isUpdatedDeletedPendPayRecord = false;
				} catch (ArrayIndexOutOfBoundsException e) {
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				} catch (Exception e) {
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
			}
		} else if (getPendingPayOperation() != null && getPendingPayOperation().equalsIgnoreCase("UPDATE")) {
			if (getPurgeDate() != null)
				pendPayPurgeModel.setPurgeDate(getPurgeDate());
			else {
				FacesUtils.addErrorMessage(errorUtil.getMessage("field_missing"));
				return "failure";
			}

			pendPayPurgeModel.setMasterCompanyCode("TCC");
			pendPayPurgeModel.setCycleQualifier(getCyclePendPayPurgeModelSelectedObject().getCycleQualifier());
			pendPayPurgeModel.setPendPayCompanyCode(getCyclePendPayPurgeModelSelectedObject().getPendPayCompanyCode());
			try {
				getCyclePendPayPurgeModel().remove(new Integer(rowIndex).intValue());
				getCyclePendPayPurgeModel().add(new Integer(rowIndex).intValue(), pendPayPurgeModel);
				isPendPayListUpdated = true;
				isUpdatedDeletedPendPayRecord = false;
			} catch (Exception e) {
				baseErrorUtil.addBundleMessage("table_overflow");
				return "failure";
			}
		}

		clearPendingPayPurgeFields();
		setCyclePendPayPurgeModelSelectedRows("");
		/*setPendingPayOperation("UPDATE");*/
		setPendingPayOperation("");
		setPendingPayUpdate(false);
		visitedPendingPurge = false;
		return "CycleControls";

	}

	public String deletePendingPayPurgeRecord() throws BusinessObjectException {

		String rowIndex = parseSelectedTableRowIds(getCyclePendPayPurgeModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_record"));
			FacesUtils.getCurrentViewId();
		}
		cyclePendPayPurgeModel.remove(new Integer(rowIndex).intValue());
		clearPendingPayPurgeFields();
		setPendingPayOperation("DELETE");
		setDeleteOperation("N");
		isPendPayListUpdated = true;
		isUpdatedDeletedPendPayRecord = false;
		setPendingPayUpdate(false);
		setFieldChangeInd(true);
		getCyclePendPayPurgeModelTableComponent().setFirst(0);
		setCyclePendPayPurgeModelSelectedRows("");
		return FacesUtils.getCurrentViewId();

	}

	public void cyclePendPayPurgeModelSelectedRowChanged(ValueChangeEvent event) {
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (event.getNewValue() != null && event.getNewValue().toString().trim().length() > 0) {
			CyclePendPayPurgeModel selectedObj = getCyclePendPayPurgeModelSelectedObject();
			if (selectedObj != null) {
				setPendPayCompanyCode(selectedObj.getPendPayCompanyCode());
				setPurgeDate(selectedObj.getPurgeDate());
				setPendingPayOperation("UPDATE");
				setPendingPayUpdate(true);
			}

			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "CycleControls");
			FacesContext.getCurrentInstance().renderResponse();
		}
	}

	private boolean validatePendPayData(CyclePendPayPurgeModel pendPayPurgeModel) {

		if (pendPayPurgeModel.getPendPayCompanyCode() == null
				|| pendPayPurgeModel.getPendPayCompanyCode().trim().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("field_missing"));
			return false;
		}

		if (!getPendingPayOperation().equalsIgnoreCase("UPDATE")) {
			if (getCyclePendPayPurgeModelTableModel() != null) {
				List<CyclePendPayPurgeModel> pendPayList = getCyclePendPayPurgeModelTableModel();

				for (int i = 0; i < pendPayList.size(); i++) {
					if (pendPayPurgeModel.getPendPayCompanyCode()
							.equalsIgnoreCase(pendPayList.get(i).getPendPayCompanyCode())) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("same_cycl_qualifier"));
						return false;
					}
				}
			}
		}

		if (pendPayPurgeModel.getPurgeDate() == null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("field_missing"));
			return false;
		}

		return true;
	}

	public String showZeroCommDeleteParameterModalDailog() throws DataAccessException, BusinessException {
		if (validateData())
			setIsZeroCommDeleteParametersDialogVisible(true);
		else
			return "CycleControls";

		if (getRunZeroCommDelete()) {
			setZeroCommDisplayRecords();
		}

		setFieldChangeInd(false);
		return "CycleControls";
	}

	public boolean zeroCommCompanyCodeValidate() {
		if (getZeroCommCompanyCodes() != null && getZeroCommCompanyCodes().size() > 0) {
			for (String comCode : getZeroCommCompanyCodes()) {
				if ("".equals(comCode.trim())) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("field_missing"));
					return false;
				}
			}
		} 
		
		return true;
	}
	
	/*public void getZeroCommDeleteRecords() {
		CycleZeroCommDeleteModel zeroCommModel = (CycleZeroCommDeleteModel) getBean("cycleZeroCommDeleteModel");
		//setCyclePendPayPurgeModelSelectedRows("");
		if (isZeroCommDeleteModalDialogModified
				&& (getOperation().equalsIgnoreCase("UPDATE") || getOperation().equalsIgnoreCase("CLONE"))) {
			if (isUpdatedDeletedPendPayRecord && !isPendPayListUpdated) {
				zeroCommModel.setMasterCompanyCode(getCycleParmModelSelectedObject().getMasterCompanyCode());
				List<SelectItem> events = getCycleQualifierOptions();
				for (SelectItem selectedEvent : events) {
					if (selectedEvent.getLabel()
							.equalsIgnoreCase(getCycleParmModelSelectedObject().getCycleQualifier())) {
						zeroCommModel.setCycleQualifier(selectedEvent.getValue().toString());
						break;
					}
				}
				try {
					List<CycleZeroCommDeleteModel> cycleZeroCommDeleteModel = getCycleControlsService().getZeroCommData(getUserContext(),
							zeroCommModel.getCycleQualifier());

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
			}
		}
	}*/

	public void setZeroCommDisplayRecords() {

		CycleZeroCommDeleteModel zeroCommModel = (CycleZeroCommDeleteModel) getBean("cycleZeroCommDeleteModel");
		if (!isZeroCommDeleteModalDialogModified
				&& (getOperation().equalsIgnoreCase("UPDATE") || getOperation().equalsIgnoreCase("CLONE"))) {
			zeroCommModel.setMasterCompanyCode(getCycleParmModelSelectedObject().getMasterCompanyCode());
			// zeroCommModel.setCycleQualifier(getCycleParmModelSelectedObject().getCycleQualifier());
			List<SelectItem> events = getCycleQualifierOptions();
			for (SelectItem selectedEvent : events) {
				if (selectedEvent.getLabel().equalsIgnoreCase(getCycleParmModelSelectedObject().getCycleQualifier())) {
					zeroCommModel.setCycleQualifier(selectedEvent.getValue().toString());
					break;
				}
			}

			try {
				List<CycleZeroCommDeleteModel> modelList = getCycleControlsService().getZeroCommData(getUserContext(),
						zeroCommModel.getCycleQualifier());
				if (zeroCommCompanyCodes == null)
					zeroCommCompanyCodes = new ArrayList<String>();
				else
					zeroCommCompanyCodes.clear();

				if (modelList != null && modelList.size() > 0) {
					for (CycleZeroCommDeleteModel model : modelList)
						zeroCommCompanyCodes.add(model.getZeroCommCompanyCode());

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
		}

	}

	/**
	 * Build list of choices for companyCode.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getZeroCommCompanyCodesOptions() {

		return getCompanyCodeOptions();

	}
	/**
	 * Gets the CycleControls business service.
	 * 
	 * @return The service.
	 */
	public CycleControlsService getCycleControlsService() {
		return (CycleControlsService) getService("cycleControlsService");
	}

	@Override
	public CustomHtmlDataTable getCyclePendPayPurgeModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("pendingPayPurgeModalDialogForm:CyclePendPayPurgeModel");
	}

	@Override
	public CustomHtmlDataTable getCycleCompExAccComLiabilityModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("liabilityModalDialogForm:CycleCompExAccComLiabilityModel");
	}

	@Override
	public CustomHtmlDataTable getCycleABCExtractModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("abcExtractModalDialogForm:CycleABCExtractModel");
	}

	@Override
	public CustomHtmlDataTable getCycleYearRollOverModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("rollOverModalDialogForm:CycleYearRollOverModel");
	}

	@Override
	public CustomHtmlDataTable getCycle1099TaxModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("taxReportModalDialogForm:Cycle1099TaxModel");
	}
}
