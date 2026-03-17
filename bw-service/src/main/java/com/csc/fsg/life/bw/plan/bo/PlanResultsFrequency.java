/*Modifications: T0180*/
package com.csc.fsg.life.bw.plan.bo;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "Frequency")
public class PlanResultsFrequency  implements java.io.Serializable {
    
	private String frequencyDisplay;
    private String frequencyCode;

    /**
     * Gets the frequencyDisplay value for this PlanResultsFrequency.
     * 
     * @return frequencyDisplay
     */
    public String getFrequencyDisplay() {
        return frequencyDisplay;
    }

    /**
     * Sets the frequencyDisplay value for this PlanResultsFrequency.
     * 
     * @param frequencyDisplay
     */
    public void setFrequencyDisplay(String frequencyDisplay) {
        this.frequencyDisplay = frequencyDisplay;
    }

    /**
     * Gets the frequencyCode value for this PlanResultsFrequency.
     * 
     * @return frequencyCode
     */
    public String getFrequencyCode() {
        return frequencyCode;
    }

    /**
     * Sets the frequencyCode value for this PlanResultsFrequency.
     * 
     * @param frequencyCode
     */
    public void setFrequencyCode(String frequencyCode) {
        this.frequencyCode = frequencyCode;
    }

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((frequencyCode == null) ? 0 : frequencyCode.hashCode());
		result = prime
				* result
				+ ((frequencyDisplay == null) ? 0 : frequencyDisplay.hashCode());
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
		if (!(obj instanceof PlanResultsFrequency))
			return false;
		PlanResultsFrequency other = (PlanResultsFrequency) obj;
		if (frequencyCode == null) {
			if (other.frequencyCode != null)
				return false;
		} else if (!frequencyCode.equals(other.frequencyCode))
			return false;
		if (frequencyDisplay == null) {
			if (other.frequencyDisplay != null)
				return false;
		} else if (!frequencyDisplay.equals(other.frequencyDisplay))
			return false;
		return true;
	}  
}
