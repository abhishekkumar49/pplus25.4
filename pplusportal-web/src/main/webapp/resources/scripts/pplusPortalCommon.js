/* Modifications: T0180, T0190 */

/**
   Call this to show progress before submitting to the server.
**/
var isAjaxSubmit = false;
function displayPopup(query)
{
	window.open(query, "PPLUS","LEFT=100,TOP=20,WIDTH=600,HEIGHT=650,STATUS,resizable,scrollbars");
}

/**
   Function to reposition tabs to wrap properly in their container.
**/
function reposTabs()
{
	var navRow = getById("navRow2");
	if (navRow == null)
	  return;

	// Assume all the same width
	var itemWidth = getById("row2item1").clientWidth;
	var numPerRow = Math.floor(navRow.clientWidth / itemWidth);
	for(var i = 1; true; i++)
	{
		var item = getById("row2item" + i);
		if (item == null)
			break;
		
		// Set the left position - 0 based.
		var numInRow = ( (i-1) % numPerRow);
		var offset = (numInRow * -10);

		// Set offset.
		item.style.left=offset;
	}
}


/**
   Sets the appropriate radio button in the radio group 
   as checked.
**/
function setRadioButtonChecked(radioName, checkedValue)
{	
    for (var i=0; i<radioName.length; i++) {
        if (radioName[i].value == checkedValue)
            radioName[i].checked = true;
        else
            radioName[i].checked = false;
    }
}

function disableField(id, value)
{
	if (value)
	{	
		var widget = PrimeFaces.widgets[id + "_DateWidget"];
		if (widget != null) {
			disableDate(id);
		} else {
			var obj = getById(id);
	        if (obj != null) 
	        {
	           obj.disabled = true;
	           // Save the original class name.
	           if (obj.enabledClassName == undefined)
	           	   obj.enabledClassName = obj.className;
	           obj.className = 'textInputDisabled';
	        }
		}
	}
	else
	{
		var widget = PrimeFaces.widgets[id + "_DateWidget"];
		if (widget != null) {
			enableDate(id);
		} else {
			var obj = getById(id);
	        if (obj != null) 
	        {
	            obj.disabled = false;
	            if (obj.enabledClassName != undefined)
	                obj.className = obj.enabledClassName;
	        }
		}
	}
}

function buildIdSuffix(id, idx)
{
	return id + "[" + idx + "]";
}

function cancelPopup()
{
	window.close();
}
