function initCustom() {
	getById("mainform:save").disabled = true;
	getById("mainform:revert").disabled = true;
	if(getById("noChangeInd").value == "Y")
		setFieldChange(false);	
}


function variableSelected() {
	if(getById("formulaVariableDataId").value == "") {
		return true;
	} else
		return false;
}

function enableButtons() {
	if(getById("fieldChangeInd").value == "true"){
		getById("mainform:save").disabled = false;
		getById("mainform:revert").disabled = false;
	} else {
		getById("mainform:save").disabled = true;
		getById("mainform:revert").disabled = true;
	}
}


