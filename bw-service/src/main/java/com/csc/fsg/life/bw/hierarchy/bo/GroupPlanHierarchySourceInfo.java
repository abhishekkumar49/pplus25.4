/*Modifications: T0180*/
package com.csc.fsg.life.bw.hierarchy.bo;

import java.lang.reflect.Array;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "SourceInfo")
public class GroupPlanHierarchySourceInfo  implements java.io.Serializable {
	
    private String sourceInfoDate;
    private String sourceInfoOid;
    private String sourceInfoHierSlct;
    private String sourceInfoDate2;
    private String sourceInfoID;
    private String sourceInfoName;
    private String sourceInfoTarget;
    private String sourceInfoCompany;
    private String sourceInfoHierarchy;
    private String sourceInfoChild;
    private String companyName;
    private String effDate;
    private String transactionModeStr;
    private GroupPlanHierarchySourceInfoCoverage[] sourceInfoCvrg;
    private String sourceInfoFirst;
    private String sourceInfoLast;
    
    private int transactionMode;
    
    public static final int ADD_HIERARCHY 			= 1;
    public static final int UPDATE_HIERARCHY 		= 2;
    public static final int ADD_AGGREGATION 		= 3;
    public static final int UPDATE_AGGREGATION 		= 4;
    public static final int DELETE_NODE 			= 5;
    public static final int DELETE_HIERARCHY 		= 6;

    /**
     * Gets the sourceInfoDate value for this GroupPlanHierarchySourceInfo.
     * 
     * @return sourceInfoDate
     */
    public String getSourceInfoDate() {
        return sourceInfoDate;
    }

    /**
     * Sets the sourceInfoDate value for this GroupPlanHierarchySourceInfo.
     * 
     * @param sourceInfoDate
     */
    public void setSourceInfoDate(String sourceInfoDate) {
        this.sourceInfoDate = sourceInfoDate;
    }

    /**
     * Gets the sourceInfoOid value for this GroupPlanHierarchySourceInfo.
     * 
     * @return sourceInfoOid
     */
    public String getSourceInfoOid() {
        return sourceInfoOid;
    }

    /**
     * Sets the sourceInfoOid value for this GroupPlanHierarchySourceInfo.
     * 
     * @param sourceInfoOid
     */
    public void setSourceInfoOid(String sourceInfoOid) {
        this.sourceInfoOid = sourceInfoOid;
    }

    /**
     * Gets the sourceInfoHierSlct value for this GroupPlanHierarchySourceInfo.
     * 
     * @return sourceInfoHierSlct
     */
    public String getSourceInfoHierSlct() {
        return sourceInfoHierSlct;
    }

    /**
     * Sets the sourceInfoHierSlct value for this GroupPlanHierarchySourceInfo.
     * 
     * @param sourceInfoHierSlct
     */
    public void setSourceInfoHierSlct(String sourceInfoHierSlct) {
        this.sourceInfoHierSlct = sourceInfoHierSlct;
    }

    /**
     * Gets the sourceInfoDate2 value for this GroupPlanHierarchySourceInfo.
     * 
     * @return sourceInfoDate2
     */
    public String getSourceInfoDate2() {
        return sourceInfoDate2;
    }

    /**
     * Sets the sourceInfoDate2 value for this GroupPlanHierarchySourceInfo.
     * 
     * @param sourceInfoDate2
     */
    public void setSourceInfoDate2(String sourceInfoDate2) {
        this.sourceInfoDate2 = sourceInfoDate2;
    }

    /**
     * Gets the sourceInfoID value for this GroupPlanHierarchySourceInfo.
     * 
     * @return sourceInfoID
     */
    public String getSourceInfoID() {
        return sourceInfoID;
    }

    /**
     * Sets the sourceInfoID value for this GroupPlanHierarchySourceInfo.
     * 
     * @param sourceInfoID
     */
    public void setSourceInfoID(String sourceInfoID) {
        this.sourceInfoID = sourceInfoID;
    }

    /**
     * Gets the sourceInfoName value for this GroupPlanHierarchySourceInfo.
     * 
     * @return sourceInfoName
     */
    public String getSourceInfoName() {
        return sourceInfoName;
    }

    /**
     * Sets the sourceInfoName value for this GroupPlanHierarchySourceInfo.
     * 
     * @param sourceInfoName
     */
    public void setSourceInfoName(String sourceInfoName) {
        this.sourceInfoName = sourceInfoName;
    }

    /**
     * Gets the sourceInfoTarget value for this GroupPlanHierarchySourceInfo.
     * 
     * @return sourceInfoTarget
     */
    public String getSourceInfoTarget() {
        return sourceInfoTarget;
    }

    /**
     * Sets the sourceInfoTarget value for this GroupPlanHierarchySourceInfo.
     * 
     * @param sourceInfoTarget
     */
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
	public void setSourceInfoCompany(String sourceInfoCompany) {
		this.sourceInfoCompany = sourceInfoCompany;
	}
	
	/**
     * Gets the sourceInfoHierarchy value for this GroupPlanHierarchySourceInfo.
     * 
     * @return sourceInfoHierarchy
     */
    public String getSourceInfoHierarchy() {
        return sourceInfoHierarchy;
    }

    /**
     * Sets the sourceInfoHierarchy value for this GroupPlanHierarchySourceInfo.
     * 
     * @param sourceInfoHierarchy
     */
    public void setSourceInfoHierarchy(String sourceInfoHierarchy) {
        this.sourceInfoHierarchy = sourceInfoHierarchy;
    }

    /**
     * Gets the sourceInfoChild value for this GroupPlanHierarchySourceInfo.
     * 
     * @return sourceInfoChild
     */
    public String getSourceInfoChild() {
        return sourceInfoChild;
    }

    /**
     * Sets the sourceInfoChild value for this GroupPlanHierarchySourceInfo.
     * 
     * @param sourceInfoChild
     */
    public void setSourceInfoChild(String sourceInfoChild) {
        this.sourceInfoChild = sourceInfoChild;
    }

    /**
     * Gets the companyName value for this GroupPlanHierarchySourceInfo.
     * 
     * @return companyName
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * Sets the companyName value for this GroupPlanHierarchySourceInfo.
     * 
     * @param companyName
     */
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    /**
     * Gets the effDate value for this GroupPlanHierarchySourceInfo.
     * 
     * @return effDate
     */
    public String getEffDate() {
        return effDate;
    }

    /**
     * Sets the effDate value for this GroupPlanHierarchySourceInfo.
     * 
     * @param effDate
     */
    public void setEffDate(String effDate) {
        this.effDate = effDate;
    }

    /**
     * Gets the transactionMode value for this GroupPlanHierarchySourceInfo.
     * 
     * @return transactionMode
     */
    public String getTransactionModeStr() {
        return transactionModeStr;
    }

    /**
     * Sets the transactionMode value for this GroupPlanHierarchySourceInfo.
     * 
     * @param transactionMode
     */
    @XmlElement(name = "transactionMode")
    public void setTransactionModeStr(String transactionMode) {
        this.transactionModeStr = transactionMode;
    }

	/**
     * Gets the sourceInfoCvrg value for this GroupPlanHierarchySourceInfo.
     * 
     * @return sourceInfoCvrg
     */
    public GroupPlanHierarchySourceInfoCoverage[] getSourceInfoCvrg() {
        return sourceInfoCvrg;
    }

    /**
     * Sets the sourceInfoCvrg value for this GroupPlanHierarchySourceInfo.
     * 
     * @param sourceInfoCvrg
     */
    @XmlElement(name = "SourceInfoCvrg")
    public void setSourceInfoCvrg(GroupPlanHierarchySourceInfoCoverage[] sourceInfoCvrg) {
        this.sourceInfoCvrg = sourceInfoCvrg;
    }

    public GroupPlanHierarchySourceInfoCoverage getSourceInfoCvrg(int i) {
        return this.sourceInfoCvrg[i];
    }

    public void setSourceInfoCvrg(int i, GroupPlanHierarchySourceInfoCoverage _value) {
        this.sourceInfoCvrg[i] = _value;
    }
    
    /**
     * Gets the sourceInfoFirst value for this GroupPlanHierarchySourceInfo.
     * 
     * @return sourceInfoFirst
     */
    public String getSourceInfoFirst() {
        return sourceInfoFirst;
    }

    /**
     * Sets the sourceInfoFirst value for this GroupPlanHierarchySourceInfo.
     * 
     * @param sourceInfoFirst
     */
    public void setSourceInfoFirst(String sourceInfoFirst) {
        this.sourceInfoFirst = sourceInfoFirst;
    }

    /**
     * Gets the sourceInfoLast value for this GroupPlanHierarchySourceInfo.
     * 
     * @return sourceInfoLast
     */
    public String getSourceInfoLast() {
        return sourceInfoLast;
    }

    /**
     * Sets the sourceInfoLast value for this GroupPlanHierarchySourceInfo.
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
	public void setTransactionMode(int transactionMode) {
		this.transactionMode = transactionMode;
	}

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof GroupPlanHierarchySourceInfo)) return false;
        GroupPlanHierarchySourceInfo other = (GroupPlanHierarchySourceInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.sourceInfoDate==null && other.getSourceInfoDate()==null) || 
             (this.sourceInfoDate!=null &&
              this.sourceInfoDate.equals(other.getSourceInfoDate()))) &&
            ((this.sourceInfoCompany==null && other.getSourceInfoCompany()==null) || 
             (this.sourceInfoCompany!=null &&
              this.sourceInfoCompany.equals(other.getSourceInfoCompany()))) &&
            ((this.sourceInfoOid==null && other.getSourceInfoOid()==null) || 
             (this.sourceInfoOid!=null &&
              this.sourceInfoOid.equals(other.getSourceInfoOid()))) &&
            ((this.sourceInfoHierSlct==null && other.getSourceInfoHierSlct()==null) || 
             (this.sourceInfoHierSlct!=null &&
              this.sourceInfoHierSlct.equals(other.getSourceInfoHierSlct()))) &&
            ((this.sourceInfoDate2==null && other.getSourceInfoDate2()==null) || 
             (this.sourceInfoDate2!=null &&
              this.sourceInfoDate2.equals(other.getSourceInfoDate2()))) &&
            ((this.sourceInfoID==null && other.getSourceInfoID()==null) || 
             (this.sourceInfoID!=null &&
              this.sourceInfoID.equals(other.getSourceInfoID()))) &&
            ((this.sourceInfoName==null && other.getSourceInfoName()==null) || 
             (this.sourceInfoName!=null &&
              this.sourceInfoName.equals(other.getSourceInfoName()))) &&
            ((this.sourceInfoTarget==null && other.getSourceInfoTarget()==null) || 
             (this.sourceInfoTarget!=null &&
              this.sourceInfoTarget.equals(other.getSourceInfoTarget()))) &&
            ((this.sourceInfoHierarchy==null && other.getSourceInfoHierarchy()==null) || 
             (this.sourceInfoHierarchy!=null &&
              this.sourceInfoHierarchy.equals(other.getSourceInfoHierarchy()))) &&
            ((this.sourceInfoChild==null && other.getSourceInfoChild()==null) || 
             (this.sourceInfoChild!=null &&
              this.sourceInfoChild.equals(other.getSourceInfoChild()))) &&
            ((this.companyName==null && other.getCompanyName()==null) || 
             (this.companyName!=null &&
              this.companyName.equals(other.getCompanyName()))) &&
            ((this.effDate==null && other.getEffDate()==null) || 
             (this.effDate!=null &&
              this.effDate.equals(other.getEffDate()))) &&
            ((this.transactionModeStr==null && other.getTransactionModeStr()==null) || 
             (this.transactionModeStr!=null &&
              this.transactionModeStr.equals(other.getTransactionModeStr()))) &&
            ((this.sourceInfoCvrg==null && other.getSourceInfoCvrg()==null) || 
             (this.sourceInfoCvrg!=null &&
              java.util.Arrays.equals(this.sourceInfoCvrg, other.getSourceInfoCvrg()))) &&
            ((this.sourceInfoFirst==null && other.getSourceInfoFirst()==null) || 
             (this.sourceInfoFirst!=null &&
              this.sourceInfoFirst.equals(other.getSourceInfoFirst()))) &&
            ((this.sourceInfoLast==null && other.getSourceInfoLast()==null) || 
             (this.sourceInfoLast!=null &&
              this.sourceInfoLast.equals(other.getSourceInfoLast())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getSourceInfoDate() != null) {
            _hashCode += getSourceInfoDate().hashCode();
        }
        if (getSourceInfoOid() != null) {
            _hashCode += getSourceInfoOid().hashCode();
        }
        if (getSourceInfoCompany() != null) {
            _hashCode += getSourceInfoCompany().hashCode();
        }
        if (getSourceInfoHierSlct() != null) {
            _hashCode += getSourceInfoHierSlct().hashCode();
        }
        if (getSourceInfoDate2() != null) {
            _hashCode += getSourceInfoDate2().hashCode();
        }
        if (getSourceInfoID() != null) {
            _hashCode += getSourceInfoID().hashCode();
        }
        if (getSourceInfoName() != null) {
            _hashCode += getSourceInfoName().hashCode();
        }
        if (getSourceInfoTarget() != null) {
            _hashCode += getSourceInfoTarget().hashCode();
        }
        if (getSourceInfoHierarchy() != null) {
            _hashCode += getSourceInfoHierarchy().hashCode();
        }
        if (getSourceInfoChild() != null) {
            _hashCode += getSourceInfoChild().hashCode();
        }
        if (getCompanyName() != null) {
            _hashCode += getCompanyName().hashCode();
        }
        if (getEffDate() != null) {
            _hashCode += getEffDate().hashCode();
        }
        if (getTransactionModeStr() != null) {
            _hashCode += getTransactionModeStr().hashCode();
        }
        if (getSourceInfoCvrg() != null) {
            for (int i=0;
                 i<Array.getLength(getSourceInfoCvrg());
                 i++) {
                Object obj = Array.get(getSourceInfoCvrg(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSourceInfoFirst() != null) {
            _hashCode += getSourceInfoFirst().hashCode();
        }
        if (getSourceInfoLast() != null) {
            _hashCode += getSourceInfoLast().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(GroupPlanHierarchySourceInfo.class, true);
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
//        elemField.setFieldName("sourceInfoHierarchy");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoHierarchy"));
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
//        elemField.setFieldName("companyName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "companyName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("effDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "effDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("transactionModeStr");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "transactionMode"));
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
