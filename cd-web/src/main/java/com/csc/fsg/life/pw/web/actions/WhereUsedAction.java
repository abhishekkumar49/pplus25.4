package com.csc.fsg.life.pw.web.actions;

import java.util.HashMap;
import java.util.List;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.web.controller.BaseAction;
import com.csc.fsg.life.pw.web.controller.IRequest;
import com.csc.fsg.life.pw.web.controller.IResponse;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.environment.WhereUsedAssistent;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;

/* Modifications: PPLUSREL1301-1957 */

public class WhereUsedAction extends BaseAction {

	private static Log _log = PWServerLogManager.getLog(WhereUsedAction.class
	        .getPackage().getName());
	
	public void process(IRequest reqObj, IResponse res) throws Exception {
		HashMap req = reqObj.getRequest();
		
		// refactor plan key.
		String planCriteriaStream = getRequestParam(req, PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY);
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(new MapStream(planCriteriaStream));
		
		_log.info("User " + reqObj.getUser().getUserId() + " is calling where used on <"
				+ planCriteria.getFullPlanKey("|") + ">" + " table " + planCriteria.getTablePtrId()
				+ " subset " + planCriteria.getTablePtrSubset());

		WhereUsedAssistent wua = new WhereUsedAssistent(EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment()));
		List<String> whereUsedRows = wua.whereUsed(planCriteria);
		
		if (whereUsedRows != null && whereUsedRows.size() > 0) {
			for (int i = 0; i < whereUsedRows.size(); i++)
				res.println(whereUsedRows.get(i));
		} else
			res.println("");
	}
}