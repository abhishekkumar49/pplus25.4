function initCustom() {
	disableStandardButtons(true, true, false);
	disableField("duration", true);
}

function disableStandardButtons(sub, del, cancl) {
	getById("submitbutton").disabled = sub;
	getById("deletebutton").disabled = del;
	getById("cancelbutton").disabled = cancl;
}

function enableButton() {
	if (getById("fieldChangeInd").value == "true") {
		disableStandardButtons(false, true, false);
	}
}

function onPaymentCheck() {
	if (getById("payments").checked == true) {
		disableField("duration", false);
	} else {
		disableField("duration", true);
		getById("duration").value = 0;
	}
}
