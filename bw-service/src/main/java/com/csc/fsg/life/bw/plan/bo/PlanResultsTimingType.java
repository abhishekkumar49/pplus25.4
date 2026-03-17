/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "TimingType")
public class PlanResultsTimingType  implements java.io.Serializable {
   
	private String timingTypeDisplay;
    private String timingTypeCode;

    /**
     * Gets the timingTypeDisplay value for this PlanResultsTimingType.
     * 
     * @return timingTypeDisplay
     */
    public String getTimingTypeDisplay() {
        return timingTypeDisplay;
    }

    /**
     * Sets the timingTypeDisplay value for this PlanResultsTimingType.
     * 
     * @param timingTypeDisplay
     */
    public void setTimingTypeDisplay(String timingTypeDisplay) {
        this.timingTypeDisplay = timingTypeDisplay;
    }

    /**
     * Gets the timingTypeCode value for this PlanResultsTimingType.
     * 
     * @return timingTypeCode
     */
    public String getTimingTypeCode() {
        return timingTypeCode;
    }

    /**
     * Sets the timingTypeCode value for this PlanResultsTimingType.
     * 
     * @param timingTypeCode
     */
    public void setTimingTypeCode(String timingTypeCode) {
        this.timingTypeCode = timingTypeCode;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((timingTypeCode == null) ? 0 : timingTypeCode.hashCode());
		result = prime
				* result
				+ ((timingTypeDisplay == null) ? 0 : timingTypeDisplay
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
		if (!(obj instanceof PlanResultsTimingType))
			return false;
		PlanResultsTimingType other = (PlanResultsTimingType) obj;
		if (timingTypeCode == null) {
			if (other.timingTypeCode != null)
				return false;
		} else if (!timingTypeCode.equals(other.timingTypeCode))
			return false;
		if (timingTypeDisplay == null) {
			if (other.timingTypeDisplay != null)
				return false;
		} else if (!timingTypeDisplay.equals(other.timingTypeDisplay))
			return false;
		return true;
	}   

}
