package com.csc.fsg.life.webapp.bw.tablemanagement;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.faces.model.SelectItem;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.WebServiceException;
import com.csc.fsg.life.bw.arch.bo.UserAuthRequest;
import com.csc.fsg.life.bw.tablemanagement.bo.TableInfo;
import com.csc.fsg.life.bw.tablemanagement.bo.TableManagement;
import com.csc.fsg.life.bw.tablemanagement.bo.TableRequest;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/*Modifications: T0180*/
public class MultiCriterionAddCustomBackingBean extends
		MultiCriterionAddBackingBean {

	private FacesErrorUtil errorUtil = null;
	
	
	/**
	 * Default constructor.
	 */
	public MultiCriterionAddCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.bw.tablemanagement.MultiCriterionAddCustom");
	}
	
	@Override
	public void init() throws BusinessException {
		// Call framework first.
		if (!isInitialized()) {
			super.init();
			tableInfo = (TableInfo) getBean("tableInfo");
			// Set default values
			setBandingMethod("S");
			try {
				setCreationDate(new Date());
				setEndDate(DateHelper.parseDate0s9s("99999999", "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
	}
		
	/**
	 * Build list of choices for bandingMethod.
	 * @return the list of choices.
	 */
	@Override
	public List<SelectItem> getBandingMethodOptions() {
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		// create a JSF select item for each value
		selectItemsList.add(new SelectItem("S", "Simple"));
		selectItemsList.add(new SelectItem("R", "Ratchet"));
		return selectItemsList;
	}
	
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processSubmit() throws WebServiceException {
		String pageToNavigate = null;
		if (validateOnSubmit()) {
			
			BWSessionData sessionData = (BWSessionData) getSessionData();
			TableManagement request = (TableManagement) getBean("tableManagement");

			UserAuthRequest userAuthRequest = buildUserAuthRequestObjParam();
			request.setUserAuthRequest(userAuthRequest);
			
			if(tableInfo.getSourceInfoCode() != null) {
				tableInfo.setSourceInfoCode(tableInfo.getSourceInfoCode().trim().toUpperCase());
			}
			
			if(tableInfo.getSourceInfoLabel() != null) {
				tableInfo.setSourceInfoLabel(tableInfo.getSourceInfoLabel().trim().toUpperCase());
			}
			tableInfo.setSourceInfoDate(DateHelper.toFormattedNumericString0s9s(getCreationDate()));
			
			if(getEndDate() == null || getEndDate().equals(""))
				tableInfo.setSourceInfoEndDate("99999999");
			else
				tableInfo.setSourceInfoEndDate(DateHelper.toFormattedNumericString0s9s(getEndDate()));
			
			if(getBandingMethod().equalsIgnoreCase("R"))
				tableInfo.setSourceInfoRatchet("yes");
			else
				tableInfo.setSourceInfoRatchet("no");
			
			TableRequest tableRequest = (TableRequest) getBean("tableRequest");
			tableRequest.setSourceInfo(tableInfo);
			tableRequest.setTransRefGUID("TableMgmt");
			tableRequest.setTransType("create1");
			tableRequest.setTransSubType("create");
			request.setTableRequest(tableRequest);
			try {
				// Invoke Table Management Create Web Service
				TableManagement response = (TableManagement) getStub().process(request);
				
				if (response != null && response.getTableResponse() != null && response.getTableResponse().getTableResults() != null) {
					if(response.getTableResponse().getTableResults().getError_message() != null) {
						FacesUtils.addErrorMessage(response.getTableResponse().getTableResults().getError_message());
					} else {
						pageToNavigate = "MULTICRITERIONMAINTENANCE";
						// Add Table Info to the session
						sessionData.initTableInfo(response.getTableResponse().getTableResults());
					}
				} else {
					FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
				}
				setFieldChangeInd(false);
			} catch (Exception e) {
				e.printStackTrace();
				throw new WebServiceException(e.getMessage());
			} catch (Throwable e) {
				e.printStackTrace();
			}
		}
		return pageToNavigate;
	}
	
	/**
	 * Validates form input data.
	 * 
	 * @return boolean true if the validation is successful or false if not.
	 */
	private boolean validateOnSubmit() {
		
		if(getCreationDate() != null && getCreationDate().after(new Date())) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("creation_date_after_current_date"));
		}
		
		if(getCreationDate() != null && getEndDate() != null && getEndDate().before(getCreationDate())) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("end_date_before_creation_date"));
		}
		
		if(FacesUtils.hasErrorMessages()) {
			return false;
		}
		return true;
	}
	
	/**
	 * Respond to a click on the <em>Cancel</em> button. Cancels all the Result
	 * changes
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("MultiCriterionAddBackingBean");
		return "MULTICRITERIONADD";
	}
}
