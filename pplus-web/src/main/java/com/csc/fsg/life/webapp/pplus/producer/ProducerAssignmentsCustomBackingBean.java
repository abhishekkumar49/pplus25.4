package com.csc.fsg.life.webapp.pplus.producer;

import java.io.IOException;
import java.io.OutputStream;
import java.text.ParseException;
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
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Payee;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.PayeeMain;
import com.csc.fsg.life.pplus.producer.bo.PayeeMainPayeeArea;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: PPREL14-923, PP1402-53, PP1402-66, PP1402-77, T0202, ENH1267, ENH1328, T0241, ENH1372 */

public class ProducerAssignmentsCustomBackingBean extends
		ProducerAssignmentsBackingBean {

	// Inquiry 
	InquiryRequest inquiryRequest;
	
	private String cpyCode;
	private String agentId;

	private String result;
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public ProducerAssignmentsCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerAssignmentsCustom");
	}
	
	public void init()
	throws BusinessException
	{
		// Call framework first.
		super.init();
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Producer p = context.getCurrentProducer();
		cpyCode = p.getCompanyCode();
		agentId = p.getProducerId();
		if(operation==null)
			setOperation("INQUIRY");
		
		if(getOperation().equalsIgnoreCase("INQUIRY"))
			fetchPayees();
	}
	
	public String fetchPayees() throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try
		{
			ServiceParam param = buildServiceParam();

			payeeMain = (PayeeMain)getBean("payeeMain"); 
			payeeMain.init(getUserContext());

			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());

			inquiryRequest.setCompanyCode(cpyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10));

			payeeMain = (PayeeMain)getProducerAssignmentsService().inquire(param, inquiryRequest);

			for(int i=0;i<payeeMain.getPayeeMainPayeeArea().size();i++){
				if(((PayeeMainPayeeArea)payeeMain.getPayeeMainPayeeArea().get(i)).getPayCode().equalsIgnoreCase("I"))
					((PayeeMainPayeeArea)payeeMain.getPayeeMainPayeeArea().get(i)).setCorpName(((PayeeMainPayeeArea)payeeMain.getPayeeMainPayeeArea().get(i)).getFirstName()+" "+((PayeeMainPayeeArea)payeeMain.getPayeeMainPayeeArea().get(i)).getLastName());
				else
					((PayeeMainPayeeArea)payeeMain.getPayeeMainPayeeArea().get(i)).setCorpName(((PayeeMainPayeeArea)payeeMain.getPayeeMainPayeeArea().get(i)).getCorpName());
			}
		}
		catch (BusinessException e)
		{
	 		String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
			if(errorCode == null || !errorCode.equalsIgnoreCase("C230"))
				FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch (Exception e)
		{
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}finally{
			if(payeeMain==null){
				payeeMain = (PayeeMain)getBean("payeeMain");
				payeeMain.init(getUserContext());
			}
			if(payee==null){
				payee = (Payee)getBean("payee");
				payee.init(getUserContext());
			}
		}

		return "success";
	}
	
	public String fetchPayee(PayeeMainPayeeArea payeeMainPayeeArea) throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try
		{
			ServiceParam param = buildServiceParam();

			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setCompanyCode(cpyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
			inquiryRequest.setPayeeSufix(null);
			inquiryRequest.setPayeeTaxId(payeeMainPayeeArea.getTaxNumber());
			
			payee = (Payee)getProducerAssignmentsService().inquire(param, inquiryRequest);
			
			if(payee.getSsnVerifyInd().equalsIgnoreCase("Y")){
				setSsnVerifyInd(true);	
			}else{
				setSsnVerifyInd(false);
			}
			if(payee.getTaxableInd().equalsIgnoreCase("Y")){
				setTaxableInd(true);
			}else{
				setTaxableInd(false);
			}
			if(payee.getAssgHoldIndicator().equalsIgnoreCase("Y")){
				setAssgHoldIndicator(true);
			}else{
				setAssgHoldIndicator(false);
			}
			if (payee.getRevocableAssignInd().equalsIgnoreCase("Y")) {
				setRevocableAssignInd(true);
			} else {
				setRevocableAssignInd(false);
			}
			
			setOperation("UPDATE");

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

	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void payeeMainPayeeAreaSelectedRowChanged(
			ValueChangeEvent event) throws ServiceManagerException,
			BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (getPayeeMainPayeeAreaSelectedObject() != null)
			fetchPayee(getPayeeMainPayeeAreaSelectedObject());

//		if (event.getNewValue() == "") {
//			setPayeeMainPayeeAreaSelectedRows(String.valueOf(event
//					.getOldValue()));
//		}
		else
		{
			setOperation("INQUIRY");
			// Clear the details field
		    payee = (Payee)getBean("payee");
		    
		    payee.init(getUserContext());
		    setPayeeMainPayeeAreaSelectedRows("");
		}   
			
		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null,
						"ASSIGNMENTS");

		FacesContext.getCurrentInstance().renderResponse();
	}

	public String processSubmit() throws BusinessObjectException{
		
		result = validate();
		if(result.equalsIgnoreCase("failure"))
			return "failure";

		payee.setLastChangeDate(new Date(System.currentTimeMillis()));
		payee.setLastChangeOperator(getUserContext().getUserId());

		try{
		if(payee.getPayeeStatus().trim().equalsIgnoreCase("I")||payee.getPayeeStatus().trim().equalsIgnoreCase("T"))
				payee.setAssgNextPaymentDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
	}
	catch(ParseException e) {
 		FacesUtils.addErrorMessages(new BusinessObjectException(e.getMessage()));
        saveMessages();
 		return "failure";
	}
		
		if(getSsnVerifyInd()){
			payee.setSsnVerifyInd("Y");	
		}else{
			payee.setSsnVerifyInd("N");
		}
		if(getTaxableInd()){
			payee.setTaxableInd("Y");
		}else{
			payee.setTaxableInd("N");
		}
		if(getAssgHoldIndicator()){
			payee.setAssgHoldIndicator("Y");
		}else{
			payee.setAssgHoldIndicator("N");
		}
		if (getRevocableAssignInd()) {
			payee.setRevocableAssignInd("Y");
		} else {
			payee.setRevocableAssignInd("N");
		}
		
		if(getPayeeMainPayeeAreaSelectedRows().equalsIgnoreCase("")){
			payee.setAgentId(agentId);
			payee.setCompanyCode(cpyCode);
			result = add();
		}
		else
			result = update();
		
		if(result.equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("ProducerAssignmentsBackingBean");
		return result;
	}

	private String validate() {
		
        if(payee.getAssgPriorityNumber().compareTo(Long.valueOf("0"))==0)
        	FacesUtils.addErrorMessage("payeeAssgPriorityNumber",errorUtil.getMessage("no_priority"));
        else if ((Double.valueOf(String.valueOf(payee.getAssgPriorityNumber()))).isNaN())
        	FacesUtils.addErrorMessage("payeeAssgPriorityNumber",errorUtil.getMessage("invalid_priority_num"));
        
        //assignee payment frequency validation - the first entry 
		if(payee.getAssgPaymentFrequency().trim().equalsIgnoreCase(""))
        	FacesUtils.addErrorMessage("payeeAssgPaymentFrequency",errorUtil.getMessage("no_freq_cde"));
		
		// Validation for Agent Profile field
		if(payee.getPayeeStatus().trim().equalsIgnoreCase(""))
        	FacesUtils.addErrorMessage("payeePayeeStatus",errorUtil.getMessage("no_status"));

        	//assigneeNextPaymentDate validation - Next Payment Date
		/*else if(payee.getPayeeStatus().trim().equalsIgnoreCase("A")){
			if(payee.getAssgNextPaymentDate()==null)
	        	FacesUtils.addErrorMessage("payeeAssgNextPaymentDate",errorUtil.getMessage("invalid_nxt_pay_dte"));
    	}*/
		
		if(payee.getPayCode().trim().equalsIgnoreCase(""))
        	FacesUtils.addErrorMessage("payeePayCode",errorUtil.getMessage("no_code"));			
			
			//assigneeMinimumPaymentAmount - Minimum Payment Amount validation
    	if (payee.getAssgMinAmountOverride().compareTo(Double.valueOf("0"))<0 || payee.getAssgMinAmountOverride().isNaN())
        	FacesUtils.addErrorMessage("payeeAssgMinAmountOverride",errorUtil.getMessage("invalid_min_pay_amt"));
    	 	
		//validation for the Individual assignee
	    if ( payee.getPayCode().equalsIgnoreCase("I")){
	    	if(payee.getFirstName().trim().equalsIgnoreCase("")){
	    		FacesUtils.addErrorMessage("payeeFirstName",errorUtil.getMessage("no_first_name"));
	    	}
	    	
	    	if(payee.getLastName().trim().equalsIgnoreCase("")){
	    		FacesUtils.addErrorMessage("payeeLastName",errorUtil.getMessage("no_last_name"));
	    	}
	    	
	    	if(payee.getCorpName().trim().length() > 0){
	    		FacesUtils.addErrorMessage("payeeCorpName",errorUtil.getMessage("corp_name_err"));
	    	}
	    	
	    }else if ( payee.getPayCode().equalsIgnoreCase("C") || payee.getPayCode().equalsIgnoreCase("N") ){	//validation for the Corporate assignee
	    	if(payee.getCorpName().trim().equalsIgnoreCase(""))
	    		FacesUtils.addErrorMessage("payeeCorpName",errorUtil.getMessage("no_corp_name"));
	    	
	    	if(payee.getFirstName().trim().length() > 0){
	    		FacesUtils.addErrorMessage("payeeFirstName",errorUtil.getMessage("first_name_err"));
	    	}
	    	
	    	if(payee.getLastName().trim().length() > 0){
	    		FacesUtils.addErrorMessage("payeeLastName",errorUtil.getMessage("last_name_err"));
	    	}
	    	
	    }

	    // Validation for SSN
	    if ( payee.getTaxNumber().length() != 9 )
	    	FacesUtils.addErrorMessage("payeeTaxNumber",errorUtil.getMessage("invalid_ssn"));
	    else if ( !payee.getTaxNumber().matches("[0-9]+") )
	    	FacesUtils.addErrorMessage("payeeTaxNumber",errorUtil.getMessage("non_numeric_ssn"));
	
	  	//Validation for Effective Date
	    if(payee.getEffectiveDate()==null || payee.getEffectiveDate().toString().trim().equalsIgnoreCase(""))
	    	FacesUtils.addErrorMessage("payeeEffectiveDate",errorUtil.getMessage("invalid_eff_dte"));

	  	if(FacesUtils.hasErrorMessages())
	    	return "failure";
	
	    // Validation for Address
	    if ( payee.getAddressLine1()==null || payee.getAddressLine1().trim().equalsIgnoreCase("no_add_line1") )
	    	FacesUtils.addErrorMessage("payeeAddressLine1",errorUtil.getMessage(""));
	
	    //validation for the city field
	    if ( payee.getCityCode()==null || payee.getCityCode().trim().equalsIgnoreCase("") )
	    	FacesUtils.addErrorMessage("payeeCityCode",errorUtil.getMessage("no_city"));
	
	    //validation for the State field
		if (payee.getCountryCode().trim().equalsIgnoreCase("US")
				&& (payee.getStateCode() == null || payee.getStateCode().trim().equalsIgnoreCase("")))
			FacesUtils.addErrorMessage("payeeStateCode", errorUtil.getMessage("no_state"));
	
	    //validation for the Zip field
		if ((payee.getCountryCode().trim().equalsIgnoreCase("US"))
				&& (payee.getZipPrefix().length() < 5 || !payee.getZipPrefix().matches("[0-9]+"))) {
			FacesUtils.addErrorMessage("payeeZipPrefix", errorUtil.getMessage("invalid_zip_cde"));
		} else if ((payee.getCountryCode().trim().equalsIgnoreCase("US"))
				&& (payee.getZipPrefix() == null || payee.getZipPrefix().trim().equalsIgnoreCase(""))) {
			FacesUtils.addErrorMessage("payeeZipPrefix", errorUtil.getMessage("invalid_zip_cde"));
		}
		 
		//Validation for assignment Amount/Percent Radio Buttons
	    if(payee.getPayeeDefinitionCode()==null || payee.getPayeeDefinitionCode().trim().equalsIgnoreCase("") )
	    	FacesUtils.addErrorMessage("payeePayeeDefinitionCode",errorUtil.getMessage("amt_per_unselected"));
	    else {
	    	if (payee.getPayeeDefinitionCode().trim().equalsIgnoreCase("A")){
	    		if(payee.getPayeeAmount()==null || payee.getPayeeAmount().compareTo(Double.valueOf("0"))==0)
	    			FacesUtils.addErrorMessage("payeePayeeAmount",errorUtil.getMessage("no_amt"));
	    	}else if (payee.getPayeeDefinitionCode().trim().equalsIgnoreCase("P")){
	    		if(payee.getPayeePercent()==null || payee.getPayeePercent().compareTo(Double.valueOf("0"))==0)
	    			FacesUtils.addErrorMessage("payeePayeePercent",errorUtil.getMessage("no_percent"));
	    	}
	    }
	    
	    //validation for limit amount
		if (getRevocableAssignInd()) {
			if (payee.getAssignmentLimit() == null || payee.getAssignmentLimit().compareTo(Double.valueOf("0")) <= 0 
					|| payee.getAssignmentLimit().isNaN()) {
				FacesUtils.addErrorMessage("payeeAssignmentLimit", errorUtil.getMessage("no_limit_amt"));
			}
		}
	    	
		if( (payee.getFirstYrRenewCode().trim().equalsIgnoreCase("")))
			FacesUtils.addErrorMessage("payeeFirstYrRenewCode",errorUtil.getMessage("earns_type_unselected"));
	
	    if(payee.getPayeePaymentMethod().trim().equalsIgnoreCase(""))
	    	FacesUtils.addErrorMessage("payeePayeePaymentMethod",errorUtil.getMessage("no_pay_meth"));
		else if(payee.getPayeePaymentMethod().trim().equalsIgnoreCase("E"))
	    {
			if (payee.getEftInd() == null || payee.getEftInd().trim().equals(""))
	           	FacesUtils.addErrorMessage("payeePayeeEftInd",errorUtil.getMessage("no_eftInd"));
			
	    	//validation for the account no. field
	        if ( payee.getPayeeAccountNumber().trim().equalsIgnoreCase("") )
	        	FacesUtils.addErrorMessage("payeePayeeAccountNumber",errorUtil.getMessage("no_pol_num"));
	
	        //validation for the routing no field
	        if ( payee.getPayeeTransitRouting()==null || payee.getPayeeTransitRouting().trim().equalsIgnoreCase("") )
	           	FacesUtils.addErrorMessage("payeePayeeTransitRouting",errorUtil.getMessage("no_routing_num"));
	         else if ( payee.getPayeeTransitRouting().length() != 9 )
	        	 FacesUtils.addErrorMessage("payeePayeeTransitRouting",errorUtil.getMessage("invalid_routing_numbers"));
	         else if ( !payee.getPayeeTransitRouting().matches("[0-9]+") )
	        	FacesUtils.addErrorMessage("payeePayeeTransitRouting",errorUtil.getMessage("invalid_routing_num"));
	    }

	  	if(FacesUtils.hasErrorMessages())
	    	return "failure";

	  	return "success";
	}

	public String processDelete() throws BusinessObjectException{
		fetchPayee(getPayeeMainPayeeAreaSelectedObject());
		result = delete();
		if (result.equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("ProducerAssignmentsBackingBean");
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
 			
			getProducerAssignmentsService().add(param, payee);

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
 			
			getProducerAssignmentsService().update(param, payee);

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
 			
			getProducerAssignmentsService().delete(param, payee);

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
	
	public String processAdd() throws BusinessObjectException {
		payee = (Payee)getBean("payee");
		payee.init(getUserContext());
		setOperation("ADD");
		setPayeeMainPayeeAreaSelectedRows("");
		return "ASSIGNMENTS";
	}

	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("ProducerAssignmentsBackingBean");
		return "ASSIGNMENTS";
	}
	
	@Override
	public String generateExcelFileToExportPayeeMainPayeeAreaData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Assignment Data");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
	        OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Assignment Data.xlsx");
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
		columnNames.add("Assignee Name");
		columnNames.add("Priority");
		columnNames.add("Payee Status");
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
	private void addRowsInExcelSheet(Sheet sheet, int rowNum) {

		List<PayeeMainPayeeArea> assignList = getPayeeMainPayeeAreaTableModel();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < assignList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PayeeMainPayeeArea) assignList.get(i)).getCorpName());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(((PayeeMainPayeeArea) assignList.get(i)).getAssgPriorityNumber());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "PayeeStatus", assignList.get(i).getPayeeStatus()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(assignList.get(i).getEffectiveDate()));
		}
	}
}
