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
import com.csc.fsg.life.pplus.arch.bo.CkptthldModel;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.service.BalancingThresholdService;
import com.csc.fsg.life.pplus.arch.service.CompanyRulesMaintenanceService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: T0202, T0199, PPLUS-2816, PPLUSDEV-8004 */

/**
 * Basic backing bean for the Balancing Threshold event.
 */
public class BalancingThresholdCustomBackingBean extends BalancingThresholdBackingBean {
	
	private static final String OPERATION_ADD = "ADD";
	private static final String OPERATION_UPDATE = "UPDATE";
	
	private FacesErrorUtil errorUtil = null;
	
	/**
	 * Default constructor.
	 */
	public BalancingThresholdCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.rules.BalancingThresholdCustom");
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
		setBalancingCheckpointThresholdsIndexTable();
	}
	
	/**
	 * 	Sets Balancing Check point Thresholds Index Table with the current records from the CKPTTHLD Table
	 */
	private void setBalancingCheckpointThresholdsIndexTable()
	{
		CkptthldModel ckptthldModel = (CkptthldModel)getBean("ckptthldModel");
		setCkptthldModelSelectedRows("");
		try{
			this.ckptthldModel = getBalancingThresholdService().getBalancingThresholdList(getUserContext(), ckptthldModel);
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
		setCkptthldModelSelectedRows("");
		setCheckpointId(null);
		setCountThreshold(new Long(0));
		setAmountThreshold(0.00);
		setLastChangeDte(null);
		setLastChgOperator(null);
		setFieldChangeInd(false);

		return "BALANCINGTHRESHOLD";
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void ckptthldModelSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		if (event.getNewValue() != null && !event.getNewValue().toString().equals("")) {
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}
				
			if (getCkptthldModelSelectedObject() != null)
				populateDetailFields(getCkptthldModelSelectedObject());
			
			setOperation(OPERATION_UPDATE);
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "BALANCINGTHRESHOLD");

			FacesContext.getCurrentInstance().renderResponse();
		}
	}
	
	/**
	 * Populate the data entry fields on the selection of particular row on
	 * the Balancing Checkpoint Thresholds Index Table
	 * 
	 * @param model
	 *            Model corresponding to the Table CKPTTHLD
	 */
	private void populateDetailFields(CkptthldModel model) {
		setCheckpointId(model.getCheckpointId());
		setCountThreshold(model.getCountThreshold());
		setAmountThreshold(model.getAmountThreshold());
		setLastChangeDte(model.getLastChangeDte());
		setLastChgOperator(model.getLastChgOperator());
	}
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processSubmit() {

		if (!isUpdateAllowed()) {
			return FacesUtils.getCurrentViewId();
		}
		if(validateData()){
			boolean result = true;
			if (operation.equalsIgnoreCase(OPERATION_ADD))
				result = processMainAdd();
			else if (operation.equalsIgnoreCase(OPERATION_UPDATE))
				result = processUpdate();

			if (result) {
				setFieldChangeInd(false);
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("BalancingThresholdBackingBean");
			}
		}
		return "BALANCINGTHRESHOLD";
	}
	
	/**
	 * Execute Add new record process in the Table CKPTTHLD
	 * 
	 * @return boolean to indicate whether Add process is successful or not
	 */
	private boolean processMainAdd() {
		boolean result = false;
		CkptthldModel ckptthldModel = (CkptthldModel)getBean("ckptthldModel");
		buildInputData(ckptthldModel);
		
		try {
			getBalancingThresholdService().addBalancingThreshold(getUserContext(), ckptthldModel);
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
			ckptthldModel = null;
		}
		catch (Exception e) {
			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addInfoMessage(message);
			ckptthldModel = null;
		}
		if(ckptthldModel != null)
			result = true;
		return result;
	}
	
	/**
	 * Execute Update existing record process in the Table CKPTTHLD
	 * 
	 * @return boolean to indicate whether Update process is successful or not
	 */
	private boolean processUpdate() {
		CkptthldModel ckptthldModel = (CkptthldModel)getBean("ckptthldModel");
		buildInputData(ckptthldModel);
		try {
			getBalancingThresholdService().updateBalancingThreshold(getUserContext(), ckptthldModel);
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
	 * Build the input data to be added/updated to the Table CKPTTHLD
	 * 
	 * @param ckptthldModel
	 * 					 Model corresponding to the Table CKPTTHLD
	 */
	private void buildInputData(CkptthldModel ckptthldModel){
		
		// Input data for the Table CKPTTHLD
		ckptthldModel.setCheckpointId(checkpointId);
		ckptthldModel.setCheckpointName(getCheckpointName());
		ckptthldModel.setCountThreshold(countThreshold);
		ckptthldModel.setAmountThreshold(amountThreshold);
		ckptthldModel.setLastChangeDte(new Date());
		ckptthldModel.setLastChgOperator(((PPlusUserContext)getUserContext()).getUserId().toUpperCase());
		ckptthldModel.setTimeStamp(new Timestamp(System.currentTimeMillis()));
		
	}
	
	/**
	 * Gets the Check point name corresponding to the selected
	 * Process File Id
	 * 
	 * @return String Check point Name.
	 */
	private String getCheckpointName(){
		String checkpointName = "";
		List<SelectItem>  checkpointIdList = getCheckpointIdOptions();
		for (SelectItem selectItem : checkpointIdList) {
			if(selectItem.getValue().toString().equalsIgnoreCase(checkpointId)){
				checkpointName = selectItem.getLabel();
				checkpointName = checkpointName.substring(selectItem.getLabel().indexOf("-")+1).trim();
				break;
			}
		}
		return checkpointName.toUpperCase();
	}
	
	/**
	 * Respond to a click on the <em>Delete</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processDelete() {
		
		if (!isUpdateAllowed()) {
			return FacesUtils.getCurrentViewId();
		}
		
		CkptthldModel ckptthldModel = (CkptthldModel)getBean("ckptthldModel");
		ckptthldModel.setCheckpointId(checkpointId);
		try {
			getBalancingThresholdService().deleteBalancingThreshold(getUserContext(), ckptthldModel);
			setOperation("");
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("BalancingThresholdBackingBean");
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
		return "BALANCINGTHRESHOLD";
	}
	
	/**
	 * validate the entered data
	 * @return boolean
	 */
	private boolean validateData() {

		if (getCheckpointId() == null
				|| getCheckpointId().trim().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage(errorUtil
					.getMessage("select_check_point_id"));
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
		FacesUtils.resetManagedBean("BalancingThresholdBackingBean");
		return "BALANCINGTHRESHOLD";
	}
	
	/**
	 * Gets the BalancingThresholdService business service.
	 * @return The service.
	 */
	public BalancingThresholdService getBalancingThresholdService()
	{
		return (BalancingThresholdService)getService("balancingThresholdService");
	}
	
	/**
	 * To check whether add/update/delete process is allowed currently in the
	 * Table CKPTTHLD
	 * 
	 * @return boolean to indicate whether add/update/delete process is allowed
	 *         or not
	 */
	private boolean isUpdateAllowed() {
		boolean updateAllowed= true;
		CompModel compModel = (CompModel) getBean("compModel");
		compModel.setCompanyCd(((PPlusUserContext)getUserContext()).getCompanyCode());
		try {
			compModel = ((CompanyRulesMaintenanceService) getService("companyRulesMaintenanceService"))
					.getUpdateModeIndicator(buildServiceParam(), compModel);
			if (compModel.getUpdateModeInd() != null && compModel.getUpdateModeInd().equalsIgnoreCase("I")) {
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("UPDATE_NOT_ALLOWED"));
				updateAllowed = false;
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

		return updateAllowed;
	}

}
