/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import java.util.Arrays;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "AggregationConstraints")
public class AggregationConstraints  implements java.io.Serializable, Cloneable {
    private String[] types;
    private String[] roles;
    private String[] statuses;

    public AggregationConstraints() {
    } 
    
    public AggregationConstraints(
           String[] types,
           String[] roles,
           String[] statuses) {
           this.types = types;
           this.roles = roles;
           this.statuses = statuses;
    }

    /**
     * Gets the types value for this AggregationConstraints.
     * 
     * @return types
     */
    public String[] getTypes() {
        return types;
    }

    /**
     * Sets the types value for this AggregationConstraints.
     * 
     * @param types
     */
    @XmlElementWrapper(name = "Types")
    @XmlElement(name = "type")
    public void setTypes(String[] types) {
        this.types = types;
    }

    /**
     * Gets the roles value for this AggregationConstraints.
     * 
     * @return roles
     */
    public String[] getRoles() {
        return roles;
    }

    /**
     * Sets the roles value for this AggregationConstraints.
     * 
     * @param roles
     */
    @XmlElementWrapper(name = "Roles")
    @XmlElement(name = "role")
    public void setRoles(String[] roles) {
        this.roles = roles;
    }

    /**
     * Gets the statuses value for this AggregationConstraints.
     * 
     * @return statuses
     */
    public String[] getStatuses() {
        return statuses;
    }

    /**
     * Sets the statuses value for this AggregationConstraints.
     * 
     * @param statuses
     */
    @XmlElementWrapper(name = "Statuses")
    @XmlElement(name = "status")
    public void setStatuses(String[] statuses) {
        this.statuses = statuses;
    }
    
    /* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
    @Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + Arrays.hashCode(roles);
		result = prime * result + Arrays.hashCode(statuses);
		result = prime * result + Arrays.hashCode(types);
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
		if (!(obj instanceof AggregationConstraints))
			return false;
		AggregationConstraints other = (AggregationConstraints) obj;
		if (!Arrays.equals(roles, other.roles))
			return false;
		if (!Arrays.equals(statuses, other.statuses))
			return false;
		if (!Arrays.equals(types, other.types))
			return false;
		return true;
	}

	/**
	 * To create the clone of the current object.
	 * 
	 * @return Cloned object.
	 * 
	 * @throws CloneNotSupportedException
	 *             If there is an exception during cloning.
	 */
	public Object clone() throws CloneNotSupportedException {
		AggregationConstraints aggregationConstraints = (AggregationConstraints)super.clone();
		return aggregationConstraints;
	}


    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(AggregationConstraints.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>formula>variable>variable_data>CodeList>Parameters>AggregationConstraints"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("types");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Types"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "type"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("roles");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Roles"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "role"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("statuses");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Statuses"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "status"));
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
