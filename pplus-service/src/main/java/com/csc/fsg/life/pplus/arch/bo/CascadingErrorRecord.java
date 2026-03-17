package com.csc.fsg.life.pplus.arch.bo;

/* Modifications: ENH1290 */

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

public interface CascadingErrorRecord extends UserContextAware {
	
	/**
	 * Sets a new value to the errorMessage property.
	 * 
	 * @param value
	 *            New value for errorMessage property.
	 * @see #getErrorMessage
	 */
	public void setErrorMessage(String value);

	/**
	 * Returns the current value of the errorMessage property.
	 * 
	 * @return The value of the errorMessage property.
	 * @see #setErrorMessage
	 */
	@MetaData(size = 80)
	public String getErrorMessage();
	
}
