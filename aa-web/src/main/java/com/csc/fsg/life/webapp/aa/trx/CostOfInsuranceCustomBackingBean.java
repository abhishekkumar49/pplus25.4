package com.csc.fsg.life.webapp.aa.trx;

import java.sql.SQLException;
import java.text.ParseException;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.XatrxModel;
import com.csc.fsg.life.aa.arch.service.CostOfInsuranceService;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.webapp.aa.common.AaSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: PPLUSDEV-15756, ENH1524 */

public class CostOfInsuranceCustomBackingBean extends CostOfInsuranceBackingBean {

	private FacesErrorUtil errorUtil = null;
	private static final String OPERATION_ADD = "ADD";
	private static final String OPERATION_UPDATE = "UPDATE";
	private static final String OPERATION_CLONE = "CLONE";

	/**
	 * Default constructor.
	 */
	public CostOfInsuranceCustomBackingBean() {

		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.aa.trx.CostOfInsuranceCustom");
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
		setCostOfInsuranceIndex();
	}

	/**
	 * Sets coi Transaction Index List box with the current records from the
	 * XATRX Table
	 */
	private void setCostOfInsuranceIndex() {

		AaSessionData session = (AaSessionData) getSessionData();
		XatrxModel model = (XatrxModel) getBean("xatrxModel");

		try {
			if (session.getSeqNum() != null && session.getSeqNum() > 0) {
				this.xatrxModel.add(getCostOfInsuranceService().getCostOfInsuranceRecordByKey(getUserContext(),
						session.getSeqNum()));
			} else {
				model.setPolicyNumber(session.getPolicyNumber());
				model.setCyclNo(session.getCycleIdentifier());
				this.xatrxModel = getCostOfInsuranceService().getCostOfInsuranceData(getUserContext(), model);
				if (xatrxModel != null && xatrxModel.size() == 1)
					selectRow = "Y";
				else
					selectRow = "N";
			}

			if (xatrxModel.size() > 200) {
				errorUtil.addBundleMessage("search_refinement_required");
				xatrxModel.remove(200);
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
		if (operation.equalsIgnoreCase(OPERATION_ADD))
			result = processMainAdd();
		else if (operation.equalsIgnoreCase(OPERATION_UPDATE))
			result = processUpdate();
		else if (operation.equalsIgnoreCase(OPERATION_CLONE))
			result = processClone();

		if (result) {
			postSuccessFulTransaction();
		}
		return "COI";
	}
	
	private void postSuccessFulTransaction() throws BusinessException {
		AaSessionData session = (AaSessionData) getSessionData();
		session.reset();
		if (operation.equalsIgnoreCase(OPERATION_ADD) || operation.equalsIgnoreCase(OPERATION_CLONE))
			session.setSeqNum(getCostOfInsuranceService().getMaxSequenceNumber(getUserContext()));
		else if (operation.equalsIgnoreCase(OPERATION_UPDATE))
			session.setSeqNum(getXatrxModelSelectedObject().getSeqNum());
		
		setFieldChangeInd(false);
		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		FacesUtils.resetManagedBean("CostOfInsuranceBackingBean");
	}

	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void xatrxModelSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getXatrxModelSelectedObject() != null) {
			populateDetailFields(getXatrxModelSelectedObject());
			setOperation(OPERATION_UPDATE);
		} else {
			resetCostOfInsuranceData();
			setOperation("");
		}
		
		if (selectRow != null && selectRow == "Y")
			selectRow = "N";
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "COI");

		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Set the page to initiate Add operation
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String initiateAddProcess() {

		setOperation(OPERATION_ADD);
		resetCostOfInsuranceData();
		setXatrxModelSelectedRows("");
		if (selectRow != null && selectRow == "Y")
			selectRow = "N";
		
		return "COI";
	}
	
	public void initiateCloneProcess() {

		setOperation(OPERATION_CLONE);
	}
	
	/**
	 * Execute Add new record process in the Table Xatrx
	 * 
	 * @return boolean to indicate whether Add process is successful or not
	 */
	@SuppressWarnings("unused")
	private boolean processMainAdd() throws BusinessException {
		boolean result = false;
		XatrxModel xatrxModel = (XatrxModel) getBean("xatrxModel");
		buildInputData(xatrxModel);
		try {
			getCostOfInsuranceService().insertCostOfInsuranceData(getUserContext(), xatrxModel);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
			xatrxModel = null;
		}
		if (xatrxModel != null)
			result = true;
		return result;
	}
	
	/**
	 * Execute Update existing record process in the Table XATRX
	 * 
	 * @return boolean to indicate whether Update process is successful or not
	 * @throws BusinessException 
	 */
	private boolean processUpdate() throws BusinessException {
		XatrxModel selectedObj = getXatrxModelSelectedObject();
		buildInputData(selectedObj);
		try {
			getCostOfInsuranceService().updateCostOfInsuranceData(getUserContext(), selectedObj);
		} catch (DataAccessException de) {
			if(de.getCause() instanceof SQLException){
				String sqlState = ((SQLException) de.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState)); 
				System.out.println(sqlState);
			} else {
				de.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + de.getMessage());
			} 
		}
		return true;
	}

	private boolean processClone() throws BusinessException {
		boolean result = false;
		XatrxModel xatrxModelObj = (XatrxModel) getBean("xatrxModel");
		buildInputData(xatrxModelObj);
		try {
			getCostOfInsuranceService().insertCostOfInsuranceData(getUserContext(), xatrxModelObj);
			result = true;
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		}

		return result;
	}
	
	/**
	 * Respond to a click on the <em>Delete</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processDelete() {
		XatrxModel selectedObj = getXatrxModelSelectedObject();
		try {
			getCostOfInsuranceService().deleteCostOfInsuranceData(getUserContext(), selectedObj.getSeqNum());
			setOperation("");
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("CostOfInsuranceBackingBean");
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
		return "COI";
	}

	
	/**
	 * Populate the data entry fields on the selection of particular row on the
	 * Payment Transaction List box
	 * 
	 * @param xatrxModel
	 *            Model corresponding to the Table XATRX
	
	 */
	private void populateDetailFields(XatrxModel  record) {
		setCyclNo(record.getCyclNo());
		setCompanyCode(record.getCompanyCode());
		setPolicyNumber(record.getPolicyNumber());
		if (record.getReversalCode().equalsIgnoreCase("R"))
			setReversalCode(true);
		else
			setReversalCode(false);
		
		setTrxAmount(record.getTrxAmount());
		
		setEffectiveDate(record.getEffectiveDate());
		setProcessDate(record.getProcessDate());
		setOrigProcessDate(record.getOrigProcessDate());
		setCoverageQualifier(record.getCoverageQualifier());
		setProductCode1(record.getProductCode1());
		setInsuredLastName(record.getInsuredLastName());
		setCommRteVarCodeA(record.getCommRteVarCodeA());
		setCommRteVarCodeB(record.getCommRteVarCodeB());
		setCommRteVarCodeC(record.getCommRteVarCodeC());
		setSpecialClassCode(record.getSpecialClassCode());
		setPremiumClassCode(record.getPremiumClassCode());
		setSystemSorceCode(record.getSystemSorceCode());
		setPolicyStatus(record.getPolicyStatus());
		setOriginatorCode(record.getOriginatorCode());
		
		if (record.getConfirmationIdInd().equalsIgnoreCase("Y"))
			setConfirmationIdind(true);
		else
			setConfirmationIdind(false);
		
		setConfirmationIdName(record.getConfirmationIdName());
		setGroupProcessInd(record.getGroupProcessInd());
	}
	
	/**
	 * Build the input data to be added/updated to the Table XATRX
	 * 
	 * @param model
	 *            Model corresponding to the Table XATRX
	 */
	private void buildInputData(XatrxModel selectedObj) {
		selectedObj.setSeqNum(selectedObj.getSeqNum());
		selectedObj.setCyclNo(getCyclNo());
		selectedObj.setCompanyCode(getCompanyCode());
		selectedObj.setPolicyNumber(DAOUtils.getJustifiedString(getPolicyNumber(), 15));
		if (getReversalCode())
			selectedObj.setReversalCode("R");
		else
			selectedObj.setReversalCode(" ");
		
		if (getTrxAmount() != null)
			selectedObj.setTrxAmount(getTrxAmount());
		else
			selectedObj.setTrxAmount(0.0);
		
		if (getProductCode1() != null && !getProductCode1().equalsIgnoreCase(""))
			selectedObj.setProductCode1(getProductCode1());
		else
			selectedObj.setProductCode1(" ");
		
		selectedObj.setEffectiveDate(getEffectiveDate());
		selectedObj.setProcessDate(getProcessDate());
		if(getOrigProcessDate()== null) {
			try {
				selectedObj.setOrigProcessDate(DateHelper.parseDate9s("00010101", "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}else
			selectedObj.setOrigProcessDate(getOrigProcessDate());
		selectedObj.setCoverageQualifier(getCoverageQualifier());
		if (getSystemSorceCode() != null && !getSystemSorceCode().equalsIgnoreCase(""))
			selectedObj.setSystemSorceCode(getSystemSorceCode());
		else
			selectedObj.setSystemSorceCode(" ");
		
		selectedObj.setInsuredLastName(getInsuredLastName());
		if (getCommRteVarCodeA() != null && !getCommRteVarCodeA().equalsIgnoreCase(""))
			selectedObj.setCommRteVarCodeA(getCommRteVarCodeA());
		else
			selectedObj.setCommRteVarCodeA(" ");

		if (getCommRteVarCodeB() != null && !getCommRteVarCodeB().equalsIgnoreCase(""))
			selectedObj.setCommRteVarCodeB(getCommRteVarCodeB());
		else
			selectedObj.setCommRteVarCodeB(" ");

		if (getCommRteVarCodeC() != null && !getCommRteVarCodeC().equalsIgnoreCase(""))
			selectedObj.setCommRteVarCodeC(getCommRteVarCodeC());
		else
			selectedObj.setCommRteVarCodeC(" ");
		
		selectedObj.setSpecialClassCode(getSpecialClassCode());
		selectedObj.setPremiumClassCode(getPremiumClassCode());
		if (getPolicyStatus() != null && !getPolicyStatus().equalsIgnoreCase(""))
			selectedObj.setPolicyStatus(getPolicyStatus());
		else
			selectedObj.setPolicyStatus(" ");
		
		if (getConfirmationIdind())
			selectedObj.setConfirmationIdInd("Y");
		else
			selectedObj.setConfirmationIdInd("N");
		
		if (getConfirmationIdName() != null && !getConfirmationIdName().equalsIgnoreCase(""))
			selectedObj.setConfirmationIdName(getConfirmationIdName());
		else
			selectedObj.setConfirmationIdName(" ");
		
		if (getOriginatorCode() != null && !getOriginatorCode().equalsIgnoreCase(""))
			selectedObj.setOriginatorCode(getOriginatorCode());
		else
			selectedObj.setOriginatorCode(" ");
		
		selectedObj.setGroupProcessInd(getGroupProcessInd());
		selectedObj.setTrxCode("XA");
	}
	
	private void resetCostOfInsuranceData() {
		setCyclNo(null);
		setCompanyCode(null);
		setPolicyNumber(null);
		setReversalCode(false);
		setTrxAmount(null);
		setEffectiveDate(null);
		setProcessDate(null);
		setOrigProcessDate(null);
		setCoverageQualifier(null);
		setInsuredLastName(null);
		setCommRteVarCodeA(null);
		setCommRteVarCodeB(null);
		setCommRteVarCodeC(null);
		setOriginatorCode(null);
		setConfirmationIdind(false);
		setConfirmationIdName(null);
		
		productCode1 = SelectHelper.getDefaultValue(getUserContext(), "ProductCode");
		specialClassCode = SelectHelper.getDefaultValue(getUserContext(), "SPECIAL_CLASS_CODE");
		premiumClassCode = SelectHelper.getDefaultValue(getUserContext(), "PREMIUM_CLASS_CODE");
		systemSorceCode = SelectHelper.getDefaultValue(getUserContext(), "SystemSourceCode");
		policyStatus = SelectHelper.getDefaultValue(getUserContext(), "PolicyStatus");
		groupProcessInd = SelectHelper.getDefaultValue(getUserContext(), "GroupProcessIndicator");
	}
	
	/**
	 * Gets the Cost Of Insurance service.
	 * 
	 * @return The service.
	 */
	public CostOfInsuranceService getCostOfInsuranceService() {
		return (CostOfInsuranceService) getService("costOfInsuranceService");
	}
	
	/**
	 * Respond to a click on the <em>Cancel</em> button. Reset the page to its
	 * initial state
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("CostOfInsuranceBackingBean");
		return "COI";
	}

}
