package com.csc.fsg.life.rest.pplus.model;

import java.util.List;

/* Modifications: ENH1299, ENH1332 */

public class AgreementResource extends ResourceWrapper {

	private List<Agreement> activeAgreements;

	public List<Agreement> getActiveAgreements() {
		return activeAgreements;
	}

	public void setActiveAgreements(List<Agreement> activeAgreements) {
		this.activeAgreements = activeAgreements;
	}
}
