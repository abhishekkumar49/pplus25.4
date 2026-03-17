/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

@XmlRootElement(name = "Note")
public class PlanResultNote extends Note implements java.io.Serializable {

	private String oldNotes;
	
	/**
	 * @return the oldNotes
	 */
	public String getOldNotes() {
		return oldNotes;
	}
	
	/**
	 * @param oldNotes the oldNotes to set
	 */
	@XmlTransient
	public void setOldNotes(String oldNotes) {
		this.oldNotes = oldNotes;
	}
	
//	static {
//
//		typeDesc.setXmlType(new javax.xml.namespace.QName(
//				"http://www.csc.com/graphtalk/",
//				">>>>>TXLife>TXLifeResponse>PlanResults>PlanResult>Note"));
//	}
}