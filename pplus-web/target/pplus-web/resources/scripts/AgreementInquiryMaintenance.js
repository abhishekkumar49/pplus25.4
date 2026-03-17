/* Modifications: ENH1146, PPREL14-896, PP1501-26, ENH1259, PPLUSDEV-6794, PPLUSDEV-8504, ENH1331, ENH1322 */

function initCustom()
{
	if (getById("currentPage").value == "RiaBillingGroup") {
		if (getById("selectAllInd").value == "Y" || getById("selectAllInd").value == "N") {
			getById("selectAllInd").value = "";
			return;
		}
		
		if (getById("selectedPolicyIndex").value != "") {
			getById("selectedPolicyIndex").value = "";
			return;
		}
		
		return;
	}
	getById("printEntireHierarchyBtn").className="buttonBig";
	getById("hierarchyManagement").className="buttonBig";
	getById("advisorBillingAbilityBtn").className="buttonBig";
	getById("riaBillingGroupBtn").className="buttonBig";
	
	var isRulesLookupPageVisible = getById("isRulesLookupPageVisible").value;
	
	if(getById("operation").value =="ADD"){
		disableButtons(true,true,false);
		getById("hierarchyManagement").disabled=true;
		getById("changeprofileId").disabled=true;
		disableFields(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, false, true);
	}else if(getById("operation").value =="UPDATE"){
		disableButtons(true,false,true);
		disableFields(true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true);
		getById("changeprofileId").disabled=false;
		getById("hierarchyManagement").disabled=false;
		if(getById("supAgtInd").value == "noSupAgt")
			getById("validateUpline").disabled=true;	
		else
			getById("validateUpline").disabled=false;	
	}else if(getById("operation").value =="INQUIRY"){
		getById("changeprofileId").disabled=true;
		disableFields(true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true);
		disableButtons(true,true,true);
		getById("hierarchyManagement").disabled=true;
		getById("validateUpline").disabled=true;
	}else if(getById("operation").value =="NoContracts"){
		getById("changeprofileId").disabled=true;
		disableFields(true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true);
		disableButtons(true,true,true);
		getById("addAgreements").disabled=true;
		getById("changeprofileId").disabled=true;
		getById("hierarchyManagement").disabled=true;
		disableAddressDetailFields(true, true, true, true, true, true);
	}
	
	if(getById("printEntireHierarchyBtnMode").value == "ENABLE") {
		getById("printEntireHierarchyBtn").disabled = false;
	} else if(getById("printEntireHierarchyBtnMode").value == "SHOW_POPUP") {
		showEntireHierarchyReportPopup(context + "/HierarchyEntireReport.jsf", "PPLUS");
	} else {
		getById("printEntireHierarchyBtn").disabled = true;
	}
	
	if(getById("displayHierarchyBtnMode").value == "ENABLE") {
		getById("displayHierarchy").disabled = false;
	}else {
		getById("displayHierarchy").disabled = true;
	}
	enableAdvisorBillingAbilityBtn();
	enableRiaBillingGroupBtn();
	enableDisableFlexCompSchemaModalDialogFields();
}

function showEntireHierarchyReportPopup(pageURL)
{
    var top = window.screenTop + 40;
    var left = window.screenLeft + 50;

    var height = document.body.clientHeight * 0.75; 
    var width = document.body.clientWidth * 0.75;
    width = Math.max(width, 500);
     
    window.open(pageURL, "PPLUS", 
            "left=" + left + ",top=" + top + ",width=" + width + ",height=" + height + ",menubar=yes,toolbar=yes,location=no,status=no,resizable=yes,scrollbars=yes",
            true);
    getById("printEntireHierarchyBtnMode").value = "ENABLE";
}

function disableButtons(cancel, del, sub)
{
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function enableButton() {
	if (getById("fieldChangeInd") != null && getById("fieldChangeInd").value == "true") {
		if (getById("operation") != null && getById("operation").value == "UPDATE") {
			disableButtons(false, false, false);
		} else {
			disableButtons(false, true, false);
		}
	} else {
		if (getById("operation") != null && getById("operation").value == "UPDATE") {
			disableButtons(false, false, true);
		} else {
			disableButtons(true, true, true);
		}
	}
	if (getById("payAtAcrLevel").checked == true) {
		disableField("agentCommissionPaymentMethod", false);
	}
	else {
		disableField("agentCommissionPaymentMethod", true);
	}
}

function enableRiaBillingGroupButton(onChangeObj) {
	if (onChangeObj.type != undefined) {
		if (getById("billingPageOperation") != null && getById("billingPageOperation").value == "UPDATE") {
			disableButtons(false, false, false);
		} else {
			disableButtons(false, true, false);
		}
	} else {
		if (getById("billingPageOperation") != null && (getById("billingPageOperation").value == "ADD" || getById("billingPageOperation").value == "UPDATE")) {
			getById("cancelbutton").disabled = false;
			disableField("groupName", false);
			disableField("billingFrequency", false);
			disableField("agentCommissionPaymentMethod", false);
			getById("associatePolicyBtn").disabled = false;
			if (getById("billingPageOperation").value == "ADD")
				getById("deletebutton").disabled = true;
			else if (getById("billingPageOperation").value == "UPDATE")
				getById("deletebutton").disabled = false;
		} else {
			disableButtons(true, true, true);
			disableField("groupName", true);
			disableField("billingFrequency", true);
			getById("associatePolicyBtn").disabled = true;
		}
	}
}

function disableFields(profile, hierarchyLevel, contractTypeCode, distTableId, effectiveDate, advancePlanCode, noSuperiorAgent, superiorAgentId, superiorAgentProfile, referralFeeInd, expenseAllowanceInd, serviceFeeInd, netCommissionInd, netCommEligibilityDate, translNumber, regionNumber, waccIndicator, serviceDate, dartEffectiveDate, dartTerminDate, reversionCode, userArea1, userArea2, houseAccount, ficaInd, agentTermStatus, positionTypeInd, replacementInd, roleType, paymentProfile, paymentMethod)
{
	disableField("agentCommissionAgentProfile", profile);
	disableField("agentCommissionAgentCommissionAgentCommissionDataHierarchyLevel", hierarchyLevel);
	disableField("agentCommissionAgentCommissionAgentCommissionDataContractTypeCode", contractTypeCode);
	disableField("agentCommissionAgentCommissionAgentCommissionDataDistTableId", distTableId);
	disableField("agentCommissionAgentCommissionAgentCommissionDataEffectiveDate", effectiveDate);
	disableField("agentCommissionAgentCommissionAgentCommissionDataAdvancePlanCode", advancePlanCode);
	disableField("noSuperiorAgent", noSuperiorAgent);
	disableField("agentCommissionSuperiorAgentId", superiorAgentId);
	disableField("agentCommissionSuperiorAgentProfile", superiorAgentProfile);
	disableField("referralFeeInd", referralFeeInd);
	disableField("expenseAllowanceInd", expenseAllowanceInd);
	disableField("serviceFeeInd", serviceFeeInd);
	disableField("netCommissionInd", netCommissionInd);
	disableField("agentCommissionAgentCommissionAgentCommissionDataNetCommEligibilityDate", netCommEligibilityDate);
	disableField("agentCommissionAgentCommissionAgentCommissionDataTranslNumber", translNumber);
	disableField("agentCommissionAgentCommissionAgentCommissionDataRegionNumber", regionNumber);
	disableField("agentCommissionAgentCommissionAgentCommissionDataWaccIndicator", waccIndicator);
	disableField("agentCommissionAgentCommissionAgentCommissionDataServiceDate", serviceDate);
	disableField("agentCommissionAgentCommissionAgentCommissionDataDartEffectiveDate", dartEffectiveDate);
	disableField("agentCommissionAgentCommissionAgentCommissionDataDartTerminDate", dartTerminDate);
	disableField("agentCommissionAgentCommissionAgentCommissionDataReversionCode", reversionCode);
	disableField("agentCommissionAgentCommissionAgentCommissionDataUserArea1", userArea1);
	disableField("agentCommissionAgentCommissionAgentCommissionDataUserArea2", userArea2);
	disableField("houseAccount", houseAccount);
	disableField("ficaInd", ficaInd);
	disableField("agentCommissionAgentCommissionAgentCommissionDataAgentTermStatus", agentTermStatus);
	disableField("agentCommissionAgentCommissionAgentCommissionDataPositionTypeInd", positionTypeInd);
	disableField("replacementInd", replacementInd);
	disableField("agentCommissionAgentCommissionAgentCommissionDataRoleType", roleType);
	disableField("payAtAcrLevel", paymentProfile);
	disableField("agentCommissionPaymentMethod", paymentMethod);
}

function enableFlexCompButton() {
	if ((getById("operation").value =="UPDATE" || getById("operation").value =="ADD") 
		&& parseInt(getById("agentCommissionAgentCommissionAgentCommissionDataHierarchyLevel").value) == 1)
		getById("flexcompDataBtn").disabled = false;
	else
		getById("flexcompDataBtn").disabled = true;
	enableButton();
}

function enableAdvisorBillingAbilityBtn() {
	if (getById("operation").value =="UPDATE" || getById("operation").value =="ADD")
		getById("advisorBillingAbilityBtn").disabled = false;
	else
		getById("advisorBillingAbilityBtn").disabled = true;
	
}

function enableRiaBillingGroupBtn() {
	if (parseInt(getById("agentCommissionAgentCommissionAgentCommissionDataHierarchyLevel").value) == 1
		&& (getById("operation").value == "UPDATE" || getById("operation").value == "ADD"))
		getById("riaBillingGroupBtn").disabled = false;
	else
		getById("riaBillingGroupBtn").disabled = true;

}

function enableDisableFlexCompSchemaModalDialogFields() {
	if (trim(getById("flexCompSchemaDataRowCount").value) == "")
		FlexCompSchemaData_RowCount = 0;
	else
		FlexCompSchemaData_RowCount = getById("flexCompSchemaDataRowCount").value;
	
	if (getById("flexOperation").value == "ADDUPDATE") {
		disableFlexCompButtons(false, true, true, true);
		getById("availableProductGroups").value = "";
		getById("availableProductGroups").disabled = true;
		getById("schemaGroup").value = "";
		getById("schemaGroup").disabled = true;
		
	} else if (getById("flexOperation").value == "ADD") {
		disableFlexCompButtons(false, true, true, true);
		getById("availableProductGroups").disabled = false;
		getById("schemaGroup").disabled = false;
		
	} else if (getById("flexOperation").value == "ADDSCHEMA" && getById("schemaGroup").value != "") {
		disableFlexCompButtons(false, true, true, false);
		
	} else if (getById("flexOperation").value == "ADDSCHEMA") {
		disableFlexCompButtons(false, true, true, true);
		
	} else if (getById("flexOperation").value == "UPDATESCHEMA") {
		disableFlexCompButtons(false, false, true, false);
		getById("availableProductGroups").disabled = true;
		getById("schemaGroup").disabled = true;
		
	} else if (getById("flexOperation").value == "REFRESH") {
		disableFlexCompButtons(false, true, true, true);
		getById("availableProductGroups").disabled = true;
		getById("schemaGroup").disabled = true;
		
	} else if (getById("flexOperation").value == "REMOVE") {
		disableFlexCompButtons(false, true, true, true);
		getById("availableProductGroups").disabled = true;
		getById("schemaGroup").disabled = true;
	}
	
	if (getById("attachFlexCompSchemaData").value == "Y")
		getById("flexCompSchemaModalDialogSubmitButton").disabled = false;
	else
		getById("flexCompSchemaModalDialogSubmitButton").disabled = true;
		
}

function cellValueChanged(cellObj, columnName, length, precision) {

	if (length > 0 && precision > 0) {
		var retValue = blurUnitControl(cellObj, length, precision);
		if (retValue == false)
			return false;
	}
	// If cell value is changed.
	if (parseFloat(cellObj.value) != parseFloat(cellObj.defaultValue)) {
		
		var fieldValue = cellObj.value;
		var prefix = fieldValue.substring(0, 1);
		var isNegative = false;
		if (prefix == "(")
			isNegative = true;
		
		if (isNegative) {
			alert("The value cannot be negative.");
			fieldValue = fieldValue.replace("(","-");
			cellObj.value = fieldValue.replace(")","");
			indicateField(cellObj, true, true);
			return false;
		} else if (fieldValue > 100) {
			alert("The value cannot be more than 100 %.");
			indicateField(cellObj, true, true);
			return false;
		} else {
			var rowCount = FlexCompSchemaData_RowCount;
			var schemaValueForLevelOne = "100.0000";
			var cellIdParts = cellObj.id.split(":");
			var schemaId;
			for ( var rowIndex = 0; rowIndex < rowCount - 1; rowIndex++) {
				schemaId = cellIdParts[0] + ":" + cellIdParts[1] +  ":" + rowIndex +  ":" +  cellIdParts[3] +  ":" + cellIdParts[4] +  ":" + cellIdParts[5];
				if (getById(schemaId) != null && getById(schemaId).value != "0.0000") {
					schemaValueForLevelOne = parseFloat(schemaValueForLevelOne - getById(schemaId).value).toFixed(4);
				}
			}
			schemaValueForLevelOne = formatLevel1SchemaValue(schemaValueForLevelOne, 4);
			var prefix = schemaValueForLevelOne.substring(0, 1);
			if (prefix == "(")
				isNegative = true;
			else
				isNegative = false;
			
			if (isNegative) {
				alert("The sum of the " + columnName + " cannot be more than 100 %.");
				indicateField(cellObj, true, true);
				return false;
			} else {
				var levelOneRowIndex = rowCount - 1;
				var schemaIdForLevelOne = cellIdParts[0] + ":" + cellIdParts[1] +  ":" + levelOneRowIndex +  ":" +  cellIdParts[3] +  ":" + cellIdParts[4] +  ":" + cellIdParts[5];
				if (getById(schemaIdForLevelOne) != null) {
					getById(schemaIdForLevelOne).innerText = schemaValueForLevelOne;
				}
				getById("refreshSchemaData").disabled = false;
				cellObj.defaultValue = cellObj.value;
			}
		}
	}
}

function formatLevel1SchemaValue(schemaValueForLevelOne, decimal){
	var numberTest = new NumberFormat(schemaValueForLevelOne);
	numberTest.setPlaces(decimal);
	return numberTest.toFormatted(false);
}

function disableFlexCompButtons(add, remove, refresh, reset) {
	getById("addSchema").disabled = add;
	getById("removeSchema").disabled = remove;
	getById("refreshSchemaData").disabled = refresh;
	getById("resetSchemaData").disabled = reset;
}

function onUpdatingProdGroupingSchemaData() {
	getById("availableProductGroups").disabled = false;
	getById("schemaGroup").disabled = false;
}

function onSubmit(){
	disableFields(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
}

function noSuperiorAgent_changed() {
        if (getById("noSuperiorAgent") == null)
            return;
        var fieldValue;
		if (getById("noSuperiorAgent").checked)
		    fieldValue = "Y";
	    else
		    fieldValue = "N";
        if (fieldValue == "Y")
        {
            var obj = getById("agentCommissionSuperiorAgentId");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("agentCommissionSuperiorAgentId");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        } 

        if (fieldValue == "Y")
        {
            if (getById("agentCommissionSuperiorAgentId") != null) {
                getById("agentCommissionSuperiorAgentId").value = '**********';
            }
        }

        if (fieldValue == "Y")
        {
            var obj = getById("agentCommissionSuperiorAgentProfile");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("agentCommissionSuperiorAgentProfile");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        } 

        if (fieldValue == "Y")
        {
            if (getById("agentCommissionSuperiorAgentProfile") != null) {
                getById("agentCommissionSuperiorAgentProfile").value = '***';
            }
        }
        if (fieldValue == "N")
        {
            if (getById("agentCommissionSuperiorAgentProfile").value == '***') {
                getById("agentCommissionSuperiorAgentProfile").value = '';
            }
        }

        if (fieldValue == "N")
        {
            if(getById("agentCommissionSuperiorAgentId").value == '**********') {
                getById("agentCommissionSuperiorAgentId").value = '';
            }
        }
        
        //begin ** SPR 23 ** VA ** 7/23/2008 ** Rel 8.02
        if(getById("operation").value =="INQUIRY")
        {
        getById("agentCommissionSuperiorAgentId").value = '';
        getById("agentCommissionSuperiorAgentProfile").value = '';
        disableField("agentCommissionAgentCommissionAgentCommissionDataEffectiveDate", true);
		disableField("agentCommissionSuperiorAgentId", true);
		disableField("agentCommissionSuperiorAgentProfile", true);
        }
        //end ** SPR 23 ** VA ** 7/23/2008 ** Rel 8.02
    }
    
function onDelete(){
	return true; 
}

function prepareIDChangeTypeGroupModalDialogControls(){

}

function isIDChangeTypeGroupModalDialogRendered(){
	if(getById("idChangeDisplay").value=="false"){
		return false;
	}else{
		return true;
	}
}

function onIDChangeTypeGroupModalDialogClose(){

}

function onIDChangeTypeGroupModalDialogSubmit(){

}
function isRateOverRideDetailModalDialogRendered()
{
	var rateOverrideDisplayMode = getById("rateOverrideDisplayMode").value;
	return rateOverrideDisplayMode == "A" 
	    || rateOverrideDisplayMode == "U";
}

function displayRateOverRideDetailModalDialog()
{

}

function prepareRateOverRideDetailModalDialogControls()
{
	if (!isRowSelected("AgentCommissionPlanTableOverrideData"))
	{	
		getById("cmdRateOverrideDelete").disabled = true;
		getById("cmdRateOverrideUpdate").disabled = true;
	}
	else
	{	
		getById("cmdRateOverrideDelete").disabled = false;
		getById("cmdRateOverrideUpdate").disabled = false;
	}
}
/**
 * A callback method invoked by Rate Override index table
 * when a row is selected or unselected.
 */
function onAgentCommissionPlanTableOverrideDataRowSelection(a,  b)
{
	prepareRateOverRideDetailModalDialogControls();
}

/**
 * A callback method invoked by Rate Override modal dialog when it is closed.
 */
function onRateOverRideDetailModalDialogClose()
{
	prepareRateOverRideDetailModalDialogControls();
}
		
/**
 * A callback method invoked by Rate Override modal dialog 
 * when its contents are submitted to the backing bean.
 */
function onRateOverRideDetailModalDialogSubmit()
{
}

/**
 * Prepare all applicable display attributes in anticipation 
 * of display of the Rules Lookup Input modal dialog.
 */
function prepareRulesLookupInputDialogModalDialogControls()
{
}

/**
 * @return A flag indicating whether the Rules Lookup Input 
 *         modal dialog should be displayed.
 */
function isRulesLookupInputDialogModalDialogRendered()
{
	var isRulesLookupInputDialogVisible = getById("isRulesLookupInputDialogVisible").value;
	return isRulesLookupInputDialogVisible == "true";
}

/**
 * A callback method invoked by the Rules Lookup Input 
 * modal dialog when it is submitted.
 */
function onRulesLookupInputDialogModalDialogSubmit()
{
	hideRulesLookupInputDialogModalDialog();
}

/**
 * A callback method invoked by the Address Lookup Input 
 * modal dialog when it is closed.
 */
function onRulesLookupInputDialogModalDialogClose()
{
	
}

function isHierarchyIndexModalDialogRendered()
{
	if(getById("hierarchyIndexDisplayMode").value == "Y") {
		return true;
	} else {
		return false;
	}
}

function prepareHierarchyIndexModalDialogControls()
{
	
}

function onHierarchyIndexModalDialogClose()
{

}

function onHierarchyIndexModalDialogSubmit()
{

}

function verifyInvalidTotalError() {
	
	
}

function isFlexCompSchemaModalDialogRendered() {
	if (getById("flexCompSchemaDisplayMode").value == "true")
		return true;
	else
		return false;
}

function prepareFlexCompSchemaModalDialogControls(){
	
}

function onFlexCompSchemaModalDialogSubmit()
{

}

function onFlexCompSchemaModalDialogClose()
{

}

function prepareFlexCompSchemaModalDialogControls()
{

}

function isAdvisorBillingAbilityModalDialogRendered() {
	if (getById("advisorBillingAbilityDialogVisible").value == "true")
		return true;
	else
		return false;
}

function prepareAdvisorBillingAbilityModalDialogControls(){
	if (getById("totalRecordCountAvailableForSelection").value == null || getById("totalRecordCountAvailableForSelection").value == "0")
		getById("advisorBillingAbilityModalDialogForm:selectAll").disabled = true;
	else {
		getById("advisorBillingAbilityModalDialogForm:selectAll").disabled = false;
		if (getById("advisorBillingAbilityModalDialogForm:selectAll").checked) {
			selectBillingPermissionCheckboxes(true);
			getById("selectedRecordCount").value = getById("totalRecordCountAvailableForSelection").value;
		}
	}
}

function onAdvisorBillingAbilityModalDialogSubmit()
{
	hideAdvisorBillingAbilityModalDialog();
}

function onAdvisorBillingAbilityModalDialogClose()
{
}

function onClickBillingAbilityCheckBox(checkBoxObj) {
	var selectedRecordCount = getById("selectedRecordCount").value;
	if (checkBoxObj.checked) {
		selectedRecordCount = parseInt(selectedRecordCount) + 1;
	} else {
		selectedRecordCount = parseInt(selectedRecordCount) - 1;
	}
	getById("selectedRecordCount").value = selectedRecordCount
	if (getById("selectedRecordCount").value == getById("totalRecordCountAvailableForSelection").value)
		getById("selectAll").checked = true;
	else
		getById("selectAll").checked = false;
	
}

function onChangeSelectAll(selectAllObj) {
	if (selectAllObj.checked) {
		selectBillingPermissionCheckboxes(true);
		getById("selectedRecordCount").value = getById("totalRecordCountAvailableForSelection").value;
	} else {
		selectBillingPermissionCheckboxes(false);
		getById("selectedRecordCount").value = "0";
	}
}

function selectBillingPermissionCheckboxes(isChecked) {
	var totalRecordCount = getById("totalRecordCount").value;
	
	for (let i = 0; i < parseInt(totalRecordCount); i++) {
		if (getById("advisorBillingAbilityModalDialogForm:AdvisorBillingAbility:" + i +":advisorBillingAbilityBillingAbility") != null &&
				getById("advisorBillingAbilityModalDialogForm:AdvisorBillingAbility:" + i +":advisorBillingAbilityBillingAbility").type == "checkbox") {
			getById("advisorBillingAbilityModalDialogForm:AdvisorBillingAbility:" + i +":advisorBillingAbilityBillingAbility").checked = isChecked;
		}
	}
}

function isRiaBillingGroupPolicyModalDialogRendered() {
	if (getById("riaBillingGroupPolicyDialogVisible").value == "true")
		return true;
	else
		return false;
}

function prepareRiaBillingGroupPolicyModalDialogControls(){
	if (getById("totalPolicyRecordCount").value == null || getById("totalPolicyRecordCount").value == "0")
		getById("riaBillingGroupPolicyModalDialogForm:selectAllPolicy").disabled = true;
	else {
		getById("riaBillingGroupPolicyModalDialogForm:selectAllPolicy").disabled = false;
		if (getById("totalPolicyRecordCount").value == getById("selectedPolicyRecordCount").value)
			getById("riaBillingGroupPolicyModalDialogForm:selectAllPolicy").checked = true;
		else
			getById("riaBillingGroupPolicyModalDialogForm:selectAllPolicy").checked = false;
	}
}

function onRiaBillingGroupPolicyModalDialogSubmit()
{
	hideRiaBillingGroupPolicyModalDialog();
}

function onRiaBillingGroupPolicyModalDialogClose()
{
}

function onClickSelectPolicyCheckBox(selectedPolicyObj) {
	
	if (selectedPolicyObj != null && selectedPolicyObj.id != null) {
		var selectedPolicyObjIdArray = selectedPolicyObj.id.split(":");
		if (selectedPolicyObjIdArray.length > 3)
			getById("selectedPolicyIndex").value = selectedPolicyObjIdArray[2];
	}
	
	var selectedPolicyRecordCount = getById("selectedPolicyRecordCount").value;
	if (selectedPolicyObj.checked) {
		selectedPolicyRecordCount = parseInt(selectedPolicyRecordCount) + 1;
		getById("policyChecked").value = "Y";
	} else {
		selectedPolicyRecordCount = parseInt(selectedPolicyRecordCount) - 1;
		getById("policyChecked").value = "N";
	}
	getById("selectedPolicyRecordCount").value = selectedPolicyRecordCount;
	if (getById("selectedPolicyRecordCount").value == getById("totalPolicyRecordCount").value)
		getById("selectAllPolicy").checked = true;
	else
		getById("selectAllPolicy").checked = false;
		
	getById("Submit").click();
}

function onChangeSelectAllPolicy(selectAllObj) {
	
	if (selectAllObj.checked) {
		getById("selectAllInd").value = "Y";
	} else {
		getById("selectAllInd").value = "N";
		getById("selectedPolicyRecordCount").value = "0";
	}
	getById("Submit").click(); 
}

function searchType_changed() {

	if (getById("riaBillingGroupPolicyModalDialogForm:searchType") == null)
		return;
	
	var fieldValue = getCheckedRadioByName("riaBillingGroupPolicyModalDialogForm:searchType").value;

	if (fieldValue == "A") {
		getById("policyNumber").value = "";
		disableField("policyNumber", true);
		getById("riaBillingGroupPolicyModalDialogForm:searchPolicyBtn").disabled = true;
	} else {
		disableField("policyNumber", false);
		getById("riaBillingGroupPolicyModalDialogForm:searchPolicyBtn").disabled = false;
	}
}

function onSubmitBillingGroup() {

	if (getById("selectAllInd").value == "Y" || getById("selectAllInd").value == "N" || getById("selectedPolicyIndex").value != "") {
		return true;
	}
	
	if (getById("policyExistInGroup").value != "Y") {
	var grpName = getById("groupName").value;
	var msg = "No Policy Associated with the Group " + grpName.toUpperCase() + ". Are you sure want to submit?"
	var confirmSubmit = confirm(msg);
	if (confirmSubmit == false) {
			return false;
		}
	}
	return true;
}

function onDeleteBillingGroup() {

	return true;
}

function onCancelBillingGroup() {

	return true;
}
