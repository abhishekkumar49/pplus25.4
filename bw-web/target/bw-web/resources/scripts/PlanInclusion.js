function initCustom() {
	disableButtons(true, true);
	controlSubmit();
}

function enableButtons() {
	if(getById("fieldChangeInd").value == "true"){
		disableButtons(true, false);
	} else {
		disableButtons(true, true);
		
	}
	
}
function disableButtons(del, cancl) {
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}
function generationChanged () {
	if(getById("fieldChangeInd").value == "true")
		getById("submitbutton").disabled = false;
}

function controlSubmit() {
	getById("cancelbutton").disabled = false;
	if (getById("submitBtnDisabled").value == "true") {
		getById("submitbutton").disabled = true;
	} else {
		getById("submitbutton").disabled = false;
	}
}


