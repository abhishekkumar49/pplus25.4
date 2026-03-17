/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import java.util.Arrays;
import java.util.Date;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

@XmlRootElement(name = "SourceInfo")
public class PhysicalHierarchySourceInfo  implements java.io.Serializable {
	
    private String physHierStatus;
    private String sourceInfoDate;
    private String sourceInfoCompany;
    private String companyName;
    private String[] sourceInfoOid;
    private String sourceInfoResponsible;
    private String sourceInfoName;
    private String sourceInfoAssignment;
    private String sourceInfoTarget;
    private String sourceInfoHierarchy;
    private String sourceInfoAgentID;
    private String sourceInfoOfficeID;
    private String sourceInfoID;
    private String sourceInfoState;
    private String sourceInfoZip;
    private String sourceInfoZipPlusFour;
    private String sourceInfoChild;
    private String sourceInfoCountry;
    private String sourceInfoFirst;
    private String sourceInfoLast;
    
    private int transactionMode;
    
    public static final int ADD_HIERARCHY 			= 1;
    public static final int UPDATE_HIERARCHY 		= 2;
    public static final int ADD_AGGREGATION 		= 3;
    public static final int UPDATE_AGGREGATION 		= 4;
    public static final int DELETE_NODE 			= 5;
    public static final int DELETE_HIERARCHY 		= 6;
    public static final int ASSIGN_AGENCY 			= 7;

	/**
	 * @return the companyName
	 */
	public String getCompanyName() {
		return companyName;
	}

	/**
	 * @param companyName the companyName to set
	 */
	@XmlTransient
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public PhysicalHierarchySourceInfo() {
    	// Set Default values
    	sourceInfoDate = "20110607";
    }

    /**
     * Gets the physHierStatus value for this PhysicalHierarchySourceInfo.
     * 
     * @return physHierStatus
     */
    public String getPhysHierStatus() {
        return physHierStatus;
    }

    /**
     * Sets the physHierStatus value for this PhysicalHierarchySourceInfo.
     * 
     * @param physHierStatus
     */
    public void setPhysHierStatus(String physHierStatus) {
        this.physHierStatus = physHierStatus;
    }

    /**
     * Gets the sourceInfoDate value for this PhysicalHierarchySourceInfo.
     * 
     * @return sourceInfoDate
     */
    public String getSourceInfoDate() {
        return sourceInfoDate;
    }

    /**
     * Sets the sourceInfoDate value for this PhysicalHierarchySourceInfo.
     * 
     * @param sourceInfoDate
     */
    public void setSourceInfoDate(String sourceInfoDate) {
        this.sourceInfoDate = sourceInfoDate;
    }

    /**
     * Gets the sourceInfoCompany value for this PhysicalHierarchySourceInfo.
     * 
     * @return sourceInfoCompany
     */
    public String getSourceInfoCompany() {
        return sourceInfoCompany;
    }

    /**
     * Sets the sourceInfoCompany value for this PhysicalHierarchySourceInfo.
     * 
     * @param sourceInfoCompany
     */
    public void setSourceInfoCompany(String sourceInfoCompany) {
        this.sourceInfoCompany = sourceInfoCompany;
    }

    /**
     * Gets the sourceInfoOid value for this PhysicalHierarchySourceInfo.
     * 
     * @return sourceInfoOid
     */
    public String[] getSourceInfoOid() {
        return sourceInfoOid;
    }

    /**
     * Sets the sourceInfoOid value for this PhysicalHierarchySourceInfo.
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
     * Gets the sourceInfoResponsible value for this PhysicalHierarchySourceInfo.
     * 
     * @return sourceInfoResponsible
     */
    public String getSourceInfoResponsible() {
        return sourceInfoResponsible;
    }

    /**
     * Sets the sourceInfoResponsible value for this PhysicalHierarchySourceInfo.
     * 
     * @param sourceInfoResponsible
     */
    public void setSourceInfoResponsible(String sourceInfoResponsible) {
        this.sourceInfoResponsible = sourceInfoResponsible;
    }

    /**
     * Gets the sourceInfoName value for this PhysicalHierarchySourceInfo.
     * 
     * @return sourceInfoName
     */
    public String getSourceInfoName() {
        return sourceInfoName;
    }

    /**
     * Sets the sourceInfoName value for this PhysicalHierarchySourceInfo.
     * 
     * @param sourceInfoName
     */
    public void setSourceInfoName(String sourceInfoName) {
        this.sourceInfoName = sourceInfoName;
    }

    /**
     * Gets the sourceInfoAssignment value for this PhysicalHierarchySourceInfo.
     * 
     * @return sourceInfoAssignment
     */
    public String getSourceInfoAssignment() {
        return sourceInfoAssignment;
    }

    /**
     * Sets the sourceInfoAssignment value for this PhysicalHierarchySourceInfo.
     * 
     * @param sourceInfoAssignment
     */
    public void setSourceInfoAssignment(String sourceInfoAssignment) {
        this.sourceInfoAssignment = sourceInfoAssignment;
    }

    /**
     * Gets the sourceInfoTarget value for this PhysicalHierarchySourceInfo.
     * 
     * @return sourceInfoTarget
     */
    public String getSourceInfoTarget() {
        return sourceInfoTarget;
    }

    /**
     * Sets the sourceInfoTarget value for this PhysicalHierarchySourceInfo.
     * 
     * @param sourceInfoTarget
     */
    public void setSourceInfoTarget(String sourceInfoTarget) {
        this.sourceInfoTarget = sourceInfoTarget;
    }

    /**
     * Gets the sourceInfoHierarchy value for this PhysicalHierarchySourceInfo.
     * 
     * @return sourceInfoHierarchy
     */
    public String getSourceInfoHierarchy() {
        return sourceInfoHierarchy;
    }

    /**
     * Sets the sourceInfoHierarchy value for this PhysicalHierarchySourceInfo.
     * 
     * @param sourceInfoHierarchy
     */
    public void setSourceInfoHierarchy(String sourceInfoHierarchy) {
        this.sourceInfoHierarchy = sourceInfoHierarchy;
    }

    /**
     * Gets the sourceInfoAgentID value for this PhysicalHierarchySourceInfo.
     * 
     * @return sourceInfoAgentID
     */
    public String getSourceInfoAgentID() {
        return sourceInfoAgentID;
    }

    /**
     * Sets the sourceInfoAgentID value for this PhysicalHierarchySourceInfo.
     * 
     * @param sourceInfoAgentID
     */
    public void setSourceInfoAgentID(String sourceInfoAgentID) {
        this.sourceInfoAgentID = sourceInfoAgentID;
    }

    /**
     * Gets the sourceInfoOfficeID value for this PhysicalHierarchySourceInfo.
     * 
     * @return sourceInfoOfficeID
     */
    public String getSourceInfoOfficeID() {
        return sourceInfoOfficeID;
    }

    /**
     * Sets the sourceInfoOfficeID value for this PhysicalHierarchySourceInfo.
     * 
     * @param sourceInfoOfficeID
     */
    public void setSourceInfoOfficeID(String sourceInfoOfficeID) {
        this.sourceInfoOfficeID = sourceInfoOfficeID;
    }

    /**
     * Gets the sourceInfoID value for this PhysicalHierarchySourceInfo.
     * 
     * @return sourceInfoID
     */
    public String getSourceInfoID() {
        return sourceInfoID;
    }

    /**
     * Sets the sourceInfoID value for this PhysicalHierarchySourceInfo.
     * 
     * @param sourceInfoID
     */
    public void setSourceInfoID(String sourceInfoID) {
        this.sourceInfoID = sourceInfoID;
    }
    
    /**
     * Gets the sourceInfoState value for this PhysicalHierarchySourceInfo.
     * 
     * @return sourceInfoState
     */
    public String getSourceInfoState() {
        return sourceInfoState;
    }

    /**
     * Sets the sourceInfoState value for this PhysicalHierarchySourceInfo.
     * 
     * @param sourceInfoState
     */
    public void setSourceInfoState(String sourceInfoState) {
        this.sourceInfoState = sourceInfoState;
    }

    /**
	 * @return the sourceInfoCountry
	 */
	public String getSourceInfoCountry() {
		return sourceInfoCountry;
	}

	/**
	 * @param sourceInfoCountry the sourceInfoCountry to set
	 */
	public void setSourceInfoCountry(String sourceInfoCountry) {
		this.sourceInfoCountry = sourceInfoCountry;
	}
	
	/**
     * Gets the sourceInfoZip value for this PhysicalHierarchySourceInfo.
     * 
     * @return sourceInfoZip
     */
    public String getSourceInfoZip() {
        return sourceInfoZip;
    }

    /**
     * Sets the sourceInfoZip value for this PhysicalHierarchySourceInfo.
     * 
     * @param sourceInfoZip
     */
    public void setSourceInfoZip(String sourceInfoZip) {
        this.sourceInfoZip = sourceInfoZip;
    }

    /**
     * Gets the sourceInfoZipPlusFour value for this PhysicalHierarchySourceInfo.
     * 
     * @return sourceInfoZipPlusFour
     */
    public String getSourceInfoZipPlusFour() {
        return sourceInfoZipPlusFour;
    }

    /**
     * Sets the sourceInfoZipPlusFour value for this PhysicalHierarchySourceInfo.
     * 
     * @param sourceInfoZipPlusFour
     */
    public void setSourceInfoZipPlusFour(String sourceInfoZipPlusFour) {
        this.sourceInfoZipPlusFour = sourceInfoZipPlusFour;
    }
    
    /**
     * Gets the sourceInfoChild value for this PhysicalHierarchySourceInfo.
     * 
     * @return sourceInfoChild
     */
    public java.lang.String getSourceInfoChild() {
        return sourceInfoChild;
    }

    /**
     * Sets the sourceInfoChild value for this PhysicalHierarchySourceInfo.
     * 
     * @param sourceInfoChild
     */
    public void setSourceInfoChild(java.lang.String sourceInfoChild) {
        this.sourceInfoChild = sourceInfoChild;
    }
    
    /**
     * Gets the sourceInfoFirst value for this PhysicalHierarchySourceInfo.
     * 
     * @return sourceInfoFirst
     */
    public String getSourceInfoFirst() {
        return sourceInfoFirst;
    }

    /**
     * Sets the sourceInfoFirst value for this PhysicalHierarchySourceInfo.
     * 
     * @param sourceInfoFirst
     */
    public void setSourceInfoFirst(String sourceInfoFirst) {
        this.sourceInfoFirst = sourceInfoFirst;
    }

    /**
     * Gets the sourceInfoLast value for this PhysicalHierarchySourceInfo.
     * 
     * @return sourceInfoLast
     */
    public String getSourceInfoLast() {
        return sourceInfoLast;
    }

    /**
     * Sets the sourceInfoLast value for this PhysicalHierarchySourceInfo.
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

   
	private Date effDate;
  

	public Date getEffDate() {
		return effDate;
	}
	
	@XmlTransient
	public void setEffDate(Date effDate) {
		this.effDate = effDate;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((physHierStatus == null) ? 0 : physHierStatus.hashCode());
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
		result = prime
				* result
				+ ((sourceInfoCountry == null) ? 0 : sourceInfoCountry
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
		if (!(obj instanceof PhysicalHierarchySourceInfo))
			return false;
		PhysicalHierarchySourceInfo other = (PhysicalHierarchySourceInfo) obj;
		if (physHierStatus == null) {
			if (other.physHierStatus != null)
				return false;
		} else if (!physHierStatus.equals(other.physHierStatus))
			return false;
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
		if (sourceInfoCountry == null) {
			if (other.sourceInfoCountry != null)
				return false;
		} else if (!sourceInfoCountry.equals(other.sourceInfoCountry))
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
//        new org.apache.axis.description.TypeDesc(PhysicalHierarchySourceInfo.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeRequest>SourceInfo"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("physHierStatus");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "physHierStatus"));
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
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoOid"));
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
//        elemField.setFieldName("sourceInfoName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoName"));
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
//        elemField.setFieldName("sourceInfoTarget");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoTarget"));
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
//        elemField.setFieldName("sourceInfoID");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoID"));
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
//        elemField.setFieldName("sourceInfoCountry");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoCountry"));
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
//        elemField.setFieldName("sourceInfoChild");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoChild"));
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
