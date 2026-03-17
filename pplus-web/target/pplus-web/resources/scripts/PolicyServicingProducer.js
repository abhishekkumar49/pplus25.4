// Modifications: ENH1259, ENH1289, ENH1341

function initCustom(){

	getById("addServicingProducer").className="buttonBig";
	getById("verifyProducer").className="buttonBig";
	getById("printEntireHierarchyBtn").className="buttonBig";

	modifyOnClickSubmitEvent();
	if(getById("operation").value == "INQUIRY"){
        disableButtons(true,true,true,true);
        disableFields(true,true,true,true,true);	
	}
	else if(getById("operation").value == "ADD"){
		disableButtons(false,true,true,false);
		disableFields(false, false, false, false, false);
	}
	else if(getById("operation").value == "UPDATE"){
		disableButtons(false,false,true,false);		
		disableFields(true,true,false,false,false);
	}
	
	if (getById("disableDefaultServProducer").value == "Y") {
		getById("defaultServProdIndicator").checked = true;
		disableField("defaultServProdIndicator", true);
	} else if(getById("disableDefaultServProducer").value == "N") {
		disableField("defaultServProdIndicator", false);
	}
	if(getById("printEntireHierarchyBtnMode").value == "ENABLE") {
		getById("printEntireHierarchyBtn").disabled = false;
	} else if(getById("printEntireHierarchyBtnMode").value == "SHOW_POPUP") {
		showEntireHierarchyReportPopup(context + "/HierarchyEntireReport.jsf", "PPLUS");
	} else {
		getById("printEntireHierarchyBtn").disabled = true;
	}
	
	if(getById("displayHierarchyBtnMode").value == "ENABLE") {
		getById("displayHierarchyBtn").disabled = false;
	}else {
		getById("displayHierarchyBtn").disabled = true;
	}
	
	if (getById("continueSubmit").value == "Y") {
		getById('Submit').click();
		return;
	}
}

function showEntireHierarchyReportPopup(pageURL)
{
    var top = window.screenTop + 40;
    var left = window.screenLeft + 50;

    var height = document.body.clientHeight * 0.75; 
    var width = document.body.clientWidth * 0.75;
    width = Math.max(width, 500);
     
    window.open(pageURL, "PPLUS", 
            "left=" + left + ",top=" + top + ",width=" + width + ",height=" + height + ",menubar=yes,toolbar=yes,location=no,status=no,resizable=yes,scrollbars=yes",
            true);
    getById("printEntireHierarchyBtnMode").value = "ENABLE";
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

function disableButtons(cancel, del, sub, verify){
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
	getById("verifyProducer").disabled = verify;
}

function disableFields(servicingAgentId,servicingAgentProfile,servProdEffDate_input,servProdTermDate_input,defaultServProdIndicator)
{
	if (servicingAgentId == true)
		disableField("servicingAgentId", true);
	else
		disableField("servicingAgentId", false);
	if (servicingAgentProfile == true)
		disableField("servicingAgentProfile", true);
	else
		disableField("servicingAgentProfile", false);
	if (servProdEffDate_input == true)
		disableField("servProdEffDate_input", true);
	else
		disableField("servProdEffDate_input", false);
	if (servProdTermDate_input == true)
		disableField("servProdTermDate_input", true);
	else
		disableField("servProdTermDate_input", false);
	if (defaultServProdIndicator == true)
		disableField("defaultServProdIndicator", true);
	else
		disableField("defaultServProdIndicator", false);
}

function modifyOnClickSubmitEvent(){
	var submitButton = getById("submitbutton");
	
	if(!submitButton)
		return;
	submitButton.onclick = submitOnClick_Custom;
}

function submitOnClick_Custom(){

	getById('Submit').click();
	return true;
}

function onSubmit(){
	disableFields(false, false, false, false, false);
}

function onDelete(){
	disableFields(false, false, false, false, false);
}

function isRealTimeValidationWarningMessageModalDialogRendered() {
	if (getById("isRealtimeValidationWarningMessageDialogVisible").value == "true") {
		return true;
	} else {
		return false;
	}
}

function prepareRealTimeValidationWarningMessageModalDialogControls() {
	var warningMessage = getById("realTimeValidationWarningMessageModalDialogForm:realTimeErrwarningMsgLabel").innerText;
	getById("realTimeValidationWarningMessageModalDialogForm:realTimeErrwarningMsgLabel").innerText = warningMessage.replace(":", "");
}

function onRealTimeValidationWarningMessageModalDialogClose() {

}

function onRealTimeValidationWarningMessageModalDialogSubmit() {

}

function isValidationWarningMessageModalDialogRendered() {
	if (getById("isValidationWarningMessageDialogVisible").value == "true") {
		return true;
	} else {
		return false;
	}
}

function prepareValidationWarningMessageModalDialogControls() {
	var warningMessage = getById("validationWarningMessageModalDialogForm:warningMsgLabel").innerText;
	getById("validationWarningMessageModalDialogForm:warningMsgLabel").innerText = warningMessage.replace(":", "");
}

function onValidationWarningMessageModalDialogClose() {

}

function onValidationWarningMessageModalDialogSubmit() {

}

function isHierarchyIndexModalDialogRendered()
{
	if(getById("hierarchyIndexDisplayMode").value == "Y") {
		return true;
	} else {
		return false;
	}
}

function prepareHierarchyIndexModalDialogControls()
{
	
}

function onHierarchyIndexModalDialogClose()
{

}

function onHierarchyIndexModalDialogSubmit()
{

}