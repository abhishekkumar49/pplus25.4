/* Modifications: ENH1281 */

function initCustom() {
	if(getById("fromPlanProd").value == "Y") {
		disableButtons(true, true, true,true);
		disableFields(true, true, true, true,true, true, true, true);
		var calendarButton = getById("timingStartDatePopupButton");
        if (calendarButton != null)
        	   calendarButton.style.visibility = "hidden"; 
		var field = getById("roleRoleSelected");
		var selectedItem = field.options.length;
		for(var i=0;i<selectedItem;i++) {
			if(!field.options[i].selected) {
				field.options[i]= null;
				i--;
			} 
		}
	} else if(getById("fromPlanProd").value == "N" && getById("planType").value == "Y" ) {
			//disableFields(false, false, false, false,false, false, false, false);
			disableFields(false, false, false, false,false, false, false, true);
			var calendarButton = getById("timingStartDatePopupButton");
	        if (calendarButton != null)
	        	   calendarButton.style.visibility = "visible"; 
		} else if(getById("fromPlanProd").value == "N" && getById("planType").value == "N" ) {
			disableFields(false, false, false, false,false, false, false, true);
			var calendarButton = getById("timingStartDatePopupButton");
	        if (calendarButton != null)
	        	   calendarButton.style.visibility = "visible"; 
		}
}

function enableButtons() {
	if(getById("fieldChangeInd").value == "true"){
		disableButtons(false, true, false, false);
	} else {
		disableButtons(true, true, true,true);
	}
}

function disableButtons(sub , del, cancl,calcNextDate) {
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
	getById("calcNextDate").disabled = calcNextDate
}

function disableFields(timingTimingTypeValue, timingStartDate, timingTerminationDate, timingPeriodTypeValue,timingFrequencyValue,cumulativeFrequency,timingFrequencyFactor,roleRoleSelected) {
	
	disableField("timingTimingTypeValue", timingTimingTypeValue);
	disableField("timingStartDate", timingStartDate);
	disableField("timingTerminationDate", timingTerminationDate);
	disableField("timingPeriodTypeValue", timingPeriodTypeValue);
	disableField("timingFrequencyValue", timingFrequencyValue);
	disableField("cumulativeFrequency", cumulativeFrequency);
	disableField("timingFrequencyFactor", timingFrequencyFactor);
	disableField("roleRoleSelected",roleRoleSelected);
}

function onSubmit() {
}

function onCancel() {
}