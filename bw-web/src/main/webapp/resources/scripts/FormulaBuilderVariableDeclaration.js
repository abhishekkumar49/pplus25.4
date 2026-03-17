function initCustom() {
	getById("mainform:save").disabled = true;
	getById("mainform:revert").disabled = true;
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

function onTypechange() {
	var fieldValue = getById("formulaVariableDataType").value;
    if (fieldValue == "date" || fieldValue == "s_real" ||fieldValue == "real" ||fieldValue == "s_integer" || fieldValue == "integer") {
     	disableMinMaxValues(false,false);
     } else {
       	disableMinMaxValues(true,true);
	  }
    enableButtons();
}

function disableMinMaxValues(min,max) {
	disableField("minValue", min);
	disableField("maxValue", max);
}
