/* Modifications: ENH1372 */

function initCustom()
{
	disableStandardButtons(true, true, true);
	attachZipHandlers("mainform:agentTemplateZipPrefix");
	stateCountry();
	zipMandatory();
}

function enableButtons()
{ 
	if(getById("fieldChangeInd")!= null && getById("fieldChangeInd").value == "true"){
		disableStandardButtons(false, true, false);
	}
		stateCountry();
		zipMandatory();
}

function disableStandardButtons(sub, del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}

function onSubmit(){

}
function autoFillCityState(){
	var zipID = "mainform:agentTemplateZipPrefix";
	var cityID = "mainform:agentTemplateCityCode";
	var stateID = "mainform:agentTemplateStateCode";
	if(getById("mainform:agentTemplateCountryCode").value == "US"){
		fillStateCity(zipID, cityID, stateID);
	}
}

function stateCountry() {
	var co = document.getElementById("mainform:agentTemplateCountryCode").value;
	var eS = document.getElementById("mainform:agentTemplateStateCode").value;

	if (co == "US") {

		document.querySelector("#mainform\\:agentTemplateStateCodeLabel").classList.add("textLabelRequired");
	}
	else {
		document.querySelector("#mainform\\:agentTemplateStateCodeLabel").classList.remove("textLabelRequired");
	}

}

function zipMandatory() {
	var co = document.getElementById("mainform:agentTemplateCountryCode").value;
	var zp = document.getElementById("mainform:agentTemplateZipPrefix").value;
	
	    if(co == "US"){
	            
	    document.querySelector("#mainform\\:agentTemplateZipPrefixLabel").classList.add("textLabelRequired");
	    }
	    else{
	        document.querySelector("#mainform\\:agentTemplateZipPrefixLabel").classList.remove("textLabelRequired");
	    }
	
	}