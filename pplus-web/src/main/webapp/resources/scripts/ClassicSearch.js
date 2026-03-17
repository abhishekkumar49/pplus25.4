/* Modifications: PPLUS-550, ENH1260 */

/**
   Method is used to switch search forms
**/
function goButtonOnClick() {
	document.mainform.target = "_top";
}

/**
   Method is used to switch search forms
**/
function switchSearch(searchType) {
	var activeSearch = getById(searchType);
	getById("searchType").value = searchType;

	// hide current form and display desired form
	if (activeSearch.style.visibility != "visible") {
		if (searchType != "alphaSearchDiv" && getById("alphaSearchDiv").style.visibility == "visible") {
			getById("alphaSearchDiv").style.visibility = "hidden";
			getById("alphaSearchBtn").className = "navItem1";
			hideAlphaSearchElements();
		}
		if (searchType != "producerSearchDiv" && getById("producerSearchDiv").style.visibility == "visible") {
			getById("producerSearchDiv").style.visibility = "hidden";
			getById("producerSearchBtn").className = "navItem1";
		}
		if (searchType != "taxIDSearchDiv" && getById("taxIDSearchDiv").style.visibility == "visible") {
			getById("taxIDSearchDiv").style.visibility = "hidden";
			getById("taxSearchBtn").className = "navItem1";
		}
		if (searchType != "accountSearchDiv" && getById("accountSearchDiv").style.visibility == "visible") {
			getById("accountSearchDiv").style.visibility = "hidden";
			getById("accountSearchBtn").className = "navItem1";

		}
		if (searchType != "officeSearchDiv" && getById("officeSearchDiv").style.visibility == "visible") {
			getById("officeSearchDiv").style.visibility = "hidden";
			getById("officeSearchBtn").className = "navItem1";
		}

		activeSearch.style.visibility = "visible";

		if (searchType == "alphaSearchDiv") {
			getById("alphaSearchBtn").className = "selectedNavSearchItem1";
			nameSearchTypeChange(getCheckedRadioByName("classicSearchRequestType").value);
			getById("searchAction").disabled = false;
		}
		if (searchType == "producerSearchDiv") {
			getById("producerSearchBtn").className = "selectedNavSearchItem1";
			disableProducerState();
			getById("searchAction").disabled = false;
		}
		if (searchType == "taxIDSearchDiv") {
			getById("taxSearchBtn").className = "selectedNavSearchItem1";
			disableTaxState();
			taxSearchTypeChange();
		}
		if (searchType == "accountSearchDiv") {
			getById("accountSearchBtn").className = "selectedNavSearchItem1";
			getById("searchAction").disabled = false;
		}
		if (searchType == "officeSearchDiv") {
			getById("officeSearchBtn").className = "selectedNavSearchItem1";
			officeTypeOfSearchChanged();
		}
	}
}

/**
 * Called when the page is initially loaded
 */
function init() {
	getById("alphaSearchDiv").style.visibility = "hidden";
	getById("producerSearchDiv").style.visibility = "hidden";
	getById("taxIDSearchDiv").style.visibility = "hidden";
	getById("accountSearchDiv").style.visibility = "hidden";
	getById("officeSearchDiv").style.visibility = "hidden";
	switchSearch(getById("searchType").value);
	producerSearchTypeChange();

}

function disableProducerState() {
	// Disable all the state code dropdown on page load
	if (getById("classicSearchRequestProducerState") != null) {
		getById("classicSearchRequestProducerState").disabled = true;
		// Save the original class name.
		if (getById("classicSearchRequestProducerState").enabledClassName == undefined)
			getById("classicSearchRequestProducerState").enabledClassName = getById("classicSearchRequestProducerState").className;
		getById("classicSearchRequestProducerState").className = 'textInputDisabled';
	}

}

function disableTaxState() {

	if (getById("classicSearchRequestTaxState") != null) {
		getById("classicSearchRequestTaxState").disabled = true;
		// Save the original class name.
		if (getById("classicSearchRequestTaxState").enabledClassName == undefined)
			getById("classicSearchRequestTaxState").enabledClassName = getById("classicSearchRequestTaxState").className;
		getById("classicSearchRequestTaxState").className = 'textInputDisabled';
	}
}

function taxSearchTypeChange() {
	if (getById("classicSearchRequestTaxTypeOfSearch") == null)
		return;
	var fieldValue = getById("classicSearchRequestTaxTypeOfSearch").value
	if (fieldValue == "MAKESELECTION") {
		var obj = getById("searchAction");
		if (obj != null) {
			obj.disabled = true;
		}
	} else {
		var obj = getById("searchAction");
		if (obj != null) {
			obj.disabled = false;
		}
	}
	
	if (getById("classicSearchRequestTaxTypeOfSearch") == null)
		return;
	var fieldValue = getById("classicSearchRequestTaxTypeOfSearch").value

	if (fieldValue == "LICENSES" || fieldValue == "APPOINTMENTS") {
		if (getById("classicSearchRequestTaxState") != null) {
			getById("classicSearchRequestTaxState").disabled = false;
			if (getById("classicSearchRequestTaxState").enabledClassName != undefined)
				getById("classicSearchRequestTaxState").className = getById("classicSearchRequestTaxState").enabledClassName;
		}
	} else {
		if (getById("classicSearchRequestTaxState") != null) {
			getById("classicSearchRequestTaxState").disabled = true;
			// Save the original class name.
			if (getById("classicSearchRequestTaxState").enabledClassName == undefined)
				getById("classicSearchRequestTaxState").enabledClassName = getById("classicSearchRequestTaxState").className;
			getById("classicSearchRequestTaxState").className = 'textInputDisabled';
		}
	}
}

function producerSearchTypeChange() {
	if (getById("producerTypeOfSearch") == null)
		return;
	var fieldValue = getById("producerTypeOfSearch").value
	if (fieldValue == "LICENSES" || fieldValue == "APPOINTMENTS") {
		if (getById("classicSearchRequestProducerState") != null) {
			getById("classicSearchRequestProducerState").disabled = false;
			if (getById("classicSearchRequestProducerState").enabledClassName != undefined)
				getById("classicSearchRequestProducerState").className = getById("classicSearchRequestProducerState").enabledClassName;
		}
	} else {
		if (getById("classicSearchRequestProducerState") != null) {
			getById("classicSearchRequestProducerState").disabled = true;
			// Save the original class name.
			if (getById("classicSearchRequestProducerState").enabledClassName == undefined)
				getById("classicSearchRequestProducerState").enabledClassName = getById("classicSearchRequestProducerState").className;
			getById("classicSearchRequestProducerState").className = 'textInputDisabled';
		}
	}
}

function nameSearchTypeChange(radioObject) {
	if (radioObject == null)
		return;
	if (getById("classicSearchRequestName") != null) {
		if (radioObject == "X") // All
		{
			getById("classicSearchRequestName").style.visibility = "visible";
			getById("classicSearchRequestNameLabel").style.visibility = "visible";
			getById("classicSearchRequestNameLabel").className = "textLabelRequired";
		} else {
			getById("classicSearchRequestName").style.visibility = "hidden";
			getById("classicSearchRequestNameLabel").style.visibility = "hidden";
		}
	}

	if (getById("classicSearchRequestFirstname") != null) {
		if (radioObject == "I") // Individual
		{
			getById("classicSearchRequestFirstname").style.visibility = "visible";
			getById("classicSearchRequestFirstnameLabel").style.visibility = "visible";
			getById("classicSearchRequestFirstnameLabel").className = "";
		} else {
			getById("classicSearchRequestFirstname").style.visibility = "hidden";
			getById("classicSearchRequestFirstnameLabel").style.visibility = "hidden";
		}
	}

	if (getById("classicSearchRequestLastname") != null) {
		if (radioObject == "I") // Individual
		{
			getById("classicSearchRequestLastname").style.visibility = "visible";
			getById("classicSearchRequestLastnameLabel").style.visibility = "visible";
			getById("classicSearchRequestLastnameLabel").className = "textLabelRequired";
		} else {
			getById("classicSearchRequestLastname").style.visibility = "hidden";
			getById("classicSearchRequestLastnameLabel").style.visibility = "hidden";
		}
	}

	if (getById("classicSearchRequestMiddlename") != null) {
		if (radioObject == "I") // Individual
		{
			getById("classicSearchRequestMiddlename").style.visibility = "visible";
			getById("classicSearchRequestMiddlenameLabel").style.visibility = "visible";
			getById("classicSearchRequestMiddlenameLabel").className = "";
		} else {
			getById("classicSearchRequestMiddlename").style.visibility = "hidden";
			getById("classicSearchRequestMiddlenameLabel").style.visibility = "hidden";
		}
	}

	if (getById("classicSearchRequestCorporation") != null) {
		if (radioObject == "C") // Corporate
		{
			getById("classicSearchRequestCorporation").style.visibility = "visible";
			getById("classicSearchRequestCorporationLabel").style.visibility = "visible";
			getById("classicSearchRequestCorporationLabel").className = "textLabelRequired";
		} else {
			getById("classicSearchRequestCorporation").style.visibility = "hidden";
			getById("classicSearchRequestCorporationLabel").style.visibility = "hidden";
		}
	}

	if (getById("classicSearchRequestProducerTypeOfSearch") != null) {
		if (radioObject == "I" || radioObject == "C") {
			getById("classicSearchRequestProducerTypeOfSearch").style.visibility = "visible";
			getById("classicSearchRequestProducerTypeOfSearchLabel").style.visibility = "visible";
			getById("classicSearchRequestProducerTypeOfSearchLabel").className = "textLabelRequired";
		} else {
			getById("classicSearchRequestProducerTypeOfSearch").style.visibility = "hidden";
			getById("classicSearchRequestProducerTypeOfSearchLabel").style.visibility = "hidden";
		}
	}

	if (getById("classicSearchRequestOffice") != null) {
		if (radioObject == "A") // Office
		{
			getById("classicSearchRequestOffice").style.visibility = "visible";
			getById("classicSearchRequestOfficeLabel").style.visibility = "visible";
			getById("classicSearchRequestOfficeLabel").className = "textLabelRequired";
		} else {
			getById("classicSearchRequestOffice").style.visibility = "hidden";
			getById("classicSearchRequestOfficeLabel").style.visibility = "hidden";
		}
	}
}

function hideAlphaSearchElements() {
	getById("classicSearchRequestName").style.visibility = "hidden";
	getById("classicSearchRequestNameLabel").style.visibility = "hidden";

	getById("classicSearchRequestCorporation").style.visibility = "hidden";
	getById("classicSearchRequestCorporationLabel").style.visibility = "hidden";

	getById("classicSearchRequestFirstname").style.visibility = "hidden";
	getById("classicSearchRequestFirstnameLabel").style.visibility = "hidden";

	getById("classicSearchRequestLastname").style.visibility = "hidden";
	getById("classicSearchRequestLastnameLabel").style.visibility = "hidden";

	getById("classicSearchRequestMiddlename").style.visibility = "hidden";
	getById("classicSearchRequestMiddlenameLabel").style.visibility = "hidden";

	getById("classicSearchRequestOffice").style.visibility = "hidden";
	getById("classicSearchRequestOfficeLabel").style.visibility = "hidden";

	getById("classicSearchRequestProducerTypeOfSearch").style.visibility = "hidden";
	getById("classicSearchRequestProducerTypeOfSearchLabel").style.visibility = "hidden";
}

function officeTypeOfSearchChanged() {

	if (getById("classicSearchRequestOfficeTypeOfSearch") == null)
		return;
	var fieldValue = getById("classicSearchRequestOfficeTypeOfSearch").value
	if (fieldValue == "MAKESELECTION") {
		var obj = getById("searchAction");
		if (obj != null) {
			obj.disabled = true;
		}
	} else {
		var obj = getById("searchAction");
		if (obj != null) {
			obj.disabled = false;
		}
	}
}