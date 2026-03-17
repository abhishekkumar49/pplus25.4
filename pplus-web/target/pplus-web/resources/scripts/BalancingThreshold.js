
function initCustom() {
	getById("addBalancingThreshold").className="buttonBig";
	
	if (getById("operation") == null || getById("operation").value == "") {
		disableFields(true, true, true);
		disableButtons(true,true,true);
	}else if (getById("operation") != null
			&& getById("operation").value == "ADD") {
		disableFields(false, false, false);
		disableButtons(false,true,true);
	}else if (getById("operation") != null
			&& getById("operation").value == "UPDATE") {
		disableFields(true, false, false);
		disableButtons(false,false,true);
	}
}

function enableButton() {
	if(getById("fieldChangeInd").value == "true"){
		if (getById("operation").value == "UPDATE"){
			disableButtons(false, false,false);
		}
		else if (getById("operation").value == "ADD"){
			disableButtons(false, true, false);
		}
	}
}

function disableFields(processDte, processStepId, recordCount, regularAmount, reversalAmount) {
	getById("checkpointId").disabled = processDte;
	getById("countThreshold").disabled = processStepId;
	getById("amountThreshold").disabled = recordCount;
}

function disableButtons(cancel, del, sub) {
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function onSubmit() {
	getById("checkpointId").disabled = false;
}

function onDelete() {
	getById("checkpointId").disabled = false;
}