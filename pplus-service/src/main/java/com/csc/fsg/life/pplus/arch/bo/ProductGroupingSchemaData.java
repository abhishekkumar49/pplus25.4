package com.csc.fsg.life.pplus.arch.bo;

import java.util.ArrayList;
import java.util.Map;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications :ENH1146 */
public interface ProductGroupingSchemaData extends UserContextAware, Cloneable {
	
	/**
	 *  Set the value of productGrouping
	 */
	public void setProductGrouping(String value);
	
	/**
	 *  Get the value of productGrouping
	 *  
	 */
	@MetaData (size=26, required=false, avref="PRODUCT_GROUPING")
	public String getProductGrouping();
   
   /**
	 * @return the schemaGroup
	 */
	public String getSchemaGroup();

	/**
	 * @param schemaGroup the schemaGroup to set
	 */
	public void setSchemaGroup(String schemaGroup);
   
	/**
	 * @return the existingProductGrouping
	 */
    public boolean isExistingProductGrouping();
    
    /**
	 * @param existingProductGrouping the existingProductGrouping to set
	 */
    public void setExistingProductGrouping(boolean existingProductGrouping);
	
	/**
	 * @return the columnsSchemaGroupMap
	 */
	public Map<String, ArrayList<SchemaColumnData>> getSchemaGroupColumnsMap();

	/**
	 * @param columnsSchemaGroupMap the columnsSchemaGroupMap to set
	 */
	public void setSchemaGroupColumnsMap(
			Map<String, ArrayList<SchemaColumnData>> schemaGroupColumnsMap);
	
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