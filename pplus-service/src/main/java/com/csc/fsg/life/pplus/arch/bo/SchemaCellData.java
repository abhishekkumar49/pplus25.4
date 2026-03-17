package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

/* Modifications :ENH1146 */

public class SchemaCellData extends BaseBusinessObject implements DynamicCellData , Cloneable {
	
	private static final long serialVersionUID = 1421389539834164290L;
	
	private String cellValue;
	private boolean disabled;
	private String onBlurJSFunction;
	private String onChangeJSFunction;

	/**
	 * @return the cellValue
	 */
	public String getCellValue() {
		return cellValue;
	}

	/**
	 * @param cellValue the cellValue to set
	 */
	public void setCellValue(String cellValue) {
		this.cellValue = cellValue;
	}

	/**
	 * @return the disabled
	 */
	public boolean isDisabled() {
		return disabled;
	}

	/**
	 * @param disabled the disabled to set
	 */
	public void setDisabled(boolean disabled) {
		this.disabled = disabled;
	}
	

	/**
	 * @return the onBlurJSFunction
	 */
	public String getOnBlurJSFunction() {
		return onBlurJSFunction;
	}

	/**
	 * @param onBlurJSFunction the onBlurJSFunction to set
	 */
	public void setOnBlurJSFunction(String onBlurJSFunction) {
		this.onBlurJSFunction = onBlurJSFunction;
	}
	
	/**
	 * @return the onChangeJSFunction
	 */
	public String getOnChangeJSFunction() {
		return onChangeJSFunction;
	}

	/**
	 * @param onChangeJSFunction the onChangeJSFunction to set
	 */
	public void setOnChangeJSFunction(String onChangeJSFunction) {
		this.onChangeJSFunction = onChangeJSFunction;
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
		return (SchemaCellData)super.clone();
	}

}
