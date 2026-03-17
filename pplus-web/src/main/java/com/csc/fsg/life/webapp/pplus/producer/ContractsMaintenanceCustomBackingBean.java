package com.csc.fsg.life.webapp.pplus.producer;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.model.SelectItem;

import org.springframework.beans.support.MutableSortDefinition;
import org.springframework.beans.support.PropertyComparator;
import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.ContractModel;
import com.csc.fsg.life.pplus.arch.bo.Contracts;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;
import java.util.GregorianCalendar;
import java.util.Calendar;

/* Modifications: T0180, T0202, T0199, ENH1267, PPLUSDEV-7213, PPLUSDEV-8004, ENH1517 */

public class ContractsMaintenanceCustomBackingBean 
	extends ContractsMaintenanceBackingBean
{
	private static final String OPERATION_INQUIRY = "INQUIRY";
	private static final String OPERATION_ADD = "ADD";
	private static final String OPERATION_UPDATE = "UPDATE";
	
	private FacesErrorUtil errorUtil = null;
	
	/**
	 * Constructor.
	 */
	public ContractsMaintenanceCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ContractsMaintenanceCustom");
	}
	
	private String result;
	private String cpyCde;
	private String agentId;
	
	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 *             If there is an exception during initialization.
	 */
	@Override
	public void init()
		throws BusinessException
	{
		// Call framework first.
		super.init();
		PPlusUserContext context = (PPlusUserContext)getUserContext();
		Producer prodObj = context.getCurrentProducer();
		cpyCde = prodObj.getCompanyCode();
		agentId = prodObj.getProducerId();
		
		if (operation == null)
			setOperation(OPERATION_INQUIRY);
		
		if (getOperation().equalsIgnoreCase(OPERATION_INQUIRY))
			fetchContracts();
	}
	
	/**
	 * Fetching contract records to populate the Contract index.
	 * 
	 * @return String indicating if the fetch is successful or not.
	 * @throws BusinessObjectException
	 */
	private String fetchContracts() throws BusinessObjectException {
		try {
			
			ContractModel contModel = (ContractModel)getBean("contractModel");
			contModel.init(getUserContext());
			contModel.setCompanyCode(cpyCde);
			contModel.setAgentId(agentId);
			contractModel=getContractsMaintenanceService().selectListFromCONTRACT(getUserContext(), contModel);
		}
		catch (DataAccessException e) {
            if (e.getCause() instanceof SQLException) {
                String sqlState = ((SQLException) e.getCause()).getSQLState();
                FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
            } else {
                e.printStackTrace();
                FacesUtils.addInfoMessage("Error ocurred while processing: " + e.getMessage());
            }
		}
		catch (Exception e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		} finally {
			if (contracts == null) {
				contracts = (Contracts) getBean("contracts");
				contracts.init(getUserContext());
			}
		}
		return "success";
	}

	/**
	 * Populate the fields corresponding to the record selected from the
	 * Contract index.
	 * 
	 * @param ContractModel
	 * @return String indicating if the fetch is successful or not.
	 */
	private String fetchContract(ContractModel contMod) {
		try{
			ServiceParam param = buildServiceParam();
			
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(cpyCde);
			inquiryRequest.setAgentId(agentId);
			inquiryRequest.setContractType(contMod.getContractType());
			inquiryRequest.setPplusTermDate(contMod.getTerminationDte());
			
			contracts =(Contracts)getContractsMaintenanceService().inquireContract(param, inquiryRequest);
			
			if (contracts != null) {
		
				if (contracts.getStatusCode() != null && contracts.getStatusCode().equalsIgnoreCase("A")) {
				    contracts.setTerminationDate(null);
				} else {
				    if (contracts.getTerminationDate() != null) {
				        contracts.setNewTermDate(contracts.getTerminationDate());
				    } else {
				        contracts.setNewTermDate(null); 
				    }
				}
				
				if (contracts.getAbcQualifier().equalsIgnoreCase("P")) {
					setAbcFactor1("");
					if (contracts.getAbcFactor() == 0)
						setAbcFactor("");
					else if (contracts.getAbcFactor() < 10)
						setAbcFactor("0" + contracts.getAbcFactor().toString());
					else
						setAbcFactor(contracts.getAbcFactor().toString());
				} else if (contracts.getAbcQualifier().equalsIgnoreCase("C")) {
					setAbcFactor("");
					if (contracts.getAbcFactor() == 0)
						setAbcFactor1("");
					else if (contracts.getAbcFactor() < 10)
						setAbcFactor1("0" + contracts.getAbcFactor().toString());
					else
						setAbcFactor1(contracts.getAbcFactor().toString());
				}

				if (contracts.getCommissionVestingDuration() == 0)
					setCommissionVestingDuration("");
				else if (contracts.getCommissionVestingDuration() < 10)
					setCommissionVestingDuration("0" + contracts.getCommissionVestingDuration().toString());
				else
					setCommissionVestingDuration(contracts.getCommissionVestingDuration().toString());

				if (contracts.getServiceFeeVestingDuration() == 0)
					setServiceFeeVestingDuration("");
				else if (contracts.getServiceFeeVestingDuration() < 10)
					setServiceFeeVestingDuration("0" + contracts.getServiceFeeVestingDuration().toString());
				else
					setServiceFeeVestingDuration(contracts.getServiceFeeVestingDuration().toString());

				if (contracts.getExpAllowanceVestingDuration() == 0)
					setExpAllowanceVestingDuration("");
				else if (contracts.getExpAllowanceVestingDuration() < 10)
					setExpAllowanceVestingDuration("0" + contracts.getExpAllowanceVestingDuration().toString());
				else
					setExpAllowanceVestingDuration(contracts.getExpAllowanceVestingDuration().toString());

				if (contracts.getAbcVestingDuration() == 0)
					setAbcVestingDuration("");
				else if (contracts.getAbcVestingDuration() < 10)
					setAbcVestingDuration("0" + contracts.getAbcVestingDuration().toString());
				else
					setAbcVestingDuration(contracts.getAbcVestingDuration().toString());

				if (contracts.getTemplateId() != null && !contracts.getTemplateId().trim().equals("")) {
					AprModel request = (AprModel) getBean("aprModel");
					request.setCompanyCode(getUserContext().getCompanyCode());
					request.setAgentId(DAOUtils.getJustifiedString(contracts.getTemplateId().trim(), 10));
					AprModel apr = getContractsMaintenanceService().inquireTemplateNameFromAPR(request, getUserContext());
				}
			}
		}
		catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch (Exception e) {
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		}
		return "success";
	}
	
	/**
	 * Respond to a click on the <em>Submit</em> button.
	 * 
	 * Invoke the business service to perform the add or update transaction.
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws BusinessException 
	 */
	public String processSubmit() throws BusinessObjectException {
		
		if (contractType == null)
			contracts.setContractType("");
		else
			contracts.setContractType(contractType.getValue().toString());
		
		result = validate();
		if (result.equalsIgnoreCase("success")) {
			contracts.setLastChangeDate(new Date(System.currentTimeMillis()));
			contracts.setLastChangeOperator(getUserContext().getUserId8());
			if(contracts.getAbcQualifier().equals("N") || contracts.getAbcQualifier().equals("I")){
				contracts.setAbcFactor(new Long(0));
			}
			if (getContractModelSelectedObject() != null) { // update
				result = update();
			} else {										//add
				contracts.setCompanyCode(cpyCde);
				contracts.setTemplateInd("N");
				contracts.setAgentId(agentId);
				result = add();
			}
			if (result.equalsIgnoreCase("success"))
				FacesUtils.resetManagedBean("ContractsMaintenanceBackingBean");
		}
		return result;
	}
	
	/**
	 * Validates form input data.
	 * 
	 * @return String indicating if the validation is successful or not.
	 * @throws BusinessObjectException 
	 */
	private String validate() throws BusinessObjectException {
		
		if (contracts.getContractType().trim().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage("contractsContractType", errorUtil.getMessage("no_contract_type"));
			return "failure";
		}
		
		if (getOperation().equalsIgnoreCase(OPERATION_ADD)) {
			if (!isContractTypeValid(contracts.getContractType()))
				FacesUtils.addErrorMessage("contractsContractType", errorUtil.getMessage("invalid_contract_type"));
			
			//Validation for Duplicate Contracts
			if(contracts.getContractType()!=null) {
				for(int i=0;i<contractModel.size();i++){
					ContractModel contract = (ContractModel)contractModel.get(i);
					if(contracts.getContractType().equalsIgnoreCase(contract.getContractType())){
						FacesUtils.addErrorMessage("contractsContractType",errorUtil.getMessage("C126"));
						break;
					}
				}
			}
			
			//Termination not allowed when adding a contract
			if(contracts.getStatusCode().equalsIgnoreCase("T")){
				FacesUtils.addErrorMessage("contractsStatusCode",errorUtil.getMessage("term_invalid_for_add"));
			}
			
			contracts.setTerminationDate(null);
		}
		
		if (contracts.getEffectiveDate() == null) {
			FacesUtils.addErrorMessage("contractsEffectiveDate",errorUtil.getMessage("invalid_eff_dte"));
		}
		
		if (contracts.getVestingRule() != null && contracts.getVestingRule().trim().equals("")) {
			FacesUtils.addErrorMessage("contractsVestingRule",errorUtil.getMessage("invalid_comm_vesting_rule"));
		}
		
		//Validation for Commission Vesting Duration
		if (contracts.getCommissionVestingCode()!=null && !contracts.getCommissionVestingCode().trim().equals("") 
	    &&  !contracts.getCommissionVestingCode().equalsIgnoreCase("N")
	    &&  getCommissionVestingDuration()!= null && getCommissionVestingDuration().trim().equals("")) {
			FacesUtils.addErrorMessage("commissionVestingDuration",errorUtil.getMessage("invalid_comm_vesting_dur"));
	    }

		//Validation for Service Fee Vesting Duration
	    if (contracts.getServiceFeeVestingCode()!= null && !contracts.getServiceFeeVestingCode().trim().equals("")
	    &&  !contracts.getServiceFeeVestingCode().equalsIgnoreCase("N")
	    && getServiceFeeVestingDuration()!= null && getServiceFeeVestingDuration().trim().equals("")) {
			FacesUtils.addErrorMessage("serviceFeeVestingDuration",errorUtil.getMessage("invalid_ser_fee"));
	    }

		//Validation for Expense Allowance Vesting Duration
	    if (contracts.getExpAllowanceVestingCode()!= null && !contracts.getExpAllowanceVestingCode().trim().equals("")
	    &&  !contracts.getExpAllowanceVestingCode().equalsIgnoreCase("N")
	    && getExpAllowanceVestingDuration()!= null && getExpAllowanceVestingDuration().trim().equals("")) {
			FacesUtils.addErrorMessage("expAllowanceVestingDuration",errorUtil.getMessage("invalid_exp_allowance"));
	    }

		//Validation for ABC Vesting Duration
	    if (contracts.getAbcVestingCode()!= null && !contracts.getAbcVestingCode().trim().equals("")
	    &&  !contracts.getAbcVestingCode().equalsIgnoreCase("N")
	    && getAbcVestingDuration()!= null && getAbcVestingDuration().trim().equals("")) {
			FacesUtils.addErrorMessage("abcVestingDuration",errorUtil.getMessage("invalid_abc"));
	    }

	    if(FacesUtils.hasErrorMessages())
			return "failure";
	    
	    
        if(contracts.getStatusCode().equalsIgnoreCase("T")){		//In the case of update
			
			if(contracts.getNewTermDate()==null){
				FacesUtils.addErrorMessage("contractsNewTermDate",errorUtil.getMessage("invalid_term_dte"));
				return "failure";
			}
			
			Date date = new Date();
			Calendar cal = GregorianCalendar.getInstance();
			cal.setTime(date);
			cal.add(Calendar.DATE, 30);
			date = cal.getTime();

			if(contracts.getNewTermDate().after(date)){
				FacesUtils.addErrorMessage("contractsNewTermDate",errorUtil.getMessage("C079"));
				return "failure";
			}
		}
        
		if (contracts.getAbcQualifier().equalsIgnoreCase("C")) {
			if (getAbcFactor1().trim().length() == 0) {
				FacesUtils.addErrorMessage("abcFactor1",errorUtil.getMessage("invalid_abc_factor"));
				return "failure";
			} else
				contracts.setAbcFactor(Long.valueOf(getAbcFactor1()));
		}

		if (contracts.getAbcQualifier().equalsIgnoreCase("P"))
			if (getAbcFactor().trim().equals("")) {
				FacesUtils.addErrorMessage("abcFactor",errorUtil.getMessage("invalid_abc_factor"));
				return "failure";
			} else
				contracts.setAbcFactor(Long.valueOf(getAbcFactor()));

	    if (contracts.getCommissionVestingCode() == null || contracts.getCommissionVestingCode().trim().equals("")) {
	    	contracts.setCommissionVestingCode("N");
	    }	    
	    
	    if (contracts.getServiceFeeVestingCode() == null || contracts.getServiceFeeVestingCode().trim().equals("")) {
	    	contracts.setServiceFeeVestingCode("N");
	    }
	    
	    if (contracts.getExpAllowanceVestingCode() == null || contracts.getExpAllowanceVestingCode().trim().equals("")) {
	    	contracts.setExpAllowanceVestingCode("N");
	    }	    
	    
	    if(contracts.getAbcVestingCode() == null || contracts.getAbcVestingCode().trim().equals("")){
	    	contracts.setAbcVestingCode("N");
	    }
	    
	    if (contracts.getCommissionVestingCode().equalsIgnoreCase("N")) {
	    	contracts.setCommissionVestingDuration(new Long("00"));
	    } else
	    	contracts.setCommissionVestingDuration(Long.valueOf(getCommissionVestingDuration()));

	    if (contracts.getServiceFeeVestingCode().equalsIgnoreCase("N")) {
	    	contracts.setServiceFeeVestingDuration(new Long("00"));
	    } else {
	    	contracts.setServiceFeeVestingDuration(Long.valueOf(getServiceFeeVestingDuration()));
	    }

	    if (contracts.getExpAllowanceVestingCode().equalsIgnoreCase("N")) {
	    	contracts.setExpAllowanceVestingDuration(new Long("00"));
	    } else
	    	contracts.setExpAllowanceVestingDuration(Long.valueOf(getExpAllowanceVestingDuration()));

	    if (contracts.getAbcVestingCode().equalsIgnoreCase("N")) {
	    	contracts.setAbcVestingDuration(new Long("00"));
	    } else
	    	contracts.setAbcVestingDuration(Long.valueOf(getAbcVestingDuration()));
	    
	    if (contracts.getTerminationDate() != null
                &&  contracts.getNewTermDate() != null

                &&  contracts.getTerminationDate().compareTo(contracts.getNewTermDate()) == 0)

        	contracts.setNewTermDate(null);
	    
	    return "success";
	}
	
	/**
	 * Respond to a click on the <em>Delete</em> button.
	 * 
	 * Invoke the business service to perform the delete transaction.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processDelete() {
		fetchContract(getContractModelSelectedObject());
		result = delete();
		if(result.equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("ContractsMaintenanceBackingBean");
		return result;
	}

	/**
	 * Value Change Event for the Row clicked by user.
	 * 
	 * @param ValueChangeEvent
	 * @throws ServiceManagerException
	 * @throws BusinessException
	 */
	public void contractModelSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		if (event.getNewValue() != null && !event.getNewValue().toString().equals("")) {
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}
			
			if (getContractModelSelectedObject() != null) {
				fetchContract(getContractModelSelectedObject());
				
				// Set the value of the selected contract type
				SelectItem selectedContractTypeItem =  new SelectItem();
				selectedContractTypeItem.setValue(contracts.getContractType());
				setContractType(selectedContractTypeItem);
				
			}
			
			setOperation(OPERATION_UPDATE);
			FacesContext
					.getCurrentInstance()
					.getApplication()
					.getNavigationHandler()
					.handleNavigation(FacesContext.getCurrentInstance(), null, "CONTRACTS");
			FacesContext.getCurrentInstance().renderResponse();
		}
	}

	/**
	 * A flag indicating whether the <em>Add Contract</em> button should be
	 * disabled.
	 * 
	 * @return boolean true if operation is 'OPERATION_ADD' else false.
	 */
	public boolean isAddButtonDisabled() {
		return (operation != null && operation.equals(OPERATION_ADD));  
	}
	

	/**
	 * Respond to a click on the <em>Add Contract</em> button.
	 * 
	 * @return String literal used for JSF navigation.
	 * @throws BusinessObjectException
	 */
	public String processAdd() throws BusinessObjectException {
		contracts = (Contracts)getBean("contracts");
		contracts.init(getUserContext());
		setContractType(null);
		setAbcFactor("");
		setAbcFactor1("");
		setAbcVestingDuration("");
		setCommissionVestingDuration("");
		setExpAllowanceVestingDuration("");
		setServiceFeeVestingDuration("");
		setContractModelSelectedRows("");
		setOperation(OPERATION_ADD);
		
		if(getContractModelSelectedObject()==null) {
			contracts.setAbcQualifier("N");
		}
		return "CONTRACTS";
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
 			
			getContractsMaintenanceService().add(param, contracts);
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
 			
			getContractsMaintenanceService().update(param, contracts);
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
			getContractsMaintenanceService().delete(param, contracts);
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
	 * Respond to a click on the <em>Cancel</em> button.
	 * 
	 * Cancel any changes and reset the page to its initial state.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("ContractsMaintenanceBackingBean");
		return "CONTRACTS";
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
	public List<SelectItem> getContractTypeSuggestions(String partialInput) {
		
		List<SelectItem> visibleOptions = new ArrayList<SelectItem>();
		String input = (String) partialInput;
		
		if (StringUtils.hasText(input)) {
			List<SelectItem> allOptions = getAllContractTypeOptions();
			if (input.matches("^[\\*]+$")) {
				visibleOptions.addAll(allOptions);
			}
			else {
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
	private boolean isContractTypeValid(String contractType) {
		List<SelectItem> allOptions = getAllContractTypeOptions();
		for (SelectItem option : allOptions)
			if (option.getValue().equals(contractType))
				return true;
		
		return false;
	}
	
	/**
	 * @return A list of all valid contract types, as defined in AVM.
	 */
	private List<SelectItem> getAllContractTypeOptions() {
		List<SelectItem> allOptions = SelectHelper.setUpSelectItem(getUserContext(), "ContractTypeCode");
		return allOptions;
	}
	
	/**
	 * A flag indicating whether the <em>Contract Type</em> field should be
	 * disabled.
	 * 
	 * @return boolean true if operation is 'OPERATION_UPDATE' or 'OPERATION_INQUIRY' else false.
	 */
	public boolean isDisableContractType() {
		return (operation != null && (operation.equals(OPERATION_UPDATE) || operation.equals(OPERATION_INQUIRY)));  
	}
}
