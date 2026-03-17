/* Modifications: T0190 */
function nameSearch()
{
	jQuery('#searchFloat').remove();
	
	var searchDiv = jQuery("<div/>")
		.attr('id', 'searchFloat')
		.css('height', '210px')
		.css('width', '240px')
		.css('position', 'absolute')
		.css('z-index', '10000');
	var searchFrame = jQuery("<iframe/>")
		.attr('id', 'searchFrame')
		.attr('src', context + '/pages/search/SimpleSearch.jsf')
		.css('height', '210px')
		.css('z-index', 10000);
	searchDiv.append(searchFrame);
	jQuery('body').append(searchDiv);

	positionSearchFloat();

	jQuery(document).bind("click", hideSearchFloat);
	jQuery(window).bind("resize", positionSearchFloat);

	return false;
}

function showTools()
{
	jQuery('#toolsFloat').remove();
	
	var toolsDiv = jQuery("<div/>")
		.attr('id', 'toolsFloat')
		.css('height', '180px')
		.css('width', '265px')
		.css('position', 'absolute')
		.css('z-index', '10000');
	var toolsFrame = jQuery("<iframe/>")
		.attr('id', 'toolsFrame')
		.attr('src', context + '/Tools.jsf')
		//.attr('frameborder', '0')
		.css('width', '100%')
		.css('height', '100%')
		.css('z-index', 10000);
	toolsDiv.append(toolsFrame);
	jQuery('body').append(toolsDiv);
	
	positionToolsFloat();

	jQuery(document).bind("click", hideToolsFloat);
	jQuery(window).bind("resize", positionToolsFloat);
	
	return false;
}

function positionSearchFloat()
{
	// Position relative to the Simple Search icon
	var referenceElement = document.getElementById("iconform:IconBar_SimpleSearch");

	// If clipping rectangle is used, coordinates must be offset by position
	// of the clipping rectangle (see style of searchFloat in IconBarRenderer);
	var x = 0;
	var y = 0;

	x += referenceElement.offsetLeft;
	y += referenceElement.offsetTop + referenceElement.offsetHeight;

	while (referenceElement.offsetParent != null) {
		referenceElement = referenceElement.offsetParent;
		x += referenceElement.offsetLeft;
		y += referenceElement.offsetTop;
	}

	jQuery('#searchFloat')
		.css('left', x)
		.css('top', y);
}

function hideSearchFloat(e)
{
	if (e && e.target.id == "iconform:IconBar_SimpleSearch")
		return;
	
	jQuery('#searchFloat').remove();

	jQuery(document).unbind("click", hideSearchFloat);
	jQuery(window).unbind("resize", positionSearchFloat);
}

function positionToolsFloat()
{
	// Position relative to the Tools icon
	var referenceElement = document.getElementById("iconform:IconBar_SimpleSearch");

	// If clipping rectangle is used, coordinates must be offset by position
	// of the clipping rectangle (see style of toolsFloat in IconBarRenderer);
	var x = 0;
	var y = 0;

	x += referenceElement.offsetLeft;
	y += referenceElement.offsetTop + referenceElement.offsetHeight;

	while (referenceElement.offsetParent != null) {
		referenceElement = referenceElement.offsetParent;
		x += referenceElement.offsetLeft;
		y += referenceElement.offsetTop;
	}

	jQuery('#toolsFloat')
		.css('left', x)
		.css('top', y);
}

function hideToolsFloat(e)
{
	if (e && e.target.id == "iconform:IconBar_Tools")
		return;
   
	jQuery('#toolsFloat').remove();

	jQuery(document).unbind("click", hideToolsFloat);
	jQuery(window).unbind("resize", positionToolsFloat);
}