package com.csc.fsg.life.rest.pplus.controller;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.Link;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.common.config.PerformanceLogEffectiveConfig;
import com.csc.fsg.life.common.util.ApplicationContextUtils;
import com.csc.fsg.life.rest.config.RuntimeBehaviorConfig;
import com.csc.fsg.life.rest.exception.BadRequestException;
import com.csc.fsg.life.rest.model.SimplifiedLink;
import com.csc.fsg.life.rest.param.ParamBuilder;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.service.RestService;

/* Modifications: T0234 */

abstract public class PPlusBaseController
{
	protected static final String QUERY_START = "_start";
	protected static final String QUERY_NUM = "_num";
	protected static final String QUERY_COUNT = "_count";
	protected static final String QUERY_VIEW_ID = "_view-id";

	protected static final String LINK_REL_DETAIL = "detail";
	protected static final String LINK_REL_SUMMARY = "summary";

	protected final Log log = LogFactory.getLog("com.csc.fsg");

	@Autowired
	private ParamBuilder paramBuilder = null;

	@Autowired
	private RuntimeBehaviorConfig behaviorConfig = null;

	protected Object getBean(String name)
	{
		Object bean = ApplicationContextUtils.getBean(name);
		return bean;
	}

	protected <T> T getBean(Class<T> requiredType)
	{
		T bean = ApplicationContextUtils.getBean(requiredType);
		return bean;
	}

	protected RestServiceParam init()
	{
		if (behaviorConfig.isPplusLoggingEnabled()) {
			PerformanceLogEffectiveConfig logConfigBean = getBean(PerformanceLogEffectiveConfig.class);
			logConfigBean.setLoggingEnabledAtServiceLevel(true);
		}
		
		return paramBuilder.buildRestServiceParam();
	}

	protected String cleanUpQuery(String href)
	{
		return href.replaceAll("/\\?", "?");
	}

	protected Link cleanUpQuery(Link link)
	{
		String corePart = cleanUpQuery(link.getHref());
		return Link.of(corePart, link.getRel());
	}

	protected String stripQueryParams(String href)
	{
		href = cleanUpQuery(href);

		String[] parts = null;
		if (href.contains("/?"))
			parts = href.split("/\\?");
		else
			parts = href.split("\\?");

		return parts[0];
	}

	protected Link stripQueryParams(Link link)
	{
		String corePart = stripQueryParams(link.getHref());
		return Link.of(corePart, link.getRel());
	}

	protected String stripQueryParam(String href, String paramName)
	{
		href = cleanUpQuery(href);

		String[] parts = href.split("[\\?&]");
		boolean isFirstParam = true;
		String pattern = paramName + '=';

		StringBuilder buf = new StringBuilder();
		for (String part : parts) {
			if (!part.startsWith(pattern)) {
				if (buf.length() > 0) {
					if (isFirstParam) {
						isFirstParam = false;
						buf.append('?');
					}
					else {
						buf.append('&');
					}
				}

				buf.append(part);
			}
		}

		return buf.toString();
	}

	protected Link stripQueryParam(Link link, String paramName)
	{
		String corePart = stripQueryParam(link.getHref(), paramName);
		return Link.of(corePart, link.getRel());
	}

	protected String stripQueryParam(String href, String paramName, String paramValue)
	{
		href = cleanUpQuery(href);

		String[] parts = href.split("[\\?&]");
		boolean isFirstParam = true;
		String pattern = paramName + '=' + paramValue;

		StringBuilder buf = new StringBuilder();
		for (String part : parts) {
			if (!part.equals(pattern)) {
				if (buf.length() > 0) {
					if (isFirstParam) {
						isFirstParam = false;
						buf.append('?');
					}
					else {
						buf.append('&');
					}
				}

				buf.append(part);
			}
		}

		return buf.toString();
	}

	protected Link stripQueryParam(Link link, String paramName, String paramValue)
	{
		String corePart = stripQueryParam(link.getHref(), paramName, paramValue);
		return Link.of(corePart, link.getRel());
	}

	protected Link simplifyLink(Link link)
	{
		return new SimplifiedLink(link);
	}

	protected int getFirstItemIdx(Integer _start)
	{
		if (_start == null)
			return RestService.DEFAULT_FIRST_ITEM - 1;

		int startValue = _start.intValue() - 1;
		if (startValue < 0)
			throw new BadRequestException("Invalid value of parameter '_start'; if this parameter is provided, its value must be greater than 0");

		return startValue;

	}

	protected int getMaxItems(Integer _num)
	{
		if (_num == null)
			return RestService.DEFAULT_MAX_ITEMS;

		int numValue = _num.intValue();
		if (numValue < 1)
			throw new BadRequestException("Invalid value of parameter '_num'; if this parameter is provided, its value must be greater than 0");

		return numValue;
	}
	
	protected String buildErrorMessage(Object obj) {
		String errorMessage = null;
		if (obj instanceof BusinessException) {
			List<BusinessMessage> messages = ((BusinessException) obj).getMessages();
			if (messages != null && messages.size() > 0) {
				for (BusinessMessage businessMessage : messages) {
					if (errorMessage != null && errorMessage.trim().length() != 0)
						errorMessage = errorMessage + ", " + businessMessage.getCode() + "-" + businessMessage.getMessage();
					else
						errorMessage = businessMessage.getCode() + " " + businessMessage.getMessage();
				}
				return errorMessage;
			}
		} 
		return errorMessage;
	}
}
