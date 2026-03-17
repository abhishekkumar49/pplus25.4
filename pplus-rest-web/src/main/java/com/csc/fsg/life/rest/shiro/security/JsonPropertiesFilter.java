package com.csc.fsg.life.rest.shiro.security;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import jakarta.servlet.ServletRequest;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.shiro.lang.util.StringUtils;
import org.apache.shiro.authz.Permission;
import org.apache.shiro.authz.permission.WildcardPermission;
import org.apache.shiro.util.AntPathMatcher;
//import org.apache.shiro.util.StringUtils;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.springframework.http.HttpMethod;
import org.springframework.util.StreamUtils;

/**
 * This class is used for filtering the pplus response based on the user role and
 * permission
 */
public class JsonPropertiesFilter
{
	private String[] buildPermissions(String[] configuredPerms, String method)
	{
		if (configuredPerms == null || configuredPerms.length < 1 || !StringUtils.hasText(method))
			return configuredPerms;

		String[] mappedPerms = new String[configuredPerms.length];
		for (int i = 0; i < configuredPerms.length; i++)
			mappedPerms[i] = configuredPerms[i] + ":" + method;

		return mappedPerms;
	}

	/**
	 * This method is use to filter the response option method based on the user
	 * permission
	 */
	protected JSONObject filterOptions(JSONObject json, ServletRequest request, List<Permission> userPermissions, ShiroFilterFactory filterfactory)
	{
		JSONObject value = ((JSONObject) json.get("_options"));
		if (value != null) {
			JSONArray links = (JSONArray) value.get("links");
			Map<String, String> filterDefinition = filterfactory.getFilterChainDefinitionMap();

			for (int i = 0; i < links.size(); i++) {
				String method = (String) ((JSONObject) links.get(i)).get("method");
				String href = (String) ((JSONObject) links.get(i)).get("href");
				String requestUrl = href.substring(href.indexOf(request.getServletContext().getContextPath()) + request.getServletContext().getContextPath().length());
				String permissions = null;
				String[] permission = null;

				AntPathMatcher matcher = new AntPathMatcher();
				for (String key : filterDefinition.keySet()) {
					if (matcher.match(key, requestUrl)) {
						permissions = filterDefinition.get(key);
						if (permissions.indexOf('[') > 0)
							permission = permissions.substring(permissions.indexOf('[') + 1, permissions.indexOf(']')).split(",");

						break;
					}
				}

				if (permission != null) {
					boolean isMatch = false;
					permission = buildPermissions(permission, method);
					for (int k = 0; k < permission.length; k++) {
						WildcardPermission resolve = new WildcardPermission(permission[k]);
						for (int j = 0; j < userPermissions.size(); j++) {
							if (userPermissions.get(j).implies(resolve)) {
								isMatch = true;
								break;
							}
						}

						if (!isMatch) {
							links.remove(i);
							i--;
						}
					}
				}
			}
		}
		
		return json;
	}

	/**
	 * This method is used to filter the links of a response based on the user
	 * permission
	 */
	protected JSONObject filterLinks(JSONObject json, ServletRequest request, List<Permission> userPermissions, ShiroFilterFactory filterfactory)
	{
		JSONObject _links = ((JSONObject) json.get("_links"));
		
		if (_links != null) {
			@SuppressWarnings("unchecked")
			List<String> keySet = new ArrayList<>(_links.keySet());
			Map<String, String> filterDefinition = filterfactory.getFilterChainDefinitionMap();

			for (int i = 0; i < keySet.size(); i++) {
				if (!keySet.get(i).equals("item")) {
					String href = (String) ((JSONObject) _links.get(keySet.get(i))).get("href");
					String requestUrl = href.substring(href.indexOf(request.getServletContext().getContextPath()) + request.getServletContext().getContextPath().length());
					String permissions = null;
					String[] permission = null;

					AntPathMatcher matcher = new AntPathMatcher();
					for (String key : filterDefinition.keySet()) {
						if (matcher.match(key, requestUrl)) {
							permissions = filterDefinition.get(key);
							if (permissions.indexOf('[') > 0)
								permission = permissions.substring(permissions.indexOf('[') + 1, permissions.indexOf(']')).split(",");

							break;
						}
					}
					if (permission != null) {
						permission = buildPermissions(permission, "get");
						boolean isMatch = false;

						for (int k = 0; k < permission.length; k++) {
							WildcardPermission resolve = new WildcardPermission(permission[k]);
							for (int j = 0; j < userPermissions.size(); j++) {
								if (userPermissions.get(j).implies(resolve)) {
									isMatch = true;
									break;
								}
							}

							if (!isMatch) {
								_links.remove(keySet.get(i));
								break;
							}
						}
					}
				}
			}
		}
		

		return json;
	}

	/**
	 * This method is used to get the properties of a particular role from the
	 * user permission file
	 */
	protected JSONArray getProperties(Object role, String fileName)
		throws IOException, ParseException
	{
		JSONParser parser = new JSONParser();
		InputStream fileStream = getClass().getClassLoader().getResourceAsStream(fileName);
		String fileString = StreamUtils.copyToString(fileStream, Charset.defaultCharset());

		Object obj = parser.parse(fileString);
		JSONObject jsonObject = (JSONObject) ((JSONObject) obj).get(ShiroRolePermissionResolver.TENANT_NAME);

		if (jsonObject.get((String) role) == null)
			return new JSONArray();
		else
			return (JSONArray) ((JSONObject) jsonObject.get((String) role)).get("properties");
	}

	/**
	 * This method is used to filter the response both option and data.<br>
	 * This method will call the {@code filterOptionResponse} method and
	 * {@code filterJsonProperties} to filter the response properties.
	 */
	protected JSONObject filterProperties(JSONObject json, ServletRequest request, JSONArray properties)
	{
		StringBuffer reqUrl = ((HttpServletRequest) request).getRequestURL();
		String requestMethod = ((HttpServletRequest) request).getMethod();
		String requestUrl = reqUrl.substring(reqUrl.indexOf(request.getServletContext().getContextPath()) + request.getServletContext().getContextPath().length());

		AntPathMatcher matcher = new AntPathMatcher();
		for (int i = 0; i < properties.size(); i++) {
			JSONObject propertyData = (JSONObject) properties.get(i);
			String propertyUrl = (String) propertyData.get("url");

			if (matcher.match(propertyUrl, requestUrl)) {
				JSONArray methodProperties = (JSONArray) propertyData.get("methodProperty");

				for (int j = 0; j < methodProperties.size(); j++) {
					JSONObject methodProperty = (JSONObject) methodProperties.get(j);
					String method = (String) methodProperty.get("method");

					@SuppressWarnings("unchecked")
					List<String> includeProperties = (List<String>) methodProperty.get("include");
					@SuppressWarnings("unchecked")
					List<String> excludeProperties = (List<String>) methodProperty.get("exclude");

					if (!(requestMethod.equalsIgnoreCase(HttpMethod.OPTIONS.toString())) && (requestMethod.equalsIgnoreCase(method) || method.equalsIgnoreCase("*")))
						filterResponse(json, includeProperties, excludeProperties);

					filterOptionResponse(json, includeProperties, excludeProperties, method);
				}

				break;
			}
		}

		return json;
	}

	private void filterResponse(JSONObject json, List<String> includeProperties, List<String> excludeProperties)
	{
		// If this is a collection of items, then filter properties
		// of each collection element
		JSONObject _links = (JSONObject) json.get("_links");
		if (_links != null) {
			Object item = _links.get("item");

			if (item != null && item instanceof JSONArray) {
				JSONArray itemArray = (JSONArray) item;
				for (Object itemArrayItem : itemArray) {
					JSONObject summary = (JSONObject) ((JSONObject) itemArrayItem).get("summary");
					if (summary != null)
						filterJsonProperties(summary, includeProperties, excludeProperties);
				}

				return;
			}
		}

		// Otherwise filter properties of the received object
		filterJsonProperties(json, includeProperties, excludeProperties);
	}

	/**
	 * This method is use to filter the response properties.
	 */
	private void filterJsonProperties(JSONObject json, List<String> includeProperties, List<String> excludeProperties)
	{
		if (!includeProperties.contains("*")) {
			@SuppressWarnings("unchecked")
			List<String> keys = new ArrayList<>(json.keySet());

			for (String key : keys) {
				boolean isFound = false;
				if (!(key.equalsIgnoreCase("_links") || key.equalsIgnoreCase("_options"))) {
					for (int i = 0; i < includeProperties.size(); i++) {
						if (key.equalsIgnoreCase(includeProperties.get(i))) {
							isFound = true;
							break;
						}
					}

					if (!isFound)
						json.remove(key);
				}
			}
		}

		for (int i = 0; i < excludeProperties.size(); i++)
			json.remove(excludeProperties.get(i));
	}

	/**
	 * This method is used to filter the response options.<br>
	 * This method will call the filterOptionProperties method to filter the
	 * option response
	 */
	private void filterOptionResponse(JSONObject json, List<String> includeProperties, List<String> excludeProperties, String method)
	{
		JSONObject options = (JSONObject) json.get("_options");
		JSONArray links = (JSONArray) options.get("links");
		JSONObject rootProps = (JSONObject) options.get("properties");

		if (method.equalsIgnoreCase(HttpMethod.GET.toString()) || method.equalsIgnoreCase("*"))
			filterOptionProperties(rootProps, includeProperties, excludeProperties);

		for (int i = 0; i < links.size(); i++) {
			String optionMethod = (String) ((JSONObject) links.get(i)).get("method");

			if (optionMethod.equalsIgnoreCase(method) || method.equalsIgnoreCase("*")) {
				JSONObject schema = (JSONObject) ((JSONObject) links.get(i)).get("schema");
				JSONObject properties = (JSONObject) schema.get("properties");
				filterOptionProperties(properties, includeProperties, excludeProperties);
			}
		}
	}

	/**
	 * This method is use to filter the option property of a response.
	 */
	private void filterOptionProperties(JSONObject json, List<String> includeProperties, List<String> excludeProperties)
	{
		if (!includeProperties.contains("*")) {
			@SuppressWarnings("unchecked")
			List<String> keys = new ArrayList<>(json.keySet());

			for (String key : keys) {
				boolean isFound = false;
				for (int i = 0; i < includeProperties.size(); i++) {
					if (key.equalsIgnoreCase(includeProperties.get(i))) {
						isFound = true;
						break;
					}
				}
				if (!isFound)
					json.remove(key);
			}
		}

		for (int i = 0; i < excludeProperties.size(); i++)
			json.remove(excludeProperties.get(i));
	}
}
