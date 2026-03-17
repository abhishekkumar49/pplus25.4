function initCustom()
{
	if(getById("operationCommNum").value =="INQUIRY")
	{
		disableFields(true,true);	
		disableButtons(true,true,true);
	}
	
	if(getById("operationCommNum").value =="UPDATE")
	{
		
		disableFields(true,true);	
		disableButtons(false,true,true);
		
	}
	
}

function disableButtons(cancel, del, sub){
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true"){
		if(getById("communicationAction").value == "U" || getById("communicationAction").value == "A")
		{
			disableButtons(false,true,false);
		}
	}
}
function onSubmit(){
	if(getById("communicationAction").value == "D"){
	var termAnswer=confirm("Are you sure you want to delete this record");
	if(termAnswer)
		getById("confirm").value ="yes";
	else
		getById("confirm").value ="no";
	}
	disableFields(false,false);
}

function onDelete(){
	disableFields( false,false);
}

function disableFields(type,num)
{
	disableField("agentPersonalClientCentricDataCommunicationType",type);
	disableField("agentPersonalClientCentricDataCommunicationNum",num);
}

function onCancel()
{
	disableFields(true,true);	
}

function  onChangeAction()
{
	if(getById("communicationAction").value == "A")
	{
		disableButtons(false,true,false);
		disableFields(false,false);
	}
	if(getById("communicationAction").value == "D")
	{
		disableButtons(false,true,false);
		disableFields(true,true);
	}
	if(getById("communicationAction").value == "U")
	{
		if (!isRowSelected('AgentPersonalClientCentricData')) {
			disableButtons(false,true,true);
			disableFields(true,true);
			getById("fieldChangeInd").value = "false"
		}
		else
		{
		disableButtons(false,true,false);
		disableFields(true,false);
		}
	}
}

