/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlRootElement;

import com.csc.fsg.life.common.util.DateHelper;

@XmlRootElement(name = "SourceInfoNote")
public class Note  implements Serializable {
  
	private String noteUser;
    private String noteOid;
    private String noteDate;
    private String noteText;
    private String noteAction;
   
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
		noteDate = DateHelper.toFormattedString(DateHelper
				.parseDate(noteDate));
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
	 * @param noteText the noteText to set
	 */
	public void setNoteText(String noteText) {
		this.noteText = noteText;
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

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((noteAction == null) ? 0 : noteAction.hashCode());
		result = prime * result
				+ ((noteDate == null) ? 0 : noteDate.hashCode());
		result = prime * result + ((noteOid == null) ? 0 : noteOid.hashCode());
		result = prime * result
				+ ((noteText == null) ? 0 : noteText.hashCode());
		result = prime * result
				+ ((noteUser == null) ? 0 : noteUser.hashCode());
		return result;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (!(obj instanceof Note))
			return false;
		Note other = (Note) obj;
		if (noteAction == null) {
			if (other.noteAction != null)
				return false;
		} else if (!noteAction.equals(other.noteAction))
			return false;
		if (noteDate == null) {
			if (other.noteDate != null)
				return false;
		} else if (!noteDate.equals(other.noteDate))
			return false;
		if (noteOid == null) {
			if (other.noteOid != null)
				return false;
		} else if (!noteOid.equals(other.noteOid))
			return false;
		if (noteText == null) {
			if (other.noteText != null)
				return false;
		} else if (!noteText.equals(other.noteText))
			return false;
		if (noteUser == null) {
			if (other.noteUser != null)
				return false;
		} else if (!noteUser.equals(other.noteUser))
			return false;
		return true;
	}

	
//    protected static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(Note.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeRequest>SourceInfo>SourceInfoNote"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("noteDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "noteDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("noteOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "noteOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("noteUser");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "noteUser"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("noteText");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "noteText"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("noteAction");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "noteAction"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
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
//
//   
}
