

function initCustom()
{
	if(getById("operation").value =="ADD"){
		disableButtons(false,true,true);
		disableFields(false, false);
		
	}
	
	else if(getById("operation").value =="UPDATE"){
		disableButtons(false,false,true);		
		disableFields(true, false);
		
	}
	
	else if(getById("operation").value =="INQUIRY"){
		disableFields(true, true);
		disableButtons(true,true,true);
		disableField("notepadNoteSeverity", true);
		disableField("notepadEndDate", true);
		disableField("notepadBeginDate", true);
		disableField("notepadNoteResolution", true);
		
	}
	disableField("notepadDistTableId", true);
	
	if(getById("notesOrigin").value=="P")
		noteFromPortal = "Y";
	else noteFromPortal="";
	
	
}

function onNotepadMainNotepadAreaRowSelection(tableRow, isSelected)
{	
	if(isSelected){
		getById("operation").value = "UPDATE";
	}	
	else{
		getById("operation").value = "INQUIRY";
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
	if(getById("fieldChangeInd").value == "true"){
		if(getById("operation").value == "UPDATE"){
			disableButtons(false,false,false);
		}else{
			disableButtons(false,true,false);
		}	
		
		if(getById("notepadNoteType").value=="DIST")
			disableField("notepadDistTableId", false);
			
		else
			disableField("notepadDistTableId", true);
			
	}
}

function disableFields(nType, nData)
{
	disableField("notepadNoteType", nType);
	disableField("notepadData", nData);
}

function onSubmit(){
	disableFields(false, false); 
}

function onDelete(){
	disableFields(false, false); 
}

function onAdd()
{
	return true;
}
function dateChanged()
{
	/*if(getById("operation").value =="INQUIRY")
	{
	}
	else
	getById("submitbutton").disabled = false;*/
	if(getById("fieldChangeInd").value == "true"){
		
		disableButtons(false, true, false);
	}
	
}

