function AccountListBtnOnClick()
{
	document.mainform.target = "_top";
}

function LicenseListBtnOnClick()
{

	wait();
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

function OnNotesClick()
{
	document.mainform.target = "_top";
}

function OnPolicyNotesClick()
{
	document.mainform.target = "_top";
}


function onPolicyHistoryShowReversalsChange()
{
	//Ignore calls from onLoadMain()
	if (!event.srcElement)
		return;
	
	var policyEventSelection = getById("PolHistPremiumModel_SelectedRows");
	policyEventSelection.value = "";
}

function onPcrxrefModelRowSelection(tableRow, isSelected)
{	
	if(isSelected){
		getById("viewAccountB").disabled = false;
		getById("accountListB").disabled = false;
		
	}
	else {
		getById("viewAccountB").disabled = true;
		getById("accountListB").disabled = true;
	}
}

function onNotepadMainNotepadAreaRowSelection(tableRow, isSelected)
{	
	if(isSelected){
		getById("editNote").disabled = false;
	}
	else {
		getById("editNote").disabled = true;
	}
}