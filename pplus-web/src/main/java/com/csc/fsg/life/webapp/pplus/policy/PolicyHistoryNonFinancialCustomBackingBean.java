package com.csc.fsg.life.webapp.pplus.policy;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.PhaseId;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.NonFinancialRecordList;
import com.csc.fsg.life.pplus.arch.service.PolicyHistoryNonFinancialService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.producer.bo.NonFinancialEvents;
import com.csc.fsg.life.pplus.producer.bo.NonFinancialEventsOnlMaintHistOccursData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: ENH1267, ENH1289, T0241 */

public class PolicyHistoryNonFinancialCustomBackingBean extends PolicyHistoryNonFinancialBackingBean {
	private String avmFieldName = "";
	private FacesErrorUtil errorUtil = null;
	private static final String FIELDTYPE = "FieldType";
	private boolean isFromPolicyNonFinancialDetail = false;
	
	public NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData;
	public NonFinancialRecordList nonFinancialRecordList;
	List<NonFinancialRecordList> advanceList;
	private NonFinancialEvents nonFinancialEvents;
	
	
	public PolicyHistoryNonFinancialCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.PolicyHistoryNonFinancialCustom");
	}
	
	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 * If there is an exception during initialization.
	 */
	public void init() throws BusinessException 
	{
		if (isInitialized())
			return;
		super.init();

		// If isFromPolicyNonFinancialDetail is true, the user is navigating
		// from Policy NonFinancial History Detail page, which in turn had been
		// displayed from the Producer NonFinancial History page.
		isFromPolicyNonFinancialDetail = isParameterMapPresent();
		InquiryRequest detailKey = null;
		NonFinancialRecordList nonFinancialRecordListDetailkey = null;
		if (isFromPolicyNonFinancialDetail){
			detailKey = buildSearchInputFromDetailDisplay();
			nonFinancialRecordListDetailkey = buildnonFinancialRecordListDetailkey();
		}
		if(detailKey != null){
			if((detailKey.getOnlMaintHistRecType() != null && !detailKey.getOnlMaintHistRecType().equalsIgnoreCase("")) ||
			(detailKey.getOnlMaintHistFieldLabel() != null && !detailKey.getOnlMaintHistFieldLabel().equalsIgnoreCase("")) ||
			(detailKey.getStartDate() != null && !detailKey.getStartDate().equals("")) ||
			(detailKey.getEndDate() != null && !detailKey.getEndDate().equals("")) ||
			(detailKey.getOriginatorCode() != null && !detailKey.getOriginatorCode().equalsIgnoreCase(""))){
				setSearchType("B");
				setStartDate(detailKey.getStartDate());
				setEndDate(detailKey.getEndDate());
				setUserId(detailKey.getOriginatorCode());
				setHistRecType(detailKey.getOnlMaintHistRecType().toUpperCase());
				setFieldId(detailKey.getOnlMaintHistFieldLabel());
				
			}else{
				setSearchType("A");
			}
			ServiceParam param = buildServiceParam();
			fetchData(param, detailKey);
			if(nonFinancialRecordListDetailkey != null)
				highlightEvent(nonFinancialRecordListDetailkey);
		}else{
			fetchHistoryRecords();
		}
	}

	/**
	 * Set up records of non-financial history details
	 * 
	 * @return success if the service query works properly, failure otherwise
	 * @throws BusinessObjectException
	 */
	private String fetchHistoryRecords() throws BusinessObjectException 
	{
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		PolicyCommission polComm = context.getCurrentPolicy();
		setSearchType("B");
		GregorianCalendar gc = new GregorianCalendar();
		gc.add(Calendar.MONTH, -1);
		setStartDate(gc.getTime());
		setEndDate(new Date());
		
		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		try {
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(polComm.getCompanyCode());
			inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(polComm.getPolicyNumber(), 15));
			inquiryRequest.setStartDate(getStartDate());
			inquiryRequest.setEndDate(getEndDate());
			if (getSearchType().equalsIgnoreCase("A") || getHistRecType() == null)
				inquiryRequest.setOnlMaintHistRecType(DAOUtils.getJustifiedString(" ", 5));
			fetchData(param, inquiryRequest);
			return "success";
		} catch (CopyObjectException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "failure";
		} catch (BusinessObjectException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "failure";
		}
	}
	
	
	/**
	 *  Searching all or customized non financial records
	 */
	public String toSearch() 
	{
		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		try {
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(((PPlusUserContext) getUserContext()).getCurrentPolicy().getCompanyCode());
			inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(((PPlusUserContext) getUserContext()).getCurrentPolicy().getPolicyNumber(), 15));
			if (getSearchType().equalsIgnoreCase("A")) {
				inquiryRequest.setOnlMaintHistRecType(DAOUtils.getJustifiedString("", 5));
			} else if (getSearchType().equalsIgnoreCase("B")) {
				inquiryRequest.setOnlMaintHistRecType(getHistRecType());
				inquiryRequest.setOnlMaintHistFieldLabel(getFieldId());
				inquiryRequest.setStartDate(getStartDate());
				inquiryRequest.setEndDate(getEndDate());
				inquiryRequest.setOriginatorCode(getUserId());
			}
			fetchData(param, inquiryRequest);
			// Set the first to 0 as we need to show the 1st page on fetching the
			// new set of records.
			getNonFinancialRecordListTableComponent().setFirst(0);
			return ("success");
		} catch (CopyObjectException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "failure";
		} catch (BusinessObjectException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "failure";
		}
	}
	
	/**
	 * Fetching the records
	 * 
	 * @param param
	 * @param inquiryRequest
	 * @return success if non financial records are fetched, false otherwise
	 * @throws BusinessObjectException
	 */
	public String fetchData(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessObjectException 	{
		try {
			nonFinancialEvents = (NonFinancialEvents) ((PolicyHistoryNonFinancialService) getService
					("policyHistoryNonFinancialService")).inquire(param, inquiryRequest);
			nonFinancialHistoryRecord.getNonFinancialRecordList().clear();			
			
			for (NonFinancialEventsOnlMaintHistOccursData record : nonFinancialEvents.getNonFinancialEventsOnlMaintHistOccursData()) {
					NonFinancialRecordList model = (NonFinancialRecordList) getBean("nonFinancialRecordList");
					model.setHistRecType(SelectHelper.getDisplayValue(getUserContext(), "PolicyNFHistoryType", record.getHistRecType()).toUpperCase());
					if (record.getHistRecType() != null && !record.getHistRecType().equals("")) {
						model.setKey1(getKey1(record));
						model.setKey2(getKey2(record));
						model.setKey3(getKey3(record));
						model.setKey4(getKey4(record));
						model.setKey5(getKey5(record));
					}
					model.setProcessedDte(record.getProcessedDte());
					model.setAgentId(record.getAgentId());		
					
				if (record.getHistRecType() != null && (!(record.getHistRecType().equalsIgnoreCase("00000")) 
						&& !(record.getHistRecType().trim().equalsIgnoreCase(""))))
				avmFieldName = FIELDTYPE + "_" + record.getHistRecType();
				
				List<SelectItem> fieldLabelList = getFieldIdOptions();
				for (int i = 0; i < fieldLabelList.size(); i++) {
					SelectItem selectedEvent = fieldLabelList.get(i);
					if (selectedEvent.getValue().equals(record.getFieldLabel())) {
						model.setFieldLabel(selectedEvent.getLabel());
						break;
					}
				}
				if (record.getHistRecType() != null
						&& record.getHistRecType().contains("CHG")){
					model.setOldData(record.getOldData());
					model.setNewData(record.getNewData());
				}
				model.setProcessedTime(getProcessTime(record));
				model.setAgentId(record.getOriginatorCode());
				nonFinancialHistoryRecord.getNonFinancialRecordList().add(model);
			}
			if (getHistRecType() == null || getHistRecType().equals("00000") || getHistRecType().trim().equals(""))
				avmFieldName = null ;
			
			if (nonFinancialEvents != null && nonFinancialEvents.getNonFinancialEventsOnlMaintHistOccursData() != null 
					&& nonFinancialEvents.getNonFinancialEventsOnlMaintHistOccursData().size() == 200 
					&& nonFinancialEvents.getNonFinancialEventsOnlMaintHistOccursData().get(199).getMoreIndicator().equals("Y"))
					FacesUtils.addErrorMessage(errorUtil.getMessage("more_records_message"));
				
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "failure";
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "failure";
		} finally {
			if (nonFinancialEvents == null) {
				nonFinancialEvents = (NonFinancialEvents) getBean("nonFinancialEvents");
				nonFinancialEvents.init(getUserContext());
			}
		}
		return "success";
	}
	
	/**
	 * Moving to non financial history details page
	 * 
	 * @param event : selecting a record from index 
	 */
	public void nonFinancialRecordListSelectedRowChanged(ValueChangeEvent event) 
	{
		NonFinancialRecordList record = null;
		String page = "";
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (getNonFinancialRecordListSelectedObject() != null) {
			if(!getNonFinancialRecordListSelectedObject().toString().trim().equalsIgnoreCase("")){
				record = (NonFinancialRecordList)getNonFinancialRecordListSelectedObject();
				if(record != null)
					buildNonFinancialHistoryDetailKeys(record);
			}
			page = "POLNFDETAIL";
		}
		else
			page = "POLNONFINANCIAL";
		if (event.getNewValue() == "") {
			setNonFinancialRecordListSelectedRows(String.valueOf(event.getOldValue()));
		}

		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
		.handleNavigation(FacesContext.getCurrentInstance(), null, page);

		FacesContext.getCurrentInstance().renderResponse();
	}
	/**
	 * Preparing a map for history record types
	 */
	private static Map<String, Integer> mappedTypes = new HashMap<String, Integer>();
	{
		mappedTypes.put("PHCHG", new Integer("1"));
		mappedTypes.put("POCHG", new Integer("1"));
		mappedTypes.put("NPADD", new Integer("2"));
		mappedTypes.put("NPCHG", new Integer("2"));
		mappedTypes.put("NPDEL", new Integer("2"));
	}
	
	
	public String getProcessTime(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		String processedTime = nonFinancialEventsHistMaintOccursData.getTimeStamp().toString();
		if (processedTime != null) {
			processedTime = (processedTime.substring(11, processedTime.length()));
		}
		return processedTime;
	}
	
	/**
	 * Populating the value of key1 corresponding to the history record type
	 * 
	 * @param NonFinancialEventsOnlMaintHistOccursData
	 * @return value of key1
	 */
	public String getKey1(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		if(!mappedTypes.containsKey(nonFinancialEventsHistMaintOccursData.getHistRecType()))
			return "" ;
		int hisRecType = ((Integer) mappedTypes.get(nonFinancialEventsHistMaintOccursData.getHistRecType())).intValue();
		switch (hisRecType) 
		{
		case 1:
			return nonFinancialEventsHistMaintOccursData.getProducerGrpCode();
		case 2:
			return nonFinancialEventsHistMaintOccursData.getNoteType();
		default:
			return "";
		}
	}
	
	/**
	 * Populating the value of key2 corresponding to the history record type
	 * 
	 * @param NonFinancialEventsOnlMaintHistOccursData
	 * @return value of key2
	 */
	public String getKey2(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData)
	{
		if(!mappedTypes.containsKey(nonFinancialEventsHistMaintOccursData.getHistRecType()))
			return "";
		switch (((Integer) mappedTypes.get(nonFinancialEventsHistMaintOccursData.getHistRecType())).intValue())
		{
		case 1:
			return nonFinancialEventsHistMaintOccursData.getLvl1AgentRoleCd();
		default:
			return "";
		}
	}
	
	/**
	 * Populating the value of key3 corresponding to the history record type
	 * 
	 * @param nonFinancialEventsOnlMaintHistOccursData
	 * @return value of key3
	 */
	public String getKey3(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		if(!mappedTypes.containsKey(nonFinancialEventsHistMaintOccursData.getHistRecType()))
			return "";
		switch (((Integer) mappedTypes.get(nonFinancialEventsHistMaintOccursData.getHistRecType())).intValue()) 
		{
			case 1:
			if (!nonFinancialEventsHistMaintOccursData.getLvl1AgentId().equals("")
					|| !nonFinancialEventsHistMaintOccursData.getLvl1AgentPro().equals(""))
				return nonFinancialEventsHistMaintOccursData.getLvl1AgentId() + "/" + nonFinancialEventsHistMaintOccursData.getLvl1AgentPro();
			default:
				return "";
		}
	}
	
	/**
	 * Populating the value of key4 corresponding to the history record type
	 * 
	 * @param nonFinancialEventsHistMaintOccursData
	 * @return value of key4
	 */
	public String getKey4(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		if(!mappedTypes.containsKey(nonFinancialEventsHistMaintOccursData.getHistRecType()))
			return "";
		switch (((Integer) mappedTypes.get(nonFinancialEventsHistMaintOccursData.getHistRecType())).intValue()) 
		{
			case 1:
				return nonFinancialEventsHistMaintOccursData.getAgentId();
			default:
				return "";
		}
	}
	
	/**
	 * Populating the value of key5 corresponding to the history record type
	 * 
	 * @param nonFinancialEventsOnlMaintHistOccursData
	 * @return value of key5
	 */
	public String getKey5(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) {
		if(!mappedTypes.containsKey(nonFinancialEventsHistMaintOccursData.getHistRecType()))
			return "";
		
		switch (((Integer) mappedTypes.get(nonFinancialEventsHistMaintOccursData.getHistRecType())).intValue())
		{
			case 1:
				return nonFinancialEventsHistMaintOccursData.getAgentProfile();
			default:
				return "";
		}
	}
	/**
	 * Respond to a click on the <em>Cancel</em> button.
	 * Cancel any changes and moves to producer history page.
	 *  
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() 
	{
		return "POLHISTORY";
	}
	
	/**
	 * Value Change Event for the Field Type whenever history record type is changed by user.
	 * 
	 * @param event
	 */
	public void onFieldChange(ValueChangeEvent event) 
	{
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
			return;
		}
		if (getHistRecType() != null && (!(getHistRecType().equalsIgnoreCase("00000")) 
				&& !(getHistRecType().trim().equalsIgnoreCase(""))))
		avmFieldName = FIELDTYPE + "_" + getHistRecType();
		
		if (getHistRecType() == null || getHistRecType().equals("00000") || getHistRecType().trim().equals(""))
			avmFieldName = null ;
	}

	
	/**
	 * Build list of choices for <em>Field</em>. 
	 * 
	 * @return the list of choices.
	 */
	@Override
	public List<SelectItem> getFieldIdOptions() 
	{
		return SelectHelper.setUpSelectItem(getUserContext(), avmFieldName);
	}
	
	/**
	 * @return the nonFinancialEvents
	 */
	public NonFinancialEvents getNonFinancialEvents() 
	{
		return nonFinancialEvents;
	}

	/**
	 * @param nonFinancialEvents the nonFinancialEvents to set
	 */
	public void setNonFinancialEvents(NonFinancialEvents nonFinancialEvents) 
	{
		this.nonFinancialEvents = nonFinancialEvents;
	}
		
	/**
	 * Build key information for navigation to Producer NonFinancial History Detail page.
	 * 
	 * @param record
	 */
	private void buildNonFinancialHistoryDetailKeys(NonFinancialRecordList record)
	{
		InquiryRequest keyModel = (InquiryRequest) getBean("inquiryRequest");
		try {
			keyModel.setCompanyCode(((PPlusUserContext) getUserContext()).getCurrentPolicy().getCompanyCode());
			keyModel.setPplusPolNum(DAOUtils.getJustifiedString(((PPlusUserContext) getUserContext()).getCurrentPolicy().getPolicyNumber(), 15));
			if (getSearchType().equalsIgnoreCase("A")) {
				keyModel.setOnlMaintHistRecType(DAOUtils.getJustifiedString("", 5));
			} else if (getSearchType().equalsIgnoreCase("B")) {
				keyModel.setOnlMaintHistRecType(getHistRecType());
				keyModel.setOnlMaintHistFieldLabel(getFieldId());
				keyModel.setStartDate(getStartDate());
				keyModel.setEndDate(getEndDate());
				keyModel.setOriginatorCode(getUserId());
			}
		} catch(BusinessObjectException e){
			FacesUtils.addErrorMessages(e);
		}
		
		Map<String, Object> param = new HashMap<String, Object>();
		param.put(PolicyHistoryNFDetailCustomBackingBean.POLICY_DETAIL_KEY, keyModel);
		param.put(PolicyHistoryNFDetailCustomBackingBean.POLICY_NF_DETAIL_KEY, record);
		bindParametersMap(param);

		isFromPolicyNonFinancialDetail = true;
	}
		
	/**
	 * Make any necessary adjustments to the input key data, to ensure, 
	 * that when the event index list is displayed, it includes 
	 * the row corresponding to the detail event display, which this page 
	 * is navigating from. 
	 * 
	 * @param requestData
	 * 
	 * @return AgthistModel
	 */
	private InquiryRequest buildSearchInputFromDetailDisplay()
		throws BusinessException
	{
		@SuppressWarnings("unchecked")
		Map<String, InquiryRequest> parameters = (Map<String, InquiryRequest>) getParametersMap();
		InquiryRequest model = parameters.get(PolicyHistoryNFDetailCustomBackingBean.POLICY_DETAIL_KEY);
		return model;
	}
	
	private NonFinancialRecordList buildnonFinancialRecordListDetailkey()
			throws BusinessException
		{
			@SuppressWarnings("unchecked")
			Map<String, NonFinancialRecordList> parameters = (Map<String, NonFinancialRecordList>) getParametersMap();
			NonFinancialRecordList model = parameters.get(PolicyHistoryNFDetailCustomBackingBean.POLICY_NF_DETAIL_KEY);
			return model;
		}
	
	/**
	 * Highlight the row corresponding to the event identified 
	 * by <em>detailKey</em>.
	 * 
	 * @param detailKey
	 */
	private void highlightEvent(NonFinancialRecordList detailKey)
	{
		@SuppressWarnings("unchecked")
		List<NonFinancialRecordList> events = getNonFinancialRecordListTableModel();
		
		// Find the row corresponding to the event identified by detailKey.
		int idx = -1;
		for (int i = 0, n = events.size(); i < n; i++)
		{
			NonFinancialRecordList event = events.get(i);
			if (isEqual(event.getAgentId(), detailKey.getAgentId())
			 && isEqual(event.getProcessedDte(), detailKey.getProcessedDte())
			 && isEqual(event.getHistRecType(), detailKey.getHistRecType())
			 && isEqual(event.getFieldLabel(), detailKey.getFieldLabel())
			 && isEqual(event.getKey1(), detailKey.getKey1())
			 && isEqual(event.getKey2(), detailKey.getKey2())
			 && isEqual(event.getKey3(), detailKey.getKey3())
			 && isEqual(event.getKey4(), detailKey.getKey4())
			 && isEqual(event.getKey5(), detailKey.getKey5()))
			{
				idx = i;
				break;
			}
		}
		
		// Set data scroller to display the applicable table page, 
		// and highlight the row corresponding to the identified event.
		if (idx >= 0)
		{
			int pageSize = getNonFinancialRecordListTableComponent().getRows();
			int pageNo = (idx / pageSize) + 1;
			setNonFinancialRecordListDataScrollerPage(pageNo);
			setNonFinancialRecordListSelectedRows("NonFinancialRecordList_" + idx);
		}
	}
		
	
	/**
	 * A utility method used to determine if two Strings are equal, taking into account the
	 *  possibility that one or both of them may be null.
	 * 
	 * @param s1
	 * @param s2
	 *  
	 * @return boolean true if the two strings are equal or false. 
	 	*/
	private boolean isEqual(String s1, String s2) {
		if (s1 == null && s2 == null)
			return true;
	
		if (s1 == null || s2 == null)
			return false;
	
		return s1.trim().equalsIgnoreCase(s2.trim());
	}

	/**
	 * A utility method used to determine if two integers are equal, taking into account
	 *  the possibility that one or both of them may be null.
	 * 
	 * @param i1
	 * @param i2
	 *  
	 * @return boolean true if the two integers are equal or false. 
	 */
	private boolean isEqual(Date i1, Date i2) {
		if (i1 == null && i2 == null)
			return true;
		
		if (i1 == null || i2 == null)
			return false;
		
		return i1.equals(i2);
	}
	
	@Override
	public String generateExcelFileToExportNonFinancialRecordListData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Policy History NonFin Data");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
	        OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Policy History NonFin Data.xlsx");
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
		columnNames.add("Change Type");
		columnNames.add("Key 1");
		columnNames.add("Key 2");
		columnNames.add("Key 3");
		columnNames.add("Key 4");
		columnNames.add("Key 5");
		columnNames.add("Field");
		columnNames.add("Processed Date");
		columnNames.add("User ID");
		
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

		List<NonFinancialRecordList> policyNonFinList = nonFinancialHistoryRecord.getNonFinancialRecordList();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < policyNonFinList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((NonFinancialRecordList) policyNonFinList.get(i)).getHistRecType());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((NonFinancialRecordList) policyNonFinList.get(i)).getKey1());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((NonFinancialRecordList) policyNonFinList.get(i)).getKey2());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((NonFinancialRecordList) policyNonFinList.get(i)).getKey3());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((NonFinancialRecordList) policyNonFinList.get(i)).getKey4());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((NonFinancialRecordList) policyNonFinList.get(i)).getKey5());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			String fieldLabel= policyNonFinList.get(i).getFieldLabel();
			if(fieldLabel != null){
				cell.setCellValue(((NonFinancialRecordList)policyNonFinList.get(i)).getFieldLabel().toUpperCase());
				}
	    	else{
	    		cell.setCellValue(((NonFinancialRecordList)policyNonFinList.get(i)).getFieldLabel());
				}

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(policyNonFinList.get(i).getProcessedDte()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((NonFinancialRecordList) policyNonFinList.get(i)).getAgentId());

		}
	}
}
