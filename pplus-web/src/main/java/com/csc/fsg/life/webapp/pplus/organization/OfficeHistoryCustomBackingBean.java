package com.csc.fsg.life.webapp.pplus.organization;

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
import com.csc.fsg.life.pplus.arch.service.OfficeHistoryService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.NonFinancialEvents;
import com.csc.fsg.life.pplus.producer.bo.NonFinancialEventsOnlMaintHistOccursData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/** Modifications: ENH1351 */

public class OfficeHistoryCustomBackingBean extends OfficeHistoryBackingBean {
	private FacesErrorUtil errorUtil = null;
	private String avmFieldName = "";
	private static final String FIELDTYPE = "FieldType";
	public NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData;
	public NonFinancialRecordList nonFinancialRecordList;
	List<NonFinancialRecordList> advanceList;
	private NonFinancialEvents nonFinancialEvents;
	private boolean isFromOfficeNonFinancialDetail = false;
	boolean addressDetailSet = false;
	boolean addressDetailFlag = false;

	/**
	 * Default constructor.
	 */
	public OfficeHistoryCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.organization.OfficeHistoryCustom");
	}

	public void init() throws BusinessException {
		if (isInitialized())
			return;
		super.init();
		isFromOfficeNonFinancialDetail = isParameterMapPresent();
		InquiryRequest detailKey = null;
		NonFinancialRecordList nonFinancialRecordListDetailkey = null;
		if (isFromOfficeNonFinancialDetail) {
			detailKey = buildSearchInputFromDetailDisplay();
			nonFinancialRecordListDetailkey = buildnonFinancialRecordListDetailkey();
		}
		if (detailKey != null) {
			if ((detailKey.getOnlMaintHistRecType() != null && !detailKey.getOnlMaintHistRecType().equalsIgnoreCase(""))
					|| (detailKey.getOnlMaintHistFieldLabel() != null
							&& !detailKey.getOnlMaintHistFieldLabel().equalsIgnoreCase(""))
					|| (detailKey.getStartDate() != null && !detailKey.getStartDate().equals(""))
					|| (detailKey.getEndDate() != null && !detailKey.getEndDate().equals(""))
					|| (detailKey.getOriginatorCode() != null && !detailKey.getOriginatorCode().equalsIgnoreCase(""))) {
				setSearchTypeOption("B");
				setStartDte(detailKey.getStartDate());
				setEndDte(detailKey.getEndDate());
				setUserIdField(detailKey.getOriginatorCode());
				setHistRecType(detailKey.getOnlMaintHistRecType().toUpperCase());
				setFieldLabel(detailKey.getOnlMaintHistFieldLabel());

			} else {
				setSearchTypeOption("A");
			}
			ServiceParam param = buildServiceParam();
			fetchData(param, detailKey);
			if (nonFinancialRecordListDetailkey != null)
				highlightEvent(nonFinancialRecordListDetailkey);
		} else {
			setSearchTypeOption("B");
		}
		GregorianCalendar gc = new GregorianCalendar();
		gc.add(Calendar.MONTH, -1);
		setStartDte(gc.getTime());
		setEndDte(new Date());

	}

	/**
	 * Searching all or customized non financial records
	 */
	public String toSearch() {
		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		try {
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(((PPlusUserContext) getUserContext()).getCurrentAgency().getCompanyCode());
			inquiryRequest
					.setAgencyId(((PPlusUserContext) getUserContext()).getCurrentAgency().getAgencyNumber().trim());
			if (getSearchTypeOption().equalsIgnoreCase("A")) {
				inquiryRequest.setOnlMaintHistRecType(DAOUtils.getJustifiedString("", 5));
				fetchData(param, inquiryRequest);
			} else if (getSearchTypeOption().equalsIgnoreCase("B")) {
				inquiryRequest.setOnlMaintHistRecType(getHistRecType());
				inquiryRequest.setOnlMaintHistFieldLabel(getFieldLabel());
				inquiryRequest.setStartDate(getStartDte());
				inquiryRequest.setEndDate(getEndDte());
				inquiryRequest.setOriginatorCode(getUserIdField());
				fetchData(param, inquiryRequest);
			}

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
	public String fetchData(ServiceParam param, InquiryRequest inquiryRequest) throws BusinessObjectException {
		try {
			nonFinancialEvents = (NonFinancialEvents) ((OfficeHistoryService) getService("officeHistoryService"))
					.inquire(param, inquiryRequest);
			nonFinancialHistoryRecord.getNonFinancialRecordList().clear();

			for (NonFinancialEventsOnlMaintHistOccursData record : nonFinancialEvents
					.getNonFinancialEventsOnlMaintHistOccursData()) {
				NonFinancialRecordList model = (NonFinancialRecordList) getBean("nonFinancialRecordList");
				model.setHistRecType(SelectHelper
						.getDisplayValue(getUserContext(), "OfficeHistoryType", record.getHistRecType()).toUpperCase());
				if (record.getHistRecType() != null && !record.getHistRecType().equals("")) {
					model.setKey1(getKey1(record));
					model.setKey2(getKey2(record));
					// model.setKey3(getKey3(record));
					// model.setKey4(getKey4(record));
					// model.setKey5(getKey5(record));
				}
				model.setProcessedDte(record.getProcessedDte());
				model.setAgentId(record.getAgentId());

				if (record.getHistRecType() != null && (!(record.getHistRecType().equalsIgnoreCase("00000"))
						&& !(record.getHistRecType().trim().equalsIgnoreCase(""))))
					avmFieldName = FIELDTYPE + "_" + record.getHistRecType();

				List<SelectItem> fieldLabelList = getFieldLabelOptions();
				for (int i = 0; i < fieldLabelList.size(); i++) {
					SelectItem selectedEvent = fieldLabelList.get(i);
					if (selectedEvent.getValue().equals(record.getFieldLabel())) {
						model.setFieldLabel(selectedEvent.getLabel());
						break;
					}
				}
				if (record.getHistRecType() != null 
						&& (record.getHistRecType()).toUpperCase().equals("ADCHG") 
						&& (record.getFieldLabel()).toUpperCase().equals("J001")) {
					model.setOldData(getOldAddressLine1(record) + "\n"
							+ getOldAddressLine2(record) + "\n"
							+ getOldAddressLine3(record) + "\n"
							+ getOldAddressLine4(record) + "\n"
							+ getOldAddressCity(record) + "\n"
							+ getOldAddressCountry(record) + " "
							+ getOldAddressZipPrefix(record)
							+ getOldAddressZipSuffix(record));
					model.setNewData(getNewAddressLine1(record) + "\n"
							+ getNewAddressLine2(record) + "\n"
							+ getNewAddressLine3(record) + "\n"
							+ getNewAddressLine4(record) + "\n"
							+ getNewAddressCity(record) + "\n"
							+ getNewAddressState(record) + "\n"
							+ getNewAddressCountry(record) + " "
							+ getNewAddressZipPrefix(record)
							+ getNewAddressZipSuffix(record));
				} else if (record.getHistRecType().contains("CHG")){
					model.setOldData(record.getOldData());
					model.setNewData(record.getNewData());
				}
				
				model.setProcessedTime(getProcessTime(record));
				model.setAgentId(record.getOriginatorCode());
				nonFinancialHistoryRecord.getNonFinancialRecordList().add(model);
			}
			if (getHistRecType() == null || getHistRecType().equals("00000") || getHistRecType().trim().equals(""))
				avmFieldName = null;

			if (nonFinancialEvents != null && nonFinancialEvents.getNonFinancialEventsOnlMaintHistOccursData() != null
					&& nonFinancialEvents.getNonFinancialEventsOnlMaintHistOccursData().size() == 200
					&& nonFinancialEvents.getNonFinancialEventsOnlMaintHistOccursData().get(199).getMoreIndicator()
							.equals("Y"))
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

	@Override
	public List<SelectItem> getFieldLabelOptions() {
		return SelectHelper.setUpSelectItem(getUserContext(), avmFieldName);
	}

	/**
	 * Value Change Event for the Field Type whenever history record type is changed
	 * by user.
	 * 
	 * @param event
	 */
	public void onFieldChange(ValueChangeEvent event) {
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
			return;
		}
		if (getHistRecType() != null
				&& (!(getHistRecType().equalsIgnoreCase("00000")) && !(getHistRecType().trim().equalsIgnoreCase(""))))
			avmFieldName = FIELDTYPE + "_" + getHistRecType();

		if (getHistRecType() == null || getHistRecType().equals("00000") || getHistRecType().trim().equals(""))
			avmFieldName = null;
	}

	public String getProcessTime(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) {
		String processedTime = nonFinancialEventsHistMaintOccursData.getTimeStamp().toString();
		if (processedTime != null) {
			processedTime = (processedTime.substring(11, processedTime.length()));
		}
		return processedTime;
	}

	/**
	 * Preparing a map for history record types
	 */
	private static Map<String, Integer> mappedTypes = new HashMap<String, Integer>();
	{
		mappedTypes.put("OFADD", new Integer("1"));
		mappedTypes.put("OFCHG", new Integer("1"));
		mappedTypes.put("ADADD", new Integer("2"));
		mappedTypes.put("ADCHG", new Integer("2"));
		mappedTypes.put("ADDEL", new Integer("2"));
		mappedTypes.put("CMADD", new Integer("3"));
		mappedTypes.put("CMCHG", new Integer("3"));
		mappedTypes.put("CMDEL", new Integer("3"));
		mappedTypes.put("NPADD", new Integer("4"));
		mappedTypes.put("NPCHG", new Integer("4"));
		mappedTypes.put("NPDEL", new Integer("4"));
		mappedTypes.put("GLADD", new Integer("5"));
		mappedTypes.put("GLCHG", new Integer("5"));
		mappedTypes.put("GLDEL", new Integer("5"));
	}

	public String toFormattedString(Date date) {
		if (date == null)
			return "";

		Calendar cal = new GregorianCalendar();
		cal.setTime(date);

		int day = cal.get(java.util.Calendar.DATE);
		String dayStr = "" + day;
		if (day < 10)
			dayStr = "0" + day;

		int month = cal.get(java.util.Calendar.MONTH) + 1;
		String monthStr = "" + month;
		if (month < 10)
			monthStr = "0" + month;

		int year = cal.get(java.util.Calendar.YEAR);
		String yearStr = "" + year;

		return monthStr + "/" + dayStr + "/" + yearStr;
	}

	/**
	 * Populating the value of key1 corresponding to the history record type
	 * 
	 * @param NonFinancialEventsOnlMaintHistOccursData
	 * @return value of key1
	 */
	public String getKey1(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) {
		if (!mappedTypes.containsKey(nonFinancialEventsHistMaintOccursData.getHistRecType()))
			return "";
		int hisRecType = ((Integer) mappedTypes.get(nonFinancialEventsHistMaintOccursData.getHistRecType())).intValue();
		switch (hisRecType) {
		case 4:
			return nonFinancialEventsHistMaintOccursData.getNoteType();
		case 3:
			return nonFinancialEventsHistMaintOccursData.getCommunicationType();
		case 2:
			return nonFinancialEventsHistMaintOccursData.getAddressType().toString();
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
	public String getKey2(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) {
		if (!mappedTypes.containsKey(nonFinancialEventsHistMaintOccursData.getHistRecType()))
			return "";
		switch (((Integer) mappedTypes.get(nonFinancialEventsHistMaintOccursData.getHistRecType())).intValue()) {
		case 2:
			return toFormattedString(nonFinancialEventsHistMaintOccursData.getEffectiveDte());
		case 6:
			return toFormattedString(nonFinancialEventsHistMaintOccursData.getEffectiveDte());
		case 12:
			return toFormattedString(nonFinancialEventsHistMaintOccursData.getEndDte());
		case 17:
			return nonFinancialEventsHistMaintOccursData.getStatCompanyCode();
		case 18:
			return nonFinancialEventsHistMaintOccursData.getStatCompanyCode();
		case 19:
			return nonFinancialEventsHistMaintOccursData.getHierarchyLevel().toString();
		case 20:
			return nonFinancialEventsHistMaintOccursData.getHierarchyLevel().toString();
		case 21:
			return toFormattedString(nonFinancialEventsHistMaintOccursData.getEffectiveDte());
		case 24:
			return nonFinancialEventsHistMaintOccursData.getStatCompanyCode();
		case 25:
			return nonFinancialEventsHistMaintOccursData.getFinraSeriesCode().toString();
		case 5:
			return nonFinancialEventsHistMaintOccursData.getGoalType();
		case 27:
			return nonFinancialEventsHistMaintOccursData.getLicenseType();
		case 28:
			return nonFinancialEventsHistMaintOccursData.getLicenseType();
		case 29:
			return nonFinancialEventsHistMaintOccursData.getHierarchyLevel().toString();
		case 30:
			return nonFinancialEventsHistMaintOccursData.getProductTraining();
		case 31:
			return nonFinancialEventsHistMaintOccursData.getProductGrouping();
		default:
			return "";
		}
	}

	/**
	 * @return the nonFinancialEvents
	 */
	public NonFinancialEvents getNonFinancialEvents() {
		return nonFinancialEvents;
	}

	/**
	 * @param nonFinancialEvents the nonFinancialEvents to set
	 */
	public void setNonFinancialEvents(NonFinancialEvents nonFinancialEvents) {
		this.nonFinancialEvents = nonFinancialEvents;
	}
	
	/**
	 * Moving to non financial history details page
	 * 
	 * @param event : selecting a record from index
	 */
	public void nonFinancialRecordListSelectedRowChanged(ValueChangeEvent event) {
		NonFinancialRecordList record = null;
		String page = "";
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (getNonFinancialRecordListSelectedObject() != null) {
			if (!getNonFinancialRecordListSelectedObject().toString().trim().equalsIgnoreCase("")) {
				record = (NonFinancialRecordList) getNonFinancialRecordListSelectedObject();
				if (record != null) {
					buildNonFinancialHistoryDetailKeys(record);
				}
			}
			page = "OFFICENFDETAIL";
		} else
			page = "OFFICEHISTORY";
		if (event.getNewValue() == "") {
			setNonFinancialRecordListSelectedRows(String.valueOf(event.getOldValue()));
		}

		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, page);

		FacesContext.getCurrentInstance().renderResponse();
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
		InquiryRequest model = parameters.get(OfficeHistoryNFDetailCustomBackingBean.OFFICE_DETAIL_KEY);
		return model;
	}

	private NonFinancialRecordList buildnonFinancialRecordListDetailkey()
			throws BusinessException
		{
			@SuppressWarnings("unchecked")
			Map<String, NonFinancialRecordList> parameters = (Map<String, NonFinancialRecordList>) getParametersMap();
			NonFinancialRecordList model = parameters.get(OfficeHistoryNFDetailCustomBackingBean.OFFICE_NON_FINANCIAL_DETAIL_KEY);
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
	
	/**
	 * Build key information for navigation to Office NonFinancial History Detail page.
	 * 
	 * @param record
	 */
	private void buildNonFinancialHistoryDetailKeys(NonFinancialRecordList record)
	{
		InquiryRequest keyModel = (InquiryRequest) getBean("inquiryRequest");
		try {
			keyModel.setCompanyCode(((PPlusUserContext) getUserContext()).getCurrentAgency().getCompanyCode());
			keyModel
			.setAgencyId(((PPlusUserContext) getUserContext()).getCurrentAgency().getAgencyNumber().trim());
			if (getSearchTypeOption().equalsIgnoreCase("A")) {
				//keyModel.setOnlMaintHistRecType(DAOUtils.getJustifiedString("", 5));
			} else if (getSearchTypeOption().equalsIgnoreCase("B")) {
				keyModel.setOnlMaintHistRecType(getHistRecType());
				keyModel.setOnlMaintHistFieldLabel(getFieldLabel());
				keyModel.setStartDate(getStartDte());
				keyModel.setEndDate(getEndDte());
				keyModel.setOriginatorCode(getUserIdField());
			}
		} catch(BusinessObjectException e){
			FacesUtils.addErrorMessages(e);
		}
		
		Map<String, Object> param = new HashMap<String, Object>();
		param.put(OfficeHistoryNFDetailCustomBackingBean.OFFICE_DETAIL_KEY, keyModel);
		param.put(OfficeHistoryNFDetailCustomBackingBean.OFFICE_NON_FINANCIAL_DETAIL_KEY, record);
		bindParametersMap(param);

		isFromOfficeNonFinancialDetail = true;
	}
	
	public String getOldAddressLine1(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		if (!hasAddressDetail(nonFinancialEventsHistMaintOccursData))
			return "";
		return (nonFinancialEventsHistMaintOccursData.getOldData()).substring(0, 35);
	}

	public String getOldAddressLine2(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		if (!hasAddressDetail(nonFinancialEventsHistMaintOccursData))
			return "";
		return (nonFinancialEventsHistMaintOccursData.getOldData()).substring(35, 70);
	}

	public String getOldAddressLine3(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		if (!hasAddressDetail(nonFinancialEventsHistMaintOccursData))
			return "";
		return (nonFinancialEventsHistMaintOccursData.getOldData()).substring(70, 105);
	}

	public String getOldAddressLine4(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		if (!hasAddressDetail(nonFinancialEventsHistMaintOccursData))
			return "";
		return (nonFinancialEventsHistMaintOccursData.getOldData()).substring(105, 140);
	}

	public String getOldAddressCity(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		if (!hasAddressDetail(nonFinancialEventsHistMaintOccursData))
			return "";
		return (nonFinancialEventsHistMaintOccursData.getOldData()).substring(140, 170);
	}

	public String getOldAddressState(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData)
	{
		if (!hasAddressDetail(nonFinancialEventsHistMaintOccursData))
			return "";
		return (nonFinancialEventsHistMaintOccursData.getOldData()).substring(170, 172);
	}

	public String getOldAddressZipPrefix(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		if (!hasAddressDetail(nonFinancialEventsHistMaintOccursData))
			return "";
		return (nonFinancialEventsHistMaintOccursData.getOldData()).substring(172, 177);
	}

	public String getOldAddressZipSuffix(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		if (!hasAddressDetail(nonFinancialEventsHistMaintOccursData))
			return "";
		return (nonFinancialEventsHistMaintOccursData.getOldData()).substring(177, 181);
	}

	public String getOldAddressCountry(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		if (!hasAddressDetail(nonFinancialEventsHistMaintOccursData))
			return "";
		return (nonFinancialEventsHistMaintOccursData.getOldData()).substring(181, 183);
	}

	public String getNewAddressLine1(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData)
	{
		if (!hasAddressDetail(nonFinancialEventsHistMaintOccursData))
			return "";
		return (nonFinancialEventsHistMaintOccursData.getOldData()).substring(0, 35);
	}

	public String getNewAddressLine2(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData)
	{
		if (!hasAddressDetail(nonFinancialEventsHistMaintOccursData))
			return "";
		return (nonFinancialEventsHistMaintOccursData.getOldData()).substring(35, 70);
	}

	public String getNewAddressLine3(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData)
	{
		if (!hasAddressDetail(nonFinancialEventsHistMaintOccursData))
			return "";
		return (nonFinancialEventsHistMaintOccursData.getOldData()).substring(70, 105);
	}

	public String getNewAddressLine4(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		if (!hasAddressDetail(nonFinancialEventsHistMaintOccursData))
			return "";
		return (nonFinancialEventsHistMaintOccursData.getOldData()).substring(105, 140);
	}

	public String getNewAddressCity(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		if (!hasAddressDetail(nonFinancialEventsHistMaintOccursData))
			return "";
		return (nonFinancialEventsHistMaintOccursData.getOldData()).substring(140, 170);
	}

	public String getNewAddressState(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		if (!hasAddressDetail(nonFinancialEventsHistMaintOccursData))
			return "";
		return (nonFinancialEventsHistMaintOccursData.getOldData()).substring(170, 172);
	}

	public String getNewAddressZipPrefix(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		if (!hasAddressDetail(nonFinancialEventsHistMaintOccursData))
			return "";
		return (nonFinancialEventsHistMaintOccursData.getOldData()).substring(172, 177);
	}

	public String getNewAddressZipSuffix(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		if (!hasAddressDetail(nonFinancialEventsHistMaintOccursData))
			return "";
		return (nonFinancialEventsHistMaintOccursData.getOldData()).substring(177, 181);
	}

	public String getNewAddressCountry(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		if (!hasAddressDetail(nonFinancialEventsHistMaintOccursData))
			return "";
		return (nonFinancialEventsHistMaintOccursData.getOldData()).substring(181, 183);
	}
	
	/**
	 * Determines whether address detail is necessary.
	 */
	private boolean hasAddressDetail(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		if (addressDetailSet) {
			return addressDetailFlag;
		}
		if (nonFinancialEventsHistMaintOccursData.getFieldLabel() == null) {
			return addressDetailFlag;
		}
		if ((nonFinancialEventsHistMaintOccursData.getHistRecType())
				.toUpperCase().equals("ADCHG")
				&& (nonFinancialEventsHistMaintOccursData.getFieldLabel())
						.toUpperCase().equals("J001")) {
			addressDetailFlag = true;
		}
		addressDetailSet = true;
		return addressDetailFlag;
	}
	
	@Override
	public String generateExcelFileToExportNonFinancialRecordListData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Office History Non-Financial");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Office History NonFin Data.xlsx");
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
	 * @param rowNum row number in which columns need to be added.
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
	 * @param rowNum Starting index of row from which all rows need to be added.
	 */
	private void addRowsInExcelSheet(Sheet sheet, int rowNum) {

		List<NonFinancialRecordList> officeNonFinList = nonFinancialHistoryRecord.getNonFinancialRecordList();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < officeNonFinList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			String coreValue = officeNonFinList.get(i).getHistRecType();
			cell.setCellValue(SelectHelper
					.getDisplayValue(getUserContext(), "HistoryType", officeNonFinList.get(i).getHistRecType())
					.toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((NonFinancialRecordList) officeNonFinList.get(i)).getKey1());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((NonFinancialRecordList) officeNonFinList.get(i)).getKey2());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((NonFinancialRecordList) officeNonFinList.get(i)).getKey3());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((NonFinancialRecordList) officeNonFinList.get(i)).getKey4());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((NonFinancialRecordList) officeNonFinList.get(i)).getKey5());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			String fieldLabel = officeNonFinList.get(i).getFieldLabel();
			if (fieldLabel != null) {
				cell.setCellValue(((NonFinancialRecordList) officeNonFinList.get(i)).getFieldLabel().toUpperCase());
			} else {
				cell.setCellValue(((NonFinancialRecordList) officeNonFinList.get(i)).getFieldLabel());
			}

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(officeNonFinList.get(i).getProcessedDte()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((NonFinancialRecordList) officeNonFinList.get(i)).getAgentId());
		}
	}
}
