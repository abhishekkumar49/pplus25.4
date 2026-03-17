function tabClicked(obj) {
	var quickFrame = getById('quickFrame');
	var blankFrame = document.getElementById('blankFrame');	
	var width = activeTabWidth > 23 ? activeTabWidth : 500;
	
	if (obj.getAttribute("state") == "in") {
		jQuery("#MainSplitter").trigger("unlock");
		
		closeActiveTab();
		
		activeTab = obj.id;
		
		obj.setAttribute("state", "out");
		obj.setAttribute("src", obj.getAttribute("outImg"));
		jQuery("#MainSplitter").trigger("resize", [ width ]);
		top.wait();
		jQuery(blankFrame).css("width", jQuery(quickFrame).css("width"))
		                  .css("height", jQuery(quickFrame).css("height"))
		                  .css("top", "0px").css("left", "23px");
		jQuery(quickFrame).css("top", "-50000px").css("left", "-50000px")
		                  .on("load",
							  function() { 
							      jQuery(quickFrame).css("top", "0px").css("left", "23px");
							      jQuery(blankFrame).css("top", "-50000px").css("left", "-50000px");
							      stopWaiting();
							  });
		quickFrame.src = getUrl(obj.getAttribute("page"));
	} else {
		jQuery("#MainSplitter").trigger("lock");
		
		activeTab = null;
		obj.setAttribute("state", "in");
		obj.setAttribute("src", obj.getAttribute("inImg"));
		jQuery("#MainSplitter").trigger("resize", [ 23 ]);
		quickFrame.src = "";
	}	
}

function closeActiveTab() {
	if (activeTab == null)
		return;
	
	var tab = getById(activeTab);
	tab.setAttribute("state", "in");
	tab.src = tab.getAttribute("inImg");
}

function closeAllQuickTabs() {
	
	
	var quickTabImages = getById('quickTabImages');
	
	if (quickTabImages) {
		activeTab = null;
		jQuery("#MainSplitter").trigger("lock");
		jQuery("#MainSplitter").trigger("resize", [ 23 ]);

		var children = quickTabImages.childNodes;
		for (i = 0; i < children.length; i++) {
			children[i].setAttribute("state", "in");
			children[i].src = children[i].getAttribute("inImg");
		}
	}
}

function getUrl(url)
{
	if (url.indexOf("?") == -1)
		return url + "?" + getTime();
	else
		return url + "&" + getTime();
}

/**
 * Will return an string which can be appended to
 * a URL. Its main purpose is to force the web browser to
 * reload the URL by making it unique.
 */
function getTime()
{
	var date = new Date();
	var time = "time="+date.getSeconds()+date.getMilliseconds();
	return time;
}

function saveQuickTabState()
{
	if (!top.quickFrameState || 
			!top.quickFrameState.document || 
			!top.quickFrameState.document.forms[0])
		return;

	var stateform = top.quickFrameState.document.forms[0];
	top.quickFrameState.document.getElementById("stateform:activeTab").value = (activeTab ? activeTab : "");
	top.quickFrameState.document.getElementById("stateform:width").value = activeTabWidth;
	stateform.submit();
}