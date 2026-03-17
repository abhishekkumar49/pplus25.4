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

function showTabMenu(id)
{
	hide();
	
	var tab = getById(id);
	var tabMenu = getById(id + "_menu");
	if (!tabMenu) return;

	var menuDiv = tabMenu.cloneNode(true);
	menuDiv.id = "menu";
	menuDiv.style.display = "block";
	menuDiv.style.position = "absolute";
	menuDiv.style.zIndex = 10000;
	menuDiv.className = "tabmenu";
	
	var x = tab.offsetLeft;
	var y = tab.offsetTop + tab.offsetHeight;

	while (tab.offsetParent != null)
	{
		tab = tab.offsetParent;
		x += tab.offsetLeft;
		y += tab.offsetTop;
	}
	menuDiv.style.left = x;
    menuDiv.style.top = y;
	
    // hack used to detect browsers other than IE6
    if (!window.XMLHttpRequest)
    	hideAllDropdowns();
	
	document.body.appendChild(menuDiv);
	menuDiv.onmouseover = clearMenuTimeout;
	menuDiv.onmouseleave = hideTabMenu;
}




function disableField(id, value)
{
	if (value)
	{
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
	else
	{
		var obj = getById(id);
        if (obj != null) 
        {
            obj.disabled = false;
            if (obj.enabledClassName != undefined)
                obj.className = obj.enabledClassName;
        }
	}

	// If tag <t:inputCalendar> is used to render field indicated
	// by id, then hide or show the calendar button, as applicable.
	var calendarButton = getById(id + "CalendarButton");
	if (calendarButton != null)
		calendarButton.style.visibility = value ? "hidden" : "visible";
}

function buildIdSuffix(id, idx)
{
	return id + "[" + idx + "]";
}
