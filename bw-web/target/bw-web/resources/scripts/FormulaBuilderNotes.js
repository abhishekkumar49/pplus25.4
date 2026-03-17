function initCustom() {
	if (getById("operation") == null || trim(getById("operation").value) == "") {
		disableFields(true);
		disableStandardButtons(true, true);
	} else {
		disableFields(false);
		disableStandardButtons(false, false);
	}
}

function enableButtons() {
	if (getById("fieldChangeInd").value == "true")
		disableStandardButtons(false, false);
	else 
		disableStandardButtons(true, true);
}

function disableStandardButtons(save , cancel) {
	getById("save").disabled = save ;
	getById("cancel").disabled = cancel ;
}

function disableFields(detail) {
	disableField("detail", detail);
}
