package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.PifModel;
import com.csc.fsg.life.pplus.arch.bo.PifModelImpl;
import com.csc.fsg.life.pplus.arch.dao.PifDAO;
import com.csc.fsg.life.pplus.arch.dao.PifDAOImpl;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;

/* Modifications: T0202 */

@Service("caseAddInitService")
public class CaseAddInitServiceImpl extends BusinessService implements
		CaseAddInitService {

	@Override
	public boolean findCaseId(ServiceParam param, PolicyCommission policyComm)
			throws DataAccessException {
		UserContext context = param.getUserContext();

		// Setup key fields.
		PifModel requestData = new PifModelImpl();
		requestData.setCompanyCode(policyComm.getCompanyCode());
		requestData.setPlanId(policyComm.getPlanId());

		List<PifModel> pifList = getPifDao(context).selectListFromPIF(requestData);
		if (pifList.isEmpty())
			return false;

		return true;
	}

	private PifDAO getPifDao(UserContext context) {
		return (new PifDAOImpl(context));
	}
}
