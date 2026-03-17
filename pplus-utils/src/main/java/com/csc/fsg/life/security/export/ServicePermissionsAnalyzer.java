package com.csc.fsg.life.security.export;

import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;

import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;

/* Modifications: ENH1220P */

@SuppressWarnings("deprecation")
public class ServicePermissionsAnalyzer
{
	protected List<ServicePermissionsData> buildServicePermissionData()
		throws ClassNotFoundException, IOException
	{
		List<ServicePermissionsData> permissionData = new ArrayList<>();

		List<Class<? extends Service>> serviceClasses = getServiceClasses();
		for (Class<? extends Service> serviceClass : serviceClasses) {
			ServicePermissionsData permissionsData = buildPermissionsData(serviceClass);
			if (permissionsData != null)
				permissionData.add(permissionsData);
		}

		sortByServiceClassName(permissionData);
		return permissionData;
	}

	private void sortByServiceClassName(List<ServicePermissionsData> permissionData)
	{
		Comparator<ServicePermissionsData> comparator = new Comparator<ServicePermissionsData>() {
			public int compare(ServicePermissionsData sp1, ServicePermissionsData sp2) {
				String name1 = sp1.getServiceClassName();
				String name2 = sp2.getServiceClassName();
				return name1.compareTo(name2);
			}
		};

		Collections.sort(permissionData, comparator);
	}

	@SuppressWarnings("unchecked")
	private List<Class<? extends Service>> getServiceClasses()
		throws ClassNotFoundException, IOException
	{
		List<Class<? extends Service>> classes = new ArrayList<Class<? extends Service>>();

		ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
		ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver(classLoader);
		Resource[] results = resolver.getResources("classpath*:com/csc/fsg/life/pplus/**/*.class");

		URL[] urls = new URL[results.length];
		for (int i = 0, n = results.length; i < n; i++)
			urls[i] = results[i].getURL();

		URLClassLoader urlClassLoader = null;

		try {
			urlClassLoader = new URLClassLoader(urls, classLoader);
			for (int i = 0, n = urls.length; i < n; i++) {
				String urlString = urls[i].toExternalForm();
				String className = urlString.substring(urlString.indexOf("com/csc/fsg/life/pplus/"));
				int dotIdx = className.lastIndexOf('.');
				if (dotIdx >= 0)
					className = className.substring(0, dotIdx);
				className = className.replaceAll("/", ".");

				try {
					Class<?> loadedClass = urlClassLoader.loadClass(className);
					if (isServiceClass(loadedClass))
						classes.add((Class<? extends Service>) loadedClass);
				}
				catch (NoClassDefFoundError e) {
				}
			}
		}
		finally {
			if (urlClassLoader != null)
				urlClassLoader.close();
		}

		return classes;
	}

	private boolean isServiceClass(Class<?> loadedClass)
	{
		return loadedClass.isInterface()
			&& Service.class.isAssignableFrom(loadedClass);
	}

	private ServicePermissionsData buildPermissionsData(Class<? extends Service> serviceClass)
	{
		ServicePermissionsData permissionsData = null;
		ServiceMetaData classMetadata = serviceClass.getAnnotation(ServiceMetaData.class);

		String functionalId = "";
		if (classMetadata != null)
			functionalId = classMetadata.functionalId();

		permissionsData = new ServicePermissionsData(serviceClass, functionalId);

		Map<Method, String> methodData = buildMethodData(serviceClass);
		if (!methodData.isEmpty())
			for (Map.Entry<Method, String> entry : methodData.entrySet())
				permissionsData.addMethodPermission(entry.getKey(), functionalId, entry.getValue());

		if (permissionsData != null
		&& !permissionsData.getMethodPermissions().isEmpty())
			return permissionsData;
		else
			return null;
	}

	private Map<Method, String> buildMethodData(Class<? extends Service> serviceClass)
	{
		Map<Method, String> methodData = new HashMap<>();
		Method[] methods = serviceClass.getMethods();

		for (Method method : methods) {
			if (method.getDeclaringClass().equals(serviceClass)) {
				ServiceMetaData methodMetadata = method.getAnnotation(ServiceMetaData.class);
				String eventType = "";
				if (methodMetadata != null)
					eventType = getEventType(methodMetadata);
	
				methodData.put(method, eventType);
			}
		}

		return methodData;
	}

	private String getEventType(ServiceMetaData methodMetadata)
	{
		ServiceEventType serviceEventType = methodMetadata.serviceEventType();

		if (serviceEventType == ServiceEventType.NONE)
			return methodMetadata.eventType().trim();
		else
			return serviceEventType.toString();
	}
}
