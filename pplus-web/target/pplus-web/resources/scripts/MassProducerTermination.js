/* Modifications: ENH1154, ENH1267,ENH1406 */

function initCustom()
{
	getById("printEntireHierarchyBtn").className="buttonBig";
	
	disableField("agentId", true);
	disableField("masterAgentId", true);
	disableField("recoupSw", true);
	disableField("massTerminationRecordRevertToInd", true);
	disableField("terminateDownlineSw", true);
	getById("deletebutton").disabled = true ;
	
	enablePrintEntireHierarchyButton();
	
	if(getById("isPrintEntireHierarchy").value == "Y") {
		showEntireHierarchyReportPopup(context + "/HierarchyEntireReport.jsf", "PPLUS");
		getById("isPrintEntireHierarchy").value = "N";
	}
	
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
    
}

function enableButton()
{	if(getById("massTerminationRecordTerminationAction").value=="5"){
		if(getById("terminateDownlineSw")!=null && getById("terminateDownlineSw").checked==true)
			disableField("massTerminationRecordRevertToInd", false);
		if(getById("terminateDownlineSw")!=null && getById("terminateDownlineSw").checked==false){
			getById("massTerminationRecordRevertToAgentId").value="";
			getById("massTerminationRecordRevertToAgentProfile").value="";
			getById("massTerminationRecordRevertToInd").value="";
			disableField("massTerminationRecordRevertToInd", true);
			disableField("massTerminationRecordRevertToAgentId", true);
			disableField("massTerminationRecordRevertToAgentProfile", true);
		}
	}
	enablePrintEntireHierarchyButton();
}

function searchType_changed()
{
	if(getCheckedRadioByName("searchType")==null)
		return;
	var nameType = getCheckedRadioByName("searchType").value;
	
	if (nameType == "Tax ID")
	{
		disableField("masterAgentId", false);
		
		getById("agentId").value="";
		
		disableField("agentId", true);
	}	
	if (nameType == "Producer ID")
	{
		getById("mainform:masterAgentId").value="";
		disableField("masterAgentId", true);
		disableField("agentId", false);
	}
		
}
function termAction_Changed()
{
	disableField("massTerminationRecordRevertToAgentId", true);
	disableField("massTerminationRecordRevertToAgentProfile", true);
	
	if(getById("massTerminationRecordTerminationAction").value=="1" ||getById("massTerminationRecordTerminationAction").value=="3"||getById("massTerminationRecordTerminationAction").value=="5"){
		
		getById("massTerminationRecordRevertToInd").value="";
	}
	if(getById("massTerminationRecordTerminationAction").value=="4" ||getById("massTerminationRecordTerminationAction").value=="5"||getById("massTerminationRecordTerminationAction").value=="6"||getById("massTerminationRecordTerminationAction").value=="7")
	{
		if(getById("massTerminationRecordTerminationAction").value=="5"||getById("massTerminationRecordTerminationAction").value=="6"||getById("massTerminationRecordTerminationAction").value=="7")
			disableField("recoupSw", false);
		else 
			disableField("recoupSw", true);
		
		disableField("terminateDownlineSw", false);
		disableField("reversionOverrideSw", false);
		if(getById("massTerminationRecordTerminationAction").value=="5"){
			disableField("massTerminationRecordRevertToInd", true);
			disableField("massTerminationRecordRevertToAgentId", true);
			disableField("massTerminationRecordRevertToAgentProfile", true);
			disableField("reversionOverrideSw", true);
		}
		else 
			disableField("massTerminationRecordRevertToInd", false);
	}
	else
	{
		getById("recoupSw").checked=false;
		
		getById("terminateDownlineSw").checked=false;
		getById("reversionOverrideSw").checked=false;
		
		disableField("recoupSw", true);
		disableField("massTerminationRecordRevertToInd", true);
		getById("massTerminationRecordRevertToInd").value="";
		
		disableField("terminateDownlineSw", true);
		
		disableField("reversionOverrideSw", true);
		getById("massTerminationRecordRevertToAgentId").value="";
		getById("massTerminationRecordRevertToAgentProfile").value="";
		disableField("massTerminationRecordRevertToAgentId", true);
		disableField("massTerminationRecordRevertToAgentProfile", true);
		getById("recoupSw").value=false;
		getById("terminateDownlineSw").value=false;
		getById("reversionOverrideSw").value=false;
		
	}
	if(getById("massTerminationRecordTerminationAction").value=="2"){
		getById("massTerminationRecordRevertToInd").value="S";
		disableField("massTerminationRecordRevertToInd", true);
		disableField("reversionOverrideSw", true);
		disableField("terminateDownlineSw", true);
		disableField("recoupSw", true);
	}
	enablePrintEntireHierarchyButton();
}

function compensationRevertsTo_Changed()
{
	if(getById("massTerminationRecordRevertToInd").value=="O" ){
		disableField("massTerminationRecordRevertToAgentId", false);
		disableField("massTerminationRecordRevertToAgentProfile", false);
	}
	else{
		disableField("massTerminationRecordRevertToAgentId", true);
		disableField("massTerminationRecordRevertToAgentProfile", true);
		getById("massTerminationRecordRevertToAgentId").value="";
		getById("massTerminationRecordRevertToAgentProfile").value="";
	}
}

function selectAllAgreements(checkbox){
	if(checkbox.id==null)
		return;

	if(AgreementCustom_RowCount>0){
		if(checkbox.checked){
			for(var i = 0;i<AgreementCustom_RowCount;i++){
				alert(getById("agreementCustomIsSelected[0]"));
				if(!getById("agreementCustomIsSelected["+i+"]").checked)
					selectAgreement(getById("agreementCustomIsSelected["+i+"]"))
			}
		}else{
			for(var i = 0;i<AgreementCustom_RowCount;i++){
				alert(getById("agreementCustomIsSelected[0]"));
				if(getById("agreementCustomIsSelected["+i+"]").checked)
					selectAgreement(getById("agreementCustomIsSelected["+i+"]"))
			}
		}
	}else
		disableField(checkbox.id, true);
}

function enablePrintEntireHierarchyButton() {
	
	var isChecked = false;

	if(MassTermIndex_RowCount > 0 ) {
		if(getById("selectAll").checked == true) {
			isChecked = true;
		} else {
			for(var i = 0;i < MassTermIndex_RowCount;i++) {
				if(getById("mainform:MassTermIndex:"+i+":massTermIndexLastChangeOperator").checked) {
					isChecked = true;
					break;
				}
			}
		}
	}
	
	if(isChecked && trim(getById("massTerminationRecordTerminationDate").value) != "") {
		getById("printEntireHierarchyBtn").disabled = false ;
	} else {
		getById("printEntireHierarchyBtn").disabled = true ;
	}
}

function submitCheck()
{
	if(getById("selectAll").checked == true && getById("massTerminationRecordTerminationAction").value=="3" ){
		var ans=confirm("You are about to terminate All Authorization records for the taxId. Are you sure?");
		if(!ans) {
			return false;
		}
	}
	if (getById("apptInd").value == "A" && (getById("massTerminationRecordTerminationAction").value == "1"
					|| getById("massTerminationRecordTerminationAction").value == "3" || getById("massTerminationRecordTerminationAction").value == "7")) {
		var msg = confirm("This action impacts companies where the State and County appointments are kept across all operating companies – Do you want to terminate these appointments?");
		if (msg) {
			getById("massTerminationRecordMassTermInd").value = "Y";
		} else {
			getById("massTerminationRecordMassTermInd").value = "N";
		}
	} else if (getById("apptInd").value != "A" && (getById("massTerminationRecordTerminationAction").value == "1"
					|| getById("massTerminationRecordTerminationAction").value == "3" || getById("massTerminationRecordTerminationAction").value == "7")) {
			getById("massTerminationRecordMassTermInd").value = "N";
	}
	
	if(getById("terminateDownlineSw").checked==true)
		getById("downlineStatus").value="Y";
	else if(getById("terminateDownlineSw").checked==false)
		getById("downlineStatus").value="N";
	
	if(getById("recoupSw").checked==true)
		getById("recoupStatus").value="Y";
	else if(getById("recoupSw").checked==false)
		getById("recoupStatus").value="N";
	
	if(getById("reversionOverrideSw").checked==true)
		getById("reversionStatus").value="Y";
	else if(getById("reversionOverrideSw").checked==false)
		getById("reversionStatus").value="N";
	
	return true;
}

