function initCustom(){
	if(getById("communicationAction").value == " ")
	{
		disableButtons(true,true,true);
		disableFields(true);
	}
	if(getById("communicationAction").value == "1")//add
	{
		disableButtons(false,true,false);
		disableFields(false);
	}
	if(getById("communicationAction").value == "3")//delete
	{
		disableFields(true);
		disableButtons(false,true,false);
	}
	if(getById("communicationAction").value == "2")//update
	{
		disableButtons(false,true,false);
		disableFields(false);
		disableField("addressType",true);
	}
		
}

function onAddressMainAgentAddressRowSelection(tableRow, isSelected)
{	
	disableFields(false)
}

function disableButtons(cancel, del, sub){
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true"){
		if(getById("communicationAction").value == "2" || getById("communicationAction").value == "1")
		{
			disableButtons(false,true,false);
		}
	}
}

function onSubmit(){
	if(getById("communicationAction").value == "3"){
		var termAnswer=confirm("Are you sure you want to delete this record");
		if(termAnswer)
			getById("confirm").value ="yes";
		else
			getById("confirm").value ="no";
		}
	disableFields(false);
}

function onDelete(){
	disableFields( false);
}

function disableFields(addressDetail)
{
	disableField("addressType",addressDetail);
	disableField("addressLine1",addressDetail);
	disableField("addressLine2",addressDetail);
	disableField("addressLine3",addressDetail);
	disableField("addressLine4",addressDetail);
	disableField("cityCode",addressDetail);
	disableField("stateCode",addressDetail);
	disableField("countryCode",addressDetail);
	disableField("zipPrefix",addressDetail);
	disableField("zipSuffix",addressDetail);
}


function onCancel(){
	disableFields(true);
	
}

function  onChangeAction()
{
	if(getById("communicationAction").value == " ")
	{
		disableButtons(true,true,true);
		disableFields(true);
	}
	if(getById("communicationAction").value == "1")
	{
		disableButtons(false,true,false);
		disableFields(false);
	}
	if(getById("communicationAction").value == "3")
	{
		disableFields(true);
		disableButtons(false,true,false);
	}
	if(getById("communicationAction").value == "2")
	{
		disableButtons(false,true,false);
		disableFields(false);
		disableField("addressType",true);
	}
}




