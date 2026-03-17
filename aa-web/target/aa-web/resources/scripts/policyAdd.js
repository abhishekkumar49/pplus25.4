/**
 ** Modifications: ENH0789 , ENH1524, ENH1452
 */
function initCustom() {
	getById("prodRecCommSplit1st_Total").disabled = true;
	getById("prodRecCommSplitRen_Total").disabled = true;
	getById("prodRecProdSplit1st_Total").disabled = true;
	getById("prodRecProdSplitRen_Total").disabled = true;
	getById("cloneRecord").disabled = true;
	if (getById("operation") == null || getById("operation").value == "") {
		disableFields();
		disableStandardButtons(true,true,true);
		disableAgentFields();
	}else if (getById("operation") != null
			&& getById("operation").value == "ADD") {
		enableAgentFields();
		disableStandardButtons(false,true,true);
	}else if(getById("operation") != null
			&& getById("operation").value == "UPDATE")
		getById("cloneRecord").disabled = false;
	
	if (getById("selectRow").value == "Y")
		autoSelectFirstRow("EatrxModel_0", "EatrxModel");
	
}

function onEffDateChange(control) {
	if (control.location == undefined) {
		var eff_date_widget = PrimeFaces.widgets["effectiveDate_DateWidget"];
		var process_date_widget = PrimeFaces.widgets["processDate_DateWidget"];
		var issue_date_widget = PrimeFaces.widgets["issueDate_DateWidget"];
		var application_date_widget = PrimeFaces.widgets["applicationDate_DateWidget"];
		var hoRecived_date_widget = PrimeFaces.widgets["hoRecivedDate_DateWidget"];
		var underAccept_date_widget = PrimeFaces.widgets["underAcceptDate_DateWidget"];
		
		process_date_widget.input[0].value = eff_date_widget.input[0].value;
		issue_date_widget.input[0].value = eff_date_widget.input[0].value;
		application_date_widget.input[0].value = eff_date_widget.input[0].value;
		hoRecived_date_widget.input[0].value = eff_date_widget.input[0].value;
		underAccept_date_widget.input[0].value = eff_date_widget.input[0].value;
	}
}

function enableButton() {
	if(getById("fieldChangeInd").value == "true"){
		if (getById("operation").value == "UPDATE"){
			disableStandardButtons(false, false,false);
		}
		else if (getById("operation").value == "ADD"){
			disableStandardButtons(false, true, false);
		}
	}
}

function disableFields() {
	
	disableField("cyclNo",true);
	disableField("companyCode",true);
	disableField("statutoryCompanyCode",true);
	disableField("policyNumber",true);
	disableField("trxCode",true);
	disableField("adminCompanyCd",true);
	disableField("planCode",true);
	disableField("issueState",true);
	disableField("applicationState",true);
	disableField("residentState",true);
	disableField("deliveryState",true);
	disableField("issueCounty",true);
	disableField("effectiveDate",true);
	disableField("processDate",true);
	disableField("issueDate",true);
	disableField("applicationDate",true);
	disableField("hoRecivedDate",true);
	disableField("underAcceptDate",true);
	disableField("productCode1",true);
	disableField("coverageQualifier",true);
	disableField("issueAge",true);
	disableField("insuredSex",true);
	disableField("insuredLastName",true);
	disableField("insuredDob",true);
	disableField("lobCode",true);
	disableField("originatorCode",true);
	disableField("servicingOffice",true);
	disableField("serviceingProdId",true);
	disableField("serviceAgentpro",true);
	disableField("trxAmt",true);
	disableField("faceAmt",true);
	disableField("modelPrem",true);
	disableField("aap",true);
	disableField("systemSourceCode",true);
	disableField("participationCode",true);
	disableField("qualificationCode",true);
	disableField("pensionCode",true);
	disableField("policyStatus",true);
	disableField("commoptionCode",true);
	disableField("premiumClassCode",true);
	disableField("billingFreq",true);
	disableField("billOptionCode",true);
	disableField("groupIndCode",true);
	disableField("advances",true);
	disableField("specialCases",true);
	disableField("jointPolicy",true);
	disableField("targetPolicy",true);
	disableField("billingCountNo",true);
	disableField("adminPolicyNo",true);
	disableField("confirmationIdind",true);
	disableField("confirmationIdName",true);
	disableField("signingAgt",true);
	disableField("planId",true);
	disableField("planName",true);
	disableField("planEffDate",true);
	disableField("groupProcessInd",true);
	disableField("teamId",true);
	disableField("origProcessDate",true);
}

function disableStandardButtons(sub, del, cancl) {
	getById("submitbutton").disabled = sub;
	getById("deletebutton").disabled = del;
	getById("cancelbutton").disabled = cancl;
}

function onSubmit(){
	getById("prodRecCommSplit1st_Total").disabled = false;
	getById("prodRecCommSplitRen_Total").disabled = false;
	getById("prodRecProdSplit1st_Total").disabled = false;
	getById("prodRecProdSplitRen_Total").disabled = false;
}

function calculateTotal1(){
	//enableButton();
	var total = new Number("0.0");
	for(var i=1;i<=10;i++){
		var obj = getById("commFirstYear"+i);
		if(obj!=null){
			var val = parseFloat(obj.value);
			if(!isNaN(val))
				total = total + val;
		}
	}
	total = total.toFixed(2);
	getById("prodRecCommSplit1st_Total").value = total.toString()+"%";
	
}
function calculateTotal2(){
	//enableButton();
	var total = new Number("0.0");
	for(var i=1;i<=10;i++){
		var obj = getById("commSplitRen"+i);
		if(obj!=null){
			var val = parseFloat(obj.value);
			if(!isNaN(val))
				total = total + val;
		}
	}
	total = total.toFixed(2);
	getById("prodRecCommSplitRen_Total").value = total.toString()+"%";
}

function calculateTotal3(){
	//enableButton();
	var total = new Number("0.0");
	for(var i=1;i<=10;i++){
		var obj = getById("prodFirstYear"+i);
		if(obj!=null){
			var val = parseFloat(obj.value);
			if(!isNaN(val))
				total = total + val;
		}
	}
	total = total.toFixed(2);
	getById("prodRecProdSplit1st_Total").value = total.toString()+"%";
}

function calculateTotal4(){
	//enableButton();
	var total = new Number("0.0");
	for(var i=1;i<=10;i++){
		var obj = getById("prodSplitRen"+i);
		if(obj!=null){
			var val = parseFloat(obj.value);
			if(!isNaN(val))
				total = total + val;
		}
	}
	total = total.toFixed(2);
	getById("prodRecProdSplitRen_Total").value = total.toString()+"%";

}

function stateChanged() {
	var issueStateChanged = getById("issueState").value;
	var residentState = getById("residentState").value;
	var applicationState = getById("applicationState").value;
	var deliveryState = getById("deliveryState").value;
	if (isRowSelected("EatrxModel")
			&& getById("isIssueStateChanged").value == "false") {
		this.residentState = issueStateChanged;
		this.applicationState = issueStateChanged;
		this.deliveryState = issueStateChanged;
		getById("isIssueStateChanged").value = true;
	} else {
		getById("residentState").value = issueStateChanged;
		getById("applicationState").value = issueStateChanged;
		getById("deliveryState").value = issueStateChanged;
	}
}

function disableAgentFields()
{ 
	for( var i=1;i<=10;i++)
	{
		getById("prodRecAgentId"+i).disabled = true; 
		getById("prodRecAgentProfile"+i).disabled = true;
		getById("commFirstYear"+i).disabled = true;
		getById("commSplitRen"+i).disabled = true;
		getById("prodFirstYear"+i).disabled = true;
		getById("prodSplitRen"+i).disabled = true;
	}
}

function enableAgentFields()
{
	for( i=1;i<=10;i++)
	{
		getById("prodRecAgentId"+i).disabled = false; 
		getById("prodRecAgentProfile"+i).disabled = false;
		getById("commFirstYear"+i).disabled = false;
		getById("commSplitRen"+i).disabled = false;
		getById("prodFirstYear"+i).disabled = false;
		getById("prodSplitRen"+i).disabled = false;
	}
}
