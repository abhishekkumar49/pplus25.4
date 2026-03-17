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
import com.csc.fsg.life.bw.plan.bo.Note;




/**
 * Basic backing bean for the PlanNote event.
 */
@SuppressWarnings("unused")
public class PlanNoteBackingBean 
    extends BWBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Use Case ID for the page. */
	public static final String USE_CASE_ID = "PlanNote";
	
	/** Business Event Type. */
	private static final String BUSINESS_EVENT_TYPE = "INQUIRY.UPDATE";
	
	/** Note Business Object. */
	protected Note note;
	
	/** Presentation only field for property noteEffectiveDate. */
	protected Date noteEffectiveDate;

	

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
		
		note = (Note)initObject(note, Note.class);

		setInitialized(true);	
	}


	/**
	 * Returns the Note business object.
	 * @return the Note business object.
	 * @see #setNote
	 */
	public Note getNote() {
		return note;
	}
	
	/**
	 * Sets the Note business object.
	 * @param note the new value for the Note business object.
	 * @see #getNote
	 */
	public void setNote(Note note) {
		this.note = note;
	}

	/**
	 * Returns the NoteEffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NoteEffectiveDate presentation only field.
	 * @see #setNoteEffectiveDate
	 */
	public Date getNoteEffectiveDate()
	{
		return noteEffectiveDate;
	}
		
	/**
	 * Sets the NoteEffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NoteEffectiveDate presentation only field.
	 * @see #getNoteEffectiveDate
	 */
	public void setNoteEffectiveDate(Date value) {
		noteEffectiveDate = value;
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