
function initCustom() {
	disableStandardButtons(true, true, false);
	if (getById("export").value == "Y") {
		showExportReport();
		getById("Submit").click(); 
	}
}

function onExportClick() {
	getById("export").value = "";
}

function showExportReport() {
	var top = window.screenTop + 40;
	var left = window.screenLeft + 50;
	var height = Math.max(window.innerHeight, document.body.clientHeight) * 0.5;
	var width = document.body.clientWidth * 0.35;

	window.open("/aa/exportReport.jsf",
					"Almost Admin",
					"left=" + left
							+ ",top="
							+ top
							+ ",width="
							+ width
							+ ",height="
							+ height
							+ ",menubar=yes,toolbar=yes,location=no,status=no,resizable=yes,scrollbars=yes",
					true);

	onAjaxComplete();
}

function disableStandardButtons(sub, del, cancl) {
	getById("submitbutton").disabled = sub;
	getById("deletebutton").disabled = del;
	getById("cancelbutton").disabled = cancl;
}

//Overrided the function implemented in the common.js.
function wait(parentElement) {
	// While exporting the records in .dat file or .csv files, no need to show the wait image.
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