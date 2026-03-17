package com.csc.fsg.life.webapp.util;

import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;

import com.csc.fsg.life.bw.planextractmanagement.bo.PlanExtractReturnHierList;


public class PlanInclusionConverter implements jakarta.faces.convert.Converter {
	
	@Override
	public String getAsString(FacesContext context, UIComponent component,
			Object value) {
			PlanExtractReturnHierList item = (PlanExtractReturnHierList) value;
			return  item.getReturnHierName()+ "#" +item.getReturnHierOid()+"#"+item.getReturnGeneration();
		}

	@Override
	public Object getAsObject(FacesContext context, UIComponent component,String newValue) {
			if(newValue != null && !newValue.trim().equals(""))  {
				PlanExtractReturnHierList item = new PlanExtractReturnHierList();
				String[] parts = newValue.split("#");
				item.setReturnHierOid(parts[1]);
				item.setReturnHierName(parts[0]);
				if(parts.length == 3)
					item.setReturnGeneration(parts[2]);
				return item;
			} else
				return null;
	    }
}


		
