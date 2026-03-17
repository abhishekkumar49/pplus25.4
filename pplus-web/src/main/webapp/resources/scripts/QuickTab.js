/* Modifications: PPLUSDEV-2615 */

function initCustom()
{
	if(getById("hierarchyManagement")!=null)
		getById("hierarchyManagement").className="buttonBig";	
}

function initPolicyProdCustom() { 
	if (getById("PolicyProducerDetails_SelectedRows")!= null && getById("PolicyProducerDetails_SelectedRows").value == "") {
		getById("navigateTo").disabled = true;
		getById("viewProd").disabled = true;
	} else {
		getById("navigateTo").disabled = false;
		getById("viewProd").disabled = false;
	}		
}

function AccountListBtnOnClick()
{
	document.mainform.target = "_top";
	return true;
}

function LicenseListBtnOnClick()
{

	wait();
	document.mainform.target = "_top";
	return true;
	
}

function ViewAccountBtnOnClick()
{
	document.mainform.target = "_top";
	return true;
}
function AgreementListBtnOnClick()
{
	document.mainform.target = "_top";
}

function onDisplayHierarchyClick()
{
	document.mainform.target = "_top";
	return true;
}

function OnNotesClick()
{
	document.mainform.target = "_top";
	return true;
}

function OnPolicyNotesClick()
{
	document.mainform.target = "_top";
	return true;
}


function onPolicyHistoryShowReversalsChange(showReversalsObj)
{
	if (showReversalsObj != undefined) {
		var policyEventSelection = getById("PolHistPremiumModel_SelectedRows");
		policyEventSelection.value = "";
	}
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

function disableNotepadData()
{
	getById("notepadData").disabled = true;
}

function onPolicyProducerDetailsRowSelection(tableRow, isSelected) {		
	if (isSelected) {
		getById("navigateTo").disabled = false;
		getById("viewProd").disabled = false;
	} else {
		getById("navigateTo").disabled = true;
		getById("viewProd").disabled = true;
		
	}
}
function onAprModelRowSelection(tableRow, isSelected) {	
	if (isSelected) {
		getById("navigateTo").disabled = false;
		getById("viewProd").disabled = false;
	} else {
		getById("navigateTo").disabled = true;
		getById("viewProd").disabled = true;
		
	}
}