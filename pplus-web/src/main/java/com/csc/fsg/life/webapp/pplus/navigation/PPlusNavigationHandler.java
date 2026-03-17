package com.csc.fsg.life.webapp.pplus.navigation;

import java.util.List;

import com.csc.fsg.life.webapp.navigation.NavigationHandler;

/* Modifications: T0158 */

/**
 * Interface used to implement dynamic navigation logic.
 */
public interface PPlusNavigationHandler
	extends NavigationHandler
{
	/**
	 * @return List of navigation outcomes handled by the implementor of this
	 *         interface.
	 */
	public List<String> getHandledNavigationOutcomes();
}
