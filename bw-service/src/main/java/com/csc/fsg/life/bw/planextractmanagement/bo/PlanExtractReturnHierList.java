/*Modifications: T0180*/
package com.csc.fsg.life.bw.planextractmanagement.bo;

import java.text.ParseException;
import java.text.SimpleDateFormat;

import jakarta.xml.bind.annotation.XmlRootElement;

import com.csc.fsg.life.common.util.DateHelper;

@XmlRootElement(name = "ReturnHier")
public class PlanExtractReturnHierList  implements java.io.Serializable {

	private String returnHierObj;
    private String returnHierName;
    private String returnHierEffDate;
    private String returnAvailOid;
    private String returnAvailName;
    private String returnHierParent;
    private String returnHierId;
    private String returnHierOid;
    private String returnGeneration;
    private SimpleDateFormat decoratedFormat = new SimpleDateFormat("MM/dd/yyyy");
    private String returnHierEndDate;
    private String planHierIndicator;

    public PlanExtractReturnHierList() {
    	this.returnGeneration = "";
    }

    /**
     * Gets the returnHierObj value for this PlanExtractReturnHierList.
     * 
     * @return returnHierObj
     */
    public String getReturnHierObj() {
        return returnHierObj;
    }

    /**
     * Sets the returnHierObj value for this PlanExtractReturnHierList.
     * 
     * @param returnHierObj
     */
    public void setReturnHierObj(String returnHierObj) {
        this.returnHierObj = returnHierObj;
    }

    /**
     * Gets the returnHierName value for this PlanExtractReturnHierList.
     * 
     * @return returnHierName
     */
    public String getReturnHierName() {
        return returnHierName;
    }

    /**
     * Sets the returnHierName value for this PlanExtractReturnHierList.
     * 
     * @param returnHierName
     */
    public void setReturnHierName(String returnHierName) {
        this.returnHierName = returnHierName;
    }

    /**
     * Gets the returnHierEffDate value for this PlanExtractReturnHierList.
     * 
     * @return returnHierEffDate
     */
    public String getReturnHierEffDate() {
    	if(returnHierEffDate != null)
    		returnHierEffDate = decoratedFormat.format(DateHelper.parseDate(returnHierEffDate));
        return returnHierEffDate;
    }

    /**
     * Sets the returnHierEffDate value for this PlanExtractReturnHierList.
     * 
     * @param returnHierEffDate
     */
    public void setReturnHierEffDate(String returnHierEffDate) {
        this.returnHierEffDate = returnHierEffDate;
    }
    
    /**
     * Gets the returnAvailOid value for this PlanExtractReturnHierList.
     * 
     * @return returnAvailOid
     */
	public String getReturnAvailOid() {
		return returnAvailOid;
	}

	/**
     * Sets the returnAvailOid value for this PlanExtractReturnHierList.
     * 
     * @param returnAvailOid
     */
	public void setReturnAvailOid(String returnAvailOid) {
		this.returnAvailOid = returnAvailOid;
	}

	/**
     * Gets the returnAvailName value for this PlanExtractReturnHierList.
     * 
     * @return returnAvailName
     */
	public String getReturnAvailName() {
		return returnAvailName;
	}

	/**
     * Sets the returnAvailName value for this PlanExtractReturnHierList.
     * 
     * @param returnAvailName
     */
	public void setReturnAvailName(String returnAvailName) {
		this.returnAvailName = returnAvailName;
	}

	/**
     * Gets the returnHierParent value for this PlanExtractReturnHierList.
     * 
     * @return returnHierParent
     */
	public String getReturnHierParent() {
		return returnHierParent;
	}

	/**
     * Sets the returnHierParent value for this PlanExtractReturnHierList.
     * 
     * @param returnHierParent
     */
	public void setReturnHierParent(String returnHierParent) {
		this.returnHierParent = returnHierParent;
	}

	/**
     * Gets the returnHierId value for this PlanExtractReturnHierList.
     * 
     * @return returnHierId
     */
	public String getReturnHierId() {
		return returnHierId;
	}

	/**
     * Sets the returnHierId value for this PlanExtractReturnHierList.
     * 
     * @param returnHierId
     */
	public void setReturnHierId(String returnHierId) {
		this.returnHierId = returnHierId;
	}

	/**
     * Gets the returnHierOid value for this PlanExtractReturnHierList.
     * 
     * @return returnHierOid
     */
	public String getReturnHierOid() {
		return returnHierOid;
	}

	/**
     * Sets the returnHierOid value for this PlanExtractReturnHierList.
     * 
     * @param returnHierOid
     */
	public void setReturnHierOid(String returnHierOid) {
		this.returnHierOid = returnHierOid;
	}

	/**
     * Gets the returnGeneration value for this PlanExtractReturnHierList.
     * 
     * @return returnGeneration
     */
	public String getReturnGeneration() {
		return returnGeneration;
	}

	/**
     * Sets the returnGeneration value for this PlanExtractReturnHierList.
     * 
     * @param returnGeneration
     */
	public void setReturnGeneration(String returnGeneration) {
		this.returnGeneration = returnGeneration;
	}
	
	/**
     * Gets the returnHierEndDate value for this PlanExtractReturnHierList.
     * 
     * @return returnHierEndDate
     */
	public String getReturnHierEndDate() {
		if (returnHierEndDate != null) {
			try {
				returnHierEndDate = decoratedFormat.format(DateHelper.parseDate0s9s(returnHierEndDate, "yyyyMMdd"));
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		
		return returnHierEndDate;
	}

	/**
     * Sets the returnHierEndDate value for this PlanExtractReturnHierList.
     * 
     * @param returnHierEndDate
     */
	public void setReturnHierEndDate(String returnHierEndDate) {
		this.returnHierEndDate = returnHierEndDate;
	}

	/**
     * Gets the planHierIndicator value for this PlanExtractReturnHierList.
     * 
     * @return planHierIndicator
     */
	public String getPlanHierIndicator() {
		return planHierIndicator;
	}

	/**
     * Sets the planHierIndicator value for this PlanExtractReturnHierList.
     * 
     * @param planHierIndicator
     */
	public void setPlanHierIndicator(String planHierIndicator) {
		this.planHierIndicator = planHierIndicator;
	}

	@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result
					+ ((returnHierName == null) ? 0 : returnHierName.hashCode());
			result = prime * result
					+ ((returnHierOid == null) ? 0 : returnHierOid.hashCode());
			result = prime * result
					+ ((returnGeneration == null) ? 0 : returnGeneration.hashCode());
			return result;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			PlanExtractReturnHierList other = (PlanExtractReturnHierList) obj;
			
			if (returnHierName == null) {
				if (other.returnHierName != null)
					return false;
			} else if (!returnHierName.equals(other.returnHierName))
				return false;
			if (returnHierOid == null) {
				if (other.returnHierOid != null)
					return false;
			} else if (!returnHierOid.equals(other.returnHierOid))
				return false;
			if (returnGeneration == null) {
				if (other.returnGeneration != null)
					return false;
			} else if (!returnGeneration.equals(other.returnGeneration))
				return false;
			return true;
		}
    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PlanExtractReturnHierList.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>PlanHierReturn>PlanHierList>ReturnHier"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnHierObj");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierObj"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnHierName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnHierEffDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierEffDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnAvailOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnAvailOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnAvailName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnAvailName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnHierParent");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierParent"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnHierId");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierId"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnHierOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnGeneration");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnGeneration"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnHierEndDate");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnHierEndDate"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("planHierIndicator");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "planHierIndicator"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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

	@Override
	public String toString() {
		return this.returnHierName+"@"+this.returnHierOid+"@"+this.returnGeneration;
	}

}
