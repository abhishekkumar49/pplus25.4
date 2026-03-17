/* Modifications: ENH1045, ENH1092, WMA-1396, ENH1132B, WMA-1616, T0180, T0192, WMA-2104, ENH1220, WMA-2175, ENH1272, T0217, */
/*                T0221, WMA-2849, T0263, T0261 */
/**
 * Call this to show progress before submitting to the server.
 * @param parentElement
 *            If provided, must be a jQuery wrapper of a DOM element. If not
 *            specified, the wait element will be attached to the element with
 *            id of "content".
 */
function wait(parentElement)
{
	jQuery('<img src="'+ context + '/resources/images/common/wait.gif" id="waitImg">')
		.on("load", function() {	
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

			jQuery(".vsplitbar").css("z-index", "1");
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
	jQuery(".vsplitbar").css("z-index", "9000");
}

/**
   Used for shortcuts to scroll within the content div.
**/
function scrollContent(anchor)
{
	var obj = jQuery('a[name="' + anchor + '"]');
	if (obj.length > 0) {
		obj = obj[0];
		var cd = getById("content");
		var scrollPos = obj.offsetTop - 20;
		if (scrollPos < 0)
			scrollPos = 0;
		cd.scrollTop = scrollPos;
	}
}

/**
   Called to manage a dynamic tabs.
**/
function dynamicNavigationHandler(id)
{
	hide();
	if (typeof(closeAllQuickTabs) === 'function')
		closeAllQuickTabs();

	var selectedId = getById("selectedNavItem");
	selectedId.value = id;

	var navControl = getById("hiddenNavLink");
	navControl.click();
}
var menuTimer = 0;
function showTabMenu(id)
{
	clearMenuTimeout();
	menuTimer = setTimeout("show('" + id + "')", 350);
}

function show(id)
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

	while (tab.offsetParent != null) {
		tab = tab.offsetParent;
		x += tab.offsetLeft;
		y += tab.offsetTop;
	}
	menuDiv.style.left = x + 'px';
    menuDiv.style.top = y + 'px';
	
	document.body.appendChild(menuDiv);

	jQuery(menuDiv)
		.bind('mouseover', clearMenuTimeout)
		.bind('mouseleave', hideTabMenu);
}

function clearMenuTimeout()
{
	clearTimeout(menuTimer);
}

function hide()
{
	clearMenuTimeout();
	
	jQuery("#menu").remove();
}

function hideTabMenu(e)
{
	clearMenuTimeout();
	menuTimer = setTimeout("hide()", 600);
}

/**
   Used to set the field change indicator hidden field.  This
   indicator is used to determine whether any field has changed
   on the page.
**/
function setFieldChange(val)
{
	var fieldChangeInd = getById("fieldChangeInd");
	if (fieldChangeInd != null)
		fieldChangeInd.value = val;
}

/**
   If any field's value on the page has changed, show a
   confirmation box.
**/
function confirmCancel()
{
	var fieldChangeInd = getById("fieldChangeInd");
	if (fieldChangeInd == null)
		return true;
	
    if (fieldChangeInd.value == "false")
        return true;
    else
        return confirm("Are you sure you want to cancel your changes?");
}

function SecureComponentProxy(disabled) {
	this.disabled = disabled;
	this.focus = function(){};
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
	var widget = PrimeFaces.widgets[getIdRoot(id) + "_DateWidget"];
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
		jQuery(widget.jqId + " button").css("visibility", "visible")
									   .attr("tabindex", -1);
	}
}

function clearDate(id) {
	var widget = PrimeFaces.widgets[id + "_DateWidget"];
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
 * Build client id of a component in a table layout. The new id will match
 * <code>qualifiedId</code>, but will be augmented with value of occurrence
 * number.
 * 
 * @param qualifiedId -
 *            component id, whose occurrence number is to be changed to
 *            <code>newOccurrence</code>.
 * @param occurrence -
 *            new value of occurrence number, which is to be applied to
 *            <code>qualifiedId</code>.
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
 * Build id of a Calendar component widget for a date field, whose lowest-level
 * id is provided by simpleId. The new id occurrence number matching that in
 * qualifiedRefId.
 * <p>
 * This method is intended to be invoked when an event is triggered by a
 * component in a table layout, whose id matches qualifiedRefId, and the event
 * handling method needs to access a field in another column of the same table
 * row.
 * 
 * @param id -
 *            Fully qualified id of the component, which has fired the event,
 *            for example (for example
 *            mainform:ExchangeOfInsuredRiderBenifitInfo:0:exchangeOfInsuredExchangeOfInsuredRiderBenifitInfoSpecialClassCeaseDateInputDate).
 * @param simpleId -
 *            the lowest-level portion of the id of field in column, which needs
 *            to be accessed by the event handler.
 */
function buildDateWidgetIdWithMatchingOccurrence(qualifiedRefId, simpleId)
{
	var occurrenceNbrComponents = (/:[0-9]+:/g).exec(qualifiedRefId);
	if (!occurrenceNbrComponents || !occurrenceNbrComponents.length)
		return simpleId;

	var occurrenceNbr = occurrenceNbrComponents[0].replace(/:/g, "");
	return simpleId + "_" + occurrenceNbr;
}

/**
 * Build id of a Calendar component widget for a date field 
 * in a table layout.
 * 
 * @param columnId Table column corresponding to the component, whose 
 *                 widget id is being constructed.
 * @param occurrenceNbr String representation of table row index 
 */
function buildDateWidgetIdWithGivenOccurrence(columnId, occurrenceNbr)
{
	var fullId = columnId + "_" + occurrenceNbr;
	return fullId;
}

function getCheckedRadioByName(name)
{
	var radioOptions = document.getElementsByName(name);
	
	// if no options found, try prepending the form name
	if (radioOptions == null || radioOptions.length == 0)
		radioOptions = document.getElementsByName("mainform:" + name);
	
	if (radioOptions) {
		for (var i = 0; i < radioOptions.length; i++) {
	        if (radioOptions[i].tagName == "INPUT" && radioOptions[i].checked)
	            return radioOptions[i];
	    }
	}
		
	return null;
}
 
/**
   Determines the option in the radio group that
   is checked and returns that option.
**/
function getCheckedRadio(radioName)
{	
	if (radioName) {
    for (var i=0; i<radioName.length; i++) {
	        if (radioName[i].tagName == "INPUT" && radioName[i].checked)
            return radioName[i];
    }
	}
	
    return null;
}

/**
 * @param isPageFullyDisabled
 *        When value of this parameter is a boolean <code>true</code>, 
 *        value of the hidden element <code>isAllDisabled</code>, if 
 *        it exists, will be set to <code>true</code>. If any other value 
 *        is supplied, or the parameter is omitted, value of 
 *        <code>isAllDisabled</code> will be set to <code>false</code>.   
 */
function disableAllElements(isPageFullyDisabled)
{
	jQuery("form").each(function() {
		if (this.id == "mainform" || this.id.match(/^.*ModalDialogForm$/))
			disableFormElements(this);
	});

	// Hide all Calendar control buttons
	jQuery(".ui-datepicker-trigger").css("visibility", "hidden");

	// common controls
    if (getById('submitbutton') != null)
    	getById('submitbutton').disabled = true;
    if (getById('finishbutton') != null)
		getById('finishbutton').disabled = true;
	if (getById('overridebox') != null)
		getById("overridebox").disabled = true;
	if (getById('realtimeselect') != null)
		getById("realtimeselect").disabled = true;

	if (getById("isAllDisabled") != null)
		getById("isAllDisabled").value = new Boolean(isPageFullyDisabled);
}

function disableFormElements(form) 
{
    for (i = 0; i < form.elements.length; i++)
    {
    	var element = form.elements[i];

        if (element.type == "radio"
          || element.type == "button"
          || element.type == "submit")
        {
			// Method isElementToRemainEnabled in custom script may be used to prevent
			// an element from being disabled here.  This can be used to preserve
			// navigation between index and detail pages, even if all functionality
			// remains otherwise disabled.
			var isForcedEnabled = false;

			var elementId = element.id;
			if (elementId) {
				if (elementId == "mainform:cmdReturnToDataCollect" 
				 || elementId == "mainform:cmdReturnToRevolvingError"
				 || elementId == "mainform:cmdReturnToMultiTrx"
				 || elementId == "mainform:cmdReturnToPttPendingTransactions"
				 || elementId == "mainform:hiddenWizardLink"
				 || elementId == "mainform:Previous"
				 || elementId == "mainform:Next"
				 || elementId == "previousbutton"
				 || elementId == "nextbutton"
				 || elementId.match(/^.*ModalDialogCancel$/))
					isForcedEnabled = true;
			}
			if (typeof(isElementToRemainEnabled) == "function")
				isForcedEnabled = isElementToRemainEnabled(element);
				
			if (!isWizardCommonControl(element)
			 && !jQuery(element).hasClass("ui-datepicker-trigger"))
           		element.disabled = !isForcedEnabled;
        }
        else if (element.type == "checkbox") {
            element.readOnly = true;
            element.onclick = function(){return false;};
            element.className = "checkBoxDisabled";
		}
        else if (element.type == "select-one") {
            element.onchange = function(){return false;};
            element.className = "textInputDisabled";
        }
        else {
            element.readOnly = true;
            element.className = "textInputDisabled";
        }
    }
}
 
function enableAllElements()
{
	// Show all Calendar control buttons
	jQuery(".ui-datepicker-trigger").css("visibility", "visible");

	jQuery("form").each(function() {
		if (this.id == "mainform" || this.id.match(/^.*ModalDialogForm$/))
			enableFormElements(this);
	});
}

function enableFormElements(form) 
{
    for (i = 0; i < form.elements.length; i++) {
    	var element = form.elements[i];

        if (element.type == "radio"
          || element.type == "button"
          || element.type == "submit") {
           		element.disabled = false;
        }
        else if (element.type == "checkbox") {
            element.readOnly = false;
            element.onclick = function(){return false;};
            element.className = "checkBoxEnabled";
		}
        else if (element.type == "select-one") {
            element.className = "textInputEnabled";
        }
        else {
            element.readOnly = false;
            element.className = "textInputEnabled";
        }
    }
}

function isWizardCommonControl(elem)
{
	if (!elem.id)
		return false;

	return elem.id == "nextbutton" ||
		   elem.id == "previousbutton" ||
		   elem.id == "wizardcancelbutton" || 
		   elem.id == "mainform:Next" ||
		   elem.id == "mainform:Previous" ||
		   elem.id == "mainform:Cancel";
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
	activateFocusTracking();
	stopWaiting();
}

function onAjaxSortComplete()
{
	if (typeof(onTableSortComplete) == "function")
		onTableSortComplete();
}

function activateFocusTracking()
{
	jQuery("form").each(function() {
		var formSelector = "#" + jQuery(this).attr("id");
		var focusOwner = jQuery(formSelector + "\\:focusOwner");
		if (focusOwner && focusOwner.val())
			jQuery("#" + focusOwner.val().replace(/:/gi, "\\:")).focus();

		jQuery(formSelector + " input:not([type=submit],[type=button],[type=image])," + formSelector + " textarea," + formSelector + " select").focus(
			function(event) {
				var target = event.target;
				var form = target.form; 
				if (form)
					jQuery("#" + form.id + "\\:focusOwner").val(target.id);
			}
		);
	});

	setTimeout(showMessagesIfAnyFound, 1);
}

function showMessagesIfAnyFound()
{
	// If at least one message is displayed, scroll the content panel
	// to ensure, that the messages are visible
	//
	var messageLines = jQuery("#content #errorMessages td");
	if (messageLines
	 && messageLines.length > 0
	 && messageLines[0].textContent
	 && messageLines[0].textContent.trim() !== "")
	{
		var contentPanel = jQuery("#content")[0]; 
		if (contentPanel) {
			contentPanel.scrollTop = 0;
			contentPanel.scrollLeft = 0;
		}
	}
}

function blinkIcons()
{
	var blinkController = {
		isIndefinite : false,
		blinkCount : 0,
		blinkInterval : 500
	};

	blinkController.isIndefinite = jQuery(".blink").length > 0;
	window.blinkController = blinkController;

	var blinkFunction = function() { 
		var blinkController = window.blinkController; 
		if (blinkController.blinkCount++ >= 22 && !blinkController.isIndefinite)
			return;

		var selector = (blinkController.blinkCount >= 22) ? ".blink" : ".blinkInit, .blink";
		jQuery(selector).css("opacity", blinkController.blinkCount % 2);
		setTimeout(blinkFunction, blinkController.blinkInterval);
	}

	setTimeout(blinkFunction, blinkController.blinkInterval);
}

function onCommandLinkClick(isQuickView) {
	if (isQuickView) {
		document.mainform.target = "_top";
		window.top.closeAllQuickTabs();
	}
	window.top.wait();
	return true;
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

function toArrayOfProperties(args)
{
	var properties = [];
	if (args) {
		var propertyNames = Object.getOwnPropertyNames(args);
		for (var i in propertyNames) {
			var name = propertyNames[i];
			var value = args[name];
			if (value !== null)
				properties.push({"name": name, "value": value});
		}
	}
	return properties;
}
