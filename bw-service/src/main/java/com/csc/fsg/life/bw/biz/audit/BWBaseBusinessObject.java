package com.csc.fsg.life.bw.biz.audit;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.dao.model.DAOModel;

public class BWBaseBusinessObject extends BaseBusinessObject{
	
	public BWBaseBusinessObject()
	{
		super();
	}
	
	public  String requiredFieldsToString(){return "";}
	public  String primaryKeysToString(){return "";}
	public  String recordAreaToString(){return "";}
	
	public String getTableName() {
		return null;
	}
	
	public BWBaseBusinessObject getOldCopy()
    {
    	return null;
    }
}
