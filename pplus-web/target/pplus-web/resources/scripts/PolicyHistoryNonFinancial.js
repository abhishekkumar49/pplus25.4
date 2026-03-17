/* Modifications: ENH1267 */

function initCustom() {
	disableStandardButtons(true, true, false);
	if (getById("searchType").value == "A") {
		disableField("agentId", agentId);
		disableField("startDate", startDate);
		disableField("endDate", endDate);
		disableField("histRecType", histRecType);
		disableField("fieldId", fieldId);
	}
}

function disableStandardButtons(sub , del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}

function searchOptionChanged() {
	if (getById("searchType").value == "A") {
		disableField("agentId", agentId);
		disableField("startDate", startDate);
		disableField("endDate", endDate);
		disableField("histRecType", histRecType);
		disableField("fieldId", fieldId);
	}

	if (getById("searchType").value == "B") {
		getById("agentId").value == "";
		getById("startDate").value == "";
		getById("endDate").value == "";
		getById("histRecType").value == "";
		getById("fieldId").value == "";
	}
}