package com.csc.fsg.life.rest.pplus.response;

import com.csc.fsg.life.rest.pplus.model.Policy;

/* Modifications: ENH1359 */

public class PolicySummaryResponse extends PPlusBaseResponse {

	private Policy policy;

	public Policy getPolicyData() {
		return policy;
	}

	public void setPolicyData(Policy policy) {
		this.policy = policy;
	}
}
