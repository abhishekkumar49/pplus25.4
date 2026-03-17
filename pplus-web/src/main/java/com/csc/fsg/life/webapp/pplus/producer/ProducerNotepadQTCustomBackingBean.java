package com.csc.fsg.life.webapp.pplus.producer;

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
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.ProducerNotepadQTService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.Notepad;
import com.csc.fsg.life.pplus.producer.bo.NotepadMain;
import com.csc.fsg.life.pplus.producer.bo.NotepadMainNotepadArea;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: T0202 */

public class ProducerNotepadQTCustomBackingBean extends
		ProducerNotepadQTBackingBean {
	
	private String cpyCode;
	private String agentId;
	
	private String result;
	
	private FacesErrorUtil errorUtil = null;
	Map<String, Comparable> quickTabValues=new HashMap<String, Comparable>();
	//Map<String, NotepadMainNotepadArea> quickTabValues=new HashMap<String, NotepadMainNotepadArea>();
	/**
	 * Default constructor.
	 */
	public ProducerNotepadQTCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerNotepadCustom");
	}
	
	public void init()
	throws BusinessException
	{
		// Call framework first.
		if(isInitialized())
			
			return;
		
			super.init();
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		if(notepadMain==null){
			notepadMain = (NotepadMain)getBean("notepadMain");
			notepadMain.init(getUserContext());
		}
		/*if(notepad==null){
			notepad = (Notepad)getBean("notepad");
			notepad.init(getUserContext());
		}*/
		Producer producer = context.getCurrentProducer();
		cpyCode = producer.getCompanyCode();
		agentId = DAOUtils.getJustifiedString(producer.getProducerId().trim().toUpperCase(), 6);
		if(getOperation()==null)
			setOperation("INQUIRY");
		
		if(getOperation().equalsIgnoreCase("INQUIRY"))
			fetchNotepads();
	}
	
	public String fetchNotepads() throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try
		{
			ServiceParam param = buildServiceParam();

			//Notepad Inquiry 
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setCompanyCode(cpyCode);
			inquiryRequest.setAgentId(agentId);
			
			notepadMain = (NotepadMain)((ProducerNotepadQTService) getService("producerNotepadQTService")).inquireNotepads(param, inquiryRequest);
		
		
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
			if(notepadMain==null){
				notepadMain = (NotepadMain)getBean("notepadMain");
				notepadMain.init(getUserContext());
			}
			/*if(notepad==null){
				notepad = (Notepad)getBean("notepad");
				notepad.init(getUserContext());
			}*/
		}
		return "success";
	}
	
	public String fetchNotepad(NotepadMainNotepadArea notepadArea) throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try
		{
			ServiceParam param = buildServiceParam();

			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setCompanyCode(cpyCode);
			inquiryRequest.setAgentId(agentId);
			inquiryRequest.setNoteType(notepadArea.getNoteType());
			inquiryRequest.setDistTableId(notepadArea.getDistTableId());
			Notepad notepad = (Notepad)getBean("notepad");
			notepad = (Notepad)((ProducerNotepadQTService) getService("producerNotepadQTService")).inquireNotepad(param, inquiryRequest);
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

		if (getNotepadMainNotepadAreaSelectedObject() != null)
			fetchNotepad(getNotepadMainNotepadAreaSelectedObject());

		if (event.getNewValue() == "") {
			setNotepadMainNotepadAreaSelectedRows(String.valueOf(event
					.getOldValue()));
		}
		quickTabValues.put("Notes_QuickTab_Selected_Row", getNotepadMainNotepadAreaSelectedRows());
		FacesUtils.setSessionAttribute("quickTabValues", quickTabValues);

		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null,
						"QUICK_NOTES");

		FacesContext.getCurrentInstance().renderResponse();
	}

	
	public String EditNotes() throws BusinessObjectException
	{
		return "NOTES";
	}

	
	public String processCancel(){
		FacesUtils.resetManagedBean("ProducerNotepadBackingBean");
		return "NOTES";
	}
	public boolean isNavigationDisabled()
	{
		if(!notepadMainNotepadAreaTableModel.isEmpty())
			return getNotepadMainNotepadAreaSelectedObject() == null;
		else
			return true;
	}
}
