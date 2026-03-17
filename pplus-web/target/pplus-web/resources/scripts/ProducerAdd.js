/* Modifications: PP1402-14, PP1402-54, ENH1259, PPLUS-1053, PPLUS-1038, ENH1243, PPLUS-1107, PPLUS-1350, ENH1267, */
 /* 			   ENH1275, PPLUS-3553, PPLUS-3870, PPLUS-3876, PPLUS-3975, ENH1148, PPLUSDEV-4315, ENH1372, ENH1382, ENH1413, ENH1416 */

var debtMgmtGroupNumDefaultValue = "";

function initCustom()
{
	if(getById("savedCompanyCode").value=="004" || getById("savedCompanyCode").value=="014"){
		document.getElementById('mainform:prodInfoBtn').disabled = true;
		document.getElementById('mainform:npnBtn').disabled = true;
	}
	zipMandatory();
	attachZipHandlers("mainform:agentPersonalZipPrefix");
	modifyOnClickSubmitEvent();
	getById("additionalEFTAllocations").className="buttonBig";
	getById("additionalEFTAllocations").disabled = true;
	
	if (getById("paymentMethod").value == "E") {
		getById("additionalEFTAllocations").disabled = false;
		getById("eftstatus").disabled = false;
	} else {
		getById("additionalEFTAllocations").disabled = true;
		getById("eftstatus").disabled = true;
	}
	
	var payNameCode = getById("agentPersonalMprPayNameCode").value;
	var masterInd = getById("masterInd").value
	var eftOpt = getById("eftOperation").value;
	if(masterInd == "CORPORATE")
	{
		disableCorporateFields(true);
	}
	else if(masterInd == "INDIVIDUAL")
	{
		disableIndividualFields(true);
	}
	if(masterInd == "CORPORATE" || payNameCode == "N")
	{
		disableIndividualFields(true);
	}
	if((masterInd == "INDIVIDUAL" && payNameCode == "N") || payNameCode == "I"){
		disableCorporateFields(true);
		
		//ENH1382
			if (document.getElementById('mainform:agentPersonalNationalProdNo').value == "" || document.getElementById('mainform:agentPersonalNationalProdNo').value == null){
				document.getElementById('mainform:agentPersonalNationalProdNo').disabled = false;
				document.getElementById('mainform:npnBtn').disabled = true;
				 document.querySelector("#mainform\\:agentPersonalNationalProdNo").classList.remove("textInputDisabled");
				 document.getElementById('mainform:prodInfoBtn').disabled = true;
			}
			else{
				document.getElementById('mainform:agentPersonalNationalProdNo').disabled = true;
				document.getElementById('mainform:npnBtn').disabled = true;
				document.getElementById('mainform:prodInfoBtn').disabled = false;
				
			}
			
	}
	
	if((payNameCode == "I")){
			//document.getElementById('mainform:agentPersonalBirthDate').disabled = false;
			disableField("agentPersonalBirthDate", false);
		}
	
	if((payNameCode == "C")){
		
		//ENH1382
		if(document.getElementById('mainform:agentPersonalCorporateName').value != ""){
			if (document.getElementById('mainform:agentPersonalNationalProdNo').value == "" || document.getElementById('mainform:agentPersonalNationalProdNo').value == null){
				document.getElementById('mainform:agentPersonalNationalProdNo').disabled = false;
				document.getElementById('mainform:npnBtn').disabled = true;
				 document.querySelector("#mainform\\:agentPersonalNationalProdNo").classList.remove("textInputDisabled");
				 document.getElementById('mainform:prodInfoBtn').disabled = true;
			}
			else{
				document.getElementById('mainform:agentPersonalNationalProdNo').disabled = true;
				document.getElementById('mainform:npnBtn').disabled = true;
				document.getElementById('mainform:prodInfoBtn').disabled = false;
				document.getElementById('mainform:agentPersonalNationalProdNo').style.backgroundColor="#ddd";
    			document.getElementById('mainform:agentPersonalNationalProdNo').style.border="solid 1px #aaa";
			}
			}
			if (document.getElementById('mainform:agentPersonalNationalProdNo').value != "" ){
				document.getElementById('mainform:agentPersonalNationalProdNo').disabled = true;
				document.getElementById('mainform:agentPersonalNationalProdNo').style.backgroundColor="#ddd";
    			document.getElementById('mainform:agentPersonalNationalProdNo').style.border="solid 1px #aaa";
				}
				
	}
	
	if((payNameCode == "N")){
		document.getElementById('mainform:agentPersonalNationalProdNo').disabled = false;
		document.getElementById('mainform:agentPersonalNationalProdNo').style.backgroundColor="#ffffff";
		document.getElementById('mainform:agentPersonalNationalProdNo').style.border="1px solid #0000007a";
		document.getElementById('mainform:agentPersonalNationalProdNo').style.borderRadius="2px";
		document.getElementById('mainform:npnBtn').disabled = true;		
		}
	
	if(masterInd == "INDIVIDUAL" || masterInd == "CORPORATE"){
		disableMPRFields(true);
	}
	
	disableStandardButtons(true, true, true) ;
	if( masterInd != "NONE")
	{
		if(!mandatoryFldsEmpty())
		disableStandardButtons(false, true, true) ;
	}
	
	if(eftOpt == "UPDATE")
		{
		selectAmountPercentRadioOnRowSelection();
		}
	else{
		selectDefaultAmountPercentRadio();
	}
	
	if (debtMgmtGroupNumDefaultValue == "") {
		debtMgmtGroupNumDefaultValue = getById("agentPersonalDebtMgmtGroupNum").value;
	}
	//attachZipHandlers("mainform:agentPersonalZipPrefix");
	
	if (getById("submitAction").value != "") {
		getById('Submit').click();
		return;
	}
		stateCountry();
		
	//ENH1382
	
	if (document.getElementById('mainform:agentPersonalNationalProdNo').value == "" || document.getElementById('mainform:agentPersonalNationalProdNo').value == null){
		document.getElementById('mainform:prodInfoBtn').disabled = true;
	}
	else{
		document.getElementById('mainform:npnBtn').disabled = true;
	}
	var isError = true;
	var errorId = document.getElementById('errorMessages');
	if(errorId){
		var errorRow = errorId.getElementsByTagName("td");
		 if(errorRow[0].innerText.trim()!="")
		 	isError = false;
		 	}
	
	if((document.getElementById('mainform:agentPersonalAddressLine1').value != "" && 
	document.getElementById('mainform:agentPersonalAddressLine1').value != null)||(!isError)){
		document.getElementById('mainform:prodInfoBtn').disabled = true;
	}
	
}


function npnBtnOnClick()
{
	
	document.getElementById('mainform:npnBtn').onclick = function() {
		
		if (document.getElementById('mainform:agentPersonalNationalProdNo').value == "" || document.getElementById('mainform:agentPersonalNationalProdNo').value == null){
			document.getElementById('mainform:agentPersonalNationalProdNo').disabled = false;
			document.getElementById('mainform:npnBtn').disabled = false;
			 document.querySelector("#mainform\\:agentPersonalNationalProdNo").classList.remove("textInputDisabled");
			 document.getElementById('mainform:prodInfoBtn').disabled = true;
		}
		else{
			document.getElementById('mainform:agentPersonalNationalProdNo').disabled = true;
			document.getElementById('mainform:npnBtn').disabled = true;
			document.getElementById('mainform:prodInfoBtn').disabled = false;
		}
    }
	
}


function prodInfoBtnOnClick()
{
	var answer = window.confirm("You are making a fresh call to NIPR, and this call will be charged. Please choose wisely, if you still want to proceed, press OK button otherwise Cancel button.");
	if (answer) {
	    console.log("yes!");
	}
	else {
	    return false;
	}
	if (document.getElementById('mainform:agentPersonalNationalProdNo').value == "" || document.getElementById('mainform:agentPersonalNationalProdNo').value == null){
			document.getElementById('mainform:agentPersonalNationalProdNo').disabled = false;
			 document.querySelector("#mainform\\:agentPersonalNationalProdNo").classList.remove("textInputDisabled");
		}
		else{
			document.getElementById('mainform:agentPersonalNationalProdNo').disabled = true;
		}
}

function stateCountry() {
	var co = document.getElementById("mainform:agentPersonalCountryCode").value;
	var eS = document.getElementById("mainform:agentPersonalStateCode").value;

	if (co == "US") {
		document.querySelector("#mainform\\:agentPersonalStateCodeLabel").classList.add("textLabelRequired");
	}
	else {
		document.querySelector("#mainform\\:agentPersonalStateCodeLabel").classList.remove("textLabelRequired");
	}

}

function zipMandatory() {
	var co = document.getElementById("mainform:agentPersonalCountryCode").value;
	var zp = document.getElementById("mainform:agentPersonalZipPrefix").value;
	
	    if(co == "US"){
	            
	    document.querySelector("#mainform\\:agentPersonalZipPrefixLabel").classList.add("textLabelRequired");
	    }
	    else{
	        document.querySelector("#mainform\\:agentPersonalZipPrefixLabel").classList.remove("textLabelRequired");
	    }
	
	}

function selectAmountPercentRadioOnRowSelection() {
	var radioOptions = document
			.getElementsByName("additionalEFTAllocationModalDialogForm:amountPercentRadio");
	if (radioOptions) {
		for (var i = 0; i < radioOptions.length; i++) {
			var radioValue = getById("hiddenAmountPercentRadio").value;
			if (radioOptions[i].value == radioValue)
				radioOptions[i].checked = true;
		}
		blurPercentCurrencyControl(getById("allocationAmount"),
				'amountPercentRadio', 3, 2, 9, 2);
	}

}

function selectDefaultAmountPercentRadio() {
	var radioOptions = document
			.getElementsByName("additionalEFTAllocationModalDialogForm:amountPercentRadio");
	if (radioOptions) {
		for (var i = 0; i < radioOptions.length; i++) {
			if (radioOptions[i].value == "P")
				radioOptions[i].checked = true;
		}
		blurPercentCurrencyControl(getById("allocationAmount"),
				'amountPercentRadio', 3, 2, 9, 2);
	}
}

function modifyOnClickSubmitEvent(){
	var submitButton = getById("submitbutton");
	
	if(!submitButton)
		return;
	submitButton.onclick = submitOnClick_Custom;
}

function submitOnClick_Custom(){
	var today = new Date();
	var aprDate = convertStringToDate(getById("agentPersonalEffectiveDate").value);

	if(getById("hasContracts").value=="true"){
		if(today<aprDate){
			var conf = confirm("Contract/ Agreements will not be added as Contracts are future dated");
			if (conf == false)
    			return false;
		}
	}
	getById('Submit').click();
	return true;
}

function mandatoryFldsEmpty(){

 if(getById("agentPersonalEffectiveDate").value == "")
 	return true;
 if(getById("agentPersonalAgencyNumber").value == "")
 	return true;
 if(getById("agentPersonalAgentType").value == "")
 	return true;
 if(getById("agentPersonalRegionCode").value == "")
 	return true;
 if(getById("agentPersonalAddressLine1").value == "")
	 return true;
 if(getById("agentPersonalCityCode").value == "")
 	return true;
 if(getById("agentPersonalStateCode").value == "")
 	return true;
 if(getById("agentPersonalZipPrefix").value == "")
 	return true;
if(getById("agentPersonalCountryCode").value == "")
 	return true;
 if(getById("paymentMethod").value == "")
 	return true;
 if(getById("frequencyCode").value == "")
 	return true;
else
	return false;

}

function disableCorporateFields(option) {
	var payNameCode = getById("agentPersonalMprPayNameCode").value;
	var masterInd = getById("masterInd").value;
	if (masterInd == "CORPORATE" && payNameCode =="C") {
		disableField("agentPersonalCompName", false);
	} else {
		disableField("agentPersonalCompName", option);
	}
	disableField("agentPersonalCorpTaxNumber", option);

	disableField("agentPersonalCorporateName", option);
	disableField("agentPersonalNationalProdNo", option);
	disableField("agentPersonalBirthDate", option);


}

function disableIndividualFields(option)
{
	disableField("agentPersonalTaxNumber", option);
	disableField("agentPersonalLastName", option);
	disableField("agentPersonalFirstName", option);
	disableField("agentPersonalMiddleName", option);

	disableField("agentPersonalNamePrefix", option);
	disableField("agentPersonalNameSuffix", option);
	disableField("agentPersonalMprNickName", option);
	disableField("agentPersonalMprSpouseName", option);
	disableField("agentPersonalNationalProdNo", option);	
}

function disableStandardButtons(sub , del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}

function enableButtons()
{
	if (getById("paymentMethod").value == "E") {
		getById("additionalEFTAllocations").disabled = false;
		getById("eftstatus").disabled = false
	} else {
		getById("additionalEFTAllocations").disabled = true;
		getById("eftstatus").disabled = true
	}
	
	if(getById("fieldChangeInd").value == "true"){
		disableStandardButtons(false, true, false);
	}
	stateCountry();
	zipMandatory();
}

function enableEFTAllocationButtons()
{
	if (getById("eftOperation").value == "ADD" || getById("eftOperation").value == "UPDATE") {
		if (getById("fieldChangeInd").value == "true"){
			getById("refreshEFTAllocation").disabled = false ;
			getById("resetAdditionalEFT").disabled = false ;
		} else {
			getById("refreshEFTAllocation").disabled = true;
			getById("resetAdditionalEFT").disabled = true ;
		}
		
		if (getById("eftOperation").value == "UPDATE") {
			getById("removeAdditionalEFT").disabled = false ;
		} else {
			getById("removeAdditionalEFT").disabled = true ;
		}
	} else {
		getById("refreshEFTAllocation").disabled = true ;
		getById("resetAdditionalEFT").disabled = true ;
		getById("removeAdditionalEFT").disabled = true ;
	}
}

function onSubmit()
{
	if (getById("submitAction").value == "EC") {
		var conf = confirm("EFT allocations will not be used for payment if the Payment Method is not EFT");
		if (conf) {
			getById("submitAction").value = "CS";
		} else {
			getById("submitAction").value = "";
			return false;
		}
	} else if (getById("submitAction").value == "DC") {
		var conf = confirm("The producer cannot participate in debt management if commissions are held");
		if (conf) {
			getById("submitAction").value = "CS";
		} else {
			getById("submitAction").value = "";
			return false;
		}
	} else if (getById("submitAction").value == "EDC") {
		var conf = confirm("EFT allocations will not be used for payment if the Payment Method is not EFT");
		if (conf) {
			conf = confirm("The producer cannot participate in debt management if commissions are held");
			if (conf) {
				getById("submitAction").value = "CS";
			} else {
				getById("submitAction").value = "";
				return false;
			}
		} else {
			getById("submitAction").value = "";
			return false;
		}
	}
	enableFields();
	
}

function showPayInfo()
{
	var masterInd = getById("masterInd").value
	if(masterInd == "CORPORATE")
	{
		disableCorporateFields(false);
	}
	else if(masterInd == "INDIVIDUAL")
	{
		disableIndividualFields(false);
	}
}

function enableFields() {
	var masterInd = getById("masterInd").value
	if (masterInd == "INDIVIDUAL" || masterInd == "CORPORATE"){
		disableMPRFields(false);
	}
	
	if(masterInd == "CORPORATE")
	{
		disableCorporateFields(false);
	}
	else if(masterInd == "INDIVIDUAL")
	{
		disableIndividualFields(false);
	}
	else
	{
		if (getById("agentPersonalSexCode") == null)
            return;
        var sexCode = getById("agentPersonalSexCode").value
        
        if (sexCode == "E")
        {
        	disableField("agentPersonalCorpTaxNumber", false);
        }

        if (sexCode == "F" || 
             sexCode == "M")
        {
        	disableField("agentPersonalTaxNumber", false);
        }
	}
}

function showCommOptions()
{
	var masterInd = getById("masterInd").value
	if(masterInd == "CORPORATE")
	{
		disableCorporateFields(false);
	}
	else if(masterInd == "INDIVIDUAL")
	{
		disableIndividualFields(false);
	}
}

function disableAllFields(option)
{
	disableField("agentPersonalCorpTaxNumber", option);
	
	disableField("agentPersonalCompName", option);
	disableField("agentPersonalSexCode", option);
	disableField("agentPersonalNationalProdNo", option);
	disableField("agentPersonalBirthDate", option);
	
	disableField("agentPersonalTaxNumber", option);
	disableField("agentPersonalLastName", option);
	disableField("agentPersonalFirstName", option);
	disableField("agentPersonalMiddleName", option);

	disableField("agentPersonalNamePrefix", option);
	disableField("agentPersonalNameSuffix", option);
	disableField("agentPersonalMprNickName", option);
	disableField("agentPersonalMprSpouseName", option);
	disableField("agentPersonalNationalProdNo", option);
	
	disableField("agentPersonalEffectiveDate", option);
	disableField("ssnVerifyInd", option);
	disableField("agentPersonalAgentType", option);
	disableField("agentPersonalOverCtrNumber", option);
	disableField("agentPersonalCrdNumber", option);
	disableField("agentPersonalAgencyNumber", option);
	disableField("agentPersonalRegionCode", option);
	disableField("payInfoFlag", option);
	disableField("agentPersonalAddressLine1", option);
	disableField("agentPersonalAddressLine2", option);
	disableField("agentPersonalAddressLine3", option);
	disableField("agentPersonalAddressLine4", option);
	disableField("agentPersonalCityCode", option);
	disableField("agentPersonalStateCode", option);
	disableField("agentPersonalCountryCode", option);
	disableField("agentPersonalZipPrefix", option);
	disableField("agentPersonalZipSuffix", option);
	
	disableField("agentPersonalAccountNumber", option);
	disableField("agentPersonalTransitRoutingNumber", option);
	disableField("agentPersonalPayNameCode", option);
	disableField("agentPersonalMaximumAdvanceBalance", option);
	disableField("agentPersonalAdvanceInterestRateCode", option);
	disableField("netCommissionInd", option);
	disableField("agentPersonalNetCommEligibilityDate", option);
	disableField("agentPersonalProtectedCommissionLimit", option);
	disableField("agentPersonalMinCheckOverride", option);
	disableField("agentPersonalHoldCode", option);
	disableField("employeeInd", option);
	disableField("agentPersonalEoPolicyNumber", option);
	disableField("agentPersonalEoEffectiveDate", option);
	disableField("agentPersonalEoEndDate", option);
	disableField("agentPersonalUserArea1", option);
	disableField("agentPersonalUserArea2", option);
}

function agentPersonalPayNameCode_changed()
{
   	enableButtons();
	if( getById("masterInd").value != "NONE")
		return;
	
    if (getById("agentPersonalSexCode") == null)
        return;
    var sexCode = getById("agentPersonalSexCode").value  
     var payNameCode = getById("agentPersonalMprPayNameCode").value; 
    if (payNameCode =="I"|| payNameCode =="N") {
		
		getById("agentPersonalCompName").value = ''; 
	}                 
    if(sexCode == "E")
    {
    	if(getById("agentPersonalMprPayNameCode").value =="C")
    	{
    		disableField("agentPersonalCorporateName", false);
    		disableField("agentPersonalCompName", false);
    		disableField("agentPersonalFirstName", true);
    		disableField("agentPersonalMiddleName", true);
    		disableField("agentPersonalLastName", true);
    		getById("agentPersonalLastName").value = '';
    		getById("agentPersonalMiddleName").value = '';
    		getById("agentPersonalFirstName").value = '';
    		disableField("agentPersonalNamePrefix",true);
    		disableField("agentPersonalNameSuffix",true);
    		disableField("agentPersonalMprNickName", true);
    		disableField("agentPersonalMprSpouseName", true);
    	}
    	else
    	{
    	
        	disableField("agentPersonalFirstName", true);
        	disableField("agentPersonalMiddleName", true);
        	disableField("agentPersonalLastName", true);
        	disableField("agentPersonalCorporateName", true);
        	disableField("agentPersonalCompName", true);
        	disableField("agentPersonalNamePrefix",true);
    		disableField("agentPersonalNameSuffix",true);
    		disableField("agentPersonalMprNickName", true);
    		disableField("agentPersonalMprSpouseName", true);
    	}
    }
    else
    { 
    	if(getById("agentPersonalMprPayNameCode").value=="I")
    	{
    		disableField("agentPersonalCorporateName", true);
    		getById("agentPersonalCorporateName").value = '';
    		disableField("agentPersonalCompName", true);
    		getById("agentPersonalCompName").value = '';
    		disableField("agentPersonalLastName", false);
    		disableField("agentPersonalMiddleName", false)
    		disableField("agentPersonalFirstName", false);
    		disableField("agentPersonalNamePrefix",false);
    		disableField("agentPersonalNameSuffix",false);
    		disableField("agentPersonalMprNickName", false);
    		disableField("agentPersonalMprSpouseName", false);
    	}
    	else if(getById("agentPersonalMprPayNameCode").value=="N")
    	{
    	
    		disableField("agentPersonalCorporateName", false);
    		disableField("agentPersonalCompName", true);
    		disableField("agentPersonalLastName", true);
    		disableField("agentPersonalMiddleName", true);
    		disableField("agentPersonalFirstName", true);
    		getById("agentPersonalLastName").value = '';
    		getById("agentPersonalMiddleName").value = '';
    		getById("agentPersonalFirstName").value = '';
    		disableField("agentPersonalNamePrefix",true);
    		disableField("agentPersonalNameSuffix",true);
    		disableField("agentPersonalMprNickName", true);
    		disableField("agentPersonalMprSpouseName", true);
        }
    	else
    	{
    		disableField("agentPersonalCorporateName", false)
    		disableField("agentPersonalCompName", false);
    		disableField("agentPersonalLastName", true);
    		disableField("agentPersonalMiddleName", true);
    		disableField("agentPersonalFirstName", true);
    		disableField("agentPersonalNamePrefix",true);
    		disableField("agentPersonalNameSuffix",true);
    		disableField("agentPersonalMprNickName", true);
    		disableField("agentPersonalMprSpouseName", true);
    	}
    	
    }
 }

function agentPersonalSexCode_changed()
{
   	enableButtons();
	if( getById("masterInd").value != "NONE")
		return;
	
    if (getById("agentPersonalSexCode") == null)
        return;
    var sexCode = getById("agentPersonalSexCode").value
        
    if (sexCode == "E")
    {
		disableField("agentPersonalCorpTaxNumber", true);
		disableField("agentPersonalTaxNumber", true);
		
    	getById("agentPersonalCorpTaxNumber").value=getById("savedTaxId").value;
    	getById("agentPersonalTaxNumber").value="";
    }else if (sexCode == "F" || sexCode == "M" || sexCode == "N"){
		disableField("agentPersonalCorpTaxNumber", true);
		disableField("agentPersonalTaxNumber", true);

    	getById("agentPersonalTaxNumber").value = getById("savedTaxId").value;
    	getById("agentPersonalCorpTaxNumber").value="";
	}else{
    	getById("agentPersonalTaxNumber").value="";
    	getById("agentPersonalCorpTaxNumber").value="";
    	getById("agentPersonalCorporateName").value = '';
	getById("agentPersonalCompName").value = '';    
    	getById("agentPersonalLastName").value = '';
    }
    
    agentPersonalPayNameCode_changed();
}

function isAgentPlanRecordDetailGroupModalDialogRendered()
{
	var commOptionsDisplayMode = getById("commOptionsDisplayMode").value;
	return commOptionsDisplayMode == "A" 
	    || commOptionsDisplayMode == "U";
}

function prepareAgentPlanRecordDetailGroupModalDialogControls()
{
	if (!isRowSelected("AgentPersonalAgentPlan"))
	{
		if (getById("DeleteCommOptions") != null && getById("UpdateCommOptions") != null) {
			getById("DeleteCommOptions").disabled = true;
			getById("UpdateCommOptions").disabled = true;
		}
	}
	else
	{
		if (getById("DeleteCommOptions") != null && getById("UpdateCommOptions") != null) {
			getById("DeleteCommOptions").disabled = false;
			getById("UpdateCommOptions").disabled = false;
		}
	}
}

/**
 * A callback method invoked by Pay Info index table
 * when a row is selected or unselected.
 */
function onAgentPersonalAgentPlanRowSelection()
{
	prepareAgentPlanRecordDetailGroupModalDialogControls();
}

/**
 * A callback method invoked by Pay Info Detail modal dialog when it is closed.
 */
function onAgentPlanRecordDetailGroupModalDialogClose()
{
	prepareAgentPlanRecordDetailGroupModalDialogControls();
}
		
/**
 * A callback method invoked by Pay Info Detail modal dialog 
 * when its contents are submitted to the backing bean.
 */
function onAgentPlanRecordDetailGroupModalDialogSubmit()
{
}

	
function onAddCommOptions(){
	disableCorporateFields(false);
	disableIndividualFields(false);
}

function onUpdateCommOptions(){
	disableCorporateFields(false);
	disableIndividualFields(false);
}

function onDeleteCommOptions(){
	disableCorporateFields(false);
	disableIndividualFields(false);
}

function disableMPRFields(option){
	disableField("agentPersonalSexCode", option);
	disableField("agentPersonalMprPayNameCode", option);
	disableField("agentPersonalOverCtrNumber", option);
	disableField("agentPersonalUserArea1", option);
	disableField("agentPersonalBirthDate", option);
	disableField("mprPodEligibility", option);
	//disableField("prodInfoBtn", option);
	document.getElementById('mainform:prodInfoBtn').disabled = true;
}

function autoFillCityState(){
	var zipID = "mainform:agentPersonalZipPrefix";
	var cityID = "mainform:agentPersonalCityCode";
	var stateID = "mainform:agentPersonalStateCode";
	if(getById("mainform:agentPersonalCountryCode").value == "US"){
		fillStateCity(zipID, cityID, stateID);
	}
}

function showAdditionalEFTAllocationsDialog() {
	enableFields();
}

function isAdditionalEFTAllocationModalDialogRendered() {
	if (getById("isAdditionalEFTAllocationDialogVisible").value == "true") {
		return true;
	} else {
		return false;
	}
}

function prepareAdditionalEFTAllocationModalDialogControls() {
	if (getById("eftOperation").value == "ADD" || getById("eftOperation").value == "UPDATE") {
		getById("priorityNumber").disabled = false;
		getById("paymentAccount").disabled = false;
		getById("amountPercentRadio").disabled = false;
		getById("allocationAmount").disabled = false;
		getById("transRouteNumber").disabled = false;
		getById("accountNumber").disabled = false;
		getById("status").disabled = false;
	} else {
		getById("priorityNumber").disabled = true;
		getById("paymentAccount").disabled = true;
		getById("amountPercentRadio").disabled = true;
		getById("allocationAmount").disabled = true;
		getById("transRouteNumber").disabled = true;
		getById("accountNumber").disabled = true;
		getById("status").disabled = true;
	}
}

function onAdditionalEFTAllocationModalDialogClose() {

}

function onAdditionalEFTAllocationModalDialogSubmit() {

}

function onAddEFTClick() {
	updateAllocationAmount();
	enableFields();
}

function onRemoveEFTClick() {
	updateAllocationAmount();
	enableFields();
}

function onRefreshEFTClick() {
	updateAllocationAmount();
	enableFields();
}

function onResetEFTClick() {
	updateAllocationAmount();
	enableFields();
}

function updateAllocationAmount() {
	var newAllocationAmt = "";
	var allocationAmount = getById("allocationAmount").value;
	if (allocationAmount == "")
		return true;
	
	for (var i = 0; i < allocationAmount.length; i++) {
		if (allocationAmount.charAt(i) == "$" 
			|| allocationAmount.charAt(i) == "," 
			|| allocationAmount.charAt(i) == "%" 
			|| allocationAmount.charAt(i) == "("
			|| allocationAmount.charAt(i) == ")") {
			continue;
		}
		newAllocationAmt += allocationAmount.charAt(i);		
	}
	getById("allocationAmount").value = newAllocationAmt;
}

/**
 * Override the function, defined in the file jspercentcurrency.js.
 */
function blurPercentCurrencyControl(field, controller, percentPicSizeLength,
		percentPicSizePrecision, amountPicSizeLength, amountPicSizePrecision) {

	var radioName = "additionalEFTAllocationModalDialogForm:" + controller;
	var obj = getCheckedRadioByName(radioName);

	if (obj == null)
		return;
	if (obj.value == "P") { // percent field
		blurPercentControl(field, percentPicSizeLength, percentPicSizePrecision);
	} else { // amount field
		blurCurrencyControl(field, amountPicSizeLength, amountPicSizePrecision);
	}
}

	function debtManagementExclusion_changed(debtManagementExclusionObj) {
		if (debtManagementExclusionObj.checked != undefined) {
			var fieldValue;
			if (getById("debtManagementExclusion").checked)
				fieldValue = "Y";
			else
				fieldValue = "N";
			if (fieldValue == "Y") {
				var obj = getById("agentPersonalDebtMgmtGroupNum");
				if (obj != null) {
					obj.value = "";
					obj.disabled = true;
				}
			} else {
				var obj = getById("agentPersonalDebtMgmtGroupNum");
				if (obj != null) {
					obj.disabled = false;
					obj.value = debtMgmtGroupNumDefaultValue;
				}
			}
		}

	}
