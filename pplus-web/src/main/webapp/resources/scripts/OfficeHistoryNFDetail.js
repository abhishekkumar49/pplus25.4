/* Modifications: ENH1351 */

 var ACCORDION_PANEL_ID = "officeHistoryNonFinancialDetailPanel";

function initCustom() {
	disableStandardButtons(true, true, false);
	if (getById("disablingFlag").value == "Y") {
		getById("changeType").disabled = true;
		getById("userId").disabled = true;
		getById("key1").disabled = true;
		getById("key2").disabled = true;
		getById("key3").disabled = true;
		getById("key4").disabled = true;
		getById("key5").disabled = true;
		getById("processedDate").disabled = true;
		getById("processedTime").disabled = true;
		getById("field").disabled = true;
		// Add the Accordion Panel Id as below fields present under the Accordion Panel.
		getById(ACCORDION_PANEL_ID + ":" + "oldValueArea").disabled = true;
		getById(ACCORDION_PANEL_ID + ":" + "newValueArea").disabled = true;
	}
}

function disableStandardButtons(sub , del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}