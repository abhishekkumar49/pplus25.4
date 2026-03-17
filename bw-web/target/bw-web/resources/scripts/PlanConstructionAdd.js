
function initCustom() {
	disableStandardButtons(true, true, true);
	getById("planResultsPlanReverseSearch").disabled = true;
	disableReverseSearch(true);
}	
	
function enableButtons() {
	if(getById("fieldChangeInd").value == "true"){
		disableStandardButtons(false, true, false);
	} else {
		disableStandardButtons(true, true, true);
	}
}

function disableStandardButtons(sub , del, cancl) {
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}

function disable(planResultsPlanTypeValue) {
	if (getById("planResultsPlanTypeValue").value == "premg" || getById("planResultsPlanTypeValue").value == "prm"){
		enableButtons();
		getById("planResultsFlowBasedPlan").disabled = false;
		getById("planResultsPlanReverseSearch").disabled = true;
		if(getById("planResultsFlowBasedPlan").checked){
			disableReverseSearch(true);
		}
	} else if (getById("planResultsPlanTypeValue").value == "usr"){
		enableButtons();
		getById("fieldChangeInd").value ="true";	
		getById("planResultsFlowBasedPlan").disabled = true;
		getById("planResultsPlanReverseSearch").disabled = true;
		clearCheckBoxValue();
		} else {
			if(getById("fieldChangeInd").value == "true"){
				enableButtons();
				getById("planResultsFlowBasedPlan").disabled = false;
				getById("planResultsPlanReverseSearch").disabled = true;
				clearCheckBoxValue();
			}
		} 	
}

function disableReverseSearch(planResultsFlowBasedPlan) {
	if(getById("planResultsFlowBasedPlan").checked) {
		if(getById("planResultsPlanTypeValue").value == "premg" || getById("planResultsPlanTypeValue").value == "prm" ) {	
			getById("planResultsPlanReverseSearch").disabled = false; 
		}  
	} else {
		if(getById("planResultsPlanTypeValue").value == "premg" || getById("planResultsPlanTypeValue").value == "prm" ) {
			getById("planResultsPlanReverseSearch").checked = false;
			getById("planResultsPlanReverseSearch").disabled = true; 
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
function onSubmit() {
	getById("fieldChangeInd").value ="false";
}
