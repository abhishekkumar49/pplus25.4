package com.csc.fsg.life.webapp.pplus.portal.summarybar;

// Life Web
import com.csc.fsg.life.pplus.portal.context.PPlusPortalUserContext;
import com.csc.fsg.life.webapp.pplus.portal.common.PPlusSessionData;
import com.csc.fsg.life.webapp.pplus.portal.common.SummaryBarViewHelper;
import com.csc.fsg.life.webapp.summarybar.SummaryBarBackingBean;


/**
 **/
public class PPlusSummaryBarBackingBean
	extends SummaryBarBackingBean
{

	/**
	   Override to add logic to determine when to render the summary bar.
	**/
	public boolean isSummaryDataFound()
    {
		PPlusPortalUserContext userContext = (PPlusPortalUserContext)getUserContext();
		if (userContext == null)
			return false;
		else if(userContext.getMode() == PPlusPortalUserContext.MODE_GENERAL)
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
			PPlusPortalUserContext userContext = (PPlusPortalUserContext)getUserContext();
			if (userContext != null)
			{
				view = ((PPlusSessionData)getSessionData()).getSummaryBarViewHelper();
			}
		}
		catch (IllegalStateException e)
		{
		}

		return view;
	}	
}
