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
import com.csc.fsg.life.pplus.arch.bo.CompfaModel;




/**
 * Basic backing bean for the CompanyFinancialAccountIndex event.
 */
@SuppressWarnings("unused")
public class CompanyFinancialAccountIndexBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "CompanyFinancialAccountIndex";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** List supporting table for object CompfaModel. */
	protected List compfaModel = new ArrayList();

	/** Presentation only field for property page. */
	protected String page;

	
	/** Presentation only field for property accountType. */
	protected String accountType;

	
	/** Presentation only field for property detailMode. */
	protected String detailMode;

	
	/** Presentation only field for property agtAcctId. */
	protected String agtAcctId;

	
	/** Presentation only field for property acctDescrip. */
	protected String acctDescrip;

	
	/** Presentation only field for property acctAbrevDescrip. */
	protected String acctAbrevDescrip;

	
	/** Presentation only field for property statusCd. */
	protected String statusCd;

	
	/** Presentation only field for property acctTypeCode. */
	protected String acctTypeCode;

	
	/** Presentation only field for property processFreqCode. */
	protected String processFreqCode;

	
	/** Presentation only field for property debitCreditInd. */
	protected String debitCreditInd;

	
	/** Presentation only field for property EarningsImpactedInd. */
	protected String EarningsImpactedInd;

	
	/** Presentation only field for property maxAcctBal. */
	protected Double maxAcctBal;

	
	/** Presentation only field for property minAcctBal. */
	protected Double minAcctBal;

	
	/** Presentation only field for property lastChgOperator. */
	protected String lastChgOperator;

	
	/** Presentation only field for property lastChangeDte. */
	protected Date lastChangeDte;

	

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
		statusCd = SelectHelper.getDefaultValue(getUserContext(), "StatusCd");
		acctTypeCode = SelectHelper.getDefaultValue(getUserContext(), "AcctTypeCode");
		processFreqCode = SelectHelper.getDefaultValue(getUserContext(), "FrequencyValue");
		debitCreditInd = SelectHelper.getDefaultValue(getUserContext(), "DebitCreditInd");
		EarningsImpactedInd = SelectHelper.getDefaultValue(getUserContext(), "EarningsImpactedInd");
		setInitialized(true);	
	}


	/**
	 * Returns the list of CompfaModel objects. 
	 * @return the list of CompfaModel objects. 
	 */
	public List getCompfaModel() {
		return compfaModel;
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
	 * Returns the AccountType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccountType presentation only field.
	 * @see #setAccountType
	 */
	public String getAccountType()
	{
		return accountType;
	}
		
	/**
	 * Sets the AccountType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccountType presentation only field.
	 * @see #getAccountType
	 */
	public void setAccountType(String value) {
		accountType = value;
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
	 * Returns the AgtAcctId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgtAcctId presentation only field.
	 * @see #setAgtAcctId
	 */
	public String getAgtAcctId()
	{
		return agtAcctId;
	}
		
	/**
	 * Sets the AgtAcctId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgtAcctId presentation only field.
	 * @see #getAgtAcctId
	 */
	public void setAgtAcctId(String value) {
		agtAcctId = value;
	}

	/**
	 * Returns the AcctDescrip presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AcctDescrip presentation only field.
	 * @see #setAcctDescrip
	 */
	public String getAcctDescrip()
	{
		return acctDescrip;
	}
		
	/**
	 * Sets the AcctDescrip presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AcctDescrip presentation only field.
	 * @see #getAcctDescrip
	 */
	public void setAcctDescrip(String value) {
		acctDescrip = value;
	}

	/**
	 * Returns the AcctAbrevDescrip presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AcctAbrevDescrip presentation only field.
	 * @see #setAcctAbrevDescrip
	 */
	public String getAcctAbrevDescrip()
	{
		return acctAbrevDescrip;
	}
		
	/**
	 * Sets the AcctAbrevDescrip presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AcctAbrevDescrip presentation only field.
	 * @see #getAcctAbrevDescrip
	 */
	public void setAcctAbrevDescrip(String value) {
		acctAbrevDescrip = value;
	}

	/**
	 * Returns the StatusCd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatusCd presentation only field.
	 * @see #setStatusCd
	 */
	public String getStatusCd()
	{
		return statusCd;
	}
		
	/**
	 * Sets the StatusCd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatusCd presentation only field.
	 * @see #getStatusCd
	 */
	public void setStatusCd(String value) {
		statusCd = value;
	}

	/**
	 * Returns the AcctTypeCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AcctTypeCode presentation only field.
	 * @see #setAcctTypeCode
	 */
	public String getAcctTypeCode()
	{
		return acctTypeCode;
	}
		
	/**
	 * Sets the AcctTypeCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AcctTypeCode presentation only field.
	 * @see #getAcctTypeCode
	 */
	public void setAcctTypeCode(String value) {
		acctTypeCode = value;
	}

	/**
	 * Returns the ProcessFreqCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProcessFreqCode presentation only field.
	 * @see #setProcessFreqCode
	 */
	public String getProcessFreqCode()
	{
		return processFreqCode;
	}
		
	/**
	 * Sets the ProcessFreqCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProcessFreqCode presentation only field.
	 * @see #getProcessFreqCode
	 */
	public void setProcessFreqCode(String value) {
		processFreqCode = value;
	}

	/**
	 * Returns the DebitCreditInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DebitCreditInd presentation only field.
	 * @see #setDebitCreditInd
	 */
	public String getDebitCreditInd()
	{
		return debitCreditInd;
	}
		
	/**
	 * Sets the DebitCreditInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DebitCreditInd presentation only field.
	 * @see #getDebitCreditInd
	 */
	public void setDebitCreditInd(String value) {
		debitCreditInd = value;
	}

	/**
	 * Returns the EarningsImpactedInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EarningsImpactedInd presentation only field.
	 * @see #setEarningsImpactedInd
	 */
	public String getEarningsImpactedInd()
	{
		return EarningsImpactedInd;
	}
		
	/**
	 * Sets the EarningsImpactedInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EarningsImpactedInd presentation only field.
	 * @see #getEarningsImpactedInd
	 */
	public void setEarningsImpactedInd(String value) {
		EarningsImpactedInd = value;
	}

	/**
	 * Returns the MaxAcctBal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MaxAcctBal presentation only field.
	 * @see #setMaxAcctBal
	 */
	public Double getMaxAcctBal()
	{
		return maxAcctBal;
	}
		
	/**
	 * Sets the MaxAcctBal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MaxAcctBal presentation only field.
	 * @see #getMaxAcctBal
	 */
	public void setMaxAcctBal(Double value) {
		maxAcctBal = value;
	}

	/**
	 * Returns the MinAcctBal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MinAcctBal presentation only field.
	 * @see #setMinAcctBal
	 */
	public Double getMinAcctBal()
	{
		return minAcctBal;
	}
		
	/**
	 * Sets the MinAcctBal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MinAcctBal presentation only field.
	 * @see #getMinAcctBal
	 */
	public void setMinAcctBal(Double value) {
		minAcctBal = value;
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
	 * Returns the JSF UI component for the CompfaModel table.
	 * @return the JSF UI component for the CompfaModel table.
	 */
	public CustomHtmlDataTable getCompfaModelTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:CompfaModel"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getCompfaModelColumnClasses()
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
	 * Selected rows for compfaModel table.
	 */
	private String compfaModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the CompfaModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setCompfaModelSelectedRows
	 */
		public String getCompfaModelSelectedRows() {
		return compfaModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void compfaModelClearSelectedRows(ActionEvent e) {
		//compfaModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the CompfaModel table. 
	 * @param value the new selected rows.
	 * @see #getCompfaModelSelectedRows
	 */
	public void setCompfaModelSelectedRows(String value) {
		compfaModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table compfaModel.
	 * @return the selected object from table compfaModel.
	 */
	protected CompfaModel getCompfaModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getCompfaModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (CompfaModel) compfaModelTableModel.get(Integer.parseInt(rowIndex));
	}

	private int compfaModelDataScrollerPage = 1;
    
    public int getCompfaModelDataScrollerPage() {
    	return compfaModelDataScrollerPage;
    }
    
    public void setCompfaModelDataScrollerPage(int page) {
    	this.compfaModelDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void compfaModelDataClearSelectedPage() {
    	compfaModelDataScrollerPage = 1;
    }
    
    /**
     *	Set the CompfaModelDataScroller to the last page.
     */
    public void setCompfaModelDataScrollerToLastPage()
    {
    	getCompfaModelTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for compfaModel table.
	 */
	protected SortHelper compfaModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the CompfaModel table.
	 * @return the SortHelper object for the CompfaModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getCompfaModelSorter() {
		return compfaModelSorter;
	}
	
    /**
	 * Data model for compfaModel table.
	 */
	protected List compfaModelTableModel = null;

    /**
	 * Returns the data model for the compfaModel table.
	 * @return the data model for the compfaModel table.
	 */
	public List getCompfaModelTableModel()
	{	
		List valuesBO = getCompfaModel();

		// Build a new list so sorting doesn't affect business object.
		compfaModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			compfaModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		compfaModelSorter.sort(compfaModelTableModel);

		return compfaModelTableModel;
	}
	

	/**
	 * Build list of choices for statusCd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStatusCdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StatusCd");
	}
	/**
	 * Build list of choices for acctTypeCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAcctTypeCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AcctTypeCode");
	}
	/**
	 * Build list of choices for processFreqCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProcessFreqCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "FrequencyValue");
	}
	/**
	 * Build list of choices for debitCreditInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDebitCreditIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "DebitCreditInd");
	}
	/**
	 * Build list of choices for earningsImpactedInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEarningsImpactedIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "EarningsImpactedInd");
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