/* Modifications: ENH1220P, ENH1281 */

function initCustom() {
	var planType = getById("planResultsPlanTypeValue").value;
	if(getById("fromPlanProd").value == "Y") {
		//getById("getHistory").disabled = true;
		disableStandardButtons(true, true, true);
		disableFields(true, true,true,true,true,true,true,true);		
		getById("mainform:planResultsHistoryDatecomboboxButton").style.display = "none";			
		var calendarButton = getById("planResultsPlanStartDatePopupButton");
        if (calendarButton != null)
        	   calendarButton.style.visibility = "hidden"; 
        var calendarButton1 = getById("planResultsPlanEndDatePopupButton");
        if (calendarButton1 != null)
        	   calendarButton1.style.visibility = "hidden";   
    	getById("getFormula").disabled = true;
    	getById("createFormula").disabled = true;
	} else if(getById("fromPlanProd").value == "N" && getById("fieldChangeInd").value == "false") {
		disable(planType);
		disableReverseSearch(true);
		var calendarButton = getById("planResultsPlanStartDatePopupButton");
	    if (calendarButton != null)
	    	calendarButton.style.visibility = "hidden"; 
	} else if(getById("fromPlanProd").value == "N" && getById("fieldChangeInd").value == "true") {
		disable(planType);
		disableReverseSearch(true);
		var calendarButton = getById("planResultsPlanStartDatePopupButton");
	    if (calendarButton != null)
	    	calendarButton.style.visibility = "hidden"; 
	}
}	
	
function enableButtons() {
	if(getById("fromPlanProd").value == "N") {
		if(getById("fieldChangeInd").value == "true"){
			disableStandardButtons(false, true, false);
		} else {
			disableStandardButtons(true, true, true);
		}
	}
}

function disableStandardButtons(sub , del, cancl) {
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}

function disableFields(planResultsPlanName, planResultsPlanTypeValue, planResultsFlowBasedPlan,planResultsPlanReverseSearch,planResultsPlanEndDate,planResultsHistoryDate,planResultsBatchInd,bonus) {
	disableField("planResultsPlanName", planResultsPlanName);
	disableField("planResultsPlanTypeValue", planResultsPlanTypeValue);
	disableField("planResultsFlowBasedPlan", planResultsFlowBasedPlan);
	disableField("planResultsPlanReverseSearch",planResultsPlanReverseSearch);	
	disableField("planResultsPlanEndDate",planResultsPlanEndDate);
	disableField("planResultsBatchInd",planResultsBatchInd);
	disableField("bonus",bonus);
	disableField("planResultsHistoryDatecomboboxField", planResultsHistoryDate);	
}

function disable(planResultsPlanTypeValue) {
	if(getById("fromPlanProd").value == "N") {
		disableStandardButtons(false, true, false);
		if (getById("planResultsPlanTypeValue").value == "premg" || getById("planResultsPlanTypeValue").value == "prm"){	
			if(getById("fieldChangeInd").value == "true"){	
				clearCheckBoxValue();
			}
			disableFields(false, false, false,true,false,false,false,false);
			if(getById("planResultsFlowBasedPlan").checked){
				disableFields(false, false, false,false,false,false,false,false);
			}
		} else if (getById("planResultsPlanTypeValue").value == "usr"){
				clearCheckBoxValue();
				disableFields(false, false, true,true,false,false,false,false);
		}else {
				if(getById("fieldChangeInd").value == "true"){	
					clearCheckBoxValue();
				}
				disableFields(false, false, false,true,false,false,false,false);
			}	
	}
}

function disableReverseSearch(planResultsFlowBasedPlan) {
	if(getById("fromPlanProd").value == "N") {
		disableStandardButtons(false, true, false);
		if(getById("planResultsFlowBasedPlan").checked) {
			if(getById("planResultsPlanTypeValue").value == "premg" || getById("planResultsPlanTypeValue").value == "prm" ){	
				disableFields(false, false, false,false,false,false,false,false);
			}  
		} else {
			if(getById("planResultsPlanTypeValue").value == "premg" || getById("planResultsPlanTypeValue").value == "prm" ){	
				getById("planResultsPlanReverseSearch").checked = false;
				disableFields(false, false, false,true,false,false,false,false);
			}
		}
	}
}

function clearCheckBoxValue() {
	if(getById("planResultsFlowBasedPlan").checked){
		getById("planResultsFlowBasedPlan").checked = false;
	}
	if(getById("planResultsPlanReverseSearch").checked){
		getById("planResultsPlanReverseSearch").checked = false;
	}
}