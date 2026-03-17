package com.csc.fsg.life.pplus.producttraining.model;

import jakarta.xml.bind.annotation.XmlRootElement;

/* Modifications:T0258 */
@XmlRootElement
public class ProducerParticipRejectCd
{
    
    private String participReject;
    
    ProducerParticipRejectCd(){
    	
    }

	public ProducerParticipRejectCd(String participReject) {
		this.participReject = participReject;
	}

	/**
	 * @return the participReject
	 */
	public String getParticipReject() {
		return participReject;
	}

	/**
	 * @param participReject the participReject to set
	 */
	public void setParticipReject(String participReject) {
		this.participReject = participReject;
	}
    
}
