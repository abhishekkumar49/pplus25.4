/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import java.lang.reflect.Array;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ParameterChoice")
public class ParameterChoice  implements java.io.Serializable {
    private Unit[] unit;
    private Day[] dayList;
    private Frequency[] frequencyList;
    private Calendar[] calendarTypes;
    private DirectionType[] direction;
    private FirstLast[] firstLastList;
    private Commission[] commissionTypes;
    private PremiumTypes[] premiumTypes;
    private DurationList[] durationList;
    private Role[] roleList;
    private String[] commTypeSelected;
    private Status[] statusList;
    private String commissionTypeSelect;
    private String selection;    

    /**
     * Gets the unit value for this ParameterChoice.
     * 
     * @return unit
     */
    public Unit[] getUnit() {
        return unit;
    }

    /**
     * Sets the unit value for this ParameterChoice.
     * 
     * @param unit
     */
    @XmlElementWrapper(name = "Units")
    @XmlElement(name = "Unit")
    public void setUnit(Unit[] unit) {
        this.unit = unit;
    }

    public Unit getUnit(int i) {
        return this.unit[i];
    }

    public void setUnit(int i, Unit _value) {
        this.unit[i] = _value;
    }

	/**
     * Gets the dayList value for this ParameterChoice.
     * 
     * @return dayList
     */
    public Day[] getDayList() {
        return dayList;
    }

    /**
     * Sets the dayList value for this ParameterChoice.
     * 
     * @param dayList
     */
    @XmlElementWrapper(name = "DayList")
    @XmlElement(name = "Day")
    public void setDayList(Day[] dayList) {
        this.dayList = dayList;
    }

    /**
     * Gets the frequencyList value for this ParameterChoice.
     * 
     * @return frequencyList
     */
    public Frequency[] getFrequencyList() {
        return frequencyList;
    }

    /**
     * Sets the frequencyList value for this ParameterChoice.
     * 
     * @param frequencyList
     */
    @XmlElementWrapper(name = "FrequencyList")
    @XmlElement(name = "Frequency")
    public void setFrequencyList(Frequency[] frequencyList) {
        this.frequencyList = frequencyList;
    }

    /**
     * Gets the calendarTypes value for this ParameterChoice.
     * 
     * @return calendarTypes
     */
    public Calendar[] getCalendarTypes() {
        return calendarTypes;
    }

    /**
     * Sets the calendarTypes value for this ParameterChoice.
     * 
     * @param calendarTypes
     */
    @XmlElementWrapper(name = "CalendarTypes")
    @XmlElement(name = "Type")
    public void setCalendarTypes(Calendar[] calendarTypes) {
        this.calendarTypes = calendarTypes;
    }

    /**
     * Gets the direction value for this ParameterChoice.
     * 
     * @return direction
     */
    public DirectionType[] getDirection() {
        return direction;
    }

    /**
     * Sets the direction value for this ParameterChoice.
     * 
     * @param direction
     */
    @XmlElementWrapper(name = "Direction")
    @XmlElement(name = "Type")
    public void setDirection(DirectionType[] direction) {
        this.direction = direction;
    }

    /**
     * Gets the firstLastList value for this ParameterChoice.
     * 
     * @return firstLastList
     */
    public FirstLast[] getFirstLastList() {
        return firstLastList;
    }

    /**
     * Sets the firstLastList value for this ParameterChoice.
     * 
     * @param firstLastList
     */
    @XmlElementWrapper(name = "FirstLastList")
    @XmlElement(name = "FirstLast")
    public void setFirstLastList(FirstLast[] firstLastList) {
        this.firstLastList = firstLastList;
    }

    /**
     * Gets the commissionTypes value for this ParameterChoice.
     * 
     * @return commissionTypes
     */
    public Commission[] getCommissionTypes() {
        return commissionTypes;
    }

    /**
     * Sets the commissionTypes value for this ParameterChoice.
     * 
     * @param commissionTypes
     */
    @XmlElementWrapper(name = "CommissionTypes")
    @XmlElement(name = "Type")
    public void setCommissionTypes(Commission[] commissionTypes) {
        this.commissionTypes = commissionTypes;
    }

    /**
	 * @return the premiumTypes
	 */
	public PremiumTypes[] getPremiumTypes() {
		return premiumTypes;
	}

	/**
	 * @param premiumTypes the premiumTypes to set
	 */
	@XmlElementWrapper(name = "PremiumTypes")
	@XmlElement(name = "Type")
	public void setPremiumTypes(PremiumTypes[] premiumTypes) {
		this.premiumTypes = premiumTypes;
	}

	/**
	 * @return the durationList
	 */
	public DurationList[] getDurationList() {
		return durationList;
	}

	/**
	 * @param durationList the durationList to set
	 */
	@XmlElementWrapper(name = "DurationList")
	@XmlElement(name = "Duration")
	public void setDurationList(DurationList[] durationList) {
		this.durationList = durationList;
	}

	/**
     * Gets the roleList value for this ParameterChoice.
     * 
     * @return roleList
     */
    public Role[] getRoleList() {
        return roleList;
    }

    /**
     * Sets the roleList value for this ParameterChoice.
     * 
     * @param roleList
     */
    @XmlElementWrapper(name = "RoleList")
    @XmlElement(name = "Role")
    public void setRoleList(Role[] roleList) {
        this.roleList = roleList;
    }

    /**
     * Gets the commTypeSelected value for this ParameterChoice.
     * 
     * @return commTypeSelected
     */
    public String[] getCommTypeSelected() {
        return commTypeSelected;
    }

    /**
     * Sets the commTypeSelected value for this ParameterChoice.
     * 
     * @param commTypeSelected
     */
    @XmlElementWrapper(name = "CommTypeSelected")
    @XmlElement(name = "code")
    public void setCommTypeSelected(String[] commTypeSelected) {
        this.commTypeSelected = commTypeSelected;
    }

    /**
     * Gets the statusList value for this ParameterChoice.
     * 
     * @return statusList
     */
    public Status[] getStatusList() {
        return statusList;
    }

    /**
     * Sets the statusList value for this ParameterChoice.
     * 
     * @param statusList
     */
    @XmlElementWrapper(name = "StatusList")
    @XmlElement(name = "Status")
    public void setStatusList(Status[] statusList) {
        this.statusList = statusList;
    }

    /**
     * Gets the commissionTypeSelect value for this ParameterChoice.
     * 
     * @return commissionTypeSelect
     */
    public String getCommissionTypeSelect() {
        return commissionTypeSelect;
    }

    /**
     * Sets the commissionTypeSelect value for this ParameterChoice.
     * 
     * @param commissionTypeSelect
     */
    public void setCommissionTypeSelect(String commissionTypeSelect) {
        this.commissionTypeSelect = commissionTypeSelect;
    }

    /**
     * Gets the selection value for this ParameterChoice.
     * 
     * @return selection
     */
    public String getSelection() {
        return selection;
    }

    /**
     * Sets the selection value for this ParameterChoice.
     * 
     * @param selection
     */
    public void setSelection(String selection) {
        this.selection = selection;
    }

    private Object __equalsCalc = null;
    public synchronized boolean equals(Object obj) {
        if (!(obj instanceof ParameterChoice)) return false;
        ParameterChoice other = (ParameterChoice) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.unit==null && other.getUnit()==null) || 
             (this.unit!=null &&
              java.util.Arrays.equals(this.unit, other.getUnit()))) &&
            ((this.dayList==null && other.getDayList()==null) || 
             (this.dayList!=null &&
              java.util.Arrays.equals(this.dayList, other.getDayList()))) &&
            ((this.frequencyList==null && other.getFrequencyList()==null) || 
             (this.frequencyList!=null &&
              java.util.Arrays.equals(this.frequencyList, other.getFrequencyList()))) &&
            ((this.calendarTypes==null && other.getCalendarTypes()==null) || 
             (this.calendarTypes!=null &&
              java.util.Arrays.equals(this.calendarTypes, other.getCalendarTypes()))) &&
            ((this.direction==null && other.getDirection()==null) || 
             (this.direction!=null &&
              java.util.Arrays.equals(this.direction, other.getDirection()))) &&
            ((this.firstLastList==null && other.getFirstLastList()==null) || 
             (this.firstLastList!=null &&
              java.util.Arrays.equals(this.firstLastList, other.getFirstLastList()))) &&
            ((this.commissionTypes==null && other.getCommissionTypes()==null) || 
             (this.commissionTypes!=null &&
              java.util.Arrays.equals(this.commissionTypes, other.getCommissionTypes()))) &&
            ((this.premiumTypes==null && other.getPremiumTypes()==null) || 
             (this.premiumTypes!=null &&
              java.util.Arrays.equals(this.premiumTypes, other.getPremiumTypes()))) &&
              ((this.durationList==null && other.getDurationList()==null) || 
             (this.durationList!=null &&
              java.util.Arrays.equals(this.durationList, other.getDurationList()))) &&
            ((this.roleList==null && other.getRoleList()==null) || 
             (this.roleList!=null &&
              java.util.Arrays.equals(this.roleList, other.getRoleList()))) &&
            ((this.commTypeSelected==null && other.getCommTypeSelected()==null) || 
             (this.commTypeSelected!=null &&
              java.util.Arrays.equals(this.commTypeSelected, other.getCommTypeSelected()))) &&
            ((this.statusList==null && other.getStatusList()==null) || 
             (this.statusList!=null &&
              java.util.Arrays.equals(this.statusList, other.getStatusList()))) &&
            ((this.commissionTypeSelect==null && other.getCommissionTypeSelect()==null) || 
             (this.commissionTypeSelect!=null &&
              this.commissionTypeSelect.equals(other.getCommissionTypeSelect()))) &&
            ((this.selection==null && other.getSelection()==null) || 
             (this.selection!=null &&
              this.selection.equals(other.getSelection())));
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
        if (getUnit() != null) {
            for (int i=0;
                 i<Array.getLength(getUnit());
                 i++) {
                Object obj = Array.get(getUnit(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDayList() != null) {
            for (int i=0;
                 i<Array.getLength(getDayList());
                 i++) {
                Object obj = Array.get(getDayList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFrequencyList() != null) {
            for (int i=0;
                 i<Array.getLength(getFrequencyList());
                 i++) {
                Object obj = Array.get(getFrequencyList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCalendarTypes() != null) {
            for (int i=0;
                 i<Array.getLength(getCalendarTypes());
                 i++) {
                Object obj = Array.get(getCalendarTypes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDirection() != null) {
            for (int i=0;
                 i<Array.getLength(getDirection());
                 i++) {
                Object obj = Array.get(getDirection(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFirstLastList() != null) {
            for (int i=0;
                 i<Array.getLength(getFirstLastList());
                 i++) {
                Object obj = Array.get(getFirstLastList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCommissionTypes() != null) {
            for (int i=0;
                 i<Array.getLength(getCommissionTypes());
                 i++) {
                Object obj = Array.get(getCommissionTypes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPremiumTypes() != null) {
            for (int i=0;
                 i<Array.getLength(getPremiumTypes());
                 i++) {
                Object obj = Array.get(getPremiumTypes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRoleList() != null) {
            for (int i=0;
                 i<Array.getLength(getRoleList());
                 i++) {
                Object obj = Array.get(getRoleList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCommTypeSelected() != null) {
            for (int i=0;
                 i<Array.getLength(getCommTypeSelected());
                 i++) {
                Object obj = Array.get(getCommTypeSelected(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getStatusList() != null) {
            for (int i=0;
                 i<Array.getLength(getStatusList());
                 i++) {
                Object obj = Array.get(getStatusList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCommissionTypeSelect() != null) {
            _hashCode += getCommissionTypeSelect().hashCode();
        }
        if (getSelection() != null) {
            _hashCode += getSelection().hashCode();
        }
        if (getDurationList() != null) {
            for (int i=0;
                 i<Array.getLength(getDurationList());
                 i++) {
                Object obj = Array.get(getDurationList(), i);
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
//        new org.apache.axis.description.TypeDesc(ParameterChoice.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain>Items>Method>ParameterChoice"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("unit");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Units"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain>Items>Method>ParameterChoice>Units>Unit"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Unit"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("dayList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "DayList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain>Items>Method>ParameterChoice>DayList>Day"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Day"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("frequencyList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "FrequencyList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain>Items>Method>ParameterChoice>FrequencyList>Frequency"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Frequency"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("calendarTypes");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "CalendarTypes"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain>Items>Method>ParameterChoice>CalendarTypes>Type"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Type"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("direction");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "Direction"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain>Items>Method>ParameterChoice>Direction>Type"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Type"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("firstLastList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "FirstLastList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain>Items>Method>ParameterChoice>FirstLastList>FirstLast"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "FirstLast"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("commissionTypes");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "CommissionTypes"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain>Items>Method>ParameterChoice>CommissionTypes>Type"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Type"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("premiumTypes");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "PremiumTypes"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain>Items>Method>ParameterChoice>PremiumTypes>Type"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Type"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("roleList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "RoleList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain>Items>Method>ParameterChoice>RoleList>Role"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Role"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("commTypeSelected");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "CommTypeSelected"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "code"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("statusList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "StatusList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain>Items>Method>ParameterChoice>StatusList>Status"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Status"));
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("commissionTypeSelect");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "commissionTypeSelect"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("selection");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "selection"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("durationList");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "DurationList"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>>>>>TXLife>TXLifeResponse>FormulaReturn>ReturnDomain>Items>Method>ParameterChoice>DurationList>Duration"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(true);
//        elemField.setItemQName(new javax.xml.namespace.QName("", "Duration"));
//        typeDesc.addFieldDesc(elemField);
//     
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
