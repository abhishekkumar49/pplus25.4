/* Modifications: PP1402-58, ENH1290, PPLUSDEV-8504 */

function initCustom()
{

	 if (getById("currentPage").value == "ProducerFilter") {
		 
		 disableButtons(true, true, true);
		enableDisablePageElements();
		enableSelectAll();
		if (getById("selectedRecordCount").value != undefined
				&& getById("selectedRecordCount").value > 0) {
			getById("submitbutton").disabled = false;
		}
	} else if(getById("operation").value =="ADD"){
		disableButtons(true,true,true);
		disableFields(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false,false , false);
		enableDisableCascadingEffDateAndRadio(true);
	}else if(getById("operation").value =="UPDATE"){
		if(getById("flexCompDataChanged").value == "Y"){
			disableButtons(false,false,false);	
			getById("flexCompDataChanged").value = "N";
		}
		else{
			disableButtons(false,false,true);
		}
		disableFields(true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false,false, false);
	}else if(getById("operation").value =="INQUIRY"){
		disableButtons(true,true,true);
		disableFields(true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true);
	}else if(getById("operation").value == "CS" || getById("operation").value == "FP" || getById("operation").value == "SPP") {
			getById('Submit').click();
			return;
	} 
	 
	if (getById("flexCompSchemaDisplayMode").value == "true") {
		enableDisableFlexCompSchemaModalDialogFields();
	}
}


function disableButtons(cancel, del, sub)
{
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function enableButton()
{
	if (getById("currentPage").value == "ProducerFilter") {
		if (getById("fieldChangeInd").value == "true") {
			getById("cancelbutton").disabled = false;
		}
	} else {
		if (getById("fieldChangeInd").value == "true") {
			if (getById("operation").value == "UPDATE") {
				disableButtons(false, false, false);
			} else {
				disableButtons(false, true, false);
			}
		
		}
	}

}

function disableFields(profile, hierarchyLevel, contractTypeCode, effectiveDate, advancePlanCode, noSuperiorAgent, superiorAgentId, superiorAgentProfile, referralFeeInd, expenseAllowanceInd, serviceFeeInd, netCommissionInd, netCommEligibilityDate,  waccIndicator, serviceDate, dartEffectiveDate, dartTerminDate, reversionCode, userArea1, userArea2, houseAccount, ficaInd, agentTermStatus,skipCalculationsInd, posTypeInd)
{
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataAgentProfile", profile);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataHierarchyLevel", hierarchyLevel);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataContractTypeCode", contractTypeCode);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataEffectiveDate", effectiveDate);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataAdvancePlanCode", advancePlanCode);
	disableField("templateInd", noSuperiorAgent);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupId", superiorAgentId);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro", superiorAgentProfile);
	disableField("referralFeeInd", referralFeeInd);
	disableField("expenseAllowanceInd", expenseAllowanceInd);
	disableField("serviceFeeInd", serviceFeeInd);
	disableField("netCommissionInd", netCommissionInd);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataNetCommEligibilityDate", netCommEligibilityDate);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataWaccIndicator", waccIndicator);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataServiceDate", serviceDate);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataDartEffectiveDate", dartEffectiveDate);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataDartTerminDate", dartTerminDate);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataReversionCode", reversionCode);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataUserArea1", userArea1);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataUserArea2", userArea2);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataRevertLevel", houseAccount);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataRevertAgentId", ficaInd);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataRevertAgentPro", agentTermStatus);
	disableField("skipCalculationsInd", skipCalculationsInd);
	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataPositionTypeInd",posTypeInd);
}

function onSubmit(){
	disableFields(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
}

function effectiveDateChanged()
{
	enableButton();
	var effDate = getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataEffectiveDate");
	if(effDate != null) {
		getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataServiceDate").value = effDate.value;
	}
}

function noSuperiorAgent_changed()
    {
        if (getById("templateInd") == null)
            return;
        var fieldValue;
		if (getById("templateInd").checked)
		    fieldValue = "Y";
	    else
		    fieldValue = "N";
        if (fieldValue == "Y")
            disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupId", true);
		else 
			disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupId", false);

        if (fieldValue == "Y")
        {
            if (getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupId") != null) {
                getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupId").value = '**********';
            }
        }

        if (fieldValue == "Y")
        	disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro", true);
		else
			disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro", false);

        if (fieldValue == "Y")
        {
            if (getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro") != null) {
                getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro").value = '***';
            }
        }
        if (fieldValue == "N")
        {
            if (getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro").value == '***') {
                getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro").value = '';
            }
        }

        if (fieldValue == "N")
        {
            if(getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupId").value == '**********') {
                getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupId").value = '';
            }
        }
        
        if(getById("operation").value =="INQUIRY")
        {
	        getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupId").value = '';
	        getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro").value = '';
			disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupId", true);
			disableField("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataTemplateSupPro", true);
        }
    }
    
    function onDelete(){
	return true; 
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
	if (!isRowSelected("AgentCommissionTemplatePlanTableOverrideData"))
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
function onAgentCommissionTemplatePlanTableOverrideDataRowSelection(a,  b)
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

function enableFlexCompButton() {
	if ((getById("operation").value =="UPDATE" || getById("operation").value =="ADD") 
		&& parseInt(getById("agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataHierarchyLevel").value) == 1)
		getById("flexcompDataBtn").disabled = false;
	else
		getById("flexcompDataBtn").disabled = true;
	enableButton();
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
	
	if (getById("flexCompSchemaModalDialogSubmitButton") != null) {
		if (getById("attachFlexCompSchemaData").value == "Y")
			getById("flexCompSchemaModalDialogSubmitButton").disabled = false;
		else
			getById("flexCompSchemaModalDialogSubmitButton").disabled = true;
	}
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
				if (getById(schemaId) != null && getById(schemaId).value != "0.0000")
					schemaValueForLevelOne = schemaValueForLevelOne - getById(schemaId).value;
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

function prepareCascadingModalDialogControls() {
	
}
function onCascadingModalDialogSubmit() {
}
function onCascadingModalDialogClose() {
}

function isCascadingModalDialogRendered() {
	if (getById("isCascadingDialogVisible").value == "true") {
		
		return true;
	} else {
		return false;
	}
}

function enableDisableCascadingEffDate() {
	var obj = getCheckedRadioByName("cascadingModalDialogForm:cascadingChangeType");
	if (obj == null)
		return;
	
	if (obj.value == "P" && (getById("cascadingAction").value == "VIEW" || getById("cascadingAction").value == "WITHOUTVIEW")) {
		//getById("cascadingEffDate").value == "";
		//getById("cascadingModalDialogForm:cascadingEffDate").disabled = false;
		disableField("cascadingEffDate", false);
	} else {
		if(obj.value == "R" && (getById("cascadingAction").value == "VIEW" || getById("cascadingAction").value == "WITHOUTVIEW")){
		getById("cascadingEffDate").value == "";
		//getById("cascadingModalDialogForm:cascadingEffDate").disabled = true;
		//getById("cascadingModalDialogForm:cascadingEffDate").value = "";
		disableField("cascadingEffDate", true);
		}
	}

}



function enableDisableFields(disabled){
	disableField("producerIdFrom",disabled);
	disableField("producerIdTo",disabled);
	disableField("region",disabled);	
	disableField("effDateFrom",disabled);
	disableField("effDateTo",disabled);
	disableField("paymentMode",disabled);	
	disableField("status",disabled);
	disableField("producerType",disabled);
	disableField("officeId",disabled);
	disableField("contractType", disabled);
}

/*function enableDisablePageElements() {
	disableField("hierarchyLevel", true);
	disableField("contractType",true);
	getById("selectAll").disabled = true;
	if (getCheckedRadioByName("searchType") != null) {
		var fieldValue = getCheckedRadioByName("searchType").value;
		if (fieldValue == "A") {
			enableDisabPeFields(true);
			getById("search").disabled = true;
		} else {
			enableDisableFields(false);
			getById("search").disabled = false;
		}
	}
}*/

function enableDisableFields(disabled) {
	disableField("producerIdFrom", disabled);
	disableField("producerIdTo", disabled);
	disableField("region", disabled);
	disableField("effDateFrom", disabled);
	disableField("effDateTo", disabled);
	disableField("paymentMode", disabled);
	disableField("status", disabled);
	disableField("producerType", disabled);
	disableField("officeId", disabled);
	disableField("contractType", disabled);
	disableField("hierarchyLevel", disabled);
}

function enableDisableCascadingEffDateAndRadio(disabled){
	if (getById("isCascadingDialogVisible").value == "true") {	
		
		getById("cascadingModalDialogForm:cascadingChangeType").disabled = disabled;
		
		getById("cascadingModalDialogForm:cascadingEffDate").disabled = disabled;
		disableField("cascadingEffDate", true);
	}
}

function enableDisablePageElements() {
	getById("selectAll").disabled = true;
	if (getCheckedRadioByName("searchType") != null) {
		var fieldValue = getCheckedRadioByName("searchType").value;
		if (fieldValue == "A") {
			enableDisableFields(true);
			getById("search").disabled = true;
		} else {
			enableDisableFields(false);
			getById("search").disabled = false;
		}
	}
}

function enableDisableFields(disabled) {
	disableField("producerIdFrom", disabled);
	disableField("producerIdTo", disabled);
	disableField("region", disabled);
	disableField("effDateFrom", disabled);
	disableField("effDateTo", disabled);
	disableField("paymentMode", disabled);
	disableField("status", disabled);
	disableField("producerType", disabled);
	disableField("officeId", disabled);
	disableField("typeOfContract", disabled);
	disableField("hierarchyLevel", disabled);
	disableField("contractType",disabled);
}

function onChangeSelectAll(selectAllObj) {
	if (selectAllObj.checked != undefined) {
		getById("selectAllClicked").value = "Y";
	}
}

function enableSelectAll() {
	if (getById("totalRecordCount").value != undefined
			&& getById("totalRecordCount").value > 0) {
		getById("selectAll").disabled = false;

	}
}

function enableDisableCascadingChange() {

	if (getById("operation").value == "ADD") {
		getById("cascadingChangeType").disabled = true;
		disableField("cascadingEffDate", true);
	} else {
		var res = getById("cascadingAction").value;
		if (res == "DONOT") {
			getById("cascadingChangeType").disabled = true;
			disableField("cascadingEffDate", true);
		} else {
			// && obj1.value == "P"
			if ((res == "VIEW" || res == "WITHOUTVIEW")) {
				var obj1 = getCheckedRadioByName("cascadingModalDialogForm:cascadingChangeType");
				if (obj1 == null || obj1.value == "P") {
					getById("cascadingChangeType").disabled = false;
					disableField("cascadingEffDate", false);
				} else {
					getById("cascadingChangeType").disabled = false;
					disableField("cascadingEffDate", true);
				}
			}
		}
	}
}

function prepareCascadingUpdateReportModalDialogControls() {
	getById("cascadingUpdateReportModalDialogCancelButton").disabled = true;
}

function onCascadingUpdateReportModalDialogSubmit() {
}

function onCascadingUpdateReportModalDialogClose() {
}

function isCascadingUpdateReportModalDialogRendered() {
	if (getById("isCascadingUpdateReportDialogVisible").value == "true") {
		return true;
	} else {
		return false;
	}
}