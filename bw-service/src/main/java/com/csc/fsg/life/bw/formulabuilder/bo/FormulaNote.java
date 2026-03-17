/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import java.io.Serializable;
import java.text.SimpleDateFormat;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.common.util.DateHelper;

@XmlRootElement(name = "Note")
public class FormulaNote  implements Serializable, Cloneable {
	
	private String author;
	private String start_date;
	private String text_dt;
	private String slctn_key;
	private String end_date;
    private String[] textList;	
    protected String lines;
    protected String textDate;
    private SimpleDateFormat decoratedFormat = new SimpleDateFormat("MM/dd/yyyy");	
   
	/**
	 * @return the textDate
	 */
	public String getTextDate() {
		if(text_dt != null)
			textDate = decoratedFormat.format(DateHelper.parseDate(text_dt));
		return textDate;
	}

	/**
	 * @param textDate the textDate to set
	 */
	@XmlTransient
	@MetaData (size=10, required=false)
	public void setTextDate(String textDate) {
		this.textDate = textDate;
	}

	/**
	 *  Get the value of lines
	 */
    @MetaData (size=100, required=false)
	public String getLines() {
    	StringBuffer details = new StringBuffer();
		if (textList != null)
			for (String line : textList){
				details.append(line);
			}
		String lines = details.toString();
		if (lines != null && lines.length() > 40)
			return lines.substring(0,40)+"...";
		return lines;
    }

	/**
	 * @param lines the lines to set
	 */
    @XmlTransient
	public void setLines(String lines) {
		this.lines = lines;
	}

	/**
	 * @return the author
	 */
    @MetaData (size=20, required=false)
	public String getAuthor() {
		return author;
	}
	
	/**
	 * @param author the author to set
	 */
	public void setAuthor(String author) {
		this.author = author;
	}
	
	/**
	 * @return the start_date
	 */
	public String getStart_date() {
		return start_date;
	}
	
	/**
	 * @param start_date the start_date to set
	 */
	public void setStart_date(String start_date) {
		this.start_date = start_date;
	}
	
	/**
	 * @return the text_dt
	 */	
	public String getText_dt() {
		return text_dt;
	}
	
	/**
	 * @param text_dt the text_dt to set
	 */
	public void setText_dt(String text_dt) {
		this.text_dt = text_dt;
	}
	
	/**
	 * @return the slctn_key
	 */
	public String getSlctn_key() {
		return slctn_key;
	}
	
	/**
	 * @param slctn_key the slctn_key to set
	 */
	public void setSlctn_key(String slctn_key) {
		this.slctn_key = slctn_key;
	}
	
	/**
	 * @return the end_date
	 */
	public String getEnd_date() {
		return end_date;
	}
	
	/**
	 * @param end_date the end_date to set
	 */
	public void setEnd_date(String end_date) {
		this.end_date = end_date;
	}
	
	/**
	 * @return the textList
	 */
	public String[] getTextList() {
		return textList;
	}

	/**
	 * Sets the textList value for this FormulaNotesNote.
	 * 
	 * @param textList
	 */
	@XmlElementWrapper(name = "TextList")
	@XmlElement(name = "textline")
	public void setTextList(java.lang.String[] textList) {
		this.textList = textList;
	}
	
	  private java.lang.Object __equalsCalc = null;
	    public synchronized boolean equals(java.lang.Object obj) {
	        if (!(obj instanceof FormulaNote)) return false;
	        FormulaNote other = (FormulaNote) obj;
	        if (obj == null) return false;
	        if (this == obj) return true;
	        if (__equalsCalc != null) {
	            return (__equalsCalc == obj);
	        }
	        __equalsCalc = obj;
	        boolean _equals;
	        _equals = true && 
	            ((this.author==null && other.getAuthor()==null) || 
	             (this.author!=null &&
	              this.author.equals(other.getAuthor()))) &&
	            ((this.start_date==null && other.getStart_date()==null) || 
	             (this.start_date!=null &&
	              this.start_date.equals(other.getStart_date()))) &&
	            ((this.text_dt==null && other.getText_dt()==null) || 
	             (this.text_dt!=null &&
	              this.text_dt.equals(other.getText_dt()))) &&
	            ((this.slctn_key==null && other.getSlctn_key()==null) || 
	             (this.slctn_key!=null &&
	              this.slctn_key.equals(other.getSlctn_key()))) &&
	            ((this.end_date==null && other.getEnd_date()==null) || 
	             (this.end_date!=null &&
	              this.end_date.equals(other.getEnd_date()))) &&
	            ((this.textList==null && other.getTextList()==null) || 
	             (this.textList!=null &&
	              java.util.Arrays.equals(this.textList, other.getTextList())));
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
	        if (getAuthor() != null) {
	            _hashCode += getAuthor().hashCode();
	        }
	        if (getStart_date() != null) {
	            _hashCode += getStart_date().hashCode();
	        }
	        if (getText_dt() != null) {
	            _hashCode += getText_dt().hashCode();
	        }
	        if (getSlctn_key() != null) {
	            _hashCode += getSlctn_key().hashCode();
	        }
	        if (getEnd_date() != null) {
	            _hashCode += getEnd_date().hashCode();
	        }
	        if (getTextList() != null) {
	            for (int i=0;
	                 i<java.lang.reflect.Array.getLength(getTextList());
	                 i++) {
	                java.lang.Object obj = java.lang.reflect.Array.get(getTextList(), i);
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
//        new org.apache.axis.description.TypeDesc(FormulaNotes.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>formula>Notes>Note"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("author");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "author"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("start_date");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "start_date"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("text_dt");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "text_dt"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("slctn_key");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "slctn_key"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("end_date");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "end_date"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("textList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "TextList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "textline"));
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
    	FormulaNote newFormulaNotes = (FormulaNote)super.clone();      	
		return newFormulaNotes;
	}
}
