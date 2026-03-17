/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "variable")
public class FormulaVariable  implements java.io.Serializable, Cloneable {
    private FormulaVariableData[] variable_data;
   
    /**
     * Gets the variable_data value for this FormulaVariable.
     * 
     * @return variable_data
     */
    public FormulaVariableData[] getVariable_data() {
        return variable_data;
    }

    /**
     * Sets the variable_data value for this FormulaVariable.
     * 
     * @param variable_data
     */
    public void setVariable_data(FormulaVariableData[] variable_data) {
        this.variable_data = variable_data;
    }

    public FormulaVariableData getVariable_data(int i) {
        return this.variable_data[i];
    }

    public void setVariable_data(int i, FormulaVariableData _value) {
        this.variable_data[i] = _value;
    }

   	private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof FormulaVariable)) return false;
        FormulaVariable other = (FormulaVariable) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.variable_data==null && other.getVariable_data()==null) || 
             (this.variable_data!=null &&
              java.util.Arrays.equals(this.variable_data, other.getVariable_data())));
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
        if (getVariable_data() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getVariable_data());
                 i++) {
                Object obj = java.lang.reflect.Array.get(getVariable_data(), i);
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
//        new org.apache.axis.description.TypeDesc(FormulaVariable.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">formula>variable"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("variable_data");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "variable_data"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>formula>variable>variable_data"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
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
    
    /**
	 * To create the clone of the current object.
	 * 
	 * @return Cloned object.
	 * 
	 * @throws CloneNotSupportedException
	 *             If there is an exception during cloning.
	 */
	public Object clone() throws CloneNotSupportedException {
		FormulaVariable formulaVar = (FormulaVariable)super.clone();
		if (variable_data != null) {
			formulaVar.setVariable_data(variable_data.clone());
			for (int i = 0; i < variable_data.length; i++) {
				formulaVar.setVariable_data(i, (FormulaVariableData)(variable_data[i].clone()));
			}
		}
		return formulaVar;
	}
}
