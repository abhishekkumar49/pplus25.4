package com.csc.fsg.life.webapp.pplus.producer;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.ProducerInqChgDelService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalBrokerDealerData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: ENH1267, PPLUS-3583, PPLUSDEV-9464, ENH1319, T0241 */
/**
 * Basic backing bean for the ProducerMaintenanceTradingPartner event.
 */
public class ProducerMaintenanceTradingPartnerCustomBackingBean extends
		ProducerMaintenanceTradingPartnerBackingBean {

	
	// Agent Inquiry
	InquiryRequest inquiryRequest;

	private String cpyCode;
	private String agentId;
	private String result;

	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public ProducerMaintenanceTradingPartnerCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerMaintenanceTradingPartnerCustom");
	}
	public void init() throws BusinessException {
		// Call framework first.
		super.init();
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Producer p = context.getCurrentProducer();
		cpyCode = p.getCompanyCode();
		agentId = p.getProducerId();
		
		if (operation == null)
			setOperation("INQUIRY");

		if (getOperation().equalsIgnoreCase("INQUIRY"))
			fetchProducer();
	}

	public String fetchProducer() throws BusinessObjectException {
		// delegate to business service for fetch processing
		try {
			if (((PPlusUserContext) getUserContext()).hasCurrentAgentPersonal(agentId))
				agentPersonal = ((PPlusUserContext) getUserContext()).getCurrentAgentPersonal();
			else
				agentPersonal = getAgentPersonalInfo(cpyCode, agentId);
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}finally{
			if(agentPersonal==null){
				agentPersonal = (AgentPersonal)getBean("agentPersonal");
				agentPersonal.init(getUserContext());
			}
			agentPersonalBrokerDealerData = agentPersonal
			.createAgentPersonalBrokerDealerData();
		}
		return "success";
	}
	
	public void agentPersonalBrokerDealerDataSelectedRowChanged(jakarta.faces.event.ValueChangeEvent event) throws BusinessObjectException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if(getAgentPersonalBrokerDealerDataSelectedObject()!=null){
			agentPersonalBrokerDealerData.setClearinghouseName(getAgentPersonalBrokerDealerDataSelectedObject().getClearinghouseName());
			agentPersonalBrokerDealerData.setTradePartnerIdNum(getAgentPersonalBrokerDealerDataSelectedObject().getTradePartnerIdNum());
			agentPersonalBrokerDealerData.setStartDate(getAgentPersonalBrokerDealerDataSelectedObject().getStartDate());
			agentPersonalBrokerDealerData.setEendDate(getAgentPersonalBrokerDealerDataSelectedObject().getEendDate());
		}
		setOperation("UPDATE");
		if(event.getNewValue()==""){
			setAgentPersonalBrokerDealerDataSelectedRows(String.valueOf(event.getOldValue()));
		}
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"TRADINGPARTNERI");

		FacesContext.getCurrentInstance().renderResponse();
	}
	
	public String processDelete(){
		setOperation("DELETE");
		result = processSubmit();
		return result;
	}
	
	public String processSubmit(){
		
		if(getOperation().equalsIgnoreCase("ADD") || getOperation().equalsIgnoreCase("UPDATE")){
			result = validate();
			if(result.equalsIgnoreCase("failure"))
				return result;
		}
		try {
			ServiceParam param = buildServiceParam();
		
			if(!getAgentPersonalBrokerDealerDataSelectedRows().equalsIgnoreCase(""))
				agentPersonal.getAgentPersonalBrokerDealerData().remove(getAgentPersonalBrokerDealerDataSelectedObject());
			
			if(getOperation().equalsIgnoreCase("ADD") || getOperation().equalsIgnoreCase("UPDATE")) {
				if(agentPersonalBrokerDealerData.getEendDate() == null || agentPersonalBrokerDealerData.getEendDate().equals("")){
					agentPersonalBrokerDealerData.setEendDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				}
				agentPersonal.getAgentPersonalBrokerDealerData().add(agentPersonalBrokerDealerData);
			}
			((ProducerInqChgDelService)getService("producerInqChgDelService")).update(param, agentPersonal);
			setOperation("INQUIRY");
			setFieldChangeInd(false);
			((PPlusUserContext) getUserContext()).setCurrentAgentPersonal(null);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("ProducerMaintenanceTradingPartnerBackingBean");
				
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}
		return "success";
	}
	

	public String validate() {
		String rowIndex = getAgentPersonalBrokerDealerDataSelectedRows();
		List brokerDealerRecords = getAgentPersonalBrokerDealerDataTableModel();

		if (agentPersonalBrokerDealerData.getClearinghouseName().trim().length() == 0 || agentPersonalBrokerDealerData.getClearinghouseName().equalsIgnoreCase("DEFAULT")) {
			FacesUtils.addErrorMessage("agentPersonalBrokerDealerDataClearinghouseName",
					errorUtil.getMessage("invalid_clearing_house"));
		}

		if (agentPersonalBrokerDealerData.getTradePartnerIdNum().trim().length() == 0) {
			FacesUtils.addErrorMessage("agentPersonalBrokerDealerDataTradePartnerIdNum",
					errorUtil.getMessage("invalid_trading_partner_id"));
		}
		//Begin ** SPR 153 ** VA ** Rel 8.02 ** 8/1/08
		if(agentPersonalBrokerDealerData.getStartDate()== null){
			FacesUtils.addErrorMessage("agentPersonalBrokerDealerDataStartDate",
					errorUtil.getMessage("no_strt_dte"));
		}
		
		if(agentPersonalBrokerDealerData.getEendDate()!=null && agentPersonalBrokerDealerData.getStartDate()!= null){
			if (agentPersonalBrokerDealerData.getEendDate().before(agentPersonalBrokerDealerData.getStartDate())) {
				FacesUtils.addErrorMessage("agentPersonalBrokerDealerDataEendDate",
						errorUtil.getMessage("end_dte_lt_strt_dte"));
			}
		}
		//End ** SPR 153 ** VA ** Rel 8.02 ** 8/1/08
		for (int i = 0; i < brokerDealerRecords.size(); i++) {
			AgentPersonalBrokerDealerData brokerDealerData = (AgentPersonalBrokerDealerData) brokerDealerRecords
					.get(i);
			// First check if clearing house number already exist
			if (brokerDealerData.getClearinghouseName().equalsIgnoreCase(
					agentPersonalBrokerDealerData.getClearinghouseName())) {
				// If no row is selected
				if (rowIndex == null || rowIndex.trim().length() == 0) {
					FacesUtils.addErrorMessage("agentPersonalBrokerDealerDataClearinghouseName",
							errorUtil.getMessage("existing_clearing_house"));
				}
			}
		}
		if(agentPersonalBrokerDealerData.getClearinghouseName().trim().equalsIgnoreCase("NSCC")){
			if(agentPersonalBrokerDealerData.getTradePartnerIdNum().trim().length()> 4){
				FacesUtils.addErrorMessage("agentPersonalBrokerDealerDataTradePartnerIdNum",
						errorUtil.getMessage("trading_partner_length"));
			}
		}
		if (FacesUtils.hasErrorMessages())
			return "failure";

		return "success";

	}
	
	public String processAdd() throws BusinessObjectException{
		agentPersonalBrokerDealerData = agentPersonal.createAgentPersonalBrokerDealerData();
		setOperation("ADD");
		setAgentPersonalBrokerDealerDataSelectedRows("");
		return "TRADINGPARTNERI";
	}
	
	public String processCancel() {
		FacesUtils.resetManagedBean("ProducerMaintenanceTradingPartnerBackingBean");
		return "TRADINGPARTNERI";
	}
	
	@Override
	public String generateExcelFileToExportAgentPersonalBrokerDealerDataData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("TradingPartner");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
	        OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Trading Partner Data.xlsx");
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
		columnNames.add("Clearing House Name");
		columnNames.add("Trade Partner Id");
		columnNames.add("Start Date");
		columnNames.add("End Date");
		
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

		List<AgentPersonalBrokerDealerData> tradePartnerList = agentPersonal.getAgentPersonalBrokerDealerData();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < tradePartnerList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "ClearingHouseName", tradePartnerList.get(i).getClearinghouseName()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((AgentPersonalBrokerDealerData) tradePartnerList.get(i)).getTradePartnerIdNum());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(tradePartnerList.get(i).getStartDate()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(tradePartnerList.get(i).getEendDate()));

		}
	}
}