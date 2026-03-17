/* Modifications: ENH1290, PPLUSDEV-7280 */

function initCustom()
{
	if (getById("currentPage").value == "ProducerFilter") {
		disableStandardButtons(true, true, true);
		enableDisablePageElements();
		enableSelectAll();
		if (getById("selectedRecordCount").value != undefined
				&& getById("selectedRecordCount").value > 0) {
			getById("submitbutton").disabled = false;
		}
	} else {
		disableStandardButtons(true, false, true);
	}
	
	if (getById("operation").value == "CS" || getById("operation").value == "FP" || getById("operation").value == "SPP") {
		getById('Submit').click();
		return;
	}
}

function enableButton()
{
	if (getById("currentPage").value == "ProducerFilter") {
		if(getById("fieldChangeInd").value == "true"){
			getById("cancelbutton").disabled = false;
		}
	} else {
		if(getById("fieldChangeInd").value == "true"){
			disableStandardButtons(false, false, false)
		}
	}
	return false 
}

function disableStandardButtons(sub, del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}

function enableDisableNetCommEligibilityDate() {
    var fieldValue;
	if (getById("netCommissionInd").checked)
	    fieldValue = "Y";
    else
	    fieldValue = "N";
	
	 if (fieldValue == "Y") {
		var obj = getById("agentTemplateNetCommEligibilityDate");
		if (obj != null) {
			enableDate("agentTemplateNetCommEligibilityDate");
		}
	} else if (fieldValue == "N") {
		var obj = getById("agentTemplateNetCommEligibilityDate");
		if (obj != null) {
			obj.value = "";
			disableDate("agentTemplateNetCommEligibilityDate");
		}
	} 
	 if (getById("fieldChangeInd").value == "true") {
		disableStandardButtons(false, false, false)
	}
}

function prepareCascadingModalDialogControls() {
	var confirmationMessage = getById("cascadingModalDialogForm:confirmMsgLabel").innerText;
	getById("cascadingModalDialogForm:confirmMsgLabel").innerText = confirmationMessage.replace(":", "");
}

function onCascadingModalDialogSubmit() {
}

function onCascadingModalDialogClose() {
}

function isCascadingModalDialogRendered() {
	if (getById("isCascadingDialogVisible").value == "true") {
		return true;
	} else {
		return false;
	}
}

function disableFields(disabled){
	disableField("producerIdFrom",disabled);
	disableField("producerIdTo",disabled);
	disableField("region",disabled);	
	disableField("effDateFrom",disabled);
	disableField("effDateTo",disabled);
	disableField("paymentMode",disabled);	
	disableField("status",disabled);
	disableField("producerType",disabled);
	disableField("officeId",disabled);
}

function enableDisablePageElements() {
	disableField("contractType", true);
	disableField("hierarchyLevel", true);
	getById("selectAll").disabled = true;
	if (getCheckedRadioByName("searchType") != null) {
		var fieldValue = getCheckedRadioByName("searchType").value;
		if (fieldValue == "A") {
			disableFields(true);
			getById("search").disabled = true;
		} else {
			disableFields(false);
			getById("search").disabled = false;
		}
	}
}

function disableFields(disabled) {
	disableField("producerIdFrom", disabled);
	disableField("producerIdTo", disabled);
	disableField("region", disabled);
	disableField("effDateFrom", disabled);
	disableField("effDateTo", disabled);
	disableField("paymentMode", disabled);
	disableField("status", disabled);
	disableField("producerType", disabled);
	disableField("officeId", disabled);
}

function onChangeSelectAll(selectAllObj) {
	if (selectAllObj.checked != undefined) {
		getById("selectAllClicked").value = "Y";
	}
}

function enableSelectAll() {
	if (getById("totalRecordCount").value != undefined
			&& getById("totalRecordCount").value > 0) {
		getById("selectAll").disabled = false;

	}
}

function onSubmit() {
	
}

function prepareCascadingUpdateReportModalDialogControls() {
getById("cascadingUpdateReportModalDialogCancelButton").disabled = true;
}

function onCascadingUpdateReportModalDialogSubmit() {
}

function onCascadingUpdateReportModalDialogClose() {
}

function isCascadingUpdateReportModalDialogRendered() {
	if (getById("isCascadingUpdateReportDialogVisible").value == "true") {
		return true;
	} else {
		return false;
	}
}
