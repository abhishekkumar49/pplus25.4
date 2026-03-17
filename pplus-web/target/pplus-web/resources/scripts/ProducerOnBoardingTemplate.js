/* Modifications: ENH1247 */

function init()
{   
	getById("export").disabled = true;
	if(getById("operation").value =="INQUIRY"){
        disableButtons(true,true,true);
        disableFields(true,true,true,true,true,true);	
	}
	else if(getById("operation").value =="ADD"){
		disableButtons(true,true,true);
		disableFields(false, false, false, false, false,false);
	}
	else if(getById("operation").value =="UPDATE"){
		disableButtons(false,false,true);		
		disableFields(true,false,false,false,false,false);
	}

}

function onSubmit(){
	disableFields(false, false, false, false, false, false);
}

function onDelete(){
	disableFields(false, false, false, false, false, false);
}

function disableFields(requestType,requestStatus,results,submitDate,completionDate,vendor)
{
	if(requestType==true)
		disableField("producerOnBoardingTemplateRecordRequestType",true)
	else
		disableField("producerOnBoardingTemplateRecordRequestType",false)
    if (requestStatus==true)
		disableField("producerOnBoardingTemplateRecordRequestStatus",true)
	else
		disableField("producerOnBoardingTemplateRecordRequestStatus",false)
	if (results==true)
		disableField("producerOnBoardingTemplateRecordResults",true)
	else
		disableField("producerOnBoardingTemplateRecordResults",false)
	if (submitDate==true)
		disableField("producerOnBoardingTemplateRecordBgcSubmitDate",true)
	else
		disableField("producerOnBoardingTemplateRecordBgcSubmitDate",false)
	if (completionDate==true)
		disableField("producerOnBoardingTemplateRecordBgcCompletionDate",true)
	else
		disableField("producerOnBoardingTemplateRecordBgcCompletionDate",false)
	if (vendor==true)
		disableField("producerOnBoardingTemplateRecordVendor",true)
	else
		disableField("producerOnBoardingTemplateRecordVendor",false)
		
	
}

function disableButtons(cancel, del, sub){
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


