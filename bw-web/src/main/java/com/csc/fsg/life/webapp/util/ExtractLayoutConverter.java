package com.csc.fsg.life.webapp.util;

import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;

import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractOutputList;


public class ExtractLayoutConverter implements jakarta.faces.convert.Converter {
	
	@Override
	public String getAsString(FacesContext context, UIComponent component,
			Object value) {
			PlanExtractOutputList userData = (PlanExtractOutputList) value;
			if(userData.getReturnItemFldPln().equals("fld"))
				return userData.getReturnClassName() + "@" + userData.getReturnFieldName() + "@" + userData.getReturnItemType() + "@" + userData.getReturnStorage()+"@"+userData.getReturnClass()+"@"+userData.getReturnField()+"@"+userData.getReturnItemFldPln()+"@"+userData.getReturnPlanLink();
			else 
				return userData.getReturnClassName() + "@" + userData.getReturnFieldName() + "@" + userData.getReturnItemType() + "@" + userData.getReturnStorage()+"@"+userData.getReturnClass()+"@"+userData.getReturnField()+"@"+userData.getReturnItemFldPln()+"@"+userData.getReturnPlanRelation()+"@"+userData.getReturnGeneration();
		}

	@Override
	public Object getAsObject(FacesContext context, UIComponent component,String newValue) {
			if(newValue != null && !newValue.trim().equals(""))  {
				PlanExtractOutputList userData = new PlanExtractOutputList();
				String[] parts = newValue.split("@");
				if(parts[6].equals("fld")) {
					userData.setReturnClassName(parts[0]);
					userData.setReturnFieldName(parts[1]);
					userData.setReturnItemType(parts[2]);
					userData.setReturnStorage(parts[3]);
					userData.setReturnClass(parts[4]);
					userData.setReturnField(parts[5]);
					userData.setReturnItemFldPln(parts[6]);
					userData.setReturnPlanLink(parts[7]);
					return userData;
				} else {
					userData.setReturnClassName(parts[0]);
					userData.setReturnFieldName(parts[1]);
					userData.setReturnItemType(parts[2]);
					userData.setReturnStorage(parts[3]);
					userData.setReturnClass(parts[4]);
					userData.setReturnField(parts[5]);
					userData.setReturnItemFldPln(parts[6]);
					userData.setReturnPlanRelation(parts[7]);
					userData.setReturnGeneration(parts[8]);
					return userData;
				}
			}else
				return null;
	    }
}


		
