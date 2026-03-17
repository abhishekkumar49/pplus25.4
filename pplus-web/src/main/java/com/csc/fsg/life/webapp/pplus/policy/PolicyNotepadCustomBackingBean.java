package com.csc.fsg.life.webapp.pplus.policy;

import java.text.ParseException;
import java.util.Date;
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
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.OfficeNotepadService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.producer.bo.Notepad;
import com.csc.fsg.life.pplus.producer.bo.NotepadMain;
import com.csc.fsg.life.pplus.producer.bo.NotepadMainNotepadArea;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: T0202 */

public class PolicyNotepadCustomBackingBean extends PolicyNotepadBackingBean{

	
	//Notepad Inquiry 
	InquiryRequest inquiryRequest;
	
	private String cpyCode;
	private String policyNumber;
	
	private String result;
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public PolicyNotepadCustomBackingBean()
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
		if(notepad==null){
			notepad = (Notepad)getBean("notepad");
			notepad.init(getUserContext());
		}
		
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		PolicyCommission polComm = context.getCurrentPolicy();
		cpyCode = polComm.getCompanyCode();
		policyNumber = polComm.getPolicyNumber();
		
		if(getOperation()==null)
			setOperation("INQUIRY");
		
		if(getOperation().equalsIgnoreCase("INQUIRY"))
			fetchNotepads();
		Map quickTabVal = (HashMap) FacesUtils.getSessionAttribute("quickTabVal");
		if(quickTabVal!=null){
			String rowIndex = parseSelectedTableRowIds(quickTabVal.toString());
			rowIndex=rowIndex.replace("}", "");
			if(!rowIndex.trim().equalsIgnoreCase("0,0")){
			fetchNotepad(notepadMain.getNotepadMainNotepadArea().get(new Integer(rowIndex).intValue()));
			
			
			setNotepadMainNotepadAreaSelectedRows("NotepadMainNotepadArea_"+rowIndex);
		setOperation("UPDATE");}
		}
		 FacesUtils.removeSessionAttribute("quickTabVal");
			
	}
	
	
	private void initializeCopyObjects() throws BusinessObjectException {
		if(notepadMain==null){
			notepadMain = (NotepadMain)getBean("notepadMain");
			notepadMain.init(getUserContext());
		}
		if(notepad==null){
			notepad = (Notepad)getBean("notepad");
			notepad.init(getUserContext());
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
			
			
			notepadMain = (NotepadMain)getPolicyNotepadService().inquireNotepads(param, inquiryRequest);
			int x=0;
			for(int i=0;i<notepadMain.getNotepadMainNotepadArea().size();i++)
			{
				if(notepadMain.getNotepadMainNotepadArea().get(i).getEndDate()==null || notepadMain.getNotepadMainNotepadArea().get(i).getEndDate().after(new Date())){	
					String severity=notepadMain.getNotepadMainNotepadArea().get(i).getNoteSeverity();
					if(severity.equalsIgnoreCase("C"))
						severity="3";
					else if (severity.equalsIgnoreCase("M"))
						severity="2";
					else if (severity.equalsIgnoreCase("G"))
						severity="1";
					
					 x=(severity != null && Integer.parseInt(severity) > x)? (Integer.parseInt(severity)):x;
				}
			}
			
			FacesUtils.setSessionAttribute("colourSeverity", x);
		}
		catch (BusinessException e)
		{
	 		String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
	 		if(errorCode == null || !errorCode.equalsIgnoreCase("S888"))
	 			FacesUtils.addErrorMessages(e);
	 		else
	 			FacesUtils.setSessionAttribute("colourSeverity", 0);
	 			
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
			
			notepad = (Notepad)getPolicyNotepadService().inquireNotepad(param, inquiryRequest);
			setNotepadData(notepad.getTextArea());
			/*if(notepad.getEndDate()!=null && notepad.getEndDate().equals(DateHelper.parseDate("12/31/9999", "mmddyyyy")))
				notepad.setEndDate(null);*/
			
			if(notepad.getNoteOrigination().trim().toUpperCase().equalsIgnoreCase("P"))
				setOrigin("PORTAL");
				if(notepad.getNoteOrigination().trim().toUpperCase().equalsIgnoreCase("W"))
					setOrigin("PERFORMANCE PLUS WEB PAGE");
					if(notepad.getNoteOrigination().trim().toUpperCase().equalsIgnoreCase("I"))
						setOrigin("ALTERNATE METHOD OF INPUT");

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
			setOperation("UPDATE");
		}

		if (event.getNewValue() == "") {
			setNotepadMainNotepadAreaSelectedRows(String.valueOf(event
					.getOldValue()));
		}

		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null,
						"POLICY_NOTES");

		FacesContext.getCurrentInstance().renderResponse();
	}

	public String processSubmit() throws ServiceManagerException, BusinessException{
		result = validate();
		if(result.equalsIgnoreCase("failure"))
			return "failure";
		
		notepad.setChangedDate(new Date(System.currentTimeMillis()));
		notepad.setChangedOperid(getUserContext().getUserId());

		if(getOperation().equalsIgnoreCase("UPDATE")){ 		//update
			result = update();
		}else if(getOperation().equalsIgnoreCase("ADD")){														//add
			notepad.setOriginalDate(new Date(System.currentTimeMillis()));
			notepad.setOriginalOperid(getUserContext().getUserId());
			notepad.setCompanyCode(cpyCode);
			notepad.setPolicyNumber(DAOUtils.getJustifiedString(policyNumber, 15));
			result = add();
		}
		if(result.equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("PolicyNotepadBackingBean");
		
		return result;
	}

	private String validate(){

		if(getNotepad().getNoteType().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("notepadNoteType",errorUtil.getMessage("no_note_type"));
		
		if(getNotepadData()==null || getNotepadData().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("notepadData",errorUtil.getMessage("no_note_desc"));
		else if(getNotepadData().contains("^") || getNotepadData().contains("~"))
			FacesUtils.addErrorMessage("notepadData",errorUtil.getMessage("valid_note_desc"));
		
		
		if(getNotepad().getBeginDate()==null )
			FacesUtils.addErrorMessage("notepadBeginDate",errorUtil.getMessage("no_begin_date"));
		
		if(getNotepad().getNoteSeverity()==null ||getNotepad().getNoteSeverity().trim().length()==0)
			FacesUtils.addErrorMessage("notepadNoteSeverity",errorUtil.getMessage("no_note_severity"));
		try {
			if(getNotepad().getEndDate()!=null&&!getNotepad().getEndDate().equals(DateHelper.parseDate("12/31/9999", "mmddyyyy"))&&(getNotepad().getNoteResolution()==null||getNotepad().getNoteResolution().trim().length()==0))
				FacesUtils.addErrorMessage("notepadNoteResolution",errorUtil.getMessage("no_note_resolution"));
		} catch (ParseException e1) {
			e1.printStackTrace();
		}
		
		if(getNotepad().getEndDate()==null&&(getNotepad().getNoteResolution()!=null&&getNotepad().getNoteResolution().trim().length()!=0))
			FacesUtils.addErrorMessage("notepadEndDate",errorUtil.getMessage("no_end_date"));
		
		if(getNotepad().getEndDate()!=null&&getNotepad().getBeginDate()!=null)
		{
			if(getNotepad().getEndDate().before(getNotepad().getBeginDate()))
				FacesUtils.addErrorMessage(errorUtil.getMessage("end_before_begin"));
		}
		
		if(getOperation().equalsIgnoreCase("ADD")){
			if(notepad.getNoteType()!=null&&notepad.getNoteType().trim().length()!=0){
			ServiceParam param = buildServiceParam();

			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			try {
				inquiryRequest.init(getUserContext());
				inquiryRequest.setCompanyCode(cpyCode);
				inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(policyNumber, 15));
				inquiryRequest.setNoteType(notepad.getNoteType());
				Notepad notepadCopy = (Notepad)getBean("notepad");
				notepadCopy = (Notepad)((OfficeNotepadService)getService("officeNotepadService")).inquireNotepad(param, inquiryRequest);
				if(notepadCopy!=null)
				{
					FacesUtils.addErrorMessage(errorUtil.getMessage("Already_on_file"));
				}
			} catch (BusinessObjectException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}catch (BusinessException e)
			{
		 		String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
		 		if(errorCode == null || !errorCode.equalsIgnoreCase("D211"))
		 			{
		 				FacesUtils.addErrorMessages(e);
		 				return "failure";
		 			}
			}
			}
			
			
		}
		
		if(FacesUtils.hasErrorMessages())
			return "failure";
		else
		//	setText();
		return "success";
	}

	public String processAdd() throws BusinessObjectException{
		notepad = (Notepad)getBean("notepad");
		notepad.init(getUserContext());
		getNotepad().setNoteType("");
		setNotepadData(null);
		setOperation("ADD");
		notepad.setBeginDate(new Date());

		return "POLICY_NOTES";
	}

	public String processDelete() throws BusinessObjectException{
		fetchNotepad(getNotepadMainNotepadAreaSelectedObject());
		result = delete();
		if(result.equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("PolicyNotepadBackingBean");
		return result;
	}

	/**
	 * Invoke the business service to perform the add.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String add() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			notepad.setTextArea(getNotepadData());
 			notepad.setNoteOrigination("W");
 			if(notepad.getEndDate()==null || notepad.getEndDate().toString().trim().length()==0)
 				notepad.setEndDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
 			
			getPolicyNotepadService().add(param, notepad);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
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
	 * Invoke the business service to perform the update.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String update() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			notepad.setTextArea(getNotepadData());
 			if(notepad.getEndDate()==null ||notepad.getEndDate().toString().trim().length()==0)
 				notepad.setEndDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
 			
			getPolicyNotepadService().update(param, notepad);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
	
	 		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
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
	 * Invoke the business service to perform the delete.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String delete() {
		
		// delegate to business service for delete processing
 		try {
 			ServiceParam param = buildServiceParam();
 			notepad.setTextArea(getNotepadData());
 			if(notepad.getEndDate()==null || notepad.getEndDate().toString().trim().length()==0)
 				notepad.setEndDate(DateHelper.parseDate9s("99999999", "yyyyMMdd")); 
 			
			getPolicyNotepadService().delete(param, notepad);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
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
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("PolicyNotepadBackingBean");
		return "POLICY_NOTES";
	}
}
