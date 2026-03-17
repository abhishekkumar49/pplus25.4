/* Modifications: ENH1267, ENH1152, PPLUS-2613, PPLUS-2802, ENH1291 */

function initCustom(){
	getById("viewButton").disabled = true;
	getById("delete").disabled = true;
	getById("viewApprovers").disabled = true;
	getById("approveWithdraw").disabled =true;
	var index=getSelectedRowIndex("PendingEventsInqDcIndexLine");
	if (isRowSelected('PendingEventsInqDcIndexLine')) 
	{
		//getById("viewButton").disabled = false;
		
		if(getById("mainform:PendingEventsInqDcIndexLine:"+index+":pendingEventsInqPendingEventsInqDcIndexLineDeletedRevisedInd").innerHTML=="")
		{		
			getById("delete").disabled = false;
			getById("viewButton").disabled = false;
			getById("viewApprovers").disabled = false;
			if(getById("mainform:PendingEventsInqDcIndexLine:"+index+":pendingEventsInqPendingEventsInqDcIndexLineApprovalInd").innerHTML=="PENDING" 
				|| (getById("mainform:PendingEventsInqDcIndexLine:"+index+":pendingEventsInqPendingEventsInqDcIndexLineApprovalInd").innerHTML=="APPROVED" 
					&& getById("isAlreadyApprover").value == "true")) 
				getById("approveWithdraw").disabled = false;
			
		}
		else 
		{
			getById("delete").disabled = true;
			getById("viewButton").disabled = true;
			getById("viewApprovers").disabled = true;
			getById("approveWithdraw").disabled = true;
		}
		
		
		if(getById("mainform:PendingEventsInqDcIndexLine:"+index+":pendingEventsInqPendingEventsInqDcIndexLineTrxCode").innerHTML=="MCPD")
			getById("viewButton").disabled = true;
		
	}	
	else 
	{
		getById("viewButton").disabled = true;
		getById("delete").disabled = true;
		
	}
	if(getById("criteriaDisabled").value == "true"){
		getById("searchBtn").disabled = true;
		disableFields(true);
	}else
		disableFields(false);
	
	if (getById("enableNextBtn").value == "Y") {
		getById("nextBtn").disabled = false;
	} else {
		getById("nextBtn").disabled = true;
	}
	if (getById("enablePrevBtn").value == "Y") {
		getById("prevBtn").disabled = false;
	} else {
		getById("prevBtn").disabled = true;
	}
}

function criteriasDisabled(){
	if(getById("criteriaDisabled").value == "true")
		return true;
	else
		return false;
}
function disableFields(dis){
	disableField("masterId", dis);
	disableField("agentId", dis);
	disableField("dcTrx", dis);
	disableField("agentProfile", dis);
	disableField("effectiveDate", dis);
	disableField("originatorCode", dis);
	disableField("searchCompanyCode",dis);
}
function onDelete()
{
	var result=confirm("Are you sure you want to delete the record?");
	if(result)
		getById("deleteStatus").value="yes";
	else
		getById("deleteStatus").value="no";
}

function isApproverInfoModalDialogRendered() {
	if (getById("isApproverInfoDialogVisible").value == "true") {
		return true;
	} else {
		return false;
	}
}

function prepareApproverInfoModalDialogControls() {

}

function onApproverInfoModalDialogClose() {

}

function onApproverInfoModalDialogSubmit() {

}

function onApproveWithdraw() {
	if (getById("isAlreadyApprover").value == "true") {
		var ans = confirm("User already approved this adjustment – Do you want to withdraw the approval?");
		if (ans) {
			getById("withdrawApproval").value = true;
			return true;
		} else {
			getById("withdrawApproval").value = false;
			return false;
		}
	}
}