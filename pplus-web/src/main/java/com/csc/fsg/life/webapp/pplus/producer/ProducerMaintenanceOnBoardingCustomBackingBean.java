package com.csc.fsg.life.webapp.pplus.producer;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.BgcextModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.ProducerMaintenanceOnBoardingService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerOnBoarding;
import com.csc.fsg.life.pplus.producer.bo.ProducerOnBoardingAgentBgchecks;
import com.csc.fsg.life.pplus.producer.bo.ProducerOnBoardingRecord;
import com.csc.fsg.life.pplus.producer.copyobject.ProducerOnBoardingCopyObject;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1247, PPLUS-313, PPLUS-319, PPLUS-1808, T0202, T0199, PPLUS-2483 */

public class ProducerMaintenanceOnBoardingCustomBackingBean extends
ProducerMaintenanceOnBoardingBackingBean {
	
	private String companyCode;
	private String agentId;
	private String mstrAgentId;
	private FacesErrorUtil errorUtil = null;
	private String result;
	private static final String PENDING_REQUEST_STATUS = "P";
	
	/**
	 * Default constructor.
	 */
	public ProducerMaintenanceOnBoardingCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerMaintenanceOnBoardingCustom");
	}

	public void init()
	throws BusinessException
	{
		if(!isInitialized()){
			super.init();
		}
		
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Producer p = context.getCurrentProducer();
		agentId = p.getProducerId();
		companyCode = p.getCompanyCode();
		mstrAgentId=p.getMstrAgentId();
		
		if (getOperation() == null)
			setOperation("INQUIRY");
		if (getOperation().equalsIgnoreCase("INQUIRY"))
			fetchBackgroundCheckData();
	}
	
	/**
	 * Fetch Background Check Data based on the selected search criteria.
	 * @return
	 * @throws BusinessException
	 */
	public String fetchBackgroundCheckData() throws BusinessException {
		try {
			ServiceParam param = buildServiceParam();
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());

			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(agentId);
			inquiryRequest.setMasterAgentId(mstrAgentId);
			
			producerOnBoarding = (ProducerOnBoardingCopyObject) getProducerMaintenanceOnBoardingService()
					.inquire(param, inquiryRequest);
			
		} catch (BusinessException e) {			
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		} finally {
			if (producerOnBoarding == null) {
				operation = "NoRecords";
				producerOnBoarding = (ProducerOnBoarding) getBean("producerOnBoarding");
				producerOnBoarding.init(getUserContext());
			}
		}
		return "success";
	}
	
	/**
	 * Invoked when Selected row is changed
	 */
	public void producerOnBoardingAgentBgchecksSelectedRowChanged(
			ValueChangeEvent event)throws BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());

			if (getProducerOnBoardingAgentBgchecksSelectedObject() != null) {
				setDetailFields(getProducerOnBoardingAgentBgchecksSelectedObject());
			}else{
				setOperation("INQUIRY");
				resetDetailsFields();
			}

			FacesContext.getCurrentInstance().getApplication()
					.getNavigationHandler().handleNavigation(
							FacesContext.getCurrentInstance(), null,
							"ONBOARDING");

			FacesContext.getCurrentInstance().renderResponse();
		}
	}
	
	public void setDetailFields(
			ProducerOnBoardingAgentBgchecks producerOnBoardingAgentBgchecks) {
		try {
			producerOnBoardingRecord.setRequestType(producerOnBoardingAgentBgchecks.getRequestType());
			producerOnBoardingRecord.setRequestStatus(producerOnBoardingAgentBgchecks.getRequestStatus());
			producerOnBoardingRecord.setSubmitDate(producerOnBoardingAgentBgchecks.getRequestDate());
			producerOnBoardingRecord.setCompletionDate(producerOnBoardingAgentBgchecks.getRequestCompltnDate());
			producerOnBoardingRecord.setResults(producerOnBoardingAgentBgchecks.getResults());	
			producerOnBoardingRecord.setVendor(producerOnBoardingAgentBgchecks.getVendor());	
			producerOnBoardingRecord.setTimeStamp(producerOnBoardingAgentBgchecks.getTimeStamp());
			producerOnBoardingRecord.setLastChgDate(producerOnBoardingAgentBgchecks.getLastChgDte());
			producerOnBoardingRecord.setLastChgOperator(producerOnBoardingAgentBgchecks.getLastChgOperator());
			setOperation("UPDATE");
		} catch (Exception e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return;
		}
	}
	
	/**
	 * Adds a CE/Training Record
	 * @return
	 */
	public void processAdd()
	{	
		try {			
			producerOnBoardingRecord = (ProducerOnBoardingRecord)getBean("producerOnBoardingRecord");
			producerOnBoardingRecord.init(getUserContext());	
			setOperation("ADD");
			setProducerOnBoardingAgentBgchecksSelectedRows("");			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Respond to click on Submit button.
	 * @return String literal used for JSF navigation.
	 */
	public String processSubmit()
	{	
		
		if(validate().equalsIgnoreCase("pass")) {
			if(getOperation().equalsIgnoreCase("ADD"))
				result=add();
			if(getOperation().equalsIgnoreCase("UPDATE"))
				result=update();
			if(result != null && result.equalsIgnoreCase("success"))	
				FacesUtils.resetManagedBean("ProducerMaintenanceOnBoardingBackingBean");
			return result;
		}else
			return "failure";
	}
	
	/**
	 * Respond on click of Add Request button.
	 * @return 
	 */
	public String add()
	{
		try {
			preSubmitHook();
			ServiceParam param = buildServiceParam();
			getProducerMaintenanceOnBoardingService().add(param, producerOnBoardingRecord);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		} catch (ServiceManagerException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
	        saveMessages();
	        return "failure";
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
	        saveMessages();
	        return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
            return "failure";
		}
		return "success";
	}
	
	/**
	 * Respond to click on Delete button to delete an On Boarding Record
	 * @return
	 */
	public String processDelete()
	{
		try {
			preSubmitHook();
			ServiceParam param = buildServiceParam();
			getProducerMaintenanceOnBoardingService().delete(param, producerOnBoardingRecord);
			
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("ProducerMaintenanceOnBoardingBackingBean");
		} catch (ServiceManagerException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
	        saveMessages();
	        return "failure";
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
	        saveMessages();
	        return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
            return "failure";
		}
		return "success";
	}
	
	
	/**
	 * Respond to click on Update button to update an On Boarding Record
	 * @return
	 */
	public String update()
	{
		try {
			preSubmitHook();
			ServiceParam param = buildServiceParam();			
			getProducerMaintenanceOnBoardingService().update(param, producerOnBoardingRecord);			

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);	
			
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		} catch (ServiceManagerException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
	        saveMessages();
	        return "failure";
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
	        saveMessages();
	        return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
            return "failure";
		}
		return "success";
	}
	
	/**
	 * Updates the On Boarding record BGCHECK with 
	 * 1. Submission date = current date 
	 * 2. Request Status = P (Pending) 
	 * after we export the data in BGCEXT table
	 * @return
	 */
	private String updateAfterExport()
	{
		try {
			preSubmitHook();
			ServiceParam param = buildServiceParam();	
			producerOnBoardingRecord.setRequestType(getProducerOnBoardingAgentBgchecksSelectedObject().getRequestType());
			producerOnBoardingRecord.setRequestStatus(PENDING_REQUEST_STATUS);
			producerOnBoardingRecord.setSubmitDate(new Date());
			getProducerMaintenanceOnBoardingService().update(param, producerOnBoardingRecord);			

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);	
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("ProducerMaintenanceOnBoardingBackingBean");
		} catch (ServiceManagerException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
	        saveMessages();
	        return "failure";
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
	        saveMessages();
	        return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
            return "failure";
		}
		return "success";
	}

	/**
	 * Refreshes the page
	 * @return
	 */
	public String processCancel()
	{
		FacesUtils.resetManagedBean("ProducerMaintenanceOnBoardingBackingBean");
		return "ONBOARDING";
	}
	
	/**
	 * Validates form input data
	 * 
	 * @return String indicating if the validation is a success or not
	 */
	private String validate() {
		String validationResult = "pass";
		String blank = "";
		if (blank.equalsIgnoreCase(producerOnBoardingRecord.getRequestType())) {
			FacesUtils.addErrorMessage("producerOnBoardingRecord",errorUtil.getMessage("no_request_type"));
			validationResult = "fail" ;
		}
		return validationResult;
	}
	
	public ProducerOnBoarding getProducerOnBoarding() {
		try {
			if (producerOnBoarding == null) {
				producerOnBoarding = (ProducerOnBoarding) getBean("producerOnBoarding");
			producerOnBoarding.init(getUserContext());
			}
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
		return producerOnBoarding;

	}
	
	public ProducerOnBoardingRecord getProducerOnBoardingRecord() {
		try {
			if (producerOnBoardingRecord == null) {
				producerOnBoardingRecord = (ProducerOnBoardingRecord) getBean("producerOnBoardingRecord");
				producerOnBoardingRecord.init(getUserContext());
			}
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
		return producerOnBoardingRecord;

	}
	
	private void preSubmitHook(){
		try {
			producerOnBoardingRecord.setCompanyCode(companyCode);
			producerOnBoardingRecord.setAgentId(agentId);
			producerOnBoardingRecord.setMstrAgentId(mstrAgentId);
			producerOnBoardingRecord.setMstrCompanyCode("TCC");
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
		
	}
	
	/**
	 * Respond on click of Export Record button.
	 */
	public String processExport()
	{
		if (!isSubmitAuthority()) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_export_security"));
		} else if (getOperation().equalsIgnoreCase("UPDATE")) {
			if (addBGCheckExtractData()) {
				return updateAfterExport();
			}
		}
		return "ONBOARDING";
	}
	
	private boolean addBGCheckExtractData() {
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		BgcextModel model = (BgcextModel) getBean("bgcextModel");
		String agentId = getProducerOnBoardingAgentBgchecksSelectedObject().getAgentId();
		// If agent id is less than 10 bytes then make it right justify before
		// saving to database
		if (agentId != null && agentId.length() <= 10)
			agentId = DAOUtils.getJustifiedString(agentId, 10);
		model.setAgentId(agentId);
		model.setCompanyCode(getProducerOnBoardingAgentBgchecksSelectedObject().getCompanyCode());

		String masterAgentId = getProducerOnBoardingAgentBgchecksSelectedObject().getMstrAgentId();
		if (masterAgentId != null && masterAgentId.length() <= 10)
			masterAgentId = DAOUtils.getJustifiedString(masterAgentId, 10);
		
		model.setMstrAgentId(masterAgentId);
		model.setMstrCompanyCode(getProducerOnBoardingAgentBgchecksSelectedObject().getMstrCompanyCode());
		model.setRequestType(getProducerOnBoardingAgentBgchecksSelectedObject().getRequestType());
		List<BgcextModel> bgcextModelList = null;
		try {
			bgcextModelList = ((ProducerMaintenanceOnBoardingService) getService("producerMaintenanceOnBoardingService"))
					.selectListFromBGCEXT(model, context);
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
		System.out.println("BG extract list size : " + bgcextModelList.size());
		if (bgcextModelList != null && bgcextModelList.size() != 0) {
			FacesUtils.addErrorMessage("producerOnBoardingRecord",errorUtil.getMessage("bgcext_exists"));
			return false;
		} else {
			try {
				((ProducerMaintenanceOnBoardingService) getService("producerMaintenanceOnBoardingService")).insertExtractData(model, context);
			} catch (BusinessException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
				return false;
			}
		}
		return true;
	}
	
	private void resetDetailsFields()throws BusinessException{
		producerOnBoardingRecord.setRequestType("");
		producerOnBoardingRecord.setRequestStatus("");
		producerOnBoardingRecord.setSubmitDate(null);
		producerOnBoardingRecord.setCompletionDate(null);
		producerOnBoardingRecord.setResults("");	
		producerOnBoardingRecord.setVendor("");	
		producerOnBoardingRecord.setLastChgDate(null);
		producerOnBoardingRecord.setLastChgOperator("");
		
	}
	
}
