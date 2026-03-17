/* Modifications: ENH0789 */

function initCustom() {

	var page = getById("page").value;

	if (page == "TeamProducerGroupPage") {
		if (getById("prodRecAgentId1").value == null
				|| getById("prodRecAgentId1").value == "")
			disableStandardButtons(true, true, true);
		else
			disableStandardButtons(false, false, false);
		getById("prodRecCommSplit1st_Total").disabled = true;
		getById("prodRecCommSplitRen_Total").disabled = true;
		getById("prodRecProdSplit1st_Total").disabled = true;
		getById("prodRecProdSplitRen_Total").disabled = true;
	}
	if (page == "TeamID") {
		if (getById("updateProducerList").value != null)
			getById("updateProducerList").className = "buttonBig";

		if (getById("operation").value == "SEARCH"
				|| getById("operation").value == "INQUIRY") {
			disableStandardButtons(true, true, true);
			disableFieldsOfTeamId(true, true, true, true);
			disableOtherButtons(true);
		}
		if (getById("operation").value == "TEAM_ADD") {
			disableOtherButtons(true);
			disableFieldsOfTeamId(false, false, false, false);
		}

		if (getById("operation").value == "TEAM_UPDATE") {
			disableStandardButtons(true, false, true);
			disableFieldsOfTeamId(true, true, true, true);

		}
		if (getById("operation").value == "TEAM_UPDATE_ON_CLICK") {
			disableStandardButtons(false, false, false);
			disableFieldsOfTeamId(true, false, true, false);
		}
	}
}

function enableButton() {
	/*
	 * if (getById("fieldChangeInd").value == "true") {
	 * 
	 * if (getById("operation").value == "UPDATE"){ disableButtons(false,
	 * false,false); } else if (getById("operation").value == "ADD"){
	 * disableButtons(false, true, false); }
	 *  }
	 */

	if ((getById("teamDetailID").value == null || getById("teamDetailID").value == "")
			&& (getById("teamName").value == null || getById("teamName").value == "")) {
		getById("updateProducerList").disabled = true;
	} else {
		getById("updateProducerList").disabled = false;
	}
}

function disableStandardButtons(sub, del, cancl) {
	getById("submitbutton").disabled = sub;
	getById("deletebutton").disabled = del;
	getById("cancelbutton").disabled = cancl;
}

function disableFieldsOfTeamId(tmId, tmName, effectiveDte, endDte) {
	disableField("teamDetailID", tmId);
	disableField("teamName", tmName);
	disableField("effectiveDate", effectiveDte);
	disableField("endDate", endDte);
}

function disableOtherButtons(stat) {
	getById("updateProducerList").disabled = stat;
	getById("updateRecord").disabled = stat;
}

function onSubmit() {
	getById("prodRecCommSplit1st_Total").disabled = false;
	getById("prodRecCommSplitRen_Total").disabled = false;
	getById("prodRecProdSplit1st_Total").disabled = false;
	getById("prodRecProdSplitRen_Total").disabled = false;
}

function disableButtons() {
}

function calculateTotal1() {
	// enableButton();
	var total = new Number("0.0");
	for (var i = 1; i <= 10; i++) {
		var obj = getById("commFirstYear" + i);
		if (obj != null) {
			var val = parseFloat(obj.value);
			if (!isNaN(val))
				total = total + val;
		}
	}
	total = total.toFixed(2);
	getById("prodRecCommSplit1st_Total").value = total.toString() + "%";
}

function calculateTotal2() {
	// enableButton();
	var total = new Number("0.0");
	for (var i = 1; i <= 10; i++) {
		var obj = getById("commSplitRen" + i);
		if (obj != null) {
			var val = parseFloat(obj.value);
			if (!isNaN(val))
				total = total + val;
		}
	}
	total = total.toFixed(2);
	getById("prodRecCommSplitRen_Total").value = total.toString() + "%";
}

function calculateTotal3() {
	// enableButton();
	var total = new Number("0.0");
	for (var i = 1; i <= 10; i++) {
		var obj = getById("prodFirstYear" + i);
		if (obj != null) {
			var val = parseFloat(obj.value);
			if (!isNaN(val))
				total = total + val;
		}
	}
	total = total.toFixed(2);
	getById("prodRecProdSplit1st_Total").value = total.toString() + "%";
}

function calculateTotal4() {
	// enableButton();
	var total = new Number("0.0");
	for (var i = 1; i <= 10; i++) {
		var obj = getById("prodSplitRen" + i);
		if (obj != null) {
			var val = parseFloat(obj.value);
			if (!isNaN(val))
				total = total + val;
		}
	}
	total = total.toFixed(2);
	getById("prodRecProdSplitRen_Total").value = total.toString() + "%";
}

function onCancel() {
	var page = getById("page").value;
	if (page == "TeamProducerGroupPage") {
		
		for (var i = 1; i <= 10; i++) {
			getById("prodRecAgentId" + i).disabled = true;
			getById("prodRecAgentProfile" + i).disabled = true;
			getById("prodRecAgentName" + i).disabled = true;
			getById("commFirstYear" + i).disabled = true;
			getById("commSplitRen" + i).disabled = true;
			getById("prodFirstYear" + i).disabled = true;
			getById("prodSplitRen" + i).disabled = true;
		}
	}
}

function removeProducersConfirmation() {
}
