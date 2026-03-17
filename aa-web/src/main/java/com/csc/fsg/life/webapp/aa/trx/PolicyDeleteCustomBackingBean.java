package com.csc.fsg.life.webapp.aa.trx;

import java.sql.SQLException;
import java.text.ParseException;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.aa.arch.bo.BetrxModel;
import com.csc.fsg.life.aa.arch.service.PolicyDeleteService;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.webapp.aa.common.AaSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: PPLUSDEV-15756, ENH1524 */

public class PolicyDeleteCustomBackingBean extends PolicyDeleteBackingBean {

	private static final String OPERATION_ADD = "ADD";
	private static final String OPERATION_UPDATE = "UPDATE";
	private static final String OPERATION_CLONE = "CLONE";

	private FacesErrorUtil errorUtil = null;

	/**
	 * Default constructor.
	 */
	public PolicyDeleteCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.aa.trx.PolicyDeleteCustom");
	}

	/**
	 * Gets the Policy Delete business service.
	 * 
	 * @return The service.
	 */
	public PolicyDeleteService getPolicyDeleteService() {
		return (PolicyDeleteService) getService("policyDeleteService");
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
		setPolicyDeleteIndex();
	}

	/**
	 * Sets Policy Add Transaction Index List box with the current records from
	 * the BETRX Table
	 */
	private void setPolicyDeleteIndex() {
		AaSessionData session = (AaSessionData) getSessionData();
		BetrxModel model = (BetrxModel) getBean("betrxModel");

		try {
			if (session.getSeqNum() != null && session.getSeqNum() > 0) {
				this.betrxModel
						.add(getPolicyDeleteService().getPolicyDeleteRecord(getUserContext(), session.getSeqNum()));
			} else {
				model.setPolicyNumber(session.getPolicyNumber());
				model.setCycleNumber(session.getCycleIdentifier());
				this.betrxModel = getPolicyDeleteService().getPolicyDeleteData(getUserContext(), model);
				if (betrxModel != null && betrxModel.size() == 1)
					selectRow = "Y";
				else
					selectRow = "N";
			}

			if (betrxModel.size() > 200) {
				errorUtil.addBundleMessage("search_refinement_required");
				betrxModel.remove(200);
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
		return "POLDEL";
	}

	private void postSuccessFulTransaction() {
		AaSessionData session = (AaSessionData) getSessionData();
		session.reset();
		if (operation.equalsIgnoreCase(OPERATION_ADD) || operation.equalsIgnoreCase(OPERATION_CLONE))
			session.setSeqNum(getPolicyDeleteService().getMaxSequenceNumber(getUserContext()));
		else if (operation.equalsIgnoreCase(OPERATION_UPDATE))
			session.setSeqNum(getBetrxModelSelectedObject().getSeqNumber());

		setFieldChangeInd(false);
		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		FacesUtils.resetManagedBean("PolicyDeleteBackingBean");
	}

	private boolean processUpdate() {
		boolean result = true;
		BetrxModel selectedObj = getBetrxModelSelectedObject();
		buildInputData(selectedObj);
		try {
			if (validate(selectedObj)) {
				getPolicyDeleteService().updatePolicyDeleteData(getUserContext(), selectedObj);
			} else {
				result = false;
			}
		} catch (DataAccessException de) {
			if (de.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) de.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				de.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + de.getMessage());
			}
		}
		return result;
	}

	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void betrxModelSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException {

		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getBetrxModelSelectedObject() != null) {
			populateDetailFields(getBetrxModelSelectedObject());
			setOperation(OPERATION_UPDATE);
		} else {
			resetPolicyData();
			setOperation("");
		}

		if (selectRow != null && selectRow == "Y")
			selectRow = "N";

		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "POLDEL");

		FacesContext.getCurrentInstance().renderResponse();

	}

	/**
	 * Execute Add new record process in the Table BETRX
	 * 
	 * @return boolean to indicate whether Add process is successful or not
	 */
	private boolean processMainAdd() {
		boolean result = false;
		BetrxModel model = (BetrxModel) getBean("betrxModel");
		buildInputData(model);
		try {
			if (validate(model)) {
				getPolicyDeleteService().insertPolicyDeleteData(getUserContext(), model);
			} else {
				model = null;
			}
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
			model = null;
		}
		if (model != null)
			result = true;
		return result;
	}

	private void buildInputData(BetrxModel model) {
		model.setSeqNumber(model.getSeqNumber());
		model.setCycleNumber(cycleNumber);
		model.setCompanyCode(companyCode);
		model.setPolicyNumber(DAOUtils.getJustifiedString(policyNumber, 15));
		model.setTrxCode(trxCode);
		if (!groupIndCode.equalsIgnoreCase(""))
			model.setGroupProcessInd(groupIndCode);
		else
			model.setGroupProcessInd("");
		if (reversalCode != false)
			model.setReversalCode("R");
		else
			model.setReversalCode(" ");
		model.setEffectiveDate(effectiveDate);
		model.setProcessDate(processDate);
		if(getOrigProcessDate()== null) {
			try {
				model.setOrigProcessDate(DateHelper.parseDate9s("00010101", "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}else
			model.setOrigProcessDate(origProcessDate);
		model.setProductCode1(productCode1);
		if (!originatorCode.equalsIgnoreCase(""))
			model.setOriginatorCode(originatorCode);
		else
			model.setOriginatorCode(" ");
		
		if (!confirmationId.equalsIgnoreCase(""))
			model.setConfirmationId(confirmationId);
		else
			model.setConfirmationId(" ");
		
		if (confirmationIdInd != false)
			model.setConfirmationIdInd("Y");
		else
			model.setConfirmationIdInd("N");

		if (!oldPolicyNumber.equalsIgnoreCase(""))
			model.setOldPolicyNumber(DAOUtils.getJustifiedString(oldPolicyNumber, 15));
		else
			model.setOldPolicyNumber("               ");
		if (!newPolicyNumber.equalsIgnoreCase(""))
			model.setNewPolicyNumber(DAOUtils.getJustifiedString(newPolicyNumber, 15));
		else
			model.setNewPolicyNumber("               ");

		model.setSystemSourceCode("V1");
	}

	public boolean validate(BetrxModel model) {
		boolean result = false;
		if (!model.getTrxCode().equalsIgnoreCase("EE")) {
			result = true;
		} else {
			if (model.getOldPolicyNumber().equalsIgnoreCase("               ")) {
				errorUtil.addBundleMessage("key_change_Info");
			} else if (model.getNewPolicyNumber().equalsIgnoreCase("               ")) {
				errorUtil.addBundleMessage("key_change_Info");
			} else
				result = true;
		}

		return result;
	}

	/**
	 * Set the page to initiate Add operation
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String initiateAddProcess() {

		setOperation(OPERATION_ADD);
		resetPolicyData();
		if (selectRow != null && selectRow == "Y")
			selectRow = "N";
		return "POLDEL";
	}

	private void resetPolicyData() {
		setCycleNumber(null);
		setCompanyCode(null);
		setPolicyNumber(null);
		setTrxCode(null);
		setReversalCode(false);
		setEffectiveDate(null);
		setProcessDate(null);
		setOrigProcessDate(null);
		setProductCode1(null);
		setOriginatorCode(null);
		setConfirmationId(null);
		setConfirmationIdInd(false);
		setOldPolicyNumber(null);
		setNewPolicyNumber(null);
		setGroupIndCode(null);
	}

	/**
	 * Populate the data entry fields on the selection of particular row on the
	 * Policy Delete Transaction List box
	 * 
	 * @param betrxModel
	 *            Model corresponding to the Table BETRX
	 * 
	 */
	private void populateDetailFields(BetrxModel record) {
		setCycleNumber(record.getCycleNumber());
		setCompanyCode(record.getCompanyCode());
		setPolicyNumber(record.getPolicyNumber());
		setTrxCode(record.getTrxCode());
		if (record.getReversalCode().equalsIgnoreCase("R"))
			setReversalCode(true);
		else
			setReversalCode(false);
		setEffectiveDate(record.getEffectiveDate());
		setProcessDate(record.getProcessDate());
		setOrigProcessDate(record.getOrigProcessDate());
		setProductCode1(record.getProductCode1());
		setOriginatorCode(record.getOriginatorCode());
		setConfirmationId(record.getConfirmationId());
		if (record.getConfirmationIdInd().equalsIgnoreCase("Y"))
			setConfirmationIdInd(true);
		else
			setConfirmationIdInd(false);
		setOldPolicyNumber(record.getOldPolicyNumber());
		setNewPolicyNumber(record.getNewPolicyNumber());
		setGroupIndCode(record.getGroupProcessInd());
	}

	/**
	 * Respond to a click on the <em>Cancel</em> button. Reset the page to its
	 * initial state
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("PolicyDeleteBackingBean");
		return "POLDEL";
	}

	/**
	 * Respond to a click on the <em>Delete</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processDelete() {

		BetrxModel selectedObj = getBetrxModelSelectedObject();
		try {
			getPolicyDeleteService().deletePolicyDeleteData(getUserContext(), selectedObj.getSeqNumber());
			setOperation("");
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("PolicyDeleteBackingBean");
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

		return "POLDEL";
	}

	public void initiateCloneProcess() {

		setOperation(OPERATION_CLONE);
	}

	private boolean processClone() {
		boolean result = false;
		BetrxModel betrxModelObj = (BetrxModel) getBean("betrxModel");
		buildInputData(betrxModelObj);
		try {
			getPolicyDeleteService().insertPolicyDeleteData(getUserContext(), betrxModelObj);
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

}
