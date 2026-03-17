/* Modifications: ENH1259, ENH1372 */

var ACCORDION_PANEL_ID 		= "demographicsPanel";
var COMMUNICATION_NUMBER 	= "0";
var ADDRESS 				= "1";

function initCustom()
{
	if(getById("selectedPanelIndex")==null || getById("selectedPanelIndex").value == "" ){
		disableCommNumbrFields(true, true);
		disableButtons(true,true,true);
		disableAddrType(true);
		disableFields(true, true, true, true , true , true);
		getById("cmdGetAddress").disabled=false;
	}else if(getById("selectedPanelIndex").value == ADDRESS){
		enableAddress();
	}else if(getById("selectedPanelIndex").value == COMMUNICATION_NUMBER){
		enableCommNumber();
		enableCommNumberButtons();
	}
	attachZipHandlers("mainform:demographicsPanel:zipPrefix");
	stateCountry();
	zipMandatory();
}

function disableAddrType(addressType)
{
	disableField("addressType",addressType);
}

function disableButtons(cancel, del, sub)
{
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
		else if(getById("selectedPanelIndex").value == ADDRESS && getById("operation")!=null)
		{
			checkValue(getById("operation").value);
		}
		else
		{
			disableButtons(false,true,false);
		}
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

function disableFields( physicalRefer,  referRecordType,  referAddressId,  addressDetail ,referAddressType, invalidAddressInd)
{
	disableField("physicalRefer",physicalRefer);
	disableField("referRecordType",referRecordType);
	disableField("referAddressId",referAddressId);
	disableField("referAddressType",referAddressType);
	disableField("invalidAddressInd",invalidAddressInd);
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

function onSubmit(){
	disableCommNumbrFields(false, false );
	disableFields( false, false, false, false,false, false);
	disableAddrType(false); 
}

function onDelete(){
	disableCommNumbrFields(false, false );
	disableFields( false, false, false, false,false, false);
	disableAddrType(false); 
}

function physicalRefInd_changed()
{
	if(getById("operation").value !="INQUIRY"){
		enableButton();
		var obj=getCheckedRadioInAccPanelByName("physicalRefer");
		if(obj!=null){
			if(obj.value=="P"){
				getById("cmdGetAddress").disabled=true;	
				disableFields( false, true, true, false , true, false);	
			}else if(obj.value=="R"){
				getById("cmdGetAddress").disabled=false;
				disableFields(false, false, false, true , false, true);
			}
		}
	}
}

function onCancel(){
	disableFields(true, true, true, true, true, true);
}

function referAddressOnClick(){
	disableField("addressType", false);
	return true;
}

function onAddressTabShow(){
	getById("fieldChangeInd").value = "false";
	getById("selectedPanelIndex").value = ADDRESS;
	enableAddress();
}

function onCommunicationNumberTabShow(){
	getById("fieldChangeInd").value = "false";
	getById("selectedPanelIndex").value = COMMUNICATION_NUMBER;
	enableCommNumber();
	enableCommNumberButtons();
}

function onTabChange(panel) {
	
	var selectedTabIndex = parseInt(panel.index()/2);
	if (getById("fieldChangeInd").value=="false") {
		onSelectedTabShow(selectedTabIndex);
		return true;
	}

	var conf = confirm("Do you want to Cancel your changes?")
	
	if(conf){
		var operationAddress = getById("operation").value;
		var operationCommNum = getById("operationCommNum").value;
		
		emptyPanelBar();
		getById("fieldChangeInd").value="false";

		if(getById("selectedPanelIndex").value == COMMUNICATION_NUMBER){
			getById("operationCommNum").value ="INQUIRY";		
			getById("operation").value = operationAddress;	
		}else if(getById("selectedPanelIndex").value == ADDRESS){
			getById("operation").value ="INQUIRY";
			getById("operationCommNum").value = operationCommNum;
		}
		setTimeout('submitPanel()',10);
		onSelectedTabShow(selectedTabIndex);
	}else{
		return false;
	}
}

function onSelectedTabShow(selectedTabIndex) {
	if (selectedTabIndex == COMMUNICATION_NUMBER)
		onCommunicationNumberTabShow();
	else if (selectedTabIndex == ADDRESS)
		onAddressTabShow();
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

function disableCommNumbrFields( communicationType,  communicationNum )
{
	disableField("agencyCBClientCentricDataCommunicationType", communicationType);
	disableField("agencyCBClientCentricDataCommunicationNum", communicationNum);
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

function enableAddress(){
	if(getById("operation").value =="ADD"){
		disableButtons(false,true,true);
		getById("cmdGetAddress").disabled=false;
		disableAddrType(false);	
		disableFields(false, false, false, false,false, false);
	}else if(getById("operation").value =="UPDATE"){
		disableButtons(false,false,true);
		disableAddrType(true);
		getById("cmdGetAddress").disabled=false;			
		disableFields(false, false, false, false,false, false);
	}else if(getById("operation").value =="INQUIRY"){
		disableAddrType(true);
		disableFields(true, true, true, true,true, true);
		disableButtons(true,true,true);
		getById("cmdGetAddress").disabled=true;	
	}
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

function submitPanel(){
	getById("mainform").submit();
}
function autoFillCityState(){
	var zipID = "mainform:demographicsPanel:zipPrefix";
	var cityID = "mainform:demographicsPanel:cityCode";
	var stateID = "mainform:demographicsPanel:stateCode";
	if(getById("mainform:demographicsPanel:countryCode").value == "US"){
		fillStateCity(zipID, cityID, stateID);
	}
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

