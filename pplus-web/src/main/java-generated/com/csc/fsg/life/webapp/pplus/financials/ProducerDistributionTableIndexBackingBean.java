package com.csc.fsg.life.webapp.pplus.financials;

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
import com.csc.fsg.life.pplus.arch.bo.AprModel;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerDistributionTableIndexService;

/**
 * Basic backing bean for the ProducerDistributionTableIndex event.
 */
@SuppressWarnings("unused")
public class ProducerDistributionTableIndexBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerDistributionTableIndex";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object DistModel. */
	protected List distModel = new ArrayList();

	/** List supporting table for object Dists1Model. */
	protected List dists1Model = new ArrayList();

	/** List supporting table for object AprModel. */
	protected List aprModel = new ArrayList();

	/** Presentation only field for property validationErrorsProcessAction. */
	protected String validationErrorsProcessAction;

	
	/** Presentation only field for property page. */
	protected String page;

	
	/** Presentation only field for property operation. */
	protected String operation;

	
	/** Presentation only field for property templateInd. */
	protected String templateInd;

	
	/** Presentation only field for property indexSerialKeyNo. */
	protected Long indexSerialKeyNo;

	
	/** Presentation only field for property tableNumber. */
	protected String tableNumber;

	
	/** Presentation only field for property terminationDate. */
	protected Date terminationDate;

	
	/** Presentation only field for property indMainDetailMode. */
	protected String indMainDetailMode;

	
	/** Presentation only field for property templateId. */
	protected String templateId;

	
	/** Presentation only field for property templateName. */
	protected String templateName;

	
	/** Presentation only field for property validationDte. */
	protected Date validationDte;

	
	/** Presentation only field for property lastChgOperator. */
	protected String lastChgOperator;

	
	/** Presentation only field for property lastChangeDte. */
	protected Date lastChangeDte;

	
	/** Presentation only field for property mainDetailMode. */
	protected String mainDetailMode;

	
	/** Presentation only field for property distTableId. */
	protected String distTableId;

	
	/** Presentation only field for property terminationDte. */
	protected Date terminationDte;

	
	/** Presentation only field for property compElemntOrGrp. */
	protected String compElemntOrGrp;

	
	/** Presentation only field for property productOrGroup. */
	protected String productOrGroup;

	
	/** Presentation only field for property dists1TemplateId. */
	protected String dists1TemplateId;

	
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

	
	/** Presentation only field for property realTimeErrwarningMsg. */
	protected String realTimeErrwarningMsg;

	
	/** Presentation only field for property isRealtimeValidationWarningMessageDialogVisible. */
	protected boolean isRealtimeValidationWarningMessageDialogVisible;

	
	/** Presentation only field for property templateType. */
	protected String templateType;

	
	/** Presentation only field for property notepadData. */
	protected String notepadData;

	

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
		templateType = SelectHelper.getDefaultValue(getUserContext(), "TemplateType");
		setInitialized(true);	
	}

	/**
	 * Gets the ProducerDistributionTableIndexService business service.
	 * @return The service.
	 */
	public ProducerDistributionTableIndexService getProducerDistributionTableIndexService() {
		return (ProducerDistributionTableIndexService)getService("producerDistributionTableIndexService");
	}

	/**
	 * Returns the list of DistModel objects. 
	 * @return the list of DistModel objects. 
	 */
	public List getDistModel() {
		return distModel;
	}

	/**
	 * Returns the list of Dists1Model objects. 
	 * @return the list of Dists1Model objects. 
	 */
	public List getDists1Model() {
		return dists1Model;
	}

	/**
	 * Returns the list of AprModel objects. 
	 * @return the list of AprModel objects. 
	 */
	public List getAprModel() {
		return aprModel;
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
	 * Returns the TemplateInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TemplateInd presentation only field.
	 * @see #setTemplateInd
	 */
	public String getTemplateInd()
	{
		return templateInd;
	}
		
	/**
	 * Sets the TemplateInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TemplateInd presentation only field.
	 * @see #getTemplateInd
	 */
	public void setTemplateInd(String value) {
		templateInd = value;
	}

	/**
	 * Returns the IndexSerialKeyNo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IndexSerialKeyNo presentation only field.
	 * @see #setIndexSerialKeyNo
	 */
	public Long getIndexSerialKeyNo()
	{
		return indexSerialKeyNo;
	}
		
	/**
	 * Sets the IndexSerialKeyNo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IndexSerialKeyNo presentation only field.
	 * @see #getIndexSerialKeyNo
	 */
	public void setIndexSerialKeyNo(Long value) {
		indexSerialKeyNo = value;
	}

	/**
	 * Returns the TableNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TableNumber presentation only field.
	 * @see #setTableNumber
	 */
	public String getTableNumber()
	{
		return tableNumber;
	}
		
	/**
	 * Sets the TableNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TableNumber presentation only field.
	 * @see #getTableNumber
	 */
	public void setTableNumber(String value) {
		tableNumber = value;
	}

	/**
	 * Returns the TerminationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TerminationDate presentation only field.
	 * @see #setTerminationDate
	 */
	public Date getTerminationDate()
	{
		return terminationDate;
	}
		
	/**
	 * Sets the TerminationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TerminationDate presentation only field.
	 * @see #getTerminationDate
	 */
	public void setTerminationDate(Date value) {
		terminationDate = value;
	}

	/**
	 * Returns the IndMainDetailMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IndMainDetailMode presentation only field.
	 * @see #setIndMainDetailMode
	 */
	public String getIndMainDetailMode()
	{
		return indMainDetailMode;
	}
		
	/**
	 * Sets the IndMainDetailMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IndMainDetailMode presentation only field.
	 * @see #getIndMainDetailMode
	 */
	public void setIndMainDetailMode(String value) {
		indMainDetailMode = value;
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
	 * Returns the ValidationDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ValidationDte presentation only field.
	 * @see #setValidationDte
	 */
	public Date getValidationDte()
	{
		return validationDte;
	}
		
	/**
	 * Sets the ValidationDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ValidationDte presentation only field.
	 * @see #getValidationDte
	 */
	public void setValidationDte(Date value) {
		validationDte = value;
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
	 * Returns the MainDetailMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MainDetailMode presentation only field.
	 * @see #setMainDetailMode
	 */
	public String getMainDetailMode()
	{
		return mainDetailMode;
	}
		
	/**
	 * Sets the MainDetailMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MainDetailMode presentation only field.
	 * @see #getMainDetailMode
	 */
	public void setMainDetailMode(String value) {
		mainDetailMode = value;
	}

	/**
	 * Returns the DistTableId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DistTableId presentation only field.
	 * @see #setDistTableId
	 */
	public String getDistTableId()
	{
		return distTableId;
	}
		
	/**
	 * Sets the DistTableId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DistTableId presentation only field.
	 * @see #getDistTableId
	 */
	public void setDistTableId(String value) {
		distTableId = value;
	}

	/**
	 * Returns the TerminationDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TerminationDte presentation only field.
	 * @see #setTerminationDte
	 */
	public Date getTerminationDte()
	{
		return terminationDte;
	}
		
	/**
	 * Sets the TerminationDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TerminationDte presentation only field.
	 * @see #getTerminationDte
	 */
	public void setTerminationDte(Date value) {
		terminationDte = value;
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
	 * Returns the Dists1TemplateId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Dists1TemplateId presentation only field.
	 * @see #setDists1TemplateId
	 */
	public String getDists1TemplateId()
	{
		return dists1TemplateId;
	}
		
	/**
	 * Sets the Dists1TemplateId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Dists1TemplateId presentation only field.
	 * @see #getDists1TemplateId
	 */
	public void setDists1TemplateId(String value) {
		dists1TemplateId = value;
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
	 * Returns the TemplateType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TemplateType presentation only field.
	 * @see #setTemplateType
	 */
	public String getTemplateType()
	{
		return templateType;
	}
		
	/**
	 * Sets the TemplateType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TemplateType presentation only field.
	 * @see #getTemplateType
	 */
	public void setTemplateType(String value) {
		templateType = value;
	}

	/**
	 * Returns the NotepadData presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NotepadData presentation only field.
	 * @see #setNotepadData
	 */
	public String getNotepadData()
	{
		return notepadData;
	}
		
	/**
	 * Sets the NotepadData presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NotepadData presentation only field.
	 * @see #getNotepadData
	 */
	public void setNotepadData(String value) {
		notepadData = value;
	}



    /**
	 * Returns the JSF UI component for the DistModel table.
	 * @return the JSF UI component for the DistModel table.
	 */
	public CustomHtmlDataTable getDistModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:DistModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getDistModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-center,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for distModel table.
	 */
	private String distModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the DistModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setDistModelSelectedRows
	 */
		public String getDistModelSelectedRows() {
		return distModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void distModelClearSelectedRows(ActionEvent e) {
		//distModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the DistModel table. 
	 * @param value the new selected rows.
	 * @see #getDistModelSelectedRows
	 */
	public void setDistModelSelectedRows(String value) {
		distModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table distModel.
	 * @return the selected object from table distModel.
	 */
	protected DistModel getDistModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getDistModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (DistModel) distModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int distModelDataScrollerPage = 1;
    
    public int getDistModelDataScrollerPage() {
    	return distModelDataScrollerPage;
    }
    
    public void setDistModelDataScrollerPage(int page) {
    	this.distModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void distModelDataClearSelectedPage() {
    	distModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the DistModelDataScroller to the last page.
     */
    public void setDistModelDataScrollerToLastPage()
    {
    	getDistModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportDistModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for distModel table.
	 */
	protected SortHelper distModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the DistModel table.
	 * @return the SortHelper object for the DistModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getDistModelSorter() {
		return distModelSorter;
	}
	
    /**
	 * Data model for distModel table.
	 */
	protected List distModelTableModel = null;

    /**
	 * Returns the data model for the distModel table.
	 * @return the data model for the distModel table.
	 */
	public List getDistModelTableModel()
	{	
		List valuesBO = getDistModel();

		// Build a new list so sorting doesn't affect business object.
		distModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			distModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		distModelSorter.sort(distModelTableModel);

		return distModelTableModel;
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
		buf.append("list-column-right,");
		buf.append("list-column-right,");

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
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportDists1ModelData()
	{
		return "";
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
	 * Returns the JSF UI component for the AprModel table.
	 * @return the JSF UI component for the AprModel table.
	 */
	public CustomHtmlDataTable getAprModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AprModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAprModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for aprModel table.
	 */
	private String aprModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AprModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAprModelSelectedRows
	 */
		public String getAprModelSelectedRows() {
		return aprModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void aprModelClearSelectedRows(ActionEvent e) {
		//aprModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AprModel table. 
	 * @param value the new selected rows.
	 * @see #getAprModelSelectedRows
	 */
	public void setAprModelSelectedRows(String value) {
		aprModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table aprModel.
	 * @return the selected object from table aprModel.
	 */
	protected AprModel getAprModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAprModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AprModel) aprModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int aprModelDataScrollerPage = 1;
    
    public int getAprModelDataScrollerPage() {
    	return aprModelDataScrollerPage;
    }
    
    public void setAprModelDataScrollerPage(int page) {
    	this.aprModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void aprModelDataClearSelectedPage() {
    	aprModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the AprModelDataScroller to the last page.
     */
    public void setAprModelDataScrollerToLastPage()
    {
    	getAprModelTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAprModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for aprModel table.
	 */
	protected SortHelper aprModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AprModel table.
	 * @return the SortHelper object for the AprModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAprModelSorter() {
		return aprModelSorter;
	}
	
    /**
	 * Data model for aprModel table.
	 */
	protected List aprModelTableModel = null;

    /**
	 * Returns the data model for the aprModel table.
	 * @return the data model for the aprModel table.
	 */
	public List getAprModelTableModel()
	{	
		List valuesBO = getAprModel();

		// Build a new list so sorting doesn't affect business object.
		aprModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			aprModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		aprModelSorter.sort(aprModelTableModel);

		return aprModelTableModel;
	}
	

	/**
	 * Build list of choices for compElemntOrGrp.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompElemntOrGrpOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for productOrGroup.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProductOrGroupOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for credtAgtAcctId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCredtAgtAcctIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for templateType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTemplateTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TemplateType");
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