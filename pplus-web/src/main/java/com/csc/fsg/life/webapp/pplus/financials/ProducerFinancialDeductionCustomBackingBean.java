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
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.ProducerFinancialDeductionService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalMiscellaneousDeductions;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: T0202, ENH1267, T0241, ENH1361 */

public class ProducerFinancialDeductionCustomBackingBean extends
		ProducerFinancialDeductionBackingBean{

	private String cpyCode;
	private String agentId;
	private String result;
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public ProducerFinancialDeductionCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.financials.ProducerFinancialDeductionCustom");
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
	
	/**
	 * Method used to fetch producer related data.
	 * 
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 *
	 * @throws BusinessObjectException - If there is an exception while fetching record.
	 */
	public String fetchProducer() throws BusinessObjectException {
		// delegate to business service for fetch processing
		try {
			if (((PPlusUserContext) getUserContext()).hasCurrentAgentPersonal(agentId))
				agentPersonal = ((PPlusUserContext) getUserContext()).getCurrentAgentPersonal();
			else
				agentPersonal = getAgentPersonalInfo(cpyCode, agentId);
			
			setOperation("INQUIRY");
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		} finally {
			if (agentPersonal==null) {
				agentPersonal = (AgentPersonal)getBean("agentPersonal");
				agentPersonal.init(getUserContext());
			}
			agentPersonalMiscellaneousDeductions = agentPersonal.createAgentPersonalMiscellaneousDeductions();
		}
		return "success";
	}

	/**
	 * Value Change Event for the Row clicked by user.	
	 */
	public void agentPersonalMiscellaneousDeductionsSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if(getAgentPersonalMiscellaneousDeductionsSelectedObject()!=null){
			agentPersonalMiscellaneousDeductions.setBeginDeductionDate(getAgentPersonalMiscellaneousDeductionsSelectedObject().getBeginDeductionDate());
			agentPersonalMiscellaneousDeductions.setEndDeductionDate(getAgentPersonalMiscellaneousDeductionsSelectedObject().getEndDeductionDate());
			agentPersonalMiscellaneousDeductions.setNextDeductionDate(getAgentPersonalMiscellaneousDeductionsSelectedObject().getNextDeductionDate());
			agentPersonalMiscellaneousDeductions.setDeductionMethod(getAgentPersonalMiscellaneousDeductionsSelectedObject().getDeductionMethod());		
			agentPersonalMiscellaneousDeductions.setDeductionAmount(getAgentPersonalMiscellaneousDeductionsSelectedObject().getDeductionAmount());
			agentPersonalMiscellaneousDeductions.setDeductionDescription(getAgentPersonalMiscellaneousDeductionsSelectedObject().getDeductionDescription());
			agentPersonalMiscellaneousDeductions.setDeductionType(getAgentPersonalMiscellaneousDeductionsSelectedObject().getDeductionType());
			agentPersonalMiscellaneousDeductions.setFrequencyCode(getAgentPersonalMiscellaneousDeductionsSelectedObject().getFrequencyCode());
			
		}
		
		setOperation("UPDATE");
		if(event.getNewValue()==""){
			setAgentPersonalMiscellaneousDeductionsSelectedRows(String.valueOf(event.getOldValue()));
		}
		
		FacesContext
				.getCurrentInstance()
				.getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "DEDUCTIONS");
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
		
			if(!getAgentPersonalMiscellaneousDeductionsSelectedRows().equalsIgnoreCase(""))
				agentPersonal.getAgentPersonalMiscellaneousDeductions().remove(getAgentPersonalMiscellaneousDeductionsSelectedObject());
			
			if(getOperation().equalsIgnoreCase("ADD") || getOperation().equalsIgnoreCase("UPDATE")){
				agentPersonal.getAgentPersonalMiscellaneousDeductions().add(agentPersonalMiscellaneousDeductions);	
			}
			getProducerFinancialDeductionService().update(param, agentPersonal);
			setOperation("INQUIRY");
			setFieldChangeInd(false);
			FacesUtils.resetManagedBean("ProducerFinancialDeductionBackingBean");
			// transaction processed successfully
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			// Clear the old agent personal information from the context, so that the
			// new agent information could be fetched from the database when required.
			((PPlusUserContext) getUserContext()).setCurrentAgentPersonal(null);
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
	
	private String validate() {

		if (getOperation().equalsIgnoreCase("ADD") 
	    &&  agentPersonal.getAgentPersonalMiscellaneousDeductions().size() >= 10) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("max_misc_deduction"));
			setOperation("MaxDeductions");
			return "failure";
		}

		if (agentPersonalMiscellaneousDeductions.getDeductionType().trim().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage("agentPersonalMiscellaneousDeductionsDeductionType",errorUtil.getMessage("invalid_deduction_type"));
			return "failure";
		} else if (getOperation().equalsIgnoreCase("ADD")) {
			for (int i = 0; i < agentPersonal.getAgentPersonalMiscellaneousDeductions().size(); i++) {
				AgentPersonalMiscellaneousDeductions agtPersonalDed = (AgentPersonalMiscellaneousDeductions)agentPersonal.getAgentPersonalMiscellaneousDeductions().get(i);
				if (agtPersonalDed.getDeductionType().equalsIgnoreCase(agentPersonalMiscellaneousDeductions.getDeductionType())) {
					FacesUtils.addErrorMessage("agentPersonalMiscellaneousDeductionsDeductionType",errorUtil.getMessage("deduction_exists"));
					return "failure";
				}
			}
		}

		if (agentPersonalMiscellaneousDeductions.getFrequencyCode().trim().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage("agentPersonalMiscellaneousDeductionsFrequencyCode",errorUtil.getMessage("invalid_freq"));
			return "failure";
		}
		
		if(agentPersonalMiscellaneousDeductions.getDeductionAmount().equals(Double.valueOf("0")) || agentPersonalMiscellaneousDeductions.getDeductionAmount().isNaN()){
			FacesUtils.addErrorMessage("agentPersonalMiscellaneousDeductionsDeductionAmount",errorUtil.getMessage("invalid_deduction_amt"));
			return "failure";
		}
		
		if(agentPersonalMiscellaneousDeductions.getBeginDeductionDate()==null || agentPersonalMiscellaneousDeductions.getBeginDeductionDate().toString().trim().equalsIgnoreCase("")){
			FacesUtils.addErrorMessage("agentPersonalMiscellaneousDeductionsBeginDeductionDate",errorUtil.getMessage("invalid_beg_dte"));
			return "failure";
		} else if(agentPersonalMiscellaneousDeductions.getEndDeductionDate()==null || agentPersonalMiscellaneousDeductions.getEndDeductionDate().toString().trim().equalsIgnoreCase("")){
			FacesUtils.addErrorMessage("agentPersonalMiscellaneousDeductionsEndDeductionDate",errorUtil.getMessage("invalid_end_dte"));
			return "failure";
		} else if(agentPersonalMiscellaneousDeductions.getEndDeductionDate().before(agentPersonalMiscellaneousDeductions.getBeginDeductionDate())){
			FacesUtils.addErrorMessage("agentPersonalMiscellaneousDeductionsEndDeductionDate",errorUtil.getMessage("end_dte_lt_beg_dte"));
			return "failure";
        }
		
		return "success";
	}
	
	public String processAdd() throws BusinessObjectException{
		agentPersonalMiscellaneousDeductions = agentPersonal.createAgentPersonalMiscellaneousDeductions();
		setOperation("ADD");
		setAgentPersonalMiscellaneousDeductionsSelectedRows("");
		agentPersonalMiscellaneousDeductions.setDeductionMethod("A");
		return "DEDUCTIONS";
	}
	
	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("ProducerFinancialDeductionBackingBean");
		return "DEDUCTIONS";
	}
	
	private ProducerFinancialDeductionService getProducerFinancialDeductionService() {
		return (ProducerFinancialDeductionService)getService("producerFinancialDeductionService");
	}
	
    @Override
    public String generateExcelFileToExportAgentPersonalMiscellaneousDeductionsData() {
          Workbook workbook = new XSSFWorkbook();
          Sheet sheet = workbook.createSheet("Deduction Data");
          addColumnsInExcelSheet(sheet, 0);
          addRowsInExcelSheet(sheet, 1);
          try {
            OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Deduction Data.xlsx");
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
          columnNames.add("Deduction Type");
          columnNames.add("Frequency");
          columnNames.add("Amount");
          columnNames.add("Begin Date");
          columnNames.add("End Date");
          columnNames.add("Next Deduction Date");
          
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
          
          List<AgentPersonalMiscellaneousDeductions> deductionList = agentPersonal.getAgentPersonalMiscellaneousDeductions();
          Row row = null;
          Cell cell = null;
          for(int i=0;i<deductionList.size();i++) {
                int colNum = 0;
                row = sheet.createRow(rowNum++);
                cell = row.createCell(colNum++);
                cell.setCellType(CellType.STRING);
                cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "DeductionType", deductionList.get(i).getDeductionType()).toUpperCase());
          
                cell = row.createCell(colNum++);
                cell.setCellType(CellType.STRING);
                cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "FrequencyCode", deductionList.get(i).getFrequencyCode()).toUpperCase());
                
                cell = row.createCell(colNum++);
                cell.setCellType(CellType.STRING);
                cell.setCellValue(String.format("%.2f", deductionList.get(i).getDeductionAmount()));
          
                cell = row.createCell(colNum++);
                cell.setCellType(CellType.STRING);
                cell.setCellValue(DateHelper.toFormattedString(deductionList.get(i).getBeginDeductionDate()));
                
                cell = row.createCell(colNum++);
                cell.setCellType(CellType.STRING);
               cell.setCellValue(DateHelper.toFormattedString(deductionList.get(i).getEndDeductionDate()));
                
                cell = row.createCell(colNum++);
                cell.setCellType(CellType.STRING);
                cell.setCellValue(DateHelper.toFormattedString(deductionList.get(i).getNextDeductionDate()));
        }
    }
}
