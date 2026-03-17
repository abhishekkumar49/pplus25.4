/* Modifications: T0180 , ENH1290 , PPLUSDEV-7056 */ 

function initCustom(){
	 if (getById("currentPage").value == "ProducerFilter") {
		disableButtons(true, true, true);
		enableDisablePageElements();
		enableSelectAll();
		if (getById("selectedRecordCount").value != undefined
				&& getById("selectedRecordCount").value > 0) {
			getById("submitbutton").disabled = false;
		}
	}else if (getById("operation").value =="ADD"){
		disableButtons(true,true,true);
		disableFields(false, false, false, true, true, false, false);
	}else if (getById("operation").value =="UPDATE"){
		disableButtons(false,false,true);
		disableFields(true, false, false, false, false, false, false);
	}else if (getById("operation").value =="INQUIRY"){
		disableFields(true, true, true, true, true, true, true);
		disableButtons(true,true,true);
	}else if (getById("operation").value == "CS" || getById("operation").value == "FP" || getById("operation").value == "SPP") {
		getById('Submit').click();
		return;
	}
}

function disableFields(contractType,  contractTemplateEffectiveDate,  contractTemplateAbcQualifier,  abcFactor1,  abcFactor,  contractTemplateVestingRule,  contractTemplateDurationCalcRule)
{
	disableField("contractType",contractType);
	disableField("contractTemplateEffectiveDate",contractTemplateEffectiveDate);
	disableField("contractTemplateAbcQualifier",contractTemplateAbcQualifier);
	disableField("abcFactor1",abcFactor1);
	disableField("abcFactor",abcFactor);
	disableField("contractTemplateVestingRule",contractTemplateVestingRule);
}   

function onVestingRuleChange(){
	contractTemplateVestingRule_changed();
    onCommissionVestingCodeChange();
    onServiceFeeVestingCodeChange();
    onExpAllowanceVestingCodeChange();
    onAbcVestingCodeChange();
    enableButton();
}

function disableButtons(cancel, del, sub)
{
	if(getById("cancelbutton")!=null) {getById("cancelbutton").disabled = cancel;}
	if(getById("deletebutton")!=null) {getById("deletebutton").disabled = del;}
	if(getById("submitbutton")!=null) {getById("submitbutton").disabled = sub;}
}

function enableButton() {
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

function onSubmit(){
	disableFields(false, false, false, false, false, false, false); 
}

function onDelete(){
	disableFields(false, false, false, false, false, false, false); 
}

function contractTemplateVestingRule_changed()
{
   if (getById("contractTemplateVestingRule") == null)
       return;
   var fieldValue = getById("contractTemplateVestingRule").value
   if (fieldValue == "1" || 
        fieldValue == "2" || 
        fieldValue == "3" || 
         fieldValue == " ")
    {
        if (getById("contractTemplateCommissionVestingCode") != null) {
            getById("contractTemplateCommissionVestingCode").value = 'N';
        }
    }

    if (fieldValue == "1" || 
         fieldValue == "2" || 
         fieldValue == "3" || 
         fieldValue == " ")
    {
        if (getById("contractTemplateServiceFeeVestingCode") != null) {
            getById("contractTemplateServiceFeeVestingCode").value = 'N';
        }
    }

    if (fieldValue == "1" || 
           fieldValue == "2" || 
           fieldValue == "3" || 
           fieldValue == " ")
      {
          if (getById("contractTemplateExpAllowanceVestingCode") != null) {
              getById("contractTemplateExpAllowanceVestingCode").value = 'N';
          }
      }

    if (fieldValue == "1" || 
           fieldValue == "2" || 
           fieldValue == "3" || 
           fieldValue == " ")
      {
          if (getById("contractTemplateAbcVestingCode") != null) {
              getById("contractTemplateAbcVestingCode").value = 'N';
          }
      }

      if (fieldValue == "4")
      {
    	  disableField("contractTemplateCommissionVestingCode", false);
      }
	else {
          disableField("contractTemplateCommissionVestingCode", true);
      } 

      if (fieldValue == "4")
      {
    	  disableField("contractTemplateServiceFeeVestingCode", false);
      }
	else {
          disableField("contractTemplateServiceFeeVestingCode", true);
      } 

      if (fieldValue == "4")
      {
    	  disableField("contractTemplateExpAllowanceVestingCode", false);
      }
	else {
          disableField("contractTemplateExpAllowanceVestingCode", true);
      } 

      if (fieldValue == "4")
      {
    	  disableField("contractTemplateAbcVestingCode", false);
      }
	else {
          disableField("contractTemplateAbcVestingCode", true);
      } 

  }
  
function onCommissionVestingCodeChange()
{
      if (getById("contractTemplateCommissionVestingCode") == null)
          return;
      var fieldValue = getById("contractTemplateCommissionVestingCode").value
      if (fieldValue == "N")
      {
          if (getById("commissionVestingDuration") != null) {
              getById("commissionVestingDuration").value = ' ';
          }
      }

      if (fieldValue == "N")
      {
          disableField("commissionVestingDuration", true);
      }
	else {
		disableField("commissionVestingDuration", false);
      } 

      if (fieldValue == "C" ||fieldValue == "P")
      {
    	  disableField("commissionVestingDuration", false);
      }
	else {
          disableField("commissionVestingDuration", true);
      } 

	enableButton();
}

  
function onServiceFeeVestingCodeChange()
{
      if (getById("contractTemplateServiceFeeVestingCode") == null)
          return;
      var fieldValue = getById("contractTemplateServiceFeeVestingCode").value
      if (fieldValue == "N")
      {
          if (getById("serviceFeeVestingDuration") != null) {
              getById("serviceFeeVestingDuration").value = ' ';
          }
      }

      if (fieldValue == "N")
      {
          disableField("serviceFeeVestingDuration", true);
      }
	else {
		disableField("serviceFeeVestingDuration" , false);
      } 

      if (fieldValue == "C" ||fieldValue == "P")
      {
    	  disableField("serviceFeeVestingDuration", false);
      }
	else {
          disableField("serviceFeeVestingDuration", true);
      } 
	enableButton();
}

  
function onExpAllowanceVestingCodeChange()
{
      if (getById("contractTemplateExpAllowanceVestingCode") == null)
          return;
      var fieldValue = getById("contractTemplateExpAllowanceVestingCode").value
      if (fieldValue == "N")
      {
          if (getById("expAllowanceVestingDuration") != null) {
              getById("expAllowanceVestingDuration").value = ' ';
          }
      }

      if (fieldValue == "N")
      {
          disableField("expAllowanceVestingDuration", true);
      }
	else {
		disableField("expAllowanceVestingDuration", false);
      } 

      if (fieldValue == "C" || fieldValue == "P")
      {
    	  disableField("expAllowanceVestingDuration", false);
      }
	else {
          disableField("expAllowanceVestingDuration", true);
      } 
	enableButton();
  }

  
function onAbcVestingCodeChange()
{
      if (getById("contractTemplateAbcVestingCode") == null)
          return;
      var fieldValue = getById("contractTemplateAbcVestingCode").value
      if (fieldValue == "N")
      {
          if (getById("abcVestingDuration") != null) {
              getById("abcVestingDuration").value = ' ';
          }
      }

      if (fieldValue == "N")
      {
          disableField("abcVestingDuration", true);
      }
	else {
		disableField("abcVestingDuration", false);
	} 

      if (fieldValue == "C" ||fieldValue == "P")
      {
    	  disableField("abcVestingDuration", false);
      }
	else {
         disableField("abcVestingDuration", true);
      } 
	enableButton();
}

function prepareCascadingModalDialogControls() {
	var confirmationMessage = getById("cascadingModalDialogForm:confirmMsgLabel").innerText;
	getById("cascadingModalDialogForm:confirmMsgLabel").innerText = confirmationMessage.replace(":", "");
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

/*function enableDisableFields(disabled){
	disableField("producerIdFrom",disabled);
	disableField("producerIdTo",disabled);
	disableField("region",disabled);	
	disableField("effDateFrom",disabled);
	disableField("effDateTo",disabled);
	disableField("paymentMode",disabled);	
	disableField("status",disabled);
	disableField("producerType",disabled);
	disableField("officeId",disabled);
	disableField("typeOfContract", disabled);
}*/

function enableDisablePageElements() {
	disableField("hierarchyLevel", true);
	disableField("typeOfContract", true);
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

function onSubmit() {
	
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