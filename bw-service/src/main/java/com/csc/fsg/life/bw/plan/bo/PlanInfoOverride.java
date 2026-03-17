/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;


@XmlRootElement(name = "SourceInfoOverride")
public class PlanInfoOverride  implements java.io.Serializable {   

	private String sourceInfoOverOid;
    private String sourceInfoAmount;	
    private PlanInfoOverrideNote note;
  
    /**
     * Gets the sourceInfoOverOid value for this PlanInfoOverride.
     * 
     * @return sourceInfoOverOid
     */
    public String getSourceInfoOverOid() {
        return sourceInfoOverOid;
    }

    /**
     * Sets the sourceInfoOverOid value for this PlanInfoOverride.
     * 
     * @param sourceInfoOverOid
     */
    public void setSourceInfoOverOid(String sourceInfoOverOid) {
        this.sourceInfoOverOid = sourceInfoOverOid;
    }

    /**
     * Gets the sourceInfoAmount value for this PlanInfoOverride.
     * 
     * @return sourceInfoAmount
     */
    public String getSourceInfoAmount() {
        return sourceInfoAmount;
    }

    /**
     * Sets the sourceInfoAmount value for this PlanInfoOverride.
     * 
     * @param sourceInfoAmount
     */
    public void setSourceInfoAmount(String sourceInfoAmount) {
        this.sourceInfoAmount = sourceInfoAmount;
    }

    /**
	 * @return the note
	 */
	public PlanInfoOverrideNote getNote() {
		return note;
	}

	/**
	 * @param note the note to set
	 */
	@XmlElement(name = "Note")
	public void setNote(PlanInfoOverrideNote note) {
		this.note = note;
	}

	@XmlTransient
	private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof PlanInfoOverride)) return false;
        PlanInfoOverride other = (PlanInfoOverride) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.sourceInfoOverOid==null && other.getSourceInfoOverOid()==null) || 
             (this.sourceInfoOverOid!=null &&
              this.sourceInfoOverOid.equals(other.getSourceInfoOverOid()))) &&
            ((this.sourceInfoAmount==null && other.getSourceInfoAmount()==null) || 
             (this.sourceInfoAmount!=null &&
              this.sourceInfoAmount.equals(other.getSourceInfoAmount()))) &&
        ((this.note == null && other.getNote() == null) || (this.note != null && this.note
				.equals(other.getNote())));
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
        if (getSourceInfoOverOid() != null) {
            _hashCode += getSourceInfoOverOid().hashCode();
        }
        if (getSourceInfoAmount() != null) {
            _hashCode += getSourceInfoAmount().hashCode();
        }
        if (getNote() != null) {
            _hashCode += getNote().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PlanInfoOverride.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>SourceInfoOverride"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoOverOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoOverOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoAmount");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoAmount"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("note");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Note"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeRequest>SourceInfo>SourceInfoOverride>Note"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//    }
//
//    /**
//     * Return type metadata object
//     */
//    public static org.apache.axis.description.TypeDesc getTypeDesc() {
//        return typeDesc;
//    }
//
//    /**
//     * Get Custom Serializer
//     */
//    public static org.apache.axis.encoding.Serializer getSerializer(
//           String mechType, 
//           Class _javaType,  
//           javax.xml.namespace.QName _xmlType) {
//        return 
//          new  org.apache.axis.encoding.ser.BeanSerializer(
//            _javaType, _xmlType, typeDesc);
//    }
//
//    /**
//     * Get Custom Deserializer
//     */
//    public static org.apache.axis.encoding.Deserializer getDeserializer(
//           String mechType, 
//           Class _javaType,  
//           javax.xml.namespace.QName _xmlType) {
//        return 
//          new  org.apache.axis.encoding.ser.BeanDeserializer(
//            _javaType, _xmlType, typeDesc);
//    }
//
}
