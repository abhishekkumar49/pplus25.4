//ENH1280
function initCustom() {
	getById("addStateRecord").className = "buttonBig";
	if (getById("operations") == null || getById("operations").value == "") {
		disableFields(true, true, true, true);
		disableButtons(true, true, true);
	} else if (getById("operations") != null && getById("operations").value == "ADD") {
		disableFields(false, false, false, true);
		disableButtons(false, true, true);
	} else if (getById("operations") != null && getById("operations").value == "UPDATE") {
		disableFields(true, false, false, false);
		getById("stateCodes").value = getById("stateDisabling").value;
		disableButtons(false, false, true);
		if (getById("stateExemptIndicator").checked) {
			getById("overridePercent").disabled = true;
			getById("exemptionTermination").disabled = false;
		} else {
			getById("overridePercent").disabled = false;
			getById("exemptionTermination").disabled = true;
		}
	}
}

function enableButton() {
	if (getById("fieldChangeInd").value == "true") {
		if (getById("operations").value == "UPDATE") {
			disableButtons(false, false, false);
		} else if (getById("operations").value == "ADD") {
			disableButtons(false, true, false);
		}
	}
}

function onCheckboxSelect() {
	if (getById("fieldChangeInd").value == "true") {
		if (getById("stateExemptIndicator").checked) {
			getById("overridePercent").disabled = true;
			getById("overridePercent").value = "";
			getById("exemptionTermination").disabled = false;
		} else {
			getById("overridePercent").disabled = false;
			getById("exemptionTermination").disabled = true;
			getById("exemptionTermination").value = null;
		}
	}
}

function disableButtons(cancel, del, sub) {
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function disableFields(stateCodes, stateExemptIndicator, overridePercent,
		exemptionTermination) {
	getById("stateCodes").disabled = stateCodes;
	getById("stateExemptIndicator").disabled = stateExemptIndicator;
	getById("overridePercent").disabled = overridePercent;
	getById("exemptionTermination").disabled = exemptionTermination;
}

function addStateRecordClick() {
	disableFields(false, false, false, false);
}
