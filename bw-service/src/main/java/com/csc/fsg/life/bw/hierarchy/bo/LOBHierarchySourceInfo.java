/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import java.util.Arrays;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

@XmlRootElement(name = "SourceInfo")
public class LOBHierarchySourceInfo  implements java.io.Serializable {
	
    private String sourceInfoDate;
    private String sourceInfoOid;
    private String sourceInfoHierSlct;
    private String sourceInfoDate2;
    private String sourceInfoID;
    private String sourceInfoName;
    private String sourceInfoTarget;
    private String sourceInfoCompany;
    private LOBHierarchySourceInfoCoverage[] sourceInfoCvrg;
    private String sourceInfoFirst;
    private String sourceInfoLast;
    
    private int transactionMode;
    
	public static final int ADD_HIERARCHY 		= 1;
	public static final int UPDATE_HIERARCHY 	= 2;
	public static final int ADD_AGGREGATION 	= 3;
	public static final int UPDATE_AGGREGATION 	= 4;
	public static final int DELETE_NODE 		= 5;
	public static final int DELETE_HIERARCHY 	= 6;

    /**
     * Gets the sourceInfoDate value for this LOBHierarchySourceInfo.
     * 
     * @return sourceInfoDate
     */
    public String getSourceInfoDate() {
        return sourceInfoDate;
    }

    /**
     * Sets the sourceInfoDate value for this LOBHierarchySourceInfo.
     * 
     * @param sourceInfoDate
     */
    @XmlElement
    public void setSourceInfoDate(String sourceInfoDate) {
        this.sourceInfoDate = sourceInfoDate;
    }

    /**
     * Gets the sourceInfoOid value for this LOBHierarchySourceInfo.
     * 
     * @return sourceInfoOid
     */
    public String getSourceInfoOid() {
        return sourceInfoOid;
    }

    /**
     * Sets the sourceInfoOid value for this LOBHierarchySourceInfo.
     * 
     * @param sourceInfoOid
     */
    @XmlElement
    public void setSourceInfoOid(String sourceInfoOid) {
        this.sourceInfoOid = sourceInfoOid;
    }

    /**
     * Gets the sourceInfoHierSlct value for this LOBHierarchySourceInfo.
     * 
     * @return sourceInfoHierSlct
     */
    public String getSourceInfoHierSlct() {
        return sourceInfoHierSlct;
    }

    /**
     * Sets the sourceInfoHierSlct value for this LOBHierarchySourceInfo.
     * 
     * @param sourceInfoHierSlct
     */
    @XmlElement
    public void setSourceInfoHierSlct(String sourceInfoHierSlct) {
        this.sourceInfoHierSlct = sourceInfoHierSlct;
    }

    /**
     * Gets the sourceInfoDate2 value for this LOBHierarchySourceInfo.
     * 
     * @return sourceInfoDate2
     */
    public String getSourceInfoDate2() {
        return sourceInfoDate2;
    }

    /**
     * Sets the sourceInfoDate2 value for this LOBHierarchySourceInfo.
     * 
     * @param sourceInfoDate2
     */
    @XmlElement
    public void setSourceInfoDate2(String sourceInfoDate2) {
        this.sourceInfoDate2 = sourceInfoDate2;
    }

    /**
     * Gets the sourceInfoID value for this LOBHierarchySourceInfo.
     * 
     * @return sourceInfoID
     */
    public String getSourceInfoID() {
        return sourceInfoID;
    }

    /**
     * Sets the sourceInfoID value for this LOBHierarchySourceInfo.
     * 
     * @param sourceInfoID
     */
    @XmlElement
    public void setSourceInfoID(String sourceInfoID) {
        this.sourceInfoID = sourceInfoID;
    }

    /**
     * Gets the sourceInfoName value for this LOBHierarchySourceInfo.
     * 
     * @return sourceInfoName
     */
    public String getSourceInfoName() {
        return sourceInfoName;
    }

    /**
     * Sets the sourceInfoName value for this LOBHierarchySourceInfo.
     * 
     * @param sourceInfoName
     */
    @XmlElement
    public void setSourceInfoName(String sourceInfoName) {
        this.sourceInfoName = sourceInfoName;
    }

    /**
     * Gets the sourceInfoTarget value for this LOBHierarchySourceInfo.
     * 
     * @return sourceInfoTarget
     */
    public String getSourceInfoTarget() {
        return sourceInfoTarget;
    }

    /**
     * Sets the sourceInfoTarget value for this LOBHierarchySourceInfo.
     * 
     * @param sourceInfoTarget
     */
    @XmlElement
    public void setSourceInfoTarget(String sourceInfoTarget) {
        this.sourceInfoTarget = sourceInfoTarget;
    }

    /**
	 * @return the sourceInfoCompany
	 */
	public String getSourceInfoCompany() {
		return sourceInfoCompany;
	}

	/**
	 * @param sourceInfoCompany the sourceInfoCompany to set
	 */
	 @XmlElement
	public void setSourceInfoCompany(String sourceInfoCompany) {
		this.sourceInfoCompany = sourceInfoCompany;
	}

	/**
     * Gets the sourceInfoCvrg value for this LOBHierarchySourceInfo.
     * 
     * @return sourceInfoCvrg
     */
    public LOBHierarchySourceInfoCoverage[] getSourceInfoCvrg() {
        return sourceInfoCvrg;
    }

    /**
     * Sets the sourceInfoCvrg value for this LOBHierarchySourceInfo.
     * 
     * @param sourceInfoCvrg
     */
    @XmlElement(name = "SourceInfoCvrg")
    public void setSourceInfoCvrg(LOBHierarchySourceInfoCoverage[] sourceInfoCvrg) {
        this.sourceInfoCvrg = sourceInfoCvrg;
    }

    public LOBHierarchySourceInfoCoverage getSourceInfoCvrg(int i) {
        return this.sourceInfoCvrg[i];
    }

    public void setSourceInfoCvrg(int i, LOBHierarchySourceInfoCoverage _value) {
        this.sourceInfoCvrg[i] = _value;
    }
    
    /**
     * Gets the sourceInfoFirst value for this LOBHierarchySourceInfo.
     * 
     * @return sourceInfoFirst
     */
    public String getSourceInfoFirst() {
        return sourceInfoFirst;
    }

    /**
     * Sets the sourceInfoFirst value for this LOBHierarchySourceInfo.
     * 
     * @param sourceInfoFirst
     */
    @XmlElement
    public void setSourceInfoFirst(String sourceInfoFirst) {
        this.sourceInfoFirst = sourceInfoFirst;
    }

    /**
     * Gets the sourceInfoLast value for this LOBHierarchySourceInfo.
     * 
     * @return sourceInfoLast
     */
    public String getSourceInfoLast() {
        return sourceInfoLast;
    }

    /**
     * Sets the sourceInfoLast value for this LOBHierarchySourceInfo.
     * 
     * @param sourceInfoLast
     */
    @XmlElement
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
				+ ((sourceInfoCompany == null) ? 0 : sourceInfoCompany
						.hashCode());
		result = prime * result + Arrays.hashCode(sourceInfoCvrg);
		result = prime * result
				+ ((sourceInfoDate == null) ? 0 : sourceInfoDate.hashCode());
		result = prime * result
				+ ((sourceInfoDate2 == null) ? 0 : sourceInfoDate2.hashCode());
		result = prime * result
				+ ((sourceInfoFirst == null) ? 0 : sourceInfoFirst.hashCode());
		result = prime
				* result
				+ ((sourceInfoHierSlct == null) ? 0 : sourceInfoHierSlct
						.hashCode());
		result = prime * result
				+ ((sourceInfoID == null) ? 0 : sourceInfoID.hashCode());
		result = prime * result
				+ ((sourceInfoLast == null) ? 0 : sourceInfoLast.hashCode());
		result = prime * result
				+ ((sourceInfoName == null) ? 0 : sourceInfoName.hashCode());
		result = prime * result
				+ ((sourceInfoOid == null) ? 0 : sourceInfoOid.hashCode());
		result = prime
				* result
				+ ((sourceInfoTarget == null) ? 0 : sourceInfoTarget.hashCode());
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
		if (!(obj instanceof LOBHierarchySourceInfo))
			return false;
		LOBHierarchySourceInfo other = (LOBHierarchySourceInfo) obj;
		if (sourceInfoCompany == null) {
			if (other.sourceInfoCompany != null)
				return false;
		} else if (!sourceInfoCompany.equals(other.sourceInfoCompany))
			return false;
		if (!Arrays.equals(sourceInfoCvrg, other.sourceInfoCvrg))
			return false;
		if (sourceInfoDate == null) {
			if (other.sourceInfoDate != null)
				return false;
		} else if (!sourceInfoDate.equals(other.sourceInfoDate))
			return false;
		if (sourceInfoDate2 == null) {
			if (other.sourceInfoDate2 != null)
				return false;
		} else if (!sourceInfoDate2.equals(other.sourceInfoDate2))
			return false;
		if (sourceInfoFirst == null) {
			if (other.sourceInfoFirst != null)
				return false;
		} else if (!sourceInfoFirst.equals(other.sourceInfoFirst))
			return false;
		if (sourceInfoHierSlct == null) {
			if (other.sourceInfoHierSlct != null)
				return false;
		} else if (!sourceInfoHierSlct.equals(other.sourceInfoHierSlct))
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
		if (sourceInfoOid == null) {
			if (other.sourceInfoOid != null)
				return false;
		} else if (!sourceInfoOid.equals(other.sourceInfoOid))
			return false;
		if (sourceInfoTarget == null) {
			if (other.sourceInfoTarget != null)
				return false;
		} else if (!sourceInfoTarget.equals(other.sourceInfoTarget))
			return false;
		return true;
	}

   
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(LOBHierarchySourceInfo.class, true);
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
//        elemField.setFieldName("sourceInfoOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoHierSlct");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoHierSlct"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoDate"));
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
//        
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoID");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoID"));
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
//        elemField.setFieldName("sourceInfoCvrg");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "SourceInfoCvrg"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>SourceInfoCvrg"));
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
