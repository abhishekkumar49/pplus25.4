
/* Modifications: PPLUS-910, ENH1395 */

function initCustom()
{
	var page = getById("page").value;

	if (page == "PolicyGeneralTeamID") {
		// List of the element names
		const baseElements = [
			"prodRecAgentId", "prodRecAgentProfile", "prodRecAgentName",
			"commFirstYear", "commSplitRen", "prodFirstYear", "prodSplitRen"
		];

		// Loop through each base element name
		for(let j=0;j<baseElements.length;j++){
			const base = baseElements[j];
			// Loop through 1 to 10 for the occurrences
			for (let i = 1; i <= 10; i++) {
				const elementId = `${base}${i}`;
				const element = getById(elementId);
				if (element) {
					element.disabled = true;  // Disable the element
				}
			}
		}

		getById("prodRecCommSplit1st_Total").disabled = true;
		getById("prodRecCommSplitRen_Total").disabled = true;
		getById("prodRecProdSplit1st_Total").disabled = true;
		getById("prodRecProdSplitRen_Total").disabled = true;
	}
	else{
	getById("verifyOfficeProducer").className="buttonBig";
	var pageState = getById("pageState").value 
	getById("verifyOfficeProducer").disabled = true;
	if(pageState == "PAGE_INITIAL")
	{
		disableButton(true, true, true);
	}
	if(pageState == "PAGE_CHANGED")
	{
		disableButton(false, true, false);
	}
	
	if(getById("disableInsured").value=="Y")
		disableField("insuredDob", true);
	else
		disableField("insuredDob", false);
		
	
}
}

function onSubmit()
{
	getById("policyCommissionNetCommEligibilityDate").disabled = false;
	getById("policyCommissionMaximumAdvanceAmount").disabled = false;
	getById("submitClick").value="Y";
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true"){
		disableButton(false, true, false)
	}
	if(getById("servicingAgentId") != null && getById("policyCommissionServicingAgencyCode") != null){
	 if( getById("servicingAgentId").value !="" ||getById("policyCommissionServicingAgencyCode").value !="")
		getById("verifyOfficeProducer").disabled = false;
	 else
		getById("verifyOfficeProducer").disabled = true;
	}
}

function disableButton(sub, del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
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