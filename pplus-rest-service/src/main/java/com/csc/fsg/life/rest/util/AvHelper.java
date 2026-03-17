package com.csc.fsg.life.rest.util;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.avm.RulesManagerAvmImpl;
import com.csc.fsg.life.biz.meta.MetaDataHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.rest.annotation.RestAnnotationUtils;
import com.csc.fsg.life.rest.annotation.RestPropertyProductInfo;

/* Modifications: ENH1332 */

public class AvHelper
{
	private AvHelper()
	{
	}

	static public String getDisplayValue(UserContext userContext, Class<?> modelClass, String modelProperty, String coreValue)
	{
		Method getMethod = MetaDataHelper.getGetMethod(modelClass, modelProperty);
		RestPropertyProductInfo restAnnotation = RestAnnotationUtils.getPropertyProductInfo(getMethod, userContext.getProductCode());

		if (restAnnotation != null) {
			String avRef = restAnnotation.avRef();

			if (StringUtils.hasText(avRef)) {
				Map<String, String> allValues = getCoreAndDisplayValues(userContext, avRef);
				if (allValues != null) {
					String displayValue = allValues.get(coreValue.trim());
					if (displayValue != null)
						return displayValue;
				}
			}

			Class<?> refClass = restAnnotation.refClass();
			String refProperty = restAnnotation.refProperty();

			if (refClass != Void.class && StringUtils.hasText(refProperty)) {
				String displayValue = AllowableValuesHelper.getDisplayValue(userContext, refClass, refProperty, normalizeAvmKeyValue(coreValue));
				if (displayValue != null)
					return displayValue;
			}
		}

		return coreValue;
	}

	static public String getDisplayValue(UserContext userContext, String avRef, String coreValue)
	{
		return AllowableValuesHelper.getDisplayValue(userContext, avRef, normalizeAvmKeyValue(coreValue));
	}

	static public Map<String, String> getCoreAndDisplayValues(UserContext userContext, String avRef)
	{
		Map<String, String> keys = AllowableValuesHelper.createKeys(userContext);
		Map<String, String> values = RulesManagerAvmImpl.getInstance().getCoreAndDisplayValues(avRef, keys);

		Map<String, String> trimmedKeyValues = new HashMap<>();
		for (Map.Entry<String, String> entry : values.entrySet())
			trimmedKeyValues.put(entry.getKey().trim(), entry.getValue());

		return trimmedKeyValues;
	}

	static private String normalizeAvmKeyValue(String keyValue)
	{
		// This logic reflects the fact, that for blank keys, AVM uses
		// a String value with exactly one space character.
		if (StringUtils.hasText(keyValue))
			return keyValue.trim();
		else
			return " ";
	}
}
