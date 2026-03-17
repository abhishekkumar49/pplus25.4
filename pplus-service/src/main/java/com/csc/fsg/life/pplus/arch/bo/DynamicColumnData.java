package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.context.UserContextAware;

/* Modifications :ENH1146 */

public interface DynamicColumnData  extends UserContextAware, Cloneable {
	
	/**
	 * @return the columnHeader
	 */
	public String getColumnHeader();

	/**
	 * @param columnHeader the columnHeader to set
	 */
	public void setColumnHeader(String columnHeader);
	
	/**
	 * @return the dataType
	 */
	public String getDataType();

	/**
	 * @param dataType the dataType to set
	 */
	public void setDataType(String dataType);

	/**
	 * @return the length
	 */
	public int getLength();

	/**
	 * @param length the length to set
	 */
	public void setLength(int length);

    /**
	 * @return the size
	 */
	public int getSize();

	/**
	 * @param size the size to set
	 */
	public void setSize(int size);

	/**
	 * @return the precision
	 */
	public int getPrecision();

	/**
	 * @param precision the precision to set
	 */
	public void setPrecision(int precision);

	/**
	 * To create the clone of the current object.
	 * 
	 * @return Cloned object.
	 * 
	 * @throws CloneNotSupportedException
	 *             If there is an exception during cloning.
	 */
	public Object clone() throws CloneNotSupportedException;
	
}
