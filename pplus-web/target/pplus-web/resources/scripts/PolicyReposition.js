/* Modifications: PPLUSDEV-5875, PPLUSDEV-6441 */
function initCustom()
{
	var pageState = getById("operation").value
	getById("processAs").disabled = true;
	if(pageState == "DELETE/UPDATE")
	{
		disableButtons(true, false, true);
		disableFields(false, false, false, false);
		getById("processAs").disabled = true;
	}
	if(pageState == "ADD")
	{
		disableButtons(true, true, true);
		disableFields(false, false, false, false);
		getById("processAs").disabled = true;
		enableButton()	
	}
}

function disableButtons(cancel, del, sub)
{
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function enableButton()
{
	var pageState = getById("operation").value
	
	if(getById("fieldChangeInd").value == "true"){
		if(pageState == "DELETE/UPDATE")
		{
			disableButtons(false,false,false);
			getById("processAs").disabled = false;
		}
		else if(pageState == "ADD")
		{
			disableButtons(false,true,false);
			getById("processAs").disabled = false;
		}	
	}
}

function disableFields(effDte, proDate, restrictionCode, reasonMsg)
{
	getById("repositionTrxEffectiveDate").disabled = effDte;
	getById("repositionTrxRepositionTrxTransactionInformationProcessDate").disabled = proDate;
	getById("restrictionCode").disabled = restrictionCode;
	getById("repositionTrxRepositionTrxTransactionInformationReasonMsg").disabled = reasonMsg;
	
}

function onSubmit(){
	disableFields(false, false, false, false);
}

function onDelete(){
	disableFields(false, false, false, false);
}
