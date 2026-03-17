package com.csc.fsg.life.webapp.pplus.producer;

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
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.ProducerHistoryNonFinancialService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.NonFinancialEvents;
import com.csc.fsg.life.pplus.producer.bo.NonFinancialEventsOnlMaintHistOccursData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications : ENH1143, ENH1119, PPLUSREL1301-2391, PPLUSREL1301-717, PPREL14-924, PPREL14-922, PPREL14-930, PPREL14-933, PPREL14-6, PP1402-55, */
/* 				   PPLUS-431, ENH1260, ENH1267, PPLUS-2320, ENH1275, ENH1148, ENH1280, PPLUSDEV-7710, T0241 */
/**
 * Basic backing bean for the ProducerHistoryNonFinancial event.
 */
public class ProducerHistoryNonFinancialCustomBackingBean extends ProducerHistoryNonFinancialBackingBean {

	private String cpyCde;
	private String agent;
	private String avmFieldName = "";
	private FacesErrorUtil errorUtil = null;
	private static final String FIELDTYPE = "FieldType";
	private boolean isFromProducerNonFinancialDetail = false;
	
	
	boolean addressDetailSet = false;
	boolean addressDetailFlag = false;
	
	
	public NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData;
	public NonFinancialRecordList nonFinancialRecordList;
	List<NonFinancialRecordList> advanceList;
	private NonFinancialEvents nonFinancialEvents;
	
	String oldAddressLine1;
	String oldAddressLine2;
	String oldAddressLine3;
	String oldAddressLine4;
	String oldAddressCity;
	String oldAddressState;
	String oldAddressZipPrefix;
	String oldAddressZipSuffix;
	String oldAddressCountry;
	String newAddressLine1;
	String newAddressLine2;
	String newAddressLine3;
	String newAddressLine4;
	String newAddressCity;
	String newAddressState;
	String newAddressZipPrefix;
	String newAddressZipSuffix;
	String newAddressCountry;
	
	/**
	 * Default constructor.
	 */
	public ProducerHistoryNonFinancialCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerHistoryNonFinancialCustom");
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

		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Producer p = context.getCurrentProducer();
		cpyCde = p.getCompanyCode();
		agent = p.getProducerId();
		
		// If isFromProducerNonFinancialDetail is true, the user is navigating
					// from Producer NonFinancial History Detail page, which in turn had been
					// displayed from the Producer NonFinancial History page.
		isFromProducerNonFinancialDetail = isParameterMapPresent();
		InquiryRequest detailKey = null;
		NonFinancialRecordList nonFinancialRecordListDetailkey = null;
		if (isFromProducerNonFinancialDetail){
			detailKey = buildSearchInputFromDetailDisplay();
			nonFinancialRecordListDetailkey = buildnonFinancialRecordListDetailkey();
		}
		if(detailKey != null){
			if((detailKey.getOnlMaintHistRecType() != null && !detailKey.getOnlMaintHistRecType().equalsIgnoreCase("")) ||
			(detailKey.getOnlMaintHistFieldLabel() != null && !detailKey.getOnlMaintHistFieldLabel().equalsIgnoreCase("")) ||
			(detailKey.getStartDate() != null && !detailKey.getStartDate().equals("")) ||
			(detailKey.getEndDate() != null && !detailKey.getEndDate().equals("")) ||
			(detailKey.getOriginatorCode() != null && !detailKey.getOriginatorCode().equalsIgnoreCase(""))){
				setSearchTypeOption("B");
				setStartDte(detailKey.getStartDate());
				setEndDte(detailKey.getEndDate());
				setUserIdField(detailKey.getOriginatorCode());
				setHistRecType(detailKey.getOnlMaintHistRecType());
				setFieldLabel(detailKey.getOnlMaintHistFieldLabel());
				
			}else{
				setSearchTypeOption("A");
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
		Producer p = context.getCurrentProducer();
		cpyCde = p.getCompanyCode();
		agent = p.getProducerId();
		setSearchTypeOption("B");
		GregorianCalendar gc = new GregorianCalendar();
		gc.add(Calendar.MONTH, -1);
		setStartDte(gc.getTime());
		setEndDte(new Date());
		
		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		try {
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(cpyCde);
			inquiryRequest.setAgentId(agent);
			inquiryRequest.setStartDate(getStartDte());
			inquiryRequest.setEndDate(getEndDte());
			if (getSearchTypeOption().equalsIgnoreCase("A") || getHistRecType() == null)
				inquiryRequest.setOnlMaintHistRecType(DAOUtils.getJustifiedString(" ", 5));
			fetchData(param, inquiryRequest);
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
	 *  Searching all or customized non financial records
	 */
	public String toSearch() 
	{
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Producer p = context.getCurrentProducer();
		cpyCde = p.getCompanyCode();
		agent = p.getProducerId();

		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		try {
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(cpyCde);
			inquiryRequest.setAgentId(agent);
			if (getSearchTypeOption().equalsIgnoreCase("A")) {
				inquiryRequest.setOnlMaintHistRecType(DAOUtils.getJustifiedString("", 5));
			} else if (getSearchTypeOption().equalsIgnoreCase("B")) {
				inquiryRequest.setOnlMaintHistRecType(getHistRecType());
				inquiryRequest.setOnlMaintHistFieldLabel(getFieldLabel());
				inquiryRequest.setStartDate(getStartDte());
				inquiryRequest.setEndDate(getEndDte());
				inquiryRequest.setOriginatorCode(getUserIdField());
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
			nonFinancialEvents = (NonFinancialEvents) ((ProducerHistoryNonFinancialService) getService
					("producerHistoryNonFinancialService")).inquire(param, inquiryRequest);
			nonFinancialHistoryRecord.getNonFinancialRecordList().clear();			
			
			for (NonFinancialEventsOnlMaintHistOccursData record : nonFinancialEvents.getNonFinancialEventsOnlMaintHistOccursData()) {
					NonFinancialRecordList model = (NonFinancialRecordList) getBean("nonFinancialRecordList");
					model.setHistRecType(record.getHistRecType());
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
		return ("success");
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

		if (getNonFinancialRecordListSelectedObject() != null){
			if(!getNonFinancialRecordListSelectedObject().toString().trim().equalsIgnoreCase("")){
				record = (NonFinancialRecordList)getNonFinancialRecordListSelectedObject();
				if(record != null)
					buildNonFinancialHistoryDetailKeys(record);
			}
			page = "NONFINANCIAL";
		}
		else
			page = "ADVANCESPROD";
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
		mappedTypes.put("PRADD", new Integer("1"));
		mappedTypes.put("PRCHG", new Integer("1"));
		mappedTypes.put("PRDEL", new Integer("1"));
		mappedTypes.put("CTADD", new Integer("2"));
		mappedTypes.put("CTCHG", new Integer("2"));
		mappedTypes.put("CTDEL", new Integer("2"));
		mappedTypes.put("AGADD", new Integer("3"));
		mappedTypes.put("AGCHG", new Integer("3"));
		mappedTypes.put("AGDEL", new Integer("3"));
		mappedTypes.put("CXCHG", new Integer("3"));
		mappedTypes.put("APADD", new Integer("4"));
		mappedTypes.put("APCHG", new Integer("4"));
		mappedTypes.put("APDEL", new Integer("4"));
		mappedTypes.put("NPADD", new Integer("5"));
		mappedTypes.put("NPCHG", new Integer("5"));
		mappedTypes.put("NPDEL", new Integer("5"));
		mappedTypes.put("ASADD", new Integer("6"));
		mappedTypes.put("ASCHG", new Integer("6"));
		mappedTypes.put("ASDEL", new Integer("6"));
		mappedTypes.put("CMADD", new Integer("7"));
		mappedTypes.put("CMCHG", new Integer("7"));
		mappedTypes.put("CMDEL", new Integer("7"));
		mappedTypes.put("TPADD", new Integer("8"));
		mappedTypes.put("TPCHG", new Integer("8"));
		mappedTypes.put("TPDEL", new Integer("8"));
		mappedTypes.put("ACADD", new Integer("9"));
		mappedTypes.put("ACCHG", new Integer("9"));
		mappedTypes.put("ACDEL", new Integer("9"));
		mappedTypes.put("ADADD", new Integer("10"));
		mappedTypes.put("ADCHG", new Integer("10"));
		mappedTypes.put("ADDEL", new Integer("10"));
		mappedTypes.put("DDADD", new Integer("11"));
		mappedTypes.put("DDCHG", new Integer("11"));
		mappedTypes.put("DDDEL", new Integer("11"));
		mappedTypes.put("STADD", new Integer("12"));
		mappedTypes.put("STCHG", new Integer("12"));
		mappedTypes.put("STDEL", new Integer("12"));
		mappedTypes.put("MSCHG", new Integer("13"));
		mappedTypes.put("PYCHG", new Integer("14"));
		mappedTypes.put("ABCHG", new Integer("15"));
		mappedTypes.put("LIADD", new Integer("16"));
		mappedTypes.put("LICHG", new Integer("16"));
		mappedTypes.put("LIDEL", new Integer("16"));
		mappedTypes.put("LOADD", new Integer("17"));
		mappedTypes.put("LOCHG", new Integer("17"));
		mappedTypes.put("LODEL", new Integer("17"));
		mappedTypes.put("CYADD", new Integer("18"));
		mappedTypes.put("CYCHG", new Integer("18"));
		mappedTypes.put("CYDEL", new Integer("18"));
		mappedTypes.put("PTADD", new Integer("19"));
		mappedTypes.put("PTCHG", new Integer("19"));
		mappedTypes.put("PTDEL", new Integer("19"));
		mappedTypes.put("OCADD", new Integer("20"));
		mappedTypes.put("OCCHG", new Integer("20"));
		mappedTypes.put("OCDEL", new Integer("20"));
		mappedTypes.put("C3ADD", new Integer("21"));
		mappedTypes.put("C3CHG", new Integer("21"));
		mappedTypes.put("C3DEL", new Integer("21"));
		mappedTypes.put("SAADD", new Integer("22"));
		mappedTypes.put("SACHG", new Integer("22"));
		mappedTypes.put("DPADD", new Integer("23"));
		mappedTypes.put("DPDEL", new Integer("23"));
		mappedTypes.put("ALADD", new Integer("24"));
		mappedTypes.put("ALCHG", new Integer("24"));
		mappedTypes.put("ALDEL", new Integer("24"));
		mappedTypes.put("FNADD", new Integer("25"));
		mappedTypes.put("FNCHG", new Integer("25"));
		mappedTypes.put("FNDEL", new Integer("25"));
		mappedTypes.put("GLADD", new Integer("26"));
		mappedTypes.put("GLCHG", new Integer("26"));
		mappedTypes.put("GLDEL", new Integer("26"));
		mappedTypes.put("LCADD", new Integer("27"));
		mappedTypes.put("LCCHG", new Integer("27"));
		mappedTypes.put("LCDEL", new Integer("27"));
		mappedTypes.put("LLADD", new Integer("28"));
		mappedTypes.put("LLCHG", new Integer("28"));
		mappedTypes.put("LLDEL", new Integer("28"));
		mappedTypes.put("READD", new Integer("29"));
		mappedTypes.put("RECHG", new Integer("29"));
		mappedTypes.put("REDEL", new Integer("29"));
		mappedTypes.put("TNADD", new Integer("30"));
		mappedTypes.put("TNCHG", new Integer("30"));
		mappedTypes.put("TNDEL", new Integer("30"));
		mappedTypes.put("FXADD", new Integer("31"));
		mappedTypes.put("FXCHG", new Integer("31"));
		mappedTypes.put("FXDEL", new Integer("31"));
		mappedTypes.put("PLADD", new Integer("32"));
		mappedTypes.put("PLCHG", new Integer("32"));
		mappedTypes.put("PLDEL", new Integer("32"));
		mappedTypes.put("DLADD", new Integer("33"));
		mappedTypes.put("DLCHG", new Integer("33"));
		mappedTypes.put("DLDEL", new Integer("33"));
		mappedTypes.put("DTADD", new Integer("34"));
		mappedTypes.put("DTCHG", new Integer("34"));
		mappedTypes.put("DTDEL", new Integer("34"));
		mappedTypes.put("FAADD", new Integer("35"));
		mappedTypes.put("FACHG", new Integer("35"));
		mappedTypes.put("FADEL", new Integer("35"));
		mappedTypes.put("BGADD", new Integer("36"));
		mappedTypes.put("BGCHG", new Integer("36"));
		mappedTypes.put("BGDEL", new Integer("36"));
		mappedTypes.put("PNADD", new Integer("37"));
		mappedTypes.put("PNCHG", new Integer("37"));
		mappedTypes.put("PNDEL", new Integer("37"));
		mappedTypes.put("PYADD", new Integer("38"));
		mappedTypes.put("PYCHG", new Integer("38"));
		mappedTypes.put("PYDEL", new Integer("38"));
		mappedTypes.put("PRCHG", new Integer("39"));
		mappedTypes.put("SWADD", new Integer("40"));
		mappedTypes.put("SWCHG", new Integer("40"));
		mappedTypes.put("SWDEL", new Integer("40"));
		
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

	public String getProcessTime(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		String processedTime = nonFinancialEventsHistMaintOccursData.getTimeStamp().toString();
		if (processedTime != null) {
			processedTime = (processedTime.substring(11, processedTime.length()));
		}
		return processedTime;
	}

	public String toFormattedString(Date date)
	{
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
	public String getKey1(NonFinancialEventsOnlMaintHistOccursData nonFinancialEventsHistMaintOccursData) 
	{
		if(!mappedTypes.containsKey(nonFinancialEventsHistMaintOccursData.getHistRecType()))
			return "" ;
		int hisRecType = ((Integer) mappedTypes.get(nonFinancialEventsHistMaintOccursData.getHistRecType())).intValue();
		switch (hisRecType) 
			{
			case 1:
				return toFormattedString(nonFinancialEventsHistMaintOccursData.getEffectiveDte());
			case 16:
				return toFormattedString(nonFinancialEventsHistMaintOccursData.getEffectiveDte());
			case 17:
				return nonFinancialEventsHistMaintOccursData.getStateCode();
			case 18:
				return nonFinancialEventsHistMaintOccursData.getStateCode();
			case 19:
				return nonFinancialEventsHistMaintOccursData.getAgentProfile();
			case 20:
				return nonFinancialEventsHistMaintOccursData.getAgentProfile();
			case 21:
				return nonFinancialEventsHistMaintOccursData.getAgentProfile();
			case 2:
				return nonFinancialEventsHistMaintOccursData.getContractTypeCode();
			case 3:
				return nonFinancialEventsHistMaintOccursData.getAgentProfile();
			case 4:
				return nonFinancialEventsHistMaintOccursData.getStateCode();
			case 5:
				return nonFinancialEventsHistMaintOccursData.getNoteType();
			case 6:
					if (nonFinancialEventsHistMaintOccursData.getPayeeName() != null)
						return nonFinancialEventsHistMaintOccursData.getPayeeName().replaceAll("( )+", " ");
					else 
						return nonFinancialEventsHistMaintOccursData.getPayeeName();
			case 7:
				return nonFinancialEventsHistMaintOccursData.getCommunicationType();
			case 8:
				return nonFinancialEventsHistMaintOccursData.getClearinghouseName();
			case 9:
				return nonFinancialEventsHistMaintOccursData.getAchievementCode();
			case 10:
				return nonFinancialEventsHistMaintOccursData.getAddressType().toString();
			case 11:
				return nonFinancialEventsHistMaintOccursData.getDeductionType();
			case 12:
				return toFormattedString(nonFinancialEventsHistMaintOccursData.getStartDte());
			case 23:
				return nonFinancialEventsHistMaintOccursData.getProductLine();
			case 24:
				return nonFinancialEventsHistMaintOccursData.getStateCode();
			case 25:
				return nonFinancialEventsHistMaintOccursData.getStateCode();
			case 26:
				return nonFinancialEventsHistMaintOccursData.getAgentProfile();
			case 27:
				return nonFinancialEventsHistMaintOccursData.getStateCode();
			case 28:
				return nonFinancialEventsHistMaintOccursData.getStateCode();
			case 29:
				return nonFinancialEventsHistMaintOccursData.getAgentProfile();
			case 30:
				return nonFinancialEventsHistMaintOccursData.getStateCode();
			case 31:
				return nonFinancialEventsHistMaintOccursData.getAgentProfile();
			case 32:
				return nonFinancialEventsHistMaintOccursData.getCoveragePlanCode();
			case 33:
				return nonFinancialEventsHistMaintOccursData.getDistributionTblId();
			case 34:
				return nonFinancialEventsHistMaintOccursData.getDistributionTblId();
			case 35:
				return nonFinancialEventsHistMaintOccursData.getAgentAccountId();
			case 36:
				return nonFinancialEventsHistMaintOccursData.getRequestType();
			case 37:
				return nonFinancialEventsHistMaintOccursData.getNameType().toString();
			case 38:
				return nonFinancialEventsHistMaintOccursData.getEftPriorityNumber().toString();
			case 40:
				return nonFinancialEventsHistMaintOccursData.getStateCode();
			/*case 39:
				return nonFinancialEventsHistMaintOccursData.getDebtMgmtGroupNum().toString();*/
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
			case 2:
				return toFormattedString(nonFinancialEventsHistMaintOccursData.getEffectiveDte());
			case 6:
				return toFormattedString(nonFinancialEventsHistMaintOccursData.getEffectiveDte());
			case 3:
				return nonFinancialEventsHistMaintOccursData.getHierarchyLevel().toString();
			case 4:
				return nonFinancialEventsHistMaintOccursData.getStatCompanyCode();
			case 8:
				return DateHelper.toFormattedString(nonFinancialEventsHistMaintOccursData.getStartDte());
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
			case 26:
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
			case 3:
				return toFormattedString(nonFinancialEventsHistMaintOccursData.getEffectiveDte());
			case 4:
				return nonFinancialEventsHistMaintOccursData.getAppointmentType();
			case 8:
				return DateHelper.toFormattedString(nonFinancialEventsHistMaintOccursData.getEndDte());
			case 18:
				return nonFinancialEventsHistMaintOccursData.getAppointmentType();
			case 19:
				return toFormattedString(nonFinancialEventsHistMaintOccursData.getEffectiveDte());
			case 20:
				return toFormattedString(nonFinancialEventsHistMaintOccursData.getEffectiveDte());
			case 21:
				return nonFinancialEventsHistMaintOccursData.getCoveragePlanCode();
			case 24:
				return nonFinancialEventsHistMaintOccursData.getAppointmentType();
			case 26:
				return nonFinancialEventsHistMaintOccursData.getGoalLevel();
			case 28:
				return nonFinancialEventsHistMaintOccursData.getLloaCode();
			case 29:
				return nonFinancialEventsHistMaintOccursData.getAddressType().toString();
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
			case 18:
				return nonFinancialEventsHistMaintOccursData.getCountyCode();
			case 19:
				return nonFinancialEventsHistMaintOccursData.getCoveragePlanCode();
			case 24:
				return nonFinancialEventsHistMaintOccursData.getAloaCode();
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
			case 17:
				return toFormattedString(nonFinancialEventsHistMaintOccursData.getEffectiveDte());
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
		return "HISTORYNONFINANCIAL";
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
		if (getHistRecType() != null
				&& (!(getHistRecType().equalsIgnoreCase("00000")) && !(getHistRecType().trim().equalsIgnoreCase(""))))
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
	public List<SelectItem> getFieldLabelOptions() 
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
		try{
			keyModel.setCompanyCode(cpyCde);
			keyModel.setAgentId(agent);
			if (getSearchTypeOption().equalsIgnoreCase("A")) {
				keyModel.setOnlMaintHistRecType(DAOUtils.getJustifiedString("", 5));
			} else if (getSearchTypeOption().equalsIgnoreCase("B")) {
			keyModel.setOnlMaintHistRecType(getHistRecType());
			keyModel.setOnlMaintHistFieldLabel(getFieldLabel());
			keyModel.setStartDate(getStartDte());
			keyModel.setEndDate(getEndDte());
			keyModel.setOriginatorCode(getUserIdField());
			}
		}catch(BusinessObjectException e){
			FacesUtils.addErrorMessages(e);
		}
		
		Map<String, Object> param = new HashMap<String, Object>();
		param.put(NonFinancialHistoryDetailCustomBackingBean.PRODUCER_DETAIL_KEY, keyModel);
		param.put(NonFinancialHistoryDetailCustomBackingBean.PRODUCER_NON_FINANCIAL_DETAIL_KEY, record);
		bindParametersMap(param);
		
		isFromProducerNonFinancialDetail = true;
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
		InquiryRequest model = parameters.get(NonFinancialHistoryDetailCustomBackingBean.PRODUCER_DETAIL_KEY);
		return model;
	}
	
	private NonFinancialRecordList buildnonFinancialRecordListDetailkey()
			throws BusinessException
		{
			@SuppressWarnings("unchecked")
			Map<String, NonFinancialRecordList> parameters = (Map<String, NonFinancialRecordList>) getParametersMap();
			NonFinancialRecordList model = parameters.get(NonFinancialHistoryDetailCustomBackingBean.PRODUCER_NON_FINANCIAL_DETAIL_KEY);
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
			//setNonFinancialRecordListSelectedRows("NonFinancialRecordList_" + idx);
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
		Sheet sheet = workbook.createSheet("Producer History Non-Financial");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
	        OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Producer History NonFin Data.xlsx");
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
		
		List<NonFinancialRecordList> prodNonFinList = nonFinancialHistoryRecord.getNonFinancialRecordList();
		Row row = null;
		Cell cell = null;
		for(int i=0;i<prodNonFinList.size();i++)
	    {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			String coreValue=prodNonFinList.get(i).getHistRecType();
			//String disValue = SelectHelper.getDisplayValue(getUserContext(), "HistoryType", coreValue);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "HistoryType", prodNonFinList.get(i).getHistRecType()).toUpperCase());
	    	
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((NonFinancialRecordList)prodNonFinList.get(i)).getKey1());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((NonFinancialRecordList)prodNonFinList.get(i)).getKey2());
	    	
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((NonFinancialRecordList)prodNonFinList.get(i)).getKey3());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((NonFinancialRecordList)prodNonFinList.get(i)).getKey4());
	    	
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
	    	cell.setCellValue(((NonFinancialRecordList)prodNonFinList.get(i)).getKey5());
	    	
	    	cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			String fieldLabel= prodNonFinList.get(i).getFieldLabel();
			if(fieldLabel != null){
				cell.setCellValue(((NonFinancialRecordList)prodNonFinList.get(i)).getFieldLabel().toUpperCase());
				}
	    	else{
	    		cell.setCellValue(((NonFinancialRecordList)prodNonFinList.get(i)).getFieldLabel());
				}
	    	
	    	cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
	    	cell.setCellValue(DateHelper.toFormattedString(prodNonFinList.get(i).getProcessedDte()));
	    	
	    	cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
	    	cell.setCellValue(((NonFinancialRecordList)prodNonFinList.get(i)).getAgentId());
	    }
	}
}