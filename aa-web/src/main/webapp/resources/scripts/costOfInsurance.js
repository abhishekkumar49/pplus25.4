/** Modifications: ENH1524
 * 
 */
function initCustom() {
	getById("cloneRecord").disabled = true;
	if (getById("operation") == null || getById("operation").value == "") {
		disableFields();
		disableStandardButtons(true, true, true);
	} else if (getById("operation") != null
			&& getById("operation").value == "ADD") {
		disableStandardButtons(false, true, true);
	} else if (getById("operation") != null
			&& getById("operation").value == "UPDATE")
		getById("cloneRecord").disabled = false;

	if (getById("selectRow").value == "Y")
		autoSelectFirstRow("XatrxModel_0", "XatrxModel");

}

function onEffDateChange(control) {
	if (control.location == undefined) {
		var eff_date_widget = PrimeFaces.widgets["effectiveDate_DateWidget"];
		var process_date_widget = PrimeFaces.widgets["processDate_DateWidget"];

		process_date_widget.input[0].value = eff_date_widget.input[0].value;
	}
}

function enableButton() {
	if (getById("fieldChangeInd").value == "true") {
		if (getById("operation").value == "UPDATE") {
			disableStandardButtons(false, false, false);
		} else if (getById("operation").value == "ADD") {
			disableStandardButtons(false, true, false);
		}
	}
}

function disableFields() {

	disableField("cyclNo", true);
	disableField("companyCode", true);
	disableField("policyNumber", true);
	disableField("reversalCode", true);
	disableField("effectiveDate", true);
	disableField("processDate", true);
	disableField("trxAmount", true);
	disableField("coverageQualifier", true);
	disableField("productCode1", true);
	disableField("insuredLastName", true);
	disableField("commRteVarCodeA", true);
	disableField("commRteVarCodeB", true);
	disableField("commRteVarCodeC", true);
	disableField("specialClassCode", true);
	disableField("premiumClassCode", true);
	disableField("systemSorceCode", true);
	disableField("policyStatus", true);
	disableField("originatorCode", true);
	disableField("confirmationIdind", true);
	disableField("confirmationIdName", true);
	disableField("groupProcessInd", true);
	disableField("origProcessDate", true);
}

function disableStandardButtons(sub, del, cancl) {
	getById("submitbutton").disabled = sub;
	getById("deletebutton").disabled = del;
	getById("cancelbutton").disabled = cancl;
}

function onSubmit() {

}