package com.csc.fsg.life.pplus.arch.bo;

import java.util.ArrayList;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* Modifications :ENH1146 */

public interface FlexCompSchemaData extends UserContextAware {
	
	/**
	 *  Set the value of level
	 */
	public void setLevel(String value);
	
	/**
	 *  Get the value of level
	 */
    @MetaData (size=3, required=false)
	public String getLevel();
	/**
	 *  Set the value of producerName
	 */
	public void setProducerName(String value);
	
	/**
	 *  Get the value of producerName
	 */
    @MetaData (size=30, required=false)
	public String getProducerName();
	
	/**
	 *  Set the value of acrTermDate
	 */
	public void setAcrTermDate(Date value);
	
	/**
	 *  Get the value of acrTermDate
	 */
    @MetaData (size=8, required=false)
	public Date getAcrTermDate();
    
    /**
	 * @return the schemaCells
	 */
	public ArrayList<SchemaCellData> getCells();

	/**
	 * @param schemaCells the schemaCells to set
	 */
	public void setCells(ArrayList<SchemaCellData> cells);
    
    
}