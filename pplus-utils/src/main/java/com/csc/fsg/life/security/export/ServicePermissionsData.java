package com.csc.fsg.life.security.export;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* Modifications: ENH1220P */

class ServicePermissionsData
{
	private String serviceClassName = null;
	private String functionalId = null;
	private List<ServiceMethodPermission> methodPermissions = new ArrayList<>();

	protected ServicePermissionsData(Class<?> serviceClass, String functionalId)
	{
		serviceClassName = serviceClass.getCanonicalName();
		this.functionalId = functionalId;
	}

	protected void addMethodPermission(Method method, String functionalId, String eventType)
	{
		String methodSignature = getMethodSignature(method);
		ServiceMethodPermission methodPermission = new ServiceMethodPermission(methodSignature, functionalId, eventType);
		methodPermissions.add(methodPermission);
	}

	private String getMethodSignature(Method method)
	{
		StringBuilder sb = new StringBuilder(method.getName());
		sb.append('(');

		Class<?>[] params = method.getParameterTypes();
		for (int i = 0; i < params.length; i++) {
			sb.append(getTypeName(params[i]));
			if (i < (params.length - 1))
				sb.append(',');
		}

		sb.append(')');
		return sb.toString();
	}

	private String getTypeName(Class<?> type)
	{
		if (type.isArray()) {
			Class<?> typeClass = type;
			int dimensions = 0;

			while (typeClass.isArray()) {
				dimensions++;
				typeClass = typeClass.getComponentType();
			}

			StringBuilder sb = new StringBuilder();
			sb.append(typeClass.getName());
			for (int i = 0; i < dimensions; i++)
				sb.append("[]");

			return sb.toString();
		}

		return type.getName();
	}

	public String getFunctionalId()
	{
		return functionalId;
	}

	protected String getServiceClassName()
	{
		return serviceClassName;
	}

	protected List<ServiceMethodPermission> getMethodPermissions()
	{
		return Collections.unmodifiableList(methodPermissions);
	}
}