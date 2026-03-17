package com.csc.fsg.life.rest.shiro.security;

import java.util.Map;

import jakarta.servlet.Filter;

import org.apache.shiro.lang.util.Nameable;
//import org.apache.shiro.lang.util.Nameable;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.apache.shiro.util.CollectionUtils;
import org.apache.shiro.web.filter.authc.AnonymousFilter;
import org.apache.shiro.web.filter.authz.PermissionsAuthorizationFilter;
import org.apache.shiro.web.filter.mgt.DefaultFilterChainManager;
import org.apache.shiro.web.filter.mgt.FilterChainManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

import com.csc.fsg.life.rest.security.SecurityConfig;

/* Modifications: T0243 */

public class ShiroFilterFactory
	extends ShiroFilterFactoryBean
{
	@Autowired
//	@Qualifier("cognitoSecurityConfig")
	private SecurityConfig securityConfig = null;

	@Autowired
	private AnonymousFilter anonymousFilter = null;

	@Autowired
	private PermissionsAuthorizationFilter permissionsFilter = null;

	@Override
	protected FilterChainManager createFilterChainManager()
	{
		DefaultFilterChainManager manager = new DefaultFilterChainManager();
		Map<String, Filter> defaultFilters = manager.getFilters();

		defaultFilters.put("anon", anonymousFilter);
		defaultFilters.put(securityConfig.getShiroFilterName(), permissionsFilter);

		// Apply the acquired and/or configured filters:
		Map<String, Filter> filters = getFilters();
		if (!CollectionUtils.isEmpty(filters)) {
			for (Map.Entry<String, Filter> entry : filters.entrySet()) {
				String name = entry.getKey();
				Filter filter = entry.getValue();
				if (filter instanceof Nameable)
					((Nameable) filter).setName(name);

				manager.addFilter(name, filter, false);
			}
		}

		Map<String, String> chains = getFilterChainDefinitionMap();
		if (!CollectionUtils.isEmpty(chains)) {
			for (Map.Entry<String, String> entry : chains.entrySet()) {
				String url = entry.getKey();
				String chainDefinition = entry.getValue();
				manager.createChain(url, chainDefinition);
			}
		}

		return manager;
	}
}
