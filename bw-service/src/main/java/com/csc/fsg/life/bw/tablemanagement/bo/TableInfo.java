/*Modifications: T0180*/
package com.csc.fsg.life.bw.tablemanagement.bo;

import java.lang.reflect.Array;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "SourceInfo")
public class TableInfo  implements java.io.Serializable {
	
    private String sourceInfoDate;
    private String sourceInfoEndDate;
    private String sourceInfoOid;
    private String sourceInfoId;
    private String sourceInfoName;
    private String sourceInfoCode;
    private String sourceInfoLabel;
    private String sourceInfoRatchet;
    private String sourceInfoFirst;
    private String sourceInfoLast;

    private AccessCriteriaInfo[] accessCriterias;
    private ReturnValueInfo[] returnValues;
    private TableDataRowInfo[] sourceDataRow;

    /**
     * Gets the sourceInfoDate value for this TableInfo.
     * 
     * @return sourceInfoDate
     */
    public String getSourceInfoDate() {
        return sourceInfoDate;
    }


    /**
     * Sets the sourceInfoDate value for this TableInfo.
     * 
     * @param sourceInfoDate
     */
    public void setSourceInfoDate(String sourceInfoDate) {
        this.sourceInfoDate = sourceInfoDate;
    }
    
    /**
     * Gets the sourceInfoEndDate value for this TableInfo.
     * 
     * @return sourceInfoEndDate
     */
    public String getSourceInfoEndDate() {
        return sourceInfoEndDate;
    }


    /**
     * Sets the sourceInfoEndDate value for this TableInfo.
     * 
     * @param sourceInfoEndDate
     */
    @XmlElement(name = "sourceInfoDateEnd")
    public void setSourceInfoEndDate(String sourceInfoEndDate) {
        this.sourceInfoEndDate = sourceInfoEndDate;
    }


    /**
     * Gets the sourceInfoOid value for this TableInfo.
     * 
     * @return sourceInfoOid
     */
    public String getSourceInfoOid() {
        return sourceInfoOid;
    }


    /**
     * Sets the sourceInfoOid value for this TableInfo.
     * 
     * @param sourceInfoOid
     */
    public void setSourceInfoOid(String sourceInfoOid) {
        this.sourceInfoOid = sourceInfoOid;
    }
    
    /**
     * Gets the sourceInfoId value for this TableInfo.
     * 
     * @return sourceInfoId
     */
    public String getSourceInfoId() {
        return sourceInfoId;
    }


    /**
     * Sets the sourceInfoId value for this TableInfo.
     * 
     * @param sourceInfoId
     */
    public void setSourceInfoId(String sourceInfoId) {
        this.sourceInfoId = sourceInfoId;
    }
    
    /**
     * Gets the sourceInfoName value for this TableInfo.
     * 
     * @return sourceInfoName
     */
    public String getSourceInfoName() {
        return sourceInfoName;
    }


    /**
     * Sets the sourceInfoName value for this TableInfo.
     * 
     * @param sourceInfoName
     */
    public void setSourceInfoName(String sourceInfoName) {
        this.sourceInfoName = sourceInfoName;
    }


    /**
     * Gets the sourceInfoCode value for this TableInfo.
     * 
     * @return sourceInfoCode
     */
    public String getSourceInfoCode() {
        return sourceInfoCode;
    }


    /**
     * Sets the sourceInfoCode value for this TableInfo.
     * 
     * @param sourceInfoCode
     */
    public void setSourceInfoCode(String sourceInfoCode) {
        this.sourceInfoCode = sourceInfoCode;
    }


    /**
     * Gets the sourceInfoLabel value for this TableInfo.
     * 
     * @return sourceInfoLabel
     */
    public String getSourceInfoLabel() {
        return sourceInfoLabel;
    }


    /**
     * Sets the sourceInfoLabel value for this TableInfo.
     * 
     * @param sourceInfoLabel
     */
    public void setSourceInfoLabel(String sourceInfoLabel) {
        this.sourceInfoLabel = sourceInfoLabel;
    }


    /**
     * Gets the sourceInfoRatchet value for this TableInfo.
     * 
     * @return sourceInfoRatchet
     */
    public String getSourceInfoRatchet() {
        return sourceInfoRatchet;
    }


    /**
     * Sets the sourceInfoRatchet value for this TableInfo.
     * 
     * @param sourceInfoRatchet
     */
    public void setSourceInfoRatchet(String sourceInfoRatchet) {
        this.sourceInfoRatchet = sourceInfoRatchet;
    }


    /**
     * Gets the sourceInfoFirst value for this TableInfo.
     * 
     * @return sourceInfoFirst
     */
    public String getSourceInfoFirst() {
        return sourceInfoFirst;
    }


    /**
     * Sets the sourceInfoFirst value for this TableInfo.
     * 
     * @param sourceInfoFirst
     */
    public void setSourceInfoFirst(String sourceInfoFirst) {
        this.sourceInfoFirst = sourceInfoFirst;
    }


    /**
     * Gets the sourceInfoLast value for this TableInfo.
     * 
     * @return sourceInfoLast
     */
    public String getSourceInfoLast() {
        return sourceInfoLast;
    }


    /**
     * Sets the sourceInfoLast value for this TableInfo.
     * 
     * @param sourceInfoLast
     */
    public void setSourceInfoLast(String sourceInfoLast) {
        this.sourceInfoLast = sourceInfoLast;
    }


    /**
     * Gets the accessCriterias value for this TableInfo.
     * 
     * @return accessCriterias
     */
    public AccessCriteriaInfo[] getAccessCriterias() {
        return accessCriterias;
    }


    /**
     * Sets the accessCriterias value for this TableInfo.
     * 
     * @param accessCriterias
     */
    @XmlElementWrapper(name = "AccessCriteria")
    @XmlElement(name = "Criteria")
    public void setAccessCriterias(AccessCriteriaInfo[] accessCriterias) {
        this.accessCriterias = accessCriterias;
    }


    /**
     * Gets the returnValues value for this TableInfo.
     * 
     * @return returnValues
     */
    public ReturnValueInfo[] getReturnValues() {
        return returnValues;
    }


    /**
     * Sets the returnValues value for this TableInfo.
     * 
     * @param returnValues
     */
    @XmlElementWrapper(name = "ReturnValues")
    @XmlElement(name = "ReturnValue")
    public void setReturnValues(ReturnValueInfo[] returnValues) {
        this.returnValues = returnValues;
    }


    /**
     * Gets the sourceDataRow value for this TableInfo.
     * 
     * @return sourceDataRow
     */
    public TableDataRowInfo[] getSourceDataRow() {
        return sourceDataRow;
    }


    /**
     * Sets the sourceDataRow value for this TableInfo.
     * 
     * @param sourceDataRow
     */
    @XmlElement(name = "SourceDataRow")
    public void setSourceDataRow(TableDataRowInfo[] sourceDataRow) {
        this.sourceDataRow = sourceDataRow;
    }

    public TableDataRowInfo getSourceDataRow(int i) {
        return this.sourceDataRow[i];
    }

    public void setSourceDataRow(int i, TableDataRowInfo _value) {
        this.sourceDataRow[i] = _value;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof TableInfo)) return false;
        TableInfo other = (TableInfo) obj;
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
            ((this.sourceInfoEndDate==null && other.getSourceInfoEndDate()==null) || 
             (this.sourceInfoEndDate!=null &&
              this.sourceInfoEndDate.equals(other.getSourceInfoEndDate()))) &&
            ((this.sourceInfoOid==null && other.getSourceInfoOid()==null) || 
             (this.sourceInfoOid!=null &&
              this.sourceInfoOid.equals(other.getSourceInfoOid()))) &&
            ((this.sourceInfoId==null && other.getSourceInfoId()==null) || 
             (this.sourceInfoId!=null &&
              this.sourceInfoId.equals(other.getSourceInfoId()))) &&
            ((this.sourceInfoName==null && other.getSourceInfoName()==null) || 
             (this.sourceInfoName!=null &&
              this.sourceInfoName.equals(other.getSourceInfoName()))) &&
            ((this.sourceInfoLabel==null && other.getSourceInfoLabel()==null) || 
             (this.sourceInfoLabel!=null &&
              this.sourceInfoLabel.equals(other.getSourceInfoLabel()))) &&
            ((this.sourceInfoRatchet==null && other.getSourceInfoRatchet()==null) || 
             (this.sourceInfoRatchet!=null &&
              this.sourceInfoRatchet.equals(other.getSourceInfoRatchet()))) &&
            ((this.sourceInfoFirst==null && other.getSourceInfoFirst()==null) || 
             (this.sourceInfoFirst!=null &&
              this.sourceInfoFirst.equals(other.getSourceInfoFirst()))) &&
            ((this.sourceInfoLast==null && other.getSourceInfoLast()==null) || 
             (this.sourceInfoLast!=null &&
              this.sourceInfoLast.equals(other.getSourceInfoLast()))) &&
            ((this.accessCriterias==null && other.getAccessCriterias()==null) || 
             (this.accessCriterias!=null &&
              java.util.Arrays.equals(this.accessCriterias, other.getAccessCriterias()))) &&
            ((this.returnValues==null && other.getReturnValues()==null) || 
             (this.returnValues!=null &&
              java.util.Arrays.equals(this.returnValues, other.getReturnValues()))) &&
            ((this.sourceDataRow==null && other.getSourceDataRow()==null) || 
             (this.sourceDataRow!=null &&
              java.util.Arrays.equals(this.sourceDataRow, other.getSourceDataRow())));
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
        if (getSourceInfoEndDate() != null) {
            _hashCode += getSourceInfoEndDate().hashCode();
        }
        if (getSourceInfoOid() != null) {
            _hashCode += getSourceInfoOid().hashCode();
        }
        if (getSourceInfoId() != null) {
            _hashCode += getSourceInfoId().hashCode();
        }
        if (getSourceInfoName() != null) {
            _hashCode += getSourceInfoName().hashCode();
        }
        if (getSourceInfoCode() != null) {
            _hashCode += getSourceInfoCode().hashCode();
        }
        if (getSourceInfoLabel() != null) {
            _hashCode += getSourceInfoLabel().hashCode();
        }
        if (getSourceInfoRatchet() != null) {
            _hashCode += getSourceInfoRatchet().hashCode();
        }
        if (getSourceInfoFirst() != null) {
            _hashCode += getSourceInfoFirst().hashCode();
        }
        if (getSourceInfoLast() != null) {
            _hashCode += getSourceInfoLast().hashCode();
        }
        if (getAccessCriterias() != null) {
            for (int i=0;
                 i<Array.getLength(getAccessCriterias());
                 i++) {
                Object obj = Array.get(getAccessCriterias(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getReturnValues() != null) {
            for (int i=0;
                 i<Array.getLength(getReturnValues());
                 i++) {
                Object obj = Array.get(getReturnValues(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSourceDataRow() != null) {
            for (int i=0;
                 i<Array.getLength(getSourceDataRow());
                 i++) {
                Object obj = Array.get(getSourceDataRow(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(TableInfo.class, true);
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
//        elemField.setFieldName("sourceInfoEndDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoDateEnd"));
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
//        elemField.setFieldName("sourceInfoId");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoId"));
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
//        elemField.setFieldName("sourceInfoCode");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoCode"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoLabel");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoLabel"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceInfoRatchet");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "sourceInfoRatchet"));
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
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("accessCriterias");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "AccessCriteria"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeRequest>SourceInfo>AccessCriteria>Criteria"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Criteria"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnValues");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnValues"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeRequest>SourceInfo>ReturnValues>ReturnValue"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "ReturnValue"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sourceDataRow");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "SourceDataRow"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeRequest>SourceInfo>SourceDataRow"));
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
