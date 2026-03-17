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
import com.csc.fsg.life.pplus.arch.bo.DistModel;
import com.csc.fsg.life.pplus.arch.bo.Dists1Model;




/**
 * Basic backing bean for the TemplateDistributionIndex event.
 */
@SuppressWarnings("unused")
public class TemplateDistributionIndexBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "TemplateDistributionIndex";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object Dists1Model. */
	protected List dists1Model = new ArrayList();

	/** Presentation only field for property validationErrorsProcessAction. */
	protected String validationErrorsProcessAction;

	
	/** Presentation only field for property isAddButtonClicked. */
	protected String isAddButtonClicked;

	
	/** Presentation only field for property detailMode. */
	protected String detailMode;

	
	/** Presentation only field for property page. */
	protected String page;

	
	/** Presentation only field for property compElemntOrGrp. */
	protected String compElemntOrGrp;

	
	/** Presentation only field for property productOrGroup. */
	protected String productOrGroup;

	
	/** Presentation only field for property percentSplit. */
	protected Double percentSplit;

	
	/** Presentation only field for property compStartDte. */
	protected Date compStartDte;

	
	/** Presentation only field for property compEndDte. */
	protected Date compEndDte;

	
	/** Presentation only field for property credtPyeeAgtId. */
	protected String credtPyeeAgtId;

	
	/** Presentation only field for property credtAgtAcctId. */
	protected String credtAgtAcctId;

	
	/** Presentation only field for property lastChgOperator. */
	protected String lastChgOperator;

	
	/** Presentation only field for property lastChangeDte. */
	protected Date lastChangeDte;

	
	/** Presentation only field for property realTimeErrwarningMsg. */
	protected String realTimeErrwarningMsg;

	
	/** Presentation only field for property isRealtimeValidationWarningMessageDialogVisible. */
	protected boolean isRealtimeValidationWarningMessageDialogVisible;

	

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
		compElemntOrGrp = SelectHelper.getDefaultValue(getUserContext(), "CompensationElement");
		setInitialized(true);	
	}


	/**
	 * Returns the list of Dists1Model objects. 
	 * @return the list of Dists1Model objects. 
	 */
	public List getDists1Model() {
		return dists1Model;
	}

	/**
	 * Returns the ValidationErrorsProcessAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ValidationErrorsProcessAction presentation only field.
	 * @see #setValidationErrorsProcessAction
	 */
	public String getValidationErrorsProcessAction()
	{
		return validationErrorsProcessAction;
	}
		
	/**
	 * Sets the ValidationErrorsProcessAction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ValidationErrorsProcessAction presentation only field.
	 * @see #getValidationErrorsProcessAction
	 */
	public void setValidationErrorsProcessAction(String value) {
		validationErrorsProcessAction = value;
	}

	/**
	 * Returns the IsAddButtonClicked presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsAddButtonClicked presentation only field.
	 * @see #setIsAddButtonClicked
	 */
	public String getIsAddButtonClicked()
	{
		return isAddButtonClicked;
	}
		
	/**
	 * Sets the IsAddButtonClicked presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsAddButtonClicked presentation only field.
	 * @see #getIsAddButtonClicked
	 */
	public void setIsAddButtonClicked(String value) {
		isAddButtonClicked = value;
	}

	/**
	 * Returns the DetailMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DetailMode presentation only field.
	 * @see #setDetailMode
	 */
	public String getDetailMode()
	{
		return detailMode;
	}
		
	/**
	 * Sets the DetailMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DetailMode presentation only field.
	 * @see #getDetailMode
	 */
	public void setDetailMode(String value) {
		detailMode = value;
	}

	/**
	 * Returns the Page presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Page presentation only field.
	 * @see #setPage
	 */
	public String getPage()
	{
		return page;
	}
		
	/**
	 * Sets the Page presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Page presentation only field.
	 * @see #getPage
	 */
	public void setPage(String value) {
		page = value;
	}

	/**
	 * Returns the CompElemntOrGrp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompElemntOrGrp presentation only field.
	 * @see #setCompElemntOrGrp
	 */
	public String getCompElemntOrGrp()
	{
		return compElemntOrGrp;
	}
		
	/**
	 * Sets the CompElemntOrGrp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompElemntOrGrp presentation only field.
	 * @see #getCompElemntOrGrp
	 */
	public void setCompElemntOrGrp(String value) {
		compElemntOrGrp = value;
	}

	/**
	 * Returns the ProductOrGroup presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProductOrGroup presentation only field.
	 * @see #setProductOrGroup
	 */
	public String getProductOrGroup()
	{
		return productOrGroup;
	}
		
	/**
	 * Sets the ProductOrGroup presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProductOrGroup presentation only field.
	 * @see #getProductOrGroup
	 */
	public void setProductOrGroup(String value) {
		productOrGroup = value;
	}

	/**
	 * Returns the PercentSplit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PercentSplit presentation only field.
	 * @see #setPercentSplit
	 */
	public Double getPercentSplit()
	{
		return percentSplit;
	}
		
	/**
	 * Sets the PercentSplit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PercentSplit presentation only field.
	 * @see #getPercentSplit
	 */
	public void setPercentSplit(Double value) {
		percentSplit = value;
	}

	/**
	 * Returns the CompStartDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompStartDte presentation only field.
	 * @see #setCompStartDte
	 */
	public Date getCompStartDte()
	{
		return compStartDte;
	}
		
	/**
	 * Sets the CompStartDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompStartDte presentation only field.
	 * @see #getCompStartDte
	 */
	public void setCompStartDte(Date value) {
		compStartDte = value;
	}

	/**
	 * Returns the CompEndDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompEndDte presentation only field.
	 * @see #setCompEndDte
	 */
	public Date getCompEndDte()
	{
		return compEndDte;
	}
		
	/**
	 * Sets the CompEndDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompEndDte presentation only field.
	 * @see #getCompEndDte
	 */
	public void setCompEndDte(Date value) {
		compEndDte = value;
	}

	/**
	 * Returns the CredtPyeeAgtId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CredtPyeeAgtId presentation only field.
	 * @see #setCredtPyeeAgtId
	 */
	public String getCredtPyeeAgtId()
	{
		return credtPyeeAgtId;
	}
		
	/**
	 * Sets the CredtPyeeAgtId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CredtPyeeAgtId presentation only field.
	 * @see #getCredtPyeeAgtId
	 */
	public void setCredtPyeeAgtId(String value) {
		credtPyeeAgtId = value;
	}

	/**
	 * Returns the CredtAgtAcctId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CredtAgtAcctId presentation only field.
	 * @see #setCredtAgtAcctId
	 */
	public String getCredtAgtAcctId()
	{
		return credtAgtAcctId;
	}
		
	/**
	 * Sets the CredtAgtAcctId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CredtAgtAcctId presentation only field.
	 * @see #getCredtAgtAcctId
	 */
	public void setCredtAgtAcctId(String value) {
		credtAgtAcctId = value;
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
	 * Returns the RealTimeErrwarningMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RealTimeErrwarningMsg presentation only field.
	 * @see #setRealTimeErrwarningMsg
	 */
	public String getRealTimeErrwarningMsg()
	{
		return realTimeErrwarningMsg;
	}
		
	/**
	 * Sets the RealTimeErrwarningMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RealTimeErrwarningMsg presentation only field.
	 * @see #getRealTimeErrwarningMsg
	 */
	public void setRealTimeErrwarningMsg(String value) {
		realTimeErrwarningMsg = value;
	}

	/**
	 * Returns the IsRealtimeValidationWarningMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsRealtimeValidationWarningMessageDialogVisible presentation only field.
	 * @see #setIsRealtimeValidationWarningMessageDialogVisible
	 */
	public boolean getIsRealtimeValidationWarningMessageDialogVisible()
	{
		return isRealtimeValidationWarningMessageDialogVisible;
	}
		
	/**
	 * Sets the IsRealtimeValidationWarningMessageDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsRealtimeValidationWarningMessageDialogVisible presentation only field.
	 * @see #getIsRealtimeValidationWarningMessageDialogVisible
	 */
	public void setIsRealtimeValidationWarningMessageDialogVisible(boolean value) {
		isRealtimeValidationWarningMessageDialogVisible = value;
	}



    /**
	 * Returns the JSF UI component for the Dists1Model table.
	 * @return the JSF UI component for the Dists1Model table.
	 */
	public CustomHtmlDataTable getDists1ModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:Dists1Model"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getDists1ModelColumnClasses()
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
	 * Selected rows for dists1Model table.
	 */
	private String dists1ModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the Dists1Model table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setDists1ModelSelectedRows
	 */
		public String getDists1ModelSelectedRows() {
		return dists1ModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void dists1ModelClearSelectedRows(ActionEvent e) {
		//dists1ModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the Dists1Model table. 
	 * @param value the new selected rows.
	 * @see #getDists1ModelSelectedRows
	 */
	public void setDists1ModelSelectedRows(String value) {
		dists1ModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table dists1Model.
	 * @return the selected object from table dists1Model.
	 */
	protected Dists1Model getDists1ModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getDists1ModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (Dists1Model) dists1ModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int dists1ModelDataScrollerPage = 1;
    
    public int getDists1ModelDataScrollerPage() {
    	return dists1ModelDataScrollerPage;
    }
    
    public void setDists1ModelDataScrollerPage(int page) {
    	this.dists1ModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void dists1ModelDataClearSelectedPage() {
    	dists1ModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the Dists1ModelDataScroller to the last page.
     */
    public void setDists1ModelDataScrollerToLastPage()
    {
    	getDists1ModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for dists1Model table.
	 */
	protected SortHelper dists1ModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Dists1Model table.
	 * @return the SortHelper object for the Dists1Model table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getDists1ModelSorter() {
		return dists1ModelSorter;
	}
	
    /**
	 * Data model for dists1Model table.
	 */
	protected List dists1ModelTableModel = null;

    /**
	 * Returns the data model for the dists1Model table.
	 * @return the data model for the dists1Model table.
	 */
	public List getDists1ModelTableModel()
	{	
		List valuesBO = getDists1Model();

		// Build a new list so sorting doesn't affect business object.
		dists1ModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			dists1ModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		dists1ModelSorter.sort(dists1ModelTableModel);

		return dists1ModelTableModel;
	}
	

	/**
	 * Build list of choices for compElemntOrGrp.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompElemntOrGrpOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CompensationElement");
	}
	/**
	 * Build list of choices for productOrGroup.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProductOrGroupOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	protected String componentsToRerender;
	
	/**
	 * @return Comma-delimited list of components to be rerendered on submitting
	 *         the modal dialog.
	 */
	public String getComponentsToRerender() {	
		if(componentsToRerender == null || componentsToRerender.trim().equals(""))
			return ":mainform";
		return componentsToRerender;
	}
	
	/**
	 * Set the Comma-delimited list of components to be rerendered on submitting
	 * the modal dialog.
	 */
	public void setComponentsToRerender(String value) {
		componentsToRerender = value;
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