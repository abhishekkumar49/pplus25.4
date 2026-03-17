 /* Modifications: PPLUS-627, PPLUSDEV-5091 */

function initCustom()
{
	getById("search").disabled = true;
	if (getById("allSelected").value == "Y") {
		getById("selectAll").checked = true;
		getById("allSelected").value = "N";
	}
	disableSelectAll(true);
	
	if(PhysicalHierarchyOfficeSearchResult_RowCount > 0){
		disableSelectAll(false);
		}
}

function disableSelectAll(value){
	getById("selectAll").disabled = value;
}

function changeSelectAll(checkboxItem) {
	if (checkboxItem != undefined) {
		if (checkboxItem.checked == false) {
			//getById("selectAll").value = "off";
		}
	}
}
	
function enableSelectAll(){
	//if (getById("fieldChangeInd").value == "false")
	getById("selectAll").disabled = false;
	
}
function activateSearchButton(){
	var agentID = getById("agentID");
	if (getById("fieldChangeInd").value == "true"	&& agentID.value != "" ) {
		getById("search").disabled = false ;
	} else {
		getById("search").disabled = true;
		getById("fieldChangeInd").value = false;
	}
}

function enableSearchButton(){
	var agentID = getById("physicalHierarchySourceInfoSourceInfoOfficeID");
	var zip = getById("physicalHierarchySourceInfoSourceInfoZip").value ;
	var zip1 = getById("physicalHierarchySourceInfoSourceInfoZipPlusFour").value;
	var state = getById("physicalHierarchySourceInfoSourceInfoState");
	
	if (getById("fieldChangeInd").value == "true"	&& (agentID.value != "" || state.value!= "" || zip!="" || zip1!="") ) {
		getById("search").disabled = false ;
	} else {
		getById("search").disabled = true;
		getById("fieldChangeInd").value = false;
	}
	
}