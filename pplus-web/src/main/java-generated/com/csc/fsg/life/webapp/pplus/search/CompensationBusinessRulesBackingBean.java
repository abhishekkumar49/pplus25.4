package com.csc.fsg.life.webapp.pplus.search;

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



// business services
import com.csc.fsg.life.pplus.arch.service.CompensationBusinessRulesService;

/**
 * Basic backing bean for the CompensationBusinessRules event.
 */
@SuppressWarnings("unused")
public class CompensationBusinessRulesBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "CompensationBusinessRules";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY";
	
	/** List supporting table for object TobaoModel. */
	protected List tobaoModel = new ArrayList();

	/** List supporting table for object Tob2oModel. */
	protected List tob2oModel = new ArrayList();

	/** List supporting table for object TobcoModel. */
	protected List tobcoModel = new ArrayList();

	/** List supporting table for object Tob3oModel. */
	protected List tob3oModel = new ArrayList();

	/** List supporting table for object Tob4oModel. */
	protected List tob4oModel = new ArrayList();

	/** List supporting table for object Tob5oModel. */
	protected List tob5oModel = new ArrayList();

	/** List supporting table for object TobeoModel. */
	protected List tobeoModel = new ArrayList();

	/** List supporting table for object TobvrModel. */
	protected List tobvrModel = new ArrayList();

	/** List supporting table for object TobdoModel. */
	protected List tobdoModel = new ArrayList();

	/** List supporting table for object Tob8oModel. */
	protected List tob8oModel = new ArrayList();

	/** List supporting table for object Tob9oModel. */
	protected List tob9oModel = new ArrayList();

	/** List supporting table for object TobqoModel. */
	protected List tobqoModel = new ArrayList();

	/** List supporting table for object TobfoModel. */
	protected List tobfoModel = new ArrayList();

	/** List supporting table for object TobgoModel. */
	protected List tobgoModel = new ArrayList();

	/** List supporting table for object TobhoModel. */
	protected List tobhoModel = new ArrayList();

	/** List supporting table for object TobioModel. */
	protected List tobioModel = new ArrayList();

	/** List supporting table for object TobjoModel. */
	protected List tobjoModel = new ArrayList();

	/** List supporting table for object TobboModel. */
	protected List tobboModel = new ArrayList();

	/** List supporting table for object TobpoModel. */
	protected List tobpoModel = new ArrayList();

	/** List supporting table for object TobnoModel. */
	protected List tobnoModel = new ArrayList();

	/** List supporting table for object TobxoModel. */
	protected List tobxoModel = new ArrayList();

	/** List supporting table for object Toc2oModel. */
	protected List toc2oModel = new ArrayList();

	/** Presentation only field for property ob2RulesMessage. */
	protected String ob2RulesMessage;

	
	/** Presentation only field for property ob3RulesMessage. */
	protected String ob3RulesMessage;

	
	/** Presentation only field for property ob4RulesMessage. */
	protected String ob4RulesMessage;

	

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
	 * Gets the CompensationBusinessRulesService business service.
	 * @return The service.
	 */
	public CompensationBusinessRulesService getCompensationBusinessRulesService() {
		return (CompensationBusinessRulesService)getService("compensationBusinessRulesService");
	}

	/**
	 * Returns the list of TobaoModel objects. 
	 * @return the list of TobaoModel objects. 
	 */
	public List getTobaoModel() {
		return tobaoModel;
	}

	/**
	 * Returns the list of Tob2oModel objects. 
	 * @return the list of Tob2oModel objects. 
	 */
	public List getTob2oModel() {
		return tob2oModel;
	}

	/**
	 * Returns the list of TobcoModel objects. 
	 * @return the list of TobcoModel objects. 
	 */
	public List getTobcoModel() {
		return tobcoModel;
	}

	/**
	 * Returns the list of Tob3oModel objects. 
	 * @return the list of Tob3oModel objects. 
	 */
	public List getTob3oModel() {
		return tob3oModel;
	}

	/**
	 * Returns the list of Tob4oModel objects. 
	 * @return the list of Tob4oModel objects. 
	 */
	public List getTob4oModel() {
		return tob4oModel;
	}

	/**
	 * Returns the list of Tob5oModel objects. 
	 * @return the list of Tob5oModel objects. 
	 */
	public List getTob5oModel() {
		return tob5oModel;
	}

	/**
	 * Returns the list of TobeoModel objects. 
	 * @return the list of TobeoModel objects. 
	 */
	public List getTobeoModel() {
		return tobeoModel;
	}

	/**
	 * Returns the list of TobvrModel objects. 
	 * @return the list of TobvrModel objects. 
	 */
	public List getTobvrModel() {
		return tobvrModel;
	}

	/**
	 * Returns the list of TobdoModel objects. 
	 * @return the list of TobdoModel objects. 
	 */
	public List getTobdoModel() {
		return tobdoModel;
	}

	/**
	 * Returns the list of Tob8oModel objects. 
	 * @return the list of Tob8oModel objects. 
	 */
	public List getTob8oModel() {
		return tob8oModel;
	}

	/**
	 * Returns the list of Tob9oModel objects. 
	 * @return the list of Tob9oModel objects. 
	 */
	public List getTob9oModel() {
		return tob9oModel;
	}

	/**
	 * Returns the list of TobqoModel objects. 
	 * @return the list of TobqoModel objects. 
	 */
	public List getTobqoModel() {
		return tobqoModel;
	}

	/**
	 * Returns the list of TobfoModel objects. 
	 * @return the list of TobfoModel objects. 
	 */
	public List getTobfoModel() {
		return tobfoModel;
	}

	/**
	 * Returns the list of TobgoModel objects. 
	 * @return the list of TobgoModel objects. 
	 */
	public List getTobgoModel() {
		return tobgoModel;
	}

	/**
	 * Returns the list of TobhoModel objects. 
	 * @return the list of TobhoModel objects. 
	 */
	public List getTobhoModel() {
		return tobhoModel;
	}

	/**
	 * Returns the list of TobioModel objects. 
	 * @return the list of TobioModel objects. 
	 */
	public List getTobioModel() {
		return tobioModel;
	}

	/**
	 * Returns the list of TobjoModel objects. 
	 * @return the list of TobjoModel objects. 
	 */
	public List getTobjoModel() {
		return tobjoModel;
	}

	/**
	 * Returns the list of TobboModel objects. 
	 * @return the list of TobboModel objects. 
	 */
	public List getTobboModel() {
		return tobboModel;
	}

	/**
	 * Returns the list of TobpoModel objects. 
	 * @return the list of TobpoModel objects. 
	 */
	public List getTobpoModel() {
		return tobpoModel;
	}

	/**
	 * Returns the list of TobnoModel objects. 
	 * @return the list of TobnoModel objects. 
	 */
	public List getTobnoModel() {
		return tobnoModel;
	}

	/**
	 * Returns the list of TobxoModel objects. 
	 * @return the list of TobxoModel objects. 
	 */
	public List getTobxoModel() {
		return tobxoModel;
	}

	/**
	 * Returns the list of Toc2oModel objects. 
	 * @return the list of Toc2oModel objects. 
	 */
	public List getToc2oModel() {
		return toc2oModel;
	}

	/**
	 * Returns the Ob2RulesMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Ob2RulesMessage presentation only field.
	 * @see #setOb2RulesMessage
	 */
	public String getOb2RulesMessage()
	{
		return ob2RulesMessage;
	}
		
	/**
	 * Sets the Ob2RulesMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Ob2RulesMessage presentation only field.
	 * @see #getOb2RulesMessage
	 */
	public void setOb2RulesMessage(String value) {
		ob2RulesMessage = value;
	}

	/**
	 * Returns the Ob3RulesMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Ob3RulesMessage presentation only field.
	 * @see #setOb3RulesMessage
	 */
	public String getOb3RulesMessage()
	{
		return ob3RulesMessage;
	}
		
	/**
	 * Sets the Ob3RulesMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Ob3RulesMessage presentation only field.
	 * @see #getOb3RulesMessage
	 */
	public void setOb3RulesMessage(String value) {
		ob3RulesMessage = value;
	}

	/**
	 * Returns the Ob4RulesMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Ob4RulesMessage presentation only field.
	 * @see #setOb4RulesMessage
	 */
	public String getOb4RulesMessage()
	{
		return ob4RulesMessage;
	}
		
	/**
	 * Sets the Ob4RulesMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Ob4RulesMessage presentation only field.
	 * @see #getOb4RulesMessage
	 */
	public void setOb4RulesMessage(String value) {
		ob4RulesMessage = value;
	}



	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTobaoModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTobaoModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tobaoModel table.
	 */
	protected SortHelper tobaoModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TobaoModel table.
	 * @return the SortHelper object for the TobaoModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTobaoModelSorter() {
		return tobaoModelSorter;
	}
	
    /**
	 * Data model for tobaoModel table.
	 */
	protected List tobaoModelTableModel = null;

    /**
	 * Returns the data model for the tobaoModel table.
	 * @return the data model for the tobaoModel table.
	 */
	public List getTobaoModelTableModel()
	{	
		List valuesBO = getTobaoModel();

		// Build a new list so sorting doesn't affect business object.
		tobaoModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tobaoModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tobaoModelSorter.sort(tobaoModelTableModel);

		return tobaoModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTob9oModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTob9oModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tob9oModel table.
	 */
	protected SortHelper tob9oModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Tob9oModel table.
	 * @return the SortHelper object for the Tob9oModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTob9oModelSorter() {
		return tob9oModelSorter;
	}
	
    /**
	 * Data model for tob9oModel table.
	 */
	protected List tob9oModelTableModel = null;

    /**
	 * Returns the data model for the tob9oModel table.
	 * @return the data model for the tob9oModel table.
	 */
	public List getTob9oModelTableModel()
	{	
		List valuesBO = getTob9oModel();

		// Build a new list so sorting doesn't affect business object.
		tob9oModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tob9oModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tob9oModelSorter.sort(tob9oModelTableModel);

		return tob9oModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTobqoModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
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
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTobqoModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tobqoModel table.
	 */
	protected SortHelper tobqoModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TobqoModel table.
	 * @return the SortHelper object for the TobqoModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTobqoModelSorter() {
		return tobqoModelSorter;
	}
	
    /**
	 * Data model for tobqoModel table.
	 */
	protected List tobqoModelTableModel = null;

    /**
	 * Returns the data model for the tobqoModel table.
	 * @return the data model for the tobqoModel table.
	 */
	public List getTobqoModelTableModel()
	{	
		List valuesBO = getTobqoModel();

		// Build a new list so sorting doesn't affect business object.
		tobqoModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tobqoModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tobqoModelSorter.sort(tobqoModelTableModel);

		return tobqoModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTobboModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTobboModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tobboModel table.
	 */
	protected SortHelper tobboModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TobboModel table.
	 * @return the SortHelper object for the TobboModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTobboModelSorter() {
		return tobboModelSorter;
	}
	
    /**
	 * Data model for tobboModel table.
	 */
	protected List tobboModelTableModel = null;

    /**
	 * Returns the data model for the tobboModel table.
	 * @return the data model for the tobboModel table.
	 */
	public List getTobboModelTableModel()
	{	
		List valuesBO = getTobboModel();

		// Build a new list so sorting doesn't affect business object.
		tobboModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tobboModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tobboModelSorter.sort(tobboModelTableModel);

		return tobboModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTob2oModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTob2oModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tob2oModel table.
	 */
	protected SortHelper tob2oModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Tob2oModel table.
	 * @return the SortHelper object for the Tob2oModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTob2oModelSorter() {
		return tob2oModelSorter;
	}
	
    /**
	 * Data model for tob2oModel table.
	 */
	protected List tob2oModelTableModel = null;

    /**
	 * Returns the data model for the tob2oModel table.
	 * @return the data model for the tob2oModel table.
	 */
	public List getTob2oModelTableModel()
	{	
		List valuesBO = getTob2oModel();

		// Build a new list so sorting doesn't affect business object.
		tob2oModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tob2oModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tob2oModelSorter.sort(tob2oModelTableModel);

		return tob2oModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTobcoModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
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
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTobcoModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tobcoModel table.
	 */
	protected SortHelper tobcoModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TobcoModel table.
	 * @return the SortHelper object for the TobcoModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTobcoModelSorter() {
		return tobcoModelSorter;
	}
	
    /**
	 * Data model for tobcoModel table.
	 */
	protected List tobcoModelTableModel = null;

    /**
	 * Returns the data model for the tobcoModel table.
	 * @return the data model for the tobcoModel table.
	 */
	public List getTobcoModelTableModel()
	{	
		List valuesBO = getTobcoModel();

		// Build a new list so sorting doesn't affect business object.
		tobcoModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tobcoModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tobcoModelSorter.sort(tobcoModelTableModel);

		return tobcoModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTob3oModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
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
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTob3oModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tob3oModel table.
	 */
	protected SortHelper tob3oModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Tob3oModel table.
	 * @return the SortHelper object for the Tob3oModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTob3oModelSorter() {
		return tob3oModelSorter;
	}
	
    /**
	 * Data model for tob3oModel table.
	 */
	protected List tob3oModelTableModel = null;

    /**
	 * Returns the data model for the tob3oModel table.
	 * @return the data model for the tob3oModel table.
	 */
	public List getTob3oModelTableModel()
	{	
		List valuesBO = getTob3oModel();

		// Build a new list so sorting doesn't affect business object.
		tob3oModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tob3oModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tob3oModelSorter.sort(tob3oModelTableModel);

		return tob3oModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTob4oModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTob4oModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tob4oModel table.
	 */
	protected SortHelper tob4oModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Tob4oModel table.
	 * @return the SortHelper object for the Tob4oModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTob4oModelSorter() {
		return tob4oModelSorter;
	}
	
    /**
	 * Data model for tob4oModel table.
	 */
	protected List tob4oModelTableModel = null;

    /**
	 * Returns the data model for the tob4oModel table.
	 * @return the data model for the tob4oModel table.
	 */
	public List getTob4oModelTableModel()
	{	
		List valuesBO = getTob4oModel();

		// Build a new list so sorting doesn't affect business object.
		tob4oModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tob4oModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tob4oModelSorter.sort(tob4oModelTableModel);

		return tob4oModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTob5oModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTob5oModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tob5oModel table.
	 */
	protected SortHelper tob5oModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Tob5oModel table.
	 * @return the SortHelper object for the Tob5oModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTob5oModelSorter() {
		return tob5oModelSorter;
	}
	
    /**
	 * Data model for tob5oModel table.
	 */
	protected List tob5oModelTableModel = null;

    /**
	 * Returns the data model for the tob5oModel table.
	 * @return the data model for the tob5oModel table.
	 */
	public List getTob5oModelTableModel()
	{	
		List valuesBO = getTob5oModel();

		// Build a new list so sorting doesn't affect business object.
		tob5oModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tob5oModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tob5oModelSorter.sort(tob5oModelTableModel);

		return tob5oModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTobeoModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTobeoModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tobeoModel table.
	 */
	protected SortHelper tobeoModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TobeoModel table.
	 * @return the SortHelper object for the TobeoModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTobeoModelSorter() {
		return tobeoModelSorter;
	}
	
    /**
	 * Data model for tobeoModel table.
	 */
	protected List tobeoModelTableModel = null;

    /**
	 * Returns the data model for the tobeoModel table.
	 * @return the data model for the tobeoModel table.
	 */
	public List getTobeoModelTableModel()
	{	
		List valuesBO = getTobeoModel();

		// Build a new list so sorting doesn't affect business object.
		tobeoModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tobeoModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tobeoModelSorter.sort(tobeoModelTableModel);

		return tobeoModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTobvrModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTobvrModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tobvrModel table.
	 */
	protected SortHelper tobvrModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TobvrModel table.
	 * @return the SortHelper object for the TobvrModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTobvrModelSorter() {
		return tobvrModelSorter;
	}
	
    /**
	 * Data model for tobvrModel table.
	 */
	protected List tobvrModelTableModel = null;

    /**
	 * Returns the data model for the tobvrModel table.
	 * @return the data model for the tobvrModel table.
	 */
	public List getTobvrModelTableModel()
	{	
		List valuesBO = getTobvrModel();

		// Build a new list so sorting doesn't affect business object.
		tobvrModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tobvrModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tobvrModelSorter.sort(tobvrModelTableModel);

		return tobvrModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTobhoModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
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
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTobhoModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tobhoModel table.
	 */
	protected SortHelper tobhoModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TobhoModel table.
	 * @return the SortHelper object for the TobhoModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTobhoModelSorter() {
		return tobhoModelSorter;
	}
	
    /**
	 * Data model for tobhoModel table.
	 */
	protected List tobhoModelTableModel = null;

    /**
	 * Returns the data model for the tobhoModel table.
	 * @return the data model for the tobhoModel table.
	 */
	public List getTobhoModelTableModel()
	{	
		List valuesBO = getTobhoModel();

		// Build a new list so sorting doesn't affect business object.
		tobhoModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tobhoModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tobhoModelSorter.sort(tobhoModelTableModel);

		return tobhoModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTobioModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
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
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTobioModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tobioModel table.
	 */
	protected SortHelper tobioModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TobioModel table.
	 * @return the SortHelper object for the TobioModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTobioModelSorter() {
		return tobioModelSorter;
	}
	
    /**
	 * Data model for tobioModel table.
	 */
	protected List tobioModelTableModel = null;

    /**
	 * Returns the data model for the tobioModel table.
	 * @return the data model for the tobioModel table.
	 */
	public List getTobioModelTableModel()
	{	
		List valuesBO = getTobioModel();

		// Build a new list so sorting doesn't affect business object.
		tobioModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tobioModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tobioModelSorter.sort(tobioModelTableModel);

		return tobioModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTobdoModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTobdoModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tobdoModel table.
	 */
	protected SortHelper tobdoModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TobdoModel table.
	 * @return the SortHelper object for the TobdoModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTobdoModelSorter() {
		return tobdoModelSorter;
	}
	
    /**
	 * Data model for tobdoModel table.
	 */
	protected List tobdoModelTableModel = null;

    /**
	 * Returns the data model for the tobdoModel table.
	 * @return the data model for the tobdoModel table.
	 */
	public List getTobdoModelTableModel()
	{	
		List valuesBO = getTobdoModel();

		// Build a new list so sorting doesn't affect business object.
		tobdoModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tobdoModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tobdoModelSorter.sort(tobdoModelTableModel);

		return tobdoModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTob8oModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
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
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTob8oModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tob8oModel table.
	 */
	protected SortHelper tob8oModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Tob8oModel table.
	 * @return the SortHelper object for the Tob8oModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTob8oModelSorter() {
		return tob8oModelSorter;
	}
	
    /**
	 * Data model for tob8oModel table.
	 */
	protected List tob8oModelTableModel = null;

    /**
	 * Returns the data model for the tob8oModel table.
	 * @return the data model for the tob8oModel table.
	 */
	public List getTob8oModelTableModel()
	{	
		List valuesBO = getTob8oModel();

		// Build a new list so sorting doesn't affect business object.
		tob8oModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tob8oModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tob8oModelSorter.sort(tob8oModelTableModel);

		return tob8oModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTobjoModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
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
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTobjoModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tobjoModel table.
	 */
	protected SortHelper tobjoModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TobjoModel table.
	 * @return the SortHelper object for the TobjoModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTobjoModelSorter() {
		return tobjoModelSorter;
	}
	
    /**
	 * Data model for tobjoModel table.
	 */
	protected List tobjoModelTableModel = null;

    /**
	 * Returns the data model for the tobjoModel table.
	 * @return the data model for the tobjoModel table.
	 */
	public List getTobjoModelTableModel()
	{	
		List valuesBO = getTobjoModel();

		// Build a new list so sorting doesn't affect business object.
		tobjoModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tobjoModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tobjoModelSorter.sort(tobjoModelTableModel);

		return tobjoModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTobfoModelColumnClasses()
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
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTobfoModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tobfoModel table.
	 */
	protected SortHelper tobfoModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TobfoModel table.
	 * @return the SortHelper object for the TobfoModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTobfoModelSorter() {
		return tobfoModelSorter;
	}
	
    /**
	 * Data model for tobfoModel table.
	 */
	protected List tobfoModelTableModel = null;

    /**
	 * Returns the data model for the tobfoModel table.
	 * @return the data model for the tobfoModel table.
	 */
	public List getTobfoModelTableModel()
	{	
		List valuesBO = getTobfoModel();

		// Build a new list so sorting doesn't affect business object.
		tobfoModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tobfoModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tobfoModelSorter.sort(tobfoModelTableModel);

		return tobfoModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTobnoModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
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
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTobnoModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tobnoModel table.
	 */
	protected SortHelper tobnoModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TobnoModel table.
	 * @return the SortHelper object for the TobnoModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTobnoModelSorter() {
		return tobnoModelSorter;
	}
	
    /**
	 * Data model for tobnoModel table.
	 */
	protected List tobnoModelTableModel = null;

    /**
	 * Returns the data model for the tobnoModel table.
	 * @return the data model for the tobnoModel table.
	 */
	public List getTobnoModelTableModel()
	{	
		List valuesBO = getTobnoModel();

		// Build a new list so sorting doesn't affect business object.
		tobnoModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tobnoModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tobnoModelSorter.sort(tobnoModelTableModel);

		return tobnoModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTobpoModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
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
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTobpoModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tobpoModel table.
	 */
	protected SortHelper tobpoModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TobpoModel table.
	 * @return the SortHelper object for the TobpoModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTobpoModelSorter() {
		return tobpoModelSorter;
	}
	
    /**
	 * Data model for tobpoModel table.
	 */
	protected List tobpoModelTableModel = null;

    /**
	 * Returns the data model for the tobpoModel table.
	 * @return the data model for the tobpoModel table.
	 */
	public List getTobpoModelTableModel()
	{	
		List valuesBO = getTobpoModel();

		// Build a new list so sorting doesn't affect business object.
		tobpoModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tobpoModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tobpoModelSorter.sort(tobpoModelTableModel);

		return tobpoModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTobgoModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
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
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTobgoModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tobgoModel table.
	 */
	protected SortHelper tobgoModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TobgoModel table.
	 * @return the SortHelper object for the TobgoModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTobgoModelSorter() {
		return tobgoModelSorter;
	}
	
    /**
	 * Data model for tobgoModel table.
	 */
	protected List tobgoModelTableModel = null;

    /**
	 * Returns the data model for the tobgoModel table.
	 * @return the data model for the tobgoModel table.
	 */
	public List getTobgoModelTableModel()
	{	
		List valuesBO = getTobgoModel();

		// Build a new list so sorting doesn't affect business object.
		tobgoModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tobgoModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tobgoModelSorter.sort(tobgoModelTableModel);

		return tobgoModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getTobxoModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");

		// Remove the trailing ',' character
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);

		return buf.toString();
	}


	 /**
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportTobxoModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for tobxoModel table.
	 */
	protected SortHelper tobxoModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the TobxoModel table.
	 * @return the SortHelper object for the TobxoModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getTobxoModelSorter() {
		return tobxoModelSorter;
	}
	
    /**
	 * Data model for tobxoModel table.
	 */
	protected List tobxoModelTableModel = null;

    /**
	 * Returns the data model for the tobxoModel table.
	 * @return the data model for the tobxoModel table.
	 */
	public List getTobxoModelTableModel()
	{	
		List valuesBO = getTobxoModel();

		// Build a new list so sorting doesn't affect business object.
		tobxoModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			tobxoModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		tobxoModelSorter.sort(tobxoModelTableModel);

		return tobxoModelTableModel;
	}
	


	/**
	 * @return Comma-delimited list of CSS class names to be applied to each column.<br>
	 *         For tables featuring conditionally-rendered columns, this list 
	 *         is dynamically adjusted to reflect only visible columns.
	 */
	public String getToc2oModelColumnClasses()
	{
		StringBuilder buf = new StringBuilder();

		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
		buf.append("list-column-left,");
		buf.append("list-column-right,");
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
	 * Default implementation of the method used to generate excel file to be
	 * exported.
	 * This method is intended to be overridden in a subclass.
	 */
	public String generateExcelFileToExportToc2oModelData()
	{
		return "";
	}



	
	/**
	 * Sorter for toc2oModel table.
	 */
	protected SortHelper toc2oModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Toc2oModel table.
	 * @return the SortHelper object for the Toc2oModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getToc2oModelSorter() {
		return toc2oModelSorter;
	}
	
    /**
	 * Data model for toc2oModel table.
	 */
	protected List toc2oModelTableModel = null;

    /**
	 * Returns the data model for the toc2oModel table.
	 * @return the data model for the toc2oModel table.
	 */
	public List getToc2oModelTableModel()
	{	
		List valuesBO = getToc2oModel();

		// Build a new list so sorting doesn't affect business object.
		toc2oModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			toc2oModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		toc2oModelSorter.sort(toc2oModelTableModel);

		return toc2oModelTableModel;
	}
	

    // Utility to retrieve the index of the selected Accordion Panel Tab.
    protected String selectedPanelIndex = "0";
    
    /**
	 * @return the selectedPanelIndex
	 */
	public String getSelectedPanelIndex() {
		return selectedPanelIndex;
	}

	/**
	 * @param selectedPanelIndex the selectedPanelIndex to set
	 */
	public void setSelectedPanelIndex(String selectedPanelIndex) {
		this.selectedPanelIndex = selectedPanelIndex;
	}
	
	protected boolean obaRulesTableModelRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBACompensationPolicyPlan panelBarItem is rendered.
	 */
	public void renderObaRulesTableModelRendered(boolean obaRulesTableModelRendered) {	
		this.obaRulesTableModelRendered = obaRulesTableModelRendered;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBACompensationPolicyPlan panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isObaRulesTableModelRendered() {
		return obaRulesTableModelRendered;
	}
	
	protected boolean ob9RulesTableModelRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OB9NASDStateRequirement panelBarItem is rendered.
	 */
	public void renderOb9RulesTableModelRendered(boolean ob9RulesTableModelRendered) {	
		this.ob9RulesTableModelRendered = ob9RulesTableModelRendered;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OB9NASDStateRequirement panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isOb9RulesTableModelRendered() {
		return ob9RulesTableModelRendered;
	}
	
	protected boolean obqRulesTableModelRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBQCompensationElementDistribution panelBarItem is rendered.
	 */
	public void renderObqRulesTableModelRendered(boolean obqRulesTableModelRendered) {	
		this.obqRulesTableModelRendered = obqRulesTableModelRendered;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBQCompensationElementDistribution panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isObqRulesTableModelRendered() {
		return obqRulesTableModelRendered;
	}
	
	protected boolean obbRulesTableModelRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBBSubstandardRules panelBarItem is rendered.
	 */
	public void renderObbRulesTableModelRendered(boolean obbRulesTableModelRendered) {	
		this.obbRulesTableModelRendered = obbRulesTableModelRendered;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBBSubstandardRules panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isObbRulesTableModelRendered() {
		return obbRulesTableModelRendered;
	}
	
	protected boolean ob2RulesTableModelRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OB2CommissionSpecification panelBarItem is rendered.
	 */
	public void renderOb2RulesTableModelRendered(boolean ob2RulesTableModelRendered) {	
		this.ob2RulesTableModelRendered = ob2RulesTableModelRendered;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OB2CommissionSpecification panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isOb2RulesTableModelRendered() {
		return ob2RulesTableModelRendered;
	}
	
	protected boolean obcRulesTableModelRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBCCoverageSpecification panelBarItem is rendered.
	 */
	public void renderObcRulesTableModelRendered(boolean obcRulesTableModelRendered) {	
		this.obcRulesTableModelRendered = obcRulesTableModelRendered;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBCCoverageSpecification panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isObcRulesTableModelRendered() {
		return obcRulesTableModelRendered;
	}
	
	protected boolean ob3RulesTableModelRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OB3CommissionRates panelBarItem is rendered.
	 */
	public void renderOb3RulesTableModelRendered(boolean ob3RulesTableModelRendered) {	
		this.ob3RulesTableModelRendered = ob3RulesTableModelRendered;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OB3CommissionRates panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isOb3RulesTableModelRendered() {
		return ob3RulesTableModelRendered;
	}
	
	protected boolean ob4RulesTableModelRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OB4AdvancePlan panelBarItem is rendered.
	 */
	public void renderOb4RulesTableModelRendered(boolean ob4RulesTableModelRendered) {	
		this.ob4RulesTableModelRendered = ob4RulesTableModelRendered;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OB4AdvancePlan panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isOb4RulesTableModelRendered() {
		return ob4RulesTableModelRendered;
	}
	
	protected boolean ob5RulesTableModelRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OB5ChargebackProcessing panelBarItem is rendered.
	 */
	public void renderOb5RulesTableModelRendered(boolean ob5RulesTableModelRendered) {	
		this.ob5RulesTableModelRendered = ob5RulesTableModelRendered;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OB5ChargebackProcessing panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isOb5RulesTableModelRendered() {
		return ob5RulesTableModelRendered;
	}
	
	protected boolean obeRulesTableModelRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBEAssetBasedCommissions panelBarItem is rendered.
	 */
	public void renderObeRulesTableModelRendered(boolean obeRulesTableModelRendered) {	
		this.obeRulesTableModelRendered = obeRulesTableModelRendered;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBEAssetBasedCommissions panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isObeRulesTableModelRendered() {
		return obeRulesTableModelRendered;
	}
	
	protected boolean obvRulesTableModelRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBVVesting panelBarItem is rendered.
	 */
	public void renderObvRulesTableModelRendered(boolean obvRulesTableModelRendered) {	
		this.obvRulesTableModelRendered = obvRulesTableModelRendered;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBVVesting panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isObvRulesTableModelRendered() {
		return obvRulesTableModelRendered;
	}
	
	protected boolean obhRulesTableModelRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBHValidation panelBarItem is rendered.
	 */
	public void renderObhRulesTableModelRendered(boolean obhRulesTableModelRendered) {	
		this.obhRulesTableModelRendered = obhRulesTableModelRendered;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBHValidation panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isObhRulesTableModelRendered() {
		return obhRulesTableModelRendered;
	}
	
	protected boolean obiRulesTableModelRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBILicenseAppointmentDateValidation panelBarItem is rendered.
	 */
	public void renderObiRulesTableModelRendered(boolean obiRulesTableModelRendered) {	
		this.obiRulesTableModelRendered = obiRulesTableModelRendered;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBILicenseAppointmentDateValidation panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isObiRulesTableModelRendered() {
		return obiRulesTableModelRendered;
	}
	
	protected boolean obdRulesTableModelRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBDStateRequirements panelBarItem is rendered.
	 */
	public void renderObdRulesTableModelRendered(boolean obdRulesTableModelRendered) {	
		this.obdRulesTableModelRendered = obdRulesTableModelRendered;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBDStateRequirements panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isObdRulesTableModelRendered() {
		return obdRulesTableModelRendered;
	}
	
	protected boolean ob8RulesTableModelRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OB8LicenseLineOfAuthority panelBarItem is rendered.
	 */
	public void renderOb8RulesTableModelRendered(boolean ob8RulesTableModelRendered) {	
		this.ob8RulesTableModelRendered = ob8RulesTableModelRendered;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OB8LicenseLineOfAuthority panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isOb8RulesTableModelRendered() {
		return ob8RulesTableModelRendered;
	}
	
	protected boolean objRulesTableModelRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBJAppointmentLineOfAuthority panelBarItem is rendered.
	 */
	public void renderObjRulesTableModelRendered(boolean objRulesTableModelRendered) {	
		this.objRulesTableModelRendered = objRulesTableModelRendered;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBJAppointmentLineOfAuthority panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isObjRulesTableModelRendered() {
		return objRulesTableModelRendered;
	}
	
	protected boolean obfRulesTableModelRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBFStateLineOfAuthority panelBarItem is rendered.
	 */
	public void renderObfRulesTableModelRendered(boolean obfRulesTableModelRendered) {	
		this.obfRulesTableModelRendered = obfRulesTableModelRendered;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBFStateLineOfAuthority panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isObfRulesTableModelRendered() {
		return obfRulesTableModelRendered;
	}
	
	protected boolean obgRulesTableModelRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBGCETrainingRequirements panelBarItem is rendered.
	 */
	public void renderObgRulesTableModelRendered(boolean obgRulesTableModelRendered) {	
		this.obgRulesTableModelRendered = obgRulesTableModelRendered;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBGCETrainingRequirements panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isObgRulesTableModelRendered() {
		return obgRulesTableModelRendered;
	}
	
	protected boolean obxRulesTableModelRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBXAdvanceRecoupment panelBarItem is rendered.
	 */
	public void renderObxRulesTableModelRendered(boolean obxRulesTableModelRendered) {	
		this.obxRulesTableModelRendered = obxRulesTableModelRendered;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OBXAdvanceRecoupment panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isObxRulesTableModelRendered() {
		return obxRulesTableModelRendered;
	}
	
	protected boolean oc2RulesTableModelRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OC2CommissionBasisReasonCode panelBarItem is rendered.
	 */
	public void renderOc2RulesTableModelRendered(boolean oc2RulesTableModelRendered) {	
		this.oc2RulesTableModelRendered = oc2RulesTableModelRendered;
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the OC2CommissionBasisReasonCode panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isOc2RulesTableModelRendered() {
		return oc2RulesTableModelRendered;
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