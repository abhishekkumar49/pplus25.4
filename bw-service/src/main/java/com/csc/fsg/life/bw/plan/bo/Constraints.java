package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

/*Modifications: T0180*/

@XmlRootElement(name = "ReturnConstraints")
public class Constraints  implements java.io.Serializable {
	
    private EligibilityRule[] eligibilityRule;	
    private AgentHierarchy agentHierarchy;	
    private LOBHierarchy lobHierarchy;	
    private Status status;	
    private Timing timing;	
    private Role role;   
    private BypassField bypassField;    
    private Other other;    
    private String[] historyDateList;
    private String historyDate;

    /**
     * Gets the eligibilityRule value for this Constraints.
     * 
     * @return eligibilityRule
     */
    public EligibilityRule[] getEligibilityRule() {
        return eligibilityRule;
    }

    /**
     * Sets the eligibilityRule value for this Constraints.
     * 
     * @param eligibilityRule
     */
    @XmlElementWrapper(name = "ReturnEligibilityRule")
	@XmlElement(name = "EligibilityRule")
    public void setEligibilityRule(EligibilityRule[] eligibilityRule) {
        this.eligibilityRule = eligibilityRule;
    }

    /**
     * Gets the agentHierarchy value for this Constraints.
     * 
     * @return agentHierarchy
     */
    public AgentHierarchy getAgentHierarchy() {
        return agentHierarchy;
    }

    /**
     * Sets the agentHierarchy value for this Constraints.
     * 
     * @param agentHierarchy
     */
    @XmlElement(name = "ReturnAgentHierarchy")
    public void setAgentHierarchy(AgentHierarchy agentHierarchy) {
        this.agentHierarchy = agentHierarchy;
    }

    /**
     * Gets the lobHierarchy value for this Constraints.
     * 
     * @return LOBHierarchy
     */
    public LOBHierarchy getLobHierarchy() {
        return lobHierarchy;
    }

    /**
     * Sets the lobHierarchy value for this Constraints.
     * 
     * @param lobHierarchy
     */
    @XmlElement(name = "ReturnLOBHierarchy")
    public void setLobHierarchy(LOBHierarchy lobHierarchy) {
        this.lobHierarchy = lobHierarchy;
    }

    /**
     * Gets the status value for this Constraints.
     * 
     * @return status
     */
    public Status getStatus() {
        return status;
    }

    /**
     * Sets the status value for this Constraints.
     * 
     * @param status
     */
    @XmlElement(name = "ReturnStatus")
    public void setStatus(Status status) {
        this.status = status;
    }

    /**
     * Gets the timing value for this Constraints.
     * 
     * @return timing
     */
    public Timing getTiming() {
        return timing;
    }

    /**
     * Sets the timing value for this Constraints.
     * 
     * @param timing
     */
    @XmlElement(name = "ReturnTiming")
    public void setTiming(Timing timing) {
        this.timing = timing;
    }

    /**
     * Gets the role value for this Constraints.
     * 
     * @return role
     */
    public Role getRole() {
        return role;
    }

    /**
     * Sets the role value for this Constraints.
     * 
     * @param role
     */
    @XmlElement(name = "ReturnRole")
    public void setRole(Role role) {
        this.role = role;
    }

    /**
     * Gets the bypassField value for this Constraints.
     * 
     * @return bypassField
     */
    public BypassField getBypassField() {
        return bypassField;
    }

    /**
     * Sets the bypassField value for this Constraints.
     * 
     * @param bypassField
     */
    @XmlElement(name = "ReturnBypassField")
    public void setBypassField(BypassField bypassField) {
        this.bypassField = bypassField;
    }

    /**
     * Gets the other value for this Constraints.
     * 
     * @return other
     */
    public Other getOther() {
        return other;
    }

    /**
     * Sets the other value for this Constraints.
     * 
     * @param other
     */
    @XmlElement(name = "ReturnOther")
    public void setOther(Other other) {
        this.other = other;
    }

    /**
	 * @return the historyDateList
	 */
	public String[] getHistoryDateList() {
		return historyDateList;
	}

	/**
	 * @param historyDateList the historyDateList to set
	 */
	@XmlElementWrapper(name = "HistoryDateList")
    @XmlElement(name = "historyDate")
	public void setHistoryDateList(String[] historyDateList) {
		this.historyDateList = historyDateList;
	}

	/**
	 * @return the historyDate
	 */
	public String getHistoryDate() {
		return historyDate;
	}

	/**
	 * @param historyDate the historyDate to set
	 */
	public void setHistoryDate(String historyDate) {
		this.historyDate = historyDate;
	}

	@XmlTransient
	private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Constraints)) return false;
        Constraints other = (Constraints) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.eligibilityRule==null && other.getEligibilityRule()==null) || 
             (this.eligibilityRule!=null &&
              java.util.Arrays.equals(this.eligibilityRule, other.getEligibilityRule()))) &&
            ((this.agentHierarchy==null && other.getAgentHierarchy()==null) || 
             (this.agentHierarchy!=null &&
              this.agentHierarchy.equals(other.getAgentHierarchy()))) &&
            ((this.lobHierarchy==null && other.getLobHierarchy()==null) || 
             (this.lobHierarchy!=null &&
              this.lobHierarchy.equals(other.getLobHierarchy()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus()))) &&
            ((this.timing==null && other.getTiming()==null) || 
             (this.timing!=null &&
              this.timing.equals(other.getTiming()))) &&
            ((this.role==null && other.getRole()==null) || 
             (this.role!=null &&
              this.role.equals(other.getRole()))) &&
            ((this.bypassField==null && other.getBypassField()==null) || 
             (this.bypassField!=null &&
              this.bypassField.equals(other.getBypassField()))) &&
            ((this.other==null && other.getOther()==null) || 
             (this.other!=null &&
              this.other.equals(other.getOther()))) &&
             ((this.historyDateList==null && other.getHistoryDateList()==null) || 
              (this.historyDateList!=null &&
                java.util.Arrays.equals(this.historyDateList, other.getHistoryDateList()))) &&
             ((this.historyDate==null && other.getHistoryDate()==null) || 
              (this.historyDate!=null &&
               this.historyDate.equals(other.getHistoryDate())));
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
        if (getEligibilityRule() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getEligibilityRule());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getEligibilityRule(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAgentHierarchy() != null) {
            _hashCode += getAgentHierarchy().hashCode();
        }
        if (getLobHierarchy() != null) {
            _hashCode += getLobHierarchy().hashCode();
        }
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        if (getTiming() != null) {
            _hashCode += getTiming().hashCode();
        }
        if (getRole() != null) {
            _hashCode += getRole().hashCode();
        }
        if (getBypassField() != null) {
            _hashCode += getBypassField().hashCode();
        }
        if (getOther() != null) {
            _hashCode += getOther().hashCode();
        }
        __hashCodeCalc = false;
         return _hashCode;
    }

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(Constraints.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>ReturnConstraints"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("eligibilityRule");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnEligibilityRule"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnEligibilityRule>EligibilityRule"));
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "EligibilityRule"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentHierarchy");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnAgentHierarchy"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnAgentHierarchy"));
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("lobHierarchy");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnLOBHierarchy"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnLOBHierarchy"));
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("status");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnStatus"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnStatus"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("timing");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnTiming"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnTiming"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("role");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnRole"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnRole"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("bypassField");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnBypassField"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnBypassField"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("other");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "ReturnOther"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnOther"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("historyDateList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "HistoryDateList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnConstraints>HistoryDateList"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("historyDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "historyDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnConstraints>historyDate"));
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
}
