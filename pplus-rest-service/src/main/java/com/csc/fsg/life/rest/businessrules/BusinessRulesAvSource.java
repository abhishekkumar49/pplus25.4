package com.csc.fsg.life.rest.businessrules;

import java.util.Map;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.rest.annotation.RestProperty;
import com.csc.fsg.life.rest.param.RestServiceParam;

/* Modifications: ENH1332 */

public interface BusinessRulesAvSource
{
	public Map<String, String> getCoreAndDisplayValues(RestServiceParam restParam, RestProperty restProperty)
			throws BusinessException;
}
