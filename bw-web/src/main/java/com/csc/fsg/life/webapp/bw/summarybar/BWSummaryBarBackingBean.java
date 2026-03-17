package com.csc.fsg.life.webapp.bw.summarybar;

// Life Web
import com.csc.fsg.life.bw.context.BWUserContext;
import com.csc.fsg.life.webapp.bw.common.BWSessionData;
import com.csc.fsg.life.webapp.bw.common.SummaryBarViewHelper;
import com.csc.fsg.life.webapp.summarybar.SummaryBarBackingBean;

/**
 **/
public class BWSummaryBarBackingBean
	extends SummaryBarBackingBean
{

	/**
	   Override to add logic to determine when to render the summary bar.
	**/
	public boolean isSummaryDataFound()
    {
		BWUserContext userContext = (BWUserContext)getUserContext();
		if (userContext == null)
			return false;
		else if(userContext.getMode() == BWUserContext.MODE_GENERAL)
			return true;
		else if(userContext.getMode() == BWUserContext.MODE_PLAN)
			return true;
		else if(userContext.getMode() == BWUserContext.MODE_TABLE_MGMT)
			return true;
		else if(userContext.getMode() == BWUserContext.MODE_FORMULA_BUILDER)
			return true;
		else if(userContext.getMode() == BWUserContext.MODE_PLAN_EXTRACT)
			return true;
		else
			return false;
    }
	
	/**
	 * @return SummaryBarViewHelper
	 */
	public SummaryBarViewHelper getViewHelper()
	{
		SummaryBarViewHelper view = null;

		try
		{
			BWUserContext userContext = (BWUserContext)getUserContext();
			if (userContext != null)
			{
				view = ((BWSessionData)getSessionData()).getSummaryBarViewHelper();
			}
		}
		catch (IllegalStateException e)
		{
		}

		return view;
	}	
}
