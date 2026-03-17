package com.csc.fsg.life.pplus.arch.bo;

/* Modifications: ENH1290 */

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

public class CascadingErrorRecordImpl extends BaseBusinessObject implements CascadingErrorRecord {

	private String errorMessage;

	/**
	 * Creates a new CascadingErrorRecordImpl object.
	 **/
	public CascadingErrorRecordImpl() {
	}

	/**
	 * Creates this object and initializes all fields and sub-objects with
	 * default values. In addition, initializes the user context.
	 * 
	 * @param userContext
	 *            the user context.
	 * @throws BusinessObjectException
	 *             If there is an initialization problem.
	 **/
	public void init(UserContext userContext) throws BusinessObjectException {
		if (isInitialized())
			return;
		setUserContext(userContext);

	}

	/**
	 * Creates a new CascadingErrorRecordImpl object as a clone of the
	 * specified model.
	 * 
	 * @param model
	 *            the model object to copy.
	 **/
	public CascadingErrorRecordImpl(CascadingErrorRecord model) {
		
		errorMessage = model.getErrorMessage();
	}

	/**
	 * Sets a new value to the errorMessage property.
	 * 
	 * @param value
	 *            New value for errorMessage property.
	 */
	public void setErrorMessage(String value) {
		this.errorMessage = value;
	}

	/**
	 * @return The value of the errorMessage property.
	 */
	public String getErrorMessage() {
		return this.errorMessage;
	}
}
