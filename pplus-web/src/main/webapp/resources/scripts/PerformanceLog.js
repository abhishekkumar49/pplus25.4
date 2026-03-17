/* Modifications: T0190 */

function init() {
	adjustWidth();
	getById("cancelbutton").onclick = cancelPopup;
	getById("submitbutton").disabled = true;

	if (getById("activityList") != null)
		onActivityListRowSelection(null, isRowSelected("activityList"));
	if (getById("activitySegment") != null)
		onActivitySegmentRowSelection(null, isRowSelected("activitySegment"));

	var jdbcSegmentSqlQuery = getById("jdbcSegmentSqlQuery"); 
	if (jdbcSegmentSqlQuery != null) {
		jdbcSegmentSqlQuery.wrap = "off";
		jdbcSegmentSqlQuery.readOnly = true;
		jdbcSegmentSqlQuery.style.overflow = "scroll"; 
		jdbcSegmentSqlQuery.style.textTransform = "none"; 
	}
}

function adjustWidth() {
	self.moveTo(0, 0);

	if (document.all) {
		self.resizeTo(screen.availWidth, screen.availHeight);
	}
	else {
		if (top.window.outerHeight < screen.availHeight
		 || top.window.outerWidth < screen.availWidth) {
			self.outerHeight = screen.availHeight;
			self.outerWidth = screen.availWidth;
		}
	}
}

function onActivityListRowSelection(tableRow, isSelected) {
	getById("cmdDetail").disabled = !isSelected;
}

function onActivitySegmentRowSelection(tableRow, isSelected) {
	getById("cmdSqlQuery").disabled = !isSelected;
}

function onCmdDeleteClick() {
	return confirm("Are you sure you want to delete all logged activities?");
}
