function AccountListBtnOnClick()
{
	document.mainform.target = "_top";
}

function LicenseListBtnOnClick()
{
	if(getById("LicenseModel_SelectedRows").value == "" || getById("LicenseModel_SelectedRows").value == null)
	{
		return false;
	}
	document.mainform.target = "_top";
	
}

function AppointmentListBtnOnClick()
{
	if(getById("ApptModel_SelectedRows").value == "" || getById("ApptModel_SelectedRows").value == null)
	{
		return false;
	}
	document.mainform.target = "_top";
}

function LOBListBtnOnClick()
{
	if(getById("ApptsModel_SelectedRows").value == "" || getById("ApptsModel_SelectedRows").value == null)
	{
		return false;
	}
	document.mainform.target = "_top";
}

function ViewAccountBtnOnClick()
{
	document.mainform.target = "_top";
}
function AgreementListBtnOnClick()
{
	document.mainform.target = "_top";
}

function onDisplayHierarchyClick()
{
	document.mainform.target = "_top";
}

function onApptsModelRowSelection(tableRow, isSelected)
{
	if(isSelected){
		getById("lobBtn").disabled=false;
	}	
	else{
		getById("lobBtn").disabled=true;
	}
} 

function onPolicyHistoryShowReversalsChange()
{
	// Ignore calls from onLoadMain()
	if (!event.srcElement)
		return;
	
	var policyEventSelection = getById("HistoryIndex_SelectedRows");
	policyEventSelection.value = "";
}

function onPcrxrefModelRowSelection(tableRow, isSelected)
{	
	if(isSelected){
		getById("viewAccountB").disabled = false;
	}
	else {
		getById("viewAccountB").disabled = true;
	}
}