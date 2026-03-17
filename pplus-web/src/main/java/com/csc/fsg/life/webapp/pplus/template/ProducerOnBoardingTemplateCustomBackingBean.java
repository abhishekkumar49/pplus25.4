package com.csc.fsg.life.webapp.pplus.template;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.BgcheckModel;
import com.csc.fsg.life.pplus.arch.service.ProducerOnBoardingTemplateService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.pplus.template.bo.ProducerOnBoardingTemplateRecord;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1247, T0199 */

public class ProducerOnBoardingTemplateCustomBackingBean extends
ProducerOnBoardingTemplateBackingBean {
	
	private String companyCode;
	private String templateId;
	private FacesErrorUtil errorUtil = null;
	private String result;
	private String agentId;
	private String mstrAgentId;
	private AgentTemplate agentTemplate;
	
	BgcheckModel bgcheck;
	
	/**
	 * Default constructor.
	 */
	public ProducerOnBoardingTemplateCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.template.ProducerOnBoardingTemplateCustom");
	}

	public AgentTemplate getAgentTemplate() { return agentTemplate; }
	public void AgentTemplate(AgentTemplate value) { agentTemplate = value; }
	
	public void init()
	throws BusinessException
	{
		if(!isInitialized()){
			super.init();
		}
		
		PPlusUserContext pplusContext = (PPlusUserContext) getUserContext() ;
		agentTemplate = pplusContext.getCurrentAgentTemplate();
		templateId = agentTemplate.getAgentId();
		companyCode = agentTemplate.getCompanyCode();
		agentId = agentTemplate.getAgentId();
		mstrAgentId = agentTemplate.getMasterAgentId();
		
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
			bgcheck = (BgcheckModel)getBean("bgcheckModel");
			bgcheck.setCompanyCode(companyCode);
			bgcheck.setTemplateId(templateId);

			try{
				bgcheckModel = ((ProducerOnBoardingTemplateService)getService("producerOnBoardingTemplateService")).selectListFromBGCHECK(bgcheck, getUserContext());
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
			
		} catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}
		return "success";
	}
	
	/**
	 * Invoked when Selected row is changed
	 */
	public void bgcheckModelSelectedRowChanged(
			ValueChangeEvent event)throws BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());

			if (getBgcheckModelSelectedObject() != null) {
				setDetailFields(getBgcheckModelSelectedObject());
			}else{
				setOperation("INQUIRY");
				resetDetailsFields();
			}

			FacesContext.getCurrentInstance().getApplication()
					.getNavigationHandler().handleNavigation(
							FacesContext.getCurrentInstance(), null,
							"ONBOARDING_TEMPLATE");

			FacesContext.getCurrentInstance().renderResponse();
		}
	}
	
	public void setDetailFields(
			BgcheckModel bgcheckModel) {
		try {
			producerOnBoardingTemplateRecord.setRequestType(bgcheckModel.getRequestType());
			producerOnBoardingTemplateRecord.setRequestStatus(bgcheckModel.getRequestStatus());
			producerOnBoardingTemplateRecord.setBgcSubmitDate(bgcheckModel.getSubmitDate());
			producerOnBoardingTemplateRecord.setBgcCompletionDate(bgcheckModel.getCompletionDate());
			producerOnBoardingTemplateRecord.setResults(bgcheckModel.getResults());	
			producerOnBoardingTemplateRecord.setVendor(bgcheckModel.getVendor());	
			producerOnBoardingTemplateRecord.setLastChgDate(bgcheckModel.getLastChgDte());
			producerOnBoardingTemplateRecord.setLastChgOperator(bgcheckModel.getLastChgOperator());
			producerOnBoardingTemplateRecord.setTimeStamp(format(bgcheckModel.getTimeStamp(),bgcheckModel.getTimeStamp().getNanos()));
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
	 * Respond on click of Add Request button.
	 * @return
	 */
	public void processAdd()
	{	
		try {			
			producerOnBoardingTemplateRecord = (ProducerOnBoardingTemplateRecord)getBean("producerOnBoardingTemplateRecord");
			producerOnBoardingTemplateRecord.init(getUserContext());	
			setOperation("ADD");
			setBgcheckModelSelectedRows("");			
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
				FacesUtils.resetManagedBean("ProducerOnBoardingTemplateBackingBean");
			return result;
		}else
			return "failure";
	}
	
	/**
	 * Adds a Producer OnBoarding Template record
	 * @return 
	 */
	public String add()
	{
		try {
			preSubmitHook();
			ServiceParam param = buildServiceParam();
			getProducerOnBoardingTemplateService().add(param, producerOnBoardingTemplateRecord);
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
			getProducerOnBoardingTemplateService().delete(param, producerOnBoardingTemplateRecord);
			
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("ProducerOnBoardingTemplateBackingBean");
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
			getProducerOnBoardingTemplateService().update(param, producerOnBoardingTemplateRecord);			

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
	 * Refreshes the page
	 * @return
	 */
	public String processCancel()
	{
		FacesUtils.resetManagedBean("ProducerOnBoardingTemplateBackingBean");
		return "ONBOARDING_TEMPLATE";
	}
	
	/**
	 * Validates form input data
	 * 
	 * @return String indicating if the validation is a success or not
	 */
	private String validate() {
		String validationResult = "pass";
		String blank = "";
		if (blank.equalsIgnoreCase(producerOnBoardingTemplateRecord.getRequestType())) {
			FacesUtils.addErrorMessage("producerOnBoardingRecord",errorUtil.getMessage("no_request_type"));
			validationResult = "fail" ;
		}
		return validationResult;
	}
	
	public ProducerOnBoardingTemplateRecord getProducerOnBoardingTemplateRecord() {
		try {
			if (producerOnBoardingTemplateRecord == null) {
				producerOnBoardingTemplateRecord = (ProducerOnBoardingTemplateRecord) getBean("producerOnBoardingTemplateRecord");
				producerOnBoardingTemplateRecord.init(getUserContext());
			}
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
		return producerOnBoardingTemplateRecord;

	}
	
	private void preSubmitHook(){
		try {
			producerOnBoardingTemplateRecord.setTemplate(templateId);
			producerOnBoardingTemplateRecord.setCompanyCode(companyCode);
			producerOnBoardingTemplateRecord.setAgentId(agentId);
			producerOnBoardingTemplateRecord.setMstrAgentId(mstrAgentId);
			producerOnBoardingTemplateRecord.setMstrCompanyCode("TCC");
			producerOnBoardingTemplateRecord.setTemplateInd("Y");
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
		
	}
	
	
	private void resetDetailsFields()throws BusinessException{
		producerOnBoardingTemplateRecord.setRequestType("");
		producerOnBoardingTemplateRecord.setRequestStatus("");
		producerOnBoardingTemplateRecord.setBgcSubmitDate(null);
		producerOnBoardingTemplateRecord.setBgcCompletionDate(null);
		producerOnBoardingTemplateRecord.setResults("");	
		producerOnBoardingTemplateRecord.setVendor("");	
		producerOnBoardingTemplateRecord.setLastChgDate(null);
		producerOnBoardingTemplateRecord.setLastChgOperator("");
		
	}
	
	private String format(Date date , int nanos) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd-HH.mm.ss");
		String[] zeroes={"0","0","0","0","0","0"};
		String zeroesString="";
		char [] nanoSec=(date.toString().substring(date.toString().lastIndexOf(".")+1)).toCharArray();
		for(int i=0;i<nanoSec.length;i++)
			zeroes[i]=(nanoSec[i]+"").trim();
		for (int i=0;i<zeroes.length;i++)
			zeroesString+=zeroes[i];
		return dateFormat.format(date) +  "."+ zeroesString.trim();
	}
	
}
