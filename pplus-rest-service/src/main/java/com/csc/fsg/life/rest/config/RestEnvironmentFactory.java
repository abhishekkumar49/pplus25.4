package com.csc.fsg.life.rest.config;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.common.config.ApplicationEnvironmentBean;
import com.csc.fsg.life.rest.exception.BadRequestException;

@Component
public class RestEnvironmentFactory
{
	private Map<String, ApplicationEnvironmentBean> envMap = new HashMap<>();

	@Autowired
	private void init(List<ApplicationEnvironmentBean> environments)
	{
		for (ApplicationEnvironmentBean env : environments) {
			String envId = env.getName();
			envMap.put(envId, env);
		}
	}

	public ApplicationEnvironmentBean getEnvironment(String envId)
	{
		if (envMap.containsKey(envId))
			return envMap.get(envId);
		else
			throw new BadRequestException("Invalid Environment Id configured");
	}
}
