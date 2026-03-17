package com.csc.fsg.life.webapp.bw.tablemanagement;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import jakarta.faces.model.SelectItem;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.webapp.bw.common.BWBaseBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;

/**
 * Basic backing bean for the MultiCriterionTableErrorReport event.
 *
 * @author hbhakuni
 */
public class MultiCriterionTableErrorReportBackingBean extends BWBaseBackingBean implements
		LifeInitBean {
	
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "tablemanagement.maintenance.MultiCriterionTable";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	private FacesErrorUtil errorUtil = null;
	
	private static final String ACCESS_CRITERIA_FROM = "From";
	private static final String INVALID_TEXT_LABEL_STYLE_CLASS = "invalidTextLabel";
	
	/**
	 * Default constructor.
	 */
	public MultiCriterionTableErrorReportBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.bw.tablemanagement.MultiCriterionTableErrorReport");
	}
	
	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException {
		if (isInitialized())
			return;

		super.init();
		submitAuthority = checkAuthority();
		
		setInitialized(true);	
	}
	
	/**
	 * Build list of choices for statusConstraint.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getErrorMessages() {
		
		StringBuilder errMsg = null;
		@SuppressWarnings("unchecked")
		Set<String> missingRows = (Set<String>) FacesUtils.getSessionAttribute("MissingRows");
		// create list of select items with core and display values
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		if (missingRows != null) {
			for (String row : missingRows) {
				// Format the error message.
				errMsg = new StringBuilder();
				errMsg.append("[ " + "\"" + row.replace(":", "\", \"") + "\"" + " ]");
				selectItemsList.add(new SelectItem("", errorUtil.getMessage("missing_row", errMsg.toString())));
			}
		}
			
		// Check for the duplicate rows.
		Set<String> duplicateRows = (Set<String>) FacesUtils.getSessionAttribute("DuplicateRows");
		if (duplicateRows != null) {
			for (String row : duplicateRows) {
				// Format the error message.
				errMsg = new StringBuilder();
				errMsg.append("[ " + "\"" + row.replace(":", "\", \"") + "\"" + " ]");
				selectItemsList.add(new SelectItem("", errorUtil.getMessage("not_unique_row", errMsg.toString())));
			}
		}
		// Remove session attributes.
		FacesUtils.removeSessionAttribute("ErrorReport");
		FacesUtils.removeSessionAttribute("DuplicateRows");
			
		return selectItemsList;
	}

	
	
} // End Class MultiCriterionTableBackingBean

