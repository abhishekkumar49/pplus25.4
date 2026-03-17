package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.pplus.arch.bo.PcrModel;
import com.csc.fsg.life.pplus.context.PPlusUserContext;

/* Modifications: T0202 */

@Service("policyDepositsQTService")
public class PolicyDepositsQTServiceImpl extends MasterPolicyService
    implements PolicyDepositsQTService
{

	@Override
	public List<PcrModel> selectListFromPCR(PcrModel model, PPlusUserContext context)
			throws DataAccessException {
		return this.masterSelectListFromPCR(model, context);
	}

	
}
