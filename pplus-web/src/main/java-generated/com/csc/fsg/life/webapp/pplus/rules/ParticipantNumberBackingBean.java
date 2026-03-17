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
import com.csc.fsg.life.pplus.arch.bo.ParticipantNumberModel;




/**
 * Basic backing bean for the ParticipantNumber event.
 */
@SuppressWarnings("unused")
public class ParticipantNumberBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ParticipantNumber";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object ParticipantNumberModel. */
	protected List participantNumberModel = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property statCompanycode. */
	protected String statCompanycode;

	
	/** Presentation only field for property extractType. */
	protected String extractType;

	
	/** Presentation only field for property partNumber. */
	protected String partNumber;

	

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
		statCompanycode = SelectHelper.getDefaultValue(getUserContext(), "StatCompanyCode");
		extractType = SelectHelper.getDefaultValue(getUserContext(), "CompExtractType");
		setInitialized(true);	
	}


	/**
	 * Returns the list of ParticipantNumberModel objects. 
	 * @return the list of ParticipantNumberModel objects. 
	 */
	public List getParticipantNumberModel() {
		return participantNumberModel;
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
	 * Returns the StatCompanycode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatCompanycode presentation only field.
	 * @see #setStatCompanycode
	 */
	public String getStatCompanycode()
	{
		return statCompanycode;
	}
		
	/**
	 * Sets the StatCompanycode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatCompanycode presentation only field.
	 * @see #getStatCompanycode
	 */
	public void setStatCompanycode(String value) {
		statCompanycode = value;
	}

	/**
	 * Returns the ExtractType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ExtractType presentation only field.
	 * @see #setExtractType
	 */
	public String getExtractType()
	{
		return extractType;
	}
		
	/**
	 * Sets the ExtractType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ExtractType presentation only field.
	 * @see #getExtractType
	 */
	public void setExtractType(String value) {
		extractType = value;
	}

	/**
	 * Returns the PartNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PartNumber presentation only field.
	 * @see #setPartNumber
	 */
	public String getPartNumber()
	{
		return partNumber;
	}
		
	/**
	 * Sets the PartNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PartNumber presentation only field.
	 * @see #getPartNumber
	 */
	public void setPartNumber(String value) {
		partNumber = value;
	}



    /**
	 * Returns the JSF UI component for the ParticipantNumberModel table.
	 * @return the JSF UI component for the ParticipantNumberModel table.
	 */
	public CustomHtmlDataTable getParticipantNumberModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:ParticipantNumberModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getParticipantNumberModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for participantNumberModel table.
	 */
	private String participantNumberModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ParticipantNumberModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setParticipantNumberModelSelectedRows
	 */
		public String getParticipantNumberModelSelectedRows() {
		return participantNumberModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void participantNumberModelClearSelectedRows(ActionEvent e) {
		//participantNumberModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ParticipantNumberModel table. 
	 * @param value the new selected rows.
	 * @see #getParticipantNumberModelSelectedRows
	 */
	public void setParticipantNumberModelSelectedRows(String value) {
		participantNumberModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table participantNumberModel.
	 * @return the selected object from table participantNumberModel.
	 */
	protected ParticipantNumberModel getParticipantNumberModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getParticipantNumberModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ParticipantNumberModel) participantNumberModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int participantNumberModelDataScrollerPage = 1;
    
    public int getParticipantNumberModelDataScrollerPage() {
    	return participantNumberModelDataScrollerPage;
    }
    
    public void setParticipantNumberModelDataScrollerPage(int page) {
    	this.participantNumberModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void participantNumberModelDataClearSelectedPage() {
    	participantNumberModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the ParticipantNumberModelDataScroller to the last page.
     */
    public void setParticipantNumberModelDataScrollerToLastPage()
    {
    	getParticipantNumberModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for participantNumberModel table.
	 */
	protected SortHelper participantNumberModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ParticipantNumberModel table.
	 * @return the SortHelper object for the ParticipantNumberModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getParticipantNumberModelSorter() {
		return participantNumberModelSorter;
	}
	
    /**
	 * Data model for participantNumberModel table.
	 */
	protected List participantNumberModelTableModel = null;

    /**
	 * Returns the data model for the participantNumberModel table.
	 * @return the data model for the participantNumberModel table.
	 */
	public List getParticipantNumberModelTableModel()
	{	
		List valuesBO = getParticipantNumberModel();

		// Build a new list so sorting doesn't affect business object.
		participantNumberModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			participantNumberModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		participantNumberModelSorter.sort(participantNumberModelTableModel);

		return participantNumberModelTableModel;
	}
	

	/**
	 * Build list of choices for statCompanycode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStatCompanycodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StatCompanyCode");
	}
	/**
	 * Build list of choices for extractType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getExtractTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CompExtractType");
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