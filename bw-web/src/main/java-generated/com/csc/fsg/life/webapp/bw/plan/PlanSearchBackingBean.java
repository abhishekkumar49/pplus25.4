package com.csc.fsg.life.webapp.bw.plan;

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
import com.csc.fsg.life.bw.plan.bo.PlanInfo;
import com.csc.fsg.life.bw.plan.bo.PlanResults;
import com.csc.fsg.life.bw.plan.bo.PlanResult;




/**
 * Basic backing bean for the PlanSearch event.
 */
@SuppressWarnings("unused")
public class PlanSearchBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PlanSearch";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** PlanInfo Business Object. */
	protected PlanInfo planInfo;
	
	/** PlanResults Business Object. */
	protected PlanResults planResults;
	
	/** Presentation only field for property planPageType. */
	protected String planPageType;

	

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
		
		planInfo = (PlanInfo)initObject(planInfo, PlanInfo.class);
		planResults = (PlanResults)initObject(planResults, PlanResults.class);

		setInitialized(true);	
	}


	/**
	 * Returns the PlanInfo business object.
	 * @return the PlanInfo business object.
	 * @see #setPlanInfo
	 */
	public PlanInfo getPlanInfo() {
		return planInfo;
	}
	
	/**
	 * Sets the PlanInfo business object.
	 * @param planInfo the new value for the PlanInfo business object.
	 * @see #getPlanInfo
	 */
	public void setPlanInfo(PlanInfo planInfo) {
		this.planInfo = planInfo;
	}

	/**
	 * Returns the PlanResults business object.
	 * @return the PlanResults business object.
	 * @see #setPlanResults
	 */
	public PlanResults getPlanResults() {
		return planResults;
	}
	
	/**
	 * Sets the PlanResults business object.
	 * @param planResults the new value for the PlanResults business object.
	 * @see #getPlanResults
	 */
	public void setPlanResults(PlanResults planResults) {
		this.planResults = planResults;
	}

	/**
	 * Returns the PlanPageType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanPageType presentation only field.
	 * @see #setPlanPageType
	 */
	public String getPlanPageType()
	{
		return planPageType;
	}
		
	/**
	 * Sets the PlanPageType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanPageType presentation only field.
	 * @see #getPlanPageType
	 */
	public void setPlanPageType(String value) {
		planPageType = value;
	}



    /**
	 * Returns the JSF UI component for the PlanResult table.
	 * @return the JSF UI component for the PlanResult table.
	 */
	public CustomHtmlDataTable getPlanResultTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:PlanResult"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getPlanResultColumnClasses()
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
	 * Selected rows for planResult table.
	 */
	private String planResultSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PlanResult table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPlanResultSelectedRows
	 */
		public String getPlanResultSelectedRows() {
		return planResultSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void planResultClearSelectedRows(ActionEvent e) {
		//planResultSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PlanResult table. 
	 * @param value the new selected rows.
	 * @see #getPlanResultSelectedRows
	 */
	public void setPlanResultSelectedRows(String value) {
		planResultSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table planResult.
	 * @return the selected object from table planResult.
	 */
	protected PlanResult getPlanResultSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPlanResultSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PlanResult) planResultTableModel.get(Integer.parseInt(rowIndex));
	}

	private int planResultDataScrollerPage = 1;
    
    public int getPlanResultDataScrollerPage() {
    	return planResultDataScrollerPage;
    }
    
    public void setPlanResultDataScrollerPage(int page) {
    	this.planResultDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void planResultDataClearSelectedPage() {
    	planResultDataScrollerPage = 1;
    }
    
    /**
     *	Set the PlanResultDataScroller to the last page.
     */
    public void setPlanResultDataScrollerToLastPage()
    {
    	getPlanResultTableComponent().gotoLastPage();
    }
    



	public String planResultGenerateCSVFile()
	{
		return "";
	}


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each row.<br>
	 *         For tables featuring conditionally styled rows, this list 
	 *         has to be dynamically adjusted .
	 */
	
	public String getPlanResultRowClasses()
	{
		return "rowOdd,rowEven";
	}


	
	/**
	 * Sorter for planResult table.
	 */
	protected SortHelper planResultSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PlanResult table.
	 * @return the SortHelper object for the PlanResult table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPlanResultSorter() {
		return planResultSorter;
	}
	
    /**
	 * Data model for planResult table.
	 */
	protected List planResultTableModel = null;

    /**
	 * Returns the data model for the planResult table.
	 * @return the data model for the planResult table.
	 */
	public List getPlanResultTableModel()
	{	
		List valuesBO = getPlanResults().getPlanResult();

		// Build a new list so sorting doesn't affect business object.
		planResultTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			planResultTableModel.add(valuesBO.get(i));
		}

		// Sort list
		planResultSorter.sort(planResultTableModel);

		return planResultTableModel;
	}
	

	/**
	 * Build list of choices for planPageType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanPageTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	/**
	 * Build list of choices for planInfoPlanType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanInfoPlanTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPlanInfo(), "planType", getPlanInfo().getPlanType());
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