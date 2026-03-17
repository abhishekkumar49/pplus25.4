/* Modifications: T0180, T0192, T0247 */

/**
 * This script supports a custom implementation of context menu, which can be
 * used with a tree control, and can reflect menu state specific to the selected
 * tree node. 
 * 
 * Limitations:
 *   1. At most one menu component is defined per tree.
 *   2. Menu model must be built dynamically in response to node selection; 
 *      this allows the menu to appear with different contents for different
 *      tree node types, as well as for different nodes of the same type
 *   3. Current implementation requires that the menu be named "mainform:contextMenu"
 */

var contextMenuEvent;
var contextMenuTimer;

function clearContextMenuTimeout() {
	clearTimeout(contextMenuTimer);
}

function hideContextMenu() {
	clearContextMenuTimeout();
	contextMenuTimer = setTimeout("clickHandler()", 600);
}

function storeEvent(event) {
	contextMenuEvent = event;
}

function clickHandler() {
	jQuery("#mainform\\:contextMenu").hide();
	jQuery(document).unbind("click", clickHandler);
}

/**
 * Show context menu and enable mechanisms to process events originating from it,
 * and to dismiss it if unused
 */
function showMenu() {
	if (contextMenuEvent) {
		jQuery("#mainform\\:contextMenu").css("position", "absolute")
										 .css("top", contextMenuEvent.pageY)
										 .css("left", contextMenuEvent.pageX);

		jQuery("#mainform\\:contextMenu").show(0, function() {
			jQuery(document).bind("click", clickHandler);
		});

		jQuery("#mainform\\:contextMenu").bind("mouseover", clearContextMenuTimeout)
										 .bind("mouseleave", hideContextMenu);
		contextMenuEvent = null;
	}

	return false;
}

/**
 * Bind the context menu display logic to the mouse right-click event 
 * (a.k.a. the context menu event)
 */
jQuery(document).on("contextmenu", "div.ui-treenode-content", function(e) {
	jQuery(document).unbind("click", clickHandler);
	storeEvent(e);
	jQuery(this).click();

	return false;
});

/**
 * Highlight the context menu item under the mouse cursor
 */
jQuery(document).on("mouseenter mouseleave", "a.ui-menuitem-link", function(e) {
	jQuery(this).toggleClass("ui-state-hover");
	return false;
});
