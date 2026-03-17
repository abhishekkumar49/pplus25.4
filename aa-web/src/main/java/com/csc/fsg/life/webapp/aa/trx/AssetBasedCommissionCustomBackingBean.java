package com.csc.fsg.life.webapp.aa.trx;

/* Modifications PPLUSDEV-16460 , PPLUSDEV-15756, ENH1524 */
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.ParseException;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.AbcTrxModel;
import com.csc.fsg.life.aa.arch.service.AssetBasedCommissionService;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.webapp.aa.common.AaSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;


public class AssetBasedCommissionCustomBackingBean extends AssetBasedCommissionBackingBean {

	private FacesErrorUtil errorUtil = null;
	private static final String OPERATION_ADD = "ADD";
	private static final String OPERATION_UPDATE = "UPDATE";
	private static final String OPERATION_CLONE = "CLONE";
	
	/**
	 * Default constructor.
	 */
	public AssetBasedCommissionCustomBackingBean() {
	
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.aa.trx.AssetBasedCommissionCustom");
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
		setAbcTrxIndex();
	}
	
	/**
	 * Sets ABC Transaction Index List box with the current records from
	 * the ABCTRX Table
	 */
	private void setAbcTrxIndex() {
		AaSessionData session = (AaSessionData) getSessionData();
		AbcTrxModel model = (AbcTrxModel) getBean("abcTrxModel");

		try {
			if (session.getSeqNum() != null && session.getSeqNum() > 0) {
				this.abcTrxModel.add(getAbcService().getDataByPrimaryKey(getUserContext(), session.getSeqNum()));
			} else {
				model.setPolicyNumber(session.getPolicyNumber());
				model.setCyclNo(session.getCycleIdentifier());
				model.setPlanCode(session.getPlanCode());
				this.abcTrxModel= getAbcService().getAbcTrxData(getUserContext(), model);
				if (abcTrxModel != null && abcTrxModel.size() == 1)
					selectRow = "Y";
				else
					selectRow = "N";
			}
			if (abcTrxModel.size() > 200) {
				errorUtil.addBundleMessage("search_refinement_required");
				abcTrxModel.remove(200);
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
		return "ABC";
	}
	
	private void postSuccessFulTransaction() {
		AaSessionData session = (AaSessionData) getSessionData();
		session.reset();
		if (operation.equalsIgnoreCase(OPERATION_ADD) || operation.equalsIgnoreCase(OPERATION_CLONE))
			session.setSeqNum(getAbcService().getMaxSequenceNumber(getUserContext()));
		else if (operation.equalsIgnoreCase(OPERATION_UPDATE))
			session.setSeqNum(getAbcTrxModelSelectedObject().getSeqNum());
		
		setFieldChangeInd(false);
		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		FacesUtils.resetManagedBean("AssetBasedCommissionBackingBean");
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void abcTrxModelSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getAbcTrxModelSelectedObject() != null) {
			populateDetailFields(getAbcTrxModelSelectedObject());
			setOperation(OPERATION_UPDATE);
		} else {
			resetAssetBasedCommissionData();
			setOperation("");
		}
		
		if (selectRow != null && selectRow == "Y")
			selectRow = "N";
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "ABC");

		FacesContext.getCurrentInstance().renderResponse();
	}
	/**
	 * Set the page to initiate Add operation
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String initiateAddProcess() {

		setOperation(OPERATION_ADD);
		resetAssetBasedCommissionData();
		setAbcTrxModelSelectedRows("");
		if (selectRow != null && selectRow == "Y")
			selectRow = "N";
		
		return "ABC";
	}
	
	public void initiateCloneProcess() {

		setOperation(OPERATION_CLONE);
	}
	
	/**
	 * Execute Add new record process in the Tables EATRX and EATRX_AGT
	 * 
	 * @return boolean to indicate whether Add process is successful or not
	 */
	@SuppressWarnings("unused")
	private boolean processMainAdd() throws BusinessException {
		boolean result = false;
		AbcTrxModel abctrxModel = (AbcTrxModel) getBean("abcTrxModel");
		buildInputData(abctrxModel);
		try {
			getAbcService().insertAssetBasedCommissionData(getUserContext(), abctrxModel);
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
			abctrxModel = null;
		}
		if (abctrxModel != null)
			result = true;
		return result;
	}

	/**
	 * Execute Update existing record process in the Table ABCTRX
	 * 
	 * @return boolean to indicate whether Update process is successful or not
	 * @throws BusinessException 
	 */
	private boolean processUpdate() throws BusinessException {
		AbcTrxModel selectedObj = getAbcTrxModelSelectedObject();
		buildInputData(selectedObj);
		try {
			getAbcService().updateAssetBasedCommissionData(getUserContext(), selectedObj);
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
		AbcTrxModel abctrxModelObj = (AbcTrxModel) getBean("abcTrxModel");
		buildInputData(abctrxModelObj);
		try {
			getAbcService().insertAssetBasedCommissionData(getUserContext(), abctrxModelObj);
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
		AbcTrxModel selectedObj = getAbcTrxModelSelectedObject();
		try {
			getAbcService().deleteAssetBasedCommissionData(getUserContext(), selectedObj.getSeqNum());
			setOperation("");
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("AssetBasedCommissionBackingBean");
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
		return "ABC";
	}

	/**
	 * Populate the data entry fields on the selection of particular row on the
	 * Payment Transaction List box
	 * 
	 * @param abcTrxModel
	 *            Model corresponding to the Table ABCTRX
	
	 */
	private void populateDetailFields(AbcTrxModel  record) {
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
		setProductCode1(record.getProductCode1());
		setOriginatorCode(record.getOriginatorCode());
		setSystemSorceCode(record.getSystemSorceCode());
		
		if(record.getConfirmationIdind().equalsIgnoreCase("Y"))
			setConfirmationIdind(true);
		else
			setConfirmationIdind(false);
		
		setConfirmationIdName(record.getConfirmationIdName());
		setGroupProcessInd(record.getGroupProcessInd());
		setPlanCode(record.getPlanCode());
		setLineOfBusiness(record.getLineOfBusiness());
		setPriorAccountValue(record.getPriorAccountValue());
		setCurrentAccountValue(record.getCurrentAccountValue());
		setMinimumAssetValue(record.getMinimumAssetValue().doubleValue());
		setLastValuationDate(record.getLastValuationDate());
		setNextValuationDate(record.getNextValuationDate());
		setWaitingPeriod(record.getWaitingPeriod());
		setStatutoryCompanyCode(record.getStatutoryCompanyCode());
		setAbcValuationFrequency(record.getAbcValuationFrequency());
		setAbcValuationMethod(record.getAbcValuationMethod());
	}
	
	/**
	 * Build the input data to be added/updated to the Table ABCTRX
	 * 
	 * @param model
	 *            Model corresponding to the Table ABCTRX
	 */
	private void buildInputData(AbcTrxModel selectedObj) {
		selectedObj.setSeqNum(selectedObj.getSeqNum());
		selectedObj.setCyclNo(getCyclNo());
		selectedObj.setCompanyCode(getCompanyCode());
		if (getStatutoryCompanyCode() != null && !getStatutoryCompanyCode().equalsIgnoreCase(""))
			selectedObj.setStatutoryCompanyCode(getStatutoryCompanyCode());
		else
			selectedObj.setStatutoryCompanyCode(" ");
		
		selectedObj.setPolicyNumber(DAOUtils.getJustifiedString(getPolicyNumber(), 15));
		if (getPlanCode() != null && !getPlanCode().equalsIgnoreCase(""))
			selectedObj.setPlanCode(getPlanCode());
		else
			selectedObj.setPlanCode(" ");
		
		selectedObj.setLineOfBusiness(getLineOfBusiness());
		if (getReversalCode())
			selectedObj.setReversalCode("R");
		else
			selectedObj.setReversalCode(" ");
		
		if (getTrxAmount() != null)
			selectedObj.setTrxAmount(getTrxAmount());
		else
			selectedObj.setTrxAmount(0.0);
		
		if (getPriorAccountValue() != null)
			selectedObj.setPriorAccountValue(getPriorAccountValue());
		else
			selectedObj.setPriorAccountValue(0.0);
		
		if (getCurrentAccountValue() != null && !getCurrentAccountValue().equals(0.0))
			selectedObj.setCurrentAccountValue(getCurrentAccountValue());
		else
			selectedObj.setCurrentAccountValue(0.0);
		
		if (getMinimumAssetValue() != null && !getMinimumAssetValue().equals(0.0))
			selectedObj.setMinimumAssetValue(new BigDecimal(getMinimumAssetValue()));
		else
			selectedObj.setMinimumAssetValue(new BigDecimal(0.0));
		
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
		selectedObj.setLastValuationDate(getLastValuationDate());
		selectedObj.setNextValuationDate(getNextValuationDate());
		selectedObj.setAbcValuationFrequency(getAbcValuationFrequency());
		selectedObj.setAbcValuationMethod(getAbcValuationMethod());
		selectedObj.setWaitingPeriod(getWaitingPeriod());
		if (getSystemSorceCode() != null)
			selectedObj.setSystemSorceCode(getSystemSorceCode());
		else
			selectedObj.setSystemSorceCode("");
		
		if (getConfirmationIdind())
			selectedObj.setConfirmationIdind("Y");
		else
			selectedObj.setConfirmationIdind("N");
		
		if (getConfirmationIdName() != null && !getConfirmationIdName().equalsIgnoreCase(""))
			selectedObj.setConfirmationIdName(getConfirmationIdName());
		else
			selectedObj.setConfirmationIdName(" ");
		
		if (getOriginatorCode() != null && !getOriginatorCode().equalsIgnoreCase(""))
			selectedObj.setOriginatorCode(getOriginatorCode());
		else
			selectedObj.setOriginatorCode(" ");
		
		selectedObj.setTrxCode("ABC");
		selectedObj.setGroupProcessInd(getGroupProcessInd());
	}
	
	private void resetAssetBasedCommissionData() {
		setCyclNo(null);
		setCompanyCode(null);
		setPolicyNumber(null);
		setReversalCode(false);
		setTrxAmount(null);
		setEffectiveDate(null);
		setProcessDate(null);
		setOrigProcessDate(null);
		setOriginatorCode(null);
		setPlanCode(null);
		setLineOfBusiness(null);
		setPriorAccountValue(null);
		setCurrentAccountValue(null);
		setMinimumAssetValue(null);
		setLastValuationDate(null);
		setNextValuationDate(null);
		setWaitingPeriod(null);
		setConfirmationIdind(false);
		setConfirmationIdName(null);
		setStatutoryCompanyCode(null);
		
		productCode1 = SelectHelper.getDefaultValue(getUserContext(), "ProductCode");
		abcValuationFrequency = SelectHelper.getDefaultValue(getUserContext(), "ABC_VAL_FREQ");
		abcValuationMethod = SelectHelper.getDefaultValue(getUserContext(), "ABC_VAL_METHOD");
		systemSorceCode = SelectHelper.getDefaultValue(getUserContext(), "SystemSourceCode");
		groupProcessInd = SelectHelper.getDefaultValue(getUserContext(), "GroupProcessIndicator");
	}
		
	/**
	 * Gets the ABCTrx business service.
	 * 
	 * @return The service.
	 */
	public AssetBasedCommissionService getAbcService() {
		return (AssetBasedCommissionService) getService("assetBasedCommissionService");
	}
	
	/**
	 * Respond to a click on the <em>Cancel</em> button. Reset the page to its
	 * initial state
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("AssetBasedCommissionBackingBean");
		return "ABC";
	}

}
