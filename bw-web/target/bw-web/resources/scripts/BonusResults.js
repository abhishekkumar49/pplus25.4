/* Modifications: ENH1220P */

var amountFieldChanged;

function initCustom() {
	getById("deletebutton").disabled = true;
	amountFieldChanged = getById("fieldChangeInd").value;
	if (isRowSelected('PlanResult')) {
		disableField("notepadData", false);
	} else {
		disableField("notepadData", true);
	}
		
	}

function enableSave() {
	if (getById("fieldChangeInd").value == "true") {
		if (getById("indexSave") != null)
			getById("indexSave").disabled = false;
	} else {
		if (getById("indexSave") != null)
			getById("indexSave").disabled = true;
	}
}

function enableAgentSearch() {
	var agentID = getById("agentID");
	var agentLastName = getById("agentLastName");
	var agentFirstName = getById("agentFirstName");
	if (getById("fieldChangeInd").value == "true"
			&& (agentID.value != "" || agentLastName.value != "" || agentFirstName.value != "")) {
		getById("agentSearch").disabled = false;
	} else {
		getById("agentSearch").disabled = true;
		getById("fieldChangeInd").value = false;
	}
}

// Override the function confirmCancel() of common.js.
// The function is called on clicking of any Navigation Tab.
function confirmCancel() {
	var fieldChangeInd = getById("fieldChangeInd");
	if (fieldChangeInd == null)
		return true;

	if (fieldChangeInd.value == "true" || amountFieldChanged == "true")
		return confirm("Are you sure you want to cancel your changes?");
	else
		return true;
}

var showWait = "Y";

function onExportBtnClick() {
	showWait = "N";
	return true;
}

// Override the wait() function defined on the common.js file so that the wait image
// won't be displayed on click of the Export button.
function wait()
{
	if (showWait == "N") {
		// Reset to default value.
		showWait = "Y"
		return;
	}
	
	var waitDiv = jQuery("<div/>")
		.css('z-index', '10000')
		.css('background-color', '#FFF')
		.css('text-align', 'center')
		.css('vertical-align', 'middle')
		.css('padding', '10px')
		.css('border', 'solid 1px #94AAAE')
		.css('width', '250px')
		.css('height', '140px')
		.css('position', 'absolute')
		.css('top', (jQuery(window).height() - 250) / 2)
		.css('left', (jQuery(window).width() - 250) / 2)
		.attr('id', 'waitDiv');
	var waitHeading = jQuery('<h3>Please wait...</h3>');
	var waitImg = jQuery('<img/>')
		.attr('id', 'waitImg')
		.attr('src', context + '/images/common/wait.gif');
	waitDiv.append(waitHeading);
	waitDiv.append(waitImg);
	jQuery('body').append(waitDiv);

	return false;
}

function onSubmit() {
}

function onCancel() {
}