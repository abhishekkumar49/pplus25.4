package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.context.UserContextAware;

/* Modifications :ENH1146 */

public interface DynamicCellData extends UserContextAware, Cloneable {
	
	/**
	 * @return the cellValue
	 */
	public String getCellValue();

	/**
	 * @param cellValue the cellValue to set
	 */
	public void setCellValue(String cellValue);

	/**
	 * @return the disabled
	 */
	public boolean isDisabled();

	/**
	 * @param disabled the disabled to set
	 */
	public void setDisabled(boolean disabled);
	

	/**
	 * @return the onBlurJSFunction
	 */
	public String getOnBlurJSFunction();

	/**
	 * @param onBlurJSFunction the onBlurJSFunction to set
	 */
	public void setOnBlurJSFunction(String onBlurJSFunction);
	
	/**
	 * @return the onChangeJSFunction
	 */
	public String getOnChangeJSFunction();

	/**
	 * @param onChangeJSFunction the onChangeJSFunction to set
	 */
	public void setOnChangeJSFunction(String onChangeJSFunction);
	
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
