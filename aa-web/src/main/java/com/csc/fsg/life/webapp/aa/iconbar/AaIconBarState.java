/*package com.csc.fsg.life.webapp.aa.iconbar;

// J2EE
import javax.servlet.http.*;

import com.csc.fsg.life.aa.context.*;
import com.csc.fsg.life.context.*;
import com.csc.fsg.life.webapp.iconbar.*;

 Modifications: T0179 

*//**
 * This class is used to render the icon bar.
 *//*
public class AaIconBarState 
	implements IconBarState 
{
	// Icons
	public static final int ICON_EXIT = 0;
	public static final int ICON_COUNT = 1;

	private int[] iconStates = new int[ICON_COUNT];

	
	 * All State variables are calculated by the constructor based off of the
	 * session that was passed in.
	 
	public AaIconBarState(HttpSession inSess, AaIconBarBackingBean ib) {
		this(inSess, true, true, true, false, ib);
	}

	public AaIconBarState(HttpSession inSess, boolean inDataCollectAllowed,
			boolean inRevolvingErrorAllowed, boolean inPortfolioAllowed,
			boolean inGeneralSuspenseAllowed, AaIconBarBackingBean ib) {
		AaUserContext userContext = (AaUserContext) ib.getUserContext();
		// Determine the icon states
		calcIconStates(inSess, userContext);
	}

	private void calcIconStates(HttpSession inSess, AaUserContext userContext) {
		// ICON_EXIT Logic
		iconStates[ICON_EXIT] = STATE_NORMAL;

	}

	public String getIconStates() {
		// Convert the array into text
		StringBuffer sb = new StringBuffer();

		// Add the first one
		sb.append(stateText[iconStates[0]]);

		// Add the rest
		for (int i = 1; i < ICON_COUNT; i++) {
			sb.append(", ");
			sb.append(stateText[iconStates[i]]);
		}

		return sb.toString();
	}

	*//**
	 * Gets the state for a specific icon.
	 *//*
	public int getState(int icon, UserContext uc) {
		return iconStates[icon];
	}

}
*/