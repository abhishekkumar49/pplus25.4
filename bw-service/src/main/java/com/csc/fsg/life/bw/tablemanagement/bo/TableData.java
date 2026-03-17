/*Modifications: T0180*/
package com.csc.fsg.life.bw.tablemanagement.bo;

import java.lang.reflect.Array;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "TableResults")
public class TableData  implements java.io.Serializable {
	
    private String tableOid;
    private String code;
    private String label;
    private String effectiveDate;
    private String planStatus;
    private String error_message;
    private String effDate;
    private String endDate;
    private String tableStatus;
    private String[] dataTypes;
    
    private SampleType[] sampleList;
    private TableSearchResult[] tableSearchResults;
    private TableAccessCriteria[] criteriaList;
    private TableReturnValue[] returnValueList;
    private TableColumnHeader[] tableColumns;
    private TableRow[] tableData;
    private UpdatedTableRow[] updatedTableRows;
    private String moreIndicator;


    /**
     * Gets the tableOid value for this TableData.
     * 
     * @return tableOid
     */
    public String getTableOid() {
        return tableOid;
    }


    /**
     * Sets the tableOid value for this TableData.
     * 
     * @param tableOid
     */
    @XmlElement(name = "returnTableOid")
    public void setTableOid(String tableOid) {
        this.tableOid = tableOid;
    }


    /**
     * Gets the code value for this TableData.
     * 
     * @return code
     */
    public String getCode() {
        return code;
    }


    /**
     * Sets the code value for this TableData.
     * 
     * @param code
     */
    @XmlElement(name = "returnCode")  
    public void setCode(String code) {
        this.code = code;
    }


    /**
     * Gets the label value for this TableData.
     * 
     * @return label
     */
    public String getLabel() {
        return label;
    }


    /**
     * Sets the label value for this TableData.
     * 
     * @param label
     */
    @XmlElement(name = "returnLabel")    
    public void setLabel(String label) {
        this.label = label;
    }


    /**
     * Gets the effectiveDate value for this TableData.
     * 
     * @return effectiveDate
     */
    public String getEffectiveDate() {
        return effectiveDate;
    }


    /**
     * Sets the effectiveDate value for this TableData.
     * 
     * @param effectiveDate
     */
    @XmlElement(name = "returnEffectiveDate")
    public void setEffectiveDate(String effectiveDate) {
        this.effectiveDate = effectiveDate;
    }
    
    /**
     * Gets the planStatus value for this TableData.
     * 
     * @return planStatus
     */
    public String getPlanStatus() {
        return planStatus;
    }


    /**
     * Sets the planStatus value for this TableData.
     * 
     * @param planStatus
     */
    public void setPlanStatus(String planStatus) {
        this.planStatus = planStatus;
    }
    
    /**
     * Gets the error_message value for this TableData.
     * 
     * @return error_message
     */
    public String getError_message() {
        return error_message;
    }


    /**
     * Sets the error_message value for this TableData.
     * 
     * @param error_message
     */
    public void setError_message(String error_message) {
        this.error_message = error_message;
    }
    
    /**
     * Gets the effDate value for this TableData.
     * 
     * @return effDate
     */
    public String getEffDate() {
        return effDate;
    }


    /**
     * Sets the effDate value for this TableData.
     * 
     * @param effDate
     */
    @XmlElement(name = "returnEffDate")
    public void setEffDate(String effectiveDate) {
        this.effDate = effectiveDate;
    }


    /**
     * Gets the endDate value for this TableData.
     * 
     * @return endDate
     */
    public String getEndDate() {
        return endDate;
    }


    /**
     * Sets the endDate value for this TableData.
     * 
     * @param endDate
     */
    @XmlElement(name = "returnEndDate")
    public void setEndDate(String returnEndDate) {
        this.endDate = returnEndDate;
    }


    /**
     * Gets the tableStatus value for this TableData.
     * 
     * @return tableStatus
     */
    public String getTableStatus() {
        return tableStatus;
    }


    /**
     * Sets the tableStatus value for this TableData.
     * 
     * @param tableStatus
     */
    @XmlElement(name = "TableStatus")
    public void setTableStatus(String tableStatus) {
        this.tableStatus = tableStatus;
    }


    /**
     * Gets the dataTypes value for this TableData.
     * 
     * @return dataTypes
     */
    public String[] getDataTypes() {
        return dataTypes;
    }


    /**
     * Sets the dataTypes value for this TableData.
     * 
     * @param dataTypes
     */
    @XmlElementWrapper(name = "ReturnDataTypes")
    @XmlElement(name = "returnDataType")
    public void setDataTypes(String[] dataTypes) {
        this.dataTypes = dataTypes;
    }
    
    /**
     * Gets the tableSearchResults value for this TableData.
     * 
     * @return tableSearchResults
     */
    public TableSearchResult[] getTableSearchResults() {
        return tableSearchResults;
    }

    /**
     * Sets the tableSearchResults value for this TableData.
     * 
     * @param tableSearchResults
     */
    @XmlElement(name = "TableResult")
    public void setTableSearchResults(TableSearchResult[] tableSearchResults) {
        this.tableSearchResults = tableSearchResults;
    }

    public TableSearchResult getTableSearchResults(int i) {
        return this.tableSearchResults[i];
    }

    public void setTableSearchResults(int i, TableSearchResult _value) {
        this.tableSearchResults[i] = _value;
    }

    /**
     * Gets the sampleList value for this TableData.
     * 
     * @return sampleList
     */
    public SampleType[] getSampleList() {
        return sampleList;
    }


    /**
     * Sets the sampleList value for this TableData.
     * 
     * @param sampleList
     */
    @XmlElementWrapper(name = "ReturnSampleList")
    @XmlElement(name = "SampleType")
    public void setSampleList(SampleType[] sampleList) {
        this.sampleList = sampleList;
    }


    /**
     * Gets the criteriaList value for this TableData.
     * 
     * @return criteriaList
     */
    public TableAccessCriteria[] getCriteriaList() {
        return criteriaList;
    }


    /**
     * Sets the criteriaList value for this TableData.
     * 
     * @param criteriaList
     */
    @XmlElementWrapper(name = "CriteriaList")
    @XmlElement(name = "Criteria")
    public void setCriteriaList(TableAccessCriteria[] criteriaList) {
        this.criteriaList = criteriaList;
    }


    /**
     * Gets the returnValueList value for this TableData.
     * 
     * @return returnValueList
     */
    public TableReturnValue[] getReturnValueList() {
        return returnValueList;
    }


    /**
     * Sets the returnValueList value for this TableData.
     * 
     * @param returnValueList
     */
    @XmlElementWrapper(name = "ReturnValueList")
    @XmlElement(name = "ReturnValue")
    public void setReturnValueList(TableReturnValue[] returnValueList) {
        this.returnValueList = returnValueList;
    }


    /**
     * Gets the tableColumns value for this TableData.
     * 
     * @return tableColumns
     */
    public TableColumnHeader[] getTableColumns() {
        return tableColumns;
    }


    /**
     * Sets the tableColumns value for this TableData.
     * 
     * @param tableColumns
     */
    @XmlElementWrapper(name = "ReturnTableColumns")
    @XmlElement(name = "HeaderInfo")
    public void setTableColumns(TableColumnHeader[] tableColumns) {
        this.tableColumns = tableColumns;
    }


    /**
     * Gets the tableData value for this TableData.
     * 
     * @return tableData
     */
    public TableRow[] getTableData() {
        return tableData;
    }


    /**
     * Sets the tableData value for this TableData.
     * 
     * @param tableData
     */
    @XmlElementWrapper(name = "ReturnTableData")
    @XmlElement(name = "RowData")
    public void setTableData(TableRow[] tableData) {
        this.tableData = tableData;
    }


    /**
     * Gets the updatedTableRows value for this TableData.
     * 
     * @return updatedTableRows
     */
    public UpdatedTableRow[] getUpdatedTableRows() {
        return updatedTableRows;
    }


    /**
     * Sets the updatedTableRows value for this TableData.
     * 
     * @param updatedTableRows
     */
    @XmlElementWrapper(name = "UpdatedTableRows")
    @XmlElement(name = "RowData")
    public void setUpdatedTableRows(UpdatedTableRow[] updatedTableRows) {
        this.updatedTableRows = updatedTableRows;
    }
    
    /**
     * Gets the moreIndicator value for this TableData.
     * 
     * @return moreIndicator
     */
    public String getMoreIndicator() {
        return moreIndicator;
    }

    /**
     * Sets the moreIndicator value for this TableData.
     * 
     * @param moreIndicator
     */
    public void setMoreIndicator(String moreIndicator) {
        this.moreIndicator = moreIndicator;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof TableData)) return false;
        TableData other = (TableData) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.tableOid==null && other.getTableOid()==null) || 
             (this.tableOid!=null &&
              this.tableOid.equals(other.getTableOid()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.label==null && other.getLabel()==null) || 
             (this.label!=null &&
              this.label.equals(other.getLabel()))) &&
            ((this.effectiveDate==null && other.getEffectiveDate()==null) || 
             (this.effectiveDate!=null &&
              this.effectiveDate.equals(other.getEffectiveDate()))) &&
            ((this.planStatus==null && other.getPlanStatus()==null) || 
             (this.planStatus!=null &&
              this.planStatus.equals(other.getPlanStatus()))) &&
            ((this.error_message==null && other.getError_message()==null) || 
             (this.error_message!=null &&
              this.error_message.equals(other.getError_message()))) &&
            ((this.endDate==null && other.getEndDate()==null) || 
             (this.endDate!=null &&
              this.endDate.equals(other.getEndDate()))) &&
            ((this.tableStatus==null && other.getTableStatus()==null) || 
             (this.tableStatus!=null &&
              this.tableStatus.equals(other.getTableStatus()))) &&
            ((this.dataTypes==null && other.getDataTypes()==null) || 
             (this.dataTypes!=null &&
              java.util.Arrays.equals(this.dataTypes, other.getDataTypes()))) &&
            ((this.sampleList==null && other.getSampleList()==null) || 
             (this.sampleList!=null &&
              java.util.Arrays.equals(this.sampleList, other.getSampleList()))) &&
            ((this.criteriaList==null && other.getCriteriaList()==null) || 
             (this.criteriaList!=null &&
              java.util.Arrays.equals(this.criteriaList, other.getCriteriaList()))) &&
            ((this.tableSearchResults==null && other.getTableSearchResults()==null) || 
             (this.tableSearchResults!=null &&
              java.util.Arrays.equals(this.tableSearchResults, other.getTableSearchResults()))) &&
            ((this.returnValueList==null && other.getReturnValueList()==null) || 
             (this.returnValueList!=null &&
              java.util.Arrays.equals(this.returnValueList, other.getReturnValueList()))) &&
            ((this.tableColumns==null && other.getTableColumns()==null) || 
             (this.tableColumns!=null &&
              java.util.Arrays.equals(this.tableColumns, other.getTableColumns()))) &&
            ((this.tableData==null && other.getTableData()==null) || 
             (this.tableData!=null &&
              java.util.Arrays.equals(this.tableData, other.getTableData()))) &&
            ((this.updatedTableRows==null && other.getUpdatedTableRows()==null) || 
             (this.updatedTableRows!=null &&
              java.util.Arrays.equals(this.updatedTableRows, other.getUpdatedTableRows()))) &&
            ((this.moreIndicator==null && other.getMoreIndicator()==null) || 
             (this.moreIndicator!=null &&
              this.moreIndicator.equals(other.getMoreIndicator())));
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
        if (getTableOid() != null) {
            _hashCode += getTableOid().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getLabel() != null) {
            _hashCode += getLabel().hashCode();
        }
        if (getEffectiveDate() != null) {
            _hashCode += getEffectiveDate().hashCode();
        }
        if (getPlanStatus() != null) {
            _hashCode += getPlanStatus().hashCode();
        }
        if (getError_message() != null) {
            _hashCode += getError_message().hashCode();
        }
        if (getEndDate() != null) {
            _hashCode += getEndDate().hashCode();
        }
        if (getTableStatus() != null) {
            _hashCode += getTableStatus().hashCode();
        }
        if (getDataTypes() != null) {
            for (int i=0;
                 i<Array.getLength(getDataTypes());
                 i++) {
                Object obj = Array.get(getDataTypes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSampleList() != null) {
            for (int i=0;
                 i<Array.getLength(getSampleList());
                 i++) {
                Object obj = Array.get(getSampleList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getTableSearchResults() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTableSearchResults());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTableSearchResults(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCriteriaList() != null) {
            for (int i=0;
                 i<Array.getLength(getCriteriaList());
                 i++) {
                Object obj = Array.get(getCriteriaList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getReturnValueList() != null) {
            for (int i=0;
                 i<Array.getLength(getReturnValueList());
                 i++) {
                Object obj = Array.get(getReturnValueList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getTableColumns() != null) {
            for (int i=0;
                 i<Array.getLength(getTableColumns());
                 i++) {
                Object obj = Array.get(getTableColumns(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getTableData() != null) {
            for (int i=0;
                 i<Array.getLength(getTableData());
                 i++) {
                Object obj = Array.get(getTableData(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getUpdatedTableRows() != null) {
            for (int i=0;
                 i<Array.getLength(getUpdatedTableRows());
                 i++) {
                Object obj = Array.get(getUpdatedTableRows(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getMoreIndicator() != null) {
            _hashCode += getMoreIndicator().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(TableData.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>TableResults"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("tableOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnTableOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("code");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnCode"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("label");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnLabel"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("effectiveDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnEffectiveDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("planStatus");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "planStatus"));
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
//        elemField.setFieldName("effDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnEffDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("endDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnEndDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("tableStatus");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "TableStatus"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("dataTypes");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnDataTypes"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "returnDataType"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("sampleList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnSampleList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>TableResults>ReturnSampleList>SampleType"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "SampleType"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("tableSearchResults");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "TableResult"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>TableResults>TableResult"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("criteriaList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "CriteriaList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>TableResults>CriteriaList>Criteria"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Criteria"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnValueList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnValueList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>TableResults>ReturnValueList>ReturnValue"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "ReturnValue"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("tableColumns");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnTableColumns"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>TableResults>ReturnTableColumns>HeaderInfo"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "HeaderInfo"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("tableData");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnTableData"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>TableResults>ReturnTableData>RowData"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "RowData"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("updatedTableRows");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "UpdatedTableRows"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>TableResults>UpdatedTableRows>RowData"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "RowData"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("moreIndicator");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "moreIndicator"));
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
