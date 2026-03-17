/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;


@XmlRootElement(name = "Note")
public class PlanInfoOverrideNote  implements java.io.Serializable {
    
    private String noteUser;
    private String noteOid;
    private String noteDate;
    private String noteText;
    private String noteAction;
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
    
	/**
	 * @param noteText the noteText to set
	 */
	public void setNoteText(String noteText) {
		this.noteText = noteText;
	}	

    /**
	 * @return the noteUser
	 */
	public String getNoteUser() {
		return noteUser;
	}

	/**
	 * @param noteUser the noteUser to set
	 */
	public void setNoteUser(String noteUser) {
		this.noteUser = noteUser;
	}

	/**
	 * @return the noteOid
	 */
	public String getNoteOid() {
		return noteOid;
	}

	/**
	 * @param noteOid the noteOid to set
	 */
	public void setNoteOid(String noteOid) {
		this.noteOid = noteOid;
	}

	/**
	 * @return the noteDate
	 */
	public String getNoteDate() {
		return noteDate;
	}

	/**
	 * @param noteDate the noteDate to set
	 */
	public void setNoteDate(String noteDate) {
		this.noteDate = noteDate;
	}

	/**
	 * @return the textArea
	 */
	public String getNoteText() {
		return noteText;
	}
	
    /**
	 * @return the noteAction
	 */
	public String getNoteAction() {
		return noteAction;
	}

	/**
	 * @param noteAction the noteAction to set
	 */
	public void setNoteAction(String noteAction) {
		this.noteAction = noteAction;
	}

	@XmlTransient
	private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof Note)) return false;
        Note other = (Note) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
 ((this.noteUser == null && other.getNoteUser() == null) || (this.noteUser != null && this.noteUser
						.equals(other.getNoteUser())))
				&& ((this.noteOid == null && other.getNoteOid() == null) || (this.noteOid != null && this.noteOid
						.equals(other.getNoteOid())))
				&& ((this.noteDate == null && other.getNoteDate() == null) || (this.noteDate != null && this.noteDate
						.equals(other.getNoteDate())))
				&& ((this.noteText == null && other.getNoteText() == null) || (this.noteText != null && this.noteText
						.equals(other.getNoteText())))
				&& ((this.noteAction == null && other.getNoteAction() == null) || (this.noteAction != null && this.noteAction
				.equals(other.getNoteAction())));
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
        if (getNoteUser() != null) {
            _hashCode += getNoteUser().hashCode();
        }
        if (getNoteOid() != null) {
            _hashCode += getNoteOid().hashCode();
        }
        if (getNoteDate() != null) {
            _hashCode += getNoteDate().hashCode();
        }
        if (getNoteText() != null) {
            _hashCode += getNoteText().hashCode();
        }
        if (getNoteAction() != null) {
            _hashCode += getNoteAction().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }
//    protected static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PlanInfoOverrideNote.class, true);
//
//    static {
//    	 typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeRequest>SourceInfo>SourceInfoOverride>Note"));
//        
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("noteDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "noteDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("noteOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "noteOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("noteUser");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "noteUser"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("noteText");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "noteText"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("noteAction");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "noteAction"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
//           java.lang.String mechType, 
//           java.lang.Class _javaType,  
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
//           java.lang.String mechType, 
//           java.lang.Class _javaType,  
//           javax.xml.namespace.QName _xmlType) {
//        return 
//          new  org.apache.axis.encoding.ser.BeanDeserializer(
//            _javaType, _xmlType, typeDesc);
//    }

}