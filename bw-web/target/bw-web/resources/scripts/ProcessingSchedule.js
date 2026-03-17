/* Modifications: ENH1220P */

function initCustom() {
	if(getById("fromPlanProd").value == "Y") {
		disableStandardButtons(true, true, true,true);
		disableFields(true, true, true, true, true, true, true);
		var calendarButton = getById("planResultsTimingPlanStartDatePopupButton");
        if (calendarButton != null)
        	   calendarButton.style.visibility = "hidden"; 
	} else if(getById("fromPlanProd").value == "N") {
		disableStandardButtons(true, true, true,true);
		if(getById("planResultsOutputTrx").value == "cajx_trx" || getById("planResultsOutputTrx").value == "cajxd_trx"){
			disableFields(false, false, false, true, false,false,false);
		} else {
			disableFields(false, false, false, true, false,false,true);
		}	
		var calendarButton = getById("planResultsTimingPlanStartDatePopupButton");
        if (calendarButton != null)
        	   calendarButton.style.visibility = "visible"; 
	}
}	
	
function enableButtons() {
	if(getById("fromPlanProd").value == "N") {
		if(getById("fieldChangeInd").value == "true"){
			disableStandardButtons(false, true, false,false);
		} else {
			disableStandardButtons(true, true, true,true);
		}
	}
}

function disableStandardButtons(sub , del, cancl ,calcNextDate) {
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
	if (getById("calcNextDate") != null)
		getById("calcNextDate").disabled = calcNextDate ; 
}

function disableFields(planResultsTimingPeriodTypeValue,planResultsTimingFrequencyValue, planResultsTimingPlanStartDate, planResultsTimingTerminationDate, planResultsTimingFrequencyFactor,planResultsOutputTrx,planResultsAccountNumber) {
	disableField("planResultsTimingPeriodTypeValue", planResultsTimingPeriodTypeValue);
	disableField("planResultsTimingFrequencyValue", planResultsTimingFrequencyValue);
	disableField("planResultsTimingPlanStartDate", planResultsTimingPlanStartDate);
	disableField("planResultsTimingTerminationDate", planResultsTimingTerminationDate);
	disableField("planResultsTimingFrequencyFactor", planResultsTimingFrequencyFactor);
	disableField("planResultsOutputTrx",planResultsOutputTrx);	
	disableField("planResultsAccountNumber",planResultsAccountNumber);
}

function disable(planResultsOutputTrx) {
	if(getById("fromPlanProd").value == "N") {
		if (getById("planResultsOutputTrx").value == "cajx_trx" || getById("planResultsOutputTrx").value == "cajxd_trx"){
			disableFields(false, false, false, true, false,false,false);
			} else {
				getById("planResultsAccountNumber").value = "";
				disableFields(false, false, false, true, false,false,true);
			}	
		disableCalcNextDate();
	}
}

function disableCalcNextDate(){
		if(getById("fieldChangeInd").value == "true")
			disableStandardButtons(false, true, false, false);
		else
			disableStandardButtons(true, true, true,true);
}