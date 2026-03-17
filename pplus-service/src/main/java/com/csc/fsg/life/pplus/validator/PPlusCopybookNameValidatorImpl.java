package com.csc.fsg.life.pplus.validator;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.biz.copyobject.CopybookMap;
import com.csc.fsg.life.validator.CopybookNameValidator;
import com.csc.fsg.life.validator.InvalidCopybookNameException;

/* Modifications: T0235, T0247 */

/**
 * PPlus implementation class for validating the name of copybook from the list
 * created by copybookContext.xml. This validation ensures that no unknown
 * copybook name is returned when accessing the name of copybook
 */
@Component
public class PPlusCopybookNameValidatorImpl implements CopybookNameValidator {
	private Map<String, String> copybookNames;

	@Autowired
	private void init(CopybookMap copybookMapBean) {
		copybookNames = new HashMap<String, String>();
		for (Object name : copybookMapBean.getCopybookMap().values()) {
			copybookNames.put((String) name, (String) name);
		}
		copybookNames = Collections.unmodifiableMap(copybookNames);
	}

	@Override
	public void validateCopybookName(String copybookName) throws InvalidCopybookNameException {
		if (!copybookNames.containsKey(copybookName))
			throw new InvalidCopybookNameException("Invalid Copybook name");
	}
}