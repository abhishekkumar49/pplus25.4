
function initCustom() {
	if (getById("operation") == null || getById("operation").value == "") {
		disableFields(true, true);
		disableButtons(true,true,true);
	}else if (getById("operation") != null
			&& getById("operation").value == "ADD") {
		disableFields(false, false);
		disableButtons(false,true,true);
	}else if (getById("operation") != null
			&& getById("operation").value == "UPDATE") {
		disableFields(true, false);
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

function disableFields(producerType, hierarchyLevel) {
	getById("producerType").disabled = producerType;
	getById("hierarchyLevel").disabled = hierarchyLevel;
}

function disableButtons(cancel, del, sub) {
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}




