// IE specific hack to stop background-image flicker
try { document.execCommand( "BackgroundImageCache", false, true); } catch(e) {};

/**
 * Call this to show progress before submitting to the server.
 * @param parentElement
 *            If provided, must be a jQuery wrapper of a DOM element. If not
 *            specified, the wait element will be attached to the element with
 *            id of "content".
 */
function wait(parentElement)
{
	showWait(parentElement);
}

/**
 * Call this to show progress before submitting to the server.
 * @param parentElement
 *            If provided, must be a jQuery wrapper of a DOM element. If not
 *            specified, the wait element will be attached to the element with
 *            id of "content".
 */
function showWait(parentElement)
{
	jQuery('<img src="'+ context + '/resources/images/common/wait.gif" id="waitImg">')
		.on("load",function() {	
//			var waitDivGlassPane = jQuery("<div/>")
//					.css("z-index", "10005")				// Above z-index used for modal dialog components
//					.css("backgroundColor", "#EEE")
//					.css("position", "fixed")
//					.css("top", "0px")
//					.css("right", "0px")
//					.css("bottom", "0px")
//					.css("left", "0px")
//					.css("opacity", "0")
//					.attr("id", "waitDivGlassPane");

			var waitDiv = jQuery("<div/>")
					.css('z-index', '10006')
					.css('background-color', '#FFF')
					.css('text-align', 'center')
					.css('padding', '10px')
					.css('border', 'solid 1px #94AAAE')
					.css('width', '250px')
					.css('height', '120px')
					.css('position', 'fixed')
					.css('top', '50%')
					.css('left', '50%')
					.css('margin-top', '-70px')
					.css('margin-left', '-125px')
					.attr('class', 'ui-shadow')
					.attr('id', 'waitDiv');
			waitDiv.append(jQuery('<h3>Please wait...</h3>'));
			waitDiv.append(jQuery(this));

			if (parentElement) {
//				jQuery(parentElement).append(waitDivGlassPane)
//									 .append(waitDiv);
				jQuery(parentElement).append(waitDiv);
			}
			else {
//				jQuery("#content").append(waitDivGlassPane)
//								  .append(waitDiv);
				jQuery("#content").append(waitDiv);
			}
		});

	return false;
}

/**
 * This method is used to preload the image used by function wait(); once
 * cached, it is consistently available in subsequent calls.
 */
function preloadWaitImage()
{
	jQuery('<img src="'+ context + '/resources/images/common/wait.gif">');
}

function stopWaiting()
{
	jQuery("#waitDiv").remove();
	top.jQuery("#waitDiv").remove();
//	jQuery("#waitDivGlassPane").remove();
//	top.jQuery("#waitDivGlassPane").remove();
}

/**
   Used for shortcuts to scroll within the content div.
**/
function scrollContent(anchor)
{
    var obj = document.getElementById(anchor);
    var cd = document.getElementById("contentdiv");
    var scrollPos = obj.offsetHeight - 15;
    if (scrollPos < 0)
        scrollPos = 0;
    cd.scrollTop = scrollPos;
}

/**
   Called to manage a dynamic tabs.
**/
function dynamicNavigationHandler(id)
{
	hide();

	var selectedId = getById("selectedNavItem");
	selectedId.value = id;

	var navControl = getById("hiddenNavLink");
	navControl.click();
}

function showTabMenu(id)
{
	hide();
	
	var tab = document.getElementById(id);
	var tabMenu = document.getElementById(id + "_menu");
	if (!tabMenu) return;

	var menuDiv = tabMenu.cloneNode(true);
	menuDiv.id = "menu";
	menuDiv.style.display = "block";
	menuDiv.style.position = "absolute";
	menuDiv.style.zIndex = 10000;
	menuDiv.className = "tabmenu ui-shadow";
	
	var x = tab.offsetLeft;
	var y = tab.offsetTop + tab.offsetHeight;

	while (tab.offsetParent != null)
	{
		tab = tab.offsetParent;
		x += tab.offsetLeft;
		y += tab.offsetTop;
	}
	menuDiv.style.left = x + 'px';
	menuDiv.style.top = y + 'px';
	
	document.body.appendChild(menuDiv);
	menuDiv.onmouseover = clearMenuTimeout;
	menuDiv.onmouseleave = hideTabMenu;
}

var menuTimer = 0;

function clearMenuTimeout()
{
	clearTimeout(menuTimer);
}

function hide()
{
	clearMenuTimeout()
	
	if (document.getElementById("menu"))
		document.body.removeChild(document.getElementById("menu"));
}

function hideTabMenu(e)
{
	menuTimer = setTimeout("hide()", 1000);
}

/**
   Used to set the field change indicator hidden field.  This
   indicator is used to determine whether any field has changed
   on the page.
**/
function setFieldChange(val)
{
	getById("fieldChangeInd").value = val;
}

/**
   If any field's value on the page has changed, show a
   confirmation box.
**/
function confirmCancel()
{
    var fieldChanged = getById("fieldChangeInd").value;
    if (fieldChanged == "false")
        return true;
    else
        return confirm("Are you sure you want to cancel your changes?");
}

function SecureComponentProxy(disabled) {
	this.disabled = disabled;
}
/**
 * Helper function providing uniform access to DOM elements. If a secure proxy
 * matching the given id exists, the proxy is returned.
 * Otherwise, the actual element is returned, or null, if the element is not found.
 */
function getById(id)
{
	var secureProxy = getByExactId("_proxy_" + id);
	if (secureProxy == null)
		return getByExactId(id);
	else
		return secureProxy;
}

function getByExactId(id)
{
	var widget = window[getIdRoot(id) + "_DateWidget"];
	if (widget && typeof(widget) == "object") {
		// If the requested element is a PrimeFaces calendar control, then
		// return the corresponding script widget object, which exposes API
		// to manipulate the calendar (disable, enable, get and set value, etc.)
		if (widget && widget.getDate && (typeof(widget.getDate) == "function"))
			return widget.input[0];
	}

	var obj = document.getElementById(id);
	if (obj != null) {
		var proxy = getSecurityProxy(obj);
		if (proxy != null)
			return proxy;
		else
			return obj;
	}
	
	var allForms = document.forms;
	for (var i = 0, n = allForms.length; i < n; i++) {
		var formId = allForms[i].id;
		if (formId != null) {
			var qualifiedId = formId + ":" + id;
			var element = document.getElementById(qualifiedId);
			if (element != null) {
				var proxy = getSecurityProxy(element);
				if (proxy != null)
					return proxy;
				else
					return element;
			}
		}
	}

	return null;
}

function getIdRoot(id)
{
	if (typeof(id) == "string") {
		var idComponents = id.split(":");
		return idComponents[idComponents.length - 1];
	}
	else {
		return id;
	}
}

function getSecurityProxy(obj)
{
	var objVal = obj.value;

	if (objVal != undefined 
	&& (typeof(objVal) == "string") 
	&& (objVal.substring(0,9) == "secureJS:")) {
		var proxyJS = obj.value;
		proxyJS = proxyJS.replace(/secureJS:/i, "");
		var resultFunc = new Function(proxyJS);
		var proxyObj = resultFunc();
		return  proxyObj;
	}
	else {
		return null;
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

/**
 * Disable PrimeFaces Calendar control, used for Date fields.
 */
function disableDate(id) {
	var widget = PrimeFaces.widgets[id + "_DateWidget"];
	if (widget != null) {
		// widget.disable();
		widget.input.attr("readonly", "readonly");
		widget.input.removeClass("textInput");
		widget.input.addClass("textInputDisabled");
		jQuery(widget.jqId + " button").css("visibility", "hidden");
	}
}

/**
 * Enable PrimeFaces Calendar control, used for Date fields.
 */
function enableDate(id) {
	var widget = PrimeFaces.widgets[id + "_DateWidget"];
	if (widget != null) {
		// widget.enable();
		widget.input.removeAttr("readonly");
		widget.input.removeClass("textInputDisabled");
		widget.input.addClass("textInput");
		jQuery(widget.jqId + " button").css("visibility", "visible");
	}
}

function clearDate(id) {
	var widget = window[id + "_DateWidget"];
	if (widget != null)
		widget.setDate(null);
}

/**
 * This method is used to adjust attributes of empty layout cells in such a way,
 * that if a layout row contains all empty cells, it will become invisible.
 * <p>
 * This is achieved by rendering it with zero height thus creating no extra
 * gap between adjacent layout rows.
 */
function deEmphesizeEmptyLayoutCells() {
	jQuery("td.textLabel, td.fieldMarker").each(function() {
		if (!jQuery(this).children().length)
			jQuery(this).css("padding", "0px");
	});
}

/**
 * Build client id of a component in a table layout.  The new id will
 * match <code>qualifiedId</code>, but will be augmented with value 
 * of occurrence number.
 * 
 * @param qualifiedId - component id, whose occurrence number is to 
 *                      be changed to <code>newOccurrence</code>.
 * @param occurrence - new value of occurrence number, which is to
 *                     be applied to <code>qualifiedId</code>.
 */   
function setIdOccurrence(qualifiedId, occurrence)
{
	return qualifiedId.replace(/::/g, ":" + occurrence + ":");
}

/**
 * Build id of the field used to display a column total, using id
 * of the field in the corresponding column, before the method
 * setIdOccurrence is applied to it.
 */
function buildTotalFieldId(qualifiedId)
{
	return qualifiedId.replace(/::/g, ":");
}

/**
 * Build client id of a component, whose lowest-level id is provided by simpleId.
 * The new id includes component hierarchy information and occurrence number matching
 * that in qualifiedRefId.
 *
 * This method is intended to be invoked when an event is triggered by a component 
 * in a table layout, whose id matches qualifiedRefId, and the event handling method 
 * needs to access a field in another column of the same table row.
 *
 * @param id - Fully qualified id of the component, which has fired the event, for example (for example
 *             mainform:ExchangeOfInsuredRiderBenifitInfo:0:exchangeOfInsuredExchangeOfInsuredRiderBenifitInfoSpecialClassCeaseDateInputDate).
 * @param simpleId - the lowest-level portion of the id of field in column, which
 *             needs to be accessed by the event handler.
 */
function buildIdWithMatchingOccurrence(qualifiedRefId, simpleId)
{
	var lastSeparator = qualifiedRefId.lastIndexOf(":");
	if (lastSeparator < 0)
		return simpleId;

	var idWithMatchingOccurrence = qualifiedRefId.substr(0, lastSeparator + 1) + simpleId;
	return idWithMatchingOccurrence;
}

/**
 * Build client id of a component in a table layout.
 * 
 * @param tableId Id of the table, in which the component is located.
 * @param columnId Table column corresponding to the component, whose 
 *                 id is being constructed.
 * @param occurrenceNbr String representation of table row index 
 */
function buildIdWithGivenOccurrence(tableId, columnId, occurrenceNbr)
{
	var fullId = tableId + ":" + occurrenceNbr + ":" + columnId;
	return fullId;
}

/**
   Determines the option in the radio group that
   is checked and returns that option.
**/
function getCheckedRadio(radioName)
{
    for (var i=0; i<radioName.length; i++) {
        if (radioName[i].checked == true)
            return radioName[i];
    }
    return null;
}

/**
   Show a page in a popup.
**/
function displayPopup(query)
{
	window.open(query, "WMA","LEFT=100,TOP=20,WIDTH=600,HEIGHT=650,STATUS,resizable,scrollbars");
}

function cancelPopup()
{
	window.close();
}

function disableAllElements()
{
    for (i = 0; i < document.mainform.elements.length; i++) {
        if (document.mainform.elements[i].type == "button"
          || document.mainform.elements[i].type == "submit") {
			// Method isElementToRemainEnabled in custom script may be used to prevent
			// an element from being disabled here.  This can be used to preserve
			// navigation between index and detail pages, even if all functionality
			// remains otherwise disabled.
			var isForcedEnabled = false;
			if (typeof(isElementToRemainEnabled) == "function")
				isForcedEnabled = isElementToRemainEnabled(document.mainform.elements[i]);
				
      		document.mainform.elements[i].disabled = !isForcedEnabled;
        }
        else if (document.mainform.elements[i].type == "radio") {
            document.mainform.elements[i].readOnly = true;
            document.mainform.elements[i].className = "radioDisabled";
		}
        else if (document.mainform.elements[i].type == "checkbox") {
            document.mainform.elements[i].readOnly = true;
            document.mainform.elements[i].onclick = function(){return false;};
            document.mainform.elements[i].className = "checkBoxDisabled";
		}
        else if (document.mainform.elements[i].type == "select-one") {
            document.mainform.elements[i].className = "textInputDisabled";
        }
        else {
            document.mainform.elements[i].readOnly = true;
            document.mainform.elements[i].className = "textInputDisabled";
        }
    }

	// Hide all Calendar control buttons
	jQuery(".ui-datepicker-trigger").css("visibility", "hidden");

	// common controls
    if (document.getElementById('submitbutton') != null)
		document.getElementById('submitbutton').disabled = true;
	if (document.getElementById('cancelbutton') != null)
		document.getElementById('cancelbutton').disabled = true;
	if (document.getElementById('overridebox') != null)
		document.getElementById("overridebox").disabled = true;
	if (document.getElementById('realtimebox') != null)
	    document.getElementById("realtimebox").disabled = true;
}

function onAjaxSubmit()
{
	top.wait();
}

function onAjaxComplete()
{
	jQuery(".textInput, .textInputDisabled").unbind("mouseenter mouseleave focus");
	jQuery(".ui-datepicker-trigger").attr("tabindex", -1);
	jQuery(".ui-state-focus").removeClass("ui-state-focus");
	stopWaiting();
}

function onAjaxSortComplete()
{
	if (typeof(onTableSortComplete) == "function")
		onTableSortComplete();
}

/**
 * Asynchronously indicate to the user a field corresponding to the provided control.
 * A reusable method is provided for such a simple task, in order to facilitate 
 * centralized management of functionality, which is prone to be being affected by 
 * differences between processing of the blur event in different browsers.
 */
function indicateField(control, isSelectRequested, isFocusRequested) 
{
	setTimeout(
		function(c, isSelect, isFocus) {
			if (isSelect)
				c.select();
			if (isFocus)
				c.focus();
		}, 1, control, isSelectRequested, isFocusRequested
	);
}

function autoSelectFirstRow(tableRowId, tableId) {
	var tableRow = jQuery(getById(tableRowId));
	tableRow.addClass("highlight");
	getById(tableId + "_SelectedRows").value = tableRow.attr("id");
	getById(tableId + "_SelectedRows").onchange();
}
