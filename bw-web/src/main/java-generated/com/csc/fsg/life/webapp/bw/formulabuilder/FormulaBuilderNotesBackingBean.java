package com.csc.fsg.life.webapp.bw.formulabuilder;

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
import com.csc.fsg.life.webapp.bw.common.*;

// business objects
import com.csc.fsg.life.bw.formulabuilder.bo.FormulaNote;




/**
 * Basic backing bean for the FormulaBuilderNotes event.
 */
@SuppressWarnings("unused")
public class FormulaBuilderNotesBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "FormulaBuilderNotes";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object FormulaNote. */
	protected List formulaNote = new ArrayList();

	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property detail. */
	protected String detail;

	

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
	 * Returns the list of FormulaNote objects. 
	 * @return the list of FormulaNote objects. 
	 */
	public List getFormulaNote() {
		return formulaNote;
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
	 * Returns the Detail presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Detail presentation only field.
	 * @see #setDetail
	 */
	public String getDetail()
	{
		return detail;
	}
		
	/**
	 * Sets the Detail presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Detail presentation only field.
	 * @see #getDetail
	 */
	public void setDetail(String value) {
		detail = value;
	}



	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getFormulaNoteColumnClasses()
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
	 * Selected rows for formulaNote table.
	 */
	private String formulaNoteSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the FormulaNote table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setFormulaNoteSelectedRows
	 */
		public String getFormulaNoteSelectedRows() {
		return formulaNoteSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void formulaNoteClearSelectedRows(ActionEvent e) {
		//formulaNoteSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the FormulaNote table. 
	 * @param value the new selected rows.
	 * @see #getFormulaNoteSelectedRows
	 */
	public void setFormulaNoteSelectedRows(String value) {
		formulaNoteSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table formulaNote.
	 * @return the selected object from table formulaNote.
	 */
	protected FormulaNote getFormulaNoteSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getFormulaNoteSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (FormulaNote) formulaNoteTableModel.get(Integer.parseInt(rowIndex));
	}



	public String formulaNoteGenerateCSVFile()
	{
		return "";
	}



	
	/**
	 * Sorter for formulaNote table.
	 */
	protected SortHelper formulaNoteSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the FormulaNote table.
	 * @return the SortHelper object for the FormulaNote table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getFormulaNoteSorter() {
		return formulaNoteSorter;
	}
	
    /**
	 * Data model for formulaNote table.
	 */
	protected List formulaNoteTableModel = null;

    /**
	 * Returns the data model for the formulaNote table.
	 * @return the data model for the formulaNote table.
	 */
	public List getFormulaNoteTableModel()
	{	
		List valuesBO = getFormulaNote();

		// Build a new list so sorting doesn't affect business object.
		formulaNoteTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			formulaNoteTableModel.add(valuesBO.get(i));
		}

		// Sort list
		formulaNoteSorter.sort(formulaNoteTableModel);

		return formulaNoteTableModel;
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