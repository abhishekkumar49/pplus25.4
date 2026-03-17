/** Modifications: ENH1524
 * 
 */
function initCustom() {
	getById("cloneRecord").disabled = true;
	if (getById("operation") == null || getById("operation").value == "") {
		disableFields();
		disableStandardButtons(true, true, true);
		disableRetCommissionFields();
	} else if (getById("operation") != null
			&& getById("operation").value == "ADD") {
		enableRetCommissionFields();
		disableStandardButtons(false, true, true);
	} else if (getById("operation") != null
			&& getById("operation").value == "UPDATE")
		getById("cloneRecord").disabled = false;

	if (getById("selectRow").value == "Y")
		autoSelectFirstRow("NatrxModel_0", "NatrxModel");

}

function onEffDateChange(control) {
	if (control.location == undefined) {
		var eff_date_widget = PrimeFaces.widgets["effectiveDate_DateWidget"];
		var process_date_widget = PrimeFaces.widgets["processDate_DateWidget"];
		var paid_date_widget = PrimeFaces.widgets["paidtoDate_DateWidget"];
		var prior_paid_date_widget = PrimeFaces.widgets["priorPaidtoDate_DateWidget"];

		process_date_widget.input[0].value = eff_date_widget.input[0].value;
		paid_date_widget.input[0].value = eff_date_widget.input[0].value;
		prior_paid_date_widget.input[0].value = eff_date_widget.input[0].value;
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
	disableField("trxCode", true);
	disableField("reversalCode", true);
	disableField("initialPayInd", true);
	disableField("trxAmount", true);
	disableField("basisAmount", true);
	disableField("contraPremiumInd", true);
	disableField("commissionInd", true);
	disableField("effectiveDate", true);
	disableField("processDate", true);
	disableField("paidtoDate", true);
	disableField("priorPaidtoDate", true);
	disableField("productCode", true);
	disableField("coverageQualifier", true);
	disableField("insuredLastName", true);
	disableField("policyStatus", true);
	disableField("originatorCode", true);
	disableField("systemSorceCode", true);
	disableField("premiumCategory", true);
	disableField("ten35Indicator", true);
	disableField("durationAdj", true);
	disableField("durationOver", true);
	disableField("percentOverInd", true);
	disableField("percentOverride", true);
	disableField("fundNumber", true);
	disableField("confirmationIdInd", true);
	disableField("confirmationId", true);
	disableField("premiumClassCode", true);
	disableField("groupProcessInd", true);
	disableField("commRteVarCodeA", true);
	disableField("commRteVarCodeB", true);
	disableField("commRteVarCodeC", true);
	disableField("origProcessDate", true);
}

function disableStandardButtons(sub, del, cancl) {
	getById("submitbutton").disabled = sub;
	getById("deletebutton").disabled = del;
	getById("cancelbutton").disabled = cancl;
}

function onSubmit() {

}

function disableRetCommissionFields() {
	for (var i = 1; i <= 2; i++) {
		getById("retAgentID" + i).disabled = true;
		getById("retAgentPro" + i).disabled = true;
		getById("retAgentRole" + i).disabled = true;
		getById("retAmount" + i).disabled = true;
		getById("retJournalInd" + i).disabled = true;
	}
}

function enableRetCommissionFields() {
	for (i = 1; i <= 2; i++) {
		getById("retAgentID" + i).disabled = false;
		getById("retAgentPro" + i).disabled = false;
		getById("retAgentRole" + i).disabled = false;
		getById("retAmount" + i).disabled = false;
		getById("retJournalInd" + i).disabled = false;
	}
}
