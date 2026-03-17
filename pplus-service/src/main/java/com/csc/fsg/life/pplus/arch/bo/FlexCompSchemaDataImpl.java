package com.csc.fsg.life.pplus.arch.bo;

import java.util.ArrayList;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

/* Modifications :ENH1146 */

public class FlexCompSchemaDataImpl extends BaseBusinessObject implements FlexCompSchemaData {

	protected String level;
	protected String producerName;
	protected Date acrTermDate;
	protected ArrayList<SchemaCellData> cells = new ArrayList<SchemaCellData>();

	/**
	 * Set the value of level
	 */
	public void setLevel(String value) {
		level = value;
	}

	/**
	 * Get the value of level
	 */
	public String getLevel() {
		return level;
	}

	/**
	 * Set the value of producerName
	 */
	public void setProducerName(String value) {
		producerName = value;
	}

	/**
	 * Get the value of producerName
	 */
	public String getProducerName() {
		return producerName;
	}

	/**
	 * Set the value of acrTermDate
	 */
	public void setAcrTermDate(Date value) {
		acrTermDate = value;
	}

	/**
	 * Get the value of acrTermDate
	 */
	public Date getAcrTermDate() {
		return acrTermDate;
	}

	/**
	 * @return the cells
	 */
	public ArrayList<SchemaCellData> getCells() {
		return cells;
	}

	/**
	 * @param cells
	 *            the cells to set
	 */
	public void setCells(ArrayList<SchemaCellData> cells) {
		this.cells = cells;
	}
	
}