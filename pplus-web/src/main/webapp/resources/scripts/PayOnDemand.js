/* Modifications: ENH1243, PPLUS-1486 */

function initCustom() {
	if (getById("disableAll").value == "N") {
		disableFields(false);
		if (getById("payOnDemandRecordNetPodAvail").innerHTML == "0.00")
			disableButton(true, true, false, false);
		else
			disableButton(false, true, false, false);
	} else {
		disableFields(true);
		disableButton(true, true, true, true);
	}
}

function onSubmit() {
	var netPodAvailValue = getById("payOnDemandRecordNetPodAvail").innerHTML;
	var msg = "A POD Request will be submitted for $" + netPodAvailValue + " – Are you sure?";
	if (confirm(msg) == true)
		return true;
	else
		return false;
}

function onCancel() {
}

function disableButton(sub, del, cancl, recalculate) {
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
	getById("recalculate").disabled = recalculate ;
}

function disableFields(option) {
	getById("payOnDemandRecordPodPctAllowed").disabled = option ;
	getById("payOnDemandRecordMinimumPodAmt").disabled = option ;
	getById("payOnDemandRecordMaximumPodAmt").disabled = option ;
}