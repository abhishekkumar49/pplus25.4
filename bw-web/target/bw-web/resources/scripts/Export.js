/* Modifications: T0180, PPLUS-345,ENH1346*/

var ACCORDION_PANEL_ID 	= "importExportPanel";

function initCustom() {
	
	disableSelectAll(true); 
	disableUpdate(true);
	if(ExportItemsClass_RowCount > 0){
		disableSelectAll(false); 
		disableExport();
		disableUpdate(false);
		disableKeyCheckbox();
	}
	disableExport();
	
	if(getById("classSelection")!= null && getById("classSelection").value == "") {
		 getById("search").disabled = true;
	}else{
		 getById("search").disabled = false;
	}
	 
}

function disableSelectAll(value){
	getById("selectAll").disabled = value;
}
function disableUpdate(value){
	getById("enableUpdate").disabled = value;
}
function disableKeyCheckbox(){
	var control = getById("mainform:ExportItemsClass:0:exportItemsClassInclude");
    if (control != null){
  	   	control.style.display = "none";
    }  
}
/**
 * Includes or Excludes all Instances based on whether the 
 * "Select All" check Box is checked or not
 */
function includeExcludeAll() {
	
	var check = getById("selectAll").checked;
	var dataTableElem = document.getElementById("mainform").getElementsByTagName('input');

	if(dataTableElem != undefined) {
		for (var i=0 ; i < dataTableElem.length ; i++) {
			if(dataTableElem[i].type == "checkbox") {
				if(dataTableElem[i].id != "mainform:ExportItemsClass:0:exportItemsClassInclude")
					dataTableElem[i].checked = check;
			}
		}
	}
}
/**
 * enable  DisaleUpdate based on whether the 
 * "enableUpdate" check Box is checked or not
 */
function enableDisableUpdate() {
	
	var check = getById("enableUpdate").checked;
	var dataTableElem = document.getElementById("mainform").getElementsByTagName('input');

	if(dataTableElem != undefined) {
		for (var i=0 ; i < dataTableElem.length ; i++) {
			if(dataTableElem[i].type == "checkbox") {
				if(dataTableElem[i].id != "mainform:ExportItemsClass:0:exportItemsClassInclude")
					dataTableElem[i].checked = check;
			}
		}
	}
}

/**
 * Invoked when the check box inside the 
 * DataTable is selected/unselected .
 * @param item
 */
function selectedChanged(item) {
	
	if(item != undefined && item.checked != undefined) {
		var checkBoxes = document.getElementById("mainform:ExportItemsClass").getElementsByTagName('input');
		if(item.checked == false) {
			getById("selectAll").checked = item.checked;
		} else {
			getById("selectAll").checked = isInstanceSelected(true);
		}
		
	}
}


function isInstanceSelected(checkSelectAll) {
	var checkBoxes = document.getElementById("mainform:ExportItemsClass").getElementsByTagName('input');
	for (var i=0 ; i < checkBoxes.length ; i++) {
		if(checkBoxes[i].type == "checkbox" && checkBoxes[i].checked == !checkSelectAll){
			checkSelectAll = !checkSelectAll;
			break;
		}
	}
	return checkSelectAll;
}

function newIdName_changed()
{
    if (getById("newId") == null || getById("newName") == null)
        return;
    var fieldValue1 = getById("newId").value;
    var fieldValue2 = getById("newName").value;
    var env = getById("importToEnvironment").value;
    var currId = getById("currentId");
    var classSelection = getById("classSelection");
    if(env == "sameexprts") {
	    if ( (fieldValue1 != "") && (fieldValue2 != "") && (currId.innerHTML != fieldValue1))
	    {
	    	enableExport();
	    } else {
	    	disableExport();
	    }
	 }
   if(env == "othr" && getById("fieldChangeInd").value == "true" && ExportItemsClass_RowCount > 0){
	   enableExport();
   }
 }

function disableExport(){
	 if (getById("exportBtn") != null) {
         getById("exportBtn").disabled = true;
          // Save the original class name.
         if (getById("exportBtn").enabledClassName == undefined)
         	   getById("exportBtn").enabledClassName = getById("exportBtn").className;
      }
}

function enableExport(){
	 var obj = getById("exportBtn");
	    if (obj != null) {
	       	obj.disabled = false;
	      	if (obj.enabledClassName != undefined)
     			obj.className = obj.enabledClassName;
     	}
}

function importToEnvironment_changed()
{
    if (getById("importToEnvironment") == null)
        return;
    var fieldValue = getById("importToEnvironment").value
    if (fieldValue == "othr")
    {
        var obj = getById("newId");
        if (obj != null) {
           obj.value = "";
           obj.disabled = true;
           // Save the original class name.
           if (obj.enabledClassName == undefined)
           	   obj.enabledClassName = obj.className;
           obj.className = 'textInputDisabled';
        }
        
        var obj = getById("newName");
        if (obj != null) {
           obj.value = "";
           obj.disabled = true;
           // Save the original class name.
           if (obj.enabledClassName == undefined)
           	   obj.enabledClassName = obj.className;
           obj.className = 'textInputDisabled';
        }
        if(getById("fieldChangeInd").value == "true" && ExportItemsClass_RowCount > 0)
        	enableExport();
    }
	else if (fieldValue == "sameexprts"){
		var obj = getById("newId");
        if (obj != null) {
            obj.disabled = false;
            if (obj.enabledClassName != undefined)
                obj.className = obj.enabledClassName;
        }
        var obj = getById("newName");
        if (obj != null) {
            obj.disabled = false;
            if (obj.enabledClassName != undefined)
                obj.className = obj.enabledClassName;
        }
       disableExport();
    } 
 
}

function onTabChange() {
	if(getById("fieldChangeInd").value=="false")
		return true;

	var conf = confirm("Do you want to Cancel your changes?")
	
	if(conf){
		getById("fieldChangeInd").value="false";
		 getById("search").disabled = true;
		
		//setTimeout('submitPanel()',10);
	}else {
		return false;
	}
}

/**
 * Override the Helper function, defined in the file common.js, which provides
 * the uniform access to DOM elements. If a secure proxy matching the given id
 * exists, the proxy is returned. Otherwise, the actual element is returned, or
 * null, if the element is not found.
 */
function getById(id) {
	
	if (getByExactId("_proxy_" + id) != null)
		return getByExactId("_proxy_" + id)
	else if (getByExactId("_proxy_" + ACCORDION_PANEL_ID + ":" + id) != null)
		return getByExactId("_proxy_" + ACCORDION_PANEL_ID + ":" + id)
	else if (getByExactId(id) != null)
		return getByExactId(id)
	else if (getByExactId(ACCORDION_PANEL_ID + ":" + id) != null)
		return getByExactId(ACCORDION_PANEL_ID + ":" + id)
}
