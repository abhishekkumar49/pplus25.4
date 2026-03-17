function initCustom()
{
	if(getById("operation").value =="ADD"){
		disableButtons(false,true,true);
		
		disableField("notepadNoteType",false);
		disableField("notepadTextArea",false);
	}else if(getById("operation").value =="UPDATE"){
		disableButtons(false,false,true);		
		
		disableField("notepadNoteType",true);
		disableField("notepadTextArea",false);
	}else if(getById("operation").value =="INQUIRY"){
		
		disableField("notepadNoteType",true);
		disableField("notepadTextArea",true);
		disableField("notepadNoteSeverity",true);
		disableField("notepadBeginDate",true);
		disableField("notepadNoteResolution",true);
		disableField("notepadEndDate",true);
		
		disableButtons(false,false,false);
	}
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
	}
}

function disableFields(nType, nData)
{
	disableField("notepadNoteType", nType);
	disableField("notepadTextArea", nData);
}

function onSubmit(){
	
	disableField("notepadNoteType",false);
	disableField("notepadTextArea",false);
}

function onDelete(){

	disableField("notepadNoteType",false);
	disableField("notepadTextArea",false);
}

function onAdd()
{
	return true;
}