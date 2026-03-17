//Modifications: PPREL14-859, ENH1273, PPLUS-3585 , PPLUSDEV-6076 ,PPLUSDEV-6284, PPLUSDEV-6433 ,PPLUDDEV-6961, ENH1292, PPLUSDEV-6795, 
//				 PPLUSDEV-8249, ENH0789

var flag = "true";
var doubleCheckFlag = "false";

function initCustom()
{    
	if (getById("afterDeleteInd").value == "true") {
		disableFields();
		disableField("writingAgentChangeTransactionEffectiveDate", true);
		getById("processAs").disabled = true;
		getById("displayOrigProducers_Pending").disabled = true;
	}
	if (getById("validationErrorsProcessAction").value == "CS") {
		getById('Submit').click();
		return;
	} 
	if (getById("reverseEvent").value=="on") {
		getById("reverseEvent").disabled = false;
	} else {
		getById("reverseEvent").disabled = true;
	}
	getById("role").disabled = true;
	getById("prodRecCommSplit1st_Total").disabled = true;
	getById("prodRecCommSplitRen_Total").disabled = true;
	getById("prodRecProdSplit1st_Total").disabled = true;
	getById("prodRecProdSplitRen_Total").disabled = true;
	getById("processAs").disabled = true;
	if(getById("displayOrigProducers_Pending").checked == true){
		doubleCheckFlag = "true";
		getById("displayOrigProducers_Pending").disabled = false;
	}else 
		getById("displayOrigProducers_Pending").disabled = true;
	if (getById("operation").value == "ADD") {
		if (!getById("teamIdChangeInd").checked) {
			if (getById("prodRecAgentId1").value == "") {
				disableButtons(true, true, true);
				getById("processAs").disabled = true;
				disableFields();
			} else {
				disableButtons(false, true, false);
				getById("processAs").disabled = false;
				enableFields()
			}
		} else if (getById("teamIdChangeInd").checked) {
			disableFields();
		}
	}
	
	else if(getById("operation").value == "DELETE/UPDATE")
	{
		getById("displayOrigProducers_Pending").disabled = false;
		if(getById("requestedFromHistory").value == "true")
		{
			disableFeildsForHistory();
	    }
 		else {
			if (getById("writingAgentChangeTransactionReversalCode").innerHTML == "R")
				getById("reverseEvent").checked = true;

			if (getById("fieldChangeInd").value == "true") {
				disableButtons(false, false, false);
				getById("processAs").disabled = false;
			} else {
				disableButtons(true, false, true);
				getById("processAs").disabled = false;
				if (getById("teamIdChangeInd").checked) {
					disableFields();
					disableButtons(false, true, false);
				}
			}

		}
	}
	if (getById("ifOldTeamIdExist").value == "true") {
		getById("teamIdChangeInd").disabled = false;
	} else {
		getById("teamIdChangeInd").disabled = true;
	}
	
}	
	
function onProducerGroupRecordsProducerGroupsProducerRecordRowSelection(
		tableRow, isSelected) {
	if (isSelected && !getById("teamIdChangeInd").checked) {
		if (isSelected) {
			enableFields();
			disableButtons(false, true, false);
			getById("processAs").disabled = false;
			getById("role").disabled = false;
		} else {
			enableFields();
			getById("role").disabled = false;
		}
	} else if (isSelected && getById("teamIdChangeInd").checked) {
		disableFields();
		disableButtons(false, true, false);
	}
}

function disableButtons(cancel, del, sub)
{
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
	
}

function enableButtons()
{
	
	if(getById("operation").value == "DELETE/UPDATE")
	{
		if(getById("requestedFromHistory").value == "true")
		{
			if(getById("reverseEvent").checked){
				disableButtons(true,true,false);
				getById("processAs").disabled = false;
			}else{
				disableButtons(true, true, true);
				getById("processAs").disabled = false;
			}	
				
		}else{
			if(getById("fieldChangeInd").value == "true")
			{
				disableButtons(false,false,false);
				getById("processAs").disabled = false;
				if(flag == "true"){
					doubleCheckFlag = "true";
					getById("displayOrigProducers_Pending").disabled = false;
				}else{
					getById("displayOrigProducers_Pending").disabled = true;
					flag = "true";
				}
			}
		}
	}
	if(getById("operation").value == "ADD")
	{
		if(getById("fieldChangeInd").value == "true")
		{
			if(flag == "true"){
				doubleCheckFlag = "true";
				getById("displayOrigProducers_Pending").disabled = false;
			}else{
				getById("displayOrigProducers_Pending").disabled = true;
				flag = "true";
			}
			disableButtons(false,true,false);
			getById("processAs").disabled = false;
		}else{
			getById("displayOrigProducers_Pending").disabled = true;
			flag = "true";
			disableButtons(false,true,true);
			getById("processAs").disabled = true;
			if (getById("teamIdChangeInd").checked) {
				disableButtons(false, true, false);
			}
		}	
	}
}

function disableFields()
{ 
	for( var i=1;i<=10;i++)
	{
		getById("prodRecAgentId"+i).disabled = true; 
		getById("prodRecAgentProfile"+i).disabled = true;
		getById("prodRecAgentName"+i).disabled = true;
		getById("commFirstYear"+i).disabled = true;
		getById("commSplitRen"+i).disabled = true;
		getById("prodFirstYear"+i).disabled = true;
		getById("prodSplitRen"+i).disabled = true;
		getById("replaceHierarchy"+i).disabled = true;
	}
}

function enableFields()
{
	for( i=1;i<=10;i++)
	{
		getById("prodRecAgentId"+i).disabled = false; 
		getById("prodRecAgentProfile"+i).disabled = false;
		getById("prodRecAgentName"+i).disabled = false;
		getById("commFirstYear"+i).disabled = false;
		getById("commSplitRen"+i).disabled = false;
		getById("prodFirstYear"+i).disabled = false;
		getById("prodSplitRen"+i).disabled = false;
		getById("replaceHierarchy"+i).disabled = false;
	}
}

function totalSplitCal()
{
	var i,j,k,m,n;
	var commSplit1st_Total = new Number();
	var commSplitRen_Total = new Number();
	var prodSplit1st_Total = new Number();
	var prodSplitRen_Total = new Number();
	
	for( i=1;i<=10;i++)
	{
		var newCommSplit1s = "";
  		var newCommSplitRen = "";
		var newProdSplit1st = "";
		var newProdSplitRen = "";
		
		var commSplit1s = getById("commFirstYear"+i).value;
		var commSplitRen = getById("commSplitRen"+i).value;
		var prodSplit1st = getById("prodFirstYear"+i).value;
		var prodSplitRen = getById("prodSplitRen"+i).value;
		
		for( j=0;j<=commSplit1s.length ;j++)
		{
			if (commSplit1s.charAt(j) == "%") {
				continue;
			}
			newCommSplit1s += commSplit1s.charAt(j);		
		}
		
		for( k=0;k<=commSplitRen.length ;k++)
		{
			if (commSplitRen.charAt(k) == "%") {
				continue;
			}
			newCommSplitRen += commSplitRen.charAt(k);		
		}
		
		for( m=0;m<=prodSplit1st.length ;m++)
		{
			if (prodSplit1st.charAt(m) == "%") {
				continue;
			}
			newProdSplit1st += prodSplit1st.charAt(m);		
		}
		
		for( n=0;n<=prodSplitRen.length ;n++)
		{
			if (prodSplitRen.charAt(n) == "%") {
				continue;
			}
			newProdSplitRen += prodSplitRen.charAt(n);	
		
		}
	
		commSplit1st_Total = Number(commSplit1st_Total) + Number(newCommSplit1s);
		commSplitRen_Total = Number(commSplitRen_Total) + Number(newCommSplitRen);
		prodSplit1st_Total = Number(prodSplit1st_Total) + Number(newProdSplit1st);
		prodSplitRen_Total = Number(prodSplitRen_Total) + Number(newProdSplitRen);
	
	}
	
	getById("prodRecCommSplit1st_Total").value = (commSplit1st_Total.toFixed(2)).toString()+"%";
	getById("prodRecCommSplitRen_Total").value = (commSplitRen_Total.toFixed(2)).toString()+"%";
	getById("prodRecProdSplit1st_Total").value = (prodSplit1st_Total.toFixed(2)).toString()+"%";
	getById("prodRecProdSplitRen_Total").value = (prodSplitRen_Total.toFixed(2)).toString()+"%";
}		

function checkField(field)
{	
	enableButtons();
	totalSplitCal();
}		

function disableFeildsForHistory()
{
			getById("reverseEvent").disabled = false;
			getById("displayOrigProducers_Pending").disabled = false;
			getById("mainform:writingAgentChangeTransactionEffectiveDate_input").disabled = true;
			getById("restrictAccount").disabled = true;
			getById("role").disabled = true;
			getById("prodRecCommSplit1st_Total").disabled = true;
			getById("prodRecCommSplitRen_Total").disabled = true;
			getById("prodRecProdSplit1st_Total").disabled = true;
			getById("prodRecProdSplitRen_Total").disabled = true;
			disableFields();
			if(getById("reverseEvent").checked){
				disableButtons(true,true,false);
				getById("processAs").disabled = false;
		}else{
			disableButtons(true, true, true);
			getById("processAs").disabled = false;
		}	
				
}
function onSubmit()
{
	getById("writingAgentChangeTransactionEffectiveDate").disabled = false;
	getById("prodRecCommSplit1st_Total").disabled = false;
	getById("prodRecCommSplitRen_Total").disabled = false;
	getById("prodRecProdSplit1st_Total").disabled = false;
	getById("prodRecProdSplitRen_Total").disabled = false;
	getById("role").disabled = false;
}


function enableButtons1(){
	if(doubleCheckFlag == "false"){
		flag = "false";
	}
	enableButtons();
}

function isValidationErrorsWarningMessageModalDialogRendered() {
	if (getById("isValidationErrorsWarningMessageDialogVisible").value == "true") {
		return true;
	} else {
		return false;
	}
}

function prepareValidationErrorsWarningMessageModalDialogControls() {
	var warningMessage = getById("validationErrorsWarningMessageModalDialogForm:warningMsgLabel").innerText;
	getById("validationErrorsWarningMessageModalDialogForm:warningMsgLabel").innerText = warningMessage.replace(":", ".");
}

function onValidationErrorsWarningMessageModalDialogClose() {

}

function onValidationErrorsWarningMessageModalDialogSubmit() {

}

function isValidationErrorsMessageModalDialogRendered() {
	if (getById("isValidationErrorsMessageDialogVisible").value == "true") {
		return true;
	} else {
		return false;
	}
}

function prepareValidationErrorsMessageModalDialogControls() {
	var errMessage = getById("validationErrorsMessageModalDialogForm:errorMsgLabel").innerText;
	getById("validationErrorsMessageModalDialogForm:errorMsgLabel").innerText = errMessage.replace(":", "");
}

function onValidationErrorsMessageModalDialogClose() {

}

function onValidationErrorsMessageModalDialogSubmit() {

}

function isValidationWarningErrorRecordsModalDialogRendered() {
	if (getById("isValidationWarningErrorRecordsDialogVisible").value == "true") {
		return true;
	} else {
		return false;
	}
}

function prepareValidationWarningErrorRecordsModalDialogControls() {
}

function onValidationWarningErrorRecordsModalDialogClose() {

}

function onValidationWarningErrorRecordsModalDialogSubmit() {

}
//-----
function isRealTimeValidationErrorsWarningMessageModalDialogRendered() {
	if (getById("isRealtimeValidationErrorsWarningMessageDialogVisible").value == "true") {
		return true;
	} else {
		return false;
	}
}

function prepareRealTimeValidationErrorsWarningMessageModalDialogControls() {
	var warningMessage = getById("realTimeValidationErrorsWarningMessageModalDialogForm:realTimewarningMsgLabel").innerText;
	getById("realTimeValidationErrorsWarningMessageModalDialogForm:realTimewarningMsgLabel").innerText = warningMessage.replace(":", ".");
}

function onRealTimeValidationErrorsWarningMessageModalDialogClose() {

}

function onRealTimeValidationErrorsWarningMessageModalDialogSubmit() {

}
//-----------------
function isRealTimeValidationWarningMessageModalDialogRendered() {
	if (getById("isRealtimeValidationWarningMessageDialogVisible").value == "true") {
		return true;
	} else {
		return false;
	}
}

function prepareRealTimeValidationWarningMessageModalDialogControls() {
	var warningMessage = getById("realTimeValidationWarningMessageModalDialogForm:realTimeErrwarningMsgLabel").innerText;
	getById("realTimeValidationWarningMessageModalDialogForm:realTimeErrwarningMsgLabel").innerText = warningMessage.replace(":", ".");
}

function onRealTimeValidationWarningMessageModalDialogClose() {

}

function onRealTimeValidationWarningMessageModalDialogSubmit() {

}

function teamIdChange() {
	if (getById("teamIdChangeInd").checked) {
		disableFields();
		disableButtons(false, true, false);
	} else {
		if (isRowSelected("ProducerGroupRecordsProducerGroupsProducerRecord")) {
			if (!getById("teamIdChangeInd").checked) {
				enableFields();
			}
		}
	}
}