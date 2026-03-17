/* Modifications: ENH1246, ENH1291 */

function initCustom() {
	getById("deletebutton").disabled = true;
	getById("submitbutton").disabled = true;
	getById("cancelbutton").disabled = true;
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

function idType_changed(idType) {
	if (idType != null) {
		var idTypeValue = idType.value;
		if (idTypeValue == "P" || idTypeValue == "T") {
			disableField("id", false);
			getById("id").value = "";
		} 
	}
}

function searchType_changed() {
	if (getById("searchType") == null)
		return;

	var searchTypeValue = getCheckedRadioByName("searchType").value;

	if (searchTypeValue == "A") {
		getById("cancelbutton").disabled = true;
		getById("searchBtn").disabled = true;
		resetValues();
		disableFields(true, true, true, true, true, true, true, true, true, true);
		disableField("idType", true);
		disableField("id", true);
		disableField("typeOfDate", true);
		disableField("fromDate", true);
		disableField("toDate", true);

		var obj1 = getCheckedRadioByName("typeOfDate");
		if (obj1 != null)
			obj1.checked = false;
	} else {
		getById("cancelbutton").disabled = false;
		disableFields(false, false, false, false, false, false, false, false, false, false);
		reportType_changed();
	}
}

function reportType_changed() {
	if (getById("reportType") == null)
		return;
	var reportTypeValue = getCheckedRadioByName("reportType").value;
	if (getCheckedRadioByName("searchType") != null && getCheckedRadioByName("searchType").value == "B") {
		if (reportTypeValue == "C") {
			disableFields(false, true, false, true, true, true, true, true, true, true);
		} else if (reportTypeValue == "L") {
			disableFields(false, false, true, true, false, false, false, false, true, true);
		} else if (reportTypeValue == "A") {
			disableFields(false, false, true, false, true, false, true, true, false, false);
		}
	}
}

function resetValues(){
    if (getById("state") != null) {
        getById("state").value = '';
    }
    if (getById("status") != null) {
        getById("status").value = '';
    }
    if (getById("id") != null) {
        getById("id").value = '';
    }
    if (getById("statutoryCompany") != null) {
        getById("statutoryCompany").value = '';
    }
    if (getById("residentLicense") != null) {
        getById("residentLicense").value = '';
    }
    if (getById("fromDate") != null) {
        getById("fromDate").value = '';
    }
    if (getById("toDate") != null) {
        getById("toDate").value = '';
    }
    if (getById("licenseLoa") != null) {
        getById("licenseLoa").value = '';
    }
    if (getById("licenseNumber") != null) {
        getById("licenseNumber").value = '';
    }
    if (getById("licenseType") != null) {
        getById("licenseType").value = '';
    }
    if (getById("appointmentLoa") != null) {
        getById("appointmentLoa").value = '';
    }
    if (getById("appointmentType") != null) {
        getById("appointmentType").value = '';
    }
}

function typeOfDate_changed(typeOfDate) {
	
	if (typeOfDate.id != undefined) {
		if (getById("fromDate") != null) {
			getById("fromDate").value = '';
		}
		if (getById("toDate") != null) {
			getById("toDate").value = '';
		}
	} else {
		typeOfDate = getCheckedRadioByName("typeOfDate");
	}
	
	if (typeOfDate != null) {
		var typeOfDateValue = typeOfDate.value;
		if (typeOfDateValue == "EFF" || typeOfDateValue == "END") {
			disableField("fromDate", false);
			disableField("toDate", false);
		} else {
			disableField("fromDate", true);
			disableField("toDate", true);
		}
	} else {
		disableField("fromDate", true);
		disableField("toDate", true);
	}
}

function disableFields(state,status,continuingEducationType,statutoryCompany,licenseLoa,licenseNumber,licenseType,residentLicense,appointmentLoa,appointmentType){
	disableField("state",state);
    disableField("status",status);
    disableField("continuingEducationType",continuingEducationType);
    disableField("statutoryCompany",statutoryCompany);
    disableField("licenseLoa",licenseLoa);
    disableField("licenseNumber",licenseNumber);
    disableField("licenseType",licenseType);
    disableField("residentLicense",residentLicense);
    disableField("appointmentLoa",appointmentLoa);
    disableField("appointmentType",appointmentType);
}

function onDelete() {
	return true; 
}

function enableButton(obj) {
	if (obj.id != null) {
		getById("fieldChangeVal").value = "true";
	}

	var fieldValue = getCheckedRadioByName("searchType").value;
	if (fieldValue == "B") {
		if (getById("fieldChangeVal") != null && getById("fieldChangeVal").value == "true")
			getById("cancelbutton").disabled = false;
	}
	setFieldChange(false);
}

function onClick(){
	resetValues();
}
