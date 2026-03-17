/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import java.util.Arrays;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

@XmlRootElement(name = "SourceInfo")
public class VirtualHierarchySourceInfo  implements java.io.Serializable {
	
    private String sourceInfoDate;
    private String sourceInfoHierarchy;
    private String sourceInfoAgentID;
    private String sourceInfoOfficeID;
    private String sourceInfoState;
    private String sourceInfoZip;
    private String sourceInfoZipPlusFour;
    private String sourceInfoID;
    private String[] sourceInfoOid;
    private String sourceInfoName;
    private String sourceInfoTarget;
    private String sourceInfoType;
    private String sourceInfoCompany;
    private String sourceInfoResponsible;
    private String sourceInfoAssignment;
    private String sourceInfoChild;
    private String sourceInfoTargetHier;
    private String sourceInfoFirst;
    private String sourceInfoLast;
    
    private int transactionMode;
    
	public static final int ADD_HIERARCHY 		= 1;
	public static final int UPDATE_HIERARCHY 	= 2;
	public static final int ADD_AGGREGATION 	= 3;
	public static final int UPDATE_AGGREGATION 	= 4;
	public static final int DELETE_NODE 		= 5;
	public static final int DELETE_HIERARCHY 	= 6;
	public static final int ASSIGN_AGREEMENT 	= 7;

    public VirtualHierarchySourceInfo() {
    	// Set Default values
    	sourceInfoDate = "20110607";
    }

    /**
     * Gets the sourceInfoDate value for this VirtualHierarchySourceInfo.
     * 
     * @return sourceInfoDate
     */
    public String getSourceInfoDate() {
        return sourceInfoDate;
    }

    /**
     * Sets the sourceInfoDate value for this VirtualHierarchySourceInfo.
     * 
     * @param sourceInfoDate
     */
    public void setSourceInfoDate(String sourceInfoDate) {
        this.sourceInfoDate = sourceInfoDate;
    }

    /**
     * Gets the sourceInfoHierarchy value for this VirtualHierarchySourceInfo.
     * 
     * @return sourceInfoHierarchy
     */
    public String getSourceInfoHierarchy() {
        return sourceInfoHierarchy;
    }

    /**
     * Sets the sourceInfoHierarchy value for this VirtualHierarchySourceInfo.
     * 
     * @param sourceInfoHierarchy
     */
    public void setSourceInfoHierarchy(String sourceInfoHierarchy) {
        this.sourceInfoHierarchy = sourceInfoHierarchy;
    }

    /**
     * Gets the sourceInfoAgentID value for this VirtualHierarchySourceInfo.
     * 
     * @return sourceInfoAgentID
     */
    public String getSourceInfoAgentID() {
        return sourceInfoAgentID;
    }

    /**
     * Sets the sourceInfoAgentID value for this VirtualHierarchySourceInfo.
     * 
     * @param sourceInfoAgentID
     */
    public void setSourceInfoAgentID(String sourceInfoAgentID) {
        this.sourceInfoAgentID = sourceInfoAgentID;
    }

    /**
     * Gets the sourceInfoOfficeID value for this VirtualHierarchySourceInfo.
     * 
     * @return sourceInfoOfficeID
     */
    public String getSourceInfoOfficeID() {
        return sourceInfoOfficeID;
    }

    /**
     * Sets the sourceInfoOfficeID value for this VirtualHierarchySourceInfo.
     * 
     * @param sourceInfoOfficeID
     */
    public void setSourceInfoOfficeID(String sourceInfoOfficeID) {
        this.sourceInfoOfficeID = sourceInfoOfficeID;
    }

    /**
     * Gets the sourceInfoState value for this VirtualHierarchySourceInfo.
     * 
     * @return sourceInfoState
     */
    public String getSourceInfoState() {
        return sourceInfoState;
    }

    /**
     * Sets the sourceInfoState value for this VirtualHierarchySourceInfo.
     * 
     * @param sourceInfoState
     */
    public void setSourceInfoState(String sourceInfoState) {
        this.sourceInfoState = sourceInfoState;
    }

    /**
     * Gets the sourceInfoZip value for this VirtualHierarchySourceInfo.
     * 
     * @return sourceInfoZip
     */
    public String getSourceInfoZip() {
        return sourceInfoZip;
    }

    /**
     * Sets the sourceInfoZip value for this VirtualHierarchySourceInfo.
     * 
     * @param sourceInfoZip
     */
    public void setSourceInfoZip(String sourceInfoZip) {
        this.sourceInfoZip = sourceInfoZip;
    }

    /**
     * Gets the sourceInfoZipPlusFour value for this VirtualHierarchySourceInfo.
     * 
     * @return sourceInfoZipPlusFour
     */
    public String getSourceInfoZipPlusFour() {
        return sourceInfoZipPlusFour;
    }

    /**
     * Sets the sourceInfoZipPlusFour value for this VirtualHierarchySourceInfo.
     * 
     * @param sourceInfoZipPlusFour
     */
    public void setSourceInfoZipPlusFour(String sourceInfoZipPlusFour) {
        this.sourceInfoZipPlusFour = sourceInfoZipPlusFour;
    }

    /**
     * Gets the sourceInfoID value for this VirtualHierarchySourceInfo.
     * 
     * @return sourceInfoID
     */
    public String getSourceInfoID() {
        return sourceInfoID;
    }

    /**
     * Sets the sourceInfoID value for this VirtualHierarchySourceInfo.
     * 
     * @param sourceInfoID
     */
    public void setSourceInfoID(String sourceInfoID) {
        this.sourceInfoID = sourceInfoID;
    }

    /**
     * Gets the sourceInfoOid value for this VirtualHierarchySourceInfo.
     * 
     * @return sourceInfoOid
     */
    public String[] getSourceInfoOid() {
        return sourceInfoOid;
    }

    /**
     * Sets the sourceInfoOid value for this VirtualHierarchySourceInfo.
     * 
     * @param sourceInfoOid
     */
    public void setSourceInfoOid(String[] sourceInfoOid) {
        this.sourceInfoOid = sourceInfoOid;
    }
    
    public String getSourceInfoOid(int i) {
        return this.sourceInfoOid[i];
    }

    public void setSourceInfoOid(int i, String _value) {
        this.sourceInfoOid[i] = _value;
    }

    /**
     * Gets the sourceInfoName value for this VirtualHierarchySourceInfo.
     * 
     * @return sourceInfoName
     */
    public String getSourceInfoName() {
        return sourceInfoName;
    }

    /**
     * Sets the sourceInfoName value for this VirtualHierarchySourceInfo.
     * 
     * @param sourceInfoName
     */
    public void setSourceInfoName(String sourceInfoName) {
        this.sourceInfoName = sourceInfoName;
    }

    /**
     * Gets the sourceInfoTarget value for this VirtualHierarchySourceInfo.
     * 
     * @return sourceInfoTarget
     */
    public String getSourceInfoTarget() {
        return sourceInfoTarget;
    }

    /**
     * Sets the sourceInfoTarget value for this VirtualHierarchySourceInfo.
     * 
     * @param sourceInfoTarget
     */
    public void setSourceInfoTarget(String sourceInfoTarget) {
        this.sourceInfoTarget = sourceInfoTarget;
    }

    /**
     * Gets the sourceInfoType value for this VirtualHierarchySourceInfo.
     * 
     * @return sourceInfoType
     */
    public String getSourceInfoType() {
        return sourceInfoType;
    }

    /**
     * Sets the sourceInfoType value for this VirtualHierarchySourceInfo.
     * 
     * @param sourceInfoType
     */
    public void setSourceInfoType(String sourceInfoType) {
        this.sourceInfoType = sourceInfoType;
    }

    /**
     * Gets the sourceInfoCompany value for this VirtualHierarchySourceInfo.
     * 
     * @return sourceInfoCompany
     */
    public String getSourceInfoCompany() {
        return sourceInfoCompany;
    }

    /**
     * Sets the sourceInfoCompany value for this VirtualHierarchySourceInfo.
     * 
     * @param sourceInfoCompany
     */
    public void setSourceInfoCompany(String sourceInfoCompany) {
        this.sourceInfoCompany = sourceInfoCompany;
    }

    /**
     * Gets the sourceInfoResponsible value for this VirtualHierarchySourceInfo.
     * 
     * @return sourceInfoResponsible
     */
    public String getSourceInfoResponsible() {
        return sourceInfoResponsible;
    }

    /**
     * Sets the sourceInfoResponsible value for this VirtualHierarchySourceInfo.
     * 
     * @param sourceInfoResponsible
     */
    public void setSourceInfoResponsible(String sourceInfoResponsible) {
        this.sourceInfoResponsible = sourceInfoResponsible;
    }

    /**
     * Gets the sourceInfoAssignment value for this VirtualHierarchySourceInfo.
     * 
     * @return sourceInfoAssignment
     */
    public String getSourceInfoAssignment() {
        return sourceInfoAssignment;
    }

    /**
     * Sets the sourceInfoAssignment value for this VirtualHierarchySourceInfo.
     * 
     * @param sourceInfoAssignment
     */
    public void setSourceInfoAssignment(String sourceInfoAssignment) {
        this.sourceInfoAssignment = sourceInfoAssignment;
    }

    /**
     * Gets the sourceInfoChild value for this VirtualHierarchySourceInfo.
     * 
     * @return sourceInfoChild
     */
    public String getSourceInfoChild() {
        return sourceInfoChild;
    }

    /**
     * Sets the sourceInfoChild value for this VirtualHierarchySourceInfo.
     * 
     * @param sourceInfoChild
     */
    public void setSourceInfoChild(String sourceInfoChild) {
        this.sourceInfoChild = sourceInfoChild;
    }
    
    /**
     * Gets the sourceInfoTargetHier value for this VirtualHierarchySourceInfo.
     * 
     * @return sourceInfoTargetHier
     */
    public String getSourceInfoTargetHier() {
        return sourceInfoTargetHier;
    }

    /**
     * Sets the sourceInfoTargetHier value for this VirtualHierarchySourceInfo.
     * 
     * @param sourceInfoTargetHier
     */
    public void setSourceInfoTargetHier(String sourceInfoTargetHier) {
        this.sourceInfoTargetHier = sourceInfoTargetHier;
    }
    
    /**
     * Gets the sourceInfoFirst value for this VirtualHierarchySourceInfo.
     * 
     * @return sourceInfoFirst
     */
    public String getSourceInfoFirst() {
        return sourceInfoFirst;
    }

    /**
     * Sets the sourceInfoFirst value for this VirtualHierarchySourceInfo.
     * 
     * @param sourceInfoFirst
     */
    public void setSourceInfoFirst(String sourceInfoFirst) {
        this.sourceInfoFirst = sourceInfoFirst;
    }

    /**
     * Gets the sourceInfoLast value for this VirtualHierarchySourceInfo.
     * 
     * @return sourceInfoLast
     */
    public String getSourceInfoLast() {
        return sourceInfoLast;
    }

    /**
     * Sets the sourceInfoLast value for this VirtualHierarchySourceInfo.
     * 
     * @param sourceInfoLast
     */
    public void setSourceInfoLast(String sourceInfoLast) {
        this.sourceInfoLast = sourceInfoLast;
    }
    
    /**
	 * @return the transactionMode
	 */
	public int getTransactionMode() {
		return transactionMode;
	}

	/**
	 * @param transactionMode the transactionMode to set
	 */
	@XmlTransient
	public void setTransactionMode(int transactionMode) {
		this.transactionMode = transactionMode;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime
				* result
				+ ((sourceInfoAgentID == null) ? 0 : sourceInfoAgentID
						.hashCode());
		result = prime
				* result
				+ ((sourceInfoAssignment == null) ? 0 : sourceInfoAssignment
						.hashCode());
		result = prime * result
				+ ((sourceInfoChild == null) ? 0 : sourceInfoChild.hashCode());
		result = prime
				* result
				+ ((sourceInfoCompany == null) ? 0 : sourceInfoCompany
						.hashCode());
		result = prime * result
				+ ((sourceInfoDate == null) ? 0 : sourceInfoDate.hashCode());
		result = prime * result
				+ ((sourceInfoFirst == null) ? 0 : sourceInfoFirst.hashCode());
		result = prime
				* result
				+ ((sourceInfoHierarchy == null) ? 0 : sourceInfoHierarchy
						.hashCode());
		result = prime * result
				+ ((sourceInfoID == null) ? 0 : sourceInfoID.hashCode());
		result = prime * result
				+ ((sourceInfoLast == null) ? 0 : sourceInfoLast.hashCode());
		result = prime * result
				+ ((sourceInfoName == null) ? 0 : sourceInfoName.hashCode());
		result = prime
				* result
				+ ((sourceInfoOfficeID == null) ? 0 : sourceInfoOfficeID
						.hashCode());
		result = prime * result + Arrays.hashCode(sourceInfoOid);
		result = prime
				* result
				+ ((sourceInfoResponsible == null) ? 0 : sourceInfoResponsible
						.hashCode());
		result = prime * result
				+ ((sourceInfoState == null) ? 0 : sourceInfoState.hashCode());
		result = prime
				* result
				+ ((sourceInfoTarget == null) ? 0 : sourceInfoTarget.hashCode());
		result = prime
				* result
				+ ((sourceInfoTargetHier == null) ? 0 : sourceInfoTargetHier
						.hashCode());
		result = prime * result
				+ ((sourceInfoType == null) ? 0 : sourceInfoType.hashCode());
		result = prime * result
				+ ((sourceInfoZip == null) ? 0 : sourceInfoZip.hashCode());
		result = prime
				* result
				+ ((sourceInfoZipPlusFour == null) ? 0 : sourceInfoZipPlusFour
						.hashCode());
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
		if (!(obj instanceof VirtualHierarchySourceInfo))
			return false;
		VirtualHierarchySourceInfo other = (VirtualHierarchySourceInfo) obj;
		if (sourceInfoAgentID == null) {
			if (other.sourceInfoAgentID != null)
				return false;
		} else if (!sourceInfoAgentID.equals(other.sourceInfoAgentID))
			return false;
		if (sourceInfoAssignment == null) {
			if (other.sourceInfoAssignment != null)
				return false;
		} else if (!sourceInfoAssignment.equals(other.sourceInfoAssignment))
			return false;
		if (sourceInfoChild == null) {
			if (other.sourceInfoChild != null)
				return false;
		} else if (!sourceInfoChild.equals(other.sourceInfoChild))
			return false;
		if (sourceInfoCompany == null) {
			if (other.sourceInfoCompany != null)
				return false;
		} else if (!sourceInfoCompany.equals(other.sourceInfoCompany))
			return false;
		if (sourceInfoDate == null) {
			if (other.sourceInfoDate != null)
				return false;
		} else if (!sourceInfoDate.equals(other.sourceInfoDate))
			return false;
		if (sourceInfoFirst == null) {
			if (other.sourceInfoFirst != null)
				return false;
		} else if (!sourceInfoFirst.equals(other.sourceInfoFirst))
			return false;
		if (sourceInfoHierarchy == null) {
			if (other.sourceInfoHierarchy != null)
				return false;
		} else if (!sourceInfoHierarchy.equals(other.sourceInfoHierarchy))
			return false;
		if (sourceInfoID == null) {
			if (other.sourceInfoID != null)
				return false;
		} else if (!sourceInfoID.equals(other.sourceInfoID))
			return false;
		if (sourceInfoLast == null) {
			if (other.sourceInfoLast != null)
				return false;
		} else if (!sourceInfoLast.equals(other.sourceInfoLast))
			return false;
		if (sourceInfoName == null) {
			if (other.sourceInfoName != null)
				return false;
		} else if (!sourceInfoName.equals(other.sourceInfoName))
			return false;
		if (sourceInfoOfficeID == null) {
			if (other.sourceInfoOfficeID != null)
				return false;
		} else if (!sourceInfoOfficeID.equals(other.sourceInfoOfficeID))
			return false;
		if (!Arrays.equals(sourceInfoOid, other.sourceInfoOid))
			return false;
		if (sourceInfoResponsible == null) {
			if (other.sourceInfoResponsible != null)
				return false;
		} else if (!sourceInfoResponsible.equals(other.sourceInfoResponsible))
			return false;
		if (sourceInfoState == null) {
			if (other.sourceInfoState != null)
				return false;
		} else if (!sourceInfoState.equals(other.sourceInfoState))
			return false;
		if (sourceInfoTarget == null) {
			if (other.sourceInfoTarget != null)
				return false;
		} else if (!sourceInfoTarget.equals(other.sourceInfoTarget))
			return false;
		if (sourceInfoTargetHier == null) {
			if (other.sourceInfoTargetHier != null)
				return false;
		} else if (!sourceInfoTargetHier.equals(other.sourceInfoTargetHier))
			return false;
		if (sourceInfoType == null) {
			if (other.sourceInfoType != null)
				return false;
		} else if (!sourceInfoType.equals(other.sourceInfoType))
			return false;
		if (sourceInfoZip == null) {
			if (other.sourceInfoZip != null)
				return false;
		} else if (!sourceInfoZip.equals(other.sourceInfoZip))
			return false;
		if (sourceInfoZipPlusFour == null) {
			if (other.sourceInfoZipPlusFour != null)
				return false;
		} else if (!sourceInfoZipPlusFour.equals(other.sourceInfoZipPlusFour))
			return false;
		return true;
	}
    
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(VirtualHierarchySourceInfo.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeRequest>SourceInfo"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoHierarchy");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoHierarchy"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoAgentID");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoAgentID"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoOfficeID");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoOfficeID"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoState");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoState"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoZip");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoZip"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoZipPlusFour");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoZipPlusFour"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoID");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoID"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoTarget");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoTarget"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoCompany");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoCompany"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoResponsible");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoResponsible"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoAssignment");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoAssignment"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoChild");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoChild"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoTargetHier");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoTargetHier"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoFirst");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoFirst"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoLast");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoLast"));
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

}
