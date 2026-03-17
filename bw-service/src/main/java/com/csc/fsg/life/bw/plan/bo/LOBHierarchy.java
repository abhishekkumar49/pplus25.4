/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnLOBHierarchy")
public class LOBHierarchy  implements java.io.Serializable {
	
    private String lobHierComp;
    private String lobHierCompOid;
    private String lobHierSelectedOid;
    private String lobHierSelected;
    private String lobDetailLevel;
    private String lOBHierType;
    private List<LOBHierarchyCompHier> lobHierCompLst;
    private List<LOBHierAvailableItem> lobHierAvailable;
    private List<GRPHierAvailableItem> grpHierAvailable;
    private List<LOBHierFlaggedSelectedItem> lobHierFlagged;
    private List<LOBHierarchyDetailLevel> detailLevels;

	/**
     * Gets the lobHierCompLst value for this LOBHierarchy.
     * 
     * @return lobHierCompLst
     */
    public List<LOBHierarchyCompHier> getLobHierCompLst() {
        return lobHierCompLst;
    }

    /**
     * Sets the lobHierCompLst value for this LOBHierarchy.
     * 
     * @param lobHierCompLst
     */
    @XmlElementWrapper(name = "LOBHierCompLst")
    @XmlElement(name = "CompHier")
    public void setLobHierCompLst(List<LOBHierarchyCompHier> lobHierCompLst) {
        this.lobHierCompLst = lobHierCompLst;
    }

    /**
     * Gets the lobHierComp value for this LOBHierarchy.
     * 
     * @return lobHierComp
     */
    public String getLobHierComp() {
        return lobHierComp;
    }

    /**
     * Sets the lobHierComp value for this LOBHierarchy.
     * 
     * @param lobHierComp
     */ 
    @XmlElement(name = "LOBHierComp")
    public void setlobHierComp(String lobHierComp) {
        this.lobHierComp = lobHierComp;
    }

    /**
     * Gets the lobHierCompOid value for this LOBHierarchy.
     * 
     * @return lobHierCompOid
     */
    public String getLobHierCompOid() {
        return lobHierCompOid;
    }

    /**
     * Sets the lobHierCompOid value for this LOBHierarchy.
     * 
     * @param lobHierCompOid
     */
    @XmlElement(name = "LOBHierCompOid")
    public void setLobHierCompOid(String lobHierCompOid) {
        this.lobHierCompOid = lobHierCompOid;
    }

    /**
     * Gets the lobHierSelectedOid value for this LOBHierarchy.
     * 
     * @return lobHierSelectedOid
     */
    public String getLobHierSelectedOid() {
        return lobHierSelectedOid;
    }

    /**
     * Sets the lobHierSelectedOid value for this LOBHierarchy.
     * 
     * @param lobHierSelectedOid
     */
    @XmlElement(name = "LOBHierSelectedOid")
    public void setLobHierSelectedOid(String lobHierSelectedOid) {
        this.lobHierSelectedOid = lobHierSelectedOid;
    }
    
    /**
     * Gets the lobHierSelected value for this LOBHierarchy.
     * 
     * @return lobHierSelected
     */
    public String getLobHierSelected() {
        return lobHierSelected;
    }

    /**
     * Sets the lobHierSelected value for this LobHierarchy.
     * 
     * @param lobHierSelected
     */
    @XmlElement(name = "LOBHierSelected")
    public void setLobHierSelected(String lobHierSelected) {
        this.lobHierSelected = lobHierSelected;
    }
    
    /**
     * Gets the lobDetailLevel value for this LOBHierarchy.
     * 
     * @return lobDetailLevel
     */
    public String getLobDetailLevel() {
        return lobDetailLevel;
    }

    /**
     * Sets the lobDetailLevel value for this LOBHierarchy.
     * 
     * @param lobDetailLevel
     */
    @XmlElement(name = "LOBDetailLevel")
    public void setLobDetailLevel(String lobDetailLevel) {
        this.lobDetailLevel = lobDetailLevel;
    }
    
    /**
	 * @param lOBHierType the lOBHierType to set
	 */
    @XmlElement(name = "LOBHierType")
	public void setlOBHierType(String lOBHierType) {
		this.lOBHierType = lOBHierType;
	}

	/**
	 * @return the lOBHierType
	 */
	public String getlOBHierType() {
		return lOBHierType;
	}

    /**
     * Gets the lobHierAvailable value for this LOBHierarchy.
     * 
     * @return lobHierAvailable
     */
    public List<LOBHierAvailableItem> getLobHierAvailable() {
        return lobHierAvailable;
    }

    /**
     * Sets the lobHierAvailable value for this LOBHierarchy.
     * 
     * @param lobHierAvailable
     */
    @XmlElementWrapper(name = "LOBHierAvailable")
    @XmlElement(name = "AvailableItem")
    public void setLobHierAvailable(List<LOBHierAvailableItem> lobHierAvailable) {
        this.lobHierAvailable = lobHierAvailable;
    }

    /**
     * Gets the grpHierAvailable value for this LOBHierarchy.
     * 
     * @return grpHierAvailable
     */
    public List<GRPHierAvailableItem> getGrpHierAvailable() {
        return grpHierAvailable;
    }

    /**
     * Sets the grpHierAvailable value for this LOBHierarchy.
     * 
     * @param grpHierAvailable
     */
    @XmlElementWrapper(name = "GRPHierAvailable")
    @XmlElement(name = "AvailableItem")
    public void setGrpHierAvailable(List<GRPHierAvailableItem> grpHierAvailable) {
        this.grpHierAvailable = grpHierAvailable;
    }

    /**
     * Gets the lobHierFlagged value for this LOBHierarchy.
     * 
     * @return lobHierFlagged
     */
    public List<LOBHierFlaggedSelectedItem> getLobHierFlagged() {
        return lobHierFlagged;
    }

    /**
     * Sets the lobHierFlagged value for this LOBHierarchy.
     * 
     * @param lobHierFlagged
     */
    @XmlElementWrapper(name = "LOBHierFlagged")
    @XmlElement(name = "SelectedItem")
    public void setLobHierFlagged(List<LOBHierFlaggedSelectedItem> lobHierFlagged) {
        this.lobHierFlagged = lobHierFlagged;
    }
    
    /**
     * Gets the detailLevels value for this LOBHierarchy.
     * 
     * @return detailLevels
     */
    public List<LOBHierarchyDetailLevel> getDetailLevels() {
        return detailLevels;
    }

    /**
     * Sets the detailLevels value for this LOBHierarchy.
     * 
     * @param detailLevels
     */
    @XmlElementWrapper(name = "LOBDetailLevels")
    @XmlElement(name = "DetailLevel")
    public void setDetailLevels(List<LOBHierarchyDetailLevel> detailLevels) {
        this.detailLevels = detailLevels;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((detailLevels == null) ? 0 : detailLevels.hashCode());
		result = prime
				* result
				+ ((grpHierAvailable == null) ? 0 : grpHierAvailable.hashCode());
		result = prime * result
				+ ((lOBHierType == null) ? 0 : lOBHierType.hashCode());
		result = prime * result
				+ ((lobDetailLevel == null) ? 0 : lobDetailLevel.hashCode());
		result = prime
				* result
				+ ((lobHierAvailable == null) ? 0 : lobHierAvailable.hashCode());
		result = prime * result
				+ ((lobHierComp == null) ? 0 : lobHierComp.hashCode());
		result = prime * result
				+ ((lobHierCompLst == null) ? 0 : lobHierCompLst.hashCode());
		result = prime * result
				+ ((lobHierCompOid == null) ? 0 : lobHierCompOid.hashCode());
		result = prime * result
				+ ((lobHierFlagged == null) ? 0 : lobHierFlagged.hashCode());
		result = prime * result
				+ ((lobHierSelected == null) ? 0 : lobHierSelected.hashCode());
		result = prime
				* result
				+ ((lobHierSelectedOid == null) ? 0 : lobHierSelectedOid
						.hashCode());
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
		if (!(obj instanceof LOBHierarchy))
			return false;
		LOBHierarchy other = (LOBHierarchy) obj;
		if (detailLevels == null) {
			if (other.detailLevels != null)
				return false;
		} else if (!detailLevels.equals(other.detailLevels))
			return false;
		if (grpHierAvailable == null) {
			if (other.grpHierAvailable != null)
				return false;
		} else if (!grpHierAvailable.equals(other.grpHierAvailable))
			return false;
		if (lOBHierType == null) {
			if (other.lOBHierType != null)
				return false;
		} else if (!lOBHierType.equals(other.lOBHierType))
			return false;
		if (lobDetailLevel == null) {
			if (other.lobDetailLevel != null)
				return false;
		} else if (!lobDetailLevel.equals(other.lobDetailLevel))
			return false;
		if (lobHierAvailable == null) {
			if (other.lobHierAvailable != null)
				return false;
		} else if (!lobHierAvailable.equals(other.lobHierAvailable))
			return false;
		if (lobHierComp == null) {
			if (other.lobHierComp != null)
				return false;
		} else if (!lobHierComp.equals(other.lobHierComp))
			return false;
		if (lobHierCompLst == null) {
			if (other.lobHierCompLst != null)
				return false;
		} else if (!lobHierCompLst.equals(other.lobHierCompLst))
			return false;
		if (lobHierCompOid == null) {
			if (other.lobHierCompOid != null)
				return false;
		} else if (!lobHierCompOid.equals(other.lobHierCompOid))
			return false;
		if (lobHierFlagged == null) {
			if (other.lobHierFlagged != null)
				return false;
		} else if (!lobHierFlagged.equals(other.lobHierFlagged))
			return false;
		if (lobHierSelected == null) {
			if (other.lobHierSelected != null)
				return false;
		} else if (!lobHierSelected.equals(other.lobHierSelected))
			return false;
		if (lobHierSelectedOid == null) {
			if (other.lobHierSelectedOid != null)
				return false;
		} else if (!lobHierSelectedOid.equals(other.lobHierSelectedOid))
			return false;
		return true;
	}

	

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(LOBHierarchy.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnLOBHierarchy"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("lobHierCompLst");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "LOBHierCompLst"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnLOBHierarchy>LOBHierCompLst>CompHier"));
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "CompHier"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("lobHierComp");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "LOBHierComp"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("lobHierCompOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "LOBHierCompOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("lobHierSelectedOid");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "LOBHierSelectedOid"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("lobHierSelected");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "LOBHierSelected"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("lobDetailLevel");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "LOBDetailLevel"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("lOBHierType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "LOBHierType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("lobHierAvailable");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "LOBHierAvailable"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnLOBHierarchy>LOBHierAvailable>AvailableItem"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "AvailableItem"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("grpHierAvailable");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "GRPHierAvailable"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnLOBHierarchy>GRPHierAvailable>AvailableItem"));
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "AvailableItem"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("lobHierFlagged");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "LOBHierFlagged"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnLOBHierarchy>LOBHierFlagged>SelectedItem"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "SelectedItem"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("detailLevels");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "LOBDetailLevels"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>TXLife>TXLifeResponse>ReturnConstraints>ReturnLOBHierarchy>DetailLevels>DetailLevel"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "DetailLevel"));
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
