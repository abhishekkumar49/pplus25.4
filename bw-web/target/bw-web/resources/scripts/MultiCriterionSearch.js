function initCustom() {
	enableCancelButton();
	getById("submitbutton").disabled = true ;
	getById("deletebutton").disabled = true ;
	
}

function enableCancelButton()
{
		if(getById("fieldChangeInd").value == "true"){
			getById("cancelbutton").disabled = false ;
		} else {
			getById("cancelbutton").disabled = true ;
		}
}
