/* Modifications:ENH1148*/

function initCustom() {

	if (getById("page").value == "DebtManagementGroupsSearch") {
		getById("grpName").value = '';
		getById("addNewGroup").disabled = true;
	} else if (getById("page").value == "DebtManagementGroupsAdd") {
		disableField("producerId", true);
		disableField("corpName", true);
		disableField("taxId", false);
		getById("searchProdBtn").disabled = true;
		getById("selectAll").disabled = true;
		getById("cancelbutton").disabled = true;
		getById("deletebutton").disabled = true;
		// getById("submitbutton").disabled = true;

		if (getById("selectedRecordCount").value != undefined
				&& getById("selectedRecordCount").value > 0)
			getById("submitbutton").disabled = false;
		else
			getById("submitbutton").disabled = true;
		enableSelectAll();
	} else if (getById("page").value == "DebtManagementGroupsAddRemoveProducerPage") {

		if (getById("selectedRecordsCount").value != "0") {
			getById("cancelbutton").disabled = false;
			getById("submitbutton").disabled = false;
			getById("removeProducerButton").disabled = false;
		} else {
			getById("selectAllProducers").checked = false;
			getById("removeProducerButton").disabled = true;
		}
	}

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

		for (i = 0; i < getById("totalRecordCount").value; i++) {
			if ((getById("mainform:MprAprAprpfModel:" + i
					+ ":mprAprAprpfModelPayeeInd") != null && getById("mainform:MprAprAprpfModel:"
					+ i + ":mprAprAprpfModelHoldCode") != null)) {
				if ((getById("mainform:MprAprAprpfModel:" + i
						+ ":mprAprAprpfModelPayeeInd").textContent == "Y" || getById("mainform:MprAprAprpfModel:"
						+ i + ":mprAprAprpfModelHoldCode").textContent == "Y")) {
					getById("mainform:MprAprAprpfModel:" + i
							+ ":mprAprAprpfModelAllProducer").disabled = true;
				} else {
					getById("mainform:MprAprAprpfModel:" + i
							+ ":mprAprAprpfModelAllProducer").disabled = false;
				}
			}
		}
	}
}

function enableDisableButtons() {
	if (getById("fieldChangeInd").value == "true") {
		getById("cancelbutton").disabled = false;
		getById("deletebutton").disabled = true;
		getById("submitbutton").disabled = false;
	} else {
		getById("cancelbutton").disabled = true;
		getById("deletebutton").disabled = true;
		getById("submitbutton").disabled = true;
	}
}

function disableButtons() {
	getById("selectedRecordsCount").value = "0";
	getById("totalRecordsRemoved").value = 0;
}

function removeProducersConfirmation() {
	if (getById("totalRecordsRemoved").value != 0) {
		if (getById("totalRecordsRemoved").value == getById("totalRecordsCount").value) {
			message = getById("totalRecordsRemoved").value
					+ " producer records will be removed from the debt management group and this will remove the Debt management group as well.";
		} else {
			message = getById("totalRecordsRemoved").value
					+ " Producer records will be removed from the debt management group.";
		}
		var msg = confirm(message)
		if (msg)
			return true;
		else
			return false;
	}
}

function enableButton(changedName) {
	if (getById("fieldChangeInd").value == "true") {
		getById("cancelbutton").disabled = false;
		getById("deletebutton").disabled = true;
		getById("submitbutton").disabled = false;
	}
}

function searchTypeOnChange() {

	var fieldValue = getById("searchType").value

	if (fieldValue == "N") {
		disableField("taxId", true);
		disableField("producerId", true);
		disableField("corpName", false);
	} else if (fieldValue == "P") {
		disableField("taxId", true);
		disableField("producerId", false);
		disableField("corpName", true);
	} else {
		disableField("producerId", true);
		disableField("corpName", true);
		disableField("taxId", false);
	}
}

function enableSearchBtn() {
	if ((getById("taxId").value != null && getById("taxId").value.length > 0)
			|| (getById("producerId").value != null && getById("producerId").value.length > 0)
			|| (getById("corpName").value != null && getById("corpName").value.length > 0)) {
		getById("searchProdBtn").disabled = false;
		getById("searchProdBtn").focus();
		getById("cancelbutton").disabled = false;
	}
}

function enableAddButton() {
	if (getById("grpName").value.length > 0) {
		getById("addNewGroup").disabled = false;
	}
}

// Override
function onAjaxComplete() {
	jQuery(".textInput, .textInputDisabled").unbind(
			"mouseenter mouseleave focus");
	jQuery(".ui-datepicker-trigger").attr("tabindex", -1);
	jQuery(".ui-state-focus").removeClass("ui-state-focus");
	activateFocusTracking();
	stopWaiting();
	onLoadMain();
}
