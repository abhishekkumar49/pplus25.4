/* Modifications: PP1402-75 */

function searchTypeOption_changed() {
	if (getCheckedRadioByName("searchTypeOption") == null)
		return;

	var fieldValue = getCheckedRadioByName("searchTypeOption").value;
	if (fieldValue == "A") {
		if (getCheckedRadioByName("dateSearchType") != null) {
			getCheckedRadioByName("dateSearchType").checked = false;
		}
		dateSearchType_changed();
		disableField('dateSearchType', true);
	} else if (fieldValue == "B") {
		disableField('dateSearchType', false)
	}
}

function dateSearchType_changed() {
	if (getCheckedRadioByName("dateSearchType") != null) {
		if (getById("startDate") != null)
			disableField('startDate', false)
		if (getById("endDate") != null)
			disableField('endDate', false)
	} else {
		getById("startDate").value = '';
		disableField('startDate', true)
		getById("endDate").value = '';
		disableField('endDate', true)
	}
}
