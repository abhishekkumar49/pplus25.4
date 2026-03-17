package com.csc.fsg.life.webapp.bw.session;

import java.io.*;

import com.csc.fsg.life.bw.context.*;

/**
 * This class provides a mechanism to temporarily preserve any information
 * necessary to restore page display from Navigation History.
 * <p>
 * In this implementation, variables of reference types are used directly,
 * with no cloning, and thus should be considered shallow copies of 
 * the original.
 */
class NavigationContextImage
	implements Serializable
{
	private static final long serialVersionUID = 956036375974230878L;

	private int contextMode = -1;

	/**
	 * Constructor.
	 */
	NavigationContextImage(BWUserContext userContext)
	{
		contextMode = userContext.getMode();

	}

	/**
	 * Use values stored in this instance of Context Image to restore the given
	 * <em>userContext</em> to the state equivalent to that at the time this
	 * Context Image was captured.
	 * 
	 * @return The restored value of <em>mode</em>.
	 */
	int restoreContext(BWUserContext userContext)
	{
		userContext.setMode(contextMode);

		return contextMode;
	}

	/**
	 * @return A flag indicating whether the page associated with the user
	 *         context corresponding to this image should be displayed in
	 *         browser's top frame, i.e. with no quick tabs, and only minimal
	 *         information in the summary bar.
	 */
	boolean isRenderedInTopFrame()
	{
		return false;
	}
}
