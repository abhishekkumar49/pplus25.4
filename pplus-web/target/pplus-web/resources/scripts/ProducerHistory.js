/* Modifications: ENH1291, PPLUSDEV-8574, PPLUSDEV-8587 */

function initCustom()
{
	if(getById("AgthistAhfs1Model_SelectedRows") == null || getById("AgthistAhfs1Model_SelectedRows").value == "")
	{
	//  alert("nothing");
	} else
	{
	  //  alert(getById("AgthistAhfs1Model_SelectedRows").value);
	    //onLoadSelect("AgthistAhfs1Model");
	}
	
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

function enableDisabledDateFields() {
	if (getById("dateType").value == "ND") {
		clearDate("startDate");
		clearDate("endDate");
		disableDate("startDate");
		disableDate("endDate");
	} else if ((getById("dateType").value == "PD")
			|| (getById("dateType").value == "ED")
			||(getById("dateType").value == "SD")) {
		enableDate("startDate");
		enableDate("endDate");
	}
}