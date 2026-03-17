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
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.ProdHistDetail;




/**
 * Basic backing bean for the ProducerHistoryDetail event.
 */
@SuppressWarnings("unused")
public class ProducerHistoryDetailBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "ProducerHistoryDetail";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** AgthistModel Business Object. */
	protected AgthistModel agthistModel;
	
	/** List supporting table for object ProdHistDetail. */
	protected List prodHistDetail = new ArrayList();

	/** Presentation only field for property advRateOrNumOfMths. */
	protected String advRateOrNumOfMths;

	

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
		
		agthistModel = (AgthistModel)initObject(agthistModel, AgthistModel.class);

		setInitialized(true);	
	}


	/**
	 * Returns the AgthistModel business object.
	 * @return the AgthistModel business object.
	 * @see #setAgthistModel
	 */
	public AgthistModel getAgthistModel() {
		return agthistModel;
	}
	
	/**
	 * Sets the AgthistModel business object.
	 * @param agthistModel the new value for the AgthistModel business object.
	 * @see #getAgthistModel
	 */
	public void setAgthistModel(AgthistModel agthistModel) {
		this.agthistModel = agthistModel;
	}

	/**
	 * Returns the list of ProdHistDetail objects. 
	 * @return the list of ProdHistDetail objects. 
	 */
	public List getProdHistDetail() {
		return prodHistDetail;
	}

	/**
	 * Returns the AdvRateOrNumOfMths presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvRateOrNumOfMths presentation only field.
	 * @see #setAdvRateOrNumOfMths
	 */
	public String getAdvRateOrNumOfMths()
	{
		return advRateOrNumOfMths;
	}
		
	/**
	 * Sets the AdvRateOrNumOfMths presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvRateOrNumOfMths presentation only field.
	 * @see #getAdvRateOrNumOfMths
	 */
	public void setAdvRateOrNumOfMths(String value) {
		advRateOrNumOfMths = value;
	}



	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getProdHistDetailColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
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
	 * Selected rows for prodHistDetail table.
	 */
	private String prodHistDetailSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ProdHistDetail table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setProdHistDetailSelectedRows
	 */
		public String getProdHistDetailSelectedRows() {
		return prodHistDetailSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void prodHistDetailClearSelectedRows(ActionEvent e) {
		//prodHistDetailSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ProdHistDetail table. 
	 * @param value the new selected rows.
	 * @see #getProdHistDetailSelectedRows
	 */
	public void setProdHistDetailSelectedRows(String value) {
		prodHistDetailSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table prodHistDetail.
	 * @return the selected object from table prodHistDetail.
	 */
	protected ProdHistDetail getProdHistDetailSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getProdHistDetailSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ProdHistDetail) prodHistDetailTableModel.get(Integer.parseInt(rowIndex));
	}


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportProdHistDetailData()
	{
		return "";
	}



	
	/**
	 * Sorter for prodHistDetail table.
	 */
	protected SortHelper prodHistDetailSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ProdHistDetail table.
	 * @return the SortHelper object for the ProdHistDetail table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getProdHistDetailSorter() {
		return prodHistDetailSorter;
	}
	
    /**
	 * Data model for prodHistDetail table.
	 */
	protected List prodHistDetailTableModel = null;

    /**
	 * Returns the data model for the prodHistDetail table.
	 * @return the data model for the prodHistDetail table.
	 */
	public List getProdHistDetailTableModel()
	{	
		List valuesBO = getProdHistDetail();

		// Build a new list so sorting doesn't affect business object.
		prodHistDetailTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			prodHistDetailTableModel.add(valuesBO.get(i));
		}

		// Sort list
		prodHistDetailSorter.sort(prodHistDetailTableModel);

		return prodHistDetailTableModel;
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