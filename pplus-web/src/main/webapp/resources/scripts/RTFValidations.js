/* Modifications:ENH1273*/

function initCustom() {

	if (getById("criteriaDisabled").value == "true") {
		getById("searchBtn").disabled = true;
		disableFields(true);
	} else
		disableFields(false);
	if (getById("isPurgeButtonEnabled").value == "false")
		getById('purgeBtn').disabled = true;

}

function searchType_changed() {
	if (getById("searchType") == null)
		return;

	var fieldValue = getCheckedRadioByName("searchType").value;

	if (fieldValue == "A") {
		resetValues();
		disableFields(true);
		getById("searchCompanyCode").disabled = true;
		getById("errorCd").disabled = true;
		getById("accountId").disabled = true;
		getById("eventType").disabled = true;
		getById('searchBtn').disabled = true;
		getById('searchBtn').click();

	} else {
		disableFields(false);
	}
	if (getById("isPurgeButtonEnabled").value == "false")
		getById('purgeBtn').disabled = true;
}

function disableFields(val) {
	disableField("searchCompanyCode", val);
	disableField("accountId", val);
	disableField("errorCd", val);
	disableField("eventType", val);
}

function criteriasDisabled() {
	if (getById("criteriaDisabled").value == "true")
		return true;
	else
		return false;
}

function resetValues() {
	if (getById("accountId") != null) {
		getById("accountId").value = '';
	}
	if (getById("errorCd") != null) {
		getById("errorCd").value = '';
	}
	if (getById("eventType") != null) {
		getById("eventType").value = '';
	}
	if (getById("searchCompanyCode") != null) {
		getById("searchCompanyCode").value = '';
	}
}

function onPurgeClick() {
	var conf = confirm("Are you sure you want to purge the records?");
	if (conf)
		return true;
	else
		return false;
}
