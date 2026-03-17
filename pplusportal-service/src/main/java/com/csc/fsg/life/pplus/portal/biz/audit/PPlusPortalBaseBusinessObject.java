package com.csc.fsg.life.pplus.portal.biz.audit;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.dao.model.DAOModel;

public class PPlusPortalBaseBusinessObject extends BaseBusinessObject{
	
	public PPlusPortalBaseBusinessObject()
	{
		super();
	}
	
	public  String requiredFieldsToString(){return "";}
	public  String primaryKeysToString(){return "";}
	public  String recordAreaToString(){return "";}
	
	public String getTableName() {
		return null;
	}
	
	public PPlusPortalBaseBusinessObject getOldCopy()
    {
    	return null;
    }
}
