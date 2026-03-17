/* Modifications: ENH1220P */

function initCustom() {
	if (getById("saveNote") != null)
		getById("saveNote").disabled = true;
}

function enableButton() {
	var fieldChangeInd = getById("fieldChangeInd");

	if (fieldChangeInd.value == "true")
		if (getById("saveNote") != null)
			getById("saveNote").disabled = false;
}
