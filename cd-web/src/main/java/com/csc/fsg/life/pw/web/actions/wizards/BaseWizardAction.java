package com.csc.fsg.life.pw.web.actions.wizards;

import java.util.HashMap;

import org.springframework.web.util.HtmlUtils;

import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;

/* Modifications: T0103, ENH961 ,T0120, T0177*/
// ENH961 - improve exception handling
// T0177 - Correct XSS:Reflected issues

public class BaseWizardAction extends BaseAction {

	
	public void process(IRequest reqObj, IResponse out) throws Exception {
		
		HashMap req = reqObj.getRequest();
		String envId = HtmlUtils.htmlEscape(getRequestParam(req,PlanCriteriaTO.ENVIRONMENT_KEY));
		String activeCompany = HtmlUtils.htmlEscape(getRequestParam(req,PlanCriteriaTO.COMPANY_CODE_KEY));
		String tableId = HtmlUtils.htmlEscape(getRequestParam(req,"table_id"));
		String toDo = HtmlUtils.htmlEscape(getRequestParam(req,"to_do"));
		String userName = HtmlUtils.htmlEscape(getRequestParam(req,PlanCriteriaTO.USER_NAME_KEY));
		String projectName = HtmlUtils.htmlEscape(getRequestParam(req,PlanCriteriaTO.PROJECT_NAME_KEY));
		if (projectName != null) {projectName = projectName.toUpperCase();}
		String fieldName = HtmlUtils.htmlEscape(getRequestParam(req,"field_name"));
		String parameters = HtmlUtils.htmlEscape(getRequestParam(req,"parameters"));

		if ((envId == null) || (tableId == null) || (toDo == null)
				|| (userName == null) || (activeCompany == null)) {
			throw new InvalidDataException("Required Parameters Missed!");
		}
		
		WizardManager wm = WizardManagerFactory.getWizardManager(tableId);

		if (wm == null) {
			throw new Exception("Wizard Manager not found for table id <" + tableId + ">");
		}

	
		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);

		wm.setParam(projectName, reqObj.getUser(), environment, activeCompany);

		if (toDo.equals("Load")) {
			String data = wm.loadData();
			out.println(data);
		}else if (toDo.equals("getData")) {
			String dataReceived = wm.getData(fieldName, parameters);
			out.println(dataReceived);
		}else if (toDo.equals("Save")) {
			String wipData = getRequestParam(req,"send_data");
			String response = wm.saveToWip(wipData);
			out.println(response);
		}
	}

}
