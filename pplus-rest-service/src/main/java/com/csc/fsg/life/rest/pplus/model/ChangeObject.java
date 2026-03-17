package com.csc.fsg.life.rest.pplus.model;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.rest.annotation.RestProperty;
import com.csc.fsg.life.rest.exception.BadRequestException;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;
import com.csc.fsg.life.rest.model.JsonSchemaAwareContainer;
import com.fasterxml.jackson.annotation.JsonProperty;

/* Modifications: ENH1332 */

public class ChangeObject
	extends JsonSchemaAwareContainer 
{
	public static final String ROOT = "";
	private static final String GET = "get";

	static public void validate(Class<?> requestClass, ChangeObject changeObject)
	{
		ArrayList<String> invalidFields = new ArrayList<String>();
		ArrayList<String> nonUpdatableFields = new ArrayList<String>();
		ArrayList<String> missingRequiredFields = new ArrayList<String>();

		Set<String> cMethods = new HashSet<String>();
		Set<String> cRequiredMethods = new HashSet<String>();
		Set<String> cReadOnlyMethods = new HashSet<String>();
		Set<String> cAliases = new HashSet<String>();
		Set<String> cReadOnlyAliases = new HashSet<String>();
		Map<String, String> cMethods2Aliases = new HashMap<>();
		Map<String, String> oMethods2Aliases = new HashMap<>();
		Set<String> oMethodValues = new HashSet<String>();
		Set<String> oAliasValues = new HashSet<String>();
		
		parseRequestClass(requestClass, cMethods, cAliases, cMethods2Aliases, cReadOnlyMethods, cReadOnlyAliases, cRequiredMethods);
		parseChangeObject(changeObject, oMethodValues, oAliasValues, oMethods2Aliases);

		checkInvalidFields("", oMethodValues, oMethods2Aliases, cMethods, cAliases,	cReadOnlyMethods, cReadOnlyAliases, invalidFields, nonUpdatableFields);

		checkMissingFields("", cRequiredMethods, cMethods2Aliases, oMethodValues, oAliasValues,	missingRequiredFields);
		
		processErrorMessages(invalidFields, nonUpdatableFields, missingRequiredFields);
	}

	static public void validate(Class<?> requestClass, ChangeObject changeObject, String prefix, ArrayList<String> invalidFields, 
								ArrayList<String> nonUpdatableFields, ArrayList<String> missingRequiredFields)
	{
		Set<String> cMethods = new HashSet<String>();
		Set<String> cRequiredMethods = new HashSet<String>();
		Set<String> cReadOnlyMethods = new HashSet<String>();
		Set<String> cAliases = new HashSet<String>();
		Set<String> cReadOnlyAliases = new HashSet<String>();
		Map<String, String> cMethods2Aliases = new HashMap<>();
		Map<String, String> oMethods2Aliases = new HashMap<>();
		Set<String> oMethodValues = new HashSet<String>();
		Set<String> oAliasValues = new HashSet<String>();
		
		parseRequestClass(requestClass, cMethods, cAliases, cMethods2Aliases, cReadOnlyMethods, cReadOnlyAliases, cRequiredMethods);
		parseChangeObject(changeObject, oMethodValues, oAliasValues, oMethods2Aliases);

		checkInvalidFields(prefix, oMethodValues, oMethods2Aliases, cMethods, cAliases,	cReadOnlyMethods, cReadOnlyAliases, invalidFields, nonUpdatableFields);

		checkMissingFields(prefix, cRequiredMethods, cMethods2Aliases, oMethodValues, oAliasValues,	missingRequiredFields);
	}
	
	static private void checkMissingFields(String prefix, Set<String> cRequiredMethods, Map<String, String> cMethods2Aliases, Set<String> oMethodValues, Set<String> oAliasValues,
												ArrayList<String> missingRequiredFields)
	{
		for (String method : cRequiredMethods) {
			String alias = cMethods2Aliases.containsKey(method) ? cMethods2Aliases.get(method) : "";
			if (!oMethodValues.contains(method) && !oAliasValues.contains(alias)) {
				if (StringUtils.hasText(alias))
					missingRequiredFields.add(prefix + alias);
				else
					missingRequiredFields.add(prefix + method.substring(3, 4).toLowerCase() + method.substring(4));
				
			}
		}
	}
	
	static private void checkInvalidFields(String prefix, Set<String> oMethodValues, Map<String, String> oMethods2Aliases, Set<String> cMethods, Set<String> cAliases, 
			Set<String> cReadOnlyMethods, Set<String> cReadOnlyAliases, ArrayList<String> invalidFields, ArrayList<String> nonUpdatableFields)
	{
		for (String method : oMethodValues) {
			String alias = oMethods2Aliases.containsKey(method) ? oMethods2Aliases.get(method) : "";
			if (!cMethods.contains(method) && !cAliases.contains(alias)) {
				if (StringUtils.hasText(alias))
					invalidFields.add(prefix + alias);
				else
					invalidFields.add(prefix + method.substring(3, 4).toLowerCase() + method.substring(4));
			} else {
				if (cReadOnlyMethods.contains(method) || cReadOnlyAliases.contains(alias)) {
					if (StringUtils.hasText(alias))
						nonUpdatableFields.add(prefix + alias);
					else
						nonUpdatableFields.add(prefix + method.substring(3, 4).toLowerCase() + method.substring(4));
				}
			}
		}
		
	}
	
	static private void parseChangeObject(ChangeObject changeObject, Set<String> oMethodValues, Set<String> oAliasValues, Map<String, String> oMethods2Aliases)
	{
		Method[] methods = changeObject.getClass().getMethods();
		for (Method method : methods) {
			if (method.getName().startsWith(GET)) {
				try {
					if (changeObject.getClass().getMethod(method.getName()).invoke(changeObject) != null) {
						oMethodValues.add(method.getName());
						JsonProperty jp = method.getAnnotation(JsonProperty.class);
						if (jp != null) {
							oAliasValues.add(jp.value());
							oMethods2Aliases.put(method.getName(), jp.value());
						}
					}
				} catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | SecurityException | NoSuchMethodException e) {
					e.printStackTrace();
				} 
			}
		}

	}
	
	static private void parseRequestClass(Class<?> requestClass, Set<String> cMethods, Set<String> cAliases, Map<String, String> cMethods2Aliases,
										Set<String> cReadOnlyMethods, Set<String> cReadOnlyAliases, Set<String> cRequiredMethods)
	{
		Method[] methods = requestClass.getMethods();
		for (Method method : methods) {
			if (method.getName().startsWith(GET)) {
				try {
					cMethods.add(method.getName());
					JsonProperty jp = method.getAnnotation(JsonProperty.class);
					if (jp != null) {
						cAliases.add(jp.value());
						cMethods2Aliases.put(method.getName(), jp.value());
					}
					
					RestProperty rp = method.getAnnotation(RestProperty.class);
					if (rp != null) {
						if (rp.readOnly()) {
							cReadOnlyMethods.add(method.getName());
							if (jp != null) {
								cReadOnlyAliases.add(jp.value());
							}
						}

						if (rp.required()) {
							cRequiredMethods.add(method.getName());
						}
					}
				} catch (IllegalArgumentException | SecurityException e) {
					e.printStackTrace();
					throw new InternalServerErrorException(e.getMessage());
				} 
			}
		}
	}
	
	static public void processErrorMessages(ArrayList<String> invalidFields, ArrayList<String> nonUpdatableFields, ArrayList<String> missingRequiredFields)
	{
		String errorMessage = null;
		if (!invalidFields.isEmpty())
			errorMessage = "Invalid fields: " + invalidFields.toString();
		if (!nonUpdatableFields.isEmpty()) {
			if (StringUtils.hasText(errorMessage))
				errorMessage += ", Non-updatable fields: " + nonUpdatableFields.toString();
			else
				errorMessage = "Non-updatable fields: " + nonUpdatableFields.toString();
				
		}
		if (!missingRequiredFields.isEmpty()) {
			if (StringUtils.hasText(errorMessage))
				errorMessage += ", Missing required fields: " + missingRequiredFields.toString();
			else
				errorMessage = "Missing required fields: " + missingRequiredFields.toString();
		}
		
		if (errorMessage != null)
			throw new BadRequestException(errorMessage);
	}
}
