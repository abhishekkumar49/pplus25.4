package com.csc.fsg.life.webapp.pplus.policy;

import java.util.HashMap;
import java.util.Map;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.PolicyNotepadQTService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.producer.bo.Notepad;
import com.csc.fsg.life.pplus.producer.bo.NotepadMain;
import com.csc.fsg.life.pplus.producer.bo.NotepadMainNotepadArea;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: T0202 */

public class PolicyNotepadQTCustomBackingBean extends PolicyNotepadQTBackingBean{

	//Notepad Inquiry 
	InquiryRequest inquiryRequest;
	
	private String cpyCode;
	private String policyNumber;
	private String result;
	private FacesErrorUtil errorUtil = null;
	Map<String, Comparable> quickTabVal=new HashMap<String, Comparable>();
	
	/**
	 * Default constructor.
	 */
	public PolicyNotepadQTCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.organization.OfficeNotepadCustom");
	}
	public void init()
	throws BusinessException
	{
		// Call framework first.
		if(isInitialized())
			return;
			
			super.init();
		
		if(notepadMain==null){
			notepadMain = (NotepadMain)getBean("notepadMain");
			notepadMain.init(getUserContext());
		}
		
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		
		PolicyCommission polComm = context.getCurrentPolicy();
		cpyCode = polComm.getCompanyCode();
		policyNumber = polComm.getPolicyNumber();
		
		if(getOperation()==null)
			setOperation("INQUIRY");
		
		if(getOperation().equalsIgnoreCase("INQUIRY"))
			fetchNotepads();		
	}
	
	private void initializeCopyObjects() throws BusinessObjectException {
		if(notepadMain==null){
			notepadMain = (NotepadMain)getBean("notepadMain");
			notepadMain.init(getUserContext());
		}
		
	}

	public String fetchNotepads() throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try
		{
			ServiceParam param = buildServiceParam();

			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setCompanyCode(cpyCode);
			inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(policyNumber, 15));
			
			 notepadMain = (NotepadMain)((PolicyNotepadQTService)getService("policyNotepadQTService")).inquireNotepads(param, inquiryRequest);
		}
		catch (BusinessException e)
		{
	 		String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
	 		if(errorCode == null || !errorCode.equalsIgnoreCase("S888"))
	 			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch (Exception e)
		{
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}finally{
			initializeCopyObjects();
		}
		return "success";
	}
	
	public String fetchNotepad(NotepadMainNotepadArea notepadArea) throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try
		{
			ServiceParam param = buildServiceParam();

			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setCompanyCode(cpyCode);
			inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(policyNumber, 15));
			inquiryRequest.setNoteType(notepadArea.getNoteType());
			Notepad notepad = (Notepad)getBean("notepad");
			notepad = (Notepad)((PolicyNotepadQTService)getService("policyNotepadQTService")).inquireNotepad(param, inquiryRequest);
			setNotepadData(notepad.getTextArea());
			
		}
		catch (BusinessException e)
		{
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch (Exception e)
		{
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}

		return "success";
	}

	public void notepadMainNotepadAreaSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (getNotepadMainNotepadAreaSelectedObject() != null){
			fetchNotepad(getNotepadMainNotepadAreaSelectedObject());
			//setOperation("UPDATE");
		}

		if (event.getNewValue() == "") {
			setNotepadMainNotepadAreaSelectedRows(String.valueOf(event
					.getOldValue()));
		}
		quickTabVal.put("Notes_QuickTab_Selected_Row", getNotepadMainNotepadAreaSelectedRows());
		FacesUtils.setSessionAttribute("quickTabVal", quickTabVal);

		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null,
						"QUICK_POLICY_NOTES");

		FacesContext.getCurrentInstance().renderResponse();
	}
	
	public String EditNotes() throws BusinessObjectException
	{
		return "POLICY_NOTES";
	}
	
	public boolean isNavigationDisabled()
	{
		if(!notepadMainNotepadAreaTableModel.isEmpty())
			return getNotepadMainNotepadAreaSelectedObject() == null;
		else
			return true;
	}

}
