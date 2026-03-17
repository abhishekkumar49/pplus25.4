package com.csc.fsg.life.webapp.bw.planextractmanagement;

import java.io.Serializable;

public class ExtractLayoutBean implements Serializable {
	
	private String returnItemType;
    private String returnPlanLink;
    private String returnFieldName;
    private String returnClassName;

	/**
	 * @return the returnItemType
	 */
	public String getReturnItemType() {
		return returnItemType;
	}

	/**
	 * @param returnItemType the returnItemType to set
	 */
	public void setReturnItemType(String returnItemType) {
		this.returnItemType = returnItemType;
	}

	/**
	 * @return the returnPlanLink
	 */
	public String getReturnPlanLink() {
		return returnPlanLink;
	}

	/**
	 * @param returnPlanLink the returnPlanLink to set
	 */
	public void setReturnPlanLink(String returnPlanLink) {
		this.returnPlanLink = returnPlanLink;
	}

	/**
	 * @return the returnFieldName
	 */
	public String getReturnFieldName() {
		return returnFieldName;
	}

	/**
	 * @param returnFieldName the returnFieldName to set
	 */
	public void setReturnFieldName(String returnFieldName) {
		this.returnFieldName = returnFieldName;
	}

	/**
	 * @return the returnClassName
	 */
	public String getReturnClassName() {
		return returnClassName;
	}

	/**
	 * @param returnClassName the returnClassName to set
	 */
	public void setReturnClassName(String returnClassName) {
		this.returnClassName = returnClassName;
	}

	/* (non-Javadoc)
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
				+ ((returnPlanLink == null) ? 0 : returnPlanLink.hashCode());
		return result;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			System.out.println("same");
			return true;
		}
		if (obj == null) {
			System.out.println("obj null");
			return false;
		}
		if (!(obj instanceof ExtractLayoutBean)) {
			System.out.println(obj.toString());
			System.out.println("class is same");
			return false;
		}
		ExtractLayoutBean other = (ExtractLayoutBean) obj;
		if (returnClassName == null) {
			if (other.returnClassName != null) {
				System.out.println("class name is not same");
				return false;
			}
		} else if (!returnClassName.equals(other.returnClassName)) {
			System.out.println("This:" +this.returnClassName);
			System.out.println("Other:" +this.returnClassName);
			return false;
		}
		if (returnFieldName == null) {
			if (other.returnFieldName != null) {
				System.out.println("field name is not same");
				return false;
			}
		} else if (!returnFieldName.equals(other.returnFieldName)) {
			System.out.println("This:" +this.returnFieldName);
			System.out.println("Other:" +this.returnFieldName);
			return false;
		}
		if (returnItemType == null) {
			if (other.returnItemType != null) {
				System.out.println("return type is not same");
				return false;
			}
		} else if (!returnItemType.equals(other.returnItemType)) {
			System.out.println("This:" +this.returnItemType);
			System.out.println("Other:" +this.returnItemType);
			return false;
		}
		if (returnPlanLink == null) {
			if (other.returnPlanLink != null) {
				System.out.println("plan link is not same");
				return false;
			}
		} else if (!returnPlanLink.equals(other.returnPlanLink)) {
			System.out.println("This:" +this.returnPlanLink);
			System.out.println("Other:" +this.returnPlanLink);
			return false;
		}
		return true;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return this.returnFieldName + ":" + this.returnPlanLink + "," + this.returnItemType + "," + this.returnClassName; 
	}
}
