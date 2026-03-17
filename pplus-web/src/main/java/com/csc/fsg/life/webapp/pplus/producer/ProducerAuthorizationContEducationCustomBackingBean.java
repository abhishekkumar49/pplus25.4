package com.csc.fsg.life.webapp.pplus.producer;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;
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
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.ContedModel;
import com.csc.fsg.life.pplus.arch.bo.ContedModelImpl;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.ProducerEducation;
import com.csc.fsg.life.pplus.arch.service.ProducerAuthorizationContEducationService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.copyobject.ProducerContEducationSegmentCopyObject;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: PPREL14-927, ENH1248, T0202, T0199, ENH1267, PPLUS-2483, PPLUS-2499, PPLUSDEV-8004, T0241 */

public class ProducerAuthorizationContEducationCustomBackingBean extends
ProducerAuthorizationContEducationBackingBean {
	
	private String mstrCpyCode;
	private String mstrAgentId;
	private FacesErrorUtil errorUtil = null;
	private String result;
	private Timestamp timestamp;
	
	/**
	 * Default constructor.
	 */
	public ProducerAuthorizationContEducationCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerAuthorizationContEducationCustom");
	}

	public void init()
	throws BusinessException
	{
		// Call framework first.
		if (isInitialized())
			return;
		if(getOperation() == null ||getOperation().equalsIgnoreCase(""))
			setOperation("INQUIRY");
		if(!isInitialized())
			super.init();
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Producer producer = context.getCurrentProducer();
		mstrCpyCode = producer.getCompanyCode();
		AprModel requestData = (AprModel)getBean("aprModel");
		requestData.setCompanyCode(mstrCpyCode);
		requestData.setAgentId(producer.getProducerId());
		AprModel aprModel = (AprModel) ((ProducerAuthorizationContEducationService) getService("producerAuthorizationContEducationService"))
				.inquireAPRByCompanyCodeAgentId(requestData, getUserContext());
		
		mstrCpyCode = aprModel.getMstrCompanyCode();
		mstrAgentId = DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim(), 10).toUpperCase();
		producerContEducationSegment=new ProducerContEducationSegmentCopyObject();
		producerContEducationSegment.setMstrCompanyCode(mstrCpyCode);
		producerContEducationSegment.setMstrAgentId(mstrAgentId);
		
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
			List<String> str = new ArrayList<String>();
			ContedModelImpl requestData = new ContedModelImpl();
			requestData.setMstrCompanyCode(mstrCpyCode);
			requestData.setMstrAgentId(mstrAgentId);
			List<ContedModel> indexList=((ProducerAuthorizationContEducationService) getService("producerAuthorizationContEducationService")).getContedIndex(requestData,(PPlusUserContext)getUserContext());
			if(indexList!=null){
				for (int i=0;i<indexList.size();i++){
					ProducerEducation producerEducationObj= (ProducerEducation)getBean("producerEducation");
					producerEducationObj.setState(indexList.get(i).getStateCode());
					producerEducationObj.setProductTraining(indexList.get(i).getProductTraining());
					producerEducationObj.setHours(indexList.get(i).getCourseHours().toString());
					producerEducationObj.setEffDate(indexList.get(i).getCeuEffectiveDt());
					producerEducationObj.setTermDate(indexList.get(i).getCeuExpirationDt());
					producerEducationObj.setCourCompDate(indexList.get(i).getCourCompDate());
					producerEducationObj.setRegistrationStatus(indexList.get(i).getRegistrationStatus());
					producerEducationObj.setRegSubmitDate(indexList.get(i).getRegSubmitDate());
					
					producerEducation.add(producerEducationObj);
				}
			}
			
			if(FacesUtils.getSessionAttribute("selectedTreeChild")!=null)
			{
				String row = FacesUtils.getSessionAttribute("selectedTreeChild").toString();
				
				if(row.length()>1)
				{
					while(row.indexOf("-")!=-1)
					{
						int i = row.indexOf("-");
						str.add(row.substring(0, i));
						row = row.substring(i+1);
					}
				}
				str.add(row);
				
				for(int i=0; i<producerEducation.size();i++)
				{
					ProducerEducation model = (ProducerEducation)producerEducation.get(i);
					
					if(model.getTermDate()==null)
					{
						
						try {
							model.setTermDate(DateHelper.parseDate9s("99999999",null));
						} catch (ParseException e) {
							e.printStackTrace();
						}
					}
						
					
					if(model.getHours().equalsIgnoreCase(str.get(3).toString()) &&
					   model.getState().equalsIgnoreCase(str.get(0).toString())&&
					   DateHelper.toFormattedString(model.getEffDate()).equals(str.get(4).toString())&&
					   model.getProductTraining().equalsIgnoreCase(str.get(2).toString())&&
					   DateHelper.toFormattedString(model.getTermDate()).equals(str.get(5).toString()))
					{
						setProducerEducationSelectedRows("ProducerEducation_"+i);
						producerContEducationSegment.setStateCode(model.getState());
						producerContEducationSegment.setProductTraining(model.getProductTraining());
						producerContEducationSegment.setCourseHours(Long.parseLong(model.getHours()));
						producerContEducationSegment.setCeuEffectiveDate(model.getEffDate());
						producerContEducationSegment.setCeuExpirationDate(model.getTermDate());
						producerContEducationSegment.setRegistrationSubmitDate(model.getRegSubmitDate());
						producerContEducationSegment.setRegistrationStatus(model.getRegistrationStatus());
						producerContEducationSegment.setCourseCompletionDate(model.getCourCompDate());
					}
				}
				setOperation("UPDATE");
				FacesUtils.setSessionAttribute("selectedTreeChild", null);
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
	 * @param producerEducation
	 * @return
	 * @throws BusinessObjectException
	 */
	public String fetchDetails(ProducerEducation producerEducation) throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try {	
			//Inquiring Details from CONTED Table
			ContedModelImpl requestData = new ContedModelImpl();
			requestData.setMstrCompanyCode(mstrCpyCode);
			requestData.setMstrAgentId(mstrAgentId);
			requestData.setStateCode(producerEducation.getState());
			requestData.setProductTraining(producerEducation.getProductTraining());
			requestData.setCeuEffectiveDt(producerEducation.getEffDate());
		
			ContedModel contedModel=((ProducerAuthorizationContEducationService) getService("producerAuthorizationContEducationService")).getContedDetails(requestData, (PPlusUserContext)getUserContext());
			producerContEducationSegment.setStateCode(contedModel.getStateCode());
			producerContEducationSegment.setProductTraining(contedModel.getProductTraining());
			producerContEducationSegment.setCourseHours(contedModel.getCourseHours().longValue());
			producerContEducationSegment.setCeuEffectiveDate(contedModel.getCeuEffectiveDt());
			producerContEducationSegment.setLastChangeDate(contedModel.getLastChangeDte());
			producerContEducationSegment.setLastChangeOperator(contedModel.getLastChangeOper());
			producerContEducationSegment.setRegistrationSubmitDate(contedModel.getRegSubmitDate());
			producerContEducationSegment.setRegistrationStatus(contedModel.getRegistrationStatus());
			producerContEducationSegment.setCourseCompletionDate(contedModel.getCourCompDate());
			producerContEducationSegment.setCeuExpirationDate(contedModel.getCeuExpirationDt());
			/*if(contedModel.getCeuExpirationDt().equals(DateHelper.parseDate("12/31/9999", "mmddyyyy")))
				producerContEducationSegment.setCeuExpirationDate(null);
				else
					producerContEducationSegment.setCeuExpirationDate(contedModel.getCeuExpirationDt());*/
			timestamp = contedModel.getTimeStamp();
			producerContEducationSegment.setUserId(contedModel.getUserId());
			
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
	public void producerEducationSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		if (event.getNewValue() != null && !event.getNewValue().toString().equals("")) {
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}
			if (getProducerEducationSelectedObject() != null)
			{
				producerContEducationSegment.setOldCeuEffectiveDate(getProducerEducationSelectedObject().getEffDate());
				producerContEducationSegment.setOldMstrAgentId(mstrAgentId);
				producerContEducationSegment.setOldMstrCompanyCode(mstrCpyCode);
				producerContEducationSegment.setOldProductTraining(getProducerEducationSelectedObject().getProductTraining());
				producerContEducationSegment.setOldStateCode(getProducerEducationSelectedObject().getState());
				fetchDetails(getProducerEducationSelectedObject());
			}
				
			setOperation("UPDATE");
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "CETRAINING");

			FacesContext.getCurrentInstance().renderResponse();
		}
	}
	/**
	 * Validates the User's input
	 * @return
	 */
	private String validate()
	{	
		String validationResult="pass";
		if(producerContEducationSegment.getCeuEffectiveDate()== null)
		{
			FacesUtils.addErrorMessage("producerContEducationSegmentCeuEffectiveDate",errorUtil.getMessage("no_eff_dte"));
			validationResult = "fail" ;
		}
		if(getOperation().equalsIgnoreCase("ADD")){
			if(producerContEducationSegment.getStateCode().equalsIgnoreCase(""))
			{
				FacesUtils.addErrorMessage("producerContEducationSegmentStateCode",errorUtil.getMessage("no_state"));
				validationResult = "fail" ;
			}
			if(producerContEducationSegment.getProductTraining().equalsIgnoreCase(""))
			{
				FacesUtils.addErrorMessage("producerContEducationSegmentProductTraining",errorUtil.getMessage("no_prd_trng"));
				validationResult = "fail" ;
			}
			if(producerContEducationSegment.getCourseHours()<0 ||producerContEducationSegment.getCourseHours()>99)
			{
				FacesUtils.addErrorMessage("courseHours",errorUtil.getMessage("invalid_course_hours"));
				validationResult = "fail" ;
			}
			
		}
		if(producerContEducationSegment.getCeuEffectiveDate()!= null && producerContEducationSegment.getCeuExpirationDate()!= null)
		{
			if(producerContEducationSegment.getCeuExpirationDate().before(producerContEducationSegment.getCeuEffectiveDate()))
			{
				FacesUtils.addErrorMessage("producerContEducationSegmentCeuExpirationDate",errorUtil.getMessage("invalid_term_date"));
				validationResult = "fail" ;
			}
		}
		if(producerContEducationSegment.getCeuExpirationDate()== null)
		{
			try {
				producerContEducationSegment.setCeuExpirationDate(DateHelper.parseDate9s("99991231","yyyyMMdd"));
			} catch (BusinessObjectException e) {
				e.printStackTrace();
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		
		return validationResult ; 
	}
	
	/**
	 * Adds a CE/Training Record
	 * @return
	 */
	public void processAdd()
	{	
		try {
			if (!(confirm.equalsIgnoreCase("no"))) {
				producerContEducationSegment.setCeuEffectiveDate(null);
				producerContEducationSegment.setCeuExpirationDate(null);
				producerContEducationSegment.setCourseHours(null);
				producerContEducationSegment.setProductTraining("");
				producerContEducationSegment.setStateCode("");
				producerContEducationSegment.setRegistrationSubmitDate(null);
				producerContEducationSegment.setRegistrationStatus("");
				producerContEducationSegment.setCourseCompletionDate(null);
				producerContEducationSegment.setUserId("");
				setOperation("ADD");
				setProducerEducationSelectedRows("");
			}
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
	}
	
	public String add()
	{
		try {
			ServiceParam param = buildServiceParam();
			((ProducerAuthorizationContEducationService)getService("producerAuthorizationContEducationService")).add(param, producerContEducationSegment);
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
		return "success";
	}
	
	/**
	 * Refreshes the page
	 * @return
	 */
	public String processCancel()
	{
		FacesUtils.resetManagedBean("ProducerAuthorizationContEducationBackingBean");
		return "CETRAINING";
	}
	
	/**
	 * Deletes a CE/Training Record
	 * @return
	 */
	public String processDelete()
	{
		try {
			producerContEducationSegment.setOldCeuEffectiveDate(null);
			producerContEducationSegment.setOldMstrAgentId("");
			producerContEducationSegment.setOldMstrCompanyCode("");
			producerContEducationSegment.setOldProductTraining("");
			producerContEducationSegment.setOldStateCode("");
			producerContEducationSegment.setStateCode(getProducerEducationSelectedObject().getState());
			producerContEducationSegment.setProductTraining(getProducerEducationSelectedObject().getProductTraining());
			producerContEducationSegment.setCeuEffectiveDate(getProducerEducationSelectedObject().getEffDate());
			ServiceParam param = buildServiceParam();
			((ProducerAuthorizationContEducationService)getService("producerAuthorizationContEducationService")).delete(param, producerContEducationSegment);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("ProducerAuthorizationContEducationBackingBean");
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
		return "success";
	}
	
	/**
	 * Updates the CE/Training record
	 * @return
	 */
	public String update()
	{
		try {
			
			ServiceParam param = buildServiceParam();
			producerContEducationSegment.setStateCode(getProducerEducationSelectedObject().getState());
			producerContEducationSegment.setProductTraining(getProducerEducationSelectedObject().getProductTraining());
			producerContEducationSegment.setCeuEffectiveDate(getProducerEducationSelectedObject().getEffDate());
			producerContEducationSegment.setTimeStamp(formatTimeStampToString(timestamp));
			((ProducerAuthorizationContEducationService)getService("producerAuthorizationContEducationService")).update(param, producerContEducationSegment);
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
		return "success";
	}
	
	public String processSubmit()
	{	
		
		if(validate().equalsIgnoreCase("pass")) {
			if(getOperation().equalsIgnoreCase("ADD"))
				result=add();
			if(getOperation().equalsIgnoreCase("UPDATE"))
				result=update();
			if(result.equalsIgnoreCase("success"))	
				FacesUtils.resetManagedBean("ProducerAuthorizationContEducationBackingBean");
			return result;
		}else
			return "failure";
	}
	
	private String formatTimeStampToString(Date date) {
		if (date != null) {
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd-HH.mm.ss");
			String dateString = date.toString();
			return dateFormat.format(date) + "."
					+ getZeroFilledString(dateString.substring(dateString.indexOf('.') + 1, dateString.length()),6);
		} else
			return "";
	}
	
	/**
	   Fills zeroes in a string to the specified size.
	**/
	private String getZeroFilledString(String str, int size) {
		if (str == null)
			return "";
		else {
			StringBuffer justifyString = new StringBuffer();
			int adjustmentLength = size - str.trim().length();
			for (int i = 0; i < adjustmentLength; i++)
				justifyString.append('0');
			return  str.trim() + justifyString.toString();
		}
	}
	public String processExport()
	{
		if (!isSubmitAuthority()) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_export_security"));
			return "failure";
		}
		try {
			if(getOperation().equalsIgnoreCase("UPDATE")){
			PPlusUserContext context = (PPlusUserContext) getUserContext();
			Producer producer = context.getCurrentProducer();
			AprModel requestData = (AprModel)getBean("aprModel");
			requestData.setCompanyCode(producer.getCompanyCode());
			requestData.setAgentId(producer.getProducerId());
			AprModel aprModel = (AprModel) ((ProducerAuthorizationContEducationService) getService("producerAuthorizationContEducationService"))
					.inquireAPRByCompanyCodeAgentId(requestData, getUserContext());
			ContedModel contedModelObj= (ContedModel)getBean("contedModel");
			if(aprModel!=null){			
			contedModelObj.setCompanyCode(producer.getCompanyCode());
			contedModelObj.setAgentId(DAOUtils.getJustifiedString(producer.getProducerId().trim(), 10).toUpperCase());
			if(!aprModel.getSexCode().equalsIgnoreCase("E")){
				if(aprModel.getFirstName()!=null)	
					contedModelObj.setFirstName(aprModel.getFirstName().trim());
				else
					contedModelObj.setFirstName("");
				if(aprModel.getMiddleName()!=null)
					contedModelObj.setMiddleName(aprModel.getMiddleName().trim());
				else
					contedModelObj.setMiddleName("");
				if(aprModel.getLastName()!=null)
					contedModelObj.setLastName(aprModel.getLastName().trim());
				else
					contedModelObj.setLastName("");
				//contedModelObj.setTaxId(aprModel.getTaxNumber());
			}
			else {
				//Incase of corporate send all the name field blank to back-end
				contedModelObj.setFirstName("");
				contedModelObj.setMiddleName("");
				contedModelObj.setLastName("");
				//contedModelObj.setTaxId(aprModel.getCorpTaxNumber());
			}
			contedModelObj.setMstrAgentId(aprModel.getMstrAgentId());
			contedModelObj.setStateCode(getProducerEducationSelectedObject().getState());
			contedModelObj.setProductTraining(getProducerEducationSelectedObject().getProductTraining());
			contedModelObj.setCeuEffectiveDt(getProducerEducationSelectedObject().getEffDate());
			if(producerContEducationSegment != null){
				if (producerContEducationSegment.getRegistrationSubmitDate()
						.compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd")) == 0)
					contedModelObj.setRegSubmitDate(new Date());
				else				
				contedModelObj.setRegSubmitDate(producerContEducationSegment.getRegistrationSubmitDate());
					contedModelObj.setCourCompDate(producerContEducationSegment.getCourseCompletionDate());
				contedModelObj.setRegistrationStatus(producerContEducationSegment.getRegistrationStatus());
				contedModelObj.setCourCompDate(producerContEducationSegment.getCourseCompletionDate());
			}
			//code for inserting display value of avm
			List<SelectItem> productTrainingList = getProductTrainingOptions();
			for (int i = 0; i < productTrainingList.size(); i++) {
				SelectItem selectedEvent = productTrainingList.get(i);
				if (selectedEvent.getValue().equals(getProducerEducationSelectedObject().getProductTraining())) {
					contedModelObj.setProductTrainingDesc(selectedEvent.getLabel());
					break;
				}
			}
			List<SelectItem> companyCodelist = getCompanyCodeOptions();
			for (int i = 0; i < companyCodelist.size(); i++) {
				SelectItem selectedEvent = companyCodelist.get(i);
				if (selectedEvent.getValue().equals(producer.getCompanyCode())) {
					String companyName=selectedEvent.getLabel().toUpperCase();
					if(companyName.contains("-")){
						contedModelObj.setCompanyName(companyName.split("-")[1].trim());							
					}else{
						contedModelObj.setCompanyName(companyName);						
					}
					break;
				}
			}
			//end code for inserting display value of avm
			int rowCount = ((ProducerAuthorizationContEducationService) getService("producerAuthorizationContEducationService")).getContedExportRecord(contedModelObj,(PPlusUserContext) getUserContext());
			if(rowCount == 0){
			((ProducerAuthorizationContEducationService)getService("producerAuthorizationContEducationService")).exportData(contedModelObj, (PPlusUserContext)getUserContext());
			}else{
				FacesUtils.addErrorMessage(errorUtil.getMessage("dup_record"));
				return "failure";
			}
			if (producerContEducationSegment.getRegistrationSubmitDate().compareTo(DateHelper.parseDate9s("99999999","yyyyMMdd")) == 0)
				producerContEducationSegment.setRegistrationSubmitDate(new Date());
				result = update();
				if (result.equalsIgnoreCase("success")) {
					FacesUtils.resetManagedBean("ProducerAuthorizationContEducationBackingBean");
				}
			}
		  }
		} catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
			return "failure";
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
		return "success";
	}
	
	public List<SelectItem> getCompanyCodeOptions() {
		return SelectHelper.setUpSelectItem(getUserContext(), "companyCode");
	}
	
	public List<SelectItem> getProductTrainingOptions() {
		return SelectHelper.setUpSelectItem(getUserContext(), "ProductTraining");
	}
	
	@Override
	public String generateExcelFileToExportProducerEducationData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Producer CETraining");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
	        OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Producer CE/Training Data.xlsx");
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
		columnNames.add("Product Training");
		columnNames.add("Hours");
		columnNames.add("Eff Date");
		columnNames.add("Expiration Date");
		columnNames.add("Course Completion Date");
		columnNames.add("Registration  Status");
				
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

		List<ProducerEducation> cetTrainingExportList = getProducerEducationTableModel();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < cetTrainingExportList.size(); i++) {
			int colNum = 0;
			row = sheet.createRow(rowNum++);
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "StateCode", cetTrainingExportList.get(i).getState()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "ProductTraining", cetTrainingExportList.get(i).getProductTraining()).toUpperCase());

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "FINRASeriesCode", cetTrainingExportList.get(i).getHours()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(cetTrainingExportList.get(i).getEffDate()));

			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(cetTrainingExportList.get(i).getTermDate()));
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(DateHelper.toFormattedString(cetTrainingExportList.get(i).getCourCompDate()));
			
			cell = row.createCell(colNum++);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "RegistrationStatus", cetTrainingExportList.get(i).getRegistrationStatus()).toUpperCase());
		}
	}
}
