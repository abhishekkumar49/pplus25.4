function initCustom() {
	disableStandardButtons(true, true, false);
	if (getById("searchTypeOption").value == "A") {
		disableField("agentId", agentId);
		disableField("startDte", startDte);
		disableField("endDte", endDte);
		disableField("histRecType", histRecType);
		disableField("fieldLabel", fieldLabel);
	}
}

function disableStandardButtons(sub , del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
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