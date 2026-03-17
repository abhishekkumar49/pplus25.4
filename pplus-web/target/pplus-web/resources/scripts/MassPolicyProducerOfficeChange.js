/* Modifications: ENH1271, ENH0789, PPLUS-75, PPLUSDEV-15762 */

function initCustom() {

	var pageState = getById("operation").value
	if (pageState == null || pageState == "") {
		disableButton(true, true, true)
		getById("massChangeAction").disabled = false;

	}
	if (getById("operation").value == "UPDATE") {
		disableButton(true, false, true)
		getById("massChangeAction").disabled = true;
	}
	if (getById("operation").value == "ADD") {
		disableButton(true, true, true)
	}
	
	if (getById("policySelected").value != null || getById("policySelected").value != "") {
		enableDisableOnNavigationFromPendingOrErrorEvents();
	}
	massChangeActionOnChange();
	enableDisableCheckbox();
	enableButton();

	if (getCheckedRadioByName("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationPolicyStatus") == null) {
		getById("mainform:massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationPolicyStatus:0").checked = true;
	}
	
	if (getById("submitOperation").value == "SHOW_WARNING") {
		if (isSubmit() == true) {
			getById("submitOperation").value = "CONFIRM_SUBMIT";
			getById('Submit').click();
			return;
		} else {
			getById("submitOperation").value = "";
		}
	} else if (getById("submitOperation").value == "CONFIRM_SUBMIT") {
		getById('Submit').click();
		return;
	}
}

function enableDisableOnNavigationFromPendingOrErrorEvents() {
	if (getById("policySelected").value == "NA") {
		getById("searchSelectionCriteria").disabled = true;
		enableDisableReverseSection(true, false, false);
		enableDisableMainSearchCriteria(true, true, true, true, true, true, true, true, true, true, true);
		enableDisableOptionalSearchCriteria(true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true);
	} else if (getById("policySelected").value == "Y") {
		getById("searchSelectionCriteria").disabled = true;
		getById("selectAll").disabled = true;
		enableDisableReverseSection(true, true, true);
		enableDisableMainSearchCriteria(true, true, true, true, true, true, true, true, true, true, true);
		enableDisableOptionalSearchCriteria(true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true);
	} else if (getById("policySelected").value == "A" || getById("policySelected").value == "N") {
		getById("searchSelectionCriteria").disabled = false;
		enableDisableReverseSection(true, true, true);
		enableDisableMainSearchCriteria(false, false, false, false, false, false, false, false, false, false, false);
		enableDisableOptionalSearchCriteria(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
		var matches = document.querySelectorAll("td");
	    for(var index in matches) {
	        if (matches[index].textContent === "No Records Found") {
	            matches[index].textContent = "Transaction has no detail";
	        }
	    }
	}
}

function massChangeActionOnChange() {
	
	if (getById("policySelected").value == "Y" || getById("policySelected").value == "NA" || getById("massChangeAction") == null)
		return;
	
	var fieldValue = getById("massChangeAction").value
	if (fieldValue == "HRPROD" || fieldValue == "SRPROD") {
		disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationOldServicingAgency", true);
		disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationNewServicingAgency", true);
		disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationOldAgentId", false);
		disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationNewAgentId", false);
		disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationOldAgentProfile", false);
		disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationNewAgentProfile", false);
		disableField("currentTeamID", true);
		disableField("newTeamID", true);
	} else if (fieldValue == "SROFFC") {
		disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationOldServicingAgency", false);
		disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationNewServicingAgency", false);
		disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationOldAgentId", true);
		disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationNewAgentId", true);
		disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationOldAgentProfile", true);
		disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationNewAgentProfile", true);
		disableField("currentTeamID", true);
		disableField("newTeamID", true);
	} else if(fieldValue == "TEAMID"){
		disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationOldAgentId", true);
		disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationOldAgentProfile", true);
		disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationNewAgentId", true);
		disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationNewAgentProfile", true);
		disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationOldServicingAgency", true);
		disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationNewServicingAgency", true);
	}
}

function onChangeSelectAll(selectAllObj) {
	if (selectAllObj.checked != undefined) {
		getById("selectAllClicked").value = "Y";
		enableAll();
	}
}

function onChangeReplaceAll(replaceAllObj) {
	if (replaceAllObj.checked != undefined) {
		getById("replaceAllClicked").value = "Y";
		enableAll();
	}
}

function onPolicySelected(policySelectedObj) {
	if (policySelectedObj.checked != undefined) {
		var replaceHier;
		var policySelectedObjId = policySelectedObj.name;
		var policySelectedObjIds = policySelectedObjId.split(":");
		if (policySelectedObjIds.length >= 3)
			replaceHier = "mainform:PcrPcrs3PolhierModel:" + policySelectedObjIds[2] + ":pcrPcrs3PolhierModelReplaceHierarchy";

		var selectedRecordCount = getById("selectedRecordCount").value;
		if (policySelectedObj.checked) {
			selectedRecordCount = parseInt(selectedRecordCount) + 1;
			if ((getById("massChangeAction").value == "HRPROD" && getById("currentProducerHierLevel").value == "1")
					|| getById("massChangeAction").value == "TEAMID")
				getById(replaceHier).disabled = false;
		} else {
			selectedRecordCount = parseInt(selectedRecordCount) - 1;
			if (getById(replaceHier).checked) {
				getById(replaceHier).checked = false;
				getById("replaceAll").checked = false;
				getById("selectedReplaceHierarchyCount").value = parseInt(getById("selectedReplaceHierarchyCount").value) - 1;
			}
			getById(replaceHier).disabled = true;
		}
		
		getById("selectedRecordCount").value = selectedRecordCount
		if (getById("selectedRecordCount").value == getById("totalRecordCount").value)
			getById("selectAll").checked = true;
		else
			getById("selectAll").checked = false;
		
		enableButton();
	}
}

function onReplaceHierarchyClicked(replaceHierarchyObj) {
	if (replaceHierarchyObj.checked != undefined) {
		var selectedReplaceHierarchyCount = getById("selectedReplaceHierarchyCount").value;
		if (replaceHierarchyObj.checked) {
			selectedReplaceHierarchyCount = parseInt(selectedReplaceHierarchyCount) + 1;
		} else {
			selectedReplaceHierarchyCount = parseInt(selectedReplaceHierarchyCount) - 1;
		}
		
		getById("selectedReplaceHierarchyCount").value = selectedReplaceHierarchyCount;
		if (getById("selectedReplaceHierarchyCount").value == getById("totalRecordCount").value)
			getById("replaceAll").checked = true;
		else
			getById("replaceAll").checked = false;
		
		enableButton();
		
	}
}

function enableDisableCheckbox() {
	if (getById("totalRecordCount").value > 0) {
		getById("selectAll").disabled = false;
		
		if ((getById("massChangeAction").value == "HRPROD" && getById("currentProducerHierLevel").value == "1") || getById("massChangeAction").value == "TEAMID") {
			if (getById("selectAll").checked == true)
				getById("replaceAll").disabled = false;
			else {
				getById("replaceAll").checked = false;
				getById("replaceAll").disabled = true;
			}

			for (i = 0; i < getById("totalRecordCount").value; i++) {
				if (getById("mainform:PcrPcrs3PolhierModel:" + i + ":pcrPcrs3PolhierModelPolicySelected") != null) {
					if (getById("mainform:PcrPcrs3PolhierModel:" + i + ":pcrPcrs3PolhierModelPolicySelected").checked)
						getById("mainform:PcrPcrs3PolhierModel:" + i
								+ ":pcrPcrs3PolhierModelReplaceHierarchy").disabled = false;
					else
						getById("mainform:PcrPcrs3PolhierModel:" + i
								+ ":pcrPcrs3PolhierModelReplaceHierarchy").disabled = true;
				}
			}
		} else {
			getById("replaceAll").disabled = true;
			for (i = 0; i < getById("totalRecordCount").value; i++) {
				if (getById("mainform:PcrPcrs3PolhierModel:" + i + ":pcrPcrs3PolhierModelReplaceHierarchy") != null)
					getById("mainform:PcrPcrs3PolhierModel:" + i + ":pcrPcrs3PolhierModelReplaceHierarchy").disabled = true;
			}
		}
	} else if (getById("totalRecordCount").valu= "" || getById("totalRecordCount").value == 0 ){
		getById("selectAll").disabled = true;
		getById("replaceAll").disabled = true;
	}
}

function enableButton() {
	if (getById("fieldChangeInd").value == "true") {
		if (getById("operation").value == "ADD")
			disableButton(false, true, false)
		else if (getById("operation").value == "UPDATE")
			disableButton(false, false, false)
	}
}


function disableButton(sub, del, cancl) {
	getById("submitbutton").disabled = sub
	getById("deletebutton").disabled = del
	getById("cancelbutton").disabled = cancl
}

function onSubmit() {
	
	if (getById("submitOperation").value == "CONFIRM_SUBMIT") {
		if (getById("reverse").checked) {
			getById("submitOperation").value = "SUBMIT_YES";
			enableAll();
			return true;
		}
		
		if (getById("massChangeAction").value == "HRPROD" && getById("searchClicked").value != "Y") {
			alert("Please invoke a search before submitting a CPM for Update Hierarchy Producer action");
			getById("submitOperation").value = "";
			return false;
		}
		
		if (getById("searchClicked").value == "Y" && getById("totalRecordCount").value > 0 && !getById("selectAll").checked && getById("selectedRecordCount").value == 0) {
			alert("Please select one or more records or check Select All before submitting a CPM");
			getById("submitOperation").value = "";
			return false;
		}
		
		var msg;
		if (getById("policySelected").value != "Y") {
			if (getById("massChangeAction").value != "HRPROD" && (getById("selectAll").checked && getById("selectedRecordCount").value == 0))
				msg = confirm("Transaction will be submitted with no policy detail")
			else if (getById("selectAll").checked && (getById("replaceAll").checked || getById("selectedReplaceHierarchyCount").value == 0) && getById("selectedRecordCount").value == 0)
				msg = confirm("Transaction will be submitted with no policy detail")
			else if ((getById("massChangeAction").value == "HRPROD" || getById("massChangeAction").value == "SROFFC" || getById("massChangeAction").value == "SRPROD")
				&& (getById("selectAll").checked || getById("selectedRecordCount").value != ""))
				msg = confirm(getById("selectedRecordCount").value + " policies will be impacted due to this transaction");
			else
				msg = confirm("Transaction will be submitted with no policy detail")
		} else {
			msg = confirm(getById("selectedRecordCount").value + " policies will be impacted due to this transaction");
		}
		
		if (msg) {
			getById("submitOperation").value = "SUBMIT_YES";
			enableAll();
			return true;
		} else {
			getById("submitOperation").value = "";
			return false;
		}
	} else {
		enableAll();
	}
}

function isSubmit() {
	var message = "";
	var typeOfChngValue = getById("massChangeAction").value;
	if (typeOfChngValue == "SRPROD") {
		if (getById("oldServicingAgentExist").value == "N" && getById("newServicingAgentExist").value == "N") {
			var oldServicingAgentId = getById("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationOldAgentId").value;
			var newServicingAgentId = getById("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationNewAgentId").value;
			message = "The old servicing agent '" + oldServicingAgentId + "' and  new servicing agent '" + newServicingAgentId + "' " +
					"does not exist in PPLUS. Do you wish to continue?";
			
		} else if (getById("oldServicingAgentExist").value == "N" && getById("newServicingAgentExist").value == "Y") {
			var oldServicingAgentId = getById("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationOldAgentId").value;
			message = "The old servicing agent '" + oldServicingAgentId + "' does not exist in PPLUS. Do you wish to continue?";
			
		} else if (getById("oldServicingAgentExist").value == "Y" && getById("newServicingAgentExist").value == "N") {
			var newServicingAgentId = getById("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationNewAgentId").value;
			message = "The new servicing agent '" + newServicingAgentId + "' does not exist in PPLUS. Do you wish to continue?";
		}
	} else {
		if (getById("servicingAgentExist").value == "N") {
			var servicingAgentId = getById("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationServicingAgent").value;
			message = "The servicing agent '" + servicingAgentId + "' does not exist in PPLUS. Do you wish to continue?";
		}
	}
	
	if (typeOfChngValue == "SROFFC") {
		if (getById("oldServicingAgencyExist").value == "N" && getById("newServicingAgencyExist").value == "N") {
			var oldServicingAgencyId = getById("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationOldServicingAgency").value;
			var newServicingAgencyId = getById("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationNewServicingAgency").value;
			message = "The old servicing office'" + oldServicingAgencyId + "' and  new servicing office '" + newServicingAgencyId + "' " +
					"does not exist in PPLUS. Do you wish to continue?";
			
		} else if (getById("oldServicingAgencyExist").value == "N" && getById("newServicingAgencyExist").value == "Y") {
			var oldServicingAgencyId = getById("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationOldServicingAgency").value;
			message = "The old servicing office '" + oldServicingAgencyId + "' does not exist in PPLUS. Do you wish to continue?";
			
		} else if (getById("oldServicingAgencyExist").value == "Y" && getById("newServicingAgencyExist").value == "N") {
			var newServicingAgencyId = getById("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationNewServicingAgency").value;
			message = "The new servicing office '" + newServicingAgencyId + "' does not exist in PPLUS. Do you wish to continue?";
		}
	} else {
		if (getById("servicingAgencyExist").value == "N") {
			var servicingAgencyId = getById("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationServicingAgency").value;
			message = "The servicing office '" + servicingAgencyId + "' does not exist in PPLUS. Do you wish to continue?";
		}
	}
	
	if (message != "") {
		var msg = confirm(message)
		if (msg)
			return true;
		else
			return false;
	}
	return true;
}

function onDelete()
{
	enableAll();
}

function onClickVerify()
{
	enableAll();
}

function onChangeReverse(reverseObj) {
	
	if (getById("policySelected").value == "Y" || getById("policySelected").value == "A" || getById("policySelected").value == "N" || getById("reverse") == null) 
		return;
	
    var fieldValue;
	if (getById("reverse").checked)
	    fieldValue = "Y";
    else
	    fieldValue = "N";
    if (fieldValue == "N")
    {
        var obj = getById("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationProcessDate");
        if (obj != null) {
        	obj.value = "";
            disableDate("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationProcessDate");
        }
    }
	else {
		var obj = getById("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationProcessDate");
        if (obj != null) {
            enableDate("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationProcessDate");
        }
    } 

    if (fieldValue == "N")
    {
        var obj = getById("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationCpmCounter");
        if (obj != null) {
           obj.disabled = true;
           obj.value = "";
           // Save the original class name.
           if (obj.enabledClassName == undefined)
           	   obj.enabledClassName = obj.className;
           obj.className = 'textInputDisabled';
        }
    }
	else {
		var obj = getById("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationCpmCounter");
        if (obj != null) {
            obj.disabled = false;
            if (obj.enabledClassName != undefined)
                obj.className = obj.enabledClassName;
        }
    } 
    if (fieldValue == "Y")
    {
        if (getById("searchSelectionCriteria") != null) {
           getById("searchSelectionCriteria").disabled = true;
           // Save the original class name.
           if (getById("searchSelectionCriteria").enabledClassName == undefined)
           	   getById("searchSelectionCriteria").enabledClassName = getById("searchSelectionCriteria").className;
        }
    }
	else {
		var obj = getById("searchSelectionCriteria");
        if (obj != null) {
            obj.disabled = false;
            if (obj.enabledClassName != undefined)
                obj.className = obj.enabledClassName;
        }
    } 
    
    if (reverseObj.checked != undefined)
    	enableAll();
    
}

function enableDisableMainSearchCriteria(disableMassChangeAction, disableEffectiveDate, disableOldAgentId, disableOldAgentProfile, 
		disableNewAgentId, disableNewAgentProfile, disableOldServicingAgency, disableNewServicingAgency, disableVerifyButton, disableOldTeamId,
		disableNewTeamId) {
	
	getById("massChangeAction").disabled = disableMassChangeAction;
	if (disableEffectiveDate)
		disableDate("massPolicyProducerOfficeChangeEffectiveDate");
	else
		enableDate("massPolicyProducerOfficeChangeEffectiveDate");
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationOldAgentId", disableOldAgentId)
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationOldAgentProfile", disableOldAgentProfile)
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationNewAgentId", disableNewAgentId)
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationNewAgentProfile", disableNewAgentProfile)
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationOldServicingAgency", disableOldServicingAgency)
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationNewServicingAgency", disableNewServicingAgency)
	disableField("currentTeamID", disableOldTeamId)
	disableField("newTeamID", disableNewTeamId)
	getById("verifyButton").disabled = disableVerifyButton;
	
}

function enableDisableReverseSection(disableReverse, disableCpmCounter, disableProcessDate) {
	getById("reverse").disabled = disableReverse;
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationCpmCounter", disableCpmCounter)
	
	if (disableProcessDate)
		disableDate("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationProcessDate");
	else
		enableDate("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationProcessDate");
}

function enableDisableOptionalSearchCriteria(disableAgentId, disableAgentProfile, disablePolicyFromNumber, disablePolicyThruNumber,
		disablePolicyStatus, disablePolicyFromDate, disablePolicyThruDate, disableProductCode, disableCoveragePlanCode, disableResidentState,
		disableIssueState, disableCommissionOptionCode, disableAgentRoleCode, disableServicingAgent, disableServicingAgentProfile,
		disableServicingAgency, disableComment, disableVerifySelectionCriteria) {

	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationAgentId", disableAgentId)
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationAgentProfile", disableAgentProfile)
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationPolicyFromNumber", disablePolicyFromNumber)
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationPolicyThruNumber", disablePolicyThruNumber)
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationPolicyStatus", disablePolicyStatus)
	disableField( "massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationPolicyFromDate", disablePolicyFromDate)
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationPolicyThruDate", disablePolicyThruDate)
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationProductCode", disableProductCode)
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationCoveragePlanCode", disableCoveragePlanCode)
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationResidentState", disableResidentState)
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationIssueState", disableIssueState)
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationCommissionOptionCode", disableCommissionOptionCode)
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationAgentRoleCode", disableAgentRoleCode)
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationServicingAgent", disableServicingAgent)
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationServicingAgentProfile", disableServicingAgentProfile)
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationServicingAgency", disableServicingAgency)
	disableField("massPolicyProducerOfficeChangeMassPolicyProducerOfficeChangeTransactionInformationComment", disableComment)
	getById("verifySelectionCriteria").disabled = disableVerifySelectionCriteria;

}

/**
 * Override function defined in jsf_table.js to enable all the fields before
 * going to any other page within the table.
 */
function clearSelection(tableId) {
	var selectedIdsObj = getById(tableId + "_SelectedRows");
	if (selectedIdsObj)
		selectedIdsObj.value = "";

	enableAll();
}

function enableAll() {
	getById("massChangeAction").disabled = false;
	enableDisableReverseSection(false, false, false);
	enableDisableMainSearchCriteria(false, false, false, false, false, false, false, false, false);
	enableDisableOptionalSearchCriteria(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
}