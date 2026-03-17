/* Modifications: ENH1273, PPLUSDEV-2470, PPLUSDEV-7383, PPLUSDEV-7946 */

function initCustom() {
	getById("reverseEvents").className = "buttonBig";
	getById("validationError").className = "buttonBig";
	getById("reverseEvents").disabled = true
	getById("validationError").disabled = true;
	var archiveDate = getById("archiveDate").value;
	if (trim(archiveDate) == "") {
		getById("restoreHistory").disabled = true
	}

	if (isRowSelected("PolHistPremiumModel")) {
		var eventValue = getValueOfColumn("PolHistPremiumModel",
				"polHistPremiumModelTrxCode");
		// CPK, CPW, CHR, CPH, CPD
		if (eventValue == "CHR" || eventValue == "CPK" || eventValue == "CPH" || eventValue == "CPW" 
			  || eventValue == "CPD")
			disableField("reverseEvents", false)

		if (getById("hasValidationErrors").value == "true") {
			getById("validationError").disabled = false;
		}
	}

	var scrollInstruction = getById("scrollInstruction");
	var scrollInstructionValue = scrollInstruction.value;
	if (trim(scrollInstructionValue).length > 0)
		scrollContent(scrollInstructionValue);

	scrollInstruction.value = "";
}

function checkRadio()
{
	setFieldChange(false);
	var obj = getCheckedRadioByName("dateSearchType");
	if (getById("dateSearchType") == null || obj == null)
	{
		disableField("startDate",true)
        disableField("endDate",true)
        return;
	}

    var fieldValue = obj.value;
    var obj1 = getCheckedRadioByName("searchType");
    if(obj1.value == "B")
    {
	    if (fieldValue == "P" || fieldValue == "E")
	    {
	        disableField("startDate",false)
	        disableField("endDate",false)
	    }
	}
	else
	{
	   disableField("startDate",true)
	   disableField("endDate",true)
	}
}

function onShowReversalsChange()
{
	setFieldChange(false);
	// Ignore calls from onLoadMain()
	
	if (event != null && event.srcElement)
		return;
	
	/*var policyEventSelection = getById("PolHistPremiumModel_SelectedRows");
	policyEventSelection.value = "";*/

	var producerEventSelection = getById("AgthistModel_SelectedRows");
	producerEventSelection.value = "";
}

function isValidationErrorInfoModalDialogRendered() {
	if (getById("isValidationErrorInfoDialogVisible").value == "true") {
		return true;
	} else {
		return false;
	}
}

function prepareValidationErrorInfoModalDialogControls() {

}

function onValidationErrorInfoModalDialogClose() {

}

function onValidationErrorInfoModalDialogSubmit() {
	
}
function onValidationErrorInfoModalDialogCancel() {

}