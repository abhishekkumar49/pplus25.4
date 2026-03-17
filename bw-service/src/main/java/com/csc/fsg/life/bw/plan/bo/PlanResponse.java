/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

import com.csc.fsg.life.bw.arch.bo.LoginResponse;
import com.csc.fsg.life.bw.hierarchy.bo.LOBHierarchyReturn;

@XmlRootElement(name = "TXLifeResponse")
public class PlanResponse extends LoginResponse implements java.io.Serializable {   	
    
    private String planOid;
    private String error_message;   
    private String startDate;   
    private String endDate;  
    private String effectiveDate;  
    private String packageTest;
    private String end_mode;  

    private PlanResults planResults;    
    private Constraints constraints;   
    private AgentHierarchyReturn agentHierReturn;   
    private LOBHierarchyReturn lobHierReturn;    
    
    /**
	 * @return the startDate
	 */
	public String getStartDate() {
		return startDate;
	}

	/**
	 * @param startDate the startDate to set
	 */
	 @XmlElement(name = "start_date")
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	/**
	 * @return the endDate
	 */
	public String getEndDate() {
		return endDate;
	}

	/**
	 * @param endDate the endDate to set
	 */
	 @XmlElement(name = "end_date")
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	/**
	 * @return the effectiveDate
	 */
	public String getEffectiveDate() {
		return effectiveDate;
	}

	/**
	 * @param effectiveDate the effectiveDate to set
	 */
	@XmlElement(name = "effective_date")
	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	/**
	 * @param planOid value for this PlanResponse.
     * 
     * @return planOid
     */
	public void setPlanOid(String planOid) {
		this.planOid = planOid;
	}

	/**
     * Sets the planOid value for this PlanResponse.
     * 
     * @param planOid
     */
	public String getPlanOid() {
		return planOid;
	}

	/**
     * Gets the error_message value for this PlanResponse.
     * 
     * @return error_message
     */
    public String getError_message() {
        return error_message;
    }

    /**
     * Sets the error_message value for this PlanResponse.
     * 
     * @param error_message
     */
    public void setError_message(String error_message) {
        this.error_message = error_message;
    }

    /**
     * Gets the planResults value for this PlanResponse.
     * 
     * @return planResults
     */
    public PlanResults getPlanResults() {
        return planResults;
    }

    /**
     * Sets the planResults value for this PlanResponse.
     * 
     * @param planResults
     */
    @XmlElement(name = "PlanResults")
    public void setPlanResults(PlanResults planResults) {
        this.planResults = planResults;
    }
    
    /**
     * Gets the constraints value for this PlanResponse.
     * 
     * @return constraints
     */
    public Constraints getConstraints() {
        return constraints;
    }

    /**
     * Sets the constraints value for this PlanResponse.
     * 
     * @param constraints
     */
    @XmlElement(name = "ReturnConstraints")
    public void setConstraints(Constraints constraints) {
        this.constraints = constraints;
    }

    /**
	 * @param packageTest the packageTest to set
	 */
    @XmlElement(name = "PackageTest")
	public void setPackageTest(String packageTest) {
		this.packageTest = packageTest;
	}

	/**
	 * @return the packageTest
	 */
	public String getPackageTest() {
		return packageTest;
	}

	/**
	 * @return the end_mode
	 */
	public String getEnd_mode() {
		return end_mode;
	}

	/**
	 * @param end_mode the end_mode to set
	 */
	public void setEnd_mode(String end_mode) {
		this.end_mode = end_mode;
	}
	
	/**
     * Gets the agentHierReturn value for this PlanResponse.
     * 
     * @return agentHierReturn
     */
    public AgentHierarchyReturn getAgentHierReturn() {
        return agentHierReturn;
    }
    
    /**
     * Sets the agentHierReturn value for this PlanResponse.
     * 
     * @param agentHierReturn
     */
    @XmlElement(name = "AgentHierReturn")
    public void setAgentHierReturn(AgentHierarchyReturn agentHierReturn) {
        this.agentHierReturn = agentHierReturn;
    }
    
	/**
     * Gets the lobHierReturn value for this PlanResponse.
     * 
     * @return lobHierReturn
     */
    public LOBHierarchyReturn getLobHierReturn() {
        return lobHierReturn;
    }

    /**
     * Sets the lobHierReturn value for this PlanResponse.
     * 
     * @param lobHierReturn
     */
    @XmlElement(name = "LOBHierReturn")
    public void setLobHierReturn(LOBHierarchyReturn lobHierReturn) {
        this.lobHierReturn = lobHierReturn;
    }
    @XmlTransient
	private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof PlanResponse)) return false;
        PlanResponse other = (PlanResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.transRefGUID==null && other.getTransRefGUID()==null) || 
             (this.transRefGUID!=null &&
              this.transRefGUID.equals(other.getTransRefGUID()))) &&
            ((this.transType==null && other.getTransType()==null) || 
             (this.transType!=null &&
              this.transType.equals(other.getTransType()))) &&
            ((this.transSubType==null && other.getTransSubType()==null) || 
             (this.transSubType!=null &&
              this.transSubType.equals(other.getTransSubType()))) &&
            ((this.transResult==null && other.getTransResult()==null) || 
             (this.transResult!=null &&
              this.transResult.equals(other.getTransResult()))) &&
             ((this.planOid==null && other.getPlanOid()==null) || 
              (this.planOid!=null &&
                this.planOid.equals(other.getPlanOid()))) &&
            ((this.error_message==null && other.getError_message()==null) || 
             (this.error_message!=null &&
              this.error_message.equals(other.getError_message()))) &&
            ((this.planResults==null && other.getPlanResults()==null) || 
             (this.planResults!=null &&
              this.planResults.equals(other.getPlanResults()))) &&
            ((this.constraints==null && other.getConstraints()==null) || 
             (this.constraints!=null &&
              this.constraints.equals(other.getConstraints()))) &&
            ((this.packageTest==null && other.getPackageTest()==null) || 
             (this.packageTest!=null &&
              this.packageTest.equals(other.getPackageTest()))) &&
            ((this.agentHierReturn==null && other.getAgentHierReturn()==null) || 
             (this.agentHierReturn!=null &&
              this.agentHierReturn.equals(other.getAgentHierReturn()))) &&
            ((this.lobHierReturn==null && other.getLobHierReturn()==null) || 
             (this.lobHierReturn!=null &&
              this.lobHierReturn.equals(other.getLobHierReturn())));
        __equalsCalc = null;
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
        if (getTransRefGUID() != null) {
            _hashCode += getTransRefGUID().hashCode();
        }
        if (getTransType() != null) {
            _hashCode += getTransType().hashCode();
        }
        if (getTransSubType() != null) {
            _hashCode += getTransSubType().hashCode();
        }
        if (getTransResult() != null) {
            _hashCode += getTransResult().hashCode();
        }
        if (getPlanOid() != null) {
            _hashCode += getPlanOid().hashCode();
        }
        if (getError_message() != null) {
            _hashCode += getError_message().hashCode();
        }
        if (getPlanResults() != null) {
            _hashCode += getPlanResults().hashCode();
        }
        if (getConstraints() != null) {
            _hashCode += getConstraints().hashCode();
        }
        if (getPackageTest() != null) {
            _hashCode += getPackageTest().hashCode();
        }
        if (getAgentHierReturn() != null) {
            _hashCode += getAgentHierReturn().hashCode();
        }
        if (getLobHierReturn() != null) {
            _hashCode += getLobHierReturn().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PlanResponse.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>TXLife>TXLifeResponse"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("transRefGUID");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "transRefGUID"));
//        elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("transType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "transType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("transSubType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "transSubType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("transResult");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "transResult"));
//        elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("planOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "planOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("error_message");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "error_message"));
//        elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("planResults");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "PlanResults"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>PlanResults"));
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("constraints");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnConstraints"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>ReturnConstraints"));
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("packageTest");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "PackageTest"));
//        elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("startDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "start_date"));
//        elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("endDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "end_date"));
//        elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("effectiveDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "effective_date"));
//        elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("end_mode");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "end_mode"));
//        elemField.setXmlType(new javax.xml.namespace.QName("", "string"));
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentHierReturn");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "AgentHierReturn"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>AgentHierReturn"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("lobHierReturn");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "LOBHierReturn"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>LOBHierReturn"));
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
//
}
