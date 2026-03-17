/* Modifications: ENH1524  */
 
function initCustom() {
	getById("cloneRecord").disabled = true;
	if (getById("operation") != null && getById("operation").value == "ADD") {
		disableFields(false, false, false, false, false, false, false, false,
				false, false, false, false, false, false, false, false, false,
				false, false, false, false);
		disableButtons(false, false, false);
	} else if (getById("operation") != null
			&& getById("operation").value == "UPDATE") {
		disableFields(false, false, false, false, false, false, false, false,
				false, false, false, false, false, false, false, false, false,
				false, false, false, false);
		disableButtons(false, false, false);
		getById("cloneRecord").disabled = false;
	} else if (getById("operation") != null
			&& getById("operation").value == "CLONE") {
		disableFields(false, false, false, false, false, false, false, false,
				false, false, false, false, false, false, false, false, false,
				false, false, false, false);
		disableButtons(false, false, false);
	} else {
		disableFields(true, true, true, true, true, true, true, true, true,
				true, true, true, true, true, true, true, true, true, true, true, true);
		disableButtons(true, true, true);
	}
	if (getById("selectRow").value == "Y") {
		autoSelectFirstRow("AatrxModel_0", "AatrxModel");
	}
}

function disableFields(cycleNumber, companyCode, policyNumber, trxCode,
		reversalCode, trxAmount, mipBasicForAdvance, premBasicForAdvance,
		targetBasicForAdvance, advanceBasic, effectiveDate, processDate,
		productCode1, coverageQualifier, originatorCode, systemSorceCode,
		billOptionCode, confirmationIdInd, confirmationId, groupProcessInd, origProcessDate ) {
	disableField("cycleNumber", cycleNumber);
	disableField("companyCode", companyCode);
	disableField("policyNumber", policyNumber);
	disableField("trxCode", trxCode);
	disableField("reversalCode", reversalCode);
	disableField("trxAmount", trxAmount);
	disableField("mipBasicForAdvance", mipBasicForAdvance);
	disableField("premBasicForAdvance", premBasicForAdvance);
	disableField("targetBasicForAdvance", targetBasicForAdvance);
	disableField("advanceBasic", advanceBasic);
	disableField("effectiveDate", effectiveDate);
	disableField("processDate", processDate);
	disableField("productCode1", productCode1);
	disableField("coverageQualifier", coverageQualifier);
	disableField("originatorCode", originatorCode);
	disableField("systemSorceCode", systemSorceCode);
	disableField("billOptionCode", billOptionCode);
	disableField("confirmationIdInd", confirmationIdInd);
	disableField("confirmationId", confirmationId);
	disableField("groupProcessInd", groupProcessInd);
	disableField("origProcessDate", origProcessDate);
}

function disableButtons(sub, del, cancl) {
	getById("submitbutton").disabled = sub;
	getById("deletebutton").disabled = del;
	getById("cancelbutton").disabled = cancl;
}

function setDate(control) {
	if (control.location == undefined) {
		var eff_date_widget = PrimeFaces.widgets["effectiveDate_DateWidget"];
		var process_date_widget = PrimeFaces.widgets["processDate_DateWidget"];

		process_date_widget.input[0].value = eff_date_widget.input[0].value;
	}
}

function enableButton() {
	if (getById("fieldChangeInd").value == "true") {
		if (getById("operation").value == "ADD") {
			disableButtons(false, true, false);
		} else {
			disableButtons(false, false, false);
		}
	}
}
