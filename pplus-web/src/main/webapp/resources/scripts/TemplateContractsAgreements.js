function initCustom() {
	getById("deletebutton").disabled = true;
	
	if (getById("operation").value == "INITIALIZED"){
		getById("displayAgreements").disabled = true;
		getById("cancelbutton").disabled = true;
	} else if (getById("operation").value == "CONTRACTS") {
		getById("displayAgreements").disabled = false;
		getById("cancelbutton").disabled = false;
	} else if (getById("operation").value == "DISPLAY_AGREEMENTS") {
		getById("cancelbutton").disabled = false;
		disableContractTable(true);
		getById("displayAgreements").disabled = true;
	}

	if (getById("operation").value != "AGREEMENTS")
		getById("AgreementCustom_SelectedRows").value = "";

	if (AgreementCustom_RowCount == 0)
		disableField("agreementsSelected", true);
	if (ContractCustom_RowCount == 0)
		disableField("contractsSelected", true);
	
}

function onSubmit() {
	if (getById("operation").value != "INITIALIZED") {
		disableContractTable(false);
	}
}

function onAgreementSelect(obj) {
	var fieldValue = obj.value;
	if (fieldValue == "on") {
		disableContractTable(false);
	}
}

function disableContractTable(val) {
	disableField("contractsSelected", val);
	for ( var i = 0; i < ContractCustom_RowCount; i++) {
		getById("ContractCustom_" + i).disabled = val;
	}
}