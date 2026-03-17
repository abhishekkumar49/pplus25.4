/**
 *  Modification PPLUSDEV - 3868,PPLUSDEV - 4043*/ 
function initCustom() {
	if (getById("page").value == "CompanyFinancialAccountIndex") {
		disableButtons(true, true, true);
		if (isRowSelected('CompfaModel')) {
			getById("maintain").disabled = false;

		} else {
			getById("maintain").disabled = true;
		}
	} else if (getById("page").value == "CompanyFinancialAccountMaintenance") {

		getById("backToIndex").value = "Back To Index";
		if (getById("detailMode").value == "UPDATE") {

			disableField("agtAcctId", true);
			disableButtons(true, false, true);
		} else {
			disableButtons(true, true, true);
			disableField("agtAcctId", false);
		}

		if (getById("detailMode").value == "UPDATE") {
			disableField("minAcctBal", true);

			if (getById("accountType").value == "P"
					|| getById("accountType").value == "D")
				disableField("maxAcctBal", true);
		}

		if (getById("detailMode").value == "ADD") {
			disableField("minAcctBal", true);

			if (getById("accountType").value == "P"
					|| getById("accountType").value == "D")
				disableField("maxAcctBal", true);
		}
	}
	/*
	 * if (isRowSelected('CompfaModel')&&
	 * getById("detailMode").value!=null&&getById("detailMode").value=="UPDATE") {
	 * if(getById("compfaModelAcctTypeCode["+index+"]").innerHTML=="A"||getById("compfaModelAcctTypeCode["+index+"]").innerHTML=="N")
	 * getById("maxAcctBal").disabled=false ; else
	 * getById("maxAcctBal").disabled=true; }
	 */
	/*
	 * if(getById("detailMode")=="UPDATE") {
	 * getById("minAcctBal").disabled=true;
	 * 
	 * if(getById("accountType").value=="P" ||getById("accountType").value=="D" )
	 * getById("maxAcctBal").disabled=true; }
	 */

}

function onCompfaModelRowSelection(tableRow, isSelected) {
	if (isSelected) {
		getById("maintain").disabled = false;
		getById("deletebutton").disabled = true;
	} else
		getById("maintain").disabled = true;
}

function addOnClick() {
	return true;
}

function maintainOnClick() {
	/*
	 * var index=getSelectedRowIndex("CompfaModel"); if
	 * (isRowSelected('CompfaModel')&&
	 * getById("detailMode").value!=null&&getById("detailMode").value=="UPDATE") {
	 * if(getById("compfaModelAcctTypeCode["+index+"]").innerHTML=="A"||getById("compfaModelAcctTypeCode["+index+"]").innerHTML=="N")
	 * getById("minAcctBal").disabled=false ; else
	 * getById("minAcctBal").disabled=true; }
	 */
	return true;
}

function onSubmit() {
	getById("agtAcctId").disabled = false;
	return true;
}

function onDelete() {
	return true;
}

function disableButtons(cancel, del, sub) {
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function enableButton() {
	if (getById("fieldChangeInd").value == "true") {
		disableButtons(false, true, false);
	}
}

function onCancel() {
	disableAllFieldsOnClick();
}

function disableAllFieldsOnClick() {
	getById("agtAcctId").disabled = true;
	getById("acctDescrip").disabled = true;
	getById("acctAbrevDescrip").disabled = true;
	getById("statusCd").disabled = true;
	getById("acctTypeCode").disabled = true;
	getById("processFreqCode").disabled = true;
}

function onBackBtnClick() {
	disableAllFieldsOnClick();
}

function accountTypeChanged() {

	if (getById("acctTypeCode").value == "P"
			|| getById("acctTypeCode").value == "D") {

		disableField("maxAcctBal", true);

	}
	if (getById("acctTypeCode").value == "A"
			|| getById("acctTypeCode").value == "N") {

		disableField("maxAcctBal", false);

	}
	if (getById("fieldChangeInd").value == "true") {
		disableButtons(false, true, false);
	}
}