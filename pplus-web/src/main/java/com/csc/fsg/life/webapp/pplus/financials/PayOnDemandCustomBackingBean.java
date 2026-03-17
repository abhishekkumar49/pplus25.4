package com.csc.fsg.life.webapp.pplus.financials;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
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
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.PayOnDemandService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.PayOnDemand;
import com.csc.fsg.life.pplus.producer.bo.PayOnDemandPodArea;
import com.csc.fsg.life.pplus.producer.bo.PayOnDemandRecord;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENH1243, PPLUS-1444, PPLUS-1496, PPLUS-1507, PPLUS-1522, T0202, ENH1267, ENH1275, PPLUS-3880, ENH1148, T0241 */

public class PayOnDemandCustomBackingBean extends PayOnDemandBackingBean {

	private FacesErrorUtil errorUtil = null;
	
	public PayOnDemandCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.financials.PayOnDemandCustom");
	}
		
	public void init() throws BusinessException {
		if (isInitialized())
			return;
		super.init();
		Producer producer = ((PPlusUserContext) getUserContext()).getCurrentProducer();
		getPayOnDemandRecords(producer.getCompanyCode(), producer.getMstrAgentId());
	}
	
	private void getPayOnDemandRecords(String companyCode,String masterAgentId) throws BusinessObjectException {
		ServiceParam param = buildServiceParam();
		try {
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setMasterAgentId(masterAgentId);
			payOnDemand = (PayOnDemand) ((PayOnDemandService) getService("payOnDemandService")).inquire(param, inquiryRequest);
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		} catch (BusinessException e) {
			String errorCode = ((BusinessMessage) (e.getMessages().get(0))).getCode();
			if (errorCode == null || !"C892".equalsIgnoreCase(errorCode)) {
				FacesUtils.addErrorMessages(e);
			}
		} finally {
			initializeCopyObjects();
		}
	}
	
	/**
	 * Method to load default values for the page
	 * @throws BusinessObjectException
	 */
	private void initializeCopyObjects() throws BusinessObjectException {
		if (payOnDemand == null) {
			payOnDemand = (PayOnDemand) getBean("payOnDemand");
			payOnDemand.init(getUserContext());
		}
	}

	/**
	 * Value Change Event for the Row clicked by user.
	 * 
	 * @return
	 */
	public void payOnDemandPodAreaSelectedRowChanged(
			ValueChangeEvent event) throws ServiceManagerException,
			BusinessException {

		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getPayOnDemandPodAreaSelectedObject() != null) {
			setDetailFields(getPayOnDemandPodAreaSelectedObject());
		}
		if (event.getNewValue() == "") {
			setPayOnDemandPodAreaSelectedRows(String.valueOf(event.getOldValue()));
		}

		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "PAYONDEMAND");
		FacesContext.getCurrentInstance().renderResponse();	
	}
	
	private void setDetailFields(PayOnDemandPodArea podArea) throws BusinessObjectException {
		if (payOnDemandRecord == null) {
			payOnDemandRecord = (PayOnDemandRecord) getBean("payOnDemandRecord");
			payOnDemandRecord.init(getUserContext());
		}
		payOnDemandRecord.setCompanyCode(podArea.getCompanyCode());
		payOnDemandRecord.setAgentId(podArea.getAgentId());
		payOnDemandRecord.setCurrentGrossComp(podArea.getCurrentGrossComp());
		payOnDemandRecord.setOutstandingPodAmt(podArea.getOutstandingPodAmt());
		payOnDemandRecord.setAssignmentsAmt(podArea.getAssignmentsAmt());
		payOnDemandRecord.setPendGrossComp(podArea.getPendGrossComp());
		payOnDemandRecord.setPodPctAllowed(podArea.getPodPctAllowed());
		payOnDemandRecord.setMaximumPodAmt(podArea.getMaximumPodAmt());
		payOnDemandRecord.setMinimumPodAmt(podArea.getMinimumPodAmt());
		payOnDemandRecord.setTimeStamp(podArea.getTimeStamp());
		payOnDemandRecord.setDebtAdjAmt(podArea.getDebtAdjAmt());
		
		deductions = podArea.getMiscDeductionAmt() + podArea.getAdvanceInterestCharges();
		deferredCompensation = podArea.getDeferredComp() - podArea.getDeferredInterestCharges();
		deficitAcctTerms = podArea.getDeficitAcctPayoff() + podArea.getSecondaryInterestCharges();
		podPctAllowed = podArea.getPodPctAllowed();
		calculateNetPodAmount();
		validateOnRecordSelection(podArea);
	}
	
	private void validateOnRecordSelection(PayOnDemandPodArea podArea) {
		
		if (podArea.getPodOccurrences() >= podArea.getNumRequestAllowed()) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("max_pod_requests"));
		}
		
		if (podArea.getPendGrossComp() <= 0) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_funds_for_pod"));
		}
		
		if (podArea.getPaymentMethod() != null && !podArea.getPaymentMethod().trim().equalsIgnoreCase("E")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("payment_method_must_be_eft"));
		}
		
		if (podArea.getMprPodEligibility().equalsIgnoreCase("N") || podArea.getPodExclusion().equalsIgnoreCase("Y") || podArea.getEftStatus() == null || !podArea.getEftStatus().equalsIgnoreCase("A")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("producer_not_eligible"));
		}
		
		if (FacesUtils.hasErrorMessages())
			setDisableAll("Y");
		else
			setDisableAll("N");
		
	}
	
	public String recalculate() throws BusinessObjectException {
		if (validateOnRecalculate()) {
			calculateNetPodAmount();
		}
		return "PAYONDEMAND";
	}
	
	private void calculateNetPodAmount() throws BusinessObjectException {
		double newNetPodAvail = (payOnDemandRecord.getPendGrossComp() * payOnDemandRecord.getPodPctAllowed())/100;
		if (newNetPodAvail < payOnDemandRecord.getMinimumPodAmt()) {
			payOnDemandRecord.setNetPodAvail(new Double(0.0));
		} else if (newNetPodAvail >= payOnDemandRecord.getMaximumPodAmt()) {
			payOnDemandRecord.setNetPodAvail(payOnDemandRecord.getMaximumPodAmt());
		} else {
			payOnDemandRecord.setNetPodAvail(newNetPodAvail);
		}
	}
	
	private boolean validateOnRecalculate() {
		if (payOnDemandRecord.getPodPctAllowed() == 0) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("percentage_allowed_must_be_greater_than_zero"));
		}
		if (payOnDemandRecord.getMinimumPodAmt() != null && payOnDemandRecord.getMaximumPodAmt() != null 
				&& (payOnDemandRecord.getMinimumPodAmt() >= payOnDemandRecord.getMaximumPodAmt())) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("max_amt_must_be_greater_than_min_amt"));
		}
		if (FacesUtils.hasErrorMessages())
			return false;
		
		return true;
	}
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * Invoke the business service to perform the add or update transaction.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processSubmit() {
		
		try {
			((PayOnDemandService) getService("payOnDemandService")).add(buildServiceParam(), payOnDemandRecord);
			// transaction processed successfully
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("PayOnDemandBackingBean");
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		
		return "PAYONDEMAND";
	}
	
	/**
	 * Reset the page to its initial state
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("PayOnDemandBackingBean");
		return "PAYONDEMAND";
	}
	
	@Override
	public String generateExcelFileToExportPayOnDemandPodAreaData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("PayOnDemand");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
	        OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Pay On Demand Data.xlsx");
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
		columnNames.add("Company Code");
		columnNames.add("Producer ID");
		columnNames.add("Next Pay Date");
		columnNames.add("Gross Comp Available for POD");
		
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
		
		List<PayOnDemandPodArea> podList = payOnDemand.getPayOnDemandPodArea();
		Row row = null;
		Cell cell = null;
		for(int i=0;i<podList.size();i++)
	    {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PayOnDemandPodArea)podList.get(i)).getCompanyCode());
	    	
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PayOnDemandPodArea)podList.get(i)).getAgentId());
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(podList.get(i).getNextPayDate()));
	    	
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PayOnDemandPodArea)podList.get(i)).getPendGrossComp());
	    }
	}
}
