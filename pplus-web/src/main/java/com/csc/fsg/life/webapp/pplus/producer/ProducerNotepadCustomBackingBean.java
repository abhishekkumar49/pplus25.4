package com.csc.fsg.life.webapp.pplus.producer;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.DistModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.ProducerNotepadService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.Notepad;
import com.csc.fsg.life.pplus.producer.bo.NotepadMain;
import com.csc.fsg.life.pplus.producer.bo.NotepadMainNotepadArea;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: T0202, T0199, ENH1267, T0241 */

public class ProducerNotepadCustomBackingBean extends
		ProducerNotepadBackingBean {
	
	private String cpyCode;
	private String agentId;
	
	private String result;
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public ProducerNotepadCustomBackingBean()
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
		if(notepadMain==null) 
			notepadMain= (NotepadMain)getBean("notepadMain");
		if(notepad==null) 
			notepad = (Notepad)getBean("notepad");
		Producer producer = context.getCurrentProducer();
		cpyCode = producer.getCompanyCode();
		agentId = DAOUtils.getJustifiedString(producer.getProducerId().trim().toUpperCase(), 6);
		if(getOperation()==null)
			setOperation("INQUIRY");
		
		if(getOperation().equalsIgnoreCase("INQUIRY"))
			fetchNotepads();
		Map quickTabValues = (HashMap) FacesUtils.getSessionAttribute("quickTabValues");
		if(quickTabValues != null && quickTabValues.get("Notes_QuickTab_Selected_Row") != null){
			String rowIndex = parseSelectedTableRowIds((String)quickTabValues.get("Notes_QuickTab_Selected_Row"));
			fetchNotepad(notepadMain.getNotepadMainNotepadArea().get(new Integer(rowIndex.substring(0,1)).intValue()));
			setNotepadMainNotepadAreaSelectedRows("NotepadMainNotepadArea_"+rowIndex);
			setOperation("UPDATE");
			quickTabValues.remove("Notes_QuickTab_Selected_Row");
		}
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
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10));  
			
			notepadMain = (NotepadMain)((ProducerNotepadService) getService("producerNotepadService")).inquireNotepads(param, inquiryRequest);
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
			
			if(notepadMain==null){
				notepadMain = (NotepadMain)getBean("notepadMain");
				notepadMain.init(getUserContext());
			}
			if(notepad==null){
				notepad = (Notepad)getBean("notepad");
				notepad.init(getUserContext());
			}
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
			
			notepad = (Notepad)((ProducerNotepadService) getService("producerNotepadService")).inquireNotepad(param, inquiryRequest);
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
			setNotesOrigin(getNotepadMainNotepadAreaSelectedObject().getNoteOrigination());
		setOperation("UPDATE");}

		if (event.getNewValue() == "") {
			setNotepadMainNotepadAreaSelectedRows(String.valueOf(event
					.getOldValue()));
		}

		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null,
						"NOTES");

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
			notepad.setAgentId(agentId);
			result = add();
		}
		if(result.equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("ProducerNotepadBackingBean");
		
		return result;
	}

	private String validate() {

		if(getNotepad().getNoteType().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("notepadNoteType",errorUtil.getMessage("no_note_type"));
		
		if(getNotepad().getNoteType().trim().equalsIgnoreCase("DIST")&& getNotepad().getDistTableId().trim().equalsIgnoreCase(""))
			
			FacesUtils.addErrorMessage("distribTableNumber",errorUtil.getMessage("no_Distrib"));
		
		if(getNotepadData()==null || getNotepadData().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("notepadData",errorUtil.getMessage("no_note_desc"));
		else if(getNotepadData().contains("^") || getNotepadData().contains("~"))
			FacesUtils.addErrorMessage("notepadData",errorUtil.getMessage("invalid_note_desc"));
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

			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			try {
				inquiryRequest.init(getUserContext());
				inquiryRequest.setCompanyCode(cpyCode);
				inquiryRequest.setAgentId(agentId);
				inquiryRequest.setNoteType(notepad.getNoteType());
				Notepad notepadCopy = (Notepad)getBean("notepad");
				notepadCopy = (Notepad)((ProducerNotepadService) getService("producerNotepadService")).inquireNotepad(param, inquiryRequest);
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
		 			{FacesUtils.addErrorMessages(e);
				return "failure";
		 			}
			}
			}
			
			
		}
		
		if(getOperation().equalsIgnoreCase("ADD"))
		{
			if(notepad.getNoteType().trim().equalsIgnoreCase("DIST")&& notepad.getDistTableId().equalsIgnoreCase("N/A"))
		
			FacesUtils.addErrorMessage("notepadDistTableId",errorUtil.getMessage("invalid_record"));
		}
		
		if(FacesUtils.hasErrorMessages())
			return "failure";
		else
	//		setText();
		return "success";
	}

	public void processAdd() throws BusinessObjectException{
		notepad = (Notepad)getBean("notepad");
		notepad.init(getUserContext());
		getNotepad().setNoteType("");
		setNotepadData(null);
		setOperation("ADD");
		notepad.setBeginDate(new Date());
	}

	public String processDelete() throws BusinessObjectException{
		fetchNotepad(getNotepadMainNotepadAreaSelectedObject());
		/*if(getNotepadMainNotepadAreaSelectedObject().getNoteOrigination().trim().equalsIgnoreCase("P"))
		{
			if(getConfirm().equalsIgnoreCase("yes"))
			{
				result=delete();
				setConfirm("");
			}
			else result="failure";
		}
		else	*/
		result = delete();
		
		if(result.equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("ProducerNotepadBackingBean");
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
 			((ProducerNotepadService) getService("producerNotepadService")).add(param, notepad);
			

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
 			
 			((ProducerNotepadService) getService("producerNotepadService")).update(param,notepad);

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
 			
 			((ProducerNotepadService) getService("producerNotepadService")).delete(param, notepad);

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
		FacesUtils.resetManagedBean("ProducerNotepadBackingBean");
		return "NOTES";
	}
	
	public List<SelectItem> getNotepadDistTableIdOptions()
	{
		DistModel dist = (DistModel)getBean("distModel");
		dist.setCompanyCode(getUserContext().getCompanyCode());
		dist.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10));
		List<DistModel> distList = new ArrayList<DistModel>();
		try 
		{
			distList = ((ProducerNotepadService) getService("producerNotepadService")).selectDistIDFromDIST(getUserContext(), dist);
		}
		catch (DataAccessException e) {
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
		
		TreeMap<String, String> distTable = new TreeMap<String, String>();
		distTable.put(" ", " ");
		if(!distList.isEmpty()){
			for(int i=0;i<distList.size();i++){
				dist = distList.get(i);
					String distId = dist.getDistTableId();
					distTable.put(distId, distId);
			}
		}
		else
		{
			distTable.put("N/A", "N/A");
			distTable.remove("");
		}
		return SelectHelper.setUpSelectItem(distTable);
		//return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	
	@Override
	public String generateExcelFileToExportNotepadMainNotepadAreaData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Notes Data");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
	        OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Notes Data.xlsx");
	        workbook.write(os);
	        os.flush();
	        os.close();
	        FacesContext.getCurrentInstance().responseComplete();
		} catch (IOException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		
		return "success";
	}

	/**
	 * Add columns in the excel sheet.
	 * 
	 * @param sheet
	 * @param rowNum
	 *            row number in which columns need to be added.
	 */
	private void addColumnsInExcelSheet(Sheet sheet, int rowNum) {
		List<String> columnNames = new ArrayList<String>();
		columnNames.add("Note Severity");
		columnNames.add("Note Type");
		columnNames.add("Begin Date");
		columnNames.add("End Date");
		columnNames.add("Distribution Table Number");
		
		Cell cell = null;
		Row row = sheet.createRow(rowNum++);
		for (int i = 0; i < columnNames.size(); i++) {
			cell = row.createCell(i);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(columnNames.get(i));
		}
	}
	
	/**
	 * Add rows in the excel sheet.
	 * 
	 * @param sheet
	 * @param rowNum
	 *            Starting index of row from which all rows need to be added.
	 */
	private void addRowsInExcelSheet(Sheet sheet, int rowNum) {

		List<NotepadMainNotepadArea> noteList = notepadMain.getNotepadMainNotepadArea();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < noteList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			String noteSev = noteList.get(i).getNoteSeverity();
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "Noteseverity", noteSev).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			String noteType = noteList.get(i).getNoteType();
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "Notetype", noteType).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(noteList.get(i).getBeginDate()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(noteList.get(i).getEndDate()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((NotepadMainNotepadArea) noteList.get(i)).getDistTableId());
		}
	}
}
