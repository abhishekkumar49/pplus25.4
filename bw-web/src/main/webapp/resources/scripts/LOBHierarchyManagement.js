/* Modifications: T0180 */

/**
 * Respond to a click on a checkbox in one of nodes of the source hierarchy. If
 * the value of the box is being changed to "checked", and the user is pressing
 * the Shift key, then applicable checkboxes in other nodes will be selected as
 * well. This will facilitate quick selection of a range of nodes.
 */
function onSelectorClick()
{
	var source = event.srcElement;
	
	enableDisableCopyClearButtons();
	
	if (!source.checked || !event.shiftKey)
		return;
	
	var allCheckboxes = getAllCheckboxes();
	processCheckboxesSelections(source, allCheckboxes);
	
}

/**
 * Iterate through the collection of all elements in the current document, and
 * identify all checkboxes. Return references to these checkboxes packaged into
 * an array.
 */
function getAllCheckboxes()
{
	var checkboxes = new Array();
	var index = 0;
	
	for ( var i = 0, n = document.all.length; i < n; i++)
	{
		obj = document.all[i];
		if (obj.tagName == "INPUT" && obj.type == "checkbox")
			checkboxes[index++] = obj;
	}
	return checkboxes;
}


/**
 * Identify all checkboxes, which reside in nodes rendered in a vertical line
 * relative to the checkbox, which received the click event, and which should be
 * automatically checked.<br>
 * Note that the vertical positioning implies selection of nodes, which are
 * logical siblings of that identified as source.<br>
 * The value of each of these checkboxes will then be set to checked.
 */
function processCheckboxesSelections(source, allCheckboxes)
{
	var applicableCheckboxes = new Array();

	var precedingBoxes = getPrecedingCheckboxes(source, allCheckboxes);
	applicableCheckboxes = applicableCheckboxes.concat(selectCheckboxesUntilCheckedFound(source, precedingBoxes));
	
	var followingBoxes = getFollowingCheckboxes(source, allCheckboxes);
	applicableCheckboxes = applicableCheckboxes.concat(selectCheckboxesUntilCheckedFound(source, followingBoxes));
	
	for ( var i = 0, n = applicableCheckboxes.length; i < n; i++)
		applicableCheckboxes[i].checked = true;
}

/**
 * Build a list of checkboxes residing in those tree nodes, which needs to be automatically
 * checked.<br>if the endpoint node is not already
 * checked, an empty array is returned.
 */
function selectCheckboxesUntilCheckedFound(source, checkboxes)
{
	var applicableCheckboxes = new Array();	
	for ( var i = 0, n = checkboxes.length; i < n; i++)
	{
		var curBox = checkboxes[i];
		if (curBox.checked)
			break;
		else if (i == n - 1)
			applicableCheckboxes = new Array();
		else
			applicableCheckboxes[applicableCheckboxes.length] = curBox;
	}

	return applicableCheckboxes;
}

/**
 * Return an array of checkboxes preceding the checkbox identified as source in
 * the sequence defined in the input array checkboxes.
 */
function getPrecedingCheckboxes(source, checkboxes)
{
	var precedingCheckboxes = new Array();
	var i = 0;
	for (n = checkboxes.length; i < n; i++)
		if (checkboxes[i] == source)
			break;

	for (i--, n = -1; i > n; i--)
		precedingCheckboxes[precedingCheckboxes.length] = checkboxes[i];                                                            
	return precedingCheckboxes;
}

/**
 * Return an array of checkboxes following the checkbox identified as source in
 * the sequence defined in the input array checkboxes.
 */
function getFollowingCheckboxes(source, checkboxes)
{
	var followingCheckboxes = new Array();
	var isPastSource = false;
	for ( var i = 0, n = checkboxes.length; i < n; i++)
	{
		var curBox = checkboxes[i];
		if (isPastSource)
			followingCheckboxes[followingCheckboxes.length] = curBox;
		else if (curBox == source)
			isPastSource = true;
	}

	return followingCheckboxes;
}

