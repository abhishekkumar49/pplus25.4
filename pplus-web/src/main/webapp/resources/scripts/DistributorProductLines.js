
function init() {
	if (getById("operation") == null || getById("operation").value == "") {
		disableFields(true);
		disableButtons(true, true, true);
	}else if (getById("operation") != null	&& getById("operation").value == "ADD") {
		disableFields(false);
		disableButtons(false, true, false);
	}else if (getById("operation") != null	&& getById("operation").value == "UPDATE") {
		disableFields(true);
		disableButtons(false, false, true);
	}
}

function enableButton() {
	if(getById("fieldChangeInd").value == "true"){
		if (getById("operation").value == "UPDATE"){
			disableFields(true);
		}
		else if (getById("operation").value == "ADD"){
			disableFields(false);
			disableButtons(false, true, false);
		}
	}
}

function disableFields(productLine) {
	getById("productLine").disabled = productLine;
}

function disableButtons(cancel, del, sub) {
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}