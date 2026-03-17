function initCustom() {
	disableButtons(true, true, true,true);
}


function enableButtons() {
	if(getById("fieldChangeInd").value == "true"){
		disableButtons(false, true, false, false);
	} else {
		disableButtons(true, true, true,true);
	}
}
function disableButtons(sub , del, cancl,calcNextDate) {
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
	getById("calcNextDate").disabled = calcNextDate
}