/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnRole")
public class Role implements java.io.Serializable {

	private List<RoleData> roleData;
	private List<String> roleSelected;

	/**
	 * @return the roleData
	 */
	public List<RoleData> getRoleData() {
		return roleData;
	}

	/**
	 * @param roleData
	 *            the roleData to set
	 */
	@XmlElementWrapper(name = "RoleData")
	@XmlElement(name = "Role")
	public void setRoleData(List<RoleData> roleData) {
		this.roleData = roleData;
	}

	/**
	 * Gets the roleSelected value for this Role.
	 * 
	 * @return roleSelected
	 */
	public List<String> getRoleSelected() {
		return roleSelected;
	}

	/**
	 * Sets the roleSelected value for this Role.
	 * 
	 * @param roleSelected
	 */
	@XmlElementWrapper(name = "RoleSelected")
	@XmlElement(name = "roleSelected")
	public void setRoleSelected(List<String> roleSelected) {
		this.roleSelected = roleSelected;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((roleData == null) ? 0 : roleData.hashCode());
		result = prime * result
				+ ((roleSelected == null) ? 0 : roleSelected.hashCode());
		return result;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (!(obj instanceof Role))
			return false;
		Role other = (Role) obj;
		if (roleData == null) {
			if (other.roleData != null)
				return false;
		} else if (!roleData.equals(other.roleData))
			return false;
		if (roleSelected == null) {
			if (other.roleSelected != null)
				return false;
		} else if (!roleSelected.equals(other.roleSelected))
			return false;
		return true;
	}

	// Type metadata
	// private static org.apache.axis.description.TypeDesc typeDesc =
	// new org.apache.axis.description.TypeDesc(Role.class, true);
	//
	// static {
	// typeDesc.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnRole"));
	// org.apache.axis.description.ElementDesc elemField = new
	// org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("roleData");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "RoleData"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnRole>RoleData>Role"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(true);
	// elemField.setItemQName(new javax.xml.namespace.QName("", "Role"));
	// typeDesc.addFieldDesc(elemField);
	// elemField = new org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("roleSelected");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "RoleSelected"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setNillable(true);
	// elemField.setItemQName(new javax.xml.namespace.QName("",
	// "roleSelected"));
	// typeDesc.addFieldDesc(elemField);
	// }
	//
	// /**
	// * Return type metadata object
	// */
	// public static org.apache.axis.description.TypeDesc getTypeDesc() {
	// return typeDesc;
	// }
	//
	// /**
	// * Get Custom Serializer
	// */
	// public static org.apache.axis.encoding.Serializer getSerializer(
	// String mechType,
	// Class _javaType,
	// javax.xml.namespace.QName _xmlType) {
	// return
	// new org.apache.axis.encoding.ser.BeanSerializer(
	// _javaType, _xmlType, typeDesc);
	// }
	//
	// /**
	// * Get Custom Deserializer
	// */
	// public static org.apache.axis.encoding.Deserializer getDeserializer(
	// String mechType,
	// Class _javaType,
	// javax.xml.namespace.QName _xmlType) {
	// return
	// new org.apache.axis.encoding.ser.BeanDeserializer(
	// _javaType, _xmlType, typeDesc);
	// }
	//
}
