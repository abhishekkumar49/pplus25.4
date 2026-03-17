/**
* Modification PPLUS-1781
*/

function nameTypeChange()
{
	// Label HTML Obj.
	var labelObj = getById("searchRequestNameLabel");
	
	// Radio value
	var nameType = getCheckedRadioByName("searchRequestNameType").value;
	if (nameType == "A" || nameType == "X")
	{
		labelObj.innerHTML = "Name:";
	}
	else if (nameType == "C")
	{
		labelObj.innerHTML = "Corporation:";
	}
	else if (nameType == "I")
	{
		labelObj.innerHTML = "Last Name:";
	}
}
