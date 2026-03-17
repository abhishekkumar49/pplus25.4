/* Modifications: ENH1243 */

function initCustom() {
	if (getById("disableAll").value == "N") {
		getById("podRequest").disabled = false;
		disableButtons(false, true, true);
	} else {
		getById("podRequest").disabled = true;
		disableButtons(true, true, true);
	}
}

function onSubmit() {
	var podRequestAmt = getById("podRequest").value;
	var msg = "A POD Request will be submitted for $" + podRequestAmt + " – Are you sure?";
	if (confirm(msg) == true)
		return true;
	else
		return false;
}

function enableButton() {
	if (getById("disableAll").value == "N") {
		var podReqAmt = parseFloat(getById("podRequest").value);
		if (podReqAmt == 0) {
			disableButtons(true, true, false);
		} else {
			disableButtons(false, true, false);
		}
	}
}

function onCancel() {
}

function disableButtons(sub, del, cancl) {
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}
