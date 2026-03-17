package com.csc.fsg.life.webapp.bw.session;

import java.io.*;
import java.util.*;

import com.csc.fsg.life.bw.context.*;
import com.csc.fsg.life.webapp.bw.common.*;
import com.csc.fsg.life.webapp.session.NavigationHistory;

public class BWNavigationHistory extends NavigationHistory
	implements Serializable
{
	private static final long serialVersionUID = 8746293810237909478L;

	//private int maxHistoryLength = 0;

	private String pendingEventsPageUrl = null;
	private String errorEventsPageUrl = null;
	private String producerHistoryPageUrl = null;
	private String policyHistoryPageUrl = null;
	private String preCalcCompHistoryPageUrl = null;

	private BWSessionData sessionData = null;
	//private NavigationHistoryStack history = null;

	/**
	 * @param maxHistoryLength
	 *        New value of the property <em>maxHistoryLength</em>.
	 
	public void setMaxHistoryLength(int maxHistoryLength)
	{
		this.maxHistoryLength = maxHistoryLength;
		if (history == null && maxHistoryLength > 0)
			history = new NavigationHistoryStack(maxHistoryLength);
	}*/

	/**
	 * @param pendingEventsPageUrl
	 *        New value of the parameter <em>pendingEventsPageUrl</em>.
	 */
	public void setPendingEventsPageUrl(String pendingEventsPageUrl)
	{
		this.pendingEventsPageUrl = pendingEventsPageUrl;
	}

	/**
	 * @param errorEventsPageUrl
	 *        New value of the parameter <em>errorEventsPageUrl</em>.
	 */
	public void setErrorEventsPageUrl(String errorEventsPageUrl)
	{
		this.errorEventsPageUrl = errorEventsPageUrl;
	}

	/**
	 * @param producerHistoryPageUrl
	 *        New value of the parameter <em>producerHistoryPageUrl</em>.
	 */
	public void setProducerHistoryPageUrl(String producerHistoryPageUrl)
	{
		this.producerHistoryPageUrl = producerHistoryPageUrl;
	}

	/**
	 * @param policyHistoryPageUrl
	 *        New value of the parameter <em>policyHistoryPageUrl</em>.
	 */
	public void setPolicyHistoryPageUrl(String policyHistoryPageUrl)
	{
		this.policyHistoryPageUrl = policyHistoryPageUrl;
	}

	/**
	 * @param preCalcCompHistoryPageUrl
	 *        New value of the parameter <em>preCalcCompHistoryPageUrl</em>.
	 */
	public void setPreCalcCompHistoryPageUrl(String preCalcCompHistoryPageUrl)
	{
		this.preCalcCompHistoryPageUrl = preCalcCompHistoryPageUrl;
	}

	/**
	 * @param sessionData
	 *        New value of the parameter <em>sessionData</em>.
	 */
	public void setSessionData(BWSessionData sessionData)
	{
		this.sessionData = sessionData;
	}

	/**
	 * Record the page identified as <em>pageUrl</em> in history.
	 * <p>
	 * In order for a page to be successfully tracked, it must be supported in
	 * Navigation Managment, as indicated by inclusion in the list
	 * <em>supportedPages</em>. <br>
	 * Additionaly, a page is ignored, if it should be recognized as the
	 * currently-displayed page. This prevents it from being recorded in history
	 * multiple times, when it is being submitted or refreshed.
	 */
	public void trackPageDisplay(String pageUrl, boolean isNavigationToPendingEventsSupported, boolean isNavigationToErrorEventsSupported)
	{
		if (history == null || maxHistoryLength < 1)
			return;

		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		BWNavigationHistoryEvent newEvent = new BWNavigationHistoryEvent(userContext, pageUrl, isNavigationToPendingEventsSupported, isNavigationToErrorEventsSupported);
		history.push(newEvent);
	}

	/**
	 * @return A flag indicating whether the return navigation to Pending
	 *         Events, or to Error Events, should render the target page in the
	 *         browser's top frame, i.e. with no quick tabs.
	 */
	public boolean isReturnNavigationToTopFrame()
	{
		if (history == null)
			return true;

		try
		{
			BWNavigationHistoryEvent prevPageEvent = (BWNavigationHistoryEvent) history.peekPrevious();
			return prevPageEvent.isRenderedInTopFrame();
		}
		catch (EmptyStackException e)
		{
			return true;
		}
	}

	/**
	 * @return A flag indicating whether the current state of the history allows
	 *         direct return to the Pending Events page, and thus whether the
	 *         corresponding <em>Return</em> button should be rendered.
	 */
	public boolean isReturnToPendingEventsApplicable()
	{
		if (pendingEventsPageUrl == null || history == null)
			return false;

		try
		{
			BWNavigationHistoryEvent currPageEvent = (BWNavigationHistoryEvent) history.peek();
			boolean isReturnSupported = currPageEvent.isNavigationToPendingEventsSupported();

			BWNavigationHistoryEvent prevPageEvent = (BWNavigationHistoryEvent) history.peekPrevious();
			String prevPageUrl = prevPageEvent.getPageUrl();

			return isReturnSupported && prevPageUrl.equals(pendingEventsPageUrl);
		}
		catch (EmptyStackException e)
		{
			return false;
		}
	}

	/**
	 * Respond to a click on the <em>Return</em> button, by navigating to the
	 * Pending Events page.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String returnToPendingEvents()
	{
		// Pop History Events up to and including the one representing
		// most-recently displayed Pending Events page.
		if (history != null && !history.isEmpty())
		{
			BWNavigationHistoryEvent event = null;

			do
			{
				event = (BWNavigationHistoryEvent) history.pop();
			}
			while (!history.isEmpty() && !event.getPageUrl().equals(pendingEventsPageUrl));

			restoreContext(event);
		}

		// Navigate to Pending Events.
		return "PendingEvents";
	}

	/**
	 * @return A flag indicating whether the current state of the history allows
	 *         direct return to the Error Events page, and thus whether the
	 *         corresponding <em>Return</em> button should be rendered.
	 */
	public boolean isReturnToErrorEventsApplicable()
	{
		if (errorEventsPageUrl == null || history == null)
			return false;

		try
		{
			BWNavigationHistoryEvent currPageEvent = (BWNavigationHistoryEvent) history.peek();
			boolean isReturnSupported = currPageEvent.isNavigationToErrorEventsSupported();

			BWNavigationHistoryEvent prevPageEvent = (BWNavigationHistoryEvent) history.peekPrevious();
			String prevPageUrl = prevPageEvent.getPageUrl();

			return isReturnSupported && prevPageUrl.equals(errorEventsPageUrl);
		}
		catch (EmptyStackException e)
		{
			return false;
		}
	}

	/**
	 * Respond to a click on the <em>Return</em> button, by navigating to the
	 * Error Events page.
	 * 
	 * @return String literal used for JSF navigation.
	 */
	public String returnToErrorEvents()
	{
		// Pop History Events up to and including the one representing
		// most-recently displayed Error Events page.
		if (history != null && !history.isEmpty())
		{
			BWNavigationHistoryEvent event = null;

			do
			{
				event = (BWNavigationHistoryEvent) history.pop();
			}
			while (!history.isEmpty() && !event.getPageUrl().equals(errorEventsPageUrl));

			restoreContext(event);
		}

		// Navigate to Error Events.
		return "ErrorEvents";
	}

	/**
	 * Restore User Context to the state equivalent to that captured at the time
	 * <em>event</em> had occurred.
	 */
	private void restoreContext(BWNavigationHistoryEvent event)
	{
		// Restore Session Context.
		BWUserContext userContext = (BWUserContext) sessionData.getUserContext();
		int mode = event.restoreContext(userContext);

		// Rebuild Summary Bar.
		switch (mode)
		{
			/*case MODE_POLICY:
				sessionData.initPolicy(userContext.getCurrentPolicy());
				break;

			case MODE_CASE:
				sessionData.initPolicy(userContext.getCurrentPolicy());
				break;

			case MODE_PRODUCER:
				sessionData.initProducer(userContext.getCurrentProducer());
				break;

			case MODE_OFFICE:
				sessionData.initAgency(userContext.getCurrentAgency());
				break;

			case MODE_TEMPLATE:
				sessionData.initTemplate(userContext.getCurrentAgentTemplate());
				break;*/

			default:
				sessionData.initGeneral();
		}
	}

	/**
	 * @return A flag indicating whether the current page (i.e. the one
	 *         corresponding to the top stack frame) has been displayed by
	 *         navigation from Producer History.
	 */
	public boolean hasArrivedFromProducerHistory()
	{
		try
		{
			BWNavigationHistoryEvent prevPageEvent = (BWNavigationHistoryEvent) history.peekPrevious();
			return prevPageEvent.getPageUrl().equals(producerHistoryPageUrl);
		}
		catch (EmptyStackException e)
		{
			return false;
		}
	}

	/**
	 * @return A flag indicating whether the current page (i.e. the one
	 *         corresponding to the top stack frame) has been displayed by
	 *         navigation from Producer History.
	 */
	public boolean hasArrivedFromPolicyHistory()
	{
		try
		{
			BWNavigationHistoryEvent prevPageEvent = (BWNavigationHistoryEvent) history.peekPrevious();
			return prevPageEvent.getPageUrl().equals(policyHistoryPageUrl);
		}
		catch (EmptyStackException e)
		{
			return false;
		}
	}

	/**
	 * @return A flag indicating whether the current page (i.e. the one
	 *         corresponding to the top stack frame) has been displayed by
	 *         navigation from Precalculated Compensation History.
	 */
	public boolean hasArrivedFromPreCalcCompHistory()
	{
		try
		{
			BWNavigationHistoryEvent prevPageEvent = (BWNavigationHistoryEvent) history.peekPrevious();
			return prevPageEvent.getPageUrl().equals(preCalcCompHistoryPageUrl);
		}
		catch (EmptyStackException e)
		{
			return false;
		}
	}
}