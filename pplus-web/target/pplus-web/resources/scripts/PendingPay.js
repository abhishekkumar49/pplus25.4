/* Modifications: ENH1291, PPLUSDEV-8560, PPLUSDEV-8503 */

function initCustom() {
	disableField("startDate", true);
	disableField("endDate", true);
	disableField("mainform:account_input", true);
	if (getById("enableNextBtn").value == "Y") {
		getById("nextBtn").disabled = false;
	} else {
		getById("nextBtn").disabled = true;
	}
	if (getById("enablePrevBtn").value == "Y") {
		getById("prevBtn").disabled = false;
	} else {
		getById("prevBtn").disabled = true;
	}
}

function enableAll() {
	if (getCheckedRadioByName("dateSearchType")) {
		disableField("startDate", false);
		disableField("endDate", false);
	}
}

function enablePolicy() {
	if (getById("lowLevelSearchType").value == "E") {
		disableField("mainform:account_input", false);
	} else {
		disableField("mainform:account_input", true);
	}
}