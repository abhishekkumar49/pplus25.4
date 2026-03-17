package com.csc.fsg.life.pplus.producttraining.model;

import jakarta.xml.bind.annotation.XmlRootElement;

/* Modifications:T0258 */
@XmlRootElement
public class ProducerNsccRejectCd {
	private String nsccReject;

	ProducerNsccRejectCd() {

	}

	public ProducerNsccRejectCd(String nsccReject) {
		this.nsccReject = nsccReject;
	}

	/**
	 * @return the nsccReject
	 */
	public String getNsccReject() {
		return nsccReject;
	}

	/**
	 * @param nsccReject
	 *            the nsccReject to set
	 */
	public void setNsccReject(String nsccReject) {
		this.nsccReject = nsccReject;
	}

}
