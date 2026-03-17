/* Modifications: T0180, PPLUS-1504 */

var ACCORDION_PANEL_ID 								= "producerAccountsPanel";
var PRODUCER_FINANCIAL_ACCOUNT_INDEX_MAINTENANCE	= "0";
var PRODUCER_BALANCES 								= "1";

function initCustom() {
	
	var selectedPanelIndex= getById("selectedPanelIndex").value;	
	disableButtons(true,true,true);		
	
	if (selectedPanelIndex == PRODUCER_FINANCIAL_ACCOUNT_INDEX_MAINTENANCE) {
		
		if (getById("producerFinancialAccountIndex") != null) {
			getById("maintain").disabled = true;
			getById("add").disabled = true;
		} else if (getById("producerFinancialAccountMaintenance") != null) {
			if (getById("operation").value == "ADD")
				disableButtons(true, true, false);
		}
	}
	
	if(getById("accountType").value!=null&&getById("operation").value!=null&&(getById("operation").value=="UPDATE"||getById("operation").value=="ADD"))	
	{
		getById("prodfaModelMinAcctBal").disabled=true;
		if(getById("accountType").value=="A"||getById("accountType")=="N")
		{
			getById("prodfaModelMaxAcctBal").disabled=false ;
		}
		else {
			getById("prodfaModelMaxAcctBal").disabled=true;
		}
	}
	if(getById("operation").value!=null&&getById("operation").value=="UPDATE")
	{
		getById("prodfaModelMinAcctBal").disabled=true;
		if((getById("minMaxStatus").value=="Y")&&(getById("accountType").value=="A"||getById("accountType")=="N"))
		{
			getById("prodfaModelMaxAcctBal").disabled=true ;
		}
		else if(!(getById("minMaxStatus").value=="Y")&&(getById("accountType").value=="A"||getById("accountType")=="N"))
		{
			getById("prodfaModelMaxAcctBal").disabled=false;
		}
		else getById("prodfaModelMaxAcctBal").disabled=true ;
	}
}

function disableButtons(cancel, del, sub){
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function onProdfacompfaModelRowSelection(tableRow, isSelected){  
	if(isSelected){
  		getById("maintain").disabled = false;
  		disableButtons(true,false,true);
  	}
	else{
 		getById("maintain").disabled = true;
 		disableButtons(true,true,true);
 	}
}

function accountIdChanged(){
	if(getById("addAccountId") != null){
		if(getById("addAccountId").value == " " )
			getById("add").disabled = true;
		else
			getById("add").disabled = false;
	}
}

function enableButton() {

	var selectedPanelIndex = getById("selectedPanelIndex").value;

	if (getById("fieldChangeInd").value == "true") {
		if ((selectedPanelIndex == PRODUCER_FINANCIAL_ACCOUNT_INDEX_MAINTENANCE && getById("producerFinancialAccountMaintenance") != null)
				|| selectedPanelIndex == PRODUCER_BALANCES) {
			disableButtons(false, true, false);
		}
	}
}

function onSubmit(){     
	 return true;
}

function deferralDefinitionChanged(){
	if(getById("fieldChangeInd").value == "true")	
		disableButtons(false,true,false);	
	var radioStatus = getCheckedRadioInAccPanelByName("deferralDefinition") ;	
	if (radioStatus == null){
		disableField("agentPersonalAgentPersonalDeferredCommissionAreaDeferralAmtPct" , true)
		return;
	}
	else
		disableField("agentPersonalAgentPersonalDeferredCommissionAreaDeferralAmtPct" , false)
		
}

function payoffDefinition1Changed(){
	if(getById("fieldChangeInd").value == "true")	
		disableButtons(false,true,false);		
	var radioStatus = getCheckedRadioInAccPanelByName("payoffDefinition1") ;	
	if (radioStatus == null){
		disableField("agentPersonalPayoffAmtPct1" , true)
		return;
	}
	else 
		disableField("agentPersonalPayoffAmtPct1" , false)
            
}

function payoffDefinition2Changed(){
	if(getById("fieldChangeInd").value == "true")
		disableButtons(false,true,false);
		
	var radioStatus = getCheckedRadioInAccPanelByName("payoffDefinition2") ;	
	if (radioStatus == null){
		disableField("agentPersonalPayoffAmtPct2" , true)
		return;
	}
	else 
		disableField("agentPersonalPayoffAmtPct2" , false)
            
}

function onFinancialAccountBalanceTabShow() {
	disableButtons(true, true, true);
	getById("selectedPanelIndex").value = PRODUCER_BALANCES;
}

function onFinancialAccountIndexTabShow() {
	accountIdChanged();
	getById("selectedPanelIndex").value = PRODUCER_FINANCIAL_ACCOUNT_INDEX_MAINTENANCE;
	initCustom();
	disableButtons(true, true, true);
}

function onFinancialAccountMaintenanceTabShow() {
	disableButtons(true ,true, true);
	getById("selectedPanelIndex").value = PRODUCER_FINANCIAL_ACCOUNT_INDEX_MAINTENANCE;
}

function onCancel(){

	if(getById("selectedPanelIndex").value == PRODUCER_BALANCES){	
	    
		disableField("agentPersonalProtectedCommissionLimit" , true)

		disableField("payoffType1" , true)
		disableField("interestRateCode1" , true)
		disableField("frequencyCode1" , true)
		disableField("payoffDefinition1" , true)
		disableField("agentPersonalPayoffAmtPct1" , true)
		disableField("payoffRule1" , true)
		
		disableField("payoffType2" , true)
		disableField("interestRateCode2" , true)
		disableField("frequencyCode2" , true)
		disableField("payoffDefinition2" , true)
		disableField("agentPersonalPayoffAmtPct2" , true)
		disableField("payoffRule2" , true)
		
		disableField("deferralType" , true)
		disableField("interestRateCode" , true)
		disableField("frequencyCode" , true)
		disableField("deferralDefinition" , true)
		disableField("agentPersonalAgentPersonalDeferredCommissionAreaDeferralAmtPct" , true)
		
		disableField("advanceInterestRateCode" , true)
		disableField("agentPersonalMaximumAdvanceBalance" , true)
				
	}
}

function onTabChange(panel){
	
	var selectedTabIndex = parseInt(panel.index()/2);
	
	if (getById("fieldChangeInd").value=="false") {
		onSelectedTabShow(selectedTabIndex);
		return true;
	}

	var conf = confirm("Do you want to Cancel your changes?")
	
	if(conf){
		if(getById("ProdfacompfaModel_SelectedRows")!=null)
			var prodfacompfaModel_SelectedRows = getById("ProdfacompfaModel_SelectedRows").value;
		emptyPanelBar();
		getById("fieldChangeInd").value="false";
		if(getById("ProdfacompfaModel_SelectedRows")!=null){
			getById("ProdfacompfaModel_SelectedRows").value = prodfacompfaModel_SelectedRows;
			clearAllSelections("ProdfacompfaModel");
		}
		onLoadMain();
		onSelectedTabShow(selectedTabIndex);
	}else{
		return false;
	}
}

function onSelectedTabShow(selectedTabIndex) {

	if (selectedTabIndex == PRODUCER_FINANCIAL_ACCOUNT_INDEX_MAINTENANCE) {
		if (getById("producerFinancialAccountIndex") != null)
			onFinancialAccountIndexTabShow();
		else if (getById("producerFinancialAccountMaintenance") != null)
			onFinancialAccountMaintenanceTabShow();
	} else if (selectedTabIndex == PRODUCER_BALANCES)
		onFinancialAccountBalanceTabShow();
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

/**
 * Override the function, defined in the file jspercentcurrency.js.
 */
function blurPercentCurrencyControl(field, controller, percentPicSizeLength,
		percentPicSizePrecision, amountPicSizeLength, amountPicSizePrecision) {
	
	var obj = getCheckedRadioInAccPanelByName(controller);
	if (obj == null)
		return;
	if (obj.value == "P") { // percent field
		blurPercentControl(field, percentPicSizeLength, percentPicSizePrecision);
	} else { // amount field
		blurCurrencyControl(field, amountPicSizeLength, amountPicSizePrecision);
	}
}

function getCheckedRadioInAccPanelByName(name) {
	return getCheckedRadioByName(ACCORDION_PANEL_ID + ":" + name);
}