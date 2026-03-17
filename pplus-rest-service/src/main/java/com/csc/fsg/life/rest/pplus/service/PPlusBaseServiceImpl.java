package com.csc.fsg.life.rest.pplus.service;

import java.util.Arrays;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.common.util.ApplicationContextUtils;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.service.RestService;

/* Modifications: T0243, ENH1332 */

abstract public class PPlusBaseServiceImpl
	implements RestService
{
	static private final String EMPTY = "";
	static private final Integer ZERO = Integer.valueOf(0);

	protected final Log log = LogFactory.getLog("com.csc.fsg");

	public Object getBean(String name)
	{
		Object bean = ApplicationContextUtils.getBean(name);
		return bean;
	}

	public <T> T getBean(Class<T> requiredType)
	{
		T bean = ApplicationContextUtils.getBean(requiredType);
		return bean;
	}

	public boolean isEqual(Object o1, Object o2)
	{
		if (o1 == null && o2 == null)
			return true;
		if (o1 instanceof byte[] && o2 instanceof byte[])
			return Arrays.equals((byte[]) o1, (byte[]) o2);

		// Treat empty string as equivalent to null
		if (EMPTY.equals(o1) && o2 == null)
			return true;
		if (o1 == null && EMPTY.equals(o2))
			return true;

		// Treat numeric zero as equivalent to null
		if (ZERO.equals(o1) && o2 == null)
			return true;
		if (o1 == null && ZERO.equals(o2))
			return true;

		if (o1 == null || o2 == null)
			return false;
		return o1.equals(o2);
	}

	protected String getProductMisdeploymentMessage(String productCode)
	{
		return "Support for product " + productCode + " has not been deployed";
	}

	/**
	 * This method provides common service initialization service
	 */
	protected void initializeUserContext(RestServiceParam restParam)
		throws BusinessServiceException
	{
		initializeUserContext(restParam, null);
	}

	/**
	 * This method provides common service initialization service
	 */
	protected void initializeUserContext(RestServiceParam restParam, String carrierCode)
		throws BusinessServiceException
	{
		
	}
	
	@SuppressWarnings("rawtypes")
	public boolean validateFieldValueFromAVM(UserContext userContext, Class objClass, String fieldName, String value) {
		List<String> coreValues = AllowableValuesHelper.getCoreValues(userContext, objClass, fieldName);
		if (coreValues.contains(value.toUpperCase()))
			return true;
		else
			return false;
	}
}
