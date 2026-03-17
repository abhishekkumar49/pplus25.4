package com.csc.fsg.life.bw.planextractmanagement.bo;

import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

/*Modifications: T0180*/

@XmlRootElement
public class ReturnDataRow {
	private List<String> columnData;

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((columnData == null) ? 0 : columnData.hashCode());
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
		if (!(obj instanceof ReturnDataRow))
			return false;
		ReturnDataRow other = (ReturnDataRow) obj;
		if (columnData == null) {
			if (other.columnData != null)
				return false;
		} else if (!columnData.equals(other.columnData))
			return false;
		return true;
	}

	/**
	 * @return the columnData
	 */
	public List<String> getColumnData() {
		return columnData;
	}

	/**
	 * @param columnData the columnData to set
	 */
	@XmlElement(name = "columnData")
	public void setColumnData(List<String> columnData) {
		this.columnData = columnData;
	}

	

	
	
}
