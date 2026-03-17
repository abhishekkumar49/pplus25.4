/* Modifications: T0180 */

/**
   Helper table function used to double click a row in a table.
**/
function dblClickRow(tableRow, tableId)
{
	var dblClickObj = getById(tableId + "_DblClickRow");
	dblClickObj.value = tableRow.id;

	// Trigger form submit
	var dblClickButton = getById(tableId + "_DblClickButton");
	dblClickButton.click();
}

/**
   Helper table function to select/unselect rows in a table.
   @param tableRow    The table row (TR) object to select.
   @param tableId     The ID of the table.  Table state is maintained in a hidden
                      field called tableId_SelectedRows.
   @param multiSelect Pass true for multi-select, false for single select.
**/
function selectRow(tableRowElement, tableId, multiSelect, evt)
{
	if (!evt)
		evt = window.event;
		
	// Ignore events, which have originated from input controls.
	if (isInputControlClicked(evt))
		return;

	// Create jQuery wrapper for the selected row
	var tableRow = jQuery(tableRowElement);
	
	// Build array of currently selected.
	var selectedIdsObj = getById(tableId + "_SelectedRows");
	var selectedIdsStr = selectedIdsObj.value;
	var selectedIds = selectedIdsStr.split(",");

	// Is row already selected?
	var selected = false;
	var newSelectedIdsStr = "";
	var numSelected = 0;
	var rowToUnselect = "";
	for(var i = 0; i < selectedIds.length; i++)
	{
		// If empty, then skip
		if (selectedIds[i].length == 0)
			continue;

		// If this is the row, then unselect it.
		if (selectedIds[i] == tableRow.attr("id"))
		{
			selected = true;
		}
		else
		{
			// If multi-select re-add the row to the selection.
			if (multiSelect)
			{
				if (numSelected == 0)
					newSelectedIdsStr = selectedIds[i];
				else
					newSelectedIdsStr += ("," + selectedIds[i]);
				numSelected++;
			}
			// Else, not multi-select so save the row to un-select.
			else
			{
				rowToUnselect = selectedIds[i];
			}
		}
	}

	// If not already selected then select
	if (selected == false) {
		if (numSelected > 0)
			newSelectedIdsStr += ",";
		newSelectedIdsStr += tableRow.attr("id");
		
		tableRow.addClass("highlight");
	}
	// Else, already selected so un-select
	else {
		tableRow.removeClass("highlight");
	}

	// Unselect rows in single select case
	if (rowToUnselect.length > 0)
		jQuery("#" + rowToUnselect).removeClass("highlight");

	// Reset the hidden field to maintain the selected state.
	selectedIdsObj.value = newSelectedIdsStr;

	// If a method has been provided to call back on a row selection 
	// or deselection, then call it.
	var postSelectionCallback = "on" + tableId + "RowSelection";
	if (eval("(typeof(" + postSelectionCallback + ") == 'function')")) {
		var isSelected = selectedIdsStr.indexOf(tableRow.attr("id")) < 0;
		eval(postSelectionCallback + "(tableRow[0], isSelected)");
	}

	// Trigger onchange method.
	if (selectedIdsObj.onchange)
		selectedIdsObj.onchange();
}

/**
 * Determine whether an input control, such as a text box or a dropdown
 * has triggered the current event.
 */
function isInputControlClicked(evt)
{
	if (evt)
	{
		var srcEl = evt.srcElement ? evt.srcElement : evt.target;
		if (srcEl && srcEl.tagName) {
			var sourceTag = srcEl.tagName.toUpperCase();
			return (sourceTag == "INPUT" || sourceTag == "SELECT");
		}
	}
	return false;
}

/**
 	Call when necessary to clear the current selection - before sorting and paging.
	This won't clear the selection in the UI so it is only useful to call 
	before a submit to the server.
**/
function clearSelection(tableId)
{
	var selectedIdsObj = getById(tableId + "_SelectedRows");
	if (selectedIdsObj)
		selectedIdsObj.value = "";
}

function clearAllSelections(tableId)
{
	// Build array of currently selected.
	var selectedIdsObj = getById(tableId + "_SelectedRows");
	var selectedIdsStr = selectedIdsObj.value;
	var selectedIds = selectedIdsStr.split(",");

	// Clear selected rows
	for(var i = 0; i < selectedIds.length; i++)
		if (selectedIds[i].length > 0)
			jQuery("#" + selectedIds[i]).removeClass("highlight");

	selectedIdsObj.value = "";
}

/**
   Called on page load to select the rows that are identified
   as selected in the tables hidden field.
   @param tableId The ID of the table.  Table state is maintained in a hidden
                  field called tableId_SelectedRows.
**/
function onLoadSelect(tableId)
{
	// Build array of currently selected.
	var selectedIdsObj = getById(tableId + "_SelectedRows");
	if (!selectedIdsObj)
		return;

	var selectedIdsStr = selectedIdsObj.value;
	var selectedIds = selectedIdsStr.split(",");

	var newSelectedIdsStr = "";
	var numSelected = 0;
	for(var i = 0; i < selectedIds.length; i++)
	{
		// If empty, then skip
		if (selectedIds[i].length == 0)
			continue;

		// Get row and select it.
		var rowObj = document.getElementById(selectedIds[i]);
		if (rowObj != null) {
			jQuery(rowObj).addClass("highlight");

			if (numSelected == 0)
				newSelectedIdsStr = selectedIds[i];
			else
				newSelectedIdsStr += ("," + selectedIds[i]);
			numSelected++;
		}
	}

	// Reset the hidden field to maintain the selected state.
	selectedIdsObj.value = newSelectedIdsStr;
}

/**
   Called to determine if a row is selected or not.
   @param tableId The ID of the table.  Table state is maintained in a hidden
                  field called tableId_SelectedRows.
   @return true if at least one row is selected, false if not.
**/
function isRowSelected(tableId)
{
	var selectedIdsObj = getById(tableId + "_SelectedRows");
	if (selectedIdsObj.value.length > 0)
		return true;
	return false;
}

/**
* returns true if num of rows selected is same as parameter numOfRows
*/
function isNumofRowsSelected(tableId,numOfRows)
{	
	var selectedIdsObj = getById(tableId + "_SelectedRows");
	var temp = selectedIdsObj.value.split(",");	
	if(numOfRows == temp.length)
	{
		return true;
	}	
	return false;
}

function getNumofRowsSelected(tableId)
{
	var selectedIdsObj = getById(tableId + "_SelectedRows");
	var temp = selectedIdsObj.value.split(",");	
	return temp.length;
}

/**
 *	Returns the innerHTML of the column in the table.
 *  @param tableId the id of the table that the field belongs to
 *  @param fieldId the id of the field/column
 */
function getValueOfColumn(tableId, fieldId)
{
	if (!isRowSelected(tableId) || getNumofRowsSelected(tableId) > 1)
		return "";
		
	var selectedId = getById(tableId + "_SelectedRows").value;
	selectedId = selectedId.substr(selectedId.indexOf("_") + 1);
	
	var tableFieldId = buildIdWithGivenOccurrence(tableId, fieldId, selectedId);
	var tableField = getById(tableFieldId);
	if (tableField == null)
		return "";
	
	return tableField.innerHTML;
}

/**
 * Called to pass back the selected row index.
 * 
 * @param tableId The ID of the table. Table state is maintained in
 *  			  a hidden field called tableId_SelectedRows.
 * @return the index of the row is selected, -1 if not.
 */
function getSelectedRowIndex(tableId)
{
	var selectedIdsObj = getById(tableId + "_SelectedRows");
	if (selectedIdsObj.value.length > 0) {
		var selectedIdsObjName = selectedIdsObj.value;
		var lastUnderScoreIndex = selectedIdsObjName.lastIndexOf("_");
		return selectedIdsObjName.substr(lastUnderScoreIndex + 1);
	}
	return -1;
}