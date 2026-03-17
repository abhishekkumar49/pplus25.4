/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnOther")
public class Other  implements java.io.Serializable {
	private List<OtherConstraint> otherConstraint;
    private List<OtherAvailableField> availableFields;
    private List<OtherOperator> operators;
   
    /**
	 * @return the otherConstraint
	 */
	public List<OtherConstraint> getOtherConstraint() {		
		return otherConstraint;
	}

	/**
	 * @param otherConstraint the otherConstraint to set
	 */
	@XmlElementWrapper(name = "OtherConstraints")
	@XmlElement(name = "OtherConstraint")
	public void setOtherConstraint(List<OtherConstraint> otherConstraint) {
		this.otherConstraint = otherConstraint;
	}	
    
    /**
     * Gets the otherConstraints value for this Other.
     * 
     * @return otherConstraints
     */
    public OtherConstraint getOtherConstraint(int i){
		return this.otherConstraint.get(i);
	}
	
    /**
     * Sets the otherConstraints value for this Other.
     * 
     * @param otherConstraints
     */
	public void setOtherConstraint(int i, OtherConstraint _value){
		this.otherConstraint.set(i, _value);
	}
	
	/**
     * Sets the otherConstraints value for this Other.
     * 
     * @param otherConstraints
     */
	public void setOtherConstraints(int i, OtherConstraint _value) {
		this.otherConstraint.set(i, _value);
	}
	
    /**
     * Gets the availableFields value for this Other.
     * 
     * @return availableFields
     */
    public List<OtherAvailableField> getAvailableFields() {
        return availableFields;
    }

    /**
     * Sets the availableFields value for this Other.
     * 
     * @param availableFields
     */
    @XmlElementWrapper(name = "AvailableFields")
	@XmlElement(name = "AvailableField")
    public void setAvailableFields(List<OtherAvailableField> availableFields) {
        this.availableFields = availableFields;
    }

    /**
     * Gets the availableFields value for this Other.
     * 
     * @return availableFields
     */
    public OtherAvailableField getAvailableFields(int i){
		return this.availableFields.get(i);
	}
	
    /**
     * Sets the availableFields value for this Other.
     * 
     * @param availableFields
     */
	public void setAvailableFields(int i, OtherAvailableField _value){
		this.availableFields.set(i, _value);
	}
	
    /**
     * Gets the operators value for this Other.
     * 
     * @return operators
     */
    public List<OtherOperator> getOperators() {
        return operators;
    }

    /**
     * Sets the operators value for this Other.
     * 
     * @param operators
     */
    @XmlElementWrapper(name = "Operators")
	@XmlElement(name = "Operator")
    public void setOperators(List<OtherOperator> operators) {
        this.operators = operators;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((availableFields == null) ? 0 : availableFields.hashCode());
		result = prime * result
				+ ((operators == null) ? 0 : operators.hashCode());
		result = prime * result
				+ ((otherConstraint == null) ? 0 : otherConstraint.hashCode());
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
		if (!(obj instanceof Other))
			return false;
		Other other = (Other) obj;
		if (availableFields == null) {
			if (other.availableFields != null)
				return false;
		} else if (!availableFields.equals(other.availableFields))
			return false;
		if (operators == null) {
			if (other.operators != null)
				return false;
		} else if (!operators.equals(other.operators))
			return false;
		if (otherConstraint == null) {
			if (other.otherConstraint != null)
				return false;
		} else if (!otherConstraint.equals(other.otherConstraint))
			return false;
		return true;
	} 
    

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(Other.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnOther"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("otherConstraintsArray");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "OtherConstraints"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnOther>OtherConstraints>OtherConstraint"));
//        elemField.setNillable(true);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "OtherConstraint"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("availableFields");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "AvailableFields"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnOther>AvailableFields>AvailableField"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "AvailableField"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("operators");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Operators"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnOther>Operators>Operator"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Operator"));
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
