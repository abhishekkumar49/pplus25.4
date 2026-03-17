/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import java.util.Arrays;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "VirtHierReturn")
public class VirtualHierarchyReturn  implements java.io.Serializable {
	
    private String virtHierStatus;
    private String id;
    private String name;
    private String reportTo;
    private String responsible;
    private String assignment;
    private String assignmentOid;
    private String error_message;
    private String moreIndicator;
    
    private VirtualHierarchyCompanyHier[] companyHierList;
    private VirtualHierarchyReturnHierarchy[] returnHier;
    private VirtualHierarchyExpandedHier[] returnExpandedHier;

    /**
     * Gets the virtHierStatus value for this VirtualHierarchyReturn.
     * 
     * @return virtHierStatus
     */
    public String getVirtHierStatus() {
        return virtHierStatus;
    }

    /**
     * Sets the virtHierStatus value for this VirtualHierarchyReturn.
     * 
     * @param virtHierStatus
     */
    public void setVirtHierStatus(String virtHierStatus) {
        this.virtHierStatus = virtHierStatus;
    }

    /**
	 * @return the id
	 */
	public String getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	@XmlElement(name = "returnID")
	public void setId(String id) {
		this.id = id;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name the name to set
	 */
	@XmlElement(name = "returnName")
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return the reportTo
	 */
	public String getReportTo() {
		return reportTo;
	}

	/**
	 * @param reportTo the reportTo to set
	 */
	@XmlElement(name = "returnReportTo")
	public void setReportTo(String reportTo) {
		this.reportTo = reportTo;
	}

	/**
	 * @return the responsible
	 */
	public String getResponsible() {
		return responsible;
	}

	/**
	 * @param responsible the responsible to set
	 */
	@XmlElement(name = "returnResponsible")
	public void setResponsible(String responsible) {
		this.responsible = responsible;
	}

	/**
	 * @return the assignment
	 */
	public String getAssignment() {
		return assignment;
	}

	/**
	 * @param assignment the assignment to set
	 */
	@XmlElement(name = "returnAssignment")
	public void setAssignment(String assignment) {
		this.assignment = assignment;
	}

	/**
	 * @return the assignmentOid
	 */
	public String getAssignmentOid() {
		return assignmentOid;
	}

	/**
	 * @param assignmentOid the assignmentOid to set
	 */
	@XmlElement(name = "returnAssignmentOid")
	public void setAssignmentOid(String assignmentOid) {
		this.assignmentOid = assignmentOid;
	}
	
	/**
     * Gets the error_message value for this VirtualHierarchyReturn.
     * 
     * @return error_message
     */
    public String getError_message() {
        return error_message;
    }

    /**
     * Sets the error_message value for this VirtualHierarchyReturn.
     * 
     * @param error_message
     */
    public void setError_message(String error_message) {
        this.error_message = error_message;
    }
    
    /**
     * Gets the moreIndicator value for this VirtualHierarchyReturn.
     * 
     * @return moreIndicator
     */
    public String getMoreIndicator() {
        return moreIndicator;
    }

    /**
     * Sets the moreIndicator value for this VirtualHierarchyReturn.
     * 
     * @param moreIndicator
     */
    public void setMoreIndicator(String moreIndicator) {
        this.moreIndicator = moreIndicator;
    }

	/**
     * Gets the companyHierList value for this VirtualHierarchyReturn.
     * 
     * @return companyHierList
     */
    public VirtualHierarchyCompanyHier[] getCompanyHierList() {
        return companyHierList;
    }

    /**
     * Sets the companyHierList value for this VirtualHierarchyReturn.
     * 
     * @param companyHierList
     */
    @XmlElementWrapper(name = "CompanyHierList")
    @XmlElement(name = "CompHier")
    public void setCompanyHierList(VirtualHierarchyCompanyHier[] companyHierList) {
        this.companyHierList = companyHierList;
    }

    /**
     * Gets the returnHier value for this VirtualHierarchyReturn.
     * 
     * @return returnHier
     */
    public VirtualHierarchyReturnHierarchy[] getReturnHier() {
        return returnHier;
    }

    /**
     * Sets the returnHier value for this VirtualHierarchyReturn.
     * 
     * @param returnHier
     */
    @XmlElement(name = "ReturnHier")
    public void setReturnHier(VirtualHierarchyReturnHierarchy[] returnHier) {
        this.returnHier = returnHier;
    }

    public VirtualHierarchyReturnHierarchy getReturnHier(int i) {
        return this.returnHier[i];
    }

    public void setReturnHier(int i, VirtualHierarchyReturnHierarchy _value) {
        this.returnHier[i] = _value;
    }

    /**
     * Gets the returnExpandedHier value for this VirtualHierarchyReturn.
     * 
     * @return returnExpandedHier
     */
    public VirtualHierarchyExpandedHier[] getReturnExpandedHier() {
        return returnExpandedHier;
    }

    /**
     * Sets the returnExpandedHier value for this VirtualHierarchyReturn.
     * 
     * @param returnExpandedHier
     */
    @XmlElement(name = "ReturnExpandedHier")
    public void setReturnExpandedHier(VirtualHierarchyExpandedHier[] returnExpandedHier) {
        this.returnExpandedHier = returnExpandedHier;
    }

    public VirtualHierarchyExpandedHier getReturnExpandedHier(int i) {
        return this.returnExpandedHier[i];
    }

    public void setReturnExpandedHier(int i, VirtualHierarchyExpandedHier _value) {
        this.returnExpandedHier[i] = _value;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((assignment == null) ? 0 : assignment.hashCode());
		result = prime * result
				+ ((assignmentOid == null) ? 0 : assignmentOid.hashCode());
		result = prime * result + Arrays.hashCode(companyHierList);
		result = prime * result
				+ ((error_message == null) ? 0 : error_message.hashCode());
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		result = prime * result
				+ ((moreIndicator == null) ? 0 : moreIndicator.hashCode());
		result = prime * result + ((name == null) ? 0 : name.hashCode());
		result = prime * result
				+ ((reportTo == null) ? 0 : reportTo.hashCode());
		result = prime * result
				+ ((responsible == null) ? 0 : responsible.hashCode());
		result = prime * result + Arrays.hashCode(returnExpandedHier);
		result = prime * result + Arrays.hashCode(returnHier);
		result = prime * result
				+ ((virtHierStatus == null) ? 0 : virtHierStatus.hashCode());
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
		if (!(obj instanceof VirtualHierarchyReturn))
			return false;
		VirtualHierarchyReturn other = (VirtualHierarchyReturn) obj;
		if (assignment == null) {
			if (other.assignment != null)
				return false;
		} else if (!assignment.equals(other.assignment))
			return false;
		if (assignmentOid == null) {
			if (other.assignmentOid != null)
				return false;
		} else if (!assignmentOid.equals(other.assignmentOid))
			return false;
		if (!Arrays.equals(companyHierList, other.companyHierList))
			return false;
		if (error_message == null) {
			if (other.error_message != null)
				return false;
		} else if (!error_message.equals(other.error_message))
			return false;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		if (moreIndicator == null) {
			if (other.moreIndicator != null)
				return false;
		} else if (!moreIndicator.equals(other.moreIndicator))
			return false;
		if (name == null) {
			if (other.name != null)
				return false;
		} else if (!name.equals(other.name))
			return false;
		if (reportTo == null) {
			if (other.reportTo != null)
				return false;
		} else if (!reportTo.equals(other.reportTo))
			return false;
		if (responsible == null) {
			if (other.responsible != null)
				return false;
		} else if (!responsible.equals(other.responsible))
			return false;
		if (!Arrays.equals(returnExpandedHier, other.returnExpandedHier))
			return false;
		if (!Arrays.equals(returnHier, other.returnHier))
			return false;
		if (virtHierStatus == null) {
			if (other.virtHierStatus != null)
				return false;
		} else if (!virtHierStatus.equals(other.virtHierStatus))
			return false;
		return true;
	}

    
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(VirtualHierarchyReturn.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>VirtHierReturn"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("virtHierStatus");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "virtHierStatus"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("companyHierList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "CompanyHierList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>VirtHierReturn>CompanyHierList>CompHier"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "CompHier"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("id");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnID"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("name");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("reportTo");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnReportTo"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("responsible");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnResponsible"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("assignment");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnAssignment"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("assignmentOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnAssignmentOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("error_message");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "error_message"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("moreIndicator");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "moreIndicator"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnHier");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnHier"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>VirtHierReturn>ReturnHier"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnExpandedHier");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnExpandedHier"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>VirtHierReturn>ReturnExpandedHier"));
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
