/**Modifications: ENH1351 */

function initCustom (){
	disableButtons(true, true, true);
	if (getById("searchTypeOption").value == "A") {
		disableField("agentId", agentId);
		disableField("startDte", startDte);
		disableField("endDte", endDte);
		disableField("histRecType", histRecType);
		disableField("fieldLabel", fieldLabel);
	}
}

function disableButtons(cancel, del, sub) {
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function onSubmit() {
}

function onDelete() {
}

function searchOptionChanged() {
	if (getById("searchTypeOption").value == "A") {
		disableField("agentId", agentId);
		disableField("startDte", startDte);
		disableField("endDte", endDte);
		disableField("histRecType", histRecType);
		disableField("fieldLabel", fieldLabel);
	}

	if (getById("searchTypeOption").value == "B") {
		getById("agentId").value == "";
		getById("startDte").value == "";
		getById("endDte").value == "";
		getById("histRecType").value == "";
		getById("fieldLabel").value == "";
	}
}