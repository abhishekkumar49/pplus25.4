package com.csc.fsg.life.webapp.pplus.rules;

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
import com.csc.fsg.life.pplus.arch.bo.CkptthldModel;




/**
 * Basic backing bean for the BalancingThreshold event.
 */
@SuppressWarnings("unused")
public class BalancingThresholdBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "BalancingThreshold";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object CkptthldModel. */
	protected List ckptthldModel = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property checkpointId. */
	protected String checkpointId;

	
	/** Presentation only field for property countThreshold. */
	protected Long countThreshold;

	
	/** Presentation only field for property amountThreshold. */
	protected Double amountThreshold;

	
	/** Presentation only field for property lastChangeDte. */
	protected Date lastChangeDte;

	
	/** Presentation only field for property lastChgOperator. */
	protected String lastChgOperator;

	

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
		

		
		// Presentation only default values
		checkpointId = SelectHelper.getDefaultValue(getUserContext(), "CheckpointId");
		setInitialized(true);	
	}


	/**
	 * Returns the list of CkptthldModel objects. 
	 * @return the list of CkptthldModel objects. 
	 */
	public List getCkptthldModel() {
		return ckptthldModel;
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
	 * Returns the CheckpointId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CheckpointId presentation only field.
	 * @see #setCheckpointId
	 */
	public String getCheckpointId()
	{
		return checkpointId;
	}
		
	/**
	 * Sets the CheckpointId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CheckpointId presentation only field.
	 * @see #getCheckpointId
	 */
	public void setCheckpointId(String value) {
		checkpointId = value;
	}

	/**
	 * Returns the CountThreshold presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CountThreshold presentation only field.
	 * @see #setCountThreshold
	 */
	public Long getCountThreshold()
	{
		return countThreshold;
	}
		
	/**
	 * Sets the CountThreshold presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CountThreshold presentation only field.
	 * @see #getCountThreshold
	 */
	public void setCountThreshold(Long value) {
		countThreshold = value;
	}

	/**
	 * Returns the AmountThreshold presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AmountThreshold presentation only field.
	 * @see #setAmountThreshold
	 */
	public Double getAmountThreshold()
	{
		return amountThreshold;
	}
		
	/**
	 * Sets the AmountThreshold presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AmountThreshold presentation only field.
	 * @see #getAmountThreshold
	 */
	public void setAmountThreshold(Double value) {
		amountThreshold = value;
	}

	/**
	 * Returns the LastChangeDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChangeDte presentation only field.
	 * @see #setLastChangeDte
	 */
	public Date getLastChangeDte()
	{
		return lastChangeDte;
	}
		
	/**
	 * Sets the LastChangeDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChangeDte presentation only field.
	 * @see #getLastChangeDte
	 */
	public void setLastChangeDte(Date value) {
		lastChangeDte = value;
	}

	/**
	 * Returns the LastChgOperator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChgOperator presentation only field.
	 * @see #setLastChgOperator
	 */
	public String getLastChgOperator()
	{
		return lastChgOperator;
	}
		
	/**
	 * Sets the LastChgOperator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChgOperator presentation only field.
	 * @see #getLastChgOperator
	 */
	public void setLastChgOperator(String value) {
		lastChgOperator = value;
	}



    /**
	 * Returns the JSF UI component for the CkptthldModel table.
	 * @return the JSF UI component for the CkptthldModel table.
	 */
	public CustomHtmlDataTable getCkptthldModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:CkptthldModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getCkptthldModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for ckptthldModel table.
	 */
	private String ckptthldModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the CkptthldModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setCkptthldModelSelectedRows
	 */
		public String getCkptthldModelSelectedRows() {
		return ckptthldModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void ckptthldModelClearSelectedRows(ActionEvent e) {
		//ckptthldModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the CkptthldModel table. 
	 * @param value the new selected rows.
	 * @see #getCkptthldModelSelectedRows
	 */
	public void setCkptthldModelSelectedRows(String value) {
		ckptthldModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table ckptthldModel.
	 * @return the selected object from table ckptthldModel.
	 */
	protected CkptthldModel getCkptthldModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getCkptthldModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (CkptthldModel) ckptthldModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int ckptthldModelDataScrollerPage = 1;
    
    public int getCkptthldModelDataScrollerPage() {
    	return ckptthldModelDataScrollerPage;
    }
    
    public void setCkptthldModelDataScrollerPage(int page) {
    	this.ckptthldModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void ckptthldModelDataClearSelectedPage() {
    	ckptthldModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the CkptthldModelDataScroller to the last page.
     */
    public void setCkptthldModelDataScrollerToLastPage()
    {
    	getCkptthldModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for ckptthldModel table.
	 */
	protected SortHelper ckptthldModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the CkptthldModel table.
	 * @return the SortHelper object for the CkptthldModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getCkptthldModelSorter() {
		return ckptthldModelSorter;
	}
	
    /**
	 * Data model for ckptthldModel table.
	 */
	protected List ckptthldModelTableModel = null;

    /**
	 * Returns the data model for the ckptthldModel table.
	 * @return the data model for the ckptthldModel table.
	 */
	public List getCkptthldModelTableModel()
	{	
		List valuesBO = getCkptthldModel();

		// Build a new list so sorting doesn't affect business object.
		ckptthldModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			ckptthldModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		ckptthldModelSorter.sort(ckptthldModelTableModel);

		return ckptthldModelTableModel;
	}
	

	/**
	 * Build list of choices for checkpointId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCheckpointIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CheckpointId");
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