/* Modifications: PPREL14-859, ENH1273, ENH1292, PPLUSDEV-6391, PPLUSDEV-6931, PPLUSDEV-6935, PPLUSDEV-6974, PPLUSDEV-6987 , ENH1292 */

function initCustom() {

	if (getById("afterDeleteInd").value == "true") {
		disableFields(true);
		getById("getProfileBtn").disabled = true;
		getById("processAs").disabled = true;
	}
	if (getById("validationErrorsProcessAction").value == "CS") {
		getById('Submit').click();
		return;
	}
	enableButton();
	getById("processAs").disabled = true;
	if (getById("operation").value == "UPDATE")
		disableButtons(true, false, true);
	getById("reversalCode").disabled = true;
	if (getById("agentChangeTransactionReversalCode").innerHTML == "R")
		getById("reversalCode").checked = true;
}

function onSubmit() {
	getById("reversalCode").disabled = false;
	disableFields(false);
}

function disableFields(disabled) {
	disableField("agentChangeTransactionEffectiveDate", disabled);
	disableField("agentChangeTransactionAgentChangeTransactionTransactionInformationNewAgentId", disabled);
	disableField("agentChangeTransactionAgentChangeTransactionTransactionInformationNewAgentProfile", disabled);
	disableField("agentChangeTransactionAgentChangeTransactionTransactionInformationNewAgentHierarchyLevel", disabled);
}

function onDelete() {


}

function disableButtons(cancel, del, sub) {
	// Always allow a transaction in Pending Events to be deleted.
	if (getById("operation").value == "UPDATE")
		del = false;
	
	if(getById("cancelbutton")!=null) {getById("cancelbutton").disabled = cancel;}
	if(getById("deletebutton")!=null) {getById("deletebutton").disabled = del;}
	if(getById("submitbutton")!=null) {getById("submitbutton").disabled = sub;}
}

function enableButton()
{
	if(getById("fieldChangeInd")!=null && getById("fieldChangeInd").value == "true")
	{
		if(getById("operation")!=null && getById("operation").value == "UPDATE")
		{
			if(getById("requestedFromHistory").value == "true")
			{
				getById("reversalCode").disabled = false;
				disableFields(true);
				getById("getProfileBtn").disabled = true;
				if(getById("reversalCode").checked){
					disableButtons(true,true,false);
					getById("processAs").disabled = false;
				}
				else{
					disableButtons(true, true, true);
					getById("processAs").disabled = true;
				}
			}
 			else {

				disableButtons(false, false, false);
				getById("processAs").disabled = false;
			}
		}
 		else {

			disableButtons(false, false, false);
			getById("processAs").disabled = false;
		}	
	}
 	else if (getById("operation") != null && getById("operation").value == "UPDATE") {
		if (getById("requestedFromHistory").value == "true") {
			getById("reversalCode").disabled = false;
			disableFields(true);
			getById("getProfileBtn").disabled = true;

			if (getById("reversalCode").checked){
				disableButtons(true, true, false);
				getById("processAs").disabled = false;
			}
			else{
				disableButtons(true, true, true);
				getById("processAs").disabled = true;
			}
		} else {
			disableButtons(false, false, true);
			getById("processAs").disabled = false;
		}
	}
  	else {

		disableButtons(true, true, true);
		getById("processAs").disabled = true;
	}
}

function isValidationErrorsWarningMessageModalDialogRendered() {
	if (getById("isValidationErrorsWarningMessageDialogVisible").value == "true") {
		return true;
	} else {
		return false;
	}
}

function prepareValidationErrorsWarningMessageModalDialogControls() {
	var warningMessage = getById("validationErrorsWarningMessageModalDialogForm:warningMsgLabel").innerText;
	getById("validationErrorsWarningMessageModalDialogForm:warningMsgLabel").innerText = warningMessage.replace(":", ".");
}

function onValidationErrorsWarningMessageModalDialogClose() {

}

function onValidationErrorsWarningMessageModalDialogSubmit() {

}

function isValidationErrorsWarningMessageRealTimeModalDialogRendered() {
	if (getById("isValidationErrorsWarningMessageRealTimeDialogVisible").value == "true") {
		return true;
	} else {
		return false;
	}
}

function prepareValidationErrorsWarningMessageRealTimeModalDialogControls() {
	var warningMessageRealTime = getById("validationErrorsWarningMessageRealTimeModalDialogForm:warningMsgRealTimeLabel").innerText;
	getById("validationErrorsWarningMessageRealTimeModalDialogForm:warningMsgRealTimeLabel").innerText = warningMessageRealTime.replace(":", ".");
}

function onValidationErrorsWarningMessageRealTimeModalDialogClose() {

}

function onValidationErrorsWarningMessageRealTimeModalDialogSubmit() {

}

function isValidationErrorsMessageModalDialogRendered() {
	if (getById("isValidationErrorsMessageDialogVisible").value == "true") {
		return true;
	} else {
		return false;
	}
}

function prepareValidationErrorsMessageModalDialogControls() {
	var errMessage = getById("validationErrorsMessageModalDialogForm:errorMsgLabel").innerText;
	getById("validationErrorsMessageModalDialogForm:errorMsgLabel").innerText = errMessage.replace(":", "");
}

function onValidationErrorsMessageModalDialogClose() {

}

function onValidationErrorsMessageModalDialogSubmit() {

}

function isValidationWarningErrorRecordsModalDialogRendered() {
	if (getById("isValidationWarningErrorRecordsDialogVisible").value == "true") {
		return true;
	} else {
		return false;
	}
}

function prepareValidationWarningErrorRecordsModalDialogControls() {
}

function onValidationWarningErrorRecordsModalDialogClose() {

}

function onValidationWarningErrorRecordsModalDialogSubmit() {

}


function isValidationErrorsMessageForRealTimeModalDialogRendered() {
	if (getById("isValidationErrorsMessageForRealTimeDialogVisible").value == "true") {
		return true;
	} else {
		return false;
	}
}

function prepareValidationErrorsMessageForRealTimeModalDialogControls() {
	var errorMessageForRealTime = getById("validationErrorsMessageForRealTimeModalDialogForm:errorMsgForRealTimeLabel").innerText;
	getById("validationErrorsMessageForRealTimeModalDialogForm:errorMsgForRealTimeLabel").innerText = errorMessageForRealTime.replace(":", ".");
	
}

function onValidationErrorsMessageForRealTimeModalDialogClose() {

}

function onValidationErrorsMessageForRealTimeModalDialogSubmit() {

}

