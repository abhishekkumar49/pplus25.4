package com.csc.fsg.life.rest.dao;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;

abstract public class BaseDaoImpl
	extends BaseSqlSessionSupport
{
	public BaseDaoImpl(UserContext userContext)
	{
		super(userContext);
	}

	protected String normalizeStringParam(String param)
	{
		if (param == null)
			return null;
		else
			return (param.trim().toUpperCase());
	}

	protected String normalizeDirectoryId(String directoryId)
	{
		if (directoryId == null)
			return null;
		else
			return (DAOUtils.getJustifiedString(directoryId.trim().toUpperCase(), 15));
	}

	protected String normalizeMasterId(String masterId)
	{
		if (masterId == null)
			return null;
		else
			return (DAOUtils.getJustifiedString(masterId.trim().toUpperCase(), 15));
	}
}
