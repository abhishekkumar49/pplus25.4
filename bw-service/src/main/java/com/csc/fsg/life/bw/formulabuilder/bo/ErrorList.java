/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import java.io.Serializable;
import java.util.Arrays;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class ErrorList implements Serializable {
	private String[] error;

	/**
	 * @return the error
	 */
	public String[] getError() {
		return error;
	}

	/**
	 * @param error
	 *            the error to set
	 */
	public void setError(String[] error) {
		this.error = error;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + Arrays.hashCode(error);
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
		if (!(obj instanceof ErrorList))
			return false;
		ErrorList other = (ErrorList) obj;
		if (!Arrays.equals(error, other.error))
			return false;
		return true;
	}

	// Type metadata
	// private static org.apache.axis.description.TypeDesc typeDesc =
	// new org.apache.axis.description.TypeDesc(ErrorList.class, true);
	//
	// static {
	// typeDesc.setXmlType(new
	// javax.xml.namespace.QName("http://www.csc.com/graphtalk/",
	// ">>>>TXLife>TXLifeResponse>FormulaReturn>ErrorList"));
	// org.apache.axis.description.ElementDesc elemField = new
	// org.apache.axis.description.ElementDesc();
	// elemField.setFieldName("error");
	// elemField.setXmlName(new javax.xml.namespace.QName("", "error"));
	// elemField.setXmlType(new
	// javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
	// elemField.setMinOccurs(0);
	// elemField.setMaxOccursUnbounded(true);
	// elemField.setNillable(false);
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

}
