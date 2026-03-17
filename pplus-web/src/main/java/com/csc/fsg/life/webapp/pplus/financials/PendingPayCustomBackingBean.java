package com.csc.fsg.life.webapp.pplus.financials;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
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
import org.springframework.beans.support.MutableSortDefinition;
import org.springframework.beans.support.PropertyComparator;
import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.ApayModel;
import com.csc.fsg.life.pplus.arch.bo.AprpfModel;
import com.csc.fsg.life.pplus.arch.bo.AprpfModelImpl;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecords;
import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecordsApayOccursData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: PPLUSREL1301-1818, PPLUSREL1301-2278, T0180, PP1402-30, T0202, ENH1267, PPLUS-2423, PPLUS-2425, ENH1291, ENH1331 */

public class PendingPayCustomBackingBean extends PendingPayBackingBean {

	private FacesErrorUtil errorUtil = null;
	private InquiryRequest inquiryRequest; 
	private String cpyCde;
	private String agentId;
	private String page = "";
	private boolean accountVisible = false;
	private boolean paymentSourceVisible;
	private boolean writingAgentIdVisible;
	private boolean writingAgentProfVisible;
	private boolean amountPaidVisible;
	private boolean paymentAccountVisible;
	private boolean debitCreditCodeVisible;
	private boolean isNextBtnClicked;
	private boolean isPrevBtnClicked;
	
	
	public PendingPayCustomBackingBean()
	{
		
		producerPaymentRecords = (ProducerPaymentRecords)getBean("producerPaymentRecords");
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.financials.PendingPayCustom");
	}
		
	TreeMap <String, String> policy = new TreeMap<String, String>();
	public void init()throws BusinessException
	{
		if (isInitialized())
			return;
		super.init();
		Producer p = ((PPlusUserContext)getUserContext()).getCurrentProducer();
		cpyCde=p.getCompanyCode();
		agentId = p.getProducerId();

		if(producerPaymentRecords==null)
			producerPaymentRecords = (ProducerPaymentRecords)getBean("producerPaymentRecords");
		
		AprpfModel requestData = (AprpfModelImpl) getBean("aprpfModel");
		requestData.setCompanyCode(cpyCde);
		requestData.setAgentId(agentId);
		requestData.setProductType("");
		AprpfModel apptloaModel = (AprpfModel)getPendingPayService().getNextPayDate(requestData,
				(PPlusUserContext) getUserContext());
		if(apptloaModel!=null)
			setNextSchDate(apptloaModel.getNextPayDate());
		if(page.equalsIgnoreCase("")){
			String fromPendingPayDetail = (String)FacesUtils.getRequestAttribute("FromPendingPayDetail");
			if(fromPendingPayDetail != null && fromPendingPayDetail.equalsIgnoreCase("true")){
				setSearchType((String)FacesUtils.getSessionAttribute("searchType"));
				setLowLevelSearchType((String)FacesUtils.getSessionAttribute("lowLevelSearchType"));
				FacesUtils.removeSessionAttribute("searchType");
				FacesUtils.removeSessionAttribute("lowLevelSearchType");
			}
			getAgentPaymentRecords();
		}
		if(page.equalsIgnoreCase("PendingPayDetail"))
		{
			displayEventDetail(getProducerPaymentRecordsApayOccursDataSelectedObject());
		}
	}

	public String getAgentPaymentRecords()
	{
		try{
			
			ProducerPaymentRecords	producerPayRecords=(ProducerPaymentRecords)getBean("producerPaymentRecords");	
			ServiceParam param = buildServiceParam();
			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");	
			inquiryRequest.init(getUserContext());
			inquiryRequest.setHistoryAgentId(agentId);
			inquiryRequest.setCompanyCode(cpyCde);
			inquiryRequest.setAgentType(getLowLevelSearchType());
			if (getEventList() != null)
				inquiryRequest.setTransId(getEventList());
			else
				inquiryRequest.setTransId("");
			setNextPrevIndicatorsForInquiry();
			
			producerPaymentRecords = (ProducerPaymentRecords)getBean("producerPaymentRecords");	
			if(getSearchType().equalsIgnoreCase("SV")){
				inquiryRequest.setPayHoldIndicator("N");				
				inquiryRequest.setFunctionType(getDateSearchType());				
				if(getEventList()!=null)
					inquiryRequest.setTransId(getEventList());
				
				if(getStartDate()!=null)
				inquiryRequest.setStartDate(getStartDate());
				if(getEndDate()!=null)
					inquiryRequest.setEndDate(getEndDate());
				
				inquiryRequest.setAgentType(getLowLevelSearchType());
				if(getAccount()!=null)
					inquiryRequest.setHistoryPolicyNumber(getAccount().getValue().toString());
				
				inquiryRequest.setAgentFileCode(null);
				inquiryRequest.setPolicyFileCode(null);
				producerPayRecords = (ProducerPaymentRecords)getPendingPayService().inquire(param, inquiryRequest);
				if (producerPayRecords != null) {
					setNextPrevIndicators(producerPayRecords);
				}
				setAgntPriAcctBal(new Double(producerPayRecords.getAgntPriAcctBal()));
				setNetPendPayBal(new Double(producerPayRecords.getNetPendPayBal()));
				setDtccAccBal(new Double(producerPayRecords.getDtccAccountBalance()));
				
				for (ProducerPaymentRecordsApayOccursData record : producerPayRecords.getProducerPaymentRecordsApayOccursData()){
					if (record.getHeldIndicator().trim().equalsIgnoreCase("")
							&& !record.getPaidAgentId().trim().equals(record.getPaidAgentNumber())) {
						record.setPaidAgentNumber(
								record.getPaidAgentNumber().substring(record.getPaidAgentNumber().length() - 3));
					} else {
						record.setPaidAgentNumber("");
					}
					if (record.getOtherRealAmount() == 0.00)
						record.setPaymentAccount("");
					producerPaymentRecords.getProducerPaymentRecordsApayOccursData().add(record);
				}
				producerPaymentRecords.setMoreOccursIndicator(producerPayRecords.getMoreOccursIndicator());
				producerPaymentRecordsApayOccursDataDataClearSelectedPage();
			}
			
			else if(getSearchType().equalsIgnoreCase("SH")){
				inquiryRequest.setPayHoldIndicator("Y");				
				inquiryRequest.setFunctionType(getDateSearchType());				
				if(getEventList()!=null)
					inquiryRequest.setTransId(getEventList());
				if(getStartDate()!=null)
					inquiryRequest.setStartDate(getStartDate());
					if(getEndDate()!=null)
						inquiryRequest.setEndDate(getEndDate());
				inquiryRequest.setAgentType(getLowLevelSearchType());
				if(getAccount()!=null)
					inquiryRequest.setHistoryPolicyNumber(getAccount().getValue().toString());
				inquiryRequest.setAgentFileCode(null);
				inquiryRequest.setPolicyFileCode(null);	
				producerPayRecords = (ProducerPaymentRecords)getPendingPayService().inquire(param, inquiryRequest);
				if (producerPayRecords != null) {
					setNextPrevIndicators(producerPayRecords);
				}
				setAgntPriAcctBal(new Double(producerPayRecords.getAgntPriAcctBal()));
				setNetPendPayBal(new Double(producerPayRecords.getNetPendPayBal()));	
				setDtccAccBal(new Double(producerPayRecords.getDtccAccountBalance()));
				for (ProducerPaymentRecordsApayOccursData record : producerPayRecords.getProducerPaymentRecordsApayOccursData()){
					if (record.getHeldIndicator().trim().equalsIgnoreCase("H")
							&& !record.getPaidAgentId().trim().equals(record.getPaidAgentNumber())) {
						record.setPaidAgentNumber(
								record.getPaidAgentNumber().substring(record.getPaidAgentNumber().length() - 3));
					} else {
						record.setPaidAgentNumber("");
					}
					if (record.getOtherRealAmount() == 0.00)
						record.setPaymentAccount("");
					producerPaymentRecords.getProducerPaymentRecordsApayOccursData().add(record);
				}
				producerPaymentRecords.setMoreOccursIndicator(producerPayRecords.getMoreOccursIndicator());
				producerPaymentRecordsApayOccursDataDataClearSelectedPage();
			}
			else {
			if(getLowLevelSearchType().equalsIgnoreCase("A"))
				setAccount(null);
			inquiryRequest.setFunctionType(getDateSearchType());
			if(getEventList()!=null)
			inquiryRequest.setTransId(getEventList());
			if(getStartDate()!=null)
				inquiryRequest.setStartDate(getStartDate());
				if(getEndDate()!=null)
					inquiryRequest.setEndDate(getEndDate());
			inquiryRequest.setPayHoldIndicator("");
			inquiryRequest.setAgentType(getLowLevelSearchType());
			if(getAccount()!=null)
			inquiryRequest.setHistoryPolicyNumber(getAccount().getValue().toString());
			producerPayRecords = (ProducerPaymentRecords)getPendingPayService().inquire(param, inquiryRequest);
			if (producerPayRecords!= null) {
				setNextPrevIndicators(producerPayRecords);
			}
			setAgntPriAcctBal(new Double(producerPayRecords.getAgntPriAcctBal()));
			setNetPendPayBal(new Double(producerPayRecords.getNetPendPayBal()));
			setDtccAccBal(new Double(producerPayRecords.getDtccAccountBalance()));
				
			for(ProducerPaymentRecordsApayOccursData record : producerPayRecords.getProducerPaymentRecordsApayOccursData()) {
					if (record.getPaidAgentId().trim().equals(record.getPaidAgentNumber())) {
						record.setPaidAgentNumber("");
					} else {
						record.setPaidAgentNumber(
								record.getPaidAgentNumber().substring(record.getPaidAgentNumber().length() - 3));
					}
					if (record.getOtherRealAmount() == 0.00)
						record.setPaymentAccount("");
					producerPaymentRecords.getProducerPaymentRecordsApayOccursData().add(record);
				
			}
			producerPaymentRecords.setMoreOccursIndicator(producerPayRecords.getMoreOccursIndicator());
				
			//Set the table scroller to initial state when moving on a new tab
			producerPaymentRecordsApayOccursDataDataClearSelectedPage();
			getProducerPaymentRecordsApayOccursDataTableComponent().initDataScroller();
			//Set the suggestion list
			setPolicyTypeSuggestions();
//			if(getSearchType().equalsIgnoreCase("SH")||getSearchType().equalsIgnoreCase("SV")){
//				primaryAccountVisible = producerPayRecords.getAgntPriAcctBal();
//				netPendingPay = producerPayRecords.getNetPendPayBal();
				
//				setAgntPriAcctBal(new Double(producerPayRecords.getAgntPriAcctBal()));
//				setNetPendPayBal(new Double(producerPayRecords.getNetPendPayBal()));	
//			}
//			else{
//				primaryAccountVisible = producerPaymentRecords.getAgntPriAcctBal();
//				netPendingPay = producerPaymentRecords.getNetPendPayBal();
//				if(producerPaymentRecords.getAgntPriAcctBal().trim().length()!=0)
//					setAgntPriAcctBal(new Double(producerPaymentRecords.getAgntPriAcctBal()));
//				if(producerPaymentRecords.getNetPendPayBal().trim().length()!=0)
//					setNetPendPayBal(new Double(producerPaymentRecords.getNetPendPayBal()));
//			}
		 }
		}
		catch (BusinessException e) {
	 		String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
	 		if(errorCode == null || !errorCode.equalsIgnoreCase("C567"))
	 			FacesUtils.addErrorMessages(e);
			return "failure";
		}catch (Exception e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: "+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}
		if (producerPaymentRecords != null) {
			if (producerPaymentRecords.getMoreOccursIndicator().equals("Y")) {
				if (!isPrevBtnClicked && !isNextBtnClicked)
					errorUtil.addBundleMessage("search_refinement_required");
				enableNextBtn = "Y";
			} else {
				enableNextBtn = "N";
			}
			if (producerPaymentRecords.getPrevOccursIndicator().equals("Y")) {
				enablePrevBtn = "Y";
			} else {
				enablePrevBtn = "N";
			}
		}
		isPrevBtnClicked = false;
		isNextBtnClicked = false;
		return "success";
	}
	
	private void setNextPrevIndicatorsForInquiry() throws BusinessException {
		if (isPrevBtnClicked) {
			inquiryRequest.setNextInquiryRetrievalKey(producerPaymentRecords.getPrevKey());
			inquiryRequest.setPreviousIndicator(producerPaymentRecords.getPrevOccursIndicator());
		} else if (isNextBtnClicked) {
			inquiryRequest.setNextInquiryRetrievalKey(producerPaymentRecords.getNextKey());
			inquiryRequest.setMoreIndicator(producerPaymentRecords.getMoreOccursIndicator());
		} else {
			inquiryRequest.setPreviousIndicator("N");
			inquiryRequest.setMoreIndicator("N");
		}
	}

	private String validate() {
		if(startDate!=null && endDate!=null){
			if(getStartDate().after(getEndDate())){
				FacesUtils.addErrorMessage( "endDate" , errorUtil.getMessage("end_date_le_begin_date") );
				return "failure";
			}
		}
		return "success";
	}

	
	/**
	 * Value Change Event for the Row clicked by user.
	 * @return 
	 */
	public void producerPaymentRecordsApayOccursDataSelectedRowChanged(
			ValueChangeEvent event) throws ServiceManagerException,
			BusinessException {

		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getProducerPaymentRecordsApayOccursDataSelectedObject() != null){
			page = "PendingPayDetail" ;				
			displayEventDetail(getProducerPaymentRecordsApayOccursDataSelectedObject());
		}
		if (event.getNewValue() == "") {
			setProducerPaymentRecordsApayOccursDataSelectedRows(String.valueOf(event
					.getOldValue()));
		}

		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null,
				page);
		FacesContext.getCurrentInstance().renderResponse();	
	}
	
	private String displayEventDetail(
			ProducerPaymentRecordsApayOccursData producerPaymentRecordsApayOccursDataSelectedObj) throws BusinessObjectException {
	
		this.producerPaymentRecordsApayOccursData = producerPaymentRecordsApayOccursDataSelectedObj;
		setEventId(producerPaymentRecordsApayOccursData.getTransId());
		List<SelectItem> events = getEventListOptions();
		for(SelectItem selectedEvent : events){
			if(selectedEvent.getValue().equals(getEventId())){
				setTransId(selectedEvent.getLabel());
				break;
			}
			
		}
		FacesUtils.setSessionAttribute("searchType", getSearchType());
		FacesUtils.setSessionAttribute("lowLevelSearchType", getLowLevelSearchType());
		//begin *** abansal21 *** requirement changed
		/*if(getEventId().equalsIgnoreCase("AX")&&(this.producerPaymentRecordsApayOccursData.getBonusPlanId().equalsIgnoreCase("BW Plan1")||this.producerPaymentRecordsApayOccursData.getBonusPlanId().equalsIgnoreCase("BW Plan2"))){
			producerPaymentRecordsApayOccursData.setCovPlanCode("");
			producerPaymentRecordsApayOccursData.setPremiumAmount(new Double(0));
			producerPaymentRecordsApayOccursData.setWritingAgentId("");
			producerPaymentRecordsApayOccursData.setWritingAgentProf("");
			producerPaymentRecordsApayOccursData.setAmountPaid(new Double(0));
			producerPaymentRecordsApayOccursData.setCommRate(new Double(0));
			producerPaymentRecordsApayOccursData.setCommPercentSpl(new Double(0));
			
		}*/
		if(!getEventId().trim().equalsIgnoreCase("AX"))
			this.producerPaymentRecordsApayOccursData.setBonusPlanId("");
			
		//end *** abansal21 *** requirement changed
		
		if(getEventId().trim().equalsIgnoreCase("AE") || getEventId().trim().equalsIgnoreCase("DU") || getEventId().trim().equalsIgnoreCase("EX") || getEventId().trim().equalsIgnoreCase("SV") )
			this.producerPaymentRecordsApayOccursData.setPaySubordAgent(null);
		
		return "PendingPayDetail";
	}
	
	public String backToPPay(){
		return "PENDINGPAY";
	}

	public boolean isAccountVisible() {
		return accountVisible;
	}
	
	public boolean isPaymentSourceVisible() {
		return paymentSourceVisible;
	}

	public boolean isWritingAgentIdVisible() {
		return writingAgentIdVisible;
	}
	
	public boolean isAmountPaidVisible() {
		return amountPaidVisible;
	}
	
	public boolean isWritingAgentProfVisible() {
		return writingAgentProfVisible;
	}
	
	public boolean isPaymentAccountVisible() {
		return paymentAccountVisible;
	}
	
	public boolean isDebitCreditCodeVisible() {
		return debitCreditCodeVisible;
	}

	/**
	 * Get a list of suggestions for PolicySuggestions.
	 *
	 * @param partialInput
	 *        The partial input accumulated in the text control associated with 
	 *        the suggestion box, from which this method call is originating.
	 *
	 * @return The list of items used to populate the suggestion box
	 *         associated with PolicySuggestions.   
	 */
		
	@Override
	public List<SelectItem> getAccountSuggestions(String partialInput)
	{
		
		List<SelectItem> visibleOptions = new ArrayList<SelectItem>();
		String input = (String) partialInput;
		
		if (StringUtils.hasText(input))
		{
			List<SelectItem> allOptions = setPolicyTypeSuggestions();
			if (input.matches("^[\\*]+$"))
			{
				visibleOptions.addAll(allOptions);
			}
			else
			{
				input = input.toUpperCase();
				for (SelectItem option : allOptions)
					if (option.getLabel().toUpperCase().startsWith(input))
						visibleOptions.add(option);
			}
			
			PropertyComparator.sort(visibleOptions, new MutableSortDefinition("label", true, true));
		}
		
		return visibleOptions;
	}	
 
   /**
	 * Respond to row selection in the suggestion box associated 
	 * with PolicyTypeSuggestions.   
	 * <p>
	 * This method should be overridden in a subclass, in order to provide 
	 * a meaningful response.
     * @return 
	 */

	public List <SelectItem> setPolicyTypeSuggestions()
	{
		try
		{			
			for(ProducerPaymentRecordsApayOccursData record: producerPaymentRecords.getProducerPaymentRecordsApayOccursData()){
					String polNum = record.getPolicyNumber();
					policy.put(polNum, polNum);
			}			
		}
		catch (IndexOutOfBoundsException e)
		{
			FacesUtils.addErrorMessage(e.toString());
			e.printStackTrace();
		}
		return SelectHelper.setUpSelectItem(policy);
	}
	
	@Override
	public String generateExcelFileToExportProducerPaymentRecordsApayOccursDataData() {
		createExcelSheetForPendingPayData(false,producerPaymentRecords.getProducerPaymentRecordsApayOccursData()); 
		return "success";
	}
	
	private void createExcelSheetForPendingPayData(boolean exportAll, List pendingPayRecords) {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Pending Pay");
		addColumnsInExcelSheet(sheet, 0);
		if (exportAll) {
			addDetailsRowInPendingPayExcelsheet(sheet, 1, pendingPayRecords);
		} else {
			addRowsInExcelSheet(sheet, 1, pendingPayRecords);
		}
		try {
	        OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Pending Pay Data.xlsx");
	        workbook.write(os);
	        os.flush();
	        os.close();
	        FacesContext.getCurrentInstance().responseComplete();
		} catch (IOException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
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
		columnNames.add("Policy");
		columnNames.add("Process Date");
		columnNames.add("Event");
		columnNames.add("Rev Code");
		columnNames.add("Contra Premium Ind");
		columnNames.add("Producer ID");
		columnNames.add("Profile");
		columnNames.add("Distrib Prod ID");
		columnNames.add("Distrib %");
		columnNames.add("Amount Paid");
		columnNames.add("Other Account Impact");
		columnNames.add("Distrib(+/-)");
		columnNames.add("Distrib Account Id");
		columnNames.add("Held Ind");
		columnNames.add("Effective Date");
		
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
	private void addRowsInExcelSheet(Sheet sheet, int rowNum, List<ProducerPaymentRecordsApayOccursData> pendingPayList) {

		@SuppressWarnings("unchecked")
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < pendingPayList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ProducerPaymentRecordsApayOccursData) pendingPayList.get(i)).getPolicyNumber());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(pendingPayList.get(i).getProcessDate()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ProducerPaymentRecordsApayOccursData) pendingPayList.get(i)).getTransId());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ProducerPaymentRecordsApayOccursData) pendingPayList.get(i)).getReversalCode());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ProducerPaymentRecordsApayOccursData) pendingPayList.get(i)).getContraPremiumInd());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ProducerPaymentRecordsApayOccursData) pendingPayList.get(i)).getPaidAgentId());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ProducerPaymentRecordsApayOccursData) pendingPayList.get(i)).getPaidAgentNumber());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ProducerPaymentRecordsApayOccursData) pendingPayList.get(i)).getDistribAgentId());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ProducerPaymentRecordsApayOccursData) pendingPayList.get(i)).getDistributionSplit());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			if (pendingPayList.get(i).getRealAmountPaid() != null)
				cell.setCellValue(String.format("%.2f", pendingPayList.get(i).getRealAmountPaid()));
			else
				cell.setCellValue("");
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			if (pendingPayList.get(i).getOtherRealAmount() != null)
			cell.setCellValue(String.format("%.2f", pendingPayList.get(i).getOtherRealAmount()));
			else
				cell.setCellValue("");
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ProducerPaymentRecordsApayOccursData) pendingPayList.get(i)).getPostingAmountSign());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ProducerPaymentRecordsApayOccursData) pendingPayList.get(i)).getDistribAcctId());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ProducerPaymentRecordsApayOccursData) pendingPayList.get(i)).getHeldIndicator());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(pendingPayList.get(i).getEffectiveDate()));
		}
	}
	
	/**
	 * Add rows in the excel sheet.
	 * 
	 * @param sheet
	 * @param rowNum
	 *            Starting index of row from which all rows need to be added.
	 */
	private void addDetailsRowInPendingPayExcelsheet(Sheet sheet, int rowNum,List<ApayModel> apayList) {

		@SuppressWarnings("unchecked")
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < apayList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ApayModel) apayList.get(i)).getPolicyNum());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(apayList.get(i).getProcessDtR()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ApayModel) apayList.get(i)).getTransId());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ApayModel) apayList.get(i)).getReversalCd());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ApayModel) apayList.get(i)).getContraPremiumInd());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ApayModel) apayList.get(i)).getPaidAgentId());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ApayModel) apayList.get(i)).getWritingAgentPro());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ApayModel) apayList.get(i)).getDistribAgentId());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ApayModel) apayList.get(i)).getDistribSplit());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			if (apayList.get(i).getRealAmtPaid() != null)
				cell.setCellValue(String.format("%.2f", apayList.get(i).getRealAmtPaid()));
			else
				cell.setCellValue("");
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			if (apayList.get(i).getOtherRealAmt() != null)
			cell.setCellValue(String.format("%.2f", apayList.get(i).getOtherRealAmt()));
			else
				cell.setCellValue("");
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ApayModel) apayList.get(i)).getPostingAmt());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ApayModel) apayList.get(i)).getDistribAcctId());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((ApayModel) apayList.get(i)).getHeldInd());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(apayList.get(i).getEffDtR()));
		}
	}
	
	public String getPreviousSetOfRecords() {
		isPrevBtnClicked = true;
		return getAgentPaymentRecords();
	}

	public String getNextSetOfRecords() {
		isNextBtnClicked = true;
		return getAgentPaymentRecords();
	}

	
	public void exportAllRecords() {
		List<ApayModel> allPendingPayRecords = null;
		ApayModel apayModel = (ApayModel)getBean("apayModel");
		setInquiryDataForExportAll(apayModel);
		try {
			allPendingPayRecords = getPendingPayService().getAllPendingPayRecords(apayModel,
					(PPlusUserContext) getUserContext());
			createExcelSheetForPendingPayData(true, allPendingPayRecords);
		} catch (DataAccessException e) {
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
	}

	private void setInquiryDataForExportAll(ApayModel apayModel) {
		apayModel.setCompanyCd(cpyCde);
		apayModel.setPaidAgentId(agentId);
		if (getEventList() != null && getEventList().trim().length() > 0)
			apayModel.setTransId(getEventList());
		if (getDateSearchType() != null && getDateSearchType().trim().contentEquals("E")) {
			apayModel.setDateType(getDateSearchType().trim());
			if (getStartDate() != null)
				apayModel.setStartDate(getStartDate());
			if (getEndDate() != null)
				apayModel.setEndDate(getEndDate());
		} else if (getDateSearchType() != null && getDateSearchType().trim().contentEquals("P")) {
			apayModel.setDateType(getDateSearchType().trim());
			if (getStartDate() != null)
				apayModel.setStartDate(getStartDate());
			if (getEndDate() != null)
				apayModel.setEndDate(getEndDate());
		}

		if (getAccount() != null && getAccount().getValue().toString().trim().length() > 0)
			apayModel.setPolicyNum(DAOUtils.getJustifiedString(getAccount().getValue().toString(), 15));
	}

	private void setNextPrevIndicators(ProducerPaymentRecords producerPayRecords) throws BusinessObjectException {
		producerPaymentRecords.setNextKey(producerPayRecords.getNextKey());
		producerPaymentRecords.setPrevKey(producerPayRecords.getPrevKey());
		producerPaymentRecords.setMoreOccursIndicator(producerPayRecords.getMoreOccursIndicator());
		producerPaymentRecords.setPrevOccursIndicator(producerPayRecords.getPrevOccursIndicator());
	}
}

