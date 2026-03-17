/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "PeriodType")
public class PlanResultsPeriodType  implements java.io.Serializable {
	
    private String periodTypeDisplay;
    private String periodTypeCode;

    /**
     * Gets the periodTypeDisplay value for this PlanResultsPeriodType.
     * 
     * @return periodTypeDisplay
     */
    public String getPeriodTypeDisplay() {
        return periodTypeDisplay;
    }

    /**
     * Sets the periodTypeDisplay value for this PlanResultsPeriodType.
     * 
     * @param periodTypeDisplay
     */
    public void setPeriodTypeDisplay(String periodTypeDisplay) {
        this.periodTypeDisplay = periodTypeDisplay;
    }

    /**
     * Gets the periodTypeCode value for this PlanResultsPeriodType.
     * 
     * @return periodTypeCode
     */
    public String getPeriodTypeCode() {
        return periodTypeCode;
    }

    /**
     * Sets the periodTypeCode value for this PlanResultsPeriodType.
     * 
     * @param periodTypeCode
     */
    public void setPeriodTypeCode(String periodTypeCode) {
        this.periodTypeCode = periodTypeCode;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((periodTypeCode == null) ? 0 : periodTypeCode.hashCode());
		result = prime
				* result
				+ ((periodTypeDisplay == null) ? 0 : periodTypeDisplay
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
		if (!(obj instanceof PlanResultsPeriodType))
			return false;
		PlanResultsPeriodType other = (PlanResultsPeriodType) obj;
		if (periodTypeCode == null) {
			if (other.periodTypeCode != null)
				return false;
		} else if (!periodTypeCode.equals(other.periodTypeCode))
			return false;
		if (periodTypeDisplay == null) {
			if (other.periodTypeDisplay != null)
				return false;
		} else if (!periodTypeDisplay.equals(other.periodTypeDisplay))
			return false;
		return true;
	}
    
}
