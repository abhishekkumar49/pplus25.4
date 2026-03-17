/*Modifications: T0180*/

package com.csc.fsg.life.bw.export.bo;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "TXLifeResponse")
public class ExportResponse implements java.io.Serializable {
	private String transRefGUID;
	private String transType;
	private String transSubType;
	
	private ExportResponseResult result;
	private ExportResponseReturn _return;
	private FileContent fileContent;
	private String error_message;

	/**
	 * Gets the transRefGUID value for this ExportResponse.
	 * 
	 * @return transRefGUID
	 */
	public String getTransRefGUID() {
		return transRefGUID;
	}

	/**
	 * Sets the transRefGUID value for this ExportResponse.
	 * 
	 * @param transRefGUID
	 */
	@XmlElement
	public void setTransRefGUID(String transRefGUID) {
		this.transRefGUID = transRefGUID;
	}

	/**
	 * Gets the transType value for this ExportResponse.
	 * 
	 * @return transType
	 */
	public String getTransType() {
		return transType;
	}

	/**
	 * Sets the transType value for this ExportResponse.
	 * 
	 * @param transType
	 */
	@XmlElement
	public void setTransType(String transType) {
		this.transType = transType;
	}

	/**
	 * Gets the transSubType value for this ExportResponse.
	 * 
	 * @return transSubType
	 */
	public String getTransSubType() {
		return transSubType;
	}

	/**
	 * Sets the transSubType value for this ExportResponse.
	 * 
	 * @param transSubType
	 */
	@XmlElement
	public void setTransSubType(String transSubType) {
		this.transSubType = transSubType;
	}

	/**
	 * Gets the _return value for this ExportResponse.
	 * 
	 * @return _return
	 */
	public ExportResponseReturn get_return() {
		return _return;
	}

	/**
	 * Sets the _return value for this ExportResponse.
	 * 
	 * @param _return
	 */
	@XmlElement(name = "Return")
	public void set_return(ExportResponseReturn _return) {
		this._return = _return;
	}

	/**
	 * @return the fileContent
	 */
	public FileContent getFileContent() {
		return fileContent;
	}

	/**
	 * @param fileContent
	 *            the fileContent to set
	 */
	@XmlElement(name = "FileContent")
	public void setFileContent(FileContent fileContent) {
		this.fileContent = fileContent;
	}
	
	/**
	 * @return the result
	 */
	public ExportResponseResult getResult() {
		return result;
	}

	/**
	 * @param result the result to set
	 */
	@XmlElement(name = "Result")
	public void setResult(ExportResponseResult result) {
		this.result = result;
	}
	
	/**
	 * @return the error_message
	 */
	public String getError_message() {
		return error_message;
	}
	
	/**
	 * @param error_message the error_message to set
	 */
	public void setError_message(String error_message) {
		this.error_message = error_message;
	}

	private Object __equalsCalc = null;

	public synchronized boolean equals(Object obj) {
		if (!(obj instanceof ExportResponse))
			return false;
		ExportResponse other = (ExportResponse) obj;
		if (obj == null)
			return false;
		if (this == obj)
			return true;
		if (__equalsCalc != null) {
			return (__equalsCalc == obj);
		}
		__equalsCalc = obj;
		boolean _equals;
		_equals = true
				&& ((this.transRefGUID == null && other.getTransRefGUID() == null) || (this.transRefGUID != null && this.transRefGUID
						.equals(other.getTransRefGUID())))
				&& ((this.transType == null && other.getTransType() == null) || (this.transType != null && this.transType
						.equals(other.getTransType())))
				&& ((this.transSubType == null && other.getTransSubType() == null) || (this.transSubType != null && this.transSubType
						.equals(other.getTransSubType())))
				&& ((this._return == null && other.get_return() == null) || (this._return != null && this._return
						.equals(other.get_return())))
				&& ((this.fileContent == null && other.getFileContent() == null) || (this.fileContent != null && this.fileContent
						.equals(other.getFileContent())));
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
		if (getTransRefGUID() != null) {
			_hashCode += getTransRefGUID().hashCode();
		}
		if (getTransType() != null) {
			_hashCode += getTransType().hashCode();
		}
		if (getTransSubType() != null) {
			_hashCode += getTransSubType().hashCode();
		}
		if (get_return() != null) {
			_hashCode += get_return().hashCode();
		}
		if (getFileContent() != null) {
			_hashCode += getFileContent().hashCode();
		}
		__hashCodeCalc = false;
		return _hashCode;
	}

	// Type metadata
//	private static org.apache.axis.description.TypeDesc typeDesc = new org.apache.axis.description.TypeDesc(
//			ExportResponse.class, true);
//
//	static {
//		typeDesc.setXmlType(new javax.xml.namespace.QName(
//				"http://www.csc.com/graphtalk/", ">>TXLife>TXLifeResponse"));
//		org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("transRefGUID");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "transRefGUID"));
//		elemField.setXmlType(new javax.xml.namespace.QName(
//				"http://www.w3.org/2001/XMLSchema", "string"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("transType");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "transType"));
//		elemField.setXmlType(new javax.xml.namespace.QName(
//				"http://www.w3.org/2001/XMLSchema", "string"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("error_message");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "error_message"));
//		elemField.setXmlType(new javax.xml.namespace.QName(
//				"http://www.w3.org/2001/XMLSchema", "string"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("transSubType");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "transSubType"));
//		elemField.setXmlType(new javax.xml.namespace.QName(
//				"http://www.w3.org/2001/XMLSchema", "string"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("_return");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "Return"));
//		elemField.setXmlType(new javax.xml.namespace.QName(
//				"http://www.csc.com/graphtalk/",
//				">>>TXLife>TXLifeResponse>Return"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//		elemField.setFieldName("fileContent");
//		elemField.setXmlName(new javax.xml.namespace.QName("", "FileContent"));
//		elemField.setXmlType(new javax.xml.namespace.QName(
//				"http://www.csc.com/graphtalk/",
//				">>>TXLife>TXLifeResponse>FileContent"));
//		elemField.setMinOccurs(0);
//		elemField.setNillable(true);
//		typeDesc.addFieldDesc(elemField);
//		elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("result");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Result"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>TXLife>TXLifeResponse>Result"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//	}
//
//	/**
//	 * Return type metadata object
//	 */
//	public static org.apache.axis.description.TypeDesc getTypeDesc() {
//		return typeDesc;
//	}
//
//	/**
//	 * Get Custom Serializer
//	 */
//	public static org.apache.axis.encoding.Serializer getSerializer(
//			String mechType, Class _javaType, javax.xml.namespace.QName _xmlType) {
//		return new org.apache.axis.encoding.ser.BeanSerializer(_javaType,
//				_xmlType, typeDesc);
//	}
//
//	/**
//	 * Get Custom Deserializer
//	 */
//	public static org.apache.axis.encoding.Deserializer getDeserializer(
//			String mechType, Class _javaType, javax.xml.namespace.QName _xmlType) {
//		return new org.apache.axis.encoding.ser.BeanDeserializer(_javaType,
//				_xmlType, typeDesc);
//	}

}
