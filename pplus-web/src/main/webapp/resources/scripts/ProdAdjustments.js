/* Modifications: T0180, PPREL14-682, ENH1243, PPLUS-1505 */

var ACCORDION_PANEL_ID 		= "producerAdjustmentsPanel";
var FINANCIAL_MAINTENANCE 	= "-1";
var BALANCE_ADJUSTMENTS 	= "-1";
var PRE_CALC_ADJUSTMENTS 	= "-1";

function onSubmit(){
	if(getById("selectedPanelIndex").value == BALANCE_ADJUSTMENTS)
		onSubmitBalAdj();
	else if(getById("selectedPanelIndex").value == PRE_CALC_ADJUSTMENTS)
		onSubmitPreCalc();
	else
		onSubmitFinMain();
}

function onDelete(){
	if(getById("selectedPanelIndex").value == BALANCE_ADJUSTMENTS)
		onDeleteBalAdj();
	else if(getById("selectedPanelIndex").value == PRE_CALC_ADJUSTMENTS)
		onDeletePreCalc();
	else
		onDeleteFinMain();
}

function initCustom(){
	setPanelsIndex();
	if(getById("selectedPanelIndex").value == null || getById("selectedPanelIndex").value =="")
		getById("selectedPanelIndex").value = PRE_CALC_ADJUSTMENTS;
	
	if(getById("selectedPanelIndex").value == BALANCE_ADJUSTMENTS)
		initCustomBalAdj();
	else if(getById("selectedPanelIndex").value == FINANCIAL_MAINTENANCE)
		initCustomFinMain();
}

function setPanelsIndex() {
	if (getById("pendingOrErrorEventTrxCode").value == "CAJX") {
		PRE_CALC_ADJUSTMENTS = "0";
		FINANCIAL_MAINTENANCE = "-1";
		BALANCE_ADJUSTMENTS = "-1";
		if (getById("operationPreCalc").value == "HIDE") {
			disableAll();
			disableButtons(true,true,true);
		}
	} else if (getById("pendingOrErrorEventTrxCode").value == "CAI") {
		FINANCIAL_MAINTENANCE = "0";
		BALANCE_ADJUSTMENTS = "-1";
		PRE_CALC_ADJUSTMENTS = "-1";
	} else if (getById("pendingOrErrorEventTrxCode").value == "CAJ") {
		BALANCE_ADJUSTMENTS = "0";
		FINANCIAL_MAINTENANCE = "-1";
		PRE_CALC_ADJUSTMENTS = "-1";
		if (getById("operationBalAdj").value == "HIDE") {
			disableAll();
			disableButtons(true,true,true);
		}
	} else {
		FINANCIAL_MAINTENANCE = "0";
		BALANCE_ADJUSTMENTS = "1";
		PRE_CALC_ADJUSTMENTS = "2";
	}
}

function disableButtons(cancel, del, sub){
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function deleteErrorMessages(){
	var rowObjArray = new Array();
	var errMessageTableId = getById("errorMessages");
	if (errMessageTableId.tBodies[0].rows.length > 0) {
		for ( var i = 0; i < errMessageTableId.tBodies[0].rows.length; i++) {
			rowObjArray[i] = errMessageTableId.tBodies[0].rows[i];
		}
		for ( var i = 0; i < rowObjArray.length; i++) {
			var rIndex = rowObjArray[i].sectionRowIndex;
			rowObjArray[i].parentNode.deleteRow(rIndex);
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
		emptyPanelBar();
		deleteErrorMessages();
		getById("fieldChangeInd").value="false";
		initCustom();
		if(getById("selectedPanelIndex").value == BALANCE_ADJUSTMENTS){
			leaveBalanceAdjustmentsTab();
		}else if(getById("selectedPanelIndex").value == FINANCIAL_MAINTENANCE){
			leaveFinancialMaintenanceTab();	
		}else{
			leavePreCalcAdjustmentsTab();
		}
		onSelectedTabShow(selectedTabIndex);
	}else{
		return false;
	}
}

function onSelectedTabShow(selectedTabIndex) {
	if (selectedTabIndex == FINANCIAL_MAINTENANCE)
		onFinancialMaintenanceTabShow();
	else if (selectedTabIndex == BALANCE_ADJUSTMENTS)
		onBalanceAdjustmentsTabShow();
	else if (selectedTabIndex == PRE_CALC_ADJUSTMENTS)
		onPreCalcAdjustmentsTabShow();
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

function disableAll() {
	var form = getById("mainform");
	for (i = 0; i < form.elements.length; i++) {
		if (form.elements[i].type == "select-one"
				|| form.elements[i].type == "text"
				|| form.elements[i].type == "radio"
				|| form.elements[i].type == "checkbox")
			form.elements[i].disabled = true;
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

function getCheckedRadioInAccPanelByName(name) {
	return getCheckedRadioByName(ACCORDION_PANEL_ID + ":" + name);
}