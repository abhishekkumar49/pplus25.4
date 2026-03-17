package com.csc.fsg.life.webapp.pplus.policy;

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
import com.csc.fsg.life.pplus.arch.bo.PolicySequenceCustom;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionSequenceCapLimitsInfoArea;




/**
 * Basic backing bean for the PolicySequence event.
 */
@SuppressWarnings("unused")
public class PolicySequenceBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PolicySequence";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** PolicyCommissionSequenceCapLimitsInfoArea Business Object. */
	protected PolicyCommissionSequenceCapLimitsInfoArea policyCommissionSequenceCapLimitsInfoArea;
	
	/** List supporting table for object PolicySequenceCustom. */
	protected List policySequenceCustom = new ArrayList();

	/** Presentation only field for property sequence. */
	protected Long sequence;

	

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
		
		policyCommissionSequenceCapLimitsInfoArea = (PolicyCommissionSequenceCapLimitsInfoArea)initObject(policyCommissionSequenceCapLimitsInfoArea, PolicyCommissionSequenceCapLimitsInfoArea.class);

		setInitialized(true);	
	}


	/**
	 * Returns the PolicyCommissionSequenceCapLimitsInfoArea business object.
	 * @return the PolicyCommissionSequenceCapLimitsInfoArea business object.
	 * @see #setPolicyCommissionSequenceCapLimitsInfoArea
	 */
	public PolicyCommissionSequenceCapLimitsInfoArea getPolicyCommissionSequenceCapLimitsInfoArea() {
		return policyCommissionSequenceCapLimitsInfoArea;
	}
	
	/**
	 * Sets the PolicyCommissionSequenceCapLimitsInfoArea business object.
	 * @param policyCommissionSequenceCapLimitsInfoArea the new value for the PolicyCommissionSequenceCapLimitsInfoArea business object.
	 * @see #getPolicyCommissionSequenceCapLimitsInfoArea
	 */
	public void setPolicyCommissionSequenceCapLimitsInfoArea(PolicyCommissionSequenceCapLimitsInfoArea policyCommissionSequenceCapLimitsInfoArea) {
		this.policyCommissionSequenceCapLimitsInfoArea = policyCommissionSequenceCapLimitsInfoArea;
	}

	/**
	 * Returns the list of PolicySequenceCustom objects. 
	 * @return the list of PolicySequenceCustom objects. 
	 */
	public List getPolicySequenceCustom() {
		return policySequenceCustom;
	}

	/**
	 * Returns the Sequence presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Sequence presentation only field.
	 * @see #setSequence
	 */
	public Long getSequence()
	{
		return sequence;
	}
		
	/**
	 * Sets the Sequence presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Sequence presentation only field.
	 * @see #getSequence
	 */
	public void setSequence(Long value) {
		sequence = value;
	}



    /**
	 * Returns the JSF UI component for the PolicySequenceCustom table.
	 * @return the JSF UI component for the PolicySequenceCustom table.
	 */
	public CustomHtmlDataTable getPolicySequenceCustomTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PolicySequenceCustom"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPolicySequenceCustomColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	/**
	 * Selected rows for policySequenceCustom table.
	 */
	private String policySequenceCustomSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PolicySequenceCustom table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPolicySequenceCustomSelectedRows
	 */
		public String getPolicySequenceCustomSelectedRows() {
		return policySequenceCustomSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void policySequenceCustomClearSelectedRows(ActionEvent e) {
		//policySequenceCustomSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PolicySequenceCustom table. 
	 * @param value the new selected rows.
	 * @see #getPolicySequenceCustomSelectedRows
	 */
	public void setPolicySequenceCustomSelectedRows(String value) {
		policySequenceCustomSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table policySequenceCustom.
	 * @return the selected object from table policySequenceCustom.
	 */
	protected PolicySequenceCustom getPolicySequenceCustomSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPolicySequenceCustomSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PolicySequenceCustom) policySequenceCustomTableModel.get(Integer.parseInt(rowIndex));
	}

	private int policySequenceCustomDataScrollerPage = 1;
    
    public int getPolicySequenceCustomDataScrollerPage() {
    	return policySequenceCustomDataScrollerPage;
    }
    
    public void setPolicySequenceCustomDataScrollerPage(int page) {
    	this.policySequenceCustomDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void policySequenceCustomDataClearSelectedPage() {
    	policySequenceCustomDataScrollerPage = 1;
    }
    
    /**
     *	Set the PolicySequenceCustomDataScroller to the last page.
     */
    public void setPolicySequenceCustomDataScrollerToLastPage()
    {
    	getPolicySequenceCustomTableComponent().gotoLastPage();
    }
    




	
	/**
	 * Sorter for policySequenceCustom table.
	 */
	protected SortHelper policySequenceCustomSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PolicySequenceCustom table.
	 * @return the SortHelper object for the PolicySequenceCustom table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPolicySequenceCustomSorter() {
		return policySequenceCustomSorter;
	}
	
    /**
	 * Data model for policySequenceCustom table.
	 */
	protected List policySequenceCustomTableModel = null;

    /**
	 * Returns the data model for the policySequenceCustom table.
	 * @return the data model for the policySequenceCustom table.
	 */
	public List getPolicySequenceCustomTableModel()
	{	
		List valuesBO = getPolicySequenceCustom();

		// Build a new list so sorting doesn't affect business object.
		policySequenceCustomTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			policySequenceCustomTableModel.add(valuesBO.get(i));
		}

		// Sort list
		policySequenceCustomSorter.sort(policySequenceCustomTableModel);

		return policySequenceCustomTableModel;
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