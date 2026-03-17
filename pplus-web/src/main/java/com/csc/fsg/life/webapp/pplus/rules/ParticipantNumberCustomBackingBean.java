package com.csc.fsg.life.webapp.pplus.rules;

import java.sql.SQLException;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.pplus.arch.bo.ParticipantNumberModel;
import com.csc.fsg.life.pplus.arch.service.ParticipantNumberService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1319 */

public class ParticipantNumberCustomBackingBean extends ParticipantNumberBackingBean {

	private static final String OPERATION_ADD = "ADD";
	private static final String OPERATION_UPDATE = "UPDATE";
	private FacesErrorUtil errorUtil = null;

	/**
	 * Default constructor.
	 */
	public ParticipantNumberCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.rules.ParticipantNumberCustom");

	}

	public ParticipantNumberService getParticipantNumberService() {
		return (ParticipantNumberService) getService("participantNumberService");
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
		/**
		 * To avoid rendering of unwanted Summary Bar, clear context
		 */
		((PPlusUserContext) getUserContext()).clearContext();
		super.init();

		if (getOperation() == null || getOperation().isEmpty())
			setOperation("INQUIRY");

		setCompanyParticipantNumbersIndex();

	}

	private void setCompanyParticipantNumbersIndex() {
		ParticipantNumberModel participantNumberModel = (ParticipantNumberModel) getBean("participantNumberModel");
		setParticipantNumberModelSelectedRows("");
		participantNumberModel.setCompanyCode(getUserContext().getCompanyCode());
		try {
			this.participantNumberModel = getParticipantNumberService().getParticipantNumberList(getUserContext(),
					participantNumberModel);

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

	public String processAdd() {
		setOperation(OPERATION_ADD);
		setStatCompanycode(null);
		setExtractType(null);
		setPartNumber(null);

		return "PARTICIPANTNUMBER";
	}

	public String processSubmit() {
		if (validateData()) {
			boolean result = true;
			if (operation.equalsIgnoreCase(OPERATION_ADD))
				result = processMainAdd();
			else if (operation.equalsIgnoreCase(OPERATION_UPDATE))
				result = processUpdate();

			if (result) {
				setFieldChangeInd(false);
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("ParticipantNumberBackingBean");
			}
		}
		return "PARTICIPANTNUMBER";
	}

	private boolean validateData() {
		
		if (operation != null && operation.equals(OPERATION_ADD)) {
			if (statCompanycode == null || statCompanycode.trim().length() == 0)
				FacesUtils.addErrorMessage(errorUtil.getMessage("required_fields"));
			
			if (extractType == null || extractType.trim().length() == 0)
				FacesUtils.addErrorMessage(errorUtil.getMessage("required_fields"));
			
			if (!FacesUtils.hasErrorMessages() && isDuplicateRecord()) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("already_exist"));
			}
		}
		
		if (partNumber == null || partNumber.trim().length() == 0) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("required_fields"));
		}
		if(extractType.trim().equalsIgnoreCase("DTCC")){
			if(partNumber.trim().length() > 4){
				FacesUtils.addErrorMessage(errorUtil.getMessage("participant_number_length"));
			}
		}
		if (FacesUtils.hasErrorMessages())
			return false;
					
		return true;
	}

	@SuppressWarnings("unchecked")
	private boolean isDuplicateRecord() {
		boolean isDuplicate  = false;
		if (this.participantNumberModel != null && this.participantNumberModel.size() > 0) {
			for (ParticipantNumberModel model : ((List<ParticipantNumberModel>) this.participantNumberModel))
				if (model.getStatCompanycode().equalsIgnoreCase(statCompanycode)
						&& model.getExtractType().equalsIgnoreCase(extractType)) {
					isDuplicate = true;
					break;
				}
		}

		return isDuplicate;
	}

	/**
	 * Execute Update existing record process in the Table VENEXT
	 * 
	 * @return boolean to indicate whether Update process is successful or not
	 */
	private boolean processUpdate() {
		ParticipantNumberModel participantNumberModel = (ParticipantNumberModel) getBean("participantNumberModel");
		try {
			buildInputData(participantNumberModel);
			getParticipantNumberService().updateParticipantNumber(getUserContext(), participantNumberModel);
			return true;
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException be) {
			FacesUtils.addInfoMessage(be.getMessage());
		} 
		return false;
	}

	private boolean processMainAdd() {
		ParticipantNumberModel participantNumberModel = (ParticipantNumberModel) getBean("participantNumberModel");
		try {
			buildInputData(participantNumberModel);
			getParticipantNumberService().addParticipantNumber(getUserContext(), participantNumberModel);
			return true;
			
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException e) {
			FacesUtils.addInfoMessage(e.getMessage());
		}
		return false;
	}

	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void participantNumberModelSelectedRowChanged(ValueChangeEvent event) {

		if (event.getNewValue() != null && !event.getNewValue().toString().equals("")) {
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}

			if (getParticipantNumberModelSelectedObject() != null)
				populateDetailFields(getParticipantNumberModelSelectedObject());

			setOperation(OPERATION_UPDATE);
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "PARTICIPANTNUMBER");

			FacesContext.getCurrentInstance().renderResponse();
		}
	}

	private void populateDetailFields(ParticipantNumberModel model) {
		setStatCompanycode(model.getStatCompanycode());
		setExtractType(model.getExtractType());
		setPartNumber(model.getPartNumber());
	}

	private void buildInputData(ParticipantNumberModel participantNumberModel) {
		participantNumberModel.setCompanyCode(getUserContext().getCompanyCode());
		participantNumberModel.setStatCompanycode(statCompanycode);
		participantNumberModel.setExtractType(extractType);
		participantNumberModel.setPartNumber(partNumber);
	}

	/**
	 * Respond to a click on the <em>Cancel</em> button. Reset the page to its
	 * initial state
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("ParticipantNumberBackingBean");
		return "PARTICIPANTNUMBER";
	}

	/**
	 * Respond to a click on the <em>Delete</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processDelete() {
		ParticipantNumberModel participantNumberModel = (ParticipantNumberModel) getBean("participantNumberModel");
		try {
			buildInputData(participantNumberModel);
			getParticipantNumberService().deleteParticipantNumber(getUserContext(), participantNumberModel);
			setOperation("");
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("ParticipantNumberBackingBean");
		} catch (DataAccessException e) {
			if (e.getCause() instanceof SQLException) {
				String sqlState = ((SQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			} else {
				e.printStackTrace();
				FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
			}
		} catch (BusinessException be) {
			FacesUtils.addInfoMessage(be.getMessage());
		} 

		return "PARTICIPANTNUMBER";
	}
}
