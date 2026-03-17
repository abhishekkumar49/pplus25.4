/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "Crit")
public class CodeListCrit  implements java.io.Serializable, Cloneable {
    private String criteria1;
    private Criteria2 criteria2;  

    /**
     * Gets the criteria1 value for this CodeListCrit.
     * 
     * @return criteria1
     */
    public String getCriteria1() {
        return criteria1;
    }

    /**
     * Sets the criteria1 value for this CodeListCrit.
     * 
     * @param criteria1
     */
    public void setCriteria1(String criteria1) {
        this.criteria1 = criteria1;
    }

    /**
     * Gets the criteria2 value for this CodeListCrit.
     * 
     * @return criteria2
     */
    public Criteria2 getCriteria2() {
        return criteria2;
    }

    /**
     * Sets the criteria2 value for this CodeListCrit.
     * 
     * @param criteria2
     */
    public void setCriteria2(Criteria2 criteria2) {
        this.criteria2 = criteria2;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof CodeListCrit)) return false;
        CodeListCrit other = (CodeListCrit) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.criteria1==null && other.getCriteria1()==null) || 
             (this.criteria1!=null &&
              this.criteria1.equals(other.getCriteria1()))) &&
            ((this.criteria2==null && other.getCriteria2()==null) || 
             (this.criteria2!=null &&
              this.criteria2.equals(other.getCriteria2())));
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
        if (getCriteria1() != null) {
            _hashCode += getCriteria1().hashCode();
        }
        if (getCriteria2() != null) {
            _hashCode += getCriteria2().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
//    PRIVATE STATIC ORG.APACHE.AXIS.DESCRIPTION.TYPEDESC TYPEDESC =
//        NEW ORG.APACHE.AXIS.DESCRIPTION.TYPEDESC(CODELISTCRIT.CLASS, TRUE);
//
//    STATIC {
//        TYPEDESC.SETXMLTYPE(NEW JAVAX.XML.NAMESPACE.QNAME("HTTP://WWW.CSC.COM/GRAPHTALK/", ">CODELIST>CRITERIA>CRIT"));
//        ORG.APACHE.AXIS.DESCRIPTION.ELEMENTDESC ELEMFIELD = NEW ORG.APACHE.AXIS.DESCRIPTION.ELEMENTDESC();
//        ELEMFIELD.SETFIELDNAME("CRITERIA1");
//        ELEMFIELD.SETXMLNAME(NEW JAVAX.XML.NAMESPACE.QNAME("", "CRITERIA1"));
//        ELEMFIELD.SETXMLTYPE(NEW JAVAX.XML.NAMESPACE.QNAME("HTTP://WWW.W3.ORG/2001/XMLSCHEMA", "STRING"));
//        ELEMFIELD.SETMINOCCURS(0);
//        ELEMFIELD.SETNILLABLE(FALSE);
//        TYPEDESC.ADDFIELDDESC(ELEMFIELD);
//        ELEMFIELD = NEW ORG.APACHE.AXIS.DESCRIPTION.ELEMENTDESC();
//        ELEMFIELD.SETFIELDNAME("CRITERIA2");
//        ELEMFIELD.SETXMLNAME(NEW JAVAX.XML.NAMESPACE.QNAME("", "CRITERIA2"));
//        ELEMFIELD.SETXMLTYPE(NEW JAVAX.XML.NAMESPACE.QNAME("HTTP://WWW.CSC.COM/GRAPHTALK/", ">CODELIST>CRITERIA>CRIT>CRITERIA2"));
//        ELEMFIELD.SETMINOCCURS(0);
//        ELEMFIELD.SETNILLABLE(FALSE);
//        TYPEDESC.ADDFIELDDESC(ELEMFIELD);
//    }
//
//    /**
//     * RETURN TYPE METADATA OBJECT
//     */
//    PUBLIC STATIC ORG.APACHE.AXIS.DESCRIPTION.TYPEDESC GETTYPEDESC() {
//        RETURN TYPEDESC;
//    }
//
//    /**
//     * GET CUSTOM SERIALIZER
//     */
//    PUBLIC STATIC ORG.APACHE.AXIS.ENCODING.SERIALIZER GETSERIALIZER(
//           STRING MECHTYPE, 
//           CLASS _JAVATYPE,  
//           JAVAX.XML.NAMESPACE.QNAME _XMLTYPE) {
//        RETURN 
//          NEW  ORG.APACHE.AXIS.ENCODING.SER.BEANSERIALIZER(
//            _JAVATYPE, _XMLTYPE, TYPEDESC);
//    }
//
//    /**
//     * GET CUSTOM DESERIALIZER
//     */
//    PUBLIC STATIC ORG.APACHE.AXIS.ENCODING.DESERIALIZER GETDESERIALIZER(
//           STRING MECHTYPE, 
//           CLASS _JAVATYPE,  
//           JAVAX.XML.NAMESPACE.QNAME _XMLTYPE) {
//        RETURN 
//          NEW  ORG.APACHE.AXIS.ENCODING.SER.BEANDESERIALIZER(
//            _JAVATYPE, _XMLTYPE, TYPEDESC);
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
		CodeListCrit codeListCrit = (CodeListCrit)super.clone();		
		if(criteria2 != null)
			codeListCrit.setCriteria2((Criteria2)criteria2.clone());
		
		return codeListCrit;
	}
}
