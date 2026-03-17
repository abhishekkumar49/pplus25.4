/* Modifications: PP1402-52, PPLUS-2151,  PPLUS-3806, PPLUSDEV-6960, PPLUSDEV-10758 */

function initCustom() {
	getById("showProducers").className = "buttonBig";
	disableField("policyHierarchyRecordHierarchyEffectiveDate_input", true);
	disableStandardButtons(true, true, true);

	if (!isRowSelected("ProducerGroupRecordsProducerGroupsProducerRecord")) {
		getById("modifyProducer").disabled = true;
		getById("modifyHierarchy").disabled = true;
	} else {
		getById("modifyProducer").disabled = false;
		getById("modifyHierarchy").disabled = false;
	}

	if (!isRowSelected("PolicyHierarchyRecordsPolicyHierarchy")) {
		getById("replaceProducer").disabled = true;
		getById("viewAdvanceInfo").disabled = true;
		disableField("policyHierarchyRecordOverrideIndicator", true);
		disableField("policyHierarchyRecordtableEntryOverride", true);
		disableField("policyHierarchyRecordcommissionRateOverride", true);
		disableField("policyHierarchyRecordHierarchyEffectiveDate_input", true);

	} else {
		getById("replaceProducer").disabled = false;
		getById("viewAdvanceInfo").disabled = false;
		disableField("policyHierarchyRecordOverrideIndicator", false);
		disableField("policyHierarchyRecordHierarchyEffectiveDate_input", false);
	}
	if (getById("validationInfoModalDialogCancelButton") != null)
		getById("validationInfoModalDialogCancelButton").style.display = "none";

	overrrideIndChanged();
}

function disableStandardButtons(sub, del, cancl) {
	getById("submitbutton").disabled = sub;
	getById("deletebutton").disabled = del;
	getById("cancelbutton").disabled = cancl;
}

function overrideSectionChanged() {
	if (getById("fieldChangeInd").value == "true") {
		disableStandardButtons(false, true, false);
	}
}

function onCancel() {
	disableField("policyHierarchyRecordCommissionRateOverride", true);
	disableField("policyHierarchyRecordTableEntryOverride", true);
	disableField("policyHierarchyRecordHierarchyEffectiveDate_input", true);
}

function prepareValidationInfoModalDialogControls() {
}

function isValidationInfoModalDialogRendered() {
	if (getById("modalOperation").value == "RENDERED"){
		return true;
	}
	else{
		return false;
	}
}

function displayValidationInfoModalDialog() {
}

function onValidationInfoModalDialogSubmit() {
	//hideValidationInfoModalDialog();
}

function onValidationInfoModalDialogClose() {
	//hideValidationInfoModalDialog();
}

function overrrideIndChanged() {
	overrideSectionChanged();
	if (getById("mainform:policyHierarchyRecordOverrideIndicator").value == "R") {
		disableField("policyHierarchyRecordCommissionRateOverride", false);
		disableField("policyHierarchyRecordTableEntryOverride", true);
		getById("mainform:policyHierarchyRecordTableEntryOverride").value = "";
	} else if (getById("mainform:policyHierarchyRecordOverrideIndicator").value == "T") {
		disableField("policyHierarchyRecordCommissionRateOverride", true);
		disableField("policyHierarchyRecordTableEntryOverride", false);
		getById("mainform:policyHierarchyRecordCommissionRateOverride").value = "";
	} else {
		disableField("policyHierarchyRecordCommissionRateOverride", true);
		disableField("policyHierarchyRecordTableEntryOverride", true);
		getById("mainform:policyHierarchyRecordCommissionRateOverride").value = "";
		getById("mainform:policyHierarchyRecordTableEntryOverride").value = "";
	}

}