package com.csc.fsg.life.webapp.pplus.producer;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprModelImpl;
import com.csc.fsg.life.pplus.arch.bo.FinraModel;
import com.csc.fsg.life.pplus.arch.bo.FinraModelImpl;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.ProducerFinra;
import com.csc.fsg.life.pplus.arch.service.ProducerAuthorizationFinraService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerFinraLicenseSegment;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/**
 *  Modification ENH905B, T0202, ENH1267, PPLUS-2382, PPLUSDEV-8004, PPLUSDEV-10544, PPLUSDEV-10550, T0241
 */

public class ProducerAuthorizationFinraCustomBackingBean extends
ProducerAuthorizationFinraBackingBean {
	
	private String mstrCpyCode;
	private String mstrAgentId;
	private String result;
	private FacesErrorUtil errorUtil = null;
	private static String treeState;
	private static String treeSeries;
	private static String treeTermDate;
	private Timestamp timeStampFinra;

	
	/**
	 * Default constructor.
	 */
	public ProducerAuthorizationFinraCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerAuthorizationFinraCustom");
	}

	public void init()
	throws BusinessException
	{
		// Call framework first.
		if (isInitialized())
			return;

		if(operation == null ||operation.equalsIgnoreCase(""))
			setOperation("INQUIRY");
		
		super.init();
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Producer producer = context.getCurrentProducer();
		String cpyCode = producer.getCompanyCode();
		String agentId = DAOUtils.getJustifiedString(producer.getProducerId().trim().toUpperCase(), 10);
		AprModel requestData = (AprModelImpl)getBean("aprModel");
		requestData.setCompanyCode(cpyCode);
		requestData.setAgentId(agentId);
		AprModel aprModel = ((ProducerAuthorizationFinraService) getService("producerAuthorizationFinraService"))
				.inquireAPRByCompanyCodeAgentId(requestData, (PPlusUserContext) getUserContext());
		producerFinraLicenseSegment = (ProducerFinraLicenseSegment)getBean("producerFinraLicenseSegment");
		mstrCpyCode=aprModel.getMstrCompanyCode();
		mstrAgentId= DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10);
		
		if(operation.equalsIgnoreCase("INQUIRY"))
		inquireIndex();
	}
	
	/**
	 * Inquires the index 
	 * @return
	 * @throws BusinessObjectException
	 */
	public String inquireIndex() throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try {
			
			producerFinraLicenseSegment = (ProducerFinraLicenseSegment)getBean("producerFinraLicenseSegment");
			FinraModel requestData = (FinraModelImpl)getBean("finraModel");
			requestData.setMstrCompanyCode(mstrCpyCode);
			requestData.setMstrAgentId(mstrAgentId);
			
			List<FinraModel> indexList=((ProducerAuthorizationFinraService) getService("producerAuthorizationFinraService")).getFinraIndex(requestData,(PPlusUserContext)getUserContext());
			
			for (int i=0;i<indexList.size();i++){
				ProducerFinra producerFinraObj = (ProducerFinra)getBean("producerFinra");
				producerFinraObj.setState(indexList.get(i).getStateCode());
				producerFinraObj.setSeries(indexList.get(i).getFinraSeriesCode());
				producerFinraObj.setEffDate(indexList.get(i).getFinraEffDt());
				producerFinraObj.setTermDate(indexList.get(i).getFinraTermDt());
				
				producerFinra.add(producerFinraObj);
			}
			if(FacesUtils.getSessionAttribute("selectedTreeChild")!=null)
			{ 
				String treeString=FacesUtils.getSessionAttribute("selectedTreeChild").toString();
				List<String> str = new ArrayList<String>();
				if(treeString.length()>1)
				{
					while(treeString.indexOf("-")!=-1)
					{
						int i = treeString.indexOf("-");
						str.add(treeString.substring(0, i));
						treeString = treeString.substring(i+1);
					}
				}
				str.add(treeString);
				
				treeState=str.get(0);
				treeSeries=str.get(2);
				treeTermDate=str.get(5);

				for (int i=0;i<indexList.size();i++){
					FinraModel model=indexList.get(i);
					if(model.getStateCode().equalsIgnoreCase(treeState)&&
						model.getFinraSeriesCode().equalsIgnoreCase(treeSeries)&&
						DateHelper.toFormattedString(model.getFinraTermDt()).equals(treeTermDate)){
						setProducerFinraSelectedRows("ProducerFinra_"+i);
					}
				}
				setOperation("UPDATE");
				fetchDetails(null);
				FacesUtils.setSessionAttribute("selectedTreeChild",null);
				
			}
			
		} catch (BusinessException e) {
	 		String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
	 		if(errorCode == null || !errorCode.equalsIgnoreCase("S888"))
	 			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}
		return "success";
	}
	
	/**
	 * Populates the detail fields when a row is selected
	 * @param producerFinra
	 * @return
	 * @throws BusinessObjectException
	 */
	public String fetchDetails(ProducerFinra producerFinra) throws BusinessObjectException
	{
	// delegate to business service for fetch processing

	try { 
	//Inquiring Details from APPTLOA Table
	FinraModel requestData = (FinraModelImpl)getBean("finraModel");
	requestData.setMstrCompanyCode(mstrCpyCode);
	requestData.setMstrAgentId(mstrAgentId);
	
	if(FacesUtils.getSessionAttribute("selectedTreeChild")!=null){
	requestData.setStateCode(treeState);
	requestData.setFinraSeriesCode(treeSeries);
	requestData.setFinraTermDt(DateHelper.parseDate(treeTermDate, "mmddyyyy"));
	}
	else{
	requestData.setStateCode(producerFinra.getState());
	requestData.setFinraSeriesCode(producerFinra.getSeries());
	requestData.setFinraTermDt(producerFinra.getTermDate());
	}

	FinraModel finraModel=((ProducerAuthorizationFinraService) getService("producerAuthorizationFinraService")).getFinraDetails(requestData, (PPlusUserContext)getUserContext());
	producerFinraLicenseSegment.setStateCode(finraModel.getStateCode());
	producerFinraLicenseSegment.setFinraSeriesCode(new Long(finraModel.getFinraSeriesCode()));
	producerFinraLicenseSegment.setFinraEffDate(finraModel.getFinraEffDt());

	if(finraModel.getFinraTermDt().equals(DateHelper.parseDate("12/31/9999", "mmddyyyy")))
	producerFinraLicenseSegment.setFinraTermDate(null);
	else
	producerFinraLicenseSegment.setFinraTermDate(finraModel.getFinraTermDt());

	producerFinraLicenseSegment.setFinraTermReasonCode(finraModel.getFinraTermReason());
	producerFinraLicenseSegment.setLastChangeDate(finraModel.getLastChangeDte());//needs to be picked from license
	producerFinraLicenseSegment.setLastChangeOperator(finraModel.getLastChgOperator());
	producerFinraLicenseSegment.setLicenseNumber(finraModel.getLicenseNumber());
	timeStampFinra = finraModel.getTimeStamp();
	} catch (BusinessException e) {
	e.printStackTrace();
	FacesUtils.addErrorMessages(e);
	return "failure";
	} catch (Exception e) {
	e.printStackTrace();
	String message = "Error ocurred while processing: " + e.getMessage();
	FacesUtils.addErrorMessage(message);
	return "failure";
	}
	return "success";
	}


	/**
	 * Invoked when Selected row is changed
	 */
	public void producerFinraSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		if (event.getNewValue() != null && !event.getNewValue().toString().equals("")) {
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}
			if (getProducerFinraSelectedObject() != null)
				setOperation("UPDATE");
				fetchDetails(getProducerFinraSelectedObject());
			
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "FINRA");

			FacesContext.getCurrentInstance().renderResponse();
		}
	}
	
	/**
	 * Validates the user entry before submit
	 * @return
	 */
	private Boolean validate()
	{	
		Boolean validationResult=true;
		if(producerFinraLicenseSegment.getFinraEffDate()!= null && producerFinraLicenseSegment.getFinraTermDate()!= null){
			if(producerFinraLicenseSegment.getFinraTermDate().before(producerFinraLicenseSegment.getFinraEffDate())){
				FacesUtils.addErrorMessage("producerFinraLicenseSegmentAloaTerminationDate",errorUtil.getMessage("invalid_eff"));
				validationResult = false ;
			}
		}
		
		if(operation.equalsIgnoreCase("ADD")){
			if(producerFinraLicenseSegment.getFinraEffDate()==null){
				FacesUtils.addErrorMessage("producerFinraLicenseSegmentFinraEffDate",errorUtil.getMessage("A002"));
				validationResult = false ;
			}
			
			if(producerFinraLicenseSegment.getFinraSeriesCode().toString().trim().length()==0||producerFinraLicenseSegment.getFinraSeriesCode().toString().equalsIgnoreCase("0")){
				FacesUtils.addErrorMessage("producerFinraLicenseSegmentFinraSeriesCode",errorUtil.getMessage("C533"));
				validationResult = false ;
			}
			
			if(producerFinraLicenseSegment.getStateCode().toString().trim().length()==0){
				FacesUtils.addErrorMessage("producerFinraLicenseSegmentStateCode",errorUtil.getMessage("no_state"));
				validationResult = false ;
			}
			if(producerFinraLicenseSegment.getLicenseNumber().toString().trim().length()==0){
				FacesUtils.addErrorMessage("producerFinraLicenseSegmentLicenseNumber",errorUtil.getMessage("no_license"));
				validationResult = false ;
			}
		}
		
		if(operation.equalsIgnoreCase("UPDATE")){
			if(producerFinraLicenseSegment.getFinraTermReasonCode().trim().length()!=0 && producerFinraLicenseSegment.getFinraTermDate()==null){
				FacesUtils.addErrorMessage("producerFinraLicenseSegmentFinraTermDate",errorUtil.getMessage("C071"));
				validationResult = false;
			}
			
			if(producerFinraLicenseSegment.getFinraTermReasonCode().trim().length()==0 && producerFinraLicenseSegment.getFinraTermDate()!=null){
				FacesUtils.addErrorMessage("producerFinraLicenseSegmentFinraTermReasonCode",errorUtil.getMessage("no_term_reason"));
				validationResult = false;
			}
		}
		
		if(operation.equalsIgnoreCase("ADD"))
		{
			FinraModel requestFinraData = (FinraModelImpl)getBean("finraModel");
			requestFinraData.setMstrCompanyCode(mstrCpyCode);
			requestFinraData.setMstrAgentId(mstrAgentId);
			requestFinraData.setStateCode(producerFinraLicenseSegment.getStateCode());
			requestFinraData.setFinraSeriesCode(producerFinraLicenseSegment.getFinraSeriesCode().toString());
			try {
				requestFinraData.setFinraTermDt(DateHelper.parseDate9s( "99999999", "yyyyMMdd" ));
			} catch (ParseException e) {
				e.printStackTrace();
				String message = "Error ocurred while processing: " + e.getMessage();
				FacesUtils.addErrorMessage(message);
				return false;
			}
			
			FinraModel finraModel;
			try {
				finraModel = ((ProducerAuthorizationFinraService) getService("producerAuthorizationFinraService")).getFinraDetails(requestFinraData,(PPlusUserContext)getUserContext());
				if(finraModel!=null){
					if(finraModel.getFinraTermDt().after(producerFinraLicenseSegment.getFinraEffDate())||finraModel.getFinraTermDt().equals(producerFinraLicenseSegment.getFinraEffDate())){
						FacesUtils.addInfoMessage("Overlapping Dates");
						return false;
				    }
					
					
				}
			} catch (BusinessException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
				return false;
			}
			
		}
		
		if(operation.equalsIgnoreCase("ADD"))
		{
			FinraModel requestFinraData = (FinraModelImpl)getBean("finraModel");
			requestFinraData.setMstrCompanyCode(mstrCpyCode);
			requestFinraData.setMstrAgentId(mstrAgentId);
			requestFinraData.setStateCode(producerFinraLicenseSegment.getStateCode());
			requestFinraData.setFinraSeriesCode(producerFinraLicenseSegment.getFinraSeriesCode().toString());
			try {
				requestFinraData.setFinraTermDt(DateHelper.parseDate9s( "99999999", "yyyyMMdd" ));
			} catch (ParseException e) {
				e.printStackTrace();
				String message = "Error ocurred while processing: " + e.getMessage();
				FacesUtils.addErrorMessage(message);
				return false;
			}
			
			FinraModel finraModel;
			try {
				finraModel = ((ProducerAuthorizationFinraService) getService("producerAuthorizationFinraService")).getFinraDetails(requestFinraData,(PPlusUserContext)getUserContext());
				if(finraModel!=null){
					FacesUtils.addErrorMessage(errorUtil.getMessage("C126"));
					validationResult = false ;
					
				    }
					
					
				
			} catch (BusinessException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
				return false;
			}
			
		}
			
		return validationResult ; 
	}
	
	/**
	 * sets operation equal to "ADD" when Add Finra button is clicked
	 * @return
	 */
	public String processAdd()
	{
	try {
		if(!(confirm.equalsIgnoreCase("no"))){
			producerFinraLicenseSegment.setStateCode(null);
			producerFinraLicenseSegment.setFinraSeriesCode(null);
			producerFinraLicenseSegment.setFinraEffDate(new Date());
			producerFinraLicenseSegment.setFinraTermDate(null);
			producerFinraLicenseSegment.setFinraTermReasonCode("");
			producerFinraLicenseSegment.setLastChangeDate(new Date());//needs to be picked from license
			producerFinraLicenseSegment.setLastChangeOperator("");
			producerFinraLicenseSegment.setLicenseNumber("");
			setOperation("ADD");
			setProducerFinraSelectedRows("");
		}
		if(confirm.equalsIgnoreCase("no"))
			producerFinraLicenseSegment.setStateCode(getProducerFinraSelectedObject().getState());
	
	} catch (BusinessObjectException e) {
		e.printStackTrace();
		String message = "Error ocurred while processing: " + e.getMessage();
		FacesUtils.addErrorMessage(message);
		return "failure";
	}
	
	
	return "success";
	}
	
	/**
	 * Adds a Finra record
	 */
	public String add()
	{
		try {
			producerFinraLicenseSegment.setMstrCompanyCode(mstrCpyCode);
			producerFinraLicenseSegment.setMstrAgentId(mstrAgentId);
			producerFinraLicenseSegment.setFinraTermDate(DateHelper.parseDate9s( "99999999", "yyyyMMdd" ));
			ServiceParam param = buildServiceParam();
			((ProducerAuthorizationFinraService)getService("producerAuthorizationFinraService")).add(param, producerFinraLicenseSegment);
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
		setConfirm("");
		FacesUtils.resetManagedBean("ProducerAuthorizationFinraBackingBean");
		return "FINRA";
	}
	public String processCancel()
	{
		FacesUtils.resetManagedBean("ProducerAuthorizationFinraBackingBean");

		return "FINRA";
	}
	
	/**
	 * Deletes a Finra Record
	 * @return
	 */
	public String processDelete()
	{
		try {
			ServiceParam param = buildServiceParam();
			producerFinraLicenseSegment.setMstrCompanyCode(mstrCpyCode);
			producerFinraLicenseSegment.setMstrAgentId(mstrAgentId);
			producerFinraLicenseSegment.setStateCode(getProducerFinraSelectedObject().getState());
			producerFinraLicenseSegment.setFinraSeriesCode(new Long(getProducerFinraSelectedObject().getSeries()));
			if(getProducerFinraSelectedObject().getTermDate().equals(DateHelper.parseDate("12/31/9999", "mmddyyyy")))
				producerFinraLicenseSegment.setFinraTermDate(DateHelper.parseDate("12/31/9999", "mmddyyyy"));
				
			((ProducerAuthorizationFinraService)getService("producerAuthorizationFinraService")).delete(param, producerFinraLicenseSegment);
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
		FacesUtils.resetManagedBean("ProducerAuthorizationFinraBackingBean");

		return "FINRA";
	}
	
	/**
	 * Updates the finra record
	 * @return
	 */
	public String update()
	{
		try {
			producerFinraLicenseSegment.setOldMstrCompanyCode(mstrCpyCode);
			producerFinraLicenseSegment.setOldMstrAgentId(mstrAgentId);
			producerFinraLicenseSegment.setOldStateCode(getProducerFinraSelectedObject().getState());
			producerFinraLicenseSegment.setOldFinraSeriesCode( new Long(getProducerFinraSelectedObject().getSeries()));
			producerFinraLicenseSegment.setOldFinraTermDate(getProducerFinraSelectedObject().getTermDate());
			
			producerFinraLicenseSegment.setMstrCompanyCode(mstrCpyCode);
			producerFinraLicenseSegment.setMstrAgentId(mstrAgentId);
			producerFinraLicenseSegment.setStateCode(getProducerFinraSelectedObject().getState());
			producerFinraLicenseSegment.setFinraSeriesCode( new Long(getProducerFinraSelectedObject().getSeries()));
			producerFinraLicenseSegment.setTimeStamp(format(timeStampFinra, timeStampFinra.getNanos()));
			if (producerFinraLicenseSegment.getFinraTermDate() == null) {
				producerFinraLicenseSegment.setFinraTermDate(DateHelper.parseDate("12/31/9999", "mmddyyyy"));
			}
			ServiceParam param = buildServiceParam();
			((ProducerAuthorizationFinraService)getService("producerAuthorizationFinraService")).update(param, producerFinraLicenseSegment);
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
		FacesUtils.resetManagedBean("ProducerAuthorizationFinraBackingBean");
		return "FINRA";
	}
	
	/**
	 * Submits the transaction
	 * @return
	 * @throws BusinessObjectException 
	 */
	public String processSubmit() throws BusinessObjectException
	{	if(validate()==true) 
		{
			if(getOperation().equalsIgnoreCase("ADD"))
				return add();
			else if(getOperation().equalsIgnoreCase("UPDATE"))
				return update();
			else return "failure";
		
		}
		else {
			if (getProducerFinraSelectedObject() != null) {
				producerFinraLicenseSegment.setStateCode(getProducerFinraSelectedObject().getState());
				producerFinraLicenseSegment.setFinraSeriesCode(new Long(getProducerFinraSelectedObject().getSeries()));
			}
			return "FINRA";
		}
	}
	
	private String format(Date date , int nanos) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd-HH.mm.ss");
		return dateFormat.format(date) +  "." + String.valueOf(nanos).substring(0, 6);
		
	}
	
	@Override
	public String generateExcelFileToExportProducerFinraData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Producer Finra");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
	        OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Producer Finra Data.xlsx");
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
		columnNames.add("State");
		columnNames.add("Series");
		columnNames.add("Effective Date");
		columnNames.add("Term Date");
				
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

		List<ProducerFinra> finraList = getProducerFinraTableModel();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < finraList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "FINRAStateCode", finraList.get(i).getState()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ProducerFinra) finraList.get(i)).getSeries().toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(finraList.get(i).getEffDate()));
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(finraList.get(i).getTermDate()));
		}
	}
}
