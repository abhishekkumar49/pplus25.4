package com.csc.fsg.life.bw.plan.bo;

import java.util.Arrays;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

/*Modifications: T0180*/

@XmlRootElement(name = "ReturnAgentHierarchy")
public class AgentHierarchy  implements java.io.Serializable {
	
    private AgentHierarchyCompHier[] agentHierCompLst;
    private String agentHierComp;
    private String agentHierCompOid;
    private String agentHierSelectedOid;
    private String agentHierSelected;
    private AgentHierarchyAvailableItem[] agentHierAvailable;
    private String agentDetailLevel;
    private String agentPayeeLevel;
    private AgentHierarchyFlaggedSelectedItem[] agentHierFlagged;
    private AgentHierarchyDetailLevel[] detailLevels;
    private AgentHierarchyPayeeLevel[] payeeLevels;

    /**
     * Gets the agentHierCompLst value for this AgentHierarchy.
     * 
     * @return agentHierCompLst
     */
    public AgentHierarchyCompHier[] getAgentHierCompLst() {
        return agentHierCompLst;
    }

    /**
     * Sets the agentHierCompLst value for this AgentHierarchy.
     * 
     * @param agentHierCompLst
     */
    @XmlElementWrapper(name = "AgentHierCompLst")
    @XmlElement(name = "CompHier")
    public void setAgentHierCompLst(AgentHierarchyCompHier[] agentHierCompLst) {
        this.agentHierCompLst = agentHierCompLst;
    }

    /**
     * Gets the agentHierComp value for this AgentHierarchy.
     * 
     * @return agentHierComp
     */
    public String getAgentHierComp() {
        return agentHierComp;
    }

    /**
     * Sets the agentHierComp value for this AgentHierarchy.
     * 
     * @param agentHierComp
     */
    public void setAgentHierComp(String agentHierComp) {
        this.agentHierComp = agentHierComp;
    }

    /**
     * Gets the agentHierCompOid value for this AgentHierarchy.
     * 
     * @return agentHierCompOid
     */
    public String getAgentHierCompOid() {
        return agentHierCompOid;
    }

    /**
     * Sets the agentHierCompOid value for this AgentHierarchy.
     * 
     * @param agentHierCompOid
     */
    public void setAgentHierCompOid(String agentHierCompOid) {
        this.agentHierCompOid = agentHierCompOid;
    }

    /**
     * Gets the agentHierSelectedOid value for this AgentHierarchy.
     * 
     * @return agentHierSelectedOid
     */
    public String getAgentHierSelectedOid() {
        return agentHierSelectedOid;
    }

    /**
     * Sets the agentHierSelectedOid value for this AgentHierarchy.
     * 
     * @param agentHierSelectedOid
     */
    public void setAgentHierSelectedOid(String agentHierSelectedOid) {
        this.agentHierSelectedOid = agentHierSelectedOid;
    }

    /**
     * Gets the agentHierSelected value for this AgentHierarchy.
     * 
     * @return agentHierSelected
     */
    public String getAgentHierSelected() {
        return agentHierSelected;
    }


    /**
     * Sets the agentHierSelected value for this AgentHierarchy.
     * 
     * @param agentHierSelected
     */
    public void setAgentHierSelected(String agentHierSelected) {
        this.agentHierSelected = agentHierSelected;
    }


    /**
     * Gets the agentHierAvailable value for this AgentHierarchy.
     * 
     * @return agentHierAvailable
     */
    public AgentHierarchyAvailableItem[] getAgentHierAvailable() {
        return agentHierAvailable;
    }


    /**
     * Sets the agentHierAvailable value for this AgentHierarchy.
     * 
     * @param agentHierAvailable
     */
    @XmlElementWrapper(name = "AgentHierAvailable")
    @XmlElement(name = "AvailableItem")
    public void setAgentHierAvailable(AgentHierarchyAvailableItem[] agentHierAvailable) {
        this.agentHierAvailable = agentHierAvailable;
    }


    /**
     * Gets the agentDetailLevel value for this AgentHierarchy.
     * 
     * @return agentDetailLevel
     */
    public String getAgentDetailLevel() {
        return agentDetailLevel;
    }


    /**
     * Sets the agentDetailLevel value for this AgentHierarchy.
     * 
     * @param agentDetailLevel
     */
    public void setAgentDetailLevel(String agentDetailLevel) {
        this.agentDetailLevel = agentDetailLevel;
    }


    /**
     * Gets the agentPayeeLevel value for this AgentHierarchy.
     * 
     * @return agentPayeeLevel
     */
    public String getAgentPayeeLevel() {
        return agentPayeeLevel;
    }


    /**
     * Sets the agentPayeeLevel value for this AgentHierarchy.
     * 
     * @param agentPayeeLevel
     */
    public void setAgentPayeeLevel(String agentPayeeLevel) {
        this.agentPayeeLevel = agentPayeeLevel;
    }


    /**
     * Gets the agentHierFlagged value for this AgentHierarchy.
     * 
     * @return agentHierFlagged
     */
    public AgentHierarchyFlaggedSelectedItem[] getAgentHierFlagged() {
        return agentHierFlagged;
    }


    /**
     * Sets the agentHierFlagged value for this AgentHierarchy.
     * 
     * @param agentHierFlagged
     */
    @XmlElementWrapper(name = "AgentHierFlagged")
    @XmlElement(name = "SelectedItem")
    public void setAgentHierFlagged(AgentHierarchyFlaggedSelectedItem[] agentHierFlagged) {
        this.agentHierFlagged = agentHierFlagged;
    }
    
    /**
     * Gets the detailLevels value for this AgentHierarchy.
     * 
     * @return detailLevels
     */
    public AgentHierarchyDetailLevel[] getDetailLevels() {
        return detailLevels;
    }


    /**
     * Sets the detailLevels value for this AgentHierarchy.
     * 
     * @param detailLevels
     */
    @XmlElementWrapper(name = "DetailLevels")
    @XmlElement(name = "DetailLevel")
    public void setDetailLevels(AgentHierarchyDetailLevel[] detailLevels) {
        this.detailLevels = detailLevels;
    }


    /**
     * Gets the payeeLevels value for this AgentHierarchy.
     * 
     * @return payeeLevels
     */
    public AgentHierarchyPayeeLevel[] getPayeeLevels() {
        return payeeLevels;
    }
    
    /**
     * Sets the payeeLevels value for this AgentHierarchy.
     * 
     * @param payeeLevels
     */
    @XmlElementWrapper(name = "PayeeLevels")
    @XmlElement(name = "PayeeLevel")
    public void setPayeeLevels(AgentHierarchyPayeeLevel[] payeeLevels) {
        this.payeeLevels = payeeLevels;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime
				* result
				+ ((agentDetailLevel == null) ? 0 : agentDetailLevel.hashCode());
		result = prime * result + Arrays.hashCode(agentHierAvailable);
		result = prime * result
				+ ((agentHierComp == null) ? 0 : agentHierComp.hashCode());
		result = prime * result + Arrays.hashCode(agentHierCompLst);
		result = prime
				* result
				+ ((agentHierCompOid == null) ? 0 : agentHierCompOid.hashCode());
		result = prime * result + Arrays.hashCode(agentHierFlagged);
		result = prime
				* result
				+ ((agentHierSelected == null) ? 0 : agentHierSelected
						.hashCode());
		result = prime
				* result
				+ ((agentHierSelectedOid == null) ? 0 : agentHierSelectedOid
						.hashCode());
		result = prime * result
				+ ((agentPayeeLevel == null) ? 0 : agentPayeeLevel.hashCode());
		result = prime * result + Arrays.hashCode(detailLevels);
		result = prime * result + Arrays.hashCode(payeeLevels);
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
		if (!(obj instanceof AgentHierarchy))
			return false;
		AgentHierarchy other = (AgentHierarchy) obj;
		if (agentDetailLevel == null) {
			if (other.agentDetailLevel != null)
				return false;
		} else if (!agentDetailLevel.equals(other.agentDetailLevel))
			return false;
		if (!Arrays.equals(agentHierAvailable, other.agentHierAvailable))
			return false;
		if (agentHierComp == null) {
			if (other.agentHierComp != null)
				return false;
		} else if (!agentHierComp.equals(other.agentHierComp))
			return false;
		if (!Arrays.equals(agentHierCompLst, other.agentHierCompLst))
			return false;
		if (agentHierCompOid == null) {
			if (other.agentHierCompOid != null)
				return false;
		} else if (!agentHierCompOid.equals(other.agentHierCompOid))
			return false;
		if (!Arrays.equals(agentHierFlagged, other.agentHierFlagged))
			return false;
		if (agentHierSelected == null) {
			if (other.agentHierSelected != null)
				return false;
		} else if (!agentHierSelected.equals(other.agentHierSelected))
			return false;
		if (agentHierSelectedOid == null) {
			if (other.agentHierSelectedOid != null)
				return false;
		} else if (!agentHierSelectedOid.equals(other.agentHierSelectedOid))
			return false;
		if (agentPayeeLevel == null) {
			if (other.agentPayeeLevel != null)
				return false;
		} else if (!agentPayeeLevel.equals(other.agentPayeeLevel))
			return false;
		if (!Arrays.equals(detailLevels, other.detailLevels))
			return false;
		if (!Arrays.equals(payeeLevels, other.payeeLevels))
			return false;
		return true;
	}

   

    

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(AgentHierarchy.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnAgentHierarchy"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentHierCompLst");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "AgentHierCompLst"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnAgentHierarchy>AgentHierCompLst>CompHier"));
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "CompHier"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentHierComp");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "agentHierComp"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentHierCompOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "agentHierCompOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentHierSelectedOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "agentHierSelectedOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentHierSelected");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "agentHierSelected"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentHierAvailable");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "AgentHierAvailable"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnAgentHierarchy>AgentHierAvailable>AvailableItem"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "AvailableItem"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentDetailLevel");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "agentDetailLevel"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentPayeeLevel");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "agentPayeeLevel"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("agentHierFlagged");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "AgentHierFlagged"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnAgentHierarchy>AgentHierFlagged>SelectedItem"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "SelectedItem"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("detailLevels");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "DetailLevels"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnAgentHierarchy>DetailLevels>DetailLevel"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "DetailLevel"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("payeeLevels");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "PayeeLevels"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnAgentHierarchy>PayeeLevels>PayeeLevel"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "PayeeLevel"));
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
