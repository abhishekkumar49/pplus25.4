/* Modifications: PPREL14-949 */

function initCustom() {
	if (getById("operation") == null || getById("operation").value == "") {
		disableFields(true, true, true, true, true);
		disableButtons(true,true,true);
	}else if (getById("operation") != null
			&& getById("operation").value == "ADD") {
		disableFields(false, false, false, false, false);
		disableButtons(false,true,true);
	}else if (getById("operation") != null
			&& getById("operation").value == "UPDATE") {
		disableFields(true, true, false, false, false);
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
	getById("processDte").disabled = processDte;
	getById("processFileId").disabled = processStepId;
	getById("recordCount").disabled = recordCount;
	getById("regularAmount").disabled = regularAmount;
	getById("reversalAmount").disabled = reversalAmount;
}

function disableButtons(cancel, del, sub) {
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function onSubmit() {
	getById("processFileId").disabled = false;
}

function onDelete() {
	getById("processFileId").disabled = false;
}