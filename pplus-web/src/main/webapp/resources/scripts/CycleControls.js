/* Modifications: ENH1301,	PPLUSDEV-11586 */

function initCustom() {
	getById("taxReportParameterBtn").className = "buttonBig";
	getById("pendPayPurgeParameterBtn").className = "buttonBig";
	getById("rolloverParameterBtn").className = "buttonBig";
	getById("abcParameterBtn").className = "buttonBig";
	getById("accuredLiabilityParameterBtn").className = "buttonBig";
	getById("zeroCommDeleteParameterBtn").className = "buttonBig";
	getById("rolloverParameterBtn").disabled = true;
	getById("cloneBtn").disabled = true;
	getById("taxReportParameterBtn").disabled = true;
	getById("abcParameterBtn").disabled = true;
	getById("pendPayPurgeParameterBtn").disabled = true;
	getById("accuredLiabilityParameterBtn").disabled = true;
	getById("zeroCommDeleteParameterBtn").disabled = true;
	if (getById("operation") == null || getById("operation").value == "") {
		// getById("cycleQualifier").disabled = true;
		disableFields();
		disableStandardButtons(true, true, true);
	} else if (getById("operation") != null
			&& getById("operation").value == "ADD") {
		disableStandardButtons(false, true, true);
	} else if (getById("operation") != null
			&& getById("operation").value == "UPDATE") {
		getById("cycleQualifier").disabled = true;
		getById("cloneBtn").disabled = false;
		disableStandardButtons(false, false, false);
	}
}

function enableButton() {
	if (getById("runRollOverProcess").checked == true)
		getById("rolloverParameterBtn").disabled = false;
	else
		getById("rolloverParameterBtn").disabled = true;

	if (getById("runTaxReportingProcess").checked == true)
		getById("taxReportParameterBtn").disabled = false;
	else
		getById("taxReportParameterBtn").disabled = true;

	if (getById("runPendingPayProcess").checked == true)
		getById("pendPayPurgeParameterBtn").disabled = false;
	else
		getById("pendPayPurgeParameterBtn").disabled = true;

	if (getById("runRollOverProcess").checked == true)
		getById("rolloverParameterBtn").disabled = false;
	else
		getById("rolloverParameterBtn").disabled = true;

	if (getById("runAbcProcess").checked == true)
		getById("abcParameterBtn").disabled = false;
	else
		getById("abcParameterBtn").disabled = true;

	if (getById("runAccurredLiabilityExpense").checked == true)
		getById("accuredLiabilityParameterBtn").disabled = false;
	else
		getById("accuredLiabilityParameterBtn").disabled = true;

	if (getById("runZeroCommDelete").checked == true)
		getById("zeroCommDeleteParameterBtn").disabled = false;
	else
		getById("zeroCommDeleteParameterBtn").disabled = true;

	if (getById("fieldChangeInd").value == "true") {
		if (getById("operation").value == "UPDATE") {
			disableStandardButtons(false, false, false);
		} else if (getById("operation").value == "ADD") {
			disableStandardButtons(false, true, false);
		}
	}
	
}

function disableStandardButtons(sub, del, cancl) {
	getById("submitbutton").disabled = sub;
	getById("deletebutton").disabled = del;
	getById("cancelbutton").disabled = cancl;
}

function disableFields() {
	disableField("activeInd", true);
	disableField("cycleQualifier", true);
	disableField("cycleDate", true);
	disableField("sourceDB", true);
	disableField("targetDB", true);
	disableField("compRuleSource", true);
	disableField("almostAdminFile", true);
	disableField("runPayProcess", true);
	disableField("runRollOverProcess", true);
	disableField("runTaxReportingProcess", true);
	disableField("runAbcProcess", true);
	disableField("runPendingPayProcess", true);
	disableField("runAccurredLiabilityExpense", true);
	disableField("runZeroCommDelete", true);
	disableField("runEducationCourse", true);
	disableField("runEducationExtract", true);
	disableField("runAppointmentExtract", true);
	disableField("runBackgroundExtract", true);
	disableField("originatorCode", true);
	disableField("lastChangeDte", true);
}

function blurParentWindow(){
	 var div = document.createElement('div');
    div.style.backgroundColor = "rgb(238, 238, 238)";
    div.style.height = "100%";
    div.style.width = "100%";
    div.style.zIndex = "9";
    div.style.position = "fixed";
    div.style.top = "0px";
    div.style.opacity = "0.55";
    
    div.setAttribute("id", "customBlur");
    document.body.appendChild(div);
}

function unBlurParentWindow(){
	var div = document.getElementById('customBlur');
	if(div){
		div.remove();
	}
}

function isRollOverModalDialogRendered() {
	if (getById("isRollOverParametersDialogVisible").value == "true") {
		blurParentWindow()
		return true;
	} else {
		return false;
	}
}

function prepareRollOverModalDialogControls() {
	if (getById("rolloverOperation").value == "ADD") {
		getById("companyCode").disabled = false;
		disableField("runDate", false);
		getById("updateRollOverBtn").disabled = false;
		getById("deleteRollOverBtn").disabled = true;
	} else if (getById("rolloverOperation").value == ""
			|| getById("rolloverOperation").value == "UPDATE"
			|| getById("rolloverOperation").value == "DELETE") {
		getById("companyCode").disabled = true;
		disableField("runDate", true);
		getById("updateRollOverBtn").disabled = true;
		getById("deleteRollOverBtn").disabled = true;
	}

	if (getById("deleteOperation").value == "Y") {
		getById("deleteRollOverBtn").disabled = false;
		disableField("runDate", false);
		getById("updateRollOverBtn").disabled = false;
		getById("deleteOperation").value = "N";
	}

}


function onRollOverModalDialogClose() {
	if (getById("isRollOverParametersDialogVisible").value == "true"){
		unBlurParentWindow();	
	}
}

function onRollOverModalDialogSubmit() {
	hideRollOverModalDialog();
	if (getById("isRollOverParametersDialogVisible").value == "true"){
		unBlurParentWindow();
	}
}

function isTaxReportModalDialogRendered() {
	if (getById("isTaxReportParametersDialogVisible").value == "true") {
		blurParentWindow();
		return true;
	} else {
		return false;
	}
}

function prepareTaxReportModalDialogControls() {

	if (getById("tax1099Operation").value == "ADD") {
		enableCycle1099Fields();
		getById("updateTaxBtn").disabled = false;
		getById("deleteTaxBtn").disabled = true;
	} else if (getById("tax1099Operation").value == "") {
		getById("updateTaxBtn").disabled = true;
		getById("deleteTaxBtn").disabled = true;
		disableCycle1099Fields();
	} else if (getById("tax1099Operation").value == "UPDATE"
			|| getById("tax1099Operation").value == "DELETE") {
		getById("updateTaxBtn").disabled = false;
		getById("deleteTaxBtn").disabled = false;
		enableCycle1099Fields();
		disableField("companyCd", true);
	}

	if (getById("deleteOperation").value == "Y") {
		getById("deleteTaxBtn").disabled = false;
		enableCycle1099Fields();
		disableField("companyCd", true);
		getById("updateTaxBtn").disabled = false;
		getById("deleteOperation").value = "N";
	}

}

function enableCycle1099Fields(){

	disableField("companyCd", false);
	disableField("taxReportEndDate", false);
	disableField("productCodes", false);
	disableField("extractReportInd", false);
	disableField("transactionCode", false);
	disableField("controlDate", false);
	disableField("sycFileCode", false);
	disableField("extractW2", false);
	disableField("extractW2G", false);
	disableField("extract1024S", false);
	disableField("print1099IForm", false);
	disableField("print1099ITape", false);
	disableField("print1099MForm", false);
	disableField("print1099MTape", false);
	disableField("print1099RForm", false);
	disableField("print1099RTape", false);
	disableField("print5498Form", false);
	disableField("print5498Tape", false);
	disableField("processFromDate", false);
	disableField("processToDate", false);
	disableField("taxYear", false);
	disableField("combineInd", false);
	disableField("payerCntrlNum", false);
	disableField("servBureauInd", false);
	disableField("testCorrectInd", false);
	disableField("transactionInd", false);
	disableField("withHoldDateInd", false);
	disableField("transmitterName", false);
	disableField("transmitterId", false);
	disableField("transmitterCode", false);
	disableField("transmitterAddr", false);
	disableField("transmitterCity", false);
	disableField("transmitterState", false);
	disableField("transmitterZip", false);
	disableField("filerReturnName", false);
	disableField("filerReturnAddr", false);
	disableField("filerReturnCity", false);
	disableField("filerReturnState", false);
	disableField("filerReturnZip", false);
}

function disableCycle1099Fields() {
	disableField("companyCd", true);
	disableField("taxReportEndDate", true);
	disableField("productCodes", true);
	disableField("extractReportInd", true);
	disableField("transactionCode", true);
	disableField("controlDate", true);
	disableField("sycFileCode", true);
	disableField("extractW2", true);
	disableField("extractW2G", true);
	disableField("extract1024S", true);
	disableField("print1099IForm", true);
	disableField("print1099ITape", true);
	disableField("print1099MForm", true);
	disableField("print1099MTape", true);
	disableField("print1099RForm", true);
	disableField("print1099RTape", true);
	disableField("print5498Form", true);
	disableField("print5498Tape", true);
	disableField("processFromDate", true);
	disableField("processToDate", true);
	disableField("taxYear", true);
	disableField("combineInd", true);
	disableField("payerCntrlNum", true);
	disableField("servBureauInd", true);
	disableField("testCorrectInd", true);
	disableField("transactionInd", true);
	disableField("withHoldDateInd", true);
	disableField("transmitterName", true);
	disableField("transmitterId", true);
	disableField("transmitterCode", true);
	disableField("transmitterAddr", true);
	disableField("transmitterCity", true);
	disableField("transmitterState", true);
	disableField("transmitterZip", true);
	disableField("filerReturnName", true);
	disableField("filerReturnAddr", true);
	disableField("filerReturnCity", true);
	disableField("filerReturnState", true);
	disableField("filerReturnZip", true);
}

function onTaxReportModalDialogClose() {
	if (getById("isTaxReportParametersDialogVisible").value == "true")
		unBlurParentWindow();
}

function onTaxReportModalDialogSubmit() {
	hideTaxReportModalDialog();
	if (getById("isTaxReportParametersDialogVisible").value == "true")
		unBlurParentWindow();
}

function onSubmit(){}

function onCancel(){}

function onDeleteRollOver() {
	var termAnswer;
	termAnswer = confirm("Are you sure you want to delete this record?");
	if (termAnswer)
		return true;
	else
		return false;
}

function onDeleteTaxRecord() {
	var termAnswer;
	termAnswer = confirm("Are you sure you want to delete this record?");
	if (termAnswer)
		return true;
	else
		return false;
}

function onUpdateRollOverRecord() {
	disableField("companyCode", false);
}

function onUpdateTaxRecord() {
	disableField("companyCd", false);
}
function isAbcExtractModalDialogRendered() {
	if (getById("isAbcParametersDialogVisible").value == "true") {
		blurParentWindow();
		return true;
	} else {
		return false;
	}
}

function prepareAbcExtractModalDialogControls() {
	if (getById("abcExtractOperation").value == "ADD") {
		getById("abcCompanyCode").disabled = false;
		getById("limitFileDateInd").disabled = false;
		if (getById("limitFileDateInd").checked == true)
			disableField("fileDate", false);
		else
			disableField("fileDate", true);
		disableField("valuationBeginDate", false);
		disableField("valuationEndDate", false);
		getById("limitFileDateInd").disabled = false;
		getById("updateAbcExtractBtn").disabled = false;
		getById("deleteAbcExtractBtn").disabled = true;
	} else if (getById("abcExtractOperation").value == ""
		|| getById("abcExtractOperation").value == "UPDATE"
			|| getById("abcExtractOperation").value == "DELETE") {
		getById("abcCompanyCode").disabled = true;
		getById("limitFileDateInd").disabled = true;
		
		if (getById("limitFileDateInd").checked == true)
			disableField("fileDate", false);
		else
			disableField("fileDate", true);
		disableField("valuationBeginDate", true);
		disableField("valuationEndDate", true);
		getById("updateAbcExtractBtn").disabled = true;
		getById("deleteAbcExtractBtn").disabled = true;
	}

	if(getById("abcUpdate").value == "true"){
		getById("deleteAbcExtractBtn").disabled = false;
		//disableField("fileDate", false);
		disableField("valuationBeginDate", false);
		disableField("valuationEndDate", false);
		getById("limitFileDateInd").disabled = false;
		getById("updateAbcExtractBtn").disabled = false;
	}
	if (getById("deleteOperation").value == "Y") {
		getById("deleteAbcExtractBtn").disabled = false;
		//disableField("fileDate", false);
		disableField("valuationBeginDate", false);
		disableField("valuationEndDate", false);
		getById("updateAbcExtractBtn").disabled = false;
		getById("deleteOperation").value = "N";
	}
}

function onAbcExtractModalDialogClose() {
	if (getById("isAbcParametersDialogVisible").value == "true") 
		unBlurParentWindow();
}

function onAbcExtractModalDialogSubmit() {
	if (getById("isAbcParametersDialogVisible").value == "true") 
		unBlurParentWindow();
}

function onLimitFileChange() {
	if (getById("limitFileDateInd").checked == true)
		disableField("fileDate", false);
	else
		disableField("fileDate", true);
}

function onDeleteABC() {
	var termAnswer;
	termAnswer = confirm("Are you sure you want to delete this record?");
	if (termAnswer)
		return true;
	else
		return false;
}

function onUpdateABCRecord() {
	disableField("abcCompanyCode", false);
}

function isLiabilityModalDialogRendered() {
	if (getById("isEcAcLiabilityParametersDialogVisible").value == "true") {
		blurParentWindow();
		return true;
	} else {
		return false;
	}
}

function prepareLiabilityModalDialogControls() {
	if (getById("liabilityOperation").value == "ADD") {
		enableCycleLiabilityFields();
		getById("updateLiabilityBtn").disabled = false;
		getById("deleteLiabilityBtn").disabled = true;
	} else if (getById("liabilityOperation").value == "") {
		getById("updateLiabilityBtn").disabled = true;
		getById("deleteLiabilityBtn").disabled = true;
		disableCycleLiabilityFields();
	} else if (getById("liabilityOperation").value == "UPDATE"
			|| getById("liabilityOperation").value == "DELETE") {
		getById("companyCD").disabled = true;
		getById("updateLiabilityBtn").disabled = false;
		getById("deleteLiabilityBtn").disabled = false;
	}

	if (getById("deleteOperation").value == "Y") {
		getById("deleteLiabilityBtn").disabled = false;
		disableField("processDate", false);
		disableField("processReqType", false);
		getById("updateLiabilityBtn").disabled = false;
		getById("deleteOperation").value = "N";
	}
}

function disableCycleLiabilityFields() {
	disableField("companyCD", true);
	disableField("processDate", true);
	disableField("processReqType", true);
}

function enableCycleLiabilityFields() {
	disableField("companyCD", false);
	disableField("processDate", false);
	disableField("processReqType", false);
}

function onDeleteLiabilityRecord() {
	var termAnswer;
	termAnswer = confirm("Are you sure you want to delete this record?");
	if (termAnswer)
		return true;
	else
		return false;
}

function onUpdateLiabilityRecord(){
	disableField("companyCD", false);
}

function onLiabilityModalDialogClose() {
	if (getById("isEcAcLiabilityParametersDialogVisible").value == "true")
		unBlurParentWindow();
}

function onLiabilityModalDialogSubmit() {
	hideLiabilityModalDialog();
	if (getById("isEcAcLiabilityParametersDialogVisible").value == "true")
		unBlurParentWindow();
}

function isPendingPayPurgeModalDialogRendered() {
	if (getById("isPendPayParametersDialogVisible").value == "true") {
		blurParentWindow();
		return true;
	} else {
		return false;
	}
}

function preparePendingPayPurgeModalDialogControls() {
	if (getById("pendingPayOperation").value == "ADD") {
		getById("pendPayCompanyCode").disabled = false;
		disableField("purgeDate", false);
		getById("updatePendingPayPurgeBtn").disabled = false;
		getById("deletePendingPayPurgeBtn").disabled = true;
	} else if (getById("pendingPayOperation").value == ""
			|| getById("pendingPayOperation").value == "UPDATE"
			|| getById("pendingPayOperation").value == "DELETE") {
		getById("pendPayCompanyCode").disabled = true;
		disableField("purgeDate", true);
		getById("updatePendingPayPurgeBtn").disabled = true;
		getById("deletePendingPayPurgeBtn").disabled = true;
	}

	if (getById("pendingPayUpdate").value == "true") {
		getById("deletePendingPayPurgeBtn").disabled = false;
		disableField("purgeDate", false);
		getById("updatePendingPayPurgeBtn").disabled = false;
	}
	if (getById("deleteOperation").value == "Y") {
		getById("deletePendingPayPurgeBtn").disabled = false;
		disableField("purgeDate", false);
		getById("updatePendingPayPurgeBtn").disabled = false;
		getById("deleteOperation").value = "N";
	}

}

function onPendingPayPurgeModalDialogClose() {
	if (getById("isPendPayParametersDialogVisible").value == "true") 
		unBlurParentWindow();
}

function onPendingPayPurgeModalDialogSubmit() {
	hideRollOverModalDialog();
	if (getById("isPendPayParametersDialogVisible").value == "true") 
		unBlurParentWindow();
}

function onDeletePendingPayPurgeRecord() {
	var termAnswer;
	termAnswer = confirm("Are you sure you want to delete this record?");
	if (termAnswer)
		return true;
	else
		return false;
}

function onUpdatePendingPayPurgeRecord() {
	disableField("pendPayCompanyCode", false);
}

function isZeroCommDeleteModalDialogRendered() {
	if (getById("isZeroCommDeleteParametersDialogVisible").value == "true") {
		return true;
	} else {
		return false;
	}
}

function prepareZeroCommDeleteModalDialogControls() {
	
}

function onZeroCommDeleteModalDialogClose() {

}

function onZeroCommDeleteModalDialogSubmit() {
	hideZeroCommDeleteModalDialog();
}