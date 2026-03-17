/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import java.util.Arrays;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "PhysHierReturn")
public class PhysicalHierarchyReturn  implements java.io.Serializable {
	
    private String physHeirRootOid;
    private String physHierRootName;
    private String physHierStatus;

    private String effDate;
    private String id;
    private String name;
    private String reportTo;
    private String responsible;
    private String assignment;
    private String assignmentOid;
    private String error_message;
    private String moreIndicator;
    
    private PhysicalHierarchyCompanyHier[] companyHierList;
    private PhysHierReturnReturnUnassOffices unassOffices;
    private PhysicalHierarchyReturnHierarchy[] returnHier;
    private PhysicalHierarchyExpandedHier[] expandedHier;

    /**
     * Gets the physHeirRootOid value for this PhysicalHierarchyReturn.
     * 
     * @ physHeirRootOid
     */
    public String getPhysHeirRootOid() {
        return physHeirRootOid;
    }

    /**
     * Sets the physHeirRootOid value for this PhysicalHierarchyReturn.
     * 
     * @param physHeirRootOid
     */
    public void setPhysHeirRootOid(String physHeirRootOid) {
        this.physHeirRootOid = physHeirRootOid;
    }

    /**
     * Gets the physHierRootName value for this PhysicalHierarchyReturn.
     * 
     * @return physHierRootName
     */
    public String getPhysHierRootName() {
        return physHierRootName;
    }

    /**
     * Sets the physHierRootName value for this PhysicalHierarchyReturn.
     * 
     * @param physHierRootName
     */
    public void setPhysHierRootName(String physHierRootName) {
        this.physHierRootName = physHierRootName;
    }

    /**
     * Gets the physHierStatus value for this PhysicalHierarchyReturn.
     * 
     * @return physHierStatus
     */
    public String getPhysHierStatus() {
        return physHierStatus;
    }

    /**
     * Sets the physHierStatus value for this PhysicalHierarchyReturn.
     * 
     * @param physHierStatus
     */
    public void setPhysHierStatus(String physHierStatus) {
        this.physHierStatus = physHierStatus;
    }

    /**
     * Gets the effDate value for this PhysicalHierarchyReturn.
     * 
     * @return effDate
     */
    public String getEffDate() {
        return effDate;
    }

    /**
     * Sets the effDate value for this PhysicalHierarchyReturn.
     * 
     * @param effDate
     */
    @XmlElement(name = "returnEffDate")
    public void setEffDate(String effDate) {
        this.effDate = effDate;
    }

    /**
     * Gets the id value for this PhysicalHierarchyReturn.
     * 
     * @return id
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the id value for this PhysicalHierarchyReturn.
     * 
     * @param id
     */
    @XmlElement(name = "returnID")
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the name value for this PhysicalHierarchyReturn.
     * 
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name value for this PhysicalHierarchyReturn.
     * 
     * @param name
     */
    @XmlElement(name = "returnName")
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the reportTo value for this PhysicalHierarchyReturn.
     * 
     * @return reportTo
     */
    public String getReportTo() {
        return reportTo;
    }

    /**
     * Sets the reportTo value for this PhysicalHierarchyReturn.
     * 
     * @param reportTo
     */
    @XmlElement(name = "returnReportTo")
    public void setReportTo(String reportTo) {
        this.reportTo = reportTo;
    }

    /**
     * Gets the responsible value for this PhysicalHierarchyReturn.
     * 
     * @return responsible
     */
    public String getResponsible() {
        return responsible;
    }

    /**
     * Sets the responsible value for this PhysicalHierarchyReturn.
     * 
     * @param responsible
     */
    @XmlElement(name = "returnResponsible")
    public void setResponsible(String responsible) {
        this.responsible = responsible;
    }

    /**
     * Gets the assignment value for this PhysicalHierarchyReturn.
     * 
     * @return assignment
     */
    public String getAssignment() {
        return assignment;
    }

    /**
     * Sets the assignment value for this PhysicalHierarchyReturn.
     * 
     * @param assignment
     */
    @XmlElement(name = "returnAssignment")
    public void setAssignment(String assignment) {
        this.assignment = assignment;
    }

    /**
     * Gets the assignmentOid value for this PhysicalHierarchyReturn.
     * 
     * @return assignmentOid
     */
    public String getAssignmentOid() {
        return assignmentOid;
    }

    /**
     * Sets the assignmentOid value for this PhysicalHierarchyReturn.
     * 
     * @param assignmentOid
     */
    @XmlElement(name = "returnAssignmentOid")
    public void setAssignmentOid(String assignmentOid) {
        this.assignmentOid = assignmentOid;
    }

    /**
     * Gets the error_message value for this PhysicalHierarchyReturn.
     * 
     * @return error_message
     */
    public String getError_message() {
        return error_message;
    }

    /**
     * Sets the error_message value for this PhysicalHierarchyReturn.
     * 
     * @param error_message
     */
    public void setError_message(String error_message) {
        this.error_message = error_message;
    }
    
    /**
     * Gets the moreIndicator value for this PhysicalHierarchyReturn.
     * 
     * @return moreIndicator
     */
    public String getMoreIndicator() {
        return moreIndicator;
    }

    /**
     * Sets the moreIndicator value for this PhysicalHierarchyReturn.
     * 
     * @param moreIndicator
     */
    public void setMoreIndicator(String moreIndicator) {
        this.moreIndicator = moreIndicator;
    }

    /**
     * Gets the companyHierList value for this PhysicalHierarchyReturn.
     * 
     * @return companyHierList
     */
    public PhysicalHierarchyCompanyHier[] getCompanyHierList() {
        return companyHierList;
    }

    /**
     * Sets the companyHierList value for this PhysicalHierarchyReturn.
     * 
     * @param companyHierList
     */
    @XmlElementWrapper(name = "CompanyHierList")
    @XmlElement(name = "CompHier")
    public void setCompanyHierList(PhysicalHierarchyCompanyHier[] companyHierList) {
        this.companyHierList = companyHierList;
    }

    /**
     * Gets the unassOffices value for this PhysicalHierarchyReturn.
     * 
     * @return unassOffices
     */
    public PhysHierReturnReturnUnassOffices getUnassOffices() {
        return unassOffices;
    }

    /**
     * Sets the unassOffices value for this PhysicalHierarchyReturn.
     * 
     * @param unassOffices
     */
    @XmlElement(name = "ReturnUnassOffices")
    public void setUnassOffices(PhysHierReturnReturnUnassOffices unassOffices) {
        this.unassOffices = unassOffices;
    }

    /**
     * Gets the returnHier value for this PhysicalHierarchyReturn.
     * 
     * @return returnHier
     */
    public PhysicalHierarchyReturnHierarchy[] getReturnHier() {
        return returnHier;
    }

    /**
     * Sets the returnHier value for this PhysicalHierarchyReturn.
     * 
     * @param returnHier
     */
    @XmlElement(name = "ReturnHier")
    public void setReturnHier(PhysicalHierarchyReturnHierarchy[] returnHier) {
        this.returnHier = returnHier;
    }
    
    public PhysicalHierarchyReturnHierarchy getReturnHier(int i) {
        return this.returnHier[i];
    }

    public void setReturnHier(int i, PhysicalHierarchyReturnHierarchy _value) {
        this.returnHier[i] = _value;
    }

    /**
     * Gets the expandedHier value for this PhysicalHierarchyReturn.
     * 
     * @return expandedHier
     */
    public PhysicalHierarchyExpandedHier[] getExpandedHier() {
        return expandedHier;
    }

    /**
     * Sets the expandedHier value for this PhysicalHierarchyReturn.
     * 
     * @param expandedHier
     */
    @XmlElement(name = "ReturnExpandedHier")
    public void setExpandedHier(PhysicalHierarchyExpandedHier[] expandedHier) {
        this.expandedHier = expandedHier;
    }
    
    public PhysicalHierarchyExpandedHier getExpandedHier(int i) {
        return this.expandedHier[i];
    }

    public void setExpandedHier(int i, PhysicalHierarchyExpandedHier _value) {
        this.expandedHier[i] = _value;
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
		result = prime * result + ((effDate == null) ? 0 : effDate.hashCode());
		result = prime * result
				+ ((error_message == null) ? 0 : error_message.hashCode());
		result = prime * result + Arrays.hashCode(expandedHier);
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		result = prime * result
				+ ((moreIndicator == null) ? 0 : moreIndicator.hashCode());
		result = prime * result + ((name == null) ? 0 : name.hashCode());
		result = prime * result
				+ ((physHeirRootOid == null) ? 0 : physHeirRootOid.hashCode());
		result = prime
				* result
				+ ((physHierRootName == null) ? 0 : physHierRootName.hashCode());
		result = prime * result
				+ ((physHierStatus == null) ? 0 : physHierStatus.hashCode());
		result = prime * result
				+ ((reportTo == null) ? 0 : reportTo.hashCode());
		result = prime * result
				+ ((responsible == null) ? 0 : responsible.hashCode());
		result = prime * result + Arrays.hashCode(returnHier);
		result = prime * result
				+ ((unassOffices == null) ? 0 : unassOffices.hashCode());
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
		if (!(obj instanceof PhysicalHierarchyReturn))
			return false;
		PhysicalHierarchyReturn other = (PhysicalHierarchyReturn) obj;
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
		if (effDate == null) {
			if (other.effDate != null)
				return false;
		} else if (!effDate.equals(other.effDate))
			return false;
		if (error_message == null) {
			if (other.error_message != null)
				return false;
		} else if (!error_message.equals(other.error_message))
			return false;
		if (!Arrays.equals(expandedHier, other.expandedHier))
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
		if (physHeirRootOid == null) {
			if (other.physHeirRootOid != null)
				return false;
		} else if (!physHeirRootOid.equals(other.physHeirRootOid))
			return false;
		if (physHierRootName == null) {
			if (other.physHierRootName != null)
				return false;
		} else if (!physHierRootName.equals(other.physHierRootName))
			return false;
		if (physHierStatus == null) {
			if (other.physHierStatus != null)
				return false;
		} else if (!physHierStatus.equals(other.physHierStatus))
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
		if (!Arrays.equals(returnHier, other.returnHier))
			return false;
		if (unassOffices == null) {
			if (other.unassOffices != null)
				return false;
		} else if (!unassOffices.equals(other.unassOffices))
			return false;
		return true;
	}

   

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PhysicalHierarchyReturn.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>PhysHierReturn"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("physHeirRootOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "physHeirRootOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("physHierRootName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "physHierRootName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("physHierStatus");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "physHierStatus"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("effDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnEffDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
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
//        typeDesc.addFieldDesc(elemField);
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
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("companyHierList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "CompanyHierList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>PhysHierReturn>CompanyHierList>CompHier"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "CompHier"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("unassOffices");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnUnassOffices"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>PhysHierReturn>ReturnUnassOffices"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);        
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnHier");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnHier"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>PhysHierReturn>ReturnHier"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("expandedHier");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnExpandedHier"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>PhysHierReturn>ReturnExpandedHier"));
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
