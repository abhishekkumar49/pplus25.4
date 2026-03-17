
function initCustom() {
	disableStandardButtons(true, true, false);
	if (getById("export").value == "Y") {
		showReportPopUp();
		getById("Submit").click(); 
	}
}

function showReportPopUp() {
	var adv = getById("advanceRecordCount").value + " Advance Trxs";
	var abc = getById("abcRecordCount").value + " Asset Based Commission Trxs";
	var polDel = getById("policyDeleteRecordCount").value + " Policy Delete Trxs";
	var polAdd = getById("policyAddRecordCount").value + " Policy Add Trxs";
	var pay = getById("paymentRecordCount").value + " Payment Trxs";
	var rc = getById("retainedCommissionRecordCount").value + " Retained Commission Trxs";
	var covAdd = getById("covAddRecordCount").value + " Coverage Add Trxs";
	var coi = getById("coiRecordCount").value + " Cost of Insurance Trxs";
	var term = getById("terminationRecordCount").value + " Termination Trxs";

	var print = new Function(
			"var lines=arguments[0]+'\\n';; for(var i=1;i<arguments.length;i++){lines+=arguments[i]+'\\n';} alert(lines);");

	print("-- Transaction Counts to be exported --", adv, abc, polDel, polAdd, pay, rc, covAdd, coi, term);
}

// Overrided the function implemented in the common.js.
function wait(parentElement) {
	// While exporting the records in .dat file, no need to show the wait image.
	if (getById("export").value == "Y") {
		return;
	}
	jQuery('<img src="' + context + '/resources/images/common/wait.gif" id="waitImg">').on("load",
			function() {
				var waitDiv = jQuery("<div/>").css('z-index', '10006').css(
						'background-color', '#FFF').css('text-align', 'center')
						.css('padding', '10px').css('border',
								'solid 1px #94AAAE').css('width', '250px').css(
								'height', '120px').css('position', 'fixed')
						.css('top', '50%').css('left', '50%').css('margin-top',
								'-70px').css('margin-left', '-125px').attr(
								'class', 'ui-shadow').attr('id', 'waitDiv');
				waitDiv.append(jQuery('<h3>Please wait...</h3>'));
				waitDiv.append(jQuery(this));
				jQuery(".vsplitbar").css("z-index", "1");
				if (parentElement) {
					jQuery(parentElement).append(waitDiv);
				} else {
					jQuery("#content").append(waitDiv);
				}
			});

	return false;
}

function disableStandardButtons(sub, del, cancl) {
	getById("submitbutton").disabled = sub;
	getById("deletebutton").disabled = del;
	getById("cancelbutton").disabled = cancl;
}
