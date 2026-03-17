package com.csc.fsg.life.rest.pplus.response;

import java.util.List;
import com.csc.fsg.life.rest.pplus.model.PolicyServicingProducer;
import com.csc.fsg.life.rest.pplus.model.PolicyServicingProducerHierarchy;

/* Modifications: ENH1385*/

public class PolicyServicingProducerResponse {

	private List<PolicyServicingProducer> policyServicingProducerList;

	private List<PolicyServicingProducerHierarchy> policyServicingProducerHierarchyList;

	public List<PolicyServicingProducer> getPolicyServicingProducerList() {
		return policyServicingProducerList;
	}

	public void setPolicyServicingProducerList(List<PolicyServicingProducer> policyServicingProducerList) {
		this.policyServicingProducerList = policyServicingProducerList;
	}

	public List<PolicyServicingProducerHierarchy> getPolicyServicingProducerHierarchyList() {
		return policyServicingProducerHierarchyList;
	}

	public void setPolicyServicingProducerHierarchyList(
			List<PolicyServicingProducerHierarchy> policyServicingProducerHierarchyList) {
		this.policyServicingProducerHierarchyList = policyServicingProducerHierarchyList;
	}
}