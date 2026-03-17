package com.csc.fsg.life.webapp.pplus.rules;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.pplus.arch.bo.CompModel;
import com.csc.fsg.life.pplus.arch.bo.VendorExtract;
import com.csc.fsg.life.pplus.arch.bo.VenextModel;
import com.csc.fsg.life.pplus.arch.service.CompanyRulesMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.VendorExtractRuleService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1247, T0202, T0199, PPLUS-1940,PPLUSDEV-4348,PPLUSDEV-4342, PPLUSDEV-8004 */

public class VendorExtractRuleCustomBackingBean extends
		VendorExtractRuleBackingBean {
	private static final String OPERATION_ADD = "ADD";
	private static final String OPERATION_UPDATE = "UPDATE";

	private FacesErrorUtil errorUtil = null;

	/**
	 * Default constructor.
	 */
	public VendorExtractRuleCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.pplus.rules.VendorExtractRuleCustom");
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

		setRulesIndexTable();
	}

	/**
	 * Sets Index Table with the current records from the VENEXT Table
	 */
	private void setRulesIndexTable() {
		VenextModel venextModel = (VenextModel) getBean("venextModel");
		setVenextModelSelectedRows("");
		try {
			this.venextModel = getVendorExtractRuleService().getVenextList(
					getUserContext(), venextModel);

			Iterator iter = this.venextModel.iterator();
			while (iter.hasNext()) {
				VenextModel model = (VenextModel) iter.next();
				if (model.getLastExtractDate() == null || model.getLastExtractDate().toString().trim().equals("")) {
					model.setLastExtractDate(DateHelper.parseDate("00010101"));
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
		} catch (Exception e) {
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
		setVenextModelSelectedRows("");
		setVendorId(null);
		setExtractType(null);
		setExtractFrequencyCode(null);
		setCourseId(null);
		setVendorCourseId(null);
		setLastChgDate(null);
		setLastChgOperator(null);
		setFieldChangeInd(false);
		setNextExtractDate(null);
		setLastExtractDate(null);

		return "VENDOREXTRACTRULES";
	}

	/**
	 * Gets the VendorExtractRuleService business service.
	 * 
	 * @return The service.
	 */
	public VendorExtractRuleService getVendorExtractRuleService() {
		return (VendorExtractRuleService) getService("vendorExtractRuleService");
	}

	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void venextModelSelectedRowChanged(ValueChangeEvent event)
			throws ServiceManagerException, BusinessException {
		if (event.getNewValue() != null && !event.getNewValue().toString().equals("")) {
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}

			if (getVenextModelSelectedObject() != null)
				populateDetailFields(getVenextModelSelectedObject());
			
			setOperation(OPERATION_UPDATE);
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "VENDOREXTRACTRULES");

			FacesContext.getCurrentInstance().renderResponse();
		}
	}

	/**
	 * Populate the data entry fields on the selection of particular row on the
	 * Vendor Extract Rules Index Table
	 * 
	 * @param model
	 *            Model corresponding to the Table VENEXT
	 */
	private void populateDetailFields(VenextModel model) {
		setVendorId(model.getVendorId());
		setExtractType(model.getExtractType());
		setExtractFrequencyCode(model.getExtractFrequency());
		setCourseId(model.getCourseId());
		setVendorCourseId(model.getVendorCourseId() != null ? model.getVendorCourseId().trim() : "");
		setLastChgDate(model.getLastChgDate());
		setLastChgOperator(model.getLastChgOperator());
		setLastExtractDate(model.getLastExtractDate());
		setNextExtractDate(model.getNextExtractDate());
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
		if (validateData()) {
			boolean result = true;
			if (operation.equalsIgnoreCase(OPERATION_ADD))
				result = processMainAdd();
			else if (operation.equalsIgnoreCase(OPERATION_UPDATE))
				result = processUpdate();

			if (result) {
				setFieldChangeInd(false);
				FacesUtils.addInfoMessage(baseErrorUtil
						.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("VendorExtractRuleBackingBean");
			}
		}
		return "VENDOREXTRACTRULES";
	}

	/**
	 * Execute Add new record process in the Table VENEXT
	 * 
	 * @return boolean to indicate whether Add process is successful or not
	 */
	private boolean processMainAdd() {
		VendorExtract venext = (VendorExtract) getBean("vendorExtract");
		try {
			buildInputData(venext);
			ServiceParam param = buildServiceParam();

			getVendorExtractRuleService().add(param, venext);
			return true;
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
		} catch (BusinessServiceException bse) {
			FacesUtils.addInfoMessage(bse.getMessage());
		} catch (Exception e) {
			FacesUtils.addInfoMessage(e.getMessage());
		}
		return false;
	}

	private void buildInputData(VendorExtract venext)
			throws BusinessObjectException {
		venext.setVendorId(vendorId);
		venext.setExtractType(extractType);
		venext.setCourseId(courseId);
		venext.setVendorCourseId(vendorCourseId);
		venext.setExtractFrequencyCode(extractFrequencyCode);
		venext.setNextExtractDate(nextExtractDate);
		venext.setLastExtractDate(lastExtractDate);
		venext.setLastChgDate(new Date());
		venext.setLastChgOperator(((PPlusUserContext) getUserContext())
				.getUserId().toUpperCase());

		if (getVenextModelSelectedObject() != null) {
			VenextModel selectedModel = getVenextModelSelectedObject();
			Timestamp timeStamp = selectedModel.getTimeStamp();
			String timeStampStr = new SimpleDateFormat(
					"yyyy-MM-dd-HH.mm.ss.SSS000").format(timeStamp);
			venext.setTimeStamp(timeStampStr);
		}

		// venext.setTimeStamp(new
		// Timestamp(System.currentTimeMillis()).toString());
	}

	/**
	 * Execute Update existing record process in the Table VENEXT
	 * 
	 * @return boolean to indicate whether Update process is successful or not
	 */
	private boolean processUpdate() {
		VendorExtract venext = (VendorExtract) getBean("vendorExtract");
		try {
			buildInputData(venext);
			ServiceParam param = buildServiceParam();

			getVendorExtractRuleService().update(param, venext);
			return true;
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
		} catch (BusinessServiceException bse) {
			FacesUtils.addInfoMessage(bse.getMessage());
		} catch (Exception e) {
			FacesUtils.addInfoMessage(e.getMessage());
		}
		return false;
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

		VendorExtract venext = (VendorExtract) getBean("vendorExtract");
		try {
			buildInputData(venext);
			ServiceParam param = buildServiceParam();

			getVendorExtractRuleService().delete(param, venext);
			setOperation("");
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("VendorExtractRuleBackingBean");
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
		} catch (BusinessServiceException bse) {
			FacesUtils.addInfoMessage(bse.getMessage());
		} catch (Exception e) {
			FacesUtils.addInfoMessage(e.getMessage());
		}
		return "VENDOREXTRACTRULES";
	}

	/**
	 * validate the entered data
	 * 
	 * @return boolean
	 */
	private boolean validateData() {
		boolean isEmptyField = false;
		if (isNullOrEmpty(getVendorId()) || isNullOrEmpty(getExtractType())			
				|| isNullOrEmpty(getExtractFrequencyCode())) {
			isEmptyField = true;
		}
		if(isEmptyField || getNextExtractDate() == null){
			FacesUtils.addErrorMessage(errorUtil.getMessage("required_fields"));
		}
		if(!getExtractType().equals("01") &&
				(!isNullOrEmpty(getCourseId()) || !isNullOrEmpty(getVendorCourseId()))){
			FacesUtils.addErrorMessage(errorUtil.getMessage("course_info_error"));
		}
		if (FacesUtils.hasErrorMessages())
			return false;

		return true;
	}
	
	/**
	 * validate the entered data
	 * 
	 * @return boolean
	 */
	private boolean isNullOrEmpty(String str) {
		if(!str.trim().isEmpty() || str.trim().length() != 0 || !"".equals(str.trim())){
			return false;
		}
		return true;
	}

	/**
	 * Respond to a click on the <em>Cancel</em> button. Reset the page to its
	 * initial state
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("VendorExtractRuleBackingBean");
		return "VENDOREXTRACTRULES";
	}

	/**
	 * To check whether add/update/delete process is allowed currently in the
	 * Table VENEXT
	 * 
	 * @return boolean to indicate whether add/update/delete process is allowed
	 *         or not
	 */
	private boolean isUpdateAllowed() {
		boolean updateAllowed = true;
		CompModel compModel = (CompModel) getBean("compModel");
		compModel.setCompanyCd(((PPlusUserContext) getUserContext())
				.getCompanyCode());
		try {
			compModel = ((CompanyRulesMaintenanceService) getService("companyRulesMaintenanceService"))
					.getUpdateModeIndicator(buildServiceParam(), compModel);
			if (compModel.getUpdateModeInd() != null
					&& compModel.getUpdateModeInd().equalsIgnoreCase("I")) {
				FacesUtils.addErrorMessage(baseErrorUtil
						.getMessage("UPDATE_NOT_ALLOWED"));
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
