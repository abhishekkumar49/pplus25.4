/*Modifications: T0180*/
package com.csc.fsg.life.bw.planextractmanagement.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ReturnItem")
public class PlanExtractOutputList  implements java.io.Serializable {
    
	private String returnItemType;
    private String returnPlanLink;
    private String returnPlanRelation;
    private String returnGeneration;
	private String returnField;
    private String returnFieldName;
    private String returnClass;
    private String returnClassName;
    private String returnItemFldPln;
    private String returnStorage;
    
	/**
     * Gets the returnItemType value for this PlanExtractOutputList.
     * 
     * @return returnItemType
     */
    public String getReturnItemType() {
        return returnItemType;
    }

    /**
     * Sets the returnItemType value for this PlanExtractOutputList.
     * 
     * @param returnItemType
     */
    public void setReturnItemType(String returnItemType) {
        this.returnItemType = returnItemType;
    }

    /**
     * Gets the returnPlanLink value for this PlanExtractOutputList.
     * 
     * @return returnPlanLink
     */
    public String getReturnPlanLink() {
        return returnPlanLink;
    }

    /**
     * Sets the returnPlanLink value for this PlanExtractOutputList.
     * 
     * @param returnPlanLink
     */
    public void setReturnPlanLink(String returnPlanLink) {
        this.returnPlanLink = returnPlanLink;
    }

    /**
     * Gets the returnPlanRelation value for this PlanExtractOutputList.
     * 
     * @return returnPlanRelation
     */
    public String getReturnPlanRelation() {
        return returnPlanRelation;
    }

    /**
     * Sets the returnPlanRelation value for this PlanExtractOutputList.
     * 
     * @param returnPlanRelation
     */
    public void setReturnPlanRelation(String returnPlanRelation) {
        this.returnPlanRelation = returnPlanRelation;
    }

    /**
     * Gets the returnGeneration value for this PlanExtractOutputList.
     * 
     * @return returnGeneration
     */
    public String getReturnGeneration() {
        return returnGeneration;
    }

    /**
     * Sets the returnGeneration value for this PlanExtractOutputList.
     * 
     * @param returnGeneration
     */
    public void setReturnGeneration(String returnGeneration) {
        this.returnGeneration = returnGeneration;
    }

    /**
     * Gets the returnField value for this PlanExtractOutputList.
     * 
     * @return returnField
     */
    public String getReturnField() {
        return returnField;
    }

    /**
     * Sets the returnField value for this PlanExtractOutputList.
     * 
     * @param returnField
     */
    public void setReturnField(String returnField) {
        this.returnField = returnField;
    }

    /**
     * Gets the returnFieldName value for this PlanExtractOutputList.
     * 
     * @return returnFieldName
     */
    public String getReturnFieldName() {
    	//append - with the generation if it is other than 0 in returnFieldName
    	if(returnGeneration != null && !returnGeneration.equals("") && !returnGeneration.equals("0")) {
    		String[] newGen = returnFieldName.split(":");
    		if(!newGen[1].contains("-")) {
    			newGen[1] = "-"+newGen[1];
    			returnFieldName = newGen[0]+" :"+newGen[1];
    			return returnFieldName;
    		} else
    			return returnFieldName;
    	} else
    		return returnFieldName;
    }

    /**
     * Sets the returnFieldName value for this PlanExtractOutputList.
     * 
     * @param returnFieldName
     */
    public void setReturnFieldName(String returnFieldName) {
        this.returnFieldName = returnFieldName;
    }

    /**
     * Gets the returnClass value for this PlanExtractOutputList.
     * 
     * @return returnClass
     */
    public String getReturnClass() {
        return returnClass;
    }

    /**
     * Sets the returnClass value for this PlanExtractOutputList.
     * 
     * @param returnClass
     */
    public void setReturnClass(String returnClass) {
        this.returnClass = returnClass;
    }

    /**
     * Gets the returnClassName value for this PlanExtractOutputList.
     * 
     * @return returnClassName
     */
    public String getReturnClassName() {
        return returnClassName;
    }

    /**
     * Sets the returnClassName value for this PlanExtractOutputList.
     * 
     * @param returnClassName
     */
    public void setReturnClassName(String returnClassName) {
        this.returnClassName = returnClassName;
    }

    /**
     * Gets the returnItemFldPln value for this PlanExtractOutputList.
     * 
     * @return returnItemFldPln
     */
	public String getReturnItemFldPln() {
		return returnItemFldPln;
	}

	/**
     * Sets the returnItemFldPln value for this PlanExtractOutputList.
     * 
     * @param returnItemFldPln
     */
	public void setReturnItemFldPln(String returnItemFldPln) {
		this.returnItemFldPln = returnItemFldPln;
	}

	/**
     * Gets the returnStorage value for this PlanExtractOutputList.
     * 
     * @return returnStorage
     */
	public String getReturnStorage() {
		return returnStorage;
	}

	/**
     * Sets the returnStorage value for this PlanExtractOutputList.
     * 
     * @param returnStorage
     */
	public void setReturnStorage(String returnStorage) {
		this.returnStorage = returnStorage;
	}

	 @Override
		public String toString() {
			return this.returnFieldName+"@"+ this.returnStorage+"@"+this.returnItemType+"@"+this.returnClassName+"@"+this.returnClass+"@"+this.returnField+"@"+this.returnItemFldPln+"@"+this.returnPlanLink+"@"+this.returnPlanRelation+"@"+this.returnGeneration;
		}

		/* (non@Javadoc)
		 * @see java.lang.Object#hashCode()
		 */
		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			
			result = prime * result
					+ ((returnClassName == null) ? 0 : returnClassName.hashCode());
			result = prime * result
					+ ((returnFieldName == null) ? 0 : returnFieldName.hashCode());
			result = prime * result
					+ ((returnItemType == null) ? 0 : returnItemType.hashCode());
			result = prime * result
					+ ((returnStorage == null) ? 0 : returnStorage.hashCode());
			result = prime * result
				+ ((returnClass == null) ? 0 : returnClass.hashCode());
			result = prime * result
				+ ((returnField == null) ? 0 : returnField.hashCode());
			result = prime * result
				+ ((returnItemFldPln == null) ? 0 : returnItemFldPln.hashCode());
			result = prime * result
				+ ((returnPlanLink == null) ? 0 : returnPlanLink.hashCode());
			result = prime * result
				+ ((returnPlanRelation == null) ? 0 : returnPlanRelation.hashCode());
			result = prime * result
				+ ((returnGeneration == null) ? 0 : returnGeneration.hashCode());
			return result;
		}


		/* (non@Javadoc)
		 * @see java.lang.Object#equals(java.lang.Object)
		 */
		@Override
		public boolean equals(Object obj) {
			if (this == obj) {
				return true;
			}
			if (obj == null) {
				return false;
			}
			if (getClass() != obj.getClass()) {
				return false;
			}
			PlanExtractOutputList other = (PlanExtractOutputList) obj;
			if (returnClassName == null) {
				if (other.returnClassName != null) {
					return false;
				}
			} else if (!returnClassName.equals(other.returnClassName)) {
				return false;
			}
			if (returnFieldName == null) {
				if (other.returnFieldName != null) {
					return false;
				}
			} else if (!returnFieldName.equals(other.returnFieldName)) {
				return false;
			}
			if (returnItemType == null) {
				if (other.returnItemType != null) {
					return false;
				}
			} else if (!returnItemType.equals(other.returnItemType)) {
				return false;
			}
			if (returnStorage == null) {
				if (other.returnStorage != null) {
					return false;
				}
			} else if (!returnStorage.equals(other.returnStorage)) {
				return false;
			}
			if (returnClass == null) {
				if (other.returnClass != null) {
					return false;
				}
			} else if (!returnClass.equals(other.returnClass)) {
				return false;
			}
			if (returnField == null) {
				if (other.returnField != null) {
					return false;
				}
			} else if (!returnField.equals(other.returnField)) {
				return false;
			}
			if (returnItemFldPln == null) {
				if (other.returnItemFldPln != null) {
					return false;
				}
			} else if (!returnItemFldPln.equals(other.returnItemFldPln)) {
				return false;
			}
			if (returnPlanLink == null) {
				if (other.returnPlanLink != null) {
					return false;
				}
			} else if (!returnPlanLink.equals(other.returnPlanLink)) {
				return false;
			}
			if (returnPlanRelation == null) {
				if (other.returnPlanRelation != null) {
					return false;
				}
			} else if (!returnPlanRelation.equals(other.returnPlanRelation)) {
				return false;
			}
			if (returnGeneration == null) {
				if (other.returnGeneration != null) {
					return false;
				}
			} else if (!returnGeneration.equals(other.returnGeneration)) {
				return false;
			}
			return true;
		}

    // Type metadata
//    private static org.apache.axis.description.TypeDesc typeDesc =
//        new org.apache.axis.description.TypeDesc(PlanExtractOutputList.class, true);
//
//    static {
//        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.csc.com/graphtalk/", ">>>>>TXLife>TXLifeResponse>PlanHierReturn>ReturnOutputList>ReturnItem"));
//        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnItemType");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnItemType"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnPlanLink");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnPlanLink"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnPlanRelation");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnPlanRelation"));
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
//        elemField.setFieldName("returnField");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnField"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnFieldName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnFieldName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnClass");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnClass"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnClassName");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnClassName"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnItemFldPln");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnItemFldPln"));
//        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
//        elemField.setMinOccurs(0);
//        elemField.setNillable(false);
//        typeDesc.addFieldDesc(elemField);
//        elemField = new org.apache.axis.description.ElementDesc();
//        elemField.setFieldName("returnStorage");
//        elemField.setXmlName(new javax.xml.namespace.QName("", "returnStorage"));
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

}
