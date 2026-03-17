/* Modifications: PP1402-77, PPLUSDEV-10367, PPLUSDEV-10444, ENH1328, ENH1372 */

function initCustom(){
	if(getById("operation").value =="ADD"){	
	    
		disableButtons(true,true,true);		
		disableFields(false);
		payeePayeeStatus_changed();
		payeePayCode_changed(getCheckedRadio(document.getElementsByName("payeePayCode")));
		//Begin ** SPR 94 ** VA ** Rel 8.02 ** 7/29/2008
		//payeePayeePaymentMethod_changed(getCheckedRadio(document.getElementsByName("payeePayeePaymentMethod")));
		payeePayeePaymentMethod_changed();
		//End ** SPR 94 ** VA ** Rel 8.02 ** 7/29/2008
	}else if(getById("operation").value =="UPDATE"){
	      
		disableButtons(false,false,false);		
		disableFields(false);
		payeePayeeStatus_changed();
		payeePayCode_changed(getCheckedRadio(document.getElementsByName("payeePayCode")));
		//Begin ** SPR 94 ** VA ** Rel 8.02 ** 7/29/2008
		//payeePayeePaymentMethod_changed(getCheckedRadio(document.getElementsByName("payeePayeePaymentMethod")));
		payeePayeePaymentMethod_changed();
		//End ** SPR 94 ** VA ** Rel 8.02 ** 7/29/2008
	}else if(getById("operation").value =="INQUIRY"){	    	    
		disableFields(true);
			
		disableButtons(true,true,true);
	}

	attachZipHandlers("mainform:payeeZipPrefix");
	setTabbingOrder();
	stateCountry();
	zipMandatory();
}

function stateCountry() {
	var co = document.getElementById("mainform:payeeCountryCode").value;
	var eS = document.getElementById("mainform:payeeStateCode").value;

	if (co == "US") {

		document.querySelector("#mainform\\:payeeStateCodeLabel").classList.add("textLabelRequired");
	}
	else {
		document.querySelector("#mainform\\:payeeStateCodeLabel").classList.remove("textLabelRequired");
	}

}
	
function zipMandatory() {
	var co = document.getElementById("mainform:payeeCountryCode").value;
	var zp = document.getElementById("mainform:payeeZipPrefix").value;
	
	    if(co == "US"){
	            
	    document.querySelector("#mainform\\:payeeZipPrefixLabel").classList.add("textLabelRequired");
	    }
	    else{
	        document.querySelector("#mainform\\:payeeZipPrefixLabel").classList.remove("textLabelRequired");
	    }
	
	}
	
function setTabbingOrder(){
	getById("payeePayeeStatus").tabIndex = 1;
	getById("payeePayCode").tabIndex = 1;
	getById("payeeAssgPriorityNumber").tabIndex = 1;
	getById("payeeTaxNumber").tabIndex = 1;
	getById("ssnVerifyInd").tabIndex = 1;
	
	getById("payeeNamePrefix").tabIndex = 1;
	getById("payeeFirstName").tabIndex = 2;
	getById("payeeLastName").tabIndex = 3;
	getById("payeeNameSuffix").tabIndex = 4;
	getById("payeeCorpName").tabIndex = 5;
	getById("payeeEffectiveDate_input").tabIndex = 6;
	getById("payeeAddressLine1").tabIndex = 7;
	getById("payeeAddressLine2").tabIndex = 8;
	getById("payeeAddressLine3").tabIndex = 9;
	getById("payeeAddressLine4").tabIndex = 10;
	getById("payeeZipPrefix").tabIndex = 11;
	getById("payeeZipSuffix").tabIndex = 12;
	getById("payeeCityCode").tabIndex = 13;
	getById("payeeStateCode").tabIndex = 14;
	getById("payeeCountryCode").tabIndex = 15;
	getById("payeePayeeDefinitionCode").tabIndex=16;
	getById("payeePayeeAmount").tabIndex=17;
	getById("payeeFirstYrRenewCode").tabIndex=18;
	getById("taxableInd").tabIndex=19;
	getById("payeeUserArea1").tabIndex=20;
	
	
	getById("payeeAssgPaymentFrequency").tabIndex = 20;
	getById("payeeAssgNextPaymentDate_input").tabIndex=20;
	getById("payeeAssgMinAmountOverride").tabIndex=20;
	getById("assgHoldIndicator").tabIndex=20;
	getById("payeePayeePaymentMethod").tabIndex=20;
	getById("payeeEftInd").tabIndex=20;
	getById("payeePayeeAccountNumber").tabIndex=20;
	getById("payeePayeeTransitRouting").tabIndex=20;

	
	
}

function onAgentPersonalMiscellaneousDeductionsRowSelection(tableRow, isSelected){	
	if(isSelected){
		getById("operation").value = "UPDATE";
	}	  
	else{
		getById("operation").value = "INQUIRY";
	}
} 

function disableButtons(cancel, del, sub){
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function enableButton()
{    
	if(getById("fieldChangeInd").value == "true")	 
		{	    
		if(getById("operation").value == "UPDATE")
		{		
			disableButtons(false,false,false);
		}else
		{		    
			disableButtons(false,true,false);
		}
	}
	if(getById("revocableAssignInd").checked == true)
		getById("payeeAssignmentLimit").disabled = false;
	else{
		getById("payeeAssignmentLimit").disabled = true;
		getById("payeeAssignmentLimit").value = "$0.00";
	}
	stateCountry();
	zipMandatory();
}

function disableFields(isTrue){
	disableField("payeePayeeStatus", isTrue);
	disableField("payeePayCode", isTrue);
	disableField("payeeTaxNumber", isTrue);
	disableField("ssnVerifyInd", isTrue);
	disableField("payeeNamePrefix", isTrue);
	disableField("payeeFirstName", isTrue);
	disableField("payeeLastName", isTrue);
	disableField("payeeNameSuffix", isTrue);
	disableField("payeeCorpName", isTrue);
	disableField("payeeEffectiveDate", isTrue);
	disableField("payeeAddressLine1", isTrue);
	disableField("payeeAddressLine2", isTrue);
	disableField("payeeAddressLine3", isTrue);
	disableField("payeeAddressLine4", isTrue);
	disableField("payeeCityCode", isTrue);
	disableField("payeeStateCode", isTrue);
	disableField("payeeZipPrefix", isTrue);
	disableField("payeeZipSuffix", isTrue);
	disableField("payeeCountryCode", isTrue);
	disableField("payeePayeeDefinitionCode", isTrue);
	disableField("payeePayeeAmount", isTrue);
	disableField("payeeFirstYrRenewCode", isTrue);
	disableField("taxableInd", isTrue);
	disableField("payeeAssgPriorityNumber", isTrue);
	disableField("payeeAssgPaymentFrequency", isTrue);
	disableField("payeeAssgNextPaymentDate", isTrue);
	disableField("payeeAssgMinAmountOverride", isTrue);
	disableField("assgHoldIndicator", isTrue);
	disableField("payeePayeePaymentMethod", isTrue);
	disableField("payeeEftInd", isTrue);
	disableField("payeePayeeAccountNumber", isTrue);
	disableField("payeePayeeTransitRouting", isTrue);
	disableField("payeeAssgMinAmountOverride", isTrue);
	disableField("payeeUserArea1", isTrue);
	disableField("revocableAssignInd", isTrue);
	disableField("payeeAssignmentLimit", isTrue);
}

function onSubmit(){
	disableFields(false);
}

function onDelete(){
	disableFields(false);
}

function clearPayeeAmtPct(){
	var obj = getCheckedRadio(document.getElementsByName("payeePayeeDefinitionCode"));
	getById("payeePayeeAmount").value="";
}

function onAdd(){
	return true;
}

function payeePayeeStatus_changed()
{
  
   /*if(getById("operation").value !="INQUIRY"){
        if (getById("payeePayeeStatus").value == null)
            return;
        var fieldValue = getById("payeePayeeStatus").value
        if (fieldValue == "A")
        {
			var obj = getById("payeeAssgNextPaymentDate").value;
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        }
		else { 
            var obj = getById("payeeAssgNextPaymentDate");
            if (obj != null) {
               obj.disabled = false;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
             obj.className = 'textInputDisabled';
            }
        } 

        if (fieldValue == "I" || 
             fieldValue == "T")
        {
            if (getById("payeeAssgNextPaymentDate") != null) {
                getById("payeeAssgNextPaymentDate").value = '12319999';
            }
        }

        if (fieldValue == "I" || 
             fieldValue == "T")
        {
            var obj = getById("payeeAssgNextPaymentDate");
            if (obj != null) {
               obj.disabled = false;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
             obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("payeeAssgNextPaymentDate");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        } 
	}*/
}

    
function payeePayCode_changed(obj)
{
	if (getById("operation").value != "INQUIRY") {
		if (getById("payeePayCode") == null)
			return;
		if (obj == null)
			return;
		var fieldValue;
		var payValue;
		if (isRowSelected('PayeeMainPayeeArea')) {
			payValue = getById("payeePayCode").value;
			if (payValue == "I" || payValue == " ") {
				fieldValue = "I";
			} else {
				fieldValue = "C";
			}
		} else
			fieldValue = obj.value;
        
        if (fieldValue == "I")
        {
            if (getById("payeeCorpName") != null) {
                getById("payeeCorpName").value = '';
            }
        }

        if (fieldValue == "I")
        {
            var obj = getById("payeeCorpName");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("payeeCorpName");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        } 

        if (fieldValue == "I")
        {
			var obj = getById("payeeFirstName");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        }
		else {
            var obj = getById("payeeFirstName");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        } 

        if (fieldValue == "I")
        {
			var obj = getById("payeeLastName");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        }
		else {
            var obj = getById("payeeLastName");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        } 

        if (fieldValue == "I")
        {
			var obj = getById("payeeNamePrefix");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        }
		else {
            var obj = getById("payeeNamePrefix");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        } 

        if (fieldValue == "I")
        {
			var obj = getById("payeeNameSuffix");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        }
		else {
            var obj = getById("payeeNameSuffix");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        } 

        if (fieldValue == "C" || fieldValue == "N")
        {
            if (getById("payeeFirstName") != null) {
                getById("payeeFirstName").value = '';
            }
        }

        if (fieldValue == "C" || fieldValue == "N")
        {
            if (getById("payeeLastName") != null) {
                getById("payeeLastName").value = '';
            }
        }

        if (fieldValue == "C" || fieldValue == "N")
        {
            if (getById("payeeNamePrefix") != null) {
                getById("payeeNamePrefix").value = '';
            }
        }

        if (fieldValue == "C" || fieldValue == "N")
        {
            if (getById("payeeNameSuffix") != null) {
                getById("payeeNameSuffix").value = '';
            }
        }

        if (fieldValue == "C" || fieldValue == "N")
        {
            var obj = getById("payeeFirstName");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("payeeFirstName");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        } 

        if (fieldValue == "C" || fieldValue == "N")
        {
            var obj = getById("payeeLastName");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("payeeLastName");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        } 

        if (fieldValue == "C" || fieldValue == "N")
        {
            var obj = getById("payeeNamePrefix");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("payeeNamePrefix");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        } 

        if (fieldValue == "C" || fieldValue == "N")
        {
            var obj = getById("payeeNameSuffix");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("payeeNameSuffix");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        } 

        if (fieldValue == "C" || fieldValue == "N")
        {
			var obj = getById("payeeCorpName");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        }
		else {
            var obj = getById("payeeCorpName");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        } 
	}
}

//Begin ** SPR 94 ** VA ** Rel 8.02 ** 7/29/2008
function payeePayeePaymentMethod_changed()
{
	//Begin ** SPR 359 ** VA ** Rel 12.01 ** 11/09/2011
	var obj = getCheckedRadio(document.getElementsByName("mainform:payeePayeePaymentMethod"));
	//End ** SPR 359 ** VA ** Rel 12.01 ** 11/09/2011
	//End ** SPR 94 ** VA ** Rel 8.02 ** 7/29/2008
	if(getById("operation").value !="INQUIRY"){
        if (getById("payeePayeePaymentMethod") == null)
            return;
		if (obj == null)
		    return;
		    
        var fieldValue = obj.value;
        if (fieldValue == "C")
        {
            if (getById("payeeEftInd") != null) {
                getById("payeeEftInd").value = '';
            }
        }
        
        if (fieldValue == "C")
        {
            if (getById("payeePayeeAccountNumber") != null) {
                getById("payeePayeeAccountNumber").value = '';
            }
        }

        if (fieldValue == "C")
        {
            if (getById("payeePayeeTransitRouting") != null) {
                getById("payeePayeeTransitRouting").value = '';
            }
        }
        
        if (fieldValue == "C")
        {
            var obj = getById("payeeEftInd");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("payeeEftInd");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        }

        if (fieldValue == "C")
        {
            var obj = getById("payeePayeeAccountNumber");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("payeePayeeAccountNumber");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        } 

        if (fieldValue == "C")
        {
            var obj = getById("payeePayeeTransitRouting");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        }
		else {
			var obj = getById("payeePayeeTransitRouting");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        } 
        
        if (fieldValue == "E")
        {
			var obj = getById("payeeEftInd");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        }
		else {
            var obj = getById("payeeEftInd");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        }

        if (fieldValue == "E")
        {
			var obj = getById("payeePayeeAccountNumber");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        }
		else {
            var obj = getById("payeePayeeAccountNumber");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        } 

        if (fieldValue == "E")
        {
			var obj = getById("payeePayeeTransitRouting");
            if (obj != null) {
                obj.disabled = false;
                if (obj.enabledClassName != undefined)
                    obj.className = obj.enabledClassName;
            }
        }
		else {
            var obj = getById("payeePayeeTransitRouting");
            if (obj != null) {
               obj.disabled = true;
               // Save the original class name.
               if (obj.enabledClassName == undefined)
               	   obj.enabledClassName = obj.className;
               obj.className = 'textInputDisabled';
            }
        } 
	}
}

function autoFillCityState(){
	var zipID = "mainform:payeeZipPrefix";
	var cityID = "mainform:payeeCityCode";
	var stateID = "mainform:payeeStateCode";
	if(getById("mainform:payeeCountryCode").value == "US"){
		fillStateCity(zipID, cityID, stateID);
	}
}