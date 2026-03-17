package com.csc.fsg.life.rest.pplus.service;

import jakarta.annotation.PostConstruct;

import org.springframework.stereotype.Service;

//Custom service name is used in order to prevent matching against the pattern used for creation of AOP proxies.
@Service("CoreServiceComponent")
public class CoreServiceImpl
	extends PPlusBaseServiceImpl
	implements CoreService
{
	static private CoreService instance = null;

	static public CoreService getInstance()
	{
		return instance;
	}

	@PostConstruct
	private void init()
	{
		instance = this;
	}
}
