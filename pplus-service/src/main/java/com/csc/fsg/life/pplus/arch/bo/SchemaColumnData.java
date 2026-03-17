package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

/* Modifications :ENH1146 */

public class SchemaColumnData  extends BaseBusinessObject implements DynamicColumnData , Cloneable {
	
	private static final long serialVersionUID = 3167899539877764290L;
	
    private String columnHeader;
	private String dataType;
	private int length;
	private int size;
	private int precision;
	private String schemaType;
	private Long schemaId;
	private String schemaName;
	
	/**
	 * @return the columnHeader
	 */
	public String getColumnHeader() {
		return columnHeader;
	}

	/**
	 * @param columnHeader the columnHeader to set
	 */
	public void setColumnHeader(String columnHeader) {
		this.columnHeader = columnHeader;
	}


	/**
	 * @return the dataType
	 */
	public String getDataType() {
		return dataType;
	}

	/**
	 * @param dataType the dataType to set
	 */
	public void setDataType(String dataType) {
		this.dataType = dataType;
	}

	/**
	 * @return the length
	 */
	public int getLength() {
		return length;
	}

	/**
	 * @param length the length to set
	 */
	public void setLength(int length) {
		this.length = length;
	}

    /**
	 * @return the size
	 */
	public int getSize() {
		if (size == 0)
			return length + 4;
		return size;
	}

	/**
	 * @param size the size to set
	 */
	public void setSize(int size) {
		this.size = size;
	}

	/**
	 * @return the precision
	 */
	public int getPrecision() {
		return precision;
	}

	/**
	 * @param precision the precision to set
	 */
	public void setPrecision(int precision) {
		this.precision = precision;
	}
	
	/**
	 * @return the schemaType
	 */
	public String getSchemaType() {
		return schemaType;
	}

	/**
	 * @param schemaType the schemaType to set
	 */
	public void setSchemaType(String schemaType) {
		this.schemaType = schemaType;
	}

	/**
	 * @return the schemaId
	 */
	public Long getSchemaId() {
		return schemaId;
	}

	/**
	 * @param schemaId the schemaId to set
	 */
	public void setSchemaId(Long schemaId) {
		this.schemaId = schemaId;
	}

	/**
	 * @return the schemaName
	 */
	public String getSchemaName() {
		return schemaName;
	}

	/**
	 * @param schemaName the schemaName to set
	 */
	public void setSchemaName(String schemaName) {
		this.schemaName = schemaName;
	}

	/**
	 * To create the clone of the current object.
	 * 
	 * @return Cloned object.
	 * 
	 * @throws CloneNotSupportedException
	 *             If there is an exception during cloning.
	 */
	public Object clone() throws CloneNotSupportedException {
		return (SchemaColumnData)super.clone();
	}
	
}
