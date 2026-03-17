/* Modifications: ENH1267 */

function searchType_changed()
{
	setFieldChange(false);
	disableField("polAdvances",true);
	if (getById("searchType") == null)
		return;
	
	var fieldValue = getCheckedRadioByName("searchType").value;
	if (fieldValue == "A"){
		disableField("accountName",true);
		if (!isRowSelected("PolicyAdvancesInqAdvanceArea"))
			{	
			disableField("polAdvances",true);
			}
		else
			{
			disableField("polAdvances",false);
			}
		var obj1 = getCheckedRadioByName("dateSearchType");
		if(obj1!=null)
			obj1.checked=false;            	
		disableField("dateSearchType",true);
		disableField("startDate",true);
		disableField("endDate", true);

		if (getById("accountName") != null) {
			getById("accountName").value = '';
		}
		if (getById("startDate") != null) {
			getById("startDate").value = '';
		}
		if (getById("endDate") != null) {
			getById("endDate").value = '';
		}
	}
	else {	
		disableField("accountName",false);
		disableField("dateSearchType",false);
		date_Changed();
		if (!isRowSelected("PolicyAdvancesInqAdvanceArea"))
		{	
		disableField("polAdvances",true);
		}
		else
		{
		disableField("polAdvances",false);
		}
	}
}

function date_Changed(){
	setFieldChange(false);
    var fieldValue2 = getCheckedRadioByName("dateSearchType");
    if(fieldValue2!=null){
		disableField("startDate",false);
		disableField("endDate", false);
    }
    else{
		disableField("startDate",true);
		disableField("endDate", true);
    }
}    