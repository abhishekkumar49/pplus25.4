/* Modifications: ENH1292 */

function initCustom()
{
	var operation = getById("operation").value;
	getById("processAs").disabled = true;
	if(operation == "UPDATE")
	{
		if(getById("requestedFromHistory").value == "Y" ){
			disableStandardButtons(true, true, true);
			getById("processAs").disabled = true;
		}
		else{
			disableStandardButtons(true, false, true);
			getById("processAs").disabled = false;
		}
		document.all.AdvancesRecordDiv.style.display = "none";
		document.all.searchOptions.style.display = "none";
		//document.all.bookmark1.style.display = "none";
		
	}
	else if(operation == "ADD")
	{
		disableStandardButtons(true, true, true);
		getById("processAs").disabled = true;
		document.all.advanceAdjustments.style.display = "none"
		document.all.advanceDetail.style.display = "none"
		document.all.bookmark2.style.display = "none"
		document.all.bookmark3.style.display = "none"
	}
	
	if (isRowSelected("AdvancesRecord"))
	{
		disableStandardButtons(true, true, false);
		getById("processAs").disabled = true;
		document.all.advanceAdjustments.style.display = "block"
		document.all.advanceDetail.style.display = "block"
		document.all.bookmark2.style.display = "block"
		document.all.bookmark3.style.display = "block"
	}
}
function onSearch()
{
	disableField("advanceBalanceAdjustmentTrxAdvanceBalanceAdjustmentTrxTransactionInformationTrxAdvanceDateAdjustment", true);
	
}

function disableStandardButtons(sub , del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}

function enableButton()
{
	var operation = getById("operation");
	if (getById("fieldChangeInd").value == "true") {
		disableStandardButtons(true, true, false);
		getById("processAs").disabled = true;
		if (isRowSelected("AdvancesRecord")) {
			disableStandardButtons(false, true, false);
			getById("processAs").disabled = false;
		}
		if (operation != null && operation.value == "UPDATE") {
			if (getById("requestedFromHistory").value == "Y") {
				disableStandardButtons(false, true, true);
				getById("processAs").disabled = false;
			} else {
				disableStandardButtons(false, false, false);
				getById("processAs").disabled = false;
			}
		}
	}
}

function adjustAdvanceEvent_changed()
   {
       if (getById("adjustAdvanceEvent") == null)
           return;
       var fieldValue;
	if (getById("adjustAdvanceEvent").checked)
	    fieldValue = "Y";
    else
	    fieldValue = "N";
       if (fieldValue == "N")
       {
           var obj = getById("trxDebitCredit");
           if (obj != null) {
              obj.disabled = true;
              // Save the original class name.
              if (obj.enabledClassName == undefined)
              	   obj.enabledClassName = obj.className;
              obj.className = 'textInputDisabled';
           }
       }
	else {
		var obj = getById("trxDebitCredit");
           if (obj != null) {
               obj.disabled = false;
               if (obj.enabledClassName != undefined)
                   obj.className = obj.enabledClassName;
           }
       } 
       if (fieldValue == "N" || (getCheckedRadioByName("trxDebitCredit") != null && getCheckedRadioByName("trxDebitCredit").value == "N"))
       {
           var obj = getById("advanceBalanceAdjustmentTrxAdvanceBalanceAdjustmentTrxTransactionInformationTrxAdjustmentAmount");
           if (obj != null) {
              obj.disabled = true;
              // Save the original class name.
              if (obj.enabledClassName == undefined)
              	   obj.enabledClassName = obj.className;
              obj.className = 'textInputDisabled';
           }
       }
	else {

			var obj = getById("advanceBalanceAdjustmentTrxAdvanceBalanceAdjustmentTrxTransactionInformationTrxAdjustmentAmount");
	           if (obj != null) {
	               obj.disabled = false;
	               if (obj.enabledClassName != undefined)
	                   obj.className = obj.enabledClassName;
	           }
			
       } 

       if (fieldValue == "N")
       {
           var obj = getById("advanceBalanceAdjustmentTrxAdvanceBalanceAdjustmentTrxTransactionInformationTrxDescription");
           if (obj != null) {
              obj.disabled = true;
              // Save the original class name.
              if (obj.enabledClassName == undefined)
              	   obj.enabledClassName = obj.className;
              obj.className = 'textInputDisabled';
           }
       }
	else {
		var obj = getById("advanceBalanceAdjustmentTrxAdvanceBalanceAdjustmentTrxTransactionInformationTrxDescription");
           if (obj != null) {
               obj.disabled = false;
               if (obj.enabledClassName != undefined)
                   obj.className = obj.enabledClassName;
           }
       } 

       if (fieldValue == "N")
       {
           var obj = getById("advanceBalanceAdjustmentTrxAdvanceBalanceAdjustmentTrxTransactionInformationAdvanceToDate");
           if (obj != null) {
              obj.disabled = true;
              // Save the original class name.
              if (obj.enabledClassName == undefined)
              	   obj.enabledClassName = obj.className;
              obj.className = 'textInputDisabled';
           }
       }
	else {
		var obj = getById("advanceBalanceAdjustmentTrxAdvanceBalanceAdjustmentTrxTransactionInformationAdvanceToDate");
           if (obj != null) {
               obj.disabled = false;
               if (obj.enabledClassName != undefined)
                   obj.className = obj.enabledClassName;
           }
       } 

   } 