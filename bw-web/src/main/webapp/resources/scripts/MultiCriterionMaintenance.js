//Modifications: PPLUSDEV-4826

var origFromVal = "";
var origToVal = "";
var invalidFromValue = "";
var invalidToValue = "";

function initCustom() {
	
	changeButtonsClass();
	enableDisableButtons();
	
	if(getById("pageMode").value == "ViewOnly") {
		getById("addAccessCriteria").disabled = true;
		getById("removeAccessCriteria").disabled = true;
		getById("refreshAccessCriteria").disabled = true;
		getById("addReturnedValue").disabled = true;
		getById("removeReturnedValue").disabled = true;
		getById("refreshReturnedValue").disabled = true;
		getById("submitbutton").disabled = true;
		getById("cancelbutton").disabled = true;
		getById("deletebutton").disabled = true;
		disableField("tableIdName", true);
		disableField("endDate", true);
	} else {
		if(TableAccessCriteria_RowCount > 0 && TableReturnValue_RowCount > 0){
			getById("submitbutton").disabled = false;
			getById("deletebutton").disabled = false;
	} else {
			getById("submitbutton").disabled = true ;
			getById("deletebutton").disabled = false;
		}
			
	}
	// Delete button will always be disabled
	if (getById("operationReturnedValue").value == "Update" || getById("operationAccessCriteria").value == "Update")
		getById("deletebutton").disabled = false ;
}

function changeButtonsClass() {
	getById("addAccessCriteria").className="buttonBig";
	getById("removeAccessCriteria").className="buttonBig";
	getById("refreshAccessCriteria").className="buttonBig";
	getById("addReturnedValue").className="buttonBig";
	getById("removeReturnedValue").className="buttonBig";
	getById("refreshReturnedValue").className="buttonBig";
}

function enableCancelButton() {
	if(getById("pageMode").value != "ViewOnly") {
		if(getById("fieldChangeInd").value == "true"){
			getById("cancelbutton").disabled = false ;
		} else {
			getById("cancelbutton").disabled = true ;
		}
	}
}

function enableDisableButtons()
{
	if (getById("operationAccessCriteria").value == "Add") {
		getById("removeAccessCriteria").disabled = true ;
		getById("refreshAccessCriteria").disabled = false ;
	} else if (getById("operationAccessCriteria").value == "Update") {
		getById("removeAccessCriteria").disabled = false ;
		getById("refreshAccessCriteria").disabled = false ;
	} else {
		getById("removeAccessCriteria").disabled = true ;
		getById("refreshAccessCriteria").disabled = true ;
	}
	
	if (getById("operationReturnedValue").value == "Add") {
		getById("removeReturnedValue").disabled = true ;
		getById("refreshReturnedValue").disabled = false ;
	} else if (getById("operationReturnedValue").value == "Update") {
		getById("removeReturnedValue").disabled = false ;
		getById("refreshReturnedValue").disabled = false ;
	} else {
		getById("removeReturnedValue").disabled = true ;
		getById("refreshReturnedValue").disabled = true ;
	}
}

function onAccessCriteriaTypeChange(accessCriteriaTypeObj) {
	
	if(getById("pageMode").value == "ViewOnly") {
		disableAccessCriteriaFields(true, true, true, true, true, true, true, true, true, true, true, true);
	} else {
		if(getById("operationAccessCriteria").value == "Add" || getById("operationAccessCriteria").value == "Update") {
			
			if(accessCriteriaTypeObj.name != "" || getById("validationStatus").value != "Fail")
				setAccessCriteriaDefaultValuesOnTypeSelect(accessCriteriaTypeObj);
			
			if (getById("accessCriteriaType").value == "Integer") {
				disableAccessCriteriaFields(false, false, false, true, false, true, true, false, false, false, true, true);
			} else if (getById("accessCriteriaType").value == "Real") {
				disableAccessCriteriaFields(false, false, false, true, false, false, false, false, false, false, true, true);
			} else if (getById("accessCriteriaType").value == "String") {
				disableAccessCriteriaFields(false, true, true, false, false, true, true, false, true, true, true, true);
			} else if (getById("accessCriteriaType").value == "Date") {
				disableAccessCriteriaFields(false, true, true, true, false, true, true, false, true, true, false, false);
			}
		} else {
			disableAccessCriteriaFields(true, true, true, true, true, true, true, true, true, true, true, true);
		}
	}
}

function setAccessCriteriaDefaultValuesOnTypeSelect(accessCriteriaTypeObj) {
	
	if(getById("operationAccessCriteria").value == "Add" || (accessCriteriaTypeObj.name != "" && getById("operationAccessCriteria").value == "Update")) {
		resetAccessCriteriaFields();
		if (getById("accessCriteriaType").value == "Integer") {
			setAccessCriteriaFieldsDefaultValue("3", "", "", "", "", "0", "100","", "");
			// Set the global variables
			origFromVal = "0";
			origToVal = "100";
		} else if (getById("accessCriteriaType").value == "Real") {
			setAccessCriteriaFieldsDefaultValue("9", "", "", "2", "1.000000", "0.00", "100.00", "", "");
			// Set the global variables
			origFromVal = "0.00";
			origToVal = "100.00";
		} else if (getById("accessCriteriaType").value == "String") {
			setAccessCriteriaFieldsDefaultValue("", "", "12","", "", "", "", "", "");
		} else if (getById("accessCriteriaType").value == "Date") {
			setAccessCriteriaFieldsDefaultValue("", "", "", "", "", "", "", "01/01/1901", "12/31/9999");
		}
	} else if(accessCriteriaTypeObj.name == "" && getById("operationAccessCriteria").value == "Update"){
		if (getById("accessCriteriaType").value == "Integer" || getById("accessCriteriaType").value == "Real") {
			var unit = getById("accessCriteriaUnit").value;
			var lengthFrom = parseInt(getById("from").value.length, 10) - parseInt(unit.length, 10);
			var lengthTo = parseInt(getById("to").value.length, 10) - parseInt(unit.length, 10);
			
			// Set the global variables on update operation
			origFromVal = getById("from").value.substring(0, lengthFrom);
			origToVal = getById("to").value.substring(0, lengthTo);
		}
	}
}

function onReturnedValueTypeChange(returnedValueTypeObj) {
	
	if(getById("pageMode").value == "ViewOnly") {
		disableReturnedValueFields(true, true, true, true, true, true, true);
	} else {

		if (getById("operationReturnedValue").value == "Add" || getById("operationReturnedValue").value == "Update") {
			
			if(returnedValueTypeObj.name != "" || getById("validationStatus").value != "Fail")
				setReturnedValueDefaultValuesOnTypeSelect(returnedValueTypeObj);
			
			if (getById("returnedValueType").value == "Integer") {
				disableReturnedValueFields(false, false, false, true, false, true, true);
			} else if (getById("returnedValueType").value == "Real") {
				disableReturnedValueFields(false, false, false, true, false, false, false);
			} else if (getById("returnedValueType").value == "String") {
				disableReturnedValueFields(false, true, true, false, false, true, true);
			} else if (getById("returnedValueType").value == "Date") {
				disableReturnedValueFields(false, true, true, true, false, true, true);
			}
		} else {
			disableReturnedValueFields(true, true, true, true, true, true, true);
		}
	}
}

function setReturnedValueDefaultValuesOnTypeSelect(returnedValueTypeObj) {
	
	if (getById("operationReturnedValue").value == "Add" || (returnedValueTypeObj.name != "" && getById("operationReturnedValue").value == "Update")) {
		resetReturnedValueFields();
		if (getById("returnedValueType").value == "Integer") {
			setReturnedValueFieldsDefaultValue("8", "", "", "", "");
		} else if (getById("returnedValueType").value == "Real") {
			setReturnedValueFieldsDefaultValue("9", "", "", "6", "1.000000");
		} else if (getById("returnedValueType").value == "String") {
			setReturnedValueFieldsDefaultValue("", "", "20", "", "");
		}
	}
}

function onDecimalChange(decimalObj) {
	if(decimalObj.name == "mainform:accessCriteriaDecimalPart") {
		
		var fromValue = getById("from").value;
		var toValue = getById("to").value;
		
		if(origFromVal != undefined) {
			fromValue = origFromVal;
		}
		
		if(origToVal != undefined) {
			toValue = origToVal;
		}
		
		// Start - Update "from" field on changing the decimal value.
		var fromArr = new Array();
		fromArr = fromValue.split("."); 
		
		if(fromArr.length == 1) {
			getById("from").value = fromValue;
		} else if (fromArr.length == 2) {
			if(parseInt(fromArr[1].length, 10) > parseInt(decimalObj.value, 10)) {
				getById("from").value = fromArr[0] + "." + fromArr[1].substring(0, decimalObj.value);
			} else {
				getById("from").value = fromValue;
			}
		}
		onChangeUpdateFromAndTo(getById("from"), false);
		// End - Update "from" field on changing the decimal value.
		
		// Start - Update "to" field on changing the decimal value.
		var toArr = new Array();
		toArr = toValue.split("."); 
		
		if(toArr.length == 1) {
			getById("to").value = toValue;
		} else if (toArr.length == 2) {
			if(parseInt(toArr[1].length, 10) > parseInt(decimalObj.value, 10)) {
				getById("to").value = toArr[0] + "." + toArr[1].substring(0, decimalObj.value);
			} else {
				getById("to").value = toValue;
			}
		}
		onChangeUpdateFromAndTo(getById("to"), false);
		// End - Update "to" field on changing the decimal value.
		
	}
}

function onRatioChange(ratioObj) {
	if(ratioObj.name == "mainform:accessCriteriaRatio") {
		var ratio = ratioObj.value;
		var fromValue = getById("from").value;
		var toValue = getById("to").value;
		
		if (getById("accessCriteriaUnit").value != "") {
			fromValue = origFromVal;
			toValue = origToVal;
		}
		//getById("from").value = parseFloat(fromValue, 10)/parseFloat(ratio, 10);
		//getById("to").value = parseFloat(toValue, 10)/parseFloat(ratio, 10);
		origFromVal = parseFloat(fromValue, 10)/parseFloat(ratio, 10);
		origToVal = parseFloat(toValue, 10)/parseFloat(ratio, 10);
		
		onUnitChange(getById("accessCriteriaUnit"));
	}
}

function onUnitChange(unitObj) {
	
	if(unitObj.name == "mainform:accessCriteriaUnit") {
		if(origFromVal != undefined) {
			getById("from").value = origFromVal;
		}
		// Update "from" field
		onChangeUpdateFromAndTo(getById("from"), false);
		
		if(origToVal != undefined) {
			getById("to").value = origToVal;
		}
		// Update "to" field
		onChangeUpdateFromAndTo(getById("to"), false);
	}
}

function onChangeUpdateFromAndTo(obj, onChangeFromTo) {
	
	if(obj.name != "") {
		if (getById("accessCriteriaType").value == "Integer") {
			var integerPart = getById("accessCriteriaIntegerPart").value;
			var unit = getById("accessCriteriaUnit").value;
			
			var valSuccess = blurUnitControl(obj, integerPart, -1);
			
			if(!valSuccess) {
				setTimeout(function(){obj.select(); obj.focus()}, 0);
				if(obj.name == "mainform:from")
					invalidFromValue = "true";
				else if(obj.name == "mainform:to")
					invalidToValue = "true";
				
			} else {
				if(obj.name == "mainform:from") {
					origFromVal = obj.value;
					invalidFromValue = "";
				} else if(obj.name == "mainform:to") {
					origToVal = obj.value;
					invalidToValue = "";
				}
					
				// Append the Unit value at the end of the original from/to value 
				obj.value = obj.value + "" + unit;
			}
			
		} else if (getById("accessCriteriaType").value == "Real") {
			var integerPart = getById("accessCriteriaIntegerPart").value;
			var decimalPart = getById("accessCriteriaDecimalPart").value;
			var unit = getById("accessCriteriaUnit").value;
			
			var changedValue = obj.value;
			
			if(onChangeFromTo) {
				// Extract the actual from/to value by removing the unit value.
				var index = obj.value.indexOf(".");
				index = parseInt(index, 10) + parseInt(decimalPart, 10) + 1;
				
				var valueBeforeUnit = obj.value.substring(0, index);
				var valueAfterUnit = obj.value.substring(index+parseInt(unit.length, 10), obj.value.length);
				var actualValue = valueBeforeUnit + valueAfterUnit;
				obj.value = actualValue;
			}
			
			// Check whether the entered data is valid or not.
			var valSuccess = blurUnitControl(obj, integerPart, decimalPart);
			
			if(!valSuccess) {
				setTimeout(function(){obj.select(); obj.focus()}, 0);
				obj.value = changedValue;
				if(obj.name == "mainform:from")
					invalidFromValue = "true";
				else if(obj.name == "mainform:to")
					invalidToValue = "true";
				
			} else {
				if(obj.name == "mainform:from") {
					origFromVal = obj.value;
					invalidFromValue = "";
				} else if(obj.name == "mainform:to") {
					origToVal = obj.value;
					invalidToValue = "";
				}
				// Append the Unit value at the end of the original from/to value 
				obj.value = obj.value + "" + unit;
			}
		}
	}
}

function validateOnRefreshAccessCriteria() {
	if(invalidFromValue == "true") {
		onChangeUpdateFromAndTo(getById("from"), true);
		return false;
	}
	
	if(invalidToValue == "true") {
		onChangeUpdateFromAndTo(getById("to"), true);
		return false;
	}
	return true;
}

function disableAccessCriteriaFields(accessCriteriaType, accessCriteriaIntegerPart, accessCriteriaUnit, accessCriteriaLength, accessCriteriaLabel, 
		accessCriteriaDecimalPart, accessCriteriaRatio, sampling, from, to, fromDate, toDate) {
	
	disableField("accessCriteriaType", accessCriteriaType);
	disableField("accessCriteriaIntegerPart", accessCriteriaIntegerPart);
	disableField("accessCriteriaUnit", accessCriteriaUnit);
	disableField("accessCriteriaLength", accessCriteriaLength);
	disableField("accessCriteriaLabel", accessCriteriaLabel);
	disableField("accessCriteriaDecimalPart", accessCriteriaDecimalPart);
	disableField("accessCriteriaRatio", accessCriteriaRatio);
	disableField("sampling", sampling);
	disableField("from", from);
	disableField("to", to);
	disableField("fromDate", fromDate);
	disableField("toDate", toDate);
}

function disableReturnedValueFields(returnedValueType, returnedValueIntegerPart, returnedValueUnit, returnedValueLength, returnedValueLabel, 
		returnedValueDecimalPart, returnedValueRatio) {
	
	disableField("returnedValueType", returnedValueType);
	disableField("returnedValueIntegerPart", returnedValueIntegerPart);
	disableField("returnedValueUnit", returnedValueUnit);
	disableField("returnedValueLength", returnedValueLength);
	disableField("returnedValueLabel",returnedValueLabel);
	disableField("returnedValueDecimalPart",returnedValueDecimalPart);
	disableField("returnedValueRatio",returnedValueRatio);
}

function setAccessCriteriaFieldsDefaultValue(accessCriteriaIntegerPart, accessCriteriaUnit, accessCriteriaLength, accessCriteriaDecimalPart, 
		accessCriteriaRatio, from, to, fromDate, toDate) {
	
	getById("accessCriteriaIntegerPart").value = accessCriteriaIntegerPart;
	getById("accessCriteriaUnit").value = accessCriteriaUnit;
	getById("accessCriteriaLength").value = accessCriteriaLength;
	getById("accessCriteriaDecimalPart").value = accessCriteriaDecimalPart;
	getById("accessCriteriaRatio").value = accessCriteriaRatio;
	getById("from").value = from;
	getById("to").value = to;
	getById("fromDate").value = fromDate;
	getById("toDate").value = toDate;
}

function setReturnedValueFieldsDefaultValue(returnedValueIntegerPart, returnedValueUnit, returnedValueLength, returnedValueDecimalPart, 
		returnedValueRatio) {
	
	getById("returnedValueIntegerPart").value = returnedValueIntegerPart;
	getById("returnedValueUnit").value = returnedValueUnit;
	getById("returnedValueLength").value = returnedValueLength;
	getById("returnedValueDecimalPart").value = returnedValueDecimalPart;
	getById("returnedValueRatio").value = returnedValueRatio;
}

function resetAccessCriteriaFields() {
	
	getById("accessCriteriaIntegerPart").value = "";
	getById("accessCriteriaUnit").value = "";
	getById("accessCriteriaLength").value = "";
	getById("accessCriteriaDecimalPart").value = "";
	getById("accessCriteriaRatio").value = "";
	getById("from").value = "";
	getById("to").value = "";
	getById("fromDate").value = "";
	getById("toDate").value = "";
}

function resetReturnedValueFields() {
	
	getById("returnedValueIntegerPart").value = "";
	getById("returnedValueUnit").value = "";
	getById("returnedValueLength").value = "";
	getById("returnedValueDecimalPart").value = "";
	getById("returnedValueRatio").value = "";
}

