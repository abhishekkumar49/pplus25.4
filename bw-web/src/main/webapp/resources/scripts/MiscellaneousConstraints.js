/* Modifications: ENH1281 */

function initCustom() {
	if(getById("fromPlanProd").value == "Y") {
		disableStandardButtons(true, true, true);
		disableFields(true, true, true, true,true);
		var field = getById("statusConstraint");
		hideUnselectedValues(field);
		var field = getById("miscPremium");
		hideUnselectedValues(field);
		var field = getById("miscCommission");
		hideUnselectedValues(field);
	}		
	  else if(getById("fromPlanProd").value == "N" && getById("flowInd").value == "Y" ) {
		if(getById("planType").value == "surr" || getById("planType").value == "cvrg" || getById("planType").value == "fcvrg" || getById("planType").value == "ccvrg" ){
			disableFields(false, true, true, false,true);
		}	else if (getById("planType").value == "comp" || getById("planType").value == "sles"){
			disableFields(true, true, false, false,true);
		} else if (getById("planType").value == "fplcy" || getById("planType").value == "plcy"){
			disableFields(false, true, true, false,false);
		} else if (getById("planType").value == "prm" || getById("planType").value == "premg"){
			disableFields(false, false, true, false,true);
		}else if (getById("planType").value == "cppe"){
			disableFields(false, false, true, false,false);
		}
	} else if(getById("fromPlanProd").value == "N" && getById("flowInd").value == "N") {
			if(getById("planType").value == "surr" || getById("planType").value == "cvrg" || getById("planType").value == "fcvrg" || getById("planType").value == "ccvrg" || getById("planType").value == "plcy"){
				disableFields(false, true, true, true,true);
			} else if (getById("planType").value == "comp"){
				disableFields(true, true, false, true,true);
			} else if (getById("planType").value == "sles"){
				disableFields(true, true, true, true,true);
			} else if (getById("planType").value == "fplcy" ){
				disableFields(false, true, true, true,true);
			} else if (getById("planType").value == "usr" || getById("planType").value == "prm" || getById("planType").value == "cppe" || getById("planType").value == "premg"){
				disableFields(false, false, true, true,true);
			}
		}
}

function hideUnselectedValues (field){
	var selectedItemCount = field.options.length;
	var itr =0;
	var selectItemCounter =0;
	for(var i=0; i<selectedItemCount; i++) {
		if(field.options[i].selected) {
			selectItemCounter++;
		} 
	}
	var newSelectItemCount = selectedItemCount-selectItemCounter;
	for(var i=0; i<selectedItemCount; i++) {
		if(!field.options[i].selected) {
			field.options[i]= null;
			i--;
			itr++;
		} 
		if(itr == newSelectItemCount){
			break;
		}
	}
	field.size=field.length;
}

function preFillCalcMode() {
	disableCalcMode(true);
	if(getById("fieldChangeInd").value == "true"){
		if (getById("fromPlanProd").value == "N") {
			if (getById("bypassFieldBypassField").value == "none") {
				getById("bypassFieldBypassCalcMode").value = " ";
				disableCalcMode(true);
			} else if (getById("planType").value == "surr"
				|| getById("planType").value == "comp"
				|| getById("planType").value == "premg"
				|| getById("planType").value == "cppe"
				|| getById("planType").value == "plcy"
				||getById("planType").value == "sles"){
				getById("bypassFieldBypassCalcMode").value = "incremental";
				disableCalcMode(false);
			} else if (getById("planType").value == "prm") {
				getById("bypassFieldBypassCalcMode").value = "incremental";
				disableCalcMode(true);
			} else {
				getById("bypassFieldBypassCalcMode").value = "snapshot";
				disableCalcMode(false);
			}
			enableButtons();
		}
	} else {
		if (getById("bypassFieldBypassField").value == "none") {
			getById("bypassFieldBypassCalcMode").value = " ";
			disableCalcMode(true);
		}
	}
}

function enableButtons() {
	if(getById("fieldChangeInd").value == "true") {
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

function disableFields(statusConstraint, miscPremium, miscCommission, bypassFieldBypassField,bypassFieldBypassCalcMode) {
	disableField("statusConstraint", statusConstraint);
	disableField("miscPremium", miscPremium);
	disableField("miscCommission", miscCommission);
	disableField("bypassFieldBypassField", bypassFieldBypassField);
	disableField("bypassFieldBypassCalcMode", bypassFieldBypassCalcMode);
}

function disableCalcMode(bypassFieldBypassCalcMode){
	disableField("bypassFieldBypassCalcMode", bypassFieldBypassCalcMode);
}

function onSubmit() {
}

function onCancel() {
}