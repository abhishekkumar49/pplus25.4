/* Modifications: T0180 */

var ACCORDION_PANEL_ID 	= "producerEarningsPanel";

function initCustom()
{
	if(getById("operation").value == "init")
	{	
		getById("showEarnings").disabled = true ;
		getById("showEarningsIndex").disabled = true ;
		disableStandardButtons(true, true, true);
	}
	
	disablePeriodEndDates()
	disableEarningsIndexPeriodEndDates()
	
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true")
		disableStandardButtons(true, true, false)
	else
		disableStandardButtons(true, true, true)
}

function businessCodeInd_Changed(obj)
{
    getById("showEarnings").disabled = checkRadioButtons();	
    	
    var fieldValue = obj.value;
    
    if(!(fieldValue == "A" || fieldValue == "B")){
    	if(trim(getById("businessCode").value) != ""){
        	disableField("businessCode" , false);
        } else {
        	disableField("businessCode" , true);
        }
    	return;
    }
    
    if (fieldValue == "B"){
		disableField("businessCode" , false);
    } else {
		disableField("businessCode" , true);
		getById("businessCode").value = "";
      } 
	
	enableButton();
}

function earningsIndexBusinessCodeInd_Changed(obj)
{
    getById("showEarningsIndex").disabled = checkEarningsIndexRadioButtons();	
    	
    var fieldValue = obj.value;
    
    if(!(fieldValue == "A" || fieldValue == "B")){
    	if(trim(getById("earningIndexBusinessCode").value) != ""){
        	disableField("earningIndexBusinessCode" , false);
        } else {
        	disableField("earningIndexBusinessCode" , true);
        }
    	return;
    }
    
    if (fieldValue == "B"){
		disableField("earningIndexBusinessCode" , false);
    } else {
		disableField("earningIndexBusinessCode" , true);
		getById("earningIndexBusinessCode").value = "";
    }
	
	enableButton();
}

function earningPeriod_Changed(obj)
{
    if (getById("earningPeriod").value == null)
    {
    	return;
    }
    
    getById("showEarnings").disabled = checkRadioButtons();	
    
	enableButton();
}

function earningsIndexEarningPeriod_Changed()
{
    if (getById("earningIndexPeriodInd").value == null)
    {
    	return;
    }
    
    getById("showEarningsIndex").disabled = checkEarningsIndexRadioButtons();	
    
	enableButton();
}

function checkRadioButtons(){
    var bussCodeIndChecked = getCheckedRadioInAccPanelByName("businessCodeInd");
    if(bussCodeIndChecked!=null){
    	var earnedPrdIndChecked = getById("earningPeriod").value;
    	if(earnedPrdIndChecked!=null)
    		return false;
    }
    return true;
}

function checkEarningsIndexRadioButtons(){
    var bussCodeIndChecked = getCheckedRadioInAccPanelByName("earningIndexBusinessCodeInd");
    if(bussCodeIndChecked!=null){
    	var earnedPrdIndChecked = getById("earningIndexPeriodInd").value;
    	if(earnedPrdIndChecked!=null)
    		return false;
    }
    return true;
}

function disableStandardButtons(sub , del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}

function disablePeriodEndDates()
{
	disableField("earningsEndDate" , true);
}

function disableEarningsIndexPeriodEndDates()
{
	disableField("earningsIndexEndDate" , true);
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

function getCheckedRadioInAccPanelByName(name) {
	return getCheckedRadioByName(ACCORDION_PANEL_ID + ":" + name);
}