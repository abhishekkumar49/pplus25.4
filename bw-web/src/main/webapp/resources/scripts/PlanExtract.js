function initCustom() {
	if (getById("operation") == null || trim(getById("operation").value) == "") {
		disableFields(true, true, true, true);
		var calendarButton = getById("creationDatePopupButton");
        if (calendarButton != null)
        	   calendarButton.style.visibility = "hidden"; 
        var terminationCalendarButton = getById("terminationDatePopupButton");
        if (terminationCalendarButton != null)
        		terminationCalendarButton.style.visibility = "hidden"; 
		disableStandardButtons(true, true, true);
	}
	else {
		if (getById("operation") != null && getById("operation").value == "new") {
			disableFields(false, false, false,false);
			disableStandardButtons(true, true, false);
		} else if (getById("operation") != null && getById("operation").value == "update") {
			disableFields(true, false, true,false);
			var calendarButton = getById("creationDatePopupButton");
	        if (calendarButton != null)
	        	   calendarButton.style.visibility = "hidden"; 
			disableStandardButtons(true, false, false);
		} 
	}
}

function enableButtons() {
	if(getById("fieldChangeInd").value == "true"){
		if (getById("operation").value == "update"){
			disableStandardButtons(false, false, false);
		}
		else if (getById("operation").value == "new"){
			disableStandardButtons(false, true, false);
		}
	}
}


function disableStandardButtons(sub , del, cancl) {
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}

function disableFields(extractId, extractName, creationDate, terminationDate) {
	
	disableField("extractId", extractId);
	disableField("extractName", extractName);
	disableField("creationDate", creationDate);
	disableField("terminationDate", terminationDate);
}
function onCancel() {
	
}