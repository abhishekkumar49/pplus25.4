package com.csc.fsg.life.webapp.pplus.ws;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
/* Modifications: ENH1250 */

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "companyCode",
    "agentId"
})
@XmlRootElement(name = "statusRequest")
public class StatusRequest {

	@XmlElement(required=true, nillable=false)
	protected String companyCode;
	@XmlElement(required=true, nillable=false)
	protected String agentId;
	/**
	 * @param companyCode the companyCode to set
	 */
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	/**
	 * @param agentId the agentId to set
	 */
	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}
	/**
	 * @return the companyCode
	 */
	public String getCompanyCode() {
		return companyCode;
	}
	/**
	 * @return the agentId
	 */
	public String getAgentId() {
		return agentId;
	}

}
