package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.PolicyCoverage;

/* Modifications: ENH1359 */

public class PolicyCoverageSequenceResponse extends PPlusBaseResponse{
	
	private List<PolicyCoverage> policyCoverageList;

	public List<PolicyCoverage> getPolicyCoverageList() {
		return policyCoverageList;
	}

	public void setPolicyCoverageList(List<PolicyCoverage> policyCoverageList) {
		this.policyCoverageList = policyCoverageList;
	}
}
