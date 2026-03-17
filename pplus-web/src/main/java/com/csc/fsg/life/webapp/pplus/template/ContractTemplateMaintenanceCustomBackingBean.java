package com.csc.fsg.life.webapp.pplus.template;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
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
import com.csc.fsg.life.pplus.arch.bo.AprAprPfContractAcrAddrModel;
import com.csc.fsg.life.pplus.arch.bo.CascadingErrorRecord;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.pplus.template.bo.ContractTemplate;
import com.csc.fsg.life.pplus.template.bo.ContractTemplateUpdate;
import com.csc.fsg.life.pplus.template.bo.ContractTemplateUpdateAgentData;
import com.csc.fsg.life.pplus.template.bo.ContractsTemplate;
import com.csc.fsg.life.pplus.template.bo.ContractsTemplateContracts;
import com.csc.fsg.life.pplus.template.bo.TemplateErrorRecords;
import com.csc.fsg.life.pplus.template.bo.TemplateErrorRecordsErrorDataArea;
import com.csc.fsg.life.pplus.template.copyobject.ContractTemplateCopyObject;
import com.csc.fsg.life.pplus.template.copyobject.ContractTemplateUpdateCopyObject;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;


/* Modifications: T0180, T0202, ENH1290, PPLUSDEV-7057, PPLUSDEV-8152, PPLUSDEV-8501, T0241  */

public class ContractTemplateMaintenanceCustomBackingBean extends ContractTemplateMaintenanceBackingBean{

	private FacesErrorUtil errorUtil = null;
	List<ContractTemplateCopyObject> oldContractList;
	private ContractTemplateUpdate contractTemplateUpdateObj;
	private static final String CONTINUE_SUBMIT = "CS";
	private static final String VIEW_FILTER_PAGE = "FP";
	private static final String SHOW_PARENT_PAGE = "SPP";
	private TemplateErrorRecords templateErrorRecords;
	Long totalNoOfRecords;
	List<AprAprPfContractAcrAddrModel> aprModelAddContractList = new ArrayList<AprAprPfContractAcrAddrModel>();
	/**
	 * Constructor.
	 */
	public ContractTemplateMaintenanceCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.template.ContractTemplateMaintenanceCustom");
	}
	
	//Inquiry 
	private String result;
	private String companyCode;
	private String agentId;
	
	public void init() throws BusinessException
	{
		// Call framework first.
		super.init();
		if(contractsTemplate == null){
			PPlusUserContext context = (PPlusUserContext)getUserContext();
			AgentTemplate agentTemplate = context.getCurrentAgentTemplate();
			companyCode = agentTemplate.getCompanyCode();
			agentId = agentTemplate.getAgentId();
			setOperation("INQUIRY");
			inquireContracts();
			cacheContractTemplateData();
			setInitialized(true);
			templateErrorRecords = (TemplateErrorRecords)getBean("templateErrorRecords");
			templateErrorRecords.init(getUserContext());
		}
	}
	
	

	private String inquireContracts() throws BusinessObjectException {
		try{
			ServiceParam param = buildServiceParam();
			
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(agentId);

			contractsTemplate =(ContractsTemplate)getContractTemplateMaintenanceService().inquireContracts(param, inquiryRequest);
		}
		catch (BusinessException e)
		{
	 		String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
	 		if(errorCode == null || (!errorCode.equalsIgnoreCase("C093") && !errorCode.equalsIgnoreCase("D211")))
	 			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch (Exception e)
		{
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		}finally{
			if(contractsTemplate==null){
				contractsTemplate = (ContractsTemplate)getBean("contractsTemplate");
				contractsTemplate.init(getUserContext());
			}
			if(contractTemplate==null){
				contractTemplate = (ContractTemplate)getBean("contractTemplate");
				contractTemplate.init(getUserContext());
			}
		}
		return "success";
	}
	
	/**
	 * Method to inquire the Contract Template details
	 * @return
	 * @throws BusinessObjectException 
	 */	
	private String inquireContract(ContractsTemplateContracts contractsTemplateContracts) throws BusinessObjectException {
		try{
			ServiceParam param = buildServiceParam();
			
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(agentId);
			inquiryRequest.setContractType(contractsTemplateContracts.getContractType());

			contractTemplate =(ContractTemplate)getContractTemplateMaintenanceService().inquireContract(param, inquiryRequest);
			
			if(contractTemplate!=null){
				if(contractTemplate.getStatusCode().equalsIgnoreCase("A"))
					contractTemplate.setTerminationDate(null);
				if(contractTemplate.getAbcQualifier().equalsIgnoreCase("P")){
					setAbcFactor1("");
					if(contractTemplate.getAbcFactor()==0)
						setAbcFactor("");
					else if(contractTemplate.getAbcFactor()<10)	
						setAbcFactor("0"+contractTemplate.getAbcFactor().toString());
					else
						setAbcFactor(contractTemplate.getAbcFactor().toString());
				}else if(contractTemplate.getAbcQualifier().equalsIgnoreCase("C")){
					setAbcFactor("");
					if(contractTemplate.getAbcFactor()==0)
						setAbcFactor1("");
					else if(contractTemplate.getAbcFactor()<10)	
						setAbcFactor1("0"+contractTemplate.getAbcFactor().toString());
					else
						setAbcFactor1(contractTemplate.getAbcFactor().toString());
				}

				if(contractTemplate.getCommissionVestingDuration()==0)
					setCommissionVestingDuration("");
				else if(contractTemplate.getCommissionVestingDuration()<10)	
					setCommissionVestingDuration("0"+contractTemplate.getCommissionVestingDuration().toString());
				else
					setCommissionVestingDuration(contractTemplate.getCommissionVestingDuration().toString());

				if(contractTemplate.getServiceFeeVestingDuration()==0)
					setServiceFeeVestingDuration("");
				else if(contractTemplate.getServiceFeeVestingDuration()<10)	
					setServiceFeeVestingDuration("0"+contractTemplate.getServiceFeeVestingDuration().toString());
				else
					setServiceFeeVestingDuration(contractTemplate.getServiceFeeVestingDuration().toString());

				if(contractTemplate.getExpAllowanceVestingDuration()==0)
					setExpAllowanceVestingDuration("");
				else if(contractTemplate.getExpAllowanceVestingDuration()<10)	
					setExpAllowanceVestingDuration("0"+contractTemplate.getExpAllowanceVestingDuration().toString());
				else
					setExpAllowanceVestingDuration(contractTemplate.getExpAllowanceVestingDuration().toString());

				if(contractTemplate.getAbcVestingDuration()==0)
					setAbcVestingDuration("");
				else if(contractTemplate.getAbcVestingDuration()<10)	
					setAbcVestingDuration("0"+contractTemplate.getAbcVestingDuration().toString());
				else
					setAbcVestingDuration(contractTemplate.getAbcVestingDuration().toString());

			}
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch (Exception e)
		{
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		}
		return "success";
	}
	
	/**
	 * A flag indicating whether the <em>Contract Type</em> field should be
	 * disabled.
	 * 
	 * @return boolean true if operation is 'OPERATION_UPDATE' or 'OPERATION_INQUIRY' else false.
	 */
	public boolean isDisableContractType() {
		return (operation != null && (operation.equals("UPDATE") || operation.equals("INQUIRY")));  
	}
	
	private String validate() throws BusinessObjectException {
		if(getContractsTemplateContractsSelectedObject() == null){
		for(ContractTemplate contractTemplateOld : oldContractList){
			if(contractTemplate.getContractType().trim().
					equalsIgnoreCase(contractTemplateOld.getContractType().trim())){
				FacesUtils.addErrorMessage("contractTemplateContractType",errorUtil.getMessage("duplicate_cont"));
				return "failure";
			}
		  }
		}
		if(contractTemplate.getContractType().trim().equalsIgnoreCase("")){
			FacesUtils.addErrorMessage("contractTemplateContractType",errorUtil.getMessage("no_contract_type"));
			return "failure";
		}
		
		if(getOperation().equalsIgnoreCase("ADD"))
		{
			if (!isContractTypeValid(contractTemplate.getContractType()))
				FacesUtils.addErrorMessage("contractTemplateContractType", errorUtil.getMessage("invalid_contract_type"));
			
										//Validation for Duplicate Contracts
			if(contractTemplate.getContractType()!=null){
				List<ContractsTemplateContracts> contractList = contractsTemplate.getContractsTemplateContracts();
				for(int i=0;i<contractList.size();i++){
					ContractsTemplateContracts contract = contractList.get(i);
					if(contractTemplate.getContractType().equalsIgnoreCase(contract.getContractType())){
						FacesUtils.addErrorMessage("contractTemplateContractType",errorUtil.getMessage("C126"));
						break;
					}
				}
			}
			
			//Termination not allowed when adding a contract
			if(contractTemplate.getStatusCode().equalsIgnoreCase("T")){
				FacesUtils.addErrorMessage("contractTemplateStatusCode",errorUtil.getMessage("term_invalid_for_add"));
			}
			
			contractTemplate.setTerminationDate(null);
		}
		
		if(contractTemplate.getEffectiveDate()==null){
			FacesUtils.addErrorMessage("contractTemplateEffectiveDate",errorUtil.getMessage("invalid_eff_dte"));
		}
		
		if(contractTemplate.getVestingRule()!=null && contractTemplate.getVestingRule().trim().equalsIgnoreCase("") ){
			FacesUtils.addErrorMessage("contractTemplateVestingRule",errorUtil.getMessage("invalid_comm_vesting_rule"));
		}
		
		//Validation for Commission Vesting Duration
		if (contractTemplate.getCommissionVestingCode()!=null && !contractTemplate.getCommissionVestingCode().trim().equalsIgnoreCase("") 
	    &&  !contractTemplate.getCommissionVestingCode().equalsIgnoreCase("N")
	    &&  getCommissionVestingDuration()!= null && getCommissionVestingDuration().equalsIgnoreCase(" ")) {
			FacesUtils.addErrorMessage("commissionVestingDuration",errorUtil.getMessage("invalid_comm_vesting_dur"));
	    }

		//Validation for Service Fee Vesting Duration
	    if (contractTemplate.getServiceFeeVestingCode()!= null && !contractTemplate.getServiceFeeVestingCode().trim().equalsIgnoreCase("")
	    &&  !contractTemplate.getServiceFeeVestingCode().equalsIgnoreCase("N")
	    && getServiceFeeVestingDuration()!= null && getServiceFeeVestingDuration().equalsIgnoreCase(" ")) {
			FacesUtils.addErrorMessage("serviceFeeVestingDuration",errorUtil.getMessage("invalid_ser_fee"));
	    }

		//Validation for Expense Allowance Vesting Duration
	    if (contractTemplate.getExpAllowanceVestingCode()!= null && !contractTemplate.getExpAllowanceVestingCode().trim().equalsIgnoreCase("")
	    &&  !contractTemplate.getExpAllowanceVestingCode().equalsIgnoreCase("N")
	    && getExpAllowanceVestingDuration()!= null && getExpAllowanceVestingDuration().equalsIgnoreCase(" ")) {
			FacesUtils.addErrorMessage("expAllowanceVestingDuration",errorUtil.getMessage("invalid_exp_allowance"));
	    }

		//Validation for ABC Vesting Duration
	    if (contractTemplate.getAbcVestingCode()!= null && !contractTemplate.getAbcVestingCode().trim().equalsIgnoreCase("")
	    &&  !contractTemplate.getAbcVestingCode().equalsIgnoreCase("N")
	    && getAbcVestingDuration()!= null && getAbcVestingDuration().equalsIgnoreCase(" ")) {
			FacesUtils.addErrorMessage("abcVestingDuration",errorUtil.getMessage("invalid_abc"));
	    }

	    if(FacesUtils.hasErrorMessages()){
	    	return "failure";
	    }
			
		
		if(contractTemplate.getStatusCode().equalsIgnoreCase("T")){		//In the case of update
			
			if(contractTemplate.getTerminationDate()==null){
				FacesUtils.addErrorMessage("contractTemplateTerminationDate",errorUtil.getMessage("invalid_term_dte"));
				return "failure";
			}
			
			Date date = new Date();
			if(date.after(contractTemplate.getTerminationDate()))
				if(!transformEventValueToString(date).equalsIgnoreCase(transformEventValueToString(contractTemplate.getTerminationDate()))){
					FacesUtils.addErrorMessage("contractTemplateTerminationDate",errorUtil.getMessage("C238"));
					return "failure";
				}
			
			Calendar cal = GregorianCalendar.getInstance();
			cal.setTime(date);
			cal.add(Calendar.DATE, 30);
			date = cal.getTime();

			if(contractTemplate.getTerminationDate().after(date)){
				FacesUtils.addErrorMessage("contractTemplateTerminationDate",errorUtil.getMessage("C079"));
				return "failure";
			}
		}
		
		if(contractTemplate.getAbcQualifier().equalsIgnoreCase("C") ){
			if(getAbcFactor1() == null || getAbcFactor1().trim().length()== 0){
				FacesUtils.addErrorMessage("abcFactor1",errorUtil.getMessage("invalid_abc_factor"));
				return "failure";
			}else
				contractTemplate.setAbcFactor(Long.valueOf(getAbcFactor1()));
		}

		if(contractTemplate.getAbcQualifier().equalsIgnoreCase("P"))
			if(getAbcFactor() == null || getAbcFactor().trim().equalsIgnoreCase("")){
				FacesUtils.addErrorMessage("abcFactor",errorUtil.getMessage("invalid_abc_factor"));
				return "failure";
			}else
				contractTemplate.setAbcFactor(Long.valueOf(getAbcFactor()));

	    if(contractTemplate.getCommissionVestingCode()== null || contractTemplate.getCommissionVestingCode().trim().equalsIgnoreCase("")){
	    	contractTemplate.setCommissionVestingCode("N");
	    }	    
	    
	    if(contractTemplate.getServiceFeeVestingCode()== null || contractTemplate.getServiceFeeVestingCode().trim().equalsIgnoreCase("")){
	    	contractTemplate.setServiceFeeVestingCode("N");
	    }
	    
	    if(contractTemplate.getExpAllowanceVestingCode()== null || contractTemplate.getExpAllowanceVestingCode().trim().equalsIgnoreCase("")){
	    	contractTemplate.setExpAllowanceVestingCode("N");
	    }	    
	    
	    if(contractTemplate.getAbcVestingCode()== null || contractTemplate.getAbcVestingCode().trim().equalsIgnoreCase("")){
	    	contractTemplate.setAbcVestingCode("N");
	    }
	    
	    if(contractTemplate.getCommissionVestingCode().equalsIgnoreCase("N")){
	    	contractTemplate.setCommissionVestingDuration(new Long("00"));
	    }else
	    	contractTemplate.setCommissionVestingDuration(Long.valueOf(getCommissionVestingDuration()));

	    if(contractTemplate.getServiceFeeVestingCode().equalsIgnoreCase("N")){
	    	contractTemplate.setServiceFeeVestingDuration(new Long("00"));
	    }else{
	    	contractTemplate.setServiceFeeVestingDuration(Long.valueOf(getServiceFeeVestingDuration()));
	    }

	    if(contractTemplate.getExpAllowanceVestingCode().equalsIgnoreCase("N")){
	    	contractTemplate.setExpAllowanceVestingDuration(new Long("00"));
	    }else
	    	contractTemplate.setExpAllowanceVestingDuration(Long.valueOf(getExpAllowanceVestingDuration()));

	    if(contractTemplate.getAbcVestingCode().equalsIgnoreCase("N")){
	    	contractTemplate.setAbcVestingDuration(new Long("00"));
	    }else
	    	contractTemplate.setAbcVestingDuration(Long.valueOf(getAbcVestingDuration()));
	    
	    return "success";
	}
	
	/**
	 * Invoke the business service to perform the update.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 * @throws BusinessObjectException 
	 */
	public String processSubmit() throws BusinessObjectException{
		
		if (currentPage != null && currentPage.equalsIgnoreCase("ProducerFilter")) {
			try {
				buildSelectedProducerList();
				return updateContractTemplateData();
			} catch (BusinessObjectException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessages(e);
				saveMessages();
				return "failure";
			}
		} else if (operation != null && operation.equalsIgnoreCase(CONTINUE_SUBMIT)) {
			operation = null;
			return updateContractTemplateData();
		}else if (operation != null && operation.equals(VIEW_FILTER_PAGE)) {
			operation = null;
			setCurrentPage("ProducerFilter");
			return  "ContractProducerFilter";
		}else if(operation != null && operation.equals(SHOW_PARENT_PAGE)){
			operation = null;
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("ContractTemplateMaintenanceBackingBean");
			return "TEMPLATE_MAINT_CONTRACT";
		}
		if (contractType == null)
			contractTemplate.setContractType("");
		else
			contractTemplate.setContractType(contractType.getValue().toString());
		
		result = validate();
		if(result.equalsIgnoreCase("success")){
			if (contractTemplateUpdateObj == null) {
				contractTemplateUpdateObj = (ContractTemplateUpdateCopyObject)getBean("contractTemplateUpdate");
				contractTemplateUpdateObj.init(getUserContext());
			}
			buildUpdateObjectBeforeSubmit();
		if (isCascadingAllowed()) {
			this.isCascadingDialogVisible = true;
			setCascadingAction(SelectHelper.getDefaultValue(getUserContext(), "Cascadechanges"));
			return "";
		} else if(operation != null && operation.equalsIgnoreCase("ADD") || getContractsTemplateContractsSelectedObject() == null){
			populateAddFieldsIndicator();
			setCascadingAction(SelectHelper.getDefaultValue(getUserContext(), "Cascadechanges"));
			this.isCascadingDialogVisible = true;
			return "";
		 } 
		if(!isCascadingAllowed() &&  getContractsTemplateContractsSelectedObject() != null){
			for (ContractTemplate contractTemplateOld : oldContractList) {
				if (contractTemplateOld.getAgentId().equalsIgnoreCase(contractTemplate.getAgentId())
						&& contractTemplateOld.getContractType().equalsIgnoreCase(contractTemplate.getContractType())) {
					if (!contractTemplateOld.getEffectiveDate().toString().equalsIgnoreCase(contractTemplate.getEffectiveDate().toString())) {
						contractTemplateUpdateObj.setEffectiveDate(contractTemplate.getEffectiveDate());
						return updateContractTemplateData();
		        }
			 }
		 }
		}
		}
		return result;
		
	}

	
	
	private void populateAddFieldsIndicator() throws BusinessObjectException {
			contractTemplateUpdateObj.setVestingRuleInd("Y");
			contractTemplateUpdateObj.setCommVestCodeInd("Y");
			contractTemplateUpdateObj.setCommVestDurInd("Y");
			contractTemplateUpdateObj.setServFeeVestCdInd("Y");
			contractTemplateUpdateObj.setServFeeVestDurInd("Y");
			contractTemplateUpdateObj.setExpAllowVestCdeInd("Y");	
			contractTemplateUpdateObj.setExpAllowVestDurInd("Y");
			contractTemplateUpdateObj.setAbcVestCodeInd("Y");
			contractTemplateUpdateObj.setAbcVestDurInd("Y");		
			contractTemplateUpdateObj.setAbcQualifierInd("Y");	
			contractTemplateUpdateObj.setAbcFactorInd("Y");	
	}



	private void buildSelectedProducerList() throws BusinessObjectException {
		contractTemplateUpdateObj.getContractTemplateUpdateAgentData().clear();
		for (int i = 0; i < aprAprPfContractAcrAddrModel.size(); i++) {
			AprAprPfContractAcrAddrModel model = (AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModel.get(i);
			if (model.isProducerSelected()) {
				ContractTemplateUpdateAgentData selectedAgent = contractTemplateUpdateObj.createContractTemplateUpdateAgentData();
				selectedAgent.setSelcAgentId(DAOUtils.getJustifiedString(model.getProducerId().trim(), 10).toUpperCase());
				contractTemplateUpdateObj.getContractTemplateUpdateAgentData().add(selectedAgent);
			}
		}
	}
	private String updateContractTemplateData() throws BusinessObjectException {
      		
		contractTemplateUpdateObj.setLastChangeDate(new Date(System.currentTimeMillis()));
		contractTemplateUpdateObj.setLastChangeOperator(getUserContext().getUserId());
	
			if(getContractsTemplateContractsSelectedObject()!=null){ 		//update
				result = update();
			}else{														//add
				contractTemplateUpdateObj.setCompanyCode(companyCode);
				contractTemplateUpdateObj.setTemplateInd("Y");
				contractTemplateUpdateObj.setAgentId(agentId);
				contractTemplateUpdateObj.setStatusCode("A");
				contractTemplateUpdateObj.setTemplateId("");
				result = add();
			}
			if(result.equalsIgnoreCase("success"))
				if(currentPage.equalsIgnoreCase("ProducerFilter")){
					//FacesUtils.resetManagedBean("ContractTemplateMaintenanceBackingBean");
					setCurrentPage("");
					return "TEMPLATE_MAINT_CONTRACT";
				}else{
					//FacesUtils.resetManagedBean("ContractTemplateMaintenanceBackingBean");
					return "TEMPLATE_MAINT_CONTRACT";
				}
			return result;
	}



	/**
	 * Method to process Delete functionality
	 * @return
	 * @throws BusinessObjectException 
	 */
	public String processDelete() throws BusinessObjectException{
		inquireContract(getContractsTemplateContractsSelectedObject());
		result = delete();
		if(result.equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("ContractTemplateMaintenanceBackingBean");
		return result;
	}


	/**
	 * Value Change Event for the Row clicked by user.
	 * @throws ServiceManagerException, BusinessException	
	 */
	public void contractsTemplateContractsSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		if (event.getNewValue() != null && !event.getNewValue().toString().trim().equals("")) {
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}

			if (getContractsTemplateContractsSelectedObject() != null) {
				inquireContract(getContractsTemplateContractsSelectedObject());

				// Set the value of the selected contract type
				SelectItem selectedContractTypeItem = new SelectItem();
				selectedContractTypeItem.setValue(contractTemplate.getContractType());
				setContractType(selectedContractTypeItem);
			}

			setOperation("UPDATE");
			setFilterOperation("UPDATE");
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "TEMPLATE_MAINT_CONTRACT");
			FacesContext.getCurrentInstance().renderResponse();
		}
	}


	public String processAdd() throws BusinessObjectException{
		contractTemplate = (ContractTemplate)getBean("contractTemplate");
		contractTemplate.init(getUserContext());
		setContractType(null);
		contractTemplate.setAbcQualifier("N");
		setAbcFactor("");
		setAbcFactor1("");
		setAbcVestingDuration("");
		setCommissionVestingDuration("");
		setExpAllowanceVestingDuration("");
		setTemplateName("");
		setServiceFeeVestingDuration("");
		setContractsTemplateContractsSelectedRows("");
		setOperation("ADD");
		setFilterOperation("ADD");
		return "TEMPLATE_MAINT_CONTRACT";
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
			if (getCascadingAction().equalsIgnoreCase("DONOT")) {
				getContractTemplateMaintenanceService().addTemplateForDonot(param, contractTemplateUpdateObj);
				// transaction processed successfully
				setFieldChangeInd(false);
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("ContractTemplateMaintenanceBackingBean");
			} else if (getCascadingAction().equalsIgnoreCase("VIEW")
					|| getCascadingAction().equalsIgnoreCase("WITHOUTVIEW")) {
				templateErrorRecords = (TemplateErrorRecords) getContractTemplateMaintenanceService()
						.addTemplate(param, contractTemplateUpdateObj);
			}
			
			if (templateErrorRecords != null) {
				this.isCascadingUpdateReportDialogVisible = true;
				cascadingErrorRecord.clear();
				setCurrentPage("");
				totalNoOfRecords = templateErrorRecords.getTotalCount() - templateErrorRecords.getTotalErrCount();
				setSuccessfulRecords(totalNoOfRecords);
				setSuccessfulRecordMessage(getSuccessfulRecords() + " " + "record(s) updated successfully");
				setTotalErrCount(templateErrorRecords.getTotalErrCount());
				setErrorRecordMessage(getTotalErrCount() + " " + "record(s) in error");
				if (getTotalErrCount() >= 01 && templateErrorRecords.getTemplateErrorRecordsErrorDataArea() != null) {
					for (int i = 0; i < templateErrorRecords.getTemplateErrorRecordsErrorDataArea().size(); i++) {
						CascadingErrorRecord errorRecord = (CascadingErrorRecord)getBean("cascadingErrorRecord");
						TemplateErrorRecordsErrorDataArea templateDataRecord = templateErrorRecords
								.getTemplateErrorRecordsErrorDataArea().get(i);
						errorRecord.setErrorMessage(templateDataRecord.getCompanyCode() + "-" + " "
								+ templateDataRecord.getAgentId() + " " + templateDataRecord.getErrorCode() + " "
								+ templateDataRecord.getErrorDescription());
						cascadingErrorRecord.add(errorRecord);
					}
				}
			} 	
			/*getContractTemplateMaintenanceService().add(param, contractTemplateUpdateObj);
	
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
	
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));*/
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
			if (getCascadingAction().equalsIgnoreCase("DONOT")) {
				getContractTemplateMaintenanceService().updateTemplateForDonot(param, contractTemplateUpdateObj);
				// transaction processed successfully
				setFieldChangeInd(false);
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("ContractTemplateMaintenanceBackingBean");
			} else if (getCascadingAction().equalsIgnoreCase("VIEW")
					|| getCascadingAction().equalsIgnoreCase("WITHOUTVIEW")) {
				templateErrorRecords = (TemplateErrorRecords) getContractTemplateMaintenanceService()
						.updateTemplate(param, contractTemplateUpdateObj);
			
			}
			
			if (templateErrorRecords != null) {
				this.isCascadingUpdateReportDialogVisible = true;
				cascadingErrorRecord.clear();
				//setCurrentPage("");
				totalNoOfRecords = templateErrorRecords.getTotalCount() - templateErrorRecords.getTotalErrCount();
				setSuccessfulRecords(totalNoOfRecords);
				setSuccessfulRecordMessage(getSuccessfulRecords() + " " + "record(s) updated successfully");
				setTotalErrCount(templateErrorRecords.getTotalErrCount());
				setErrorRecordMessage(getTotalErrCount() + " " + "record(s) in error");
				if (getTotalErrCount() >= 01 && templateErrorRecords.getTemplateErrorRecordsErrorDataArea() != null) {
					for (int i = 0; i < templateErrorRecords.getTemplateErrorRecordsErrorDataArea().size(); i++) {
						CascadingErrorRecord errorRecord = (CascadingErrorRecord) getBean("cascadingErrorRecord");
						TemplateErrorRecordsErrorDataArea templateDataRecord = templateErrorRecords
								.getTemplateErrorRecordsErrorDataArea().get(i);
						errorRecord.setErrorMessage(templateDataRecord.getCompanyCode() + "-" + " "
								+ templateDataRecord.getAgentId() + " " + templateDataRecord.getContractType() + " "
								+ templateDataRecord.getErrorCode() + " " + templateDataRecord.getErrorDescription());
						cascadingErrorRecord.add(errorRecord);
					}
				}
			}	
			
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
				
			getContractTemplateMaintenanceService().delete(param, contractTemplate);
	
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
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		if (currentPage != null && currentPage.equalsIgnoreCase("ProducerFilter")) {
			searchType = "B";
			resetSearchCriteria();
			aprAprPfContractAcrAddrModel.clear();
			resetCounts();
			return "ContractProducerFilter";
		} else {
		FacesUtils.resetManagedBean("ContractTemplateMaintenanceBackingBean");
		return "TEMPLATE_MAINT_CONTRACT";
		}
	}
	
	/**
	 * Get a list of suggestions for ContractTypeSuggestions.
	 *
	 * @param partialInput
	 *        The partial input accumulated in the text control associated with 
	 *        the suggestion box, from which this method call is originating.
	 *
	 * @return The list of items used to populate the suggestion box
	 *         associated with ContractTypeSuggestions.   
	 */
	@Override
	public List<SelectItem> getContractTypeSuggestions(String partialInput)
	{
		
		List<SelectItem> visibleOptions = new ArrayList<SelectItem>();
		String input = (String) partialInput;
		
		if (StringUtils.hasText(input))
		{
			List<SelectItem> allOptions = getAllContractTypeOptions();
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
	 * Contract Type is now implemented as a text input augmented 
	 * with a suggestion box.  Because of this, it no longer 
	 * provides automatic limitation of input only to valid values, 
	 * like a dropdown control does.  An explicit edit is provided
	 * here to validate the contract type input.
	 * 
	 * @return A flag indicating whether value of the provided 
	 *         <em>contractType</em> matches one of those defined
	 *         in AVM.
	 */
	private boolean isContractTypeValid(String contractType)
	{
		List<SelectItem> allOptions = getAllContractTypeOptions();
		for (SelectItem option : allOptions)
			if (option.getValue().equals(contractType))
				return true;
		
		return false;
	}
	
	/**
	 * @return A list of all valid contract types, as defined in AVM.
	 */
	private List<SelectItem> getAllContractTypeOptions()
	{
		List<SelectItem> allOptions = SelectHelper.setUpSelectItem(getUserContext(), "ContractTypeCode");
		return allOptions;
	}
	
	/**
	 * Get a list of suggestions for typeOfContract.
	 * <p>
	 * This method should be overridden in a subclass, in order to provide 
	 * the actual data.
	 *
	 * @param partialInput
	 *        The partial input accumulated in the text control associated with 
	 *        the suggestion box, from which this method call is originating.
	 *
	 * @return The list of items used to populate the suggestion box
	 *         associated with typeOfContract.   
	 */
	@Override
	public List<SelectItem> getTypeOfContractSuggestions(String partialInput) {
		List<SelectItem> visibleOptions = new ArrayList<SelectItem>();
		String input = (String) partialInput;
		
		if (StringUtils.hasText(input))
		{
			List<SelectItem> allOptions = getAllContractTypeOptions();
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
	
	public String submitModalDialog() throws BusinessObjectException {
		if (isCascadingDialogVisible) {
			isCascadingDialogVisible = false;
			// Add only those components which needs to be rerendered on
			// submitting the Cascading Modal Dialog.
			setComponentsToRerender(":mainform:hiddenPanelGroup");
			if (cascadingAction != null && cascadingAction.equalsIgnoreCase("View")){
				contractTemplateUpdateObj.setCascadeInd("S");
				setOperation(VIEW_FILTER_PAGE);
				setProducerType("");
				setPaymentMode("");
			}
			else {
				setOperation(CONTINUE_SUBMIT);
				if (cascadingAction != null && cascadingAction.equalsIgnoreCase("DONOT"))
					contractTemplateUpdateObj.setCascadeInd("D");
				else if (cascadingAction != null && cascadingAction.equalsIgnoreCase("WITHOUTVIEW"))
					contractTemplateUpdateObj.setCascadeInd("A");
			}
			}else if (isCascadingUpdateReportDialogVisible) {
				isCascadingUpdateReportDialogVisible = false;
				setOperation(SHOW_PARENT_PAGE);
			}
		return "success";
	}
	
	@Override
	public List<SelectItem> getPaymentModeOptions() {
		List<SelectItem> paymentModeItems = SelectHelper.setUpSelectItem(getUserContext(), "PaymentMethod");
		SelectItem blankItem = new SelectItem("", "");
		paymentModeItems.add(0, blankItem);
		return paymentModeItems;
	}
	
	public String cancelModalDialog() {
		isCascadingDialogVisible = false;
		if(isCascadingUpdateReportDialogVisible){
			isCascadingUpdateReportDialogVisible = false;
			if (cascadingAction != null && cascadingAction.equalsIgnoreCase("View")){
				setCurrentPage("ProducerFilter");
			}
		}
		return "success";
	}
	
	private void cacheContractTemplateData() throws BusinessObjectException {
		List<ContractsTemplateContracts> list = contractsTemplate.getContractsTemplateContracts();
		oldContractList = new ArrayList<ContractTemplateCopyObject>();
		for (ContractsTemplateContracts contractTemplate : list) {
			ContractTemplate contractTemplateOld = new ContractTemplateCopyObject();
			contractTemplateOld.setVestingRule(contractTemplate.getVestingRule());
			contractTemplateOld.setCommissionVestingCode(contractTemplate.getCommissionVestingCode());
			contractTemplateOld.setCommissionVestingDuration(contractTemplate.getCommissionVestingDuration());
			contractTemplateOld.setServiceFeeVestingCode(contractTemplate.getServiceFeeVestingCode());
			contractTemplateOld.setServiceFeeVestingDuration(contractTemplate.getServiceFeeVestingDuration());
			contractTemplateOld.setExpAllowanceVestingCode(contractTemplate.getExpAllowanceVestingCode());
			contractTemplateOld.setExpAllowanceVestingDuration(contractTemplate.getExpAllowanceVestingDuration());
			contractTemplateOld.setAbcVestingCode(contractTemplate.getAbcVestingCode());
			contractTemplateOld.setAbcVestingDuration(contractTemplate.getAbcVestingDuration());
			contractTemplateOld.setAbcQualifier(contractTemplate.getAbcQualifier());
			contractTemplateOld.setAbcFactor(contractTemplate.getAbcFactor());
			contractTemplateOld.setAgentId(contractTemplate.getAgentId());
			contractTemplateOld.setContractType(contractTemplate.getContractType());
			contractTemplateOld.setEffectiveDate(contractTemplate.getEffectiveDate());
			oldContractList.add((ContractTemplateCopyObject) contractTemplateOld);
		}
	}

	private boolean isCascadingAllowed() throws BusinessObjectException {
		 boolean isCascadeAllowed = false;
		for (ContractTemplate contractTemplateOld : oldContractList) {
			if (contractTemplateOld.getAgentId().equalsIgnoreCase(contractTemplate.getAgentId())
					&& contractTemplateOld.getContractType().equalsIgnoreCase(contractTemplate.getContractType())) {
				if (!contractTemplateOld.getVestingRule().equalsIgnoreCase(contractTemplate.getVestingRule())) {
					contractTemplateUpdateObj.setVestingRuleInd("Y");
					isCascadeAllowed = true;
				}else{
					contractTemplateUpdateObj.setVestingRuleInd("N");
				}
				if (!contractTemplateOld.getCommissionVestingCode()
						.equalsIgnoreCase(contractTemplate.getCommissionVestingCode())) {
					contractTemplateUpdateObj.setCommVestCodeInd("Y");
					isCascadeAllowed = true;
				}else{
					contractTemplateUpdateObj.setCommVestCodeInd("N");
				}
				if (!String.valueOf(contractTemplateOld.getCommissionVestingDuration())
						.equalsIgnoreCase(String.valueOf(contractTemplate.getCommissionVestingDuration()))) {
					contractTemplateUpdateObj.setCommVestDurInd("Y");
					isCascadeAllowed = true;
				}else{
					contractTemplateUpdateObj.setCommVestDurInd("N");
				}
				if (!contractTemplateOld.getServiceFeeVestingCode()
						.equalsIgnoreCase(contractTemplate.getServiceFeeVestingCode())) {
					contractTemplateUpdateObj.setServFeeVestCdInd("Y");
					isCascadeAllowed = true;
				}else{
					contractTemplateUpdateObj.setServFeeVestCdInd("N");
				}
				if (!String.valueOf(contractTemplateOld.getServiceFeeVestingDuration())
						.equalsIgnoreCase(String.valueOf(contractTemplate.getServiceFeeVestingDuration()))) {
					contractTemplateUpdateObj.setServFeeVestDurInd("Y");
					isCascadeAllowed = true;
				}else{
					contractTemplateUpdateObj.setServFeeVestDurInd("N");
				}
				if (!contractTemplateOld.getExpAllowanceVestingCode()
						.equalsIgnoreCase(contractTemplate.getExpAllowanceVestingCode())) {
					contractTemplateUpdateObj.setExpAllowVestCdeInd("Y");
					isCascadeAllowed = true;
				}else{
					contractTemplateUpdateObj.setExpAllowVestCdeInd("N");
				}
				if (!String.valueOf(contractTemplateOld.getExpAllowanceVestingDuration())
						.equalsIgnoreCase(String.valueOf(contractTemplate.getExpAllowanceVestingDuration()))) {
					contractTemplateUpdateObj.setExpAllowVestDurInd("Y");
					isCascadeAllowed = true;
				}else{
					contractTemplateUpdateObj.setExpAllowVestDurInd("N");
				}
				if (!contractTemplateOld.getAbcVestingCode().equalsIgnoreCase(contractTemplate.getAbcVestingCode())) {
					contractTemplateUpdateObj.setAbcVestCodeInd("Y");
					isCascadeAllowed = true;
				}else{
					contractTemplateUpdateObj.setAbcVestCodeInd("N");
				}
				if (!String.valueOf(contractTemplateOld.getAbcVestingDuration())
						.equalsIgnoreCase(String.valueOf(contractTemplate.getAbcVestingDuration()))) {
					contractTemplateUpdateObj.setAbcVestDurInd("Y");
					isCascadeAllowed = true;
				}else{
					contractTemplateUpdateObj.setAbcVestDurInd("N");
				}
				if (!contractTemplateOld.getAbcQualifier().equalsIgnoreCase(contractTemplate.getAbcQualifier())) {
					contractTemplateUpdateObj.setAbcQualifierInd("Y");
					isCascadeAllowed = true;
				}else{
					contractTemplateUpdateObj.setAbcQualifierInd("N");
				}
				if (!String.valueOf(contractTemplateOld.getAbcFactor())
						.equalsIgnoreCase(String.valueOf(contractTemplate.getAbcFactor()))) {
					contractTemplateUpdateObj.setAbcFactorInd("Y");
					isCascadeAllowed = true;
				}else{
					contractTemplateUpdateObj.setAbcFactorInd("N");
				}
				
				if ((contractTemplate.getAbcQualifier().equals("N") || contractTemplate.getAbcQualifier().equals("I"))) {
					contractTemplateUpdateObj.setAbcFactor(new Long(0));
					contractTemplateUpdateObj.setAbcFactorInd("Y");
				}
			}
		}
		return isCascadeAllowed;
	}
	
	public void searchTypeChanged(ValueChangeEvent event) throws DataAccessException, BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		resetCounts();
		setSelectAll(false);
		if (aprAprPfContractAcrAddrModel != null && aprAprPfContractAcrAddrModel.size() > 0)
			aprAprPfContractAcrAddrModel.clear();
		if (event.getNewValue().equals("A")) {
			resetSearchCriteria();
			search();
			setFieldChangeInd(true);
		}
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null, "ContractProducerFilter");
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	private void resetSearchCriteria() {
		setProducerIdFrom("");
		setProducerIdTo("");
		setRegion("");
		setEffDateFrom(null);
		setEffDateTo(null);
		setPaymentMode("");
		setStatus("");
		setTypeOfContract(null);
		setProducerType("");
		setHierarchyLevel("");
		setOfficeId("");
	}
	private void resetCounts() {
		setTotalRecordCount(0l);
		setSelectedRecordCount(0l);
	}
	
	@SuppressWarnings("unchecked")
	public String search() throws DataAccessException, BusinessException {
		if (aprAprPfContractAcrAddrModel != null && aprAprPfContractAcrAddrModel.size() > 0)
			aprAprPfContractAcrAddrModel.clear();
		
		aprModelAddContractList.clear();
		resetCounts();
		setSelectAll(false);
		getAprAprPfContractAcrAddrModelTableComponent().setFirst(0);
		AprAprPfContractAcrAddrModel model = (AprAprPfContractAcrAddrModel) getBean("aprAprPfContractAcrAddrModel");
		model.setCompanyCode(((PPlusUserContext) getUserContext()).getCompanyCode());
		model.setTemplateId(((PPlusUserContext) getUserContext()).getCurrentAgentTemplate().getAgentId());

		if (searchType != null && !searchType.equalsIgnoreCase("A")) {

			if (validateSearch().equalsIgnoreCase("success")) {
				if (getProducerIdFrom() != null && !getProducerIdFrom().trim().isEmpty()) {
					model.setProducerIdFrom(DAOUtils.getJustifiedString(getProducerIdFrom().trim(), 10).toUpperCase());
				}
				if (getProducerIdTo() != null && !getProducerIdTo().trim().isEmpty()) {
					model.setProducerIdTo(DAOUtils.getJustifiedString(getProducerIdTo().trim(), 10).toUpperCase());
				}
				if (getEffDateFrom() != null && getEffDateTo() != null) {
					model.setEffectiveDteFrom(getEffDateFrom());
					model.setEffectiveDteTo(getEffDateTo());
				}
				if (getRegion() != null && !getRegion().trim().isEmpty()) {
					model.setRegion(getRegion());
				}
				if (getPaymentMode() != null && !getPaymentMode().trim().isEmpty()) {
					model.setPaymentMethod(getPaymentMode());
				}
				if (getStatus() != null && !getStatus().trim().isEmpty()) {
					model.setAgentStatus(getStatus());
				}
				if (getProducerType() != null && !getProducerType().trim().isEmpty()) {
					model.setProducerType(getProducerType());
				}
				if (getOfficeId() != null && !getOfficeId().trim().isEmpty()) {
					model.setOfficeId(DAOUtils.getJustifiedString(getOfficeId().trim(), 6).toUpperCase());
				}
				if (getContractType().getValue().toString() != null && !getContractType().getValue().toString().trim().isEmpty()) {
					model.setContractType(getContractType().getValue().toString());
				}
			} else {
				return "failure";
			}
		
		}
		try{	
			if (getFilterOperation().equalsIgnoreCase("ADD")) {
				Map<String,String> agentIdMapCtrtTypeMap = new HashMap<>();
				aprAprPfContractAcrAddrModel = getContractTemplateMaintenanceService()
						.getContractTemplateProducerAddFilterData((PPlusUserContext) getUserContext(), model);
				
				Map<String,String> agentIdMap = new HashMap<>();
				Iterator<AprAprPfContractAcrAddrModel> itr = aprAprPfContractAcrAddrModel.iterator();
				while (itr.hasNext()) {
					boolean isRemove = false;
					AprAprPfContractAcrAddrModel tempModel = itr.next();
					if (agentIdMap.get(tempModel.getProducerId()) == null) {
						agentIdMap.put(tempModel.getProducerId(), "");
					} else {
						isRemove = true;
					}
					if (getContractType().getValue().toString().equals(tempModel.getContractType())) {
						isRemove = true;
						agentIdMapCtrtTypeMap.put(tempModel.getProducerId(), tempModel.getContractType());
					}
					if (isRemove) {
						itr.remove();
					}
				}	
				
				itr = aprAprPfContractAcrAddrModel.iterator();
				while (itr.hasNext()) {
					AprAprPfContractAcrAddrModel updatedModel = itr.next();
					if (agentIdMapCtrtTypeMap.get(updatedModel.getProducerId()) != null) {
						itr.remove();
					}
				}
				
				itr = aprAprPfContractAcrAddrModel.iterator();
				while (itr.hasNext()) {
					AprAprPfContractAcrAddrModel angentModel = itr.next();
					if (agentIdMap.get(angentModel.getProducerId()) != null) {
						angentModel.setContractType("");
					}
				}	
					
			} else {
				if (getFilterOperation().equalsIgnoreCase("UPDATE")) {
					
					aprAprPfContractAcrAddrModel = getContractTemplateMaintenanceService()
							.getContractTemplateProducerFilterData((PPlusUserContext) getUserContext(), model);
					
					for (int i = 0; i < aprAprPfContractAcrAddrModel.size(); i++) {
						AprAprPfContractAcrAddrModel r = (AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModel
								.get(i);
						if (getContractType().getValue().toString().equalsIgnoreCase(r.getContractType().toString())) {
							aprModelAddContractList.add(r);
						}
					}
					aprAprPfContractAcrAddrModel.clear();
					aprAprPfContractAcrAddrModel.addAll(aprModelAddContractList);
				}
			}
		
		
			if (aprAprPfContractAcrAddrModel != null && aprAprPfContractAcrAddrModel.size() > 0) {
				totalRecordCount = Integer.valueOf(aprAprPfContractAcrAddrModel.size()).longValue();
			} else {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_record"));
			}
	    }catch (DataAccessException e)
		{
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
	return "success";
	}
	
	
	public void selectAllChanged(ValueChangeEvent event) throws BusinessObjectException {
		if (event.getPhaseId() == PhaseId.ANY_PHASE) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
		}

		if (event.getPhaseId() == PhaseId.UPDATE_MODEL_VALUES) {
			if (selectAllClicked != null && selectAllClicked.equals("Y")) {
				if (event.getNewValue() != null && !event.getNewValue().toString().trim().equals("")) {
					if (event.getNewValue().equals(true)) {
						for (int i = 0; i < aprAprPfContractAcrAddrModel.size(); i++) {
							AprAprPfContractAcrAddrModel model = (AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModel.get(i);
							model.setProducerSelected(true);
						}
						selectedRecordCount = Integer.valueOf(aprAprPfContractAcrAddrModel.size()).longValue();
					}
					if (event.getOldValue() != null && event.getOldValue().equals(true)
							&& event.getNewValue().equals(false)) {
						for (int i = 0; i < aprAprPfContractAcrAddrModel.size(); i++) {
							AprAprPfContractAcrAddrModel model = (AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModel.get(i);
							model.setProducerSelected(false);
						}
						selectedRecordCount = 0l;
					}
					selectAllClicked = null;
				}
			}
		}
	}
	
	public void producerSelected(ValueChangeEvent event) throws BusinessObjectException {

		if (event.getNewValue() != null && !event.getNewValue().toString().trim().equals("")) {
			if (event.getNewValue().equals(true))
				selectedRecordCount = selectedRecordCount + 1;

			if (event.getOldValue() != null && event.getOldValue().equals(true) && event.getNewValue().equals(false))
				selectedRecordCount = selectedRecordCount - 1;

			if (selectedRecordCount == totalRecordCount)
				setSelectAll(true);
			else
				setSelectAll(false);

		}
	}
	//=----
	private String validateSearch() {
		if ((getProducerIdFrom() == null || getProducerIdFrom().trim().equals("")) && getProducerIdTo() != null
				&& !getProducerIdTo().trim().equals("")) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_prod_id_from"));
			return "failure";
		}

		if ((getProducerIdFrom() != null && !getProducerIdFrom().trim().equals(""))
				&& (getProducerIdTo() == null || getProducerIdTo().trim().equals(""))) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_prod_id_to"));
			return "failure";
		}

		if ((getProducerIdFrom() != null && !getProducerIdFrom().trim().equals(""))
				&& (getProducerIdTo() != null && !getProducerIdTo().trim().equals(""))) {
			int compareProd = getProducerIdFrom().trim().compareToIgnoreCase(getProducerIdTo().trim());
			if (compareProd > 0) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("invalid_prod_num_range"));
				return "failure";
			}
		}

		if (getEffDateFrom() == null && getEffDateTo() != null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_eff_dte_from"));
			return "failure";
		}

		if (getEffDateTo() == null && getEffDateFrom() != null) {
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_eff_dte_to"));
			return "failure";
		}

		if (getEffDateTo() != null && getEffDateFrom() != null) {
			if (getEffDateTo().before(getEffDateFrom())) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("eff_dte_to_bef_frm"));
				return "failure";
			}
		}
		
		return "success";
	}
	
private ContractTemplateUpdate buildUpdateObjectBeforeSubmit() throws BusinessObjectException {
		
		List<Method> getterMethods = null;
		try {
			getterMethods = getSourceClassGetterMethods(contractTemplate);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		if (getterMethods != null && getterMethods.size() > 0) {
			for (Method method : getterMethods) {
				try {
					String propertyName = method.getName().replace("get", "");
					Class retType = method.getReturnType();
					Object valueReturned = method.invoke(contractTemplate, null);
			    	Method setterMethod = getDestinationObjectSetterMethod(propertyName, contractTemplateUpdateObj, retType);
				    setterMethod.invoke(contractTemplateUpdateObj, valueReturned);
			    } catch (Exception ex) {
			    	// ByPass any exception
			    }
			}
		}
		contractTemplateUpdateObj.setCascadeInd("D");
		return contractTemplateUpdateObj;
	}
	
	private List<Method> getSourceClassGetterMethods(Object sourceObject)
			throws NoSuchMethodException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
		Method[] allMethods = sourceObject.getClass().getMethods();
		List<Method> getterMethods = new ArrayList<Method>();
		for (Method m : allMethods) {
			if (m.getName().startsWith("get")) {
				getterMethods.add(m);
			}
		}
		return getterMethods;
	}
	
	private Method getDestinationObjectSetterMethod(String propertyName, Object destObject, Class parameterType) throws NoSuchMethodException {
		// Build setter method name
		StringBuffer buf = new StringBuffer("set");
		buf.append(Character.toUpperCase(propertyName.charAt(0)));
		buf.append(propertyName.substring(1));
		String setterMethodName = buf.toString();

		// Get a reference to the setter method
		return destObject.getClass().getMethod(setterMethodName, parameterType);
	}
	
	/**
	 * Returns the JSF UI component for the CascadingErrorRecord table.
	 * @return the JSF UI component for the CascadingErrorRecord table.
	 */
	@Override
	public CustomHtmlDataTable getCascadingErrorRecordTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("cascadingUpdateReportModalDialogForm:CascadingErrorRecord"); 
	}
	
	
	@Override
	public String generateExcelFileToExportAprAprPfContractAcrAddrModelData() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("ContractFilter");
		addColumnsInExcelSheet(sheet, 0);
		addRowsInExcelSheet(sheet, 1);
		try {
			OutputStream os = getOutputStreamToExportFile("application/ms-excel", "Contract Filter Data.xlsx");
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
		columnNames.add("Producer ID");
		columnNames.add("Producer Name");
		columnNames.add("Tax ID");
		columnNames.add("Producer Effective Date");
		columnNames.add("Producer Status");
		columnNames.add("Producer Type");
		columnNames.add("Office ID");
		columnNames.add("Contract Type");
		columnNames.add("Profile");
		columnNames.add("Hierarchy Level");
		columnNames.add("State Code");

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

		@SuppressWarnings("unchecked")
		List<AprAprPfContractAcrAddrModel> aprAprPfContractAcrAddrModelList = getAprAprPfContractAcrAddrModel();
		Row row = null;
		Cell cell = null;
		for (int i = 0; i < aprAprPfContractAcrAddrModelList.size(); i++) {
			if(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).isProducerSelected() == true){
				int colNum = 0;
				row = sheet.createRow(rowNum++);
				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getProducerId());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getProducerName());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getTaxId());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(DateHelper.toFormattedString(aprAprPfContractAcrAddrModelList.get(i).getEffectiveDte()));

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "StatusCode", aprAprPfContractAcrAddrModelList.get(i).getAgentStatus()).toUpperCase());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(SelectHelper.getDisplayValue(getUserContext(), "AgentType", aprAprPfContractAcrAddrModelList.get(i).getProducerType()).toUpperCase());

				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getOfficeId());
				
				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getContractType());
				
				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getProfile());
				if(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getHierarchyLevel() != null ){
				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getHierarchyLevel());
				}else{
					cell = row.createCell(colNum++);
					cell.setCellType(CellType.STRING);
					cell.setCellValue("");
				}
				cell = row.createCell(colNum++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(((AprAprPfContractAcrAddrModel) aprAprPfContractAcrAddrModelList.get(i)).getStateCode());


			}
		}
	}
}
