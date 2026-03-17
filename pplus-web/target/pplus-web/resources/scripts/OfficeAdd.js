/* Modifications: ENH1372 */

function initCustom()
{
	disableButtons(true,true,true,true);
	attachZipHandlers("mainform:agencyCBZipPrefix");
	stateCountry();
	zipMandatory();
}

function disableButtons(cancel, del, sub, offIdChg)
{
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
	getById("officeIdChange").disabled = offIdChg;
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true")
		disableButtons(false,true,false,true);
	else
		disableButtons(true,true,true,true);
		
		stateCountry();
		zipMandatory();
}

function onSubmit(){
	return true;
}

function onVerify(){
	if(getById("agencyCBEffectiveDate").value=="")
		disableField("agencyCBEffmainform:agentTemplateZipPrefixectiveDate",true);
	if(getById("agencyCBAgencyName").value=="")
		disableField("agencyCBAgencyName",true);
	if(getById("agencyCBAddressLine1").value=="")
		disableField("agencyCBAddressLine1",true);
	if(getById("agencyCBCityCode").value=="")
		disableField("agencyCBCityCode",true);
	if(getById("agencyCBZipPrefix").value=="")
		disableField("agencyCBZipPrefix",true);	
}

function autoFillCityState(){
	var zipID = "mainform:agencyCBZipPrefix";
	var cityID = "mainform:agencyCBCityCode";
	var stateID = "mainform:agencyCBStateCode";
	if(getById("mainform:agencyCBCountryCode").value == "US"){
		fillStateCity(zipID, cityID, stateID);
	}
}

function stateCountry() {
	var co = document.getElementById("mainform:agencyCBCountryCode").value;
	var eS = document.getElementById("mainform:agencyCBStateCode").value;

	if (co == "US") {

		document.querySelector("#mainform\\:agencyCBStateCodeLabel").classList.add("textLabelRequired");
	}
	else {
		document.querySelector("#mainform\\:agencyCBStateCodeLabel").classList.remove("textLabelRequired");
	}

}

function zipMandatory() {
	var co = document.getElementById("mainform:agencyCBCountryCode").value;
	var zp = document.getElementById("mainform:agencyCBZipPrefix").value;
	
	    if(co == "US"){
	            
	    document.querySelector("#mainform\\:agencyCBZipPrefixLabel").classList.add("textLabelRequired");
	    }
	    else{
	        document.querySelector("#mainform\\:agencyCBZipPrefixLabel").classList.remove("textLabelRequired");
	    }
	
}
