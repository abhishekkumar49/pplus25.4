
/*Modifications: ENH1290, PPLUSDEV-7076, ENH1372 */

function initCustom()
 {
	if (getById("currentPage").value == "ProducerFilter") {
		disableStandardButtons(true, true, true)
		enableDisablePageElements();
		enableSelectAll();
		if (getById("selectedRecordsCount").value != undefined
				&& getById("selectedRecordsCount").value > 0) {
			getById("submitbutton").disabled = false;
			getById("cancelbutton").disabled = false;
		}
	} else {
		disableStandardButtons(true, true, true)
	}

	attachZipHandlers("mainform:addressDetailZipPostalCode");
	stateCountry();
	zipMandatory();
	if (getById("operation").value == "CS" || getById("operation").value == "FP" || getById("operation").value == "SPP") {
		getById('Submit').click();
		return;
	}
}

function enableButton()
{
	 stateCountry();
	 zipMandatory();
	if (getById("currentPage").value == "ProducerFilter") {
		if (getById("fieldChangeInd").value == "true") {
			getById("cancelbutton").disabled = false;
		}
	} else {
		if (getById("fieldChangeInd").value == "true") {
			//disableStandardButtons(false, true, true)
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
function autoFillCityState(){
	var zipID = "mainform:addressDetailZipPostalCode";
	var cityID = "mainform:addressDetailCityCode";
	var stateID = "mainform:addressDetailStateCode";
	if(getById("mainform:addressDetailCountryCode").value == "US"){
		fillStateCity(zipID, cityID, stateID);
	}
}

function onCascadingModalDialogClose() {
	
	}

function onCascadingModalDialogSubmit() {
	
		
	}

function isCascadingModalDialogRendered() {
	if (getById("isCascadingDialogVisible").value == "true") {
		return true;
	} else {
		return false;
	}
}

function prepareCascadingModalDialogControls() {
	var confirmationMessage = getById("cascadingModalDialogForm:confirmMsgLabel").innerText;
	getById("cascadingModalDialogForm:confirmMsgLabel").innerText = confirmationMessage.replace(":", "");
}

function enableDisablePageElements() {
	disableField("hierarchyLevel", true);
	disableField("contractType", true);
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
	disableField("agentStatus", disabled);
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

function stateCountry() {
	var co = document.getElementById("mainform:addressDetailCountryCode").value;
	var eS = document.getElementById("mainform:addressDetailStateCode").value;

	if (co == "US") {

		document.querySelector("#mainform\\:addressDetailStateCodeLabel").classList.add("textLabelRequired");
	}
	else {
		document.querySelector("#mainform\\:addressDetailStateCodeLabel").classList.remove("textLabelRequired");
	}

}

function zipMandatory() {
	var co = document.getElementById("mainform:addressDetailCountryCode").value;
	var zp = document.getElementById("mainform:addressDetailZipPostalCode").value;
	
	if(co == "US"){
	            
	    document.querySelector("#mainform\\:addressDetailZipPostalCodeLabel").classList.add("textLabelRequired");
	}
	else{
	        document.querySelector("#mainform\\:addressDetailZipPostalCodeLabel").classList.remove("textLabelRequired");
	    }
	
}
