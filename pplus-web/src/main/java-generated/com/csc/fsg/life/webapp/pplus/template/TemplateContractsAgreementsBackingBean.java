package com.csc.fsg.life.webapp.pplus.template;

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
import com.csc.fsg.life.pplus.arch.bo.ContractCustom;
import com.csc.fsg.life.pplus.arch.bo.AgreementCustom;




/**
 * Basic backing bean for the TemplateContractsAgreements event.
 */
@SuppressWarnings("unused")
public class TemplateContractsAgreementsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "TemplateContractsAgreements";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object ContractCustom. */
	protected List contractCustom = new ArrayList();

	/** List supporting table for object AgreementCustom. */
	protected List agreementCustom = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property templateId. */
	protected String templateId;

	
	/** Presentation only field for property templateName. */
	protected String templateName;

	
	/** Presentation only field for property contractsSelected. */
	protected boolean contractsSelected;

	
	/** Presentation only field for property agreementsSelected. */
	protected boolean agreementsSelected;

	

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
		

		setInitialized(true);	
	}


	/**
	 * Returns the list of ContractCustom objects. 
	 * @return the list of ContractCustom objects. 
	 */
	public List getContractCustom() {
		return contractCustom;
	}

	/**
	 * Returns the list of AgreementCustom objects. 
	 * @return the list of AgreementCustom objects. 
	 */
	public List getAgreementCustom() {
		return agreementCustom;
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
	 * Returns the TemplateId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TemplateId presentation only field.
	 * @see #setTemplateId
	 */
	public String getTemplateId()
	{
		return templateId;
	}
		
	/**
	 * Sets the TemplateId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TemplateId presentation only field.
	 * @see #getTemplateId
	 */
	public void setTemplateId(String value) {
		templateId = value;
	}

	/**
	 * Returns the TemplateName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TemplateName presentation only field.
	 * @see #setTemplateName
	 */
	public String getTemplateName()
	{
		return templateName;
	}
		
	/**
	 * Sets the TemplateName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TemplateName presentation only field.
	 * @see #getTemplateName
	 */
	public void setTemplateName(String value) {
		templateName = value;
	}

	/**
	 * Returns the ContractsSelected presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ContractsSelected presentation only field.
	 * @see #setContractsSelected
	 */
	public boolean getContractsSelected()
	{
		return contractsSelected;
	}
		
	/**
	 * Sets the ContractsSelected presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ContractsSelected presentation only field.
	 * @see #getContractsSelected
	 */
	public void setContractsSelected(boolean value) {
		contractsSelected = value;
	}

	/**
	 * Returns the AgreementsSelected presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgreementsSelected presentation only field.
	 * @see #setAgreementsSelected
	 */
	public boolean getAgreementsSelected()
	{
		return agreementsSelected;
	}
		
	/**
	 * Sets the AgreementsSelected presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgreementsSelected presentation only field.
	 * @see #getAgreementsSelected
	 */
	public void setAgreementsSelected(boolean value) {
		agreementsSelected = value;
	}



    /**
	 * Returns the JSF UI component for the ContractCustom table.
	 * @return the JSF UI component for the ContractCustom table.
	 */
	public CustomHtmlDataTable getContractCustomTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ContractCustom"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getContractCustomColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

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
	 * Selected rows for contractCustom table.
	 */
	private String contractCustomSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ContractCustom table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setContractCustomSelectedRows
	 */
		public String getContractCustomSelectedRows() {
		return contractCustomSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void contractCustomClearSelectedRows(ActionEvent e) {
		//contractCustomSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ContractCustom table. 
	 * @param value the new selected rows.
	 * @see #getContractCustomSelectedRows
	 */
	public void setContractCustomSelectedRows(String value) {
		contractCustomSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table contractCustom.
	 * @return the selected object from table contractCustom.
	 */
	protected ContractCustom getContractCustomSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getContractCustomSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ContractCustom) contractCustomTableModel.get(Integer.parseInt(rowIndex));
	}

	private int contractCustomDataScrollerPage = 1;
    
    public int getContractCustomDataScrollerPage() {
    	return contractCustomDataScrollerPage;
    }
    
    public void setContractCustomDataScrollerPage(int page) {
    	this.contractCustomDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void contractCustomDataClearSelectedPage() {
    	contractCustomDataScrollerPage = 1;
    }
    
    /**
     *	Set the ContractCustomDataScroller to the last page.
     */
    public void setContractCustomDataScrollerToLastPage()
    {
    	getContractCustomTableComponent().gotoLastPage();
    }
    



	/**
	 * @return Comma-delimited list of CSS class names to be applied to each row.<br>
	 *         For tables featuring conditionally styled rows, this list 
	 *         has to be dynamically adjusted .
	 */
	
	public String getContractCustomRowClasses()
	{
		return "rowOdd,rowEven";
	}


	
	/**
	 * Sorter for contractCustom table.
	 */
	protected SortHelper contractCustomSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ContractCustom table.
	 * @return the SortHelper object for the ContractCustom table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getContractCustomSorter() {
		return contractCustomSorter;
	}
	
    /**
	 * Data model for contractCustom table.
	 */
	protected List contractCustomTableModel = null;

    /**
	 * Returns the data model for the contractCustom table.
	 * @return the data model for the contractCustom table.
	 */
	public List getContractCustomTableModel()
	{	
		List valuesBO = getContractCustom();

		// Build a new list so sorting doesn't affect business object.
		contractCustomTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			contractCustomTableModel.add(valuesBO.get(i));
		}

		// Sort list
		contractCustomSorter.sort(contractCustomTableModel);

		return contractCustomTableModel;
	}
	


    /**
	 * Returns the JSF UI component for the AgreementCustom table.
	 * @return the JSF UI component for the AgreementCustom table.
	 */
	public CustomHtmlDataTable getAgreementCustomTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AgreementCustom"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAgreementCustomColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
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
	 * Selected rows for agreementCustom table.
	 */
	private String agreementCustomSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgreementCustom table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgreementCustomSelectedRows
	 */
		public String getAgreementCustomSelectedRows() {
		return agreementCustomSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agreementCustomClearSelectedRows(ActionEvent e) {
		//agreementCustomSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgreementCustom table. 
	 * @param value the new selected rows.
	 * @see #getAgreementCustomSelectedRows
	 */
	public void setAgreementCustomSelectedRows(String value) {
		agreementCustomSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agreementCustom.
	 * @return the selected object from table agreementCustom.
	 */
	protected AgreementCustom getAgreementCustomSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgreementCustomSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgreementCustom) agreementCustomTableModel.get(Integer.parseInt(rowIndex));
	}

	private int agreementCustomDataScrollerPage = 1;
    
    public int getAgreementCustomDataScrollerPage() {
    	return agreementCustomDataScrollerPage;
    }
    
    public void setAgreementCustomDataScrollerPage(int page) {
    	this.agreementCustomDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void agreementCustomDataClearSelectedPage() {
    	agreementCustomDataScrollerPage = 1;
    }
    
    /**
     *	Set the AgreementCustomDataScroller to the last page.
     */
    public void setAgreementCustomDataScrollerToLastPage()
    {
    	getAgreementCustomTableComponent().gotoLastPage();
    }
    



	/**
	 * @return Comma-delimited list of CSS class names to be applied to each row.<br>
	 *         For tables featuring conditionally styled rows, this list 
	 *         has to be dynamically adjusted .
	 */
	
	public String getAgreementCustomRowClasses()
	{
		return "rowOdd,rowEven";
	}


	
	/**
	 * Sorter for agreementCustom table.
	 */
	protected SortHelper agreementCustomSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgreementCustom table.
	 * @return the SortHelper object for the AgreementCustom table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgreementCustomSorter() {
		return agreementCustomSorter;
	}
	
    /**
	 * Data model for agreementCustom table.
	 */
	protected List agreementCustomTableModel = null;

    /**
	 * Returns the data model for the agreementCustom table.
	 * @return the data model for the agreementCustom table.
	 */
	public List getAgreementCustomTableModel()
	{	
		List valuesBO = getAgreementCustom();

		// Build a new list so sorting doesn't affect business object.
		agreementCustomTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agreementCustomTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agreementCustomSorter.sort(agreementCustomTableModel);

		return agreementCustomTableModel;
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