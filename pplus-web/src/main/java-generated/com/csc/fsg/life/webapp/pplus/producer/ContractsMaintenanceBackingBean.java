package com.csc.fsg.life.webapp.pplus.producer;

import java.util.*;
import java.text.DecimalFormat;
import jakarta.faces.component.*;
import jakarta.faces.component.html.*;
import jakarta.faces.event.*;
import jakarta.faces.event.ActionEvent;
import jakarta.faces.model.*;

// logging
import org.apache.commons.logging.Log; 
import org.apache.commons.logging.LogFactory;

// security
import com.csc.fsg.life.security.authorization.permissions.*;
import com.csc.fsg.life.security.authorization.resourceidentity.*;
import com.csc.fsg.life.webapp.security.authorization.AuthorizationLevel;

// utilities
import com.csc.fsg.life.webapp.util.SelectHelper;
import com.csc.fsg.life.webapp.util.SortHelper;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.CustomHtmlDataTable;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.webapp.pplus.common.*;

// business objects
import com.csc.fsg.life.pplus.arch.bo.Contracts;
import com.csc.fsg.life.pplus.arch.bo.ContractModel;



// business services
import com.csc.fsg.life.pplus.arch.service.ContractsMaintenanceService;

/**
 * Basic backing bean for the ContractsMaintenance event.
 */
@SuppressWarnings("unused")
public class ContractsMaintenanceBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ContractsMaintenance";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** Contracts Business Object. */
	protected Contracts contracts;
	
	/** List supporting table for object ContractModel. */
	protected List contractModel = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property contractType. */
	protected SelectItem contractType;

	
	/** Presentation only field for property abcFactor1. */
	protected String abcFactor1;

	
	/** Presentation only field for property abcFactor. */
	protected String abcFactor;

	
	/** Presentation only field for property commissionVestingDuration. */
	protected String commissionVestingDuration;

	
	/** Presentation only field for property serviceFeeVestingDuration. */
	protected String serviceFeeVestingDuration;

	
	/** Presentation only field for property expAllowanceVestingDuration. */
	protected String expAllowanceVestingDuration;

	
	/** Presentation only field for property abcVestingDuration. */
	protected String abcVestingDuration;

	

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException
	{
		if (isInitialized())
			return;

		super.init();
		submitAuthority = checkAuthority();
		
		contracts = (Contracts)initObject(contracts, Contracts.class);

		
		// Presentation only default values
		abcFactor1 = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		abcFactor = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		commissionVestingDuration = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		serviceFeeVestingDuration = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		expAllowanceVestingDuration = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		abcVestingDuration = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		setInitialized(true);	
	}

	/**
	 * Gets the ContractsMaintenanceService business service.
	 * @return The service.
	 */
	public ContractsMaintenanceService getContractsMaintenanceService() {
		return (ContractsMaintenanceService)getService("contractsMaintenanceService");
	}

	/**
	 * Returns the Contracts business object.
	 * @return the Contracts business object.
	 * @see #setContracts
	 */
	public Contracts getContracts() {
		return contracts;
	}
	
	/**
	 * Sets the Contracts business object.
	 * @param contracts the new value for the Contracts business object.
	 * @see #getContracts
	 */
	public void setContracts(Contracts contracts) {
		this.contracts = contracts;
	}

	/**
	 * Returns the list of ContractModel objects. 
	 * @return the list of ContractModel objects. 
	 */
	public List getContractModel() {
		return contractModel;
	}


	/**
	 * Returns the Operation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Operation presentation only field.
	 * @see #setOperation
	 */
	public String getOperation()
	{
		return operation;
	}
		
	/**
	 * Sets the Operation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Operation presentation only field.
	 * @see #getOperation
	 */
	public void setOperation(String value) {
		operation = value;
	}

	/**
	 * Returns the ContractType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ContractType presentation only field.
	 * @see #setContractType
	 */
	public SelectItem getContractType()
	{
		return contractType;
	}
		
	/**
	 * Sets the ContractType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ContractType presentation only field.
	 * @see #getContractType
	 */
	public void setContractType(SelectItem value) {
		contractType = value;
	}

	/**
	 * Returns the AbcFactor1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AbcFactor1 presentation only field.
	 * @see #setAbcFactor1
	 */
	public String getAbcFactor1()
	{
		return abcFactor1;
	}
		
	/**
	 * Sets the AbcFactor1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AbcFactor1 presentation only field.
	 * @see #getAbcFactor1
	 */
	public void setAbcFactor1(String value) {
		abcFactor1 = value;
	}

	/**
	 * Returns the AbcFactor presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AbcFactor presentation only field.
	 * @see #setAbcFactor
	 */
	public String getAbcFactor()
	{
		return abcFactor;
	}
		
	/**
	 * Sets the AbcFactor presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AbcFactor presentation only field.
	 * @see #getAbcFactor
	 */
	public void setAbcFactor(String value) {
		abcFactor = value;
	}

	/**
	 * Returns the CommissionVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionVestingDuration presentation only field.
	 * @see #setCommissionVestingDuration
	 */
	public String getCommissionVestingDuration()
	{
		return commissionVestingDuration;
	}
		
	/**
	 * Sets the CommissionVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionVestingDuration presentation only field.
	 * @see #getCommissionVestingDuration
	 */
	public void setCommissionVestingDuration(String value) {
		commissionVestingDuration = value;
	}

	/**
	 * Returns the ServiceFeeVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServiceFeeVestingDuration presentation only field.
	 * @see #setServiceFeeVestingDuration
	 */
	public String getServiceFeeVestingDuration()
	{
		return serviceFeeVestingDuration;
	}
		
	/**
	 * Sets the ServiceFeeVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServiceFeeVestingDuration presentation only field.
	 * @see #getServiceFeeVestingDuration
	 */
	public void setServiceFeeVestingDuration(String value) {
		serviceFeeVestingDuration = value;
	}

	/**
	 * Returns the ExpAllowanceVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ExpAllowanceVestingDuration presentation only field.
	 * @see #setExpAllowanceVestingDuration
	 */
	public String getExpAllowanceVestingDuration()
	{
		return expAllowanceVestingDuration;
	}
		
	/**
	 * Sets the ExpAllowanceVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ExpAllowanceVestingDuration presentation only field.
	 * @see #getExpAllowanceVestingDuration
	 */
	public void setExpAllowanceVestingDuration(String value) {
		expAllowanceVestingDuration = value;
	}

	/**
	 * Returns the AbcVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AbcVestingDuration presentation only field.
	 * @see #setAbcVestingDuration
	 */
	public String getAbcVestingDuration()
	{
		return abcVestingDuration;
	}
		
	/**
	 * Sets the AbcVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AbcVestingDuration presentation only field.
	 * @see #getAbcVestingDuration
	 */
	public void setAbcVestingDuration(String value) {
		abcVestingDuration = value;
	}



    /**
	 * Returns the JSF UI component for the ContractModel table.
	 * @return the JSF UI component for the ContractModel table.
	 */
	public CustomHtmlDataTable getContractModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ContractModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getContractModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for contractModel table.
	 */
	private String contractModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ContractModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setContractModelSelectedRows
	 */
		public String getContractModelSelectedRows() {
		return contractModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void contractModelClearSelectedRows(ActionEvent e) {
		//contractModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ContractModel table. 
	 * @param value the new selected rows.
	 * @see #getContractModelSelectedRows
	 */
	public void setContractModelSelectedRows(String value) {
		contractModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table contractModel.
	 * @return the selected object from table contractModel.
	 */
	protected ContractModel getContractModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getContractModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ContractModel) contractModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int contractModelDataScrollerPage = 1;
    
    public int getContractModelDataScrollerPage() {
    	return contractModelDataScrollerPage;
    }
    
    public void setContractModelDataScrollerPage(int page) {
    	this.contractModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void contractModelDataClearSelectedPage() {
    	contractModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the ContractModelDataScroller to the last page.
     */
    public void setContractModelDataScrollerToLastPage()
    {
    	getContractModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for contractModel table.
	 */
	protected SortHelper contractModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ContractModel table.
	 * @return the SortHelper object for the ContractModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getContractModelSorter() {
		return contractModelSorter;
	}
	
    /**
	 * Data model for contractModel table.
	 */
	protected List contractModelTableModel = null;

    /**
	 * Returns the data model for the contractModel table.
	 * @return the data model for the contractModel table.
	 */
	public List getContractModelTableModel()
	{	
		List valuesBO = getContractModel();

		// Build a new list so sorting doesn't affect business object.
		contractModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			contractModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		contractModelSorter.sort(contractModelTableModel);

		return contractModelTableModel;
	}
	

	/**
	 * Build list of choices for contractModelVestingRule.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractModelVestingRuleOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), ContractModel.class, "vestingRule");
	}
	/**
	 * Build list of choices for contractsStatusCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractsStatusCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContracts(), "statusCode", getContracts().getStatusCode());
	}
	/**
	 * Build list of choices for contractsAbcQualifier.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractsAbcQualifierOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContracts(), "abcQualifier", getContracts().getAbcQualifier());
	}
	/**
	 * Build list of choices for abcFactor1.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAbcFactor1Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Number1Through99");
	}
	/**
	 * Build list of choices for abcFactor.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAbcFactorOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Number1Through99");
	}
	/**
	 * Build list of choices for contractsVestingRule.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractsVestingRuleOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContracts(), "vestingRule", getContracts().getVestingRule());
	}
	/**
	 * Build list of choices for contractsCommissionVestingCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractsCommissionVestingCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContracts(), "commissionVestingCode", getContracts().getCommissionVestingCode());
	}
	/**
	 * Build list of choices for commissionVestingDuration.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCommissionVestingDurationOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Number1Through99");
	}
	/**
	 * Build list of choices for contractsServiceFeeVestingCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractsServiceFeeVestingCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContracts(), "serviceFeeVestingCode", getContracts().getServiceFeeVestingCode());
	}
	/**
	 * Build list of choices for serviceFeeVestingDuration.
	 * @return the list of choices.
	 */
	public List<SelectItem> getServiceFeeVestingDurationOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Number1Through99");
	}
	/**
	 * Build list of choices for contractsExpAllowanceVestingCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractsExpAllowanceVestingCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContracts(), "expAllowanceVestingCode", getContracts().getExpAllowanceVestingCode());
	}
	/**
	 * Build list of choices for expAllowanceVestingDuration.
	 * @return the list of choices.
	 */
	public List<SelectItem> getExpAllowanceVestingDurationOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Number1Through99");
	}
	/**
	 * Build list of choices for contractsAbcVestingCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractsAbcVestingCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContracts(), "abcVestingCode", getContracts().getAbcVestingCode());
	}
	/**
	 * Build list of choices for abcVestingDuration.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAbcVestingDurationOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Number1Through99");
	}
	/**
	 * Get a list of suggestions for contractType.
	 * <p>
	 * This method should be overridden in a subclass, in order to provide 
	 * the actual data.
	 *
	 * @param partialInput
	 *        The partial input accumulated in the text control associated with 
	 *        the suggestion box, from which this method call is originating.
	 *
	 * @return The list of items used to populate the suggestion box
	 *         associated with contractType.   
	 */
	public List<SelectItem> getContractTypeSuggestions(String partialInput) {
		return new ArrayList<SelectItem>();
	}


	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the submit button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isSubmitRendered() {	return !isSuccessful(); }

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the delete button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isDeleteRendered() {	return !isSuccessful(); }
	
    

    /**
	 * Returns Use Case ID used for security for this use case.
	 * @return Use Case ID used for security for this use case.
	 */
	@Override
	public String getUseCaseId() {
		return USE_CASE_ID;
	}

    /**
	 * Returns the business event type for this event.
	 * @return the business event type for this event.
	 */
	@Override
	public String getBusinessEventType() {
		return BUSINESS_EVENT_TYPE;
	}
	
}