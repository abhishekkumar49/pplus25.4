/* Modifications: ENH1267 */

function searchType_changed() {
	if (getById("searchType") == null)
		return;
	
	if (getCheckedRadioByName("searchType") != null) {
		var fieldValue = getCheckedRadioByName("searchType").value;

		if (fieldValue == "A") {
			getById("searchBtn").disabled = true;
			resetValues();
			disableFields(true);
		} else {
			getById("searchBtn").disabled = false;
			disableFields(false);
		}
	}
}

function resetValues(){
    if (getById("planCode") != null) {
        getById("planCode").value = '';
    }
    if (getById("policyStatus") != null) {
        getById("policyStatus").value = '';
    }
    if (getById("productLine") != null) {
        getById("productLine").value = '';
    }
    if (getById("productGrouping") != null) {
        getById("productGrouping").value = '';
    }
    if (getById("issueState") != null) {
        getById("issueState").value = '';
    }
    if (getById("residentState") != null) {
        getById("residentState").value = '';
    }
    if (getById("producerType") != null) {
        getById("producerType").value = '';
    }
}

function disableFields(val){
	disableField("planCode",val);
	disableField("policyStatus",val);
	disableField("productLine",val);	
	disableField("productGrouping",val);	
	disableField("issueState",val);
	disableField("residentState",val);
	disableField("producerType",val);
}
