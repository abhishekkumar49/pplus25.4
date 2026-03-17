package com.csc.fsg.life.webapp.aa.trx;

import java.sql.SQLException;
import java.text.ParseException;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.AatrxModel;
import com.csc.fsg.life.aa.arch.service.AdvanceService;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.webapp.aa.common.AaSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: PPLUSDEV-15756, ENH1524 */

public class AdvanceCustomBackingBean extends AdvanceBackingBean {

	private FacesErrorUtil errorUtil = null;
	private static final String OPERATION_ADD = "ADD";
	private static final String OPERATION_UPDATE = "UPDATE";
	private static final String OPERATION_CLONE = "CLONE";

	/**
	 * Default constructor.
	 */
	public AdvanceCustomBackingBean() {

		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.aa.trx.AdvanceCustom");
	}

	/**
	 * Gets the Advance service.
	 * 
	 * @return The service.
	 */
	public AdvanceService getAdvanceService() {
		return (AdvanceService) getService("advanceService");
	}

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 *             If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException {
		if (isInitialized())
			return;

		super.init();
		setAdvanceIndex();
	}

	/**
	 * Sets Policy Add Transaction Index List box with the current records from
	 * the AATRX Table
	 */
	private void setAdvanceIndex() {

		AaSessionData session = (AaSessionData) getSessionData();
		AatrxModel model = (AatrxModel) getBean("aatrxModel");

		try {
			if (session.getSeqNum() != null && session.getSeqNum() > 0) {
				this.aatrxModel.add(getAdvanceService().getAdvanceRecordByKey(getUserContext(), session.getSeqNum()));
			} else {
				model.setPolicyNumber(session.getPolicyNumber());
				model.setCyclNumber(session.getCycleIdentifier());
				this.aatrxModel = getAdvanceService().getAdvanceData(getUserContext(), model);
				if (aatrxModel != null && aatrxModel.size() == 1)
					selectRow = "Y";
				else
					selectRow = "N";
			}

			if (aatrxModel.size() > 200) {
				errorUtil.addBundleMessage("search_refinement_required");
				aatrxModel.remove(200);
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

	}
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws BusinessException
	 */
	public String processSubmit() throws BusinessException {

		boolean result = true;
		if (operation.equalsIgnoreCase(OPERATION_ADD)) {
			result = processMainAdd();
		} else if (operation.equalsIgnoreCase(OPERATION_UPDATE)) {
			result = processUpdate();
		} else if (operation.equalsIgnoreCase(OPERATION_CLONE)) {
			result = processClone();
		}
		if (result) {
			postSuccessFulTransaction();
		}
		return "ADV";
	}

	private void postSuccessFulTransaction() throws DataAccessException, BusinessException {
		AaSessionData session = (AaSessionData) getSessionData();
		session.reset();
		if (operation.equalsIgnoreCase(OPERATION_ADD) || operation.equalsIgnoreCase(OPERATION_CLONE))
			session.setSeqNum(getAdvanceService().getMaxSeqNumFromAdvance(getUserContext()));
		else if (operation.equalsIgnoreCase(OPERATION_UPDATE))
			session.setSeqNum(getAatrxModelSelectedObject().getSeqNumber());

		setFieldChangeInd(false);
		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		FacesUtils.resetManagedBean("AdvanceBackingBean");
	}
	
	private boolean processUpdate() {
		boolean result = true;
		AatrxModel selectedObj = getAatrxModelSelectedObject();
		buildInputData(selectedObj);
		try {
				getAdvanceService().updateAdvanceRecord(getUserContext(), selectedObj);
		} catch (DataAccessException de) {
			if (de.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) de.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				de.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + de.getMessage());
			}
		}catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
		return result;
	}

	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void aatrxModelSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException {

		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getAatrxModelSelectedObject() != null) {
			populateDetailFields(getAatrxModelSelectedObject());
			setOperation(OPERATION_UPDATE);
		} else {
			resetAdvanceData();
			setOperation("");
		}

		if (selectRow != null && selectRow == "Y")
			selectRow = "N";

		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "ADV");

		FacesContext.getCurrentInstance().renderResponse();

	}
	
	/**
	 * Execute Add new record process in the Table AATRX
	 * 
	 * @return boolean to indicate whether Add process is successful or not
	 */
	private boolean processMainAdd() {
		boolean result = false;
		AatrxModel model = (AatrxModel) getBean("aatrxModel");
		buildInputData(model);
		try {
				getAdvanceService().insertAdvanceRecord(getUserContext(), model);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
			model = null;
		}catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
		if (model != null)
			result = true;
		return result;
	}
	
	private void buildInputData(AatrxModel model) {
		model.setSeqNumber(model.getSeqNumber());
		model.setCyclNumber(getCycleNumber());
		model.setCompanyCode(getCompanyCode());
		model.setPolicyNumber(DAOUtils.getJustifiedString(getPolicyNumber(), 15));
		model.setTrxCode(getTrxCode());
		if (getTrxCode().equalsIgnoreCase("NAA"))
			model.setGeneratingTrxCode("NEA");
		else if (getTrxCode().equalsIgnoreCase("AA"))
			model.setGeneratingTrxCode("EA");
		else
			model.setGeneratingTrxCode("NA");
		model.setGroupProcessInd(getGroupProcessInd());
		if (getReversalCode ()!= false)
			model.setReversalCode("R");
		else
			model.setReversalCode(" ");
		if (getTrxAmount() != null)
			model.setTrxAmount(getTrxAmount());
		else
			model.setTrxAmount(0.0);
		model.setAdminSequenceNumber(0.0);
		model.setCoverageSeqNumber("");
		model.setFundNumber("");
		model.setMipBasicForAdvance(getMipBasicForAdvance());
		model.setPremBasicForAdvance(getPremBasicForAdvance());
		model.setTargetBasicForAdvance(getTargetBasicForAdvance());
		model.setAdvanceBasic(getAdvanceBasic());
		model.setEffectiveDate(getEffectiveDate());
		model.setProcessDate(getProcessDate());
		if(getOrigProcessDate()== null) {
			try {
				model.setOrigProcessDate(DateHelper.parseDate9s("00010101", "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}else
			model.setOrigProcessDate(getOrigProcessDate());
		model.setProductCode1(getProductCode1());
		model.setCoverageQualifier(getCoverageQualifier());
		if (!getOriginatorCode().equalsIgnoreCase(""))
			model.setOriginatorCode(getOriginatorCode());
		else
			model.setOriginatorCode(" ");
		
		if (getSystemSorceCode() != null)
			model.setSystemSorceCode(getSystemSorceCode());
		else
			model.setSystemSorceCode("");
		
		model.setBillOptionCode(getBillOptionCode());
		if (!getConfirmationId().equalsIgnoreCase(""))
			model.setConfirmationId(getConfirmationId());
		else
			model.setConfirmationId(" ");
		
		if (getConfirmationIdInd())
			model.setConfirmationIdInd("Y");
		else
			model.setConfirmationIdInd("N");
	}

	/**
	 * Populate the data entry fields on the selection of particular row on the
	 * Policy Delete Transaction List box
	 * 
	 * @param aatrxModel
	 *            Model corresponding to the Table AATRX
	 * 
	 */
	private void populateDetailFields(AatrxModel record) {
		setCycleNumber(record.getCyclNumber());
		setCompanyCode(record.getCompanyCode());
		setPolicyNumber(record.getPolicyNumber());
		setTrxCode(record.getTrxCode());
		if (record.getReversalCode().equalsIgnoreCase("R"))
			setReversalCode(true);
		else
			setReversalCode(false);
		setTrxAmount(record.getTrxAmount());
		setMipBasicForAdvance(record.getMipBasicForAdvance());
		setPremBasicForAdvance(record.getPremBasicForAdvance());
		setTargetBasicForAdvance(record.getTargetBasicForAdvance());
		setAdvanceBasic(record.getAdvanceBasic());
		setEffectiveDate(record.getEffectiveDate());
		setProcessDate(record.getProcessDate());
		setOrigProcessDate(record.getOrigProcessDate());
		setProductCode1(record.getProductCode1());
		setCoverageQualifier(record.getCoverageQualifier());
		setOriginatorCode(record.getOriginatorCode());
		setSystemSorceCode(record.getSystemSorceCode());
		setBillOptionCode(record.getBillOptionCode());
		setGroupProcessInd(record.getGroupProcessInd());
		setConfirmationId(record.getConfirmationId());
		if (record.getConfirmationIdInd().equalsIgnoreCase("Y"))
			setConfirmationIdInd(true);
		else
			setConfirmationIdInd(false);
	}

	/**
	 * Set the page to initiate Add operation
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String initiateAddProcess() {

		setOperation(OPERATION_ADD);
		resetAdvanceData();
		if (selectRow != null && selectRow == "Y")
			selectRow = "N";
		return "ADV";
	}

	private void resetAdvanceData() {

		setCycleNumber(null);
		setCompanyCode(null);
		setPolicyNumber(null);
		setReversalCode(false);
		setTrxAmount(null);
		setMipBasicForAdvance(0.0);
		setPremBasicForAdvance(0.0);
		setTargetBasicForAdvance(0.0);
		setAdvanceBasic(0.0);
		setEffectiveDate(null);
		setProcessDate(null);
		setOrigProcessDate(null);
		setCoverageQualifier(null);
		setOriginatorCode(null);
		setConfirmationId(null);
		setConfirmationIdInd(false);
		
		trxCode = SelectHelper.getDefaultValue(getUserContext(), "AAAdvTrx");
		productCode1 = SelectHelper.getDefaultValue(getUserContext(), "ProductCode");
		systemSorceCode = SelectHelper.getDefaultValue(getUserContext(), "SystemSourceCode");
		billOptionCode = SelectHelper.getDefaultValue(getUserContext(), "BillOptionCode");
		groupProcessInd = SelectHelper.getDefaultValue(getUserContext(), "GroupProcessIndicator");

	}
	
	/**
	 * Respond to a click on the <em>Cancel</em> button. Reset the page to its
	 * initial state
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("AdvanceBackingBean");
		return "ADV";
	}
	
	/**
	 * Respond to a click on the <em>Delete</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processDelete() {

		AatrxModel selectedObj = getAatrxModelSelectedObject();
		try {
			getAdvanceService().deleteAdvanceRecord(getUserContext(), selectedObj.getSeqNumber());
			setOperation("");
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("AdvanceBackingBean");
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

		return "ADV";
	}

	public void initiateCloneProcess() {

		setOperation(OPERATION_CLONE);
	}

	private boolean processClone() {
		boolean result = false;
		AatrxModel modelObj = (AatrxModel) getBean("aatrxModel");
		buildInputData(modelObj);
		try {
			getAdvanceService().insertAdvanceRecord(getUserContext(), modelObj);
			result = true;
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		}catch (BusinessException e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
		return result;
	}
}
