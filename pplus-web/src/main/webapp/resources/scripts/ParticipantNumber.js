/* Modifications: ENH1319 */

function init() {
	getById("add").className = "buttonBig";

	if (getById("operation").value == "INQUIRY") {
		disableButtons(true, true, true);
		disableFields(true, true, true);
	} else if (getById("operation").value == "ADD") {
		disableButtons(false, false, false);
		disableFields(false, false, false);
	} else if (getById("operation").value == "UPDATE") {
		disableButtons(false, false, false);
		disableFields(true, true, false);
	}
}

function disableButtons(cancel, del, sub) {
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function disableFields(statCompanycode, extractType, partNo) {
	if (statCompanycode == true)
		disableField("statCompanycode", true)
	else
		disableField("statCompanycode", false)

	if (extractType == true)
		disableField("extractType", true)
	else
		disableField("extractType", false)

	if (partNo == true)
		disableField("partNumber", true)
	else
		disableField("partNumber", false)
}

function enableButton() {
	if (getById("fieldChangeInd").value == "true") {
		if (getById("operation").value == "UPDATE") {
			disableButtons(false, false, false);
		} else {
			disableButtons(false, true, false);
		}
	}
}

function enableFields() {
	if (getById("operation").value == "UPDATE") {
		disableField("statCompanycode", false);
		disableField("extractType", false);
	}
}