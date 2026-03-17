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
import com.csc.fsg.life.pplus.producer.bo.AMIAchievement;




/**
 * Basic backing bean for the AMIAchievements event.
 */
@SuppressWarnings("unused")
public class AMIAchievementsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "AMIAchievements";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** List supporting table for object AMIAchievement. */
	protected List aMIAchievement = new ArrayList();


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
	 * Returns the list of AMIAchievement objects. 
	 * @return the list of AMIAchievement objects. 
	 */
	public List getAMIAchievement() {
		return aMIAchievement;
	}



    /**
	 * Returns the JSF UI component for the AMIAchievement table.
	 * @return the JSF UI component for the AMIAchievement table.
	 */
	public CustomHtmlDataTable getAMIAchievementTableComponent() {
		return FacesUtils.getViewHtmlTableComponent("mainform:AMIAchievement"); 
	}

	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getAMIAchievementColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}

	private int aMIAchievementDataScrollerPage = 1;
    
    public int getAMIAchievementDataScrollerPage() {
    	return aMIAchievementDataScrollerPage;
    }
    
    public void setAMIAchievementDataScrollerPage(int page) {
    	this.aMIAchievementDataScrollerPage = page;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void aMIAchievementDataClearSelectedPage() {
    	aMIAchievementDataScrollerPage = 1;
    }
    
    /**
     *	Set the AMIAchievementDataScroller to the last page.
     */
    public void setAMIAchievementDataScrollerToLastPage()
    {
    	getAMIAchievementTableComponent().gotoLastPage();
    }
    


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportAMIAchievementData()
	{
		return "";
	}



	
	/**
	 * Sorter for aMIAchievement table.
	 */
	protected SortHelper aMIAchievementSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AMIAchievement table.
	 * @return the SortHelper object for the AMIAchievement table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAMIAchievementSorter() {
		return aMIAchievementSorter;
	}
	
    /**
	 * Data model for aMIAchievement table.
	 */
	protected List aMIAchievementTableModel = null;

    /**
	 * Returns the data model for the aMIAchievement table.
	 * @return the data model for the aMIAchievement table.
	 */
	public List getAMIAchievementTableModel()
	{	
		List valuesBO = getAMIAchievement();

		// Build a new list so sorting doesn't affect business object.
		aMIAchievementTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			aMIAchievementTableModel.add(valuesBO.get(i));
		}

		// Sort list
		aMIAchievementSorter.sort(aMIAchievementTableModel);

		return aMIAchievementTableModel;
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