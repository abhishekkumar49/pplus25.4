/* Modifications: T0180, T0190, ENH1284 */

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

function buildIdSuffix(id, idx)
{
	return id + "[" + idx + "]";
}

function cancelPopup()
{
	window.close();
}

function jq( myid ) {
    return "#" + myid.replace( /(:|\.|\[|\]|,)/g, "\\$1" );
}

function attachZipHandlers(zipID){
    zipID = jq(zipID);
	$(zipID).keypress(function(e) {
			if($(this).val().length == 5)
				return;
			// numeric data entry
			$(this).data("lookup", true);
	});
	$(zipID).blur(function(e) {
		if($(this).data("lookup")){
			autoFillCityState();
			$(this).removeData("lookup");
		}
	});
}

function isZipEntryValid(zipVal){
	if (zipVal.length > 0 && zipVal.length < 5) {
		alert("Zip code must be 5 positions.");
		return false;
	}
	var isValidZip = /(^\d{5}$)|(^\d{5}-\d{4}$)/.test(zipVal);
	if (!isValidZip) {
		alert("Zip code must be numeric.")
		return false;
	}
	return true;
}

function fillStateCity(zipID, cityID, stateID) {
	
	zipID = jq(zipID);
	var zip5 = $(zipID).val();
	if(!isZipEntryValid(zip5)){
		return;
	}
	
	console.log("in fillStateCity")
    //USPS server url
    var url = "https://secure.shippingapis.com/ShippingAPI.dll";

    //USPS user id
    var userId = "552CSC004894";
    
    cityID = jq(cityID);
    stateID = jq(stateID);

    var requestObj = {
        API: "CityStateLookup",
        XML: "<CityStateLookupRequest USERID=\"" + userId + "\"><ZipCode ID= \"0\"><Zip5>" + zip5 + "</Zip5></ZipCode></CityStateLookupRequest>"
    }

    $.ajax({
        url: url,
        data: requestObj,
        success: function(data, textStatus, XMLHttpRequest) {
            var xml = $(data);

            $(xml).find("ZipCode").each(function() {
                var zipCode = $(this);
                if ((zipCode.find("City").text()) != "") {
                	//$(zipID).css({'background-color' : ''});
                    $(cityID).val((zipCode.find("City").text()));
                    var i;
                    $(stateID + " option").each(function() {
                        var option = this;
                        if (option.value == zipCode.find("State").text()) {
                            $(stateID + " option[value='" + option.value + "']").prop('selected', true);
                            return false;
                        }
                    });
                } else if ((zipCode.find("Description").text()) != "") {
                	// error
                	//$(zipID).css({'background-color' : '#FF6347'});
                	alert("No City/State exists for Zip Code: "+zip5);
                }
            });
        },
        timeout: 4000,
        beforeSend: function(jqXHR, settings) {
            // RESET STATE and CITY
            $(stateID).val("");
            $(cityID).val("");
            // DISABLE STATE and CITY
            $(stateID).prop("disabled", "disabled");
            $(cityID).prop("disabled", "disabled");
        },
        complete: function(jqXHR, textStatus) {
            // enable the State and City fields
            $(stateID).prop("disabled", false);
            $(cityID).prop("disabled", false);
        }
    });
    
    // Override
    function onAjaxComplete()
    {
    	jQuery(".textInput, .textInputDisabled").unbind("mouseenter mouseleave focus");
    	jQuery(".ui-datepicker-trigger").attr("tabindex", -1);
    	jQuery(".ui-state-focus").removeClass("ui-state-focus");
    	activateFocusTracking();
    	stopWaiting();
    	onLoadMain();
    }
}
