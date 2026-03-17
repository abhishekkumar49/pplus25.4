/* Modifications: ENH1281 */

function initCustom() {

	if (getById("operation") == null || trim(getById("operation").value) == "") {
		disableFields(true,true,true,true,true,true);
	} else if (getById("operation") != null && getById("operation").value == "Add") {
		disableFields(false, false, false, false,false,false);
	} else if (getById("operation") != null && getById("operation").value == "Remove") {
		disableFields(true,true,true,true,true,true);
	} else if (getById("operation") != null && getById("operation").value == "Update") {
		disableFields(false, false, false, false,false,false);
	} else if (getById("operation") != null && getById("operation").value == "Refresh") {
		disableFields(true,true,true,true,true,true);
	}
	// Replace the Style Class "textInput" of TextArea field "Coding" with "textInput_No_Text_Transform".
	getById("coding").className = "textInput_No_Text_Transform";
	getById("label").className = "textInput_No_Text_Transform";
	setStandardButtonState();
}	

function setStandardButtonState() {
	if (getById('Submit') == null)
		getById('submitbutton').disabled = true;
	else
		getById('submitbutton').disabled = false;
	
	if (getById('Cancel') == null)
		getById('cancelbutton').disabled = true;
	else
		getById('cancelbutton').disabled = false;
	
}
	
function disableFields(variable, varLabel, type, restype,flowType,description) {
	
	disableField("variable", variable);
	disableField("varLabel", varLabel);
	disableField("type", type);
	disableField("restype", restype);
	disableField("flowType",flowType);
	disableField("description",description);
}

function onFormulaCodingChange(codingObj, event) {
	if (codingObj != undefined && codingObj.name != "") {
		getById("codingChangedManually").value = "Y";
	}
	tabkeyHandler(event);
}

/**
If any field's value on the page has changed, show a
confirmation box.
**/
function confirmCancel()
{
	return true;
}


function tabkeyHandler(e) {
	var textareas = document.getElementsByTagName('textarea');
	if ( textareas ) {
	    for ( var i = 0; i < textareas.length; i++ ) {
	        textareas[i].addEventListener( 'keydown', function ( e ) {
	            if ( e.which != 9 ) return;

	            var start           = this.selectionStart;
	            var end             = this.selectionEnd;

	            this.value          = this.value.substr( 0, start ) + "\t" + this.value.substr( end );
	            this.selectionStart = this.selectionEnd = start + 1;

	            e.preventDefault();
	            return false;
	        });
	    }
	}
}

