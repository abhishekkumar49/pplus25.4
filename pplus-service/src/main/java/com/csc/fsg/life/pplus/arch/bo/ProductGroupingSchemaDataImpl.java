package com.csc.fsg.life.pplus.arch.bo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

/* Modifications :ENH1146 */

public class ProductGroupingSchemaDataImpl extends BaseBusinessObject implements ProductGroupingSchemaData {

	protected String productGrouping;
	protected String schemaGroup;
	protected boolean existingProductGrouping;
	protected Map<String, ArrayList<SchemaColumnData>> schemaGroupColumnsMap = new HashMap<String, ArrayList<SchemaColumnData>>();
	
	/**
     *  Set the value of productGrouping
     */
	public void setProductGrouping(String value) {
		productGrouping = value;
	}
	
	/**
	 *  Get the value of productGroups
 	 */
	public String getProductGrouping() {
		return productGrouping;
	}
	
	/**
	 * @return the schemaGroup
	 */
	public String getSchemaGroup() {
		return schemaGroup;
	}

	/**
	 * @param schemaGroup the schemaGroup to set
	 */
	public void setSchemaGroup(String schemaGroup) {
		this.schemaGroup = schemaGroup;
	}
	
	/**
	 * @return the existingProductGrouping
	 */
	public boolean isExistingProductGrouping() {
		return existingProductGrouping;
	}

	/**
	 * @param existingProductGrouping the existingProductGrouping to set
	 */
	public void setExistingProductGrouping(boolean existingProductGrouping) {
		this.existingProductGrouping = existingProductGrouping;
	}
	
	/**
	 * @return the schemaGroupColumnsMap
	 */
	public Map<String, ArrayList<SchemaColumnData>> getSchemaGroupColumnsMap() {
		return schemaGroupColumnsMap;
	}

	/**
	 * @param clonedMap the schemaGroupColumnsMap to set
	 */
	public void setSchemaGroupColumnsMap(
			Map<String, ArrayList<SchemaColumnData>> clonedMap) {
		this.schemaGroupColumnsMap = clonedMap;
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
		ProductGroupingSchemaDataImpl productGroupingSchemaData = (ProductGroupingSchemaDataImpl)super.clone();
		if (schemaGroupColumnsMap != null) {
			Map<String, ArrayList<SchemaColumnData>> clonedMap = new HashMap<String, ArrayList<SchemaColumnData>>();
			Iterator<String> keyIterator = schemaGroupColumnsMap.keySet().iterator();
			while (keyIterator.hasNext()) {
				String schemaGroup = keyIterator.next();
				ArrayList<SchemaColumnData> schemaColumnsData = (ArrayList<SchemaColumnData>)schemaGroupColumnsMap.get(schemaGroup);
				ArrayList<SchemaColumnData> clonedSchemaColumnsData = new ArrayList<SchemaColumnData>();
				for (SchemaColumnData flexCompSchemaTableColumnData : schemaColumnsData)
					clonedSchemaColumnsData.add((SchemaColumnData)flexCompSchemaTableColumnData.clone());
				clonedMap.put(schemaGroup, clonedSchemaColumnsData);
			}
			productGroupingSchemaData.setSchemaGroupColumnsMap(clonedMap);
		}
		return productGroupingSchemaData;
	}
}