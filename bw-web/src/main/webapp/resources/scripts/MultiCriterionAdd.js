function initCustom() {
	enableButtons();
}

function enableButtons()
{
	if(getById("fieldChangeInd").value == "true"){
		disableStandardButtons(false, true, false);
	} else {
		disableStandardButtons(true, true, true);
	}
}

function disableStandardButtons(sub , del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}
