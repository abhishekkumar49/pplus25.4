/* Modifications: ENH1273, PPLUSDEV-5873, PPLUSDEV-6284, PPLUSDEV-6433, PPLUSDEV-6935 , PPLUSDEV-6971, PPLUSDEV-6966, PPLUSDEV-7745 */

var processAsStatus = null;
function initCustom()
{
	getById("processAs").disabled = true;
	if (getById("validationErrorsProcessAction").value == "CS") {
		getById('Submit').click();
		return;
	} 
	
	disableField("reverseEvent", true);
	disableField("displayOrigProducers", true);
	disableButtons(true,true,true);
	getById("processAs").disabled = false;
	
	if (getById("revFileCode").innerHTML == "R")
		getById("reverseEvent").checked = true;
	
	if (getById("revFileCode").innerHTML == "R" || getById("revFileCode").innerHTML == "S")
		getById("reverseEvent").disabled = true;
	
	if(getById("requestedFrom").value == "DataCollect"){
		disableField("displayOrigProducers", false);
		getById("deletebutton").disabled = false;
		if(getById("displayOrigProducers").checked == true)
			{
				getById("removeProducer").disabled = true;
				getById("addProducer").disabled = true;
				getById("refresh").disabled = true;
				disableButtons(true,true,true);
				getById("processAs").disabled = true;
			}
		
	}
	

		if (getById("requestedFrom").value == "History") {
		disableFeildsForHistory();
	}

	if (getById("operation").value == "INQUIRY") {
		if (getById("afterDeleteInd").value == "true") {
			getById("removeProducer").disabled = true;
			getById("addProducer").disabled = true;
			getById("refresh").disabled = true;
			getById("processAs").disabled = true;
			getById("agentId").disabled = true;
			getById("commissionRateOr").disabled = true;
			getById("agentProfile").disabled = true;
			getById("tableEntryOr").disabled = true;
			disableField("effDate", true);
			getById("displayOrigProducers").disabled = true;
			if (isRowSelected('PolicyHierarchyRecordsPolicyHierarchy')) {
				getById("removeProducer").disabled = true;
				getById("addProducer").disabled = true;
				getById("refresh").disabled = true;
				getById("agentId").disabled = true;
				getById("commissionRateOr").disabled = true;
				getById("agentProfile").disabled = true;
				getById("tableEntryOr").disabled = true;
				disableField("effDate", true);
				getById("displayOrigProducers").disabled = true;
			}
		} else {
			disableField("agentId", true);
			disableField("commissionRateOr", true);
			disableField("agentProfile", true);
			disableField("tableEntryOr", true);
			getById("addProducer").disabled = false;
			getById("removeProducer").disabled = true;
			getById("refresh").disabled = true;
			
			if (getById("reverseEvent").checked) {
				disableField("effDate", true);
				getById("addProducer").disabled = true;
			} else {
				disableField("effDate", false);
				getById("addProducer").disabled = false;
			}	
			if (getById("requestedFrom").value == "DataCollect") {
			} else {
				disableButtons(true, true, true);
				getById("processAs").disabled = true;
			}
		}

	}
	
	if(getById("operation").value == "ADD"){
		disableField("effDate", false);
		disableField("agentId", false);
		disableField("commissionRateOr", false);
		disableField("agentProfile", false);
		disableField("tableEntryOr", false);
		getById("addProducer").disabled = false;
		getById("removeProducer").disabled = true;
		if(getById("removeOperation").value=="yes")
		{
			getById("refresh").disabled = true;
			getById("removeOperation").value="no";
			disableField("agentId", true);
			disableField("commissionRateOr", true);
			disableField("agentProfile", true);
			disableField("tableEntryOr", true);
		}
		else
		getById("refresh").disabled = false;
		
		if(getById("refreshOperation").value=="yes")
		{
			
			getById("refreshOperation").value="no";
			getById("refresh").disabled = true;
			disableField("agentId", true);
			disableField("commissionRateOr", true);
			disableField("agentProfile", true);
			disableField("tableEntryOr", true);
		}
		
		disableButtons(true,true,true);
		getById("processAs").disabled = true;
	}

	if (getById("operation").value == "UPDATE") {
		if (getById("afterDeleteInd").value == "true") {
			getById("removeProducer").disabled = true;
			getById("addProducer").disabled = true;
			getById("refresh").disabled = true;
			getById("processAs").disabled = true;
			getById("agentId").disabled = true;
			getById("commissionRateOr").disabled = true;
			getById("agentProfile").disabled = true;
			getById("tableEntryOr").disabled = true;
			disableField("effDate", true);
			getById("displayOrigProducers").disabled = true;
			getById("reverseEvent").disabled = true;
			if (isRowSelected('PolicyHierarchyRecordsPolicyHierarchy')) {
				getById("removeProducer").disabled = true;
				getById("addProducer").disabled = true;
				getById("refresh").disabled = true;
				getById("agentId").disabled = true;
				getById("commissionRateOr").disabled = true;
				getById("agentProfile").disabled = true;
				getById("tableEntryOr").disabled = true;
				disableField("effDate", true);
				getById("displayOrigProducers").disabled = true;
				getById("reverseEvent").disabled = true;
			}
		} else {
			disableField("effDate", false);
			// /////////////////////////////disabled it
			disableField("agentId", false);
			disableField("commissionRateOr", false);
			disableField("agentProfile", false);
			disableField("tableEntryOr", false);
			// ////////////////////////////////
			getById("addProducer").disabled = false;
			getById("removeProducer").disabled = false;
			getById("refresh").disabled = false;

			disableButtons(true, true, true);
			getById("processAs").disabled = true;
		}
	}
	
	if(getById("operation").value == "ADD"){
		if(getById("errorMsg").value == "yes"){
			getById("submitbutton").disabled = true;
			getById("processAs").disabled = true;
		}else{
			getById("submitbutton").disabled = false;
			getById("processAs").disabled = false;
		}
			
		}
	if(processAsStatus == false){
		enableProcessTag(false);
	}
}

function disableButtons(cancel, del, sub)
{
	
	// Always allow a transaction in Pending Events to be deleted.
	if (getById("requestedFrom").value == "DataCollect")
		del = false;

	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
	
}


function checkField(field)
{
	
	if(field.value != null)
	{
		var y=Number(field.value);
		if(y>0 && y<=100)
		{
			var x = y.toFixed(2);		
			field.value = x;
		}
		else
		{
			alert("Please Enter a numeric value less than 100.0")
		}
	}	
}	

function disableFeildsForHistory()
{		
	if(getById("requestedFrom").value == "History")
		{
			disableField("reverseEvent", false);
			disableField("displayOrigProducers", false);
			disableField("effDate", true);
			disableField("agentId", true);
			disableField("commissionRateOr", true);
			disableField("agentProfile", true);
			disableField("tableEntryOr", true);
			getById("addProducer").disabled = true;
			getById("removeProducer").disabled = true;
			getById("refresh").disabled = true;
			if(getById("reverseEvent").checked){
				disableButtons(true,true,false);
				getById("processAs").disabled = false;
			}else{
				disableButtons(true, true, true);
				getById("processAs").disabled = true;
			}	
				
		}
}

function enableButton()
{
	if(getById("fieldChangeInd")!= null && getById("fieldChangeInd").value == "true"){
			getById("cancelbutton").disabled = false;
			getById("submitbutton").disabled= false;
			getById("processAs").disabled = false;
			if(getById("requestedFrom").value == "DataCollect")
			{
				getById("submitbutton").disabled= false;
				getById("processAs").disabled = false;
			}
	}
}

function enableSubButton()
{
	if(getById("fieldChangeInd")!= null && getById("fieldChangeInd").value == "true"){
			{
				getById("submitbutton").disabled= false;
				getById("processAs").disabled = false;
			}
	}
}

function producerAdd()
{
	getById("refresh").disabled = false;
	add="yes";	
}

function isValidationErrorsWarningMessageModalDialogRendered() {
	if (getById("isValidationErrorsWarningMessageDialogVisible").value == "true") {
		getById("processAs").disabled = false;
		getById("submitbutton").disabled = false;
		processAsStatus = false;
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

function isValidationErrorsMessageModalDialogRendered() {
	if (getById("isValidationErrorsMessageDialogVisible").value == "true") {
		getById("processAs").disabled = false;
		getById("submitbutton").disabled = false;
		processAsStatus = false;
		return true;
	}else{
		return false;
	}
}

function prepareValidationErrorsMessageModalDialogControls() {
	var errMessage = getById("validationErrorsMessageModalDialogForm:errorMessageLabel").innerText;
	getById("validationErrorsMessageModalDialogForm:errorMessageLabel").innerText = errMessage.replace(":", "");
}

function onValidationErrorsMessageModalDialogClose() {
}

function onValidationErrorsMessageModalDialogSubmit() {
}

function isValidationWarningErrorRecordsModalDialogRendered() {
	if (getById("isValidationWarningErrorRecordsDialogVisible").value == "true") {
		getById("processAs").disabled = false;
		getById("submitbutton").disabled = false;
		processAsStatus = false;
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
//-----------------
function isRealTimeValidationErrorsWarningMessageModalDialogRendered() {
	if (getById("isRealtimeValidationErrorsWarningMessageDialogVisible").value == "true") {
		getById("processAs").disabled = false;
		getById("submitbutton").disabled = false;
		processAsStatus = false;
		return true;
	} else {
		return false;
	}
}

function prepareRealTimeValidationErrorsWarningMessageModalDialogControls() {
	var warningMessage = getById("realTimeValidationErrorsWarningMessageModalDialogForm:realTimewarningMsgLabel").innerText;
	getById("realTimeValidationErrorsWarningMessageModalDialogForm:realTimewarningMsgLabel").innerText = warningMessage.replace(":", ".");
}

function onRealTimeValidationErrorsWarningMessageModalDialogClose() {
}

function onRealTimeValidationErrorsWarningMessageModalDialogSubmit() {
}
function isRealTimeValidationWarningMessageModalDialogRendered() {
	if (getById("isRealtimeValidationWarningMessageDialogVisible").value == "true") {
		getById("processAs").disabled = false;
		getById("submitbutton").disabled = false;
		processAsStatus = false;
		return true;
	} else {
		return false;
	}
}
function prepareRealTimeValidationWarningMessageModalDialogControls() {
	var warningMessage = getById("realTimeValidationWarningMessageModalDialogForm:realTimeErrwarningMsgLabel").innerText;
	getById("realTimeValidationWarningMessageModalDialogForm:realTimeErrwarningMsgLabel").innerText = warningMessage.replace(":", ".");
}
function onRealTimeValidationWarningMessageModalDialogClose() {
}
function onRealTimeValidationWarningMessageModalDialogSubmit() {
}
function enableProcessTag(key){
	getById("processAs").disabled = key;
	getById("submitbutton").disabled = key;
}