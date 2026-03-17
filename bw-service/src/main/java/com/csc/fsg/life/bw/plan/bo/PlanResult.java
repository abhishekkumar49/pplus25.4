/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

import com.csc.fsg.life.common.util.DateHelper;

@XmlRootElement(name = "PlanResult")
public class PlanResult implements java.io.Serializable {
	
	private String planID;
	private String planName;
	private String planType;
	private String planTypeCore;
	private String effectiveDate;
	private String endDate;
	private String oid;
	private String resultOid;
	private String rowGraphic;
	private String processDate;
	private String agentDisplay;
	private String role;	
	private String lob;
	private String unLock;
	private String amount;
	private String planBypass;
	private String returnNoteStatus;
	private String overrideStatus;
	private String url;	
	private PlanResultOverride override;
	private boolean amountRendered;
	private boolean notesRendered;
	private boolean selected;
	private String oldAmount;	
	private PlanResultNote returnNote;
	
	/**
	 * @return the url
	 */
	public String getUrl() {
		return url;
	}
	
	/**
	 * @param value
	 * the url to set
	 */
	public void setUrl(String value) {

		this.url = value;
	}

	/**
	 * @return the returnNotestatus
	 */
	public String getReturnNoteStatus() {
		return returnNoteStatus;
	}

	/**
	 * @param returnNotestatus
	 *            the returnNotestatus to set
	 */
	public void setReturnNoteStatus(String returnNoteStatus) {
		this.returnNoteStatus = returnNoteStatus;
	}

	/**
	 * @return the overrideStatus
	 */
	public String getOverrideStatus() {
		return overrideStatus;
	}

	/**
	 * @param overrideStatus the overrideStatus to set
	 */
	public void setOverrideStatus(String overrideStatus) {
		this.overrideStatus = overrideStatus;
	}

	/**
	 * @return the returnNote
	 */
	public PlanResultNote getReturnNote() {
		return returnNote;
	}

	/**
	 * @param returnNote
	 *            the returnNote to set
	 */
	@XmlElement(name = "Note")
	public void setReturnNote(PlanResultNote returnNote) {
		this.returnNote = returnNote;
	}

	/**
	 * @return the amountRendered
	 */
	public boolean isAmountRendered() {
		return amountRendered;
	}

	/**
	 * @param amountRendered
	 *            the amountRendered to set
	 */
	@XmlTransient
	public void setAmountRendered(boolean amountRendered) {
		this.amountRendered = amountRendered;
	}

	/**
	 * @return the selected
	 */
	public boolean isSelected() {
		return selected;
	}

	/**
	 * @param selected the selected to set
	 */
	@XmlTransient
	public void setSelected(boolean selected) {
		this.selected = selected;
	}

	/**
	 * @return the notesRendered
	 */
	public boolean isNotesRendered() {
		return notesRendered;
	}

	/**
	 * @param notesRendered
	 * the notesRendered to set
	 */
	@XmlTransient
	public void setNotesRendered(boolean notesRendered) {
		this.notesRendered = notesRendered;
	}

	public PlanResult() {
		this.amountRendered = true;
	}

	public PlanResult(String planID, String planName, String planType,
			String effectiveDate, String endDate, String oid, String resultOid,
			String rowGraphic, String processDate, String agentDisplay,
			String role, String lOB, String unLock, String amount,
			PlanResultOverride override) {
		this.planID = planID;
		this.planName = planName;
		this.planType = planType;
		this.effectiveDate = effectiveDate;
		this.endDate = endDate;
		this.oid = oid;
		this.resultOid = resultOid;
		this.rowGraphic = rowGraphic;
		this.processDate = processDate;
		this.agentDisplay = agentDisplay;
		this.role = role;
		this.lob = lOB;
		this.unLock = unLock;
		this.amount = amount;
		this.override = override;
	}

	/**
	 * Gets the planID value for this BonusResult.
	 * 
	 * @return planID
	 */
	public String getPlanID() {
		return planID;
	}

	/**
	 * Sets the planID value for this BonusResult.
	 * 
	 * @param planID
	 */
	public void setPlanID(String planID) {
		this.planID = planID;
	}

	/**
	 * Gets the planName value for this BonusResult.
	 * 
	 * @return planName
	 */
	public String getPlanName() {
		return planName;
	}

	/**
	 * Sets the planName value for this BonusResult.
	 * 
	 * @param planName
	 */
	public void setPlanName(String planName) {
		this.planName = planName;
	}

	/**
	 * Gets the planType value for this BonusResult.
	 * 
	 * @return planType
	 */
	public String getPlanType() {
		return planType;
	}

	/**
	 * Sets the planType value for this BonusResult.
	 * 
	 * @param planType
	 */
	public void setPlanType(String planType) {
		this.planType = planType;
	}
	
	/**
	 * Gets the planTypeCore value for this BonusResult.
	 * 
	 * @return planTypeCore
	 */
	public String getPlanTypeCore() {
		return planTypeCore;
	}

	/**
	 * Sets the planTypeCore value for this BonusResult.
	 * 
	 * @param planTypeCore
	 */
	public void setPlanTypeCore(String planTypeCore) {
		this.planTypeCore = planTypeCore;
	}

	/**
	 * Gets the effectiveDate value for this BonusResult.
	 * 
	 * @return effectiveDate
	 */
	public String getEffectiveDate() {
		 effectiveDate = DateHelper.toFormattedString(DateHelper
				.parseDate(effectiveDate));
		return effectiveDate;
	}

	/**
	 * Sets the effectiveDate value for this BonusResult.
	 * 
	 * @param effectiveDate
	 */
	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	/**
	 * Gets the endDate value for this BonusResult.
	 * 
	 * @return endDate
	 */
	public String getEndDate() {
		endDate = DateHelper.toFormattedString(DateHelper
				.parseDate(endDate));
		return endDate;
	}

	/**
	 * Sets the endDate value for this BonusResult.
	 * 
	 * @param endDate
	 */
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	/**
	 * Gets the oid value for this BonusResult.
	 * 
	 * @return oid
	 */
	public String getOid() {
		return oid;
	}

	/**
	 * Sets the oid value for this BonusResult.
	 * 
	 * @param oid
	 */
	public void setOid(String oid) {
		this.oid = oid;
	}

	/**
	 * Gets the resultOid value for this BonusResult.
	 * 
	 * @return resultOid
	 */
	public String getResultOid() {
		return resultOid;
	}

	/**
	 * Sets the resultOid value for this BonusResult.
	 * 
	 * @param resultOid
	 */
	public void setResultOid(String resultOid) {
		this.resultOid = resultOid;
	}

	/**
	 * @return the oldAmount
	 */
	public String getOldAmount() {
		return oldAmount;
	}

	/**
	 * @param oldAmount the oldAmount to set
	 */
	public void setOldAmount(String oldAmount) {
		this.oldAmount = oldAmount;
	}

	/**
	 * Gets the rowGraphic value for this BonusResult.
	 * 
	 * @return rowGraphic
	 */
	public String getRowGraphic() {
		return rowGraphic;
	}

	/**
	 * Sets the rowGraphic value for this BonusResult.
	 * 
	 * @param rowGraphic
	 */
	public void setRowGraphic(String rowGraphic) {
		this.rowGraphic = rowGraphic;
	}

	/**
	 * Gets the processDate value for this BonusResult.
	 * 
	 * @return processDate
	 */
	public String getProcessDate() {
		if (processDate != null)
			processDate = DateHelper.toFormattedString(DateHelper
					.parseDate(processDate));
		return processDate;
	}

	/**
	 * Sets the processDate value for this BonusResult.
	 * 
	 * @param processDate
	 */
	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}

	/**
	 * Gets the agentDisplay value for this BonusResult.
	 * 
	 * @return agentDisplay
	 */
	public String getAgentDisplay() {
		return agentDisplay;
	}

	/**
	 * Sets the agentDisplay value for this BonusResult.
	 * 
	 * @param agentDisplay
	 */
	public void setAgentDisplay(String agentDisplay) {
		this.agentDisplay = agentDisplay;
	}

	/**
	 * Gets the role value for this BonusResult.
	 * 
	 * @return role
	 */
	public String getRole() {
		return role;
	}

	/**
	 * Sets the role value for this BonusResult.
	 * 
	 * @param role
	 */
	public void setRole(String role) {
		this.role = role;
	}

	/**
	 * Gets the lOB value for this BonusResult.
	 * 
	 * @return lOB
	 */
	public String getLob() {
		return lob;
	}

	/**
	 * Sets the lOB value for this BonusResult.
	 * 
	 * @param lOB
	 */
	@XmlElement(name = "lOB")
	public void setLob(String lob) {
		this.lob = lob;
	}

	/**
	 * Gets the unLock value for this BonusResult.
	 * 
	 * @return unLock
	 */
	public String getUnLock() {
		return unLock;
	}

	/**
	 * Sets the unLock value for this BonusResult.
	 * 
	 * @param unLock
	 */
	public void setUnLock(String unLock) {
		this.unLock = unLock;
	}

	/**
	 * Gets the amount value for this BonusResult.
	 * 
	 * @return amount
	 */
	public String getAmount() {
		return amount;
	}

	/**
	 * Sets the amount value for this BonusResult.
	 * 
	 * @param amount
	 */
	public void setAmount(String amount) {
		this.amount = amount;
	}

	/**
	 * Gets the override value for this
	*		PlanResult.
	 * 
	 * @return override
	 */
	public PlanResultOverride getOverride() {
		return override;
	}

	/**
	 * Sets the override value for this
	 *PlanResult.
	 * 
	 * @param override
	 */
	@XmlElement(name = "Override")
	public void setOverride(PlanResultOverride override) {
		this.override = override;
	}

	/**
	 * @return the planBypass
	 */
	public String getPlanBypass() {
		return planBypass;
	}

	/**
	 * @param planBypass
	 *            the planBypass to set
	 */
	public void setPlanBypass(String planBypass) {
		this.planBypass = planBypass;
	}

	@XmlTransient
	private Object __equalsCalc = null;

	public synchronized boolean equals(Object obj) {
		if (!(obj instanceof PlanResult))
			return false;
		PlanResult other = (PlanResult) obj;
		if (obj == null)
			return false;
		if (this == obj)
			return true;
		if (__equalsCalc != null) {
			return (__equalsCalc == obj);
		}
		__equalsCalc = obj;
		boolean _equals;
		_equals = true
				&& ((this.planID == null && other.getPlanID() == null) || (this.planID != null && this.planID
						.equals(other.getPlanID())))
				&& ((this.planName == null && other.getPlanName() == null) || (this.planName != null && this.planName
						.equals(other.getPlanName())))
				&& ((this.planType == null && other.getPlanType() == null) || (this.planType != null && this.planType
						.equals(other.getPlanType())))
				&& ((this.effectiveDate == null && other.getEffectiveDate() == null) || (this.effectiveDate != null && this.effectiveDate
						.equals(other.getEffectiveDate())))
				&& ((this.endDate == null && other.getEndDate() == null) || (this.endDate != null && this.endDate
						.equals(other.getEndDate())))
				&& ((this.oid == null && other.getOid() == null) || (this.oid != null && this.oid
						.equals(other.getOid())))
				&& ((this.resultOid == null && other.getResultOid() == null) || (this.resultOid != null && this.resultOid
						.equals(other.getResultOid())))
				&& ((this.rowGraphic == null && other.getRowGraphic() == null) || (this.rowGraphic != null && this.rowGraphic
						.equals(other.getRowGraphic())))
				&& ((this.processDate == null && other.getProcessDate() == null) || (this.processDate != null && this.processDate
						.equals(other.getProcessDate())))
				&& ((this.agentDisplay == null && other.getAgentDisplay() == null) || (this.agentDisplay != null && this.agentDisplay
						.equals(other.getAgentDisplay())))
				&& ((this.role == null && other.getRole() == null) || (this.role != null && this.role
						.equals(other.getRole())))
				&& ((this.lob == null && other.getLob() == null) || (this.lob != null && this.lob
						.equals(other.getLob())))
				&& ((this.unLock == null && other.getUnLock() == null) || (this.unLock != null && this.unLock
						.equals(other.getUnLock())))
				&& ((this.amount == null && other.getAmount() == null) || (this.amount != null && this.amount
						.equals(other.getAmount())))
				&& ((this.planBypass == null && other.getPlanBypass() == null) || (this.planBypass != null && this.planBypass
						.equals(other.getPlanBypass())))
				&& ((this.returnNoteStatus == null && other.getReturnNoteStatus() == null) || (this.returnNoteStatus != null && this.returnNoteStatus
						.equals(other.getReturnNoteStatus())))
				&& ((this.returnNote == null && other.getReturnNote() == null) || (this.returnNote != null && this.returnNote
						.equals(other.getReturnNote()))) 
				&&	((this.override==null && other.getOverride()==null) || (this.override!=null &&  this.override
						.equals(other.getOverride()))) 
                && ((this.overrideStatus==null && other.getOverrideStatus()==null) || 
						 (this.overrideStatus!=null &&
						  this.overrideStatus.equals(other.getOverrideStatus())));		
		__equalsCalc = null;
		return _equals;
	}
	@XmlTransient
	private boolean __hashCodeCalc = false;

	public synchronized int hashCode() {
		if (__hashCodeCalc) {
			return 0;
		}
		__hashCodeCalc = true;
		int _hashCode = 1;
		if (getPlanID() != null) {
			_hashCode += getPlanID().hashCode();
		}
		if (getPlanName() != null) {
			_hashCode += getPlanName().hashCode();
		}
		if (getPlanType() != null) {
			_hashCode += getPlanType().hashCode();
		}
		if (getPlanTypeCore() != null) {
			_hashCode += getPlanTypeCore().hashCode();
		}
		if (getEffectiveDate() != null) {
			_hashCode += getEffectiveDate().hashCode();
		}
		if (getEndDate() != null) {
			_hashCode += getEndDate().hashCode();
		}
		if (getOid() != null) {
			_hashCode += getOid().hashCode();
		}
		if (getResultOid() != null) {
			_hashCode += getResultOid().hashCode();
		}
		if (getRowGraphic() != null) {
			_hashCode += getRowGraphic().hashCode();
		}
		if (getProcessDate() != null) {
			_hashCode += getProcessDate().hashCode();
		}
		if (getAgentDisplay() != null) {
			_hashCode += getAgentDisplay().hashCode();
		}
		if (getRole() != null) {
			_hashCode += getRole().hashCode();
		}
		if (getLob() != null) {
			_hashCode += getLob().hashCode();
		}
		if (getUnLock() != null) {
			_hashCode += getUnLock().hashCode();
		}
		if (getAmount() != null) {
			_hashCode += getAmount().hashCode();
		}
		if (getPlanBypass() != null) {
			_hashCode += getPlanBypass().hashCode();
		}
		if (getReturnNote() != null) {
			_hashCode += getReturnNote().hashCode();
		}
		if (getReturnNoteStatus() != null) {
			_hashCode += getReturnNoteStatus().hashCode();
		}
		 if (getOverrideStatus() != null) {
	            _hashCode += getOverrideStatus().hashCode();
	    }
		if (getOverride() != null) {
	            _hashCode += getOverride().hashCode();
	    }
	       
		__hashCodeCalc = false;
		return _hashCode;
	}

	// Type metadata
//	private static org.apache.axis.description.TypeDesc typeDesc = new org.apache.axis.description.TypeDesc(
//			PlanResult.class, true);
//
//	static {
//		typeDesc.setXmlType(new javax.xml.namespace.QName(
//				"http://www.csc.com/graphtalk/",
//				">>>>TXLife>TXLifeResponse>PlanResults>PlanResult"));
//		org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("planID");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "planID"));
//		elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("planName");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "planName"));
//		elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("planType");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "planType"));
//		elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("planTypeCore");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "planTypeCore"));
//		elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("effectiveDate");
//		elemField
//				.setXmlName(new javax.xml.namespace.QName("", "effectiveDate"));
//		elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("endDate");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "endDate"));
//		elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("oid");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "oid"));
//		elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("resultOid");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "resultOid"));
//		elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("rowGraphic");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "rowGraphic"));
//		elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("processDate");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "processDate"));
//		elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("agentDisplay");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "agentDisplay"));
//		elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("role");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "role"));
//		elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("lob");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "lOB"));
//		elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("unLock");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "unLock"));
//		elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("amount");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "amount"));
//		elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//	    elemField.setFieldName("returnNoteStatus");
//	    elemField.setXmlName(new javax.xml.namespace.QName("", "returnNotestatus"));
//	    elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//	    elemField.setMinOccurs(0);
//	    elemField.setNillable(true);
//	    typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("returnNote");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "Note"));
//		elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
//				">>>>TXLife>TXLifeResponse>PlanResults>PlanResult>Note"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("planBypass");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "planBypass"));
//		elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("overrideStatus");
//	    elemField.setXmlName(new javax.xml.namespace.QName("", "overrideStatus"));
//	    elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//	    elemField.setMinOccurs(0);
//	    elemField.setNillable(true);
//	    typeDesc.addFieldDesc(elemField);
//	    elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("override");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Override"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>PlanResults>PlanResult>Override"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//       
//}
//
//	/**
//	 * Return type metadata object
//	 */
//	public static org.apache.axis.description.TypeDesc getTypeDesc() {
//		return typeDesc;
//	}
//
//	/**
//	 * Get Custom Serializer
//	 */
//	public static org.apache.axis.encoding.Serializer getSerializer(
//			String mechType, Class _javaType, javax.xml.namespace.QName _xmlType) {
//		return new org.apache.axis.encoding.ser.BeanSerializer(_javaType,
//				_xmlType, typeDesc);
//	}
//
//	/**
//	 * Get Custom Deserializer
//	 */
//	public static org.apache.axis.encoding.Deserializer getDeserializer(
//			String mechType, Class _javaType, javax.xml.namespace.QName _xmlType) {
//		return new org.apache.axis.encoding.ser.BeanDeserializer(_javaType,
//				_xmlType, typeDesc);
//	}
//
}
