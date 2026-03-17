function initCustom() 
{
	var page= getById("page").value;
	
	disableButtons(true,true,true);
	
	if(page =="ProductHierarchyIndex"){
		if(isRowSelected("PrhiModel"))
			getById("indexMaintain").disabled = false;
		else
			getById("indexMaintain").disabled = true;
	 		
	}
	else if(page == "ProductHierarchyMaintenance"){
		//getById('mainBack').innerHTML = "Back To Index"
		getById("mainMaintain").disabled = true;
	    if (getById("prhiOperation").value != "ADD") {
			    if (getById("productCode") != null) {
	                getById("productCode").disabled = true;
	            }
	            
	 			if (getById("prhiModelPlanCode") != null) {
	                getById("prhiModelPlanCode").disabled = true;
	            }
	            
	            if (getById("groupCode") != null) {
	                getById("groupCode").disabled = true;
	            }
	            
	            if (getById("PrhiModelProdOrGrpDsc") != null) {
	                getById("PrhiModelProdOrGrpDsc").disabled = true;
	            } 	            
	            
	            if (getById("detailGroupInd") != null) {
	                getById("detailGroupInd").disabled = true;
	            }
	    }    
	    else {
	    	disableGroupButtons(true);
	    }  
	}
	if(page == "ProductHierarchyGroupMaintenance")
	{
		//getById("back").innerHTML = "Back To Index"
		prhis1Operation_changed();
	}
	
}

function viewProcessClick()
{
      if (getById("productCode") != null) {
          disableField("productCode", false)                    
      }
            
	  if (getById("prhiModelPlanCode") != null) {
          disableField("prhiModelPlanCode", false)                
      }
            
      if (getById("groupCode") != null) {
          disableField("groupCode", false)                
      }
      
      if (getById("PrhiModelProdOrGrpDsc") != null) {
          disableField("PrhiModelProdOrGrpDsc", false)                
      }
                       
      if (getById("detailGroupInd") != null) {
          disableField("detailGroupInd", false)         			
      }
}

function detailGroupInd_changed()
{
	var fieldValue = getCheckedRadioByName("detailGroupInd").value;
	if(getById("prhiOperation").value == "ADD"){
	    	if (getById("detailGroupInd") == null)
	        	return;
	    
		    if (fieldValue == "D")
		    {
		        getById("groupCode").value = ""
		        disableField("groupCode", true);
		        disableField("PrhiModelProdOrGrpDsc", true);
		    }
			else {
			    disableField("groupCode", false);
			    disableField("PrhiModelProdOrGrpDsc", false);
		    } 
	
		    if (fieldValue == "G")
		    {
		       	getById("prhiModelPlanCode").value = ""
		       	disableField("prhiModelPlanCode", true);   
		       	getById("productCode").value = ""            
		     	disableField("productCode", true);  
		    }
			else 
			{
	        	disableField("prhiModelPlanCode", false)                    
		        disableField("productCode", false)  
		    } 
	}
	else {
		
			if (fieldValue == "G") {
				disableGroupButtons(true);
			}
			else {	
				disableGroupButtons(false);
			}
	}
}

function onPrhiModelRowSelection(tableRow, isSelected)
{
	if(isSelected){
		getById("indexMaintain").disabled = false;
  		disableButtons(true,false,true);
  	}
	else{
	 	disableButtons(true,true,true);
 		getById("indexMaintain").disabled = true;
 	}
}

function disableGroupButtons(check) 
{
    getById("mainAdd").disabled=check;
}

function disableButtons(cancel, del, sub){
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true"){
		if(getById("prhiOperation").value == "UPDATE")
			disableButtons(false,false,false);
		else
			disableButtons(false,true,false);
	}else{
		disableButtons(true,true,true);
	}
	var page= getById("page").value;
	if(page == "ProductHierarchyGroupMaintenance")
		prhis1Operation_changed();
}


function onPrhis1ModelRowSelection(tableRow, isSelected)
{  
	if(isSelected){
  		getById("mainMaintain").disabled = false;
  	}
	else{
 	    getById("mainMaintain").disabled = true;
 	}
}

function onCancel(){
}

function onSubmit()
{	
	var page= getById("page").value;
	if(page == "ProductHierarchyMaintenance"){
		/**	
		 *	On submit the values for the disable dropdowns are lost .
		 *	So enable all the disabled dropdowns on submit
		 */
		if (getById("prhiOperation").value != "ADD") {
		 
		    if (getById("productCode") != null) {
                disableField("productCode", false)                    
            }
            
 			if (getById("prhiModelPlanCode") != null) {
                disableField("prhiModelPlanCode", false)                
            }
            
            if (getById("groupCode") != null) {
                disableField("groupCode", false)                
            }
            
            if (getById("PrhiModelProdOrGrpDsc") != null) {
                disableField("PrhiModelProdOrGrpDsc", false)                
            }
                       
            if (getById("detailGroupInd") != null) {
                disableField("detailGroupInd", false)         			
            }
	    } 
	}else{
		//On submit the values for the disable dropdowns are lost .
		//So enable all the disabled dropdowns on submit
	    if (getById("prhis1ProdGroup") != null) {
               disableField("prhis1ProdGroup", false)
    	} 
	}
}

function prhis1Operation_changed()
{
     if (getById("prhis1Operation") == null)
         return;
     var fieldValue = getById("prhis1Operation").value
     if (fieldValue == "UPDATE")
     {
         var obj = getById("prhis1ProdGroup");
         if (obj != null) {
         	disableField("prhis1ProdGroup", true)
            disableField("deletebutton", false)
         }
     }
	else {
		var obj = getById("prhis1ProdGroup");
	         if (obj != null) {
	             disableField("prhis1ProdGroup", false)
	             disableField("deletebutton", true)
	         }
     } 
}

function onBackToIndex(){
	getById("prhiModelProdOrGrpDsc").disabled=true;
}