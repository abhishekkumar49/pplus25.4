package com.csc.fsg.life.webapp.pplus.rules;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.pplus.arch.bo.CtltotModel;
import com.csc.fsg.life.pplus.arch.bo.Ctltots2Model;
import com.csc.fsg.life.pplus.arch.service.ExternalTotalsService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: T0202, T0199, PPLUS-2816 */

/**
 * Basic backing bean for the ExternalTotals event.
 */
public class ExternalTotalsCustomBackingBean extends ExternalTotalsBackingBean {
	
	private static final String OPERATION_ADD = "ADD";
	private static final String OPERATION_UPDATE = "UPDATE";
	
	private FacesErrorUtil errorUtil = null;
	
	/**
	 * Default constructor.
	 */
	public ExternalTotalsCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.rules.ExternalTotalsCustom");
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
		((PPlusUserContext)getUserContext()).clearContext();
		super.init();
		setExternalTotalsIndex();
	}
	
	/**
	 * 	Sets ExternalTotals Index List box with the current records from the 
	 * 	CTLTOT and CTLTOTS2 Tables
	 */
	private void setExternalTotalsIndex()
	{
		CtltotModel ctltotModel = (CtltotModel)getBean("ctltotModel");
		
		setCtltotModelSelectedRows("");
		try{
			this.ctltotModel = getExternalTotalsService().getExternalControlTotalsList(getUserContext(), ctltotModel);
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
		} catch(Exception e){
			e.printStackTrace();
		}
	}
	
	/**
	 * Set the page to perform Add operation
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processAdd() {

		setOperation(OPERATION_ADD);
		setCtltotModelSelectedRows("");
		setProcessDte(null);
		setProcessFileId(null);
		setRecordCount(new Long(0));
		setRegularAmount(0.00);
		setReversalAmount(0.00);
		setLastChangeDte(null);
		setLastChgOperator(null);
		setFieldChangeInd(false);

		return "EXTERNALTOTALS";
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void ctltotModelSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}
				
			if (getCtltotModelSelectedObject() != null)
				populateDetailFields(getCtltotModelSelectedObject());
			
			setOperation(OPERATION_UPDATE);
			FacesContext.getCurrentInstance().getApplication()
					.getNavigationHandler().handleNavigation(
							FacesContext.getCurrentInstance(), null,
							"EXTERNALTOTALS");

			FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Populate the data entry fields on the selection of particular row on
	 * the External Totals Index List box
	 * 
	 * @param ctltotModel
	 *            Model corresponding to the Table CTLTOT
	 */
	private void populateDetailFields(CtltotModel model) {
		setProcessDte(model.getProcessDte());
		setProcessFileId(model.getProcessFileId());
		setRecordCount(model.getRecordCount());
		setRegularAmount(model.getRegularAmount());
		setReversalAmount(model.getReversalAmount());
		setLastChangeDte(model.getLastChangeDte());
		setLastChgOperator(model.getLastChgOperator());
	}
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processSubmit() {

		if(validateData()){
			boolean result = true;
			if (operation.equalsIgnoreCase(OPERATION_ADD))
				result = processMainAdd();
			else if (operation.equalsIgnoreCase(OPERATION_UPDATE))
				result = processUpdate();

			if (result) {
				setFieldChangeInd(false);
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("ExternalTotalsBackingBean");
			}
		}
		return "EXTERNALTOTALS";
	}
	
	/**
	 * Execute Add new record process in the Tables CTLTOT and CTLTOTS2
	 * 
	 * @return boolean to indicate whether Add process is successful or not
	 */
	private boolean processMainAdd() {
		boolean result = false;
		CtltotModel ctltotModel = (CtltotModel)getBean("ctltotModel");
		Ctltots2Model ctltots2Model = (Ctltots2Model)getBean("ctltots2Model");
		buildInputData(ctltotModel, ctltots2Model);
		
		try {
			getExternalTotalsService().addExternalControlTotals(
					getUserContext(), ctltotModel, ctltots2Model);
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
			ctltotModel = null;
		} catch (Exception e) {
			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addInfoMessage(message);
			ctltotModel = null;
		}
		if(ctltotModel != null)
			result = true;
		return result;
	}
	
	/**
	 * Execute Update existing record process in the Tables CTLTOT and CTLTOTS2
	 * 
	 * @return boolean to indicate whether Update process is successful or not
	 */
	private boolean processUpdate() {
		CtltotModel ctltotModel = (CtltotModel) getBean("ctltotModel");
		Ctltots2Model ctltots2Model = (Ctltots2Model) getBean("ctltots2Model");
		buildInputData(ctltotModel, ctltots2Model);
		try {
			getExternalTotalsService().updateExternalControlTotals(getUserContext(), ctltotModel, ctltots2Model);
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
            return false;
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return false;
		}
		
		return true;
	}
	
	/**
	 * Build the input data to be added/updated to the Tables
	 * CTLTOT and CTLTOTS2
	 * 
	 * @param ctltotModel
	 * 					 Model corresponding to the Table CTLTOT
	 * @param ctltots2Model
	 * 					  Model corresponding to the Table CTLTOTS2
	 */
	private void buildInputData(CtltotModel ctltotModel, Ctltots2Model ctltots2Model){
		// Input data for the Table CTLTOT
		ctltotModel.setProcessDte(processDte);
		ctltotModel.setProcessStepId("099");
		ctltotModel.setConcProcessId(new Integer(1));
		ctltotModel.setProcessFileId(processFileId);
		ctltotModel.setProcessStepName("USER ENTERED CONTROL TOTALS");
		ctltotModel.setProcessFileName(getProcessFileName());
		ctltotModel.setRecordCount(new Long(0));
		ctltotModel.setRegularAmount(new Double(0));
		ctltotModel.setReversalAmount(new Double(0));
		ctltotModel.setLastChangeDte(new Date());
		ctltotModel.setLastChgOperator(((PPlusUserContext)getUserContext()).getUserId().toUpperCase());
		ctltotModel.setTimeStamp(new Timestamp(System.currentTimeMillis()));
		
		// Input data for the Table CTLTOTS2
		ctltots2Model.setProcessDte(processDte);
		ctltots2Model.setProcessStepId("099");
		ctltots2Model.setConcProcessId(new Integer(1));
		ctltots2Model.setProcessFileId(processFileId);
		ctltots2Model.setSequenceNum(new Integer(1));
		ctltots2Model.setControlType("TOTAL");
		ctltots2Model.setRecordCount(recordCount);
		ctltots2Model.setRegularAmount(regularAmount);
		ctltots2Model.setReversalAmount(reversalAmount);
	}
	
	/**
	 * Gets the Process file name corresponding to the selected
	 * Process File Id
	 * 
	 * @return String Process File Name.
	 */
	private String getProcessFileName(){
		String processFileName = "";
		List<SelectItem>  fileIdList = getProcessFileIdOptions();
		for (SelectItem selectItem : fileIdList) {
			if(selectItem.getValue().toString().equalsIgnoreCase(processFileId)){
				processFileName = selectItem.getLabel().split("-")[1].trim();
				break;
			}
		}
		return processFileName;
	}
	
	/**
	 * Respond to a click on the <em>Delete</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processDelete() {
		
		CtltotModel ctltotModel = (CtltotModel)getBean("ctltotModel");
		Ctltots2Model ctltots2Model = (Ctltots2Model)getBean("ctltots2Model");
		
		ctltotModel.setProcessDte(processDte);
		ctltotModel.setProcessStepId("099");
		ctltotModel.setConcProcessId(new Integer(1));
		ctltotModel.setProcessFileId(processFileId);
		
		ctltots2Model.setProcessDte(processDte);
		ctltots2Model.setProcessStepId("099");
		ctltots2Model.setConcProcessId(new Integer(1));
		ctltots2Model.setProcessFileId(processFileId);
		
		try {
			getExternalTotalsService().deleteExternalControlTotals(
					getUserContext(), ctltotModel, ctltots2Model);
			setOperation("");
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("ExternalTotalsBackingBean");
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
		return "EXTERNALTOTALS";
	}
	
	/**
	 * validate the entered data
	 * @return boolean
	 */
	private boolean validateData() {

		if (getProcessFileId() == null
				|| getProcessFileId().trim().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage(errorUtil
					.getMessage("select_process_file_id"));
		}
		if (FacesUtils.hasErrorMessages())
			return false;

		return true;
	}

	/**
	 * Respond to a click on the <em>Cancel</em> button.
	 * Reset the page to its initial state
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("ExternalTotalsBackingBean");
		return "EXTERNALTOTALS";
	}
	
	/**
	 * Gets the ExternalTotalsService business service.
	 * @return The service.
	 */
	public ExternalTotalsService getExternalTotalsService()
	{
		return (ExternalTotalsService)getService("externalTotalsService");
	}

}
