/* Modifications: ENH1134, T0180, PPREL14-920, PP1402-14, ENH1260, ENH1259, ENH1267, ENH1275, PPLUS-2334, PPLUS-3553, PPLUS-3870, 
  				  PPLUS-3876, PPLUS-3975, PPLUSDEV-8366, ENH1372, ENH1382 , ENH1447 */

var ACCORDION_PANEL_ID 		= "demographicsPanel";
var ALTERNATE_NAMES 		= "0";
var MASTER_RECORD_CHANGE 	= "1";
var COMMUNICATION_NUMBER 	= "2";
var ADDRESS 				= "3";
var PAYMENT_INFORMATION		= "4";

function initCustom() {
	if (getById("isShowConfirmationBoxTrue").value =="true") {
		getById('Submit').click();
		return;
	}
	getById("additionalEFTAllocations").className="buttonBig";
	getById("additionalEFTAllocations").disabled = true;
	
	if (getById("paymentMethod").value == "E") {
		getById("additionalEFTAllocations").disabled = false;
		getById("eftstatus").disabled = false;
	} else {
		getById("additionalEFTAllocations").disabled = true;
		getById("eftstatus").disabled = true;
	}
	
	if(getById("selectedPanelIndex")==null || getById("selectedPanelIndex").value == "" )
	{
		disableCommNumbrFields(true, true);
		disableButtons(true,true,true);
		disableField("addressType", true);
		disableFields(true, true, true, true , true , true, true , true);
		getById("getAddressBtn").disabled=true;	
		disableAltNameFields(true, true, true, true , true , true, true, true);
	}
	else if(getById("selectedPanelIndex").value == COMMUNICATION_NUMBER)
	{
		enableCommNumber();
		enableCommNumberButtons();
	}
	else if(getById("selectedPanelIndex").value == ADDRESS)
	{
		enableAddress();
	}	
	else if(getById("selectedPanelIndex").value == MASTER_RECORD_CHANGE)
	{
		enableButtonMaster();
	}
	else if(getById("selectedPanelIndex").value == ALTERNATE_NAMES)
	{
		enableAltName();
	}
	else if(getById("selectedPanelIndex").value == PAYMENT_INFORMATION)
	{
		enablePayInfo();
	}
	attachZipHandlers("mainform:demographicsPanel:zipPrefix");
 	stateCountry();
 	zipMandatory();
}

function stateCountry() {
	var co = document.getElementById("mainform:demographicsPanel:countryCode").value;
	var eS = document.getElementById("mainform:demographicsPanel:stateCode").value;

	if (co == "US") {

		document.getElementById("mainform:demographicsPanel:stateCodeLabel").classList.add("textLabelRequired");
	}
	else {
		document.getElementById("mainform:demographicsPanel:stateCodeLabel").classList.remove("textLabelRequired");
	}

}

function zipMandatory() {
	var co = document.getElementById("mainform:demographicsPanel:countryCode").value;
	var zp = document.getElementById("mainform:demographicsPanel:zipPrefix").value;
	
	if(co == "US"){
	            
	    document.querySelector("#mainform\\:demographicsPanel\\:zipPrefixLabel").classList.add("textLabelRequired");
	 }
	 else{
	       document.querySelector("#mainform\\:demographicsPanel\\:zipPrefixLabel").classList.remove("textLabelRequired");
	    }
	
}


function enablePayInfo(){
	if(getById("fieldChangeInd").value == "true")	
		disableButtons(false,true,false);
	else
		disableButtons(true,true,true);
	
		var eftOpt = getById("eftOperation").value;
	if (eftOpt == "UPDATE") {
		selectAmountPercentRadioOnRowSelection();
	} else {
		selectDefaultAmountPercentRadio();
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

function enableAltName(){
	if(getById("operationProdAltNames").value =="ADD"){
		disableAltNameFields(false, false, false, false, false, false, false, true);
	}else if(getById("operationProdAltNames").value =="UPDATE" && getCheckedRadioInAccPanelByName("indvCordInd") != null){
		if(getCheckedRadioInAccPanelByName("indvCordInd").value=="I"){
			disableAltNameFields(false, true, false, false, false, false, false, true);
		}else if(getCheckedRadioInAccPanelByName("indvCordInd").value=="C"){
			disableAltNameFields(false, true, true, true, true, true, true, false);
		}
	}else if(getById("operationProdAltNames").value =="INQUIRY"){
		disableAltNameFields(true, true, true, true , true , true, true, true);
	}
}

function disableAltNameFields(indvCordInd, aprNameType, prefix, firstName, middleName, lastName, suffix, corporateName ){
	disableField("indvCordInd", indvCordInd);
	disableField("producerAlternateNamesNameRecordsAprNameType", aprNameType);
	disableField("producerAlternateNamesNameRecordsPrefix", prefix);
	disableField("producerAlternateNamesNameRecordsFirstName", firstName);
	disableField("producerAlternateNamesNameRecordsMiddleName", middleName);
	disableField("producerAlternateNamesNameRecordsLastName", lastName);
	disableField("producerAlternateNamesNameRecordsSuffix", suffix);
	disableField("producerAlternateNamesNameRecordsCorporateName", corporateName);
}

function disableButtons(cancel, del, sub){
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true"){
		if(getById("selectedPanelIndex").value == COMMUNICATION_NUMBER)
		{
			checkValue(getById("operationCommNum").value);
		}	
		else if(getById("selectedPanelIndex").value == ADDRESS && getById("operationAddress")!=null)
		{
			checkValue(getById("operationAddress").value);
		}
		else
		{
			disableButtons(false,true,false);
		}
	}
	
	if (getById("paymentMethod").value == "E") {
		getById("additionalEFTAllocations").disabled = false;
		getById("eftstatus").disabled = false;
	} else {
		getById("additionalEFTAllocations").disabled = true;
		getById("eftstatus").disabled = true;
	}
		stateCountry();
		zipMandatory();
}

function checkValue(val){
	if(val == "UPDATE"){
		disableButtons(false,false,false);
	}else{
		disableButtons(false,true,false);
	}	
}

function disableCommNumbrFields( communicationType,  communicationNum )
{
	disableField("agentPersonalClientCentricDataCommunicationType", communicationType);
	disableField("agentPersonalClientCentricDataCommunicationNum", communicationNum);
}

function onSubmit(){
	disableCommNumbrFields(false, false );
	disableFields( false, false, false, false , false , false, false , false);
	disableField("addressType", false); 
	disableField("masterRecordChangeBirthDate",false);
	disableField("producerAlternateNamesNameRecordsAprNameType", false);
	if(getById("isShowConfirmationBoxTrue").value=="true")
	{
		var conf = confirm("EFT allocations will not be used for payment if the Payment Method is not EFT");
		if(conf)
		{
			return true;			
		}
		else
		{
			getById("isShowConfirmationBoxTrue").value="false";
			return false;
		}
	}
}


function onDelete(){
	disableCommNumbrFields(false, false ); 
	disableFields( false, false, false, false , false , false, false , false);
	disableField("addressType", false);
	disableField("producerAlternateNamesNameRecordsAprNameType", false);
}

function enableRepAgreemInd(){
	if(getById("producerProfile")!=null && getById("producerProfile").value!="")
		disableField("replaceAgreementInd",false);
	else 
		disableField("replaceAgreementInd",true);
	enableButton();
}
function disableFields( physicalRefer,  referRecordType,  referAddressId,  addressDetail , referAddressType, producerProfile, invalidAddressInd , doNotMail)
{
	/*disableField("physicalRefer",physicalRefer);*/
	disableField("referRecordType",referRecordType);
	disableField("referAddressId",referAddressId);
	disableField("referAddressType",referAddressType);
	if(getById("operationAddress").value=="UPDATE" && getById("AddressMainAgentAddress_SelectedRows")!=null ){	
		disableField("producerProfile", true);
		getById("getAgreementBtn").disabled=true;
		if(getById("producerProfile").value==""){
			disableField("effectiveDate", true);
			disableField("replaceAgreementInd", true);
		}
	}else{
		disableField("producerProfile",producerProfile);
		getById("getAgreementBtn").disabled=referRecordType;
	}
	disableField("invalidAddressInd",invalidAddressInd);
	disableField("doNotMail" , doNotMail);
	disableField("addressLine1",addressDetail);
	disableField("addressLine2",addressDetail);
	disableField("addressLine3",addressDetail);
	disableField("addressLine4",addressDetail);
	disableField("cityCode",addressDetail);
	disableField("stateCode",addressDetail);
	disableField("countryCode",addressDetail);
	disableField("zipPrefix",addressDetail);
	disableField("zipSuffix",addressDetail);
}

function indvCordInd_changed(){
	if(getCheckedRadioInAccPanelByName("indvCordInd") == null)
		return;
	
	if(getById("operationProdAltNames")!=null && getById("operationProdAltNames").value!="" && getById("operationProdAltNames").value !="INQUIRY"){
		enableButton();
	}
	if(getById("ProducerAlternateNamesNameRecords_SelectedRows") == null || getById("ProducerAlternateNamesNameRecords_SelectedRows").value == ""){
		if(getCheckedRadioInAccPanelByName("indvCordInd").value=="I" && getById("operationProdAltNames").value !="INQUIRY"){
			disableAltNameFields(false, false, false, false, false, false, false, true);
		} else if(getCheckedRadioInAccPanelByName("indvCordInd").value=="C" && getById("operationProdAltNames").value !="INQUIRY"){
			disableAltNameFields(false, false, true, true, true, true, true, false);
		}
	} else {
		if(getCheckedRadioInAccPanelByName("indvCordInd").value=="I"){
			disableAltNameFields(false, true, false, false, false, false, false, true);
		}else if(getCheckedRadioInAccPanelByName("indvCordInd").value=="C"){
			disableAltNameFields(false, true, true, true, true, true, true, false);
		}
	}
}

function physicalRefInd_changed()
{
	
	if(getById("operationAddress")!=null && getById("operationAddress").value!="" && getById("operationAddress").value !="INQUIRY"){
		enableButton();
		if(getCheckedRadioInAccPanelByName("physicalRefer")==null)
			return;
		if(getCheckedRadioInAccPanelByName("physicalRefer").value=="P")
		{
			getById("getAddressBtn").disabled=true;	
			/*getById("referRecordType").value = "";
			getById("referAddressId").value = "";
			getById("referAddressType").value = "";
			getById("producerProfile").value = "";*/
			disableFields( false, true, true, false , true, true, false , false);	
		}else if(getCheckedRadioInAccPanelByName("physicalRefer").value=="R")
		{
			getById("getAddressBtn").disabled=false;
			disableFields(false, false, false, true , false,false, true , true);
		}
		else if(getCheckedRadioInAccPanelByName("physicalRefer").value=="N"){
			getById("getAddressBtn").disabled=false;
			disableFields( false, true, true, false , true, true, false , false);
		}
	}
}

function masterRecordChangePayNameCode_changed()
{
	enableButtonMaster();
   	
   	var obj = getCheckedRadioInAccPanelByName("masterRecordChangeSexCode");
	if(obj==null)
		return;    
    var sexCode = obj.value 
    if(sexCode == "E"){
    	if(getById("masterRecordChangePayNameCode").value =="C"){
    		disableField("masterRecordChangeCorporateName", false);
    		disableField("masterRecordChangeLastName", true);
    		disableField("masterRecordChangeFirstName", true);
    		disableField("masterRecordChangeMiddleName", true);
    		disableField("masterRecordChangeNamePrefix", true);
        	disableField("masterRecordChangeNameSuffix", true);
        	disableField("masterRecordChangeNickName", true);
        	disableField("masterRecordChangeSpouseName", true);
    	}
    	else{
    		disableField("masterRecordChangeLastName", true);
    	    disableField("masterRecordChangeCorporateName", true);
    	    disableField("masterRecordChangeFirstName", true);
    	    disableField("masterRecordChangeMiddleName", true);
    	    disableField("masterRecordChangeNamePrefix", true);
        	disableField("masterRecordChangeNameSuffix", true);
        	disableField("masterRecordChangeNickName", true);
        	disableField("masterRecordChangeSpouseName", true);
    		}
    }else{
    	if(getById("masterRecordChangePayNameCode").value=="I"){
    		disableField("masterRecordChangeCorporateName", true);
    		disableField("masterRecordChangeLastName", false)
    		disableField("masterRecordChangeMiddleName", false);
    		disableField("compName", true);
    		disableField("masterRecordChangeFirstName", false);
    		disableField("masterRecordChangeNamePrefix", false);
        	disableField("masterRecordChangeNameSuffix", false);
        	disableField("masterRecordChangeNickName", false);
        	disableField("masterRecordChangeSpouseName", false);
    	}
    	else if(getById("masterRecordChangePayNameCode").value=="N"){
    		disableField("masterRecordChangeCorporateName", false)
    		disableField("masterRecordChangeLastName", true);
    		disableField("compName", true);
    		disableField("masterRecordChangeFirstName", true);
    		disableField("masterRecordChangeMiddleName", true);
    		disableField("masterRecordChangeNamePrefix", true);
        	disableField("masterRecordChangeNameSuffix", true);
        	disableField("masterRecordChangeNickName", true);
        	disableField("masterRecordChangeSpouseName", true);
        }else if (getById("masterRecordChangePayNameCode").value=="C"){
        	disableField("masterRecordChangeLastName", true);
    	    disableField("masterRecordChangeCorporateName", true);
    	    disableField("masterRecordChangeFirstName", true);
    	    disableField("masterRecordChangeMiddleName", true);
    	    disableField("masterRecordChangeNamePrefix", true);
        	disableField("masterRecordChangeNameSuffix", true);
        	disableField("masterRecordChangeNickName", true);
        	disableField("masterRecordChangeSpouseName", true);
        	
        }
    }
 }

function processSexCodeChange() {
	var birthdate="";
	var obj = getCheckedRadioInAccPanelByName("masterRecordChangeSexCode");
	if(obj==null)
		return;
	
	if(getById("fieldChangeInd").value == "true")
		disableButtons(false,true,false);
	
	var sexCodeValue = obj.value;
	if( sexCodeValue == "E"){
		if(	getById("masterRecordChangeCorptaxnum").innerHTML == ""){	
			getById("masterRecordChangeCorptaxnum").innerHTML = getById("masterRecordChangeTaxNumber").innerHTML;		
			getById("masterRecordChangeTaxNumber").innerHTML = "";
			disableButtons(false,true,false);	
		}
		if(getById("fieldChangeInd").value == "false")
			birthdate = "";
		else if(!getById("masterRecordChangeBirthDate").isDisabled)
			birthdate = getById("masterRecordChangeBirthDate").value;
			
		getById("masterRecordChangeBirthDate").value = "";
		disableField("masterRecordChangeBirthDate",true);
	}
	else{
		disableField("masterRecordChangeBirthDate",false);
		if(getById("masterRecordChangeTaxNumber").innerHTML == ""){
			getById("masterRecordChangeTaxNumber").innerHTML = getById("masterRecordChangeCorptaxnum").innerHTML;
			getById("masterRecordChangeCorptaxnum").innerHTML = "";
			disableButtons(false,true,false);			
		}
		if(getById("masterRecordChangeBirthDate") != null && getById("masterRecordChangeBirthDate").value != "")
			birthdate = getById("masterRecordChangeBirthDate").value;
		getById("masterRecordChangeBirthDate").value = birthdate; 
	}
	masterRecordChangePayNameCode_changed();
}

function enableButtonMaster(){
	if(getById("fieldChangeInd").value == "true")		
		disableButtons(false,true,false);						
	else if(getById("addressDelete").value == "yes"){
		disableButtons(false,false,true);
		getById("addressDelete").value == "no";
	}
	else if(getById("commNumDelete").value == "yes"){
		disableButtons(false,false,true);
		getById("commNumDelete").value == "no";
	}
	else if(getById("prodAltNameDelete").value == "yes"){
		disableButtons(false,false,true);
		getById("prodAltNameDelete").value == "no";
	}
	else
		disableButtons(true,true,true);
}

function onCommunicationNumberTabShow(){
	getById("fieldChangeInd").value = "false";
	getById("selectedPanelIndex").value = COMMUNICATION_NUMBER;
	enableCommNumber();
	enableCommNumberButtons();
}

function onAddressTabShow(){
	getById("fieldChangeInd").value = "false";
	getById("selectedPanelIndex").value = ADDRESS;
	enableAddress();
}

function onMasterRecordChangeTabShow(){
	getById("fieldChangeInd").value = "false";
	getById("selectedPanelIndex").value = MASTER_RECORD_CHANGE;
	enableButtonMaster();
	getById("deletebutton").disabled = true;
}

function onAlternateNameTabShow(){
	getById("fieldChangeInd").value = "false";
	getById("selectedPanelIndex").value = ALTERNATE_NAMES;
	enableAltName();
}

function onPayInfoTabShow(){
	getById("fieldChangeInd").value = "false";
	getById("selectedPanelIndex").value = PAYMENT_INFORMATION;
	enablePayInfo();
}

function onCancel(){
	disableCommNumbrFields(true, true ); 
	disableFields( true, true, true, true , true , true, true , true);
	disableField("masterRecordChangeSexCode", true);
	disableField("masterRecordChangeNationalProdNo", true);
	disableField("masterRecordChangeNamePrefix", true);
	disableField("masterRecordChangeFirstName", true);
	disableField("masterRecordChangeMiddleName", true);
	disableField("masterRecordChangeLastName", true);
	disableField("masterRecordChangeNameSuffix", true);
	disableField("masterRecordChangeNickName", true);
	disableField("masterRecordChangeSpouseName", true);
	disableField("masterRecordChangeCorporateName", true);
	disableField("masterRecordChangeBirthDate", true);
}

function enableCommNumber(){
	if(getById("operationCommNum").value =="ADD"){
		disableCommNumbrFields(false, false);
	}else if(getById("operationCommNum").value =="UPDATE"){
		disableCommNumbrFields(true, false);
	}else if(getById("operationCommNum").value =="INQUIRY"){
		disableCommNumbrFields(true, true);
	}else if(getById("operationCommNum").value =="MAX_REC"){
		disableCommNumbrFields(true, true);
		getById("add").disabled=true;
	}
}

function enableCommNumberButtons(){
	if(getById("operationCommNum").value =="UPDATE")
		disableButtons(false,false,true);	
	else if(getById("operationCommNum").value =="ADD")
		disableButtons(false,true,true);
	else
		disableButtons(true,true,true);
		
	if(getById("operationCommNum").value =="MAX_REC"){
		getById("add").disabled=true;
	}
}

function inquireAddress(){
	disableField("addressType", false);
}

function enableAddress(){
	zipMandatory();
   if(getById("operationAddress")==null || getById("operationAddress").value=="" || getById("operationAddress").value =="INQUIRY"){
	   disableField("addressType", true);
		disableFields(true, true, true, true , true , true, true , true);
		disableButtons(true,true,true);
		getById("getAddressBtn").disabled=true;	
	}else if(getById("operationAddress").value =="ADD"){
		disableButtons(false,true,true);
		getById("getAddressBtn").disabled=false;
		disableField("addressType", false);	
		disableFields(false, false, false, false , false, false, false , false);
		physicalRefInd_changed()
	}else if(getById("operationAddress").value =="UPDATE"){
		disableButtons(false,false,true);
		disableField("addressType", true);
		getById("getAddressBtn").disabled=false;			
		disableFields(false, false, false, false , false,true, false , false);
		physicalRefInd_changed();
		if(getById("AddressMainAgentAddress_SelectedRows")!=null && getById("AddressMainAgentAddress_SelectedRows")!=""){	
			disableField("producerProfile", true);
			/*if(getById("addressType").value == '01'){
				disableField("mainform:demographicsPanel:physicalRefer:1", true);
    			}*/
		}
	}
}

function onTabChange(panel) {
	
	var selectedTabIndex = parseInt(panel.index()/2);
	if (getById("fieldChangeInd").value=="false") {
		onSelectedTabShow(selectedTabIndex);
		return true;
	}

	var conf = confirm("Do you want to Cancel your changes?")
	
	if(conf){
		var agentPersonalClientCentricData_SelectedRows = getById("AgentPersonalClientCentricData_SelectedRows").value;
		var addressMainAgentAddress_SelectedRows	    = getById("AddressMainAgentAddress_SelectedRows").value;	
		var operationAddress = getById("operationAddress").value;
		var operationCommNum = getById("operationCommNum").value;
		
		emptyPanelBar();
		getById("fieldChangeInd").value="false";
		getById("operationMasterRecCh").value = "RESET";
		getById("operationPayInformation").value = "RESET";

		if(getById("selectedPanelIndex").value == COMMUNICATION_NUMBER){
			getById("operationCommNum").value ="INQUIRY";		
			getById("operationAddress").value = operationAddress;	
		}else if(getById("selectedPanelIndex").value == ADDRESS){
			getById("operationAddress").value ="INQUIRY";
			getById("operationCommNum").value = operationCommNum;
		}
		submitPanel();
		setTimeout('submitPanel()',10);
		onSelectedTabShow(selectedTabIndex);
	}else{
		return false;
	}
}

function submitPanel(){
	getById("mainform").submit();
}

function emptyPanelBar(){
	var objList = getById("mainform");
	for(var i=0;i<objList.length;i++){
		if(objList.elements[i].tagName=="INPUT"){
			var obj = objList.elements[i];
			if(obj.type=="text")
				obj.value="";
			else if(obj.type=="radio" || obj.type=="checkBox")
				obj.checked=false;
		}else if(objList.elements[i].tagName=="SELECT"){
			var obj = objList.elements[i];
			obj.selectedIndex=0;
		}
	}
}

function onSelectedTabShow(selectedTabIndex) {
	if (selectedTabIndex == MASTER_RECORD_CHANGE)
		onMasterRecordChangeTabShow();
	else if (selectedTabIndex == COMMUNICATION_NUMBER)
		onCommunicationNumberTabShow();
	else if (selectedTabIndex == ADDRESS)
		onAddressTabShow();
	else if (selectedTabIndex == ALTERNATE_NAMES)
		onAlternateNameTabShow();
	else if (selectedTabIndex == PAYMENT_INFORMATION)
			onPayInfoTabShow();
}

function prepareAgreementDisplayGroupModalDialogControls(){
	
}
/**
 * @return A flag indicating whether the Rules Lookup Input 
 *         modal dialog should be displayed.
 */
function isAgreementDisplayGroupModalDialogRendered()
{
	var agreementIndexDialogVisible = getById("agreementIndexDialogVisible").value;
	return agreementIndexDialogVisible == "true";
}

/**
 * A callback method invoked by the Agreement Index
 * modal dialog when it is submitted.
 */
function onAgreementDisplayGroupModalDialogSubmit()
{
	
}

/**
 * A callback method invoked by the Agreement Index
 * modal dialog when it is closed.
 */
function onAgreementDisplayGroupModalDialogClose()
{
	
}

function replaceAgreementInd_changed()
{
    if (getById("replaceAgreementInd") == null)
        return;
    var fieldValue;
	if (getById("replaceAgreementInd").checked)
	    fieldValue = "Y";
    else
	    fieldValue = "N";
	
	if (fieldValue == "N" && getById("replaceAgreementInd").disabled != true)
		enableDate("effectiveDate");
	else
		disableDate("effectiveDate");
    
}

/**
 * Override the Helper function, defined in the file common.js, which provides
 * the uniform access to DOM elements. If a secure proxy matching the given id
 * exists, the proxy is returned. Otherwise, the actual element is returned, or
 * null, if the element is not found.
 */
function getById(id) {
	
	if (getByExactId("_proxy_" + id) != null)
		return getByExactId("_proxy_" + id)
	else if (getByExactId("_proxy_" + ACCORDION_PANEL_ID + ":" + id) != null)
		return getByExactId("_proxy_" + ACCORDION_PANEL_ID + ":" + id)
	else if (getByExactId(id) != null)
		return getByExactId(id)
	else if (getByExactId(ACCORDION_PANEL_ID + ":" + id) != null)
		return getByExactId(ACCORDION_PANEL_ID + ":" + id)
}

function getCheckedRadioInAccPanelByName(name) {
	return getCheckedRadioByName(ACCORDION_PANEL_ID + ":" + name);
}

function autoFillCityState(){
	var zipID = "mainform:demographicsPanel:zipPrefix";
	var cityID = "mainform:demographicsPanel:cityCode";
	var stateID = "mainform:demographicsPanel:stateCode";
	if(getById("mainform:demographicsPanel:countryCode").value == "US"){
		fillStateCity(zipID, cityID, stateID);
	}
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

function onAddEFTClick() {
	updateAllocationAmount();
}

function onRemoveEFTClick() {
	updateAllocationAmount();
}

function onRefreshEFTClick() {
	updateAllocationAmount();
}

function onResetEFTClick() {
	updateAllocationAmount();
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

function onAddProducerNameClick() {
	disableField("producerAlternateNamesNameRecordsAprNameType", false);
}
