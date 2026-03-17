/* Modifications: PPLUSREL1301-1, PPREL14-236, PPLUS-667, PPLUS-1848 */

function isSetPayDateModalDialogRendered()
{
	var calenderDateDisplayMode = getById("calenderDateDisplayMode").value;
	return calenderDateDisplayMode == "A" 
	    || calenderDateDisplayMode == "U";
}

function displaySetPayDateModalDialog()
{

}

function prepareSetPayDateModalDialogControls()
{
	if (!isRowSelected("PayFrequencyTrxCalendarAppointedArea"))
	{	
		getById("cmdDateDelete").disabled = true;
		getById("cmdDateUpdate").disabled = true;
	}
	else
	{	
		if(getById("payFrequencyTrxFrequencyValue").value == 'C') {
			getById("cmdDateDelete").disabled = false;
			getById("cmdDateUpdate").disabled = false;
		} else {
			getById("cmdDateDelete").disabled = true;
			getById("cmdDateUpdate").disabled = true;
		}
	}
}
/**
 * A callback method invoked by Calender Date index table
 * when a row is selected or unselected.
 */
function onPayFrequencyTrxCalendarAppointedAreaRowSelection(a,  b)
{
	prepareSetPayDateModalDialogControls();
}

/**
 * A callback method invoked by Calender Date modal dialog when it is closed.
 */
function onSetPayDateModalDialogClose()
{
	prepareSetPayDateModalDialogControls();
}
		
/**
 * A callback method invoked by Calender Date modal dialog 
 * when its contents are submitted to the backing bean.
 */
function onSetPayDateModalDialogSubmit()
{
}

function initCustom()
{
	enableButton();
	prepareSetPayDateModalDialogControls();
}

function onSubmit(){
	enableOnClick();
}

function enableOnClick() {
	getById("payFrequencyTrxFrequencyCode").disabled = false;
	getById("payFrequencyTrxNextPayDate").disabled = false;
}

function onDelete(){

}

function disableButtons(cancel, del, sub)
{
	if(getById("cancelbutton")!=null) {getById("cancelbutton").disabled = cancel;}
	if(getById("deletebutton")!=null) {getById("deletebutton").disabled = del;}
	if(getById("submitbutton")!=null) {getById("submitbutton").disabled = sub;}
}

function enableButton()
{
	if(getById("operation")==null || getById("operation").value == "") {
		if(getById("payFrequencyTrxFrequencyCode")!=null){getById("payFrequencyTrxFrequencyCode").value=" ";getById("payFrequencyTrxFrequencyCode").disabled = true;}
		if(getById("payFrequencyTrxFrequencyValue")!=null){getById("payFrequencyTrxFrequencyValue").value=" ";getById("payFrequencyTrxFrequencyValue").disabled = true;}
		getById("payFrequencyTrxNextPayDate").value="";
		disableField("payFrequencyTrxNextPayDate", true);
		var calendarButton = getById("payFrequencyTrxNextPayDatePopupButton");
	    if (calendarButton != null)
	    	calendarButton.style.visibility = "hidden"; 
	}
	
	if(getById("fieldChangeInd")!=null && getById("fieldChangeInd").value == "true"){
		if(getById("operation")!=null && getById("operation").value == "UPDATE"){
			disableButtons(false,false,false);
			getById("payFrequencyTrxFrequencyCode").disabled = true;
			getById("payFrequencyTrxNextPayDate").disabled = true;
		}else{
			disableButtons(false,true,false);
		}	
	}else if(getById("operation")!=null && getById("operation").value == "UPDATE"){
		disableButtons(false,false,true);
		getById("payFrequencyTrxFrequencyCode").disabled = true;
		getById("payFrequencyTrxNextPayDate").disabled = true;
	}else{
		disableButtons(true,true,true);
	}
}
