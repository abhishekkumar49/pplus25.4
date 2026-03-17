/* Modifications: ENH1247, PPLUS-319 */

function init()
{   
	
	if(getById("operation").value =="INQUIRY"){
        disableButtons(true,true,true,true);
        disableFields(true,true,true,true,true,true);	
	}
	else if(getById("operation").value =="ADD"){
		disableButtons(true,true,true,true);
		disableFields(false, false, false, false, false,false);
	}
	else if(getById("operation").value =="UPDATE"){
		disableButtons(false,false,true,false);		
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
		disableField("producerOnBoardingRecordRequestType",true)
	else
		disableField("producerOnBoardingRecordRequestType",false)
    if (requestStatus==true)
		disableField("producerOnBoardingRecordRequestStatus",true)
	else
		disableField("producerOnBoardingRecordRequestStatus",false)
	if (results==true)
		disableField("producerOnBoardingRecordResults",true)
	else
		disableField("producerOnBoardingRecordResults",false)
	if (submitDate==true)
		disableField("producerOnBoardingRecordSubmitDate",true)
	else
		disableField("producerOnBoardingRecordSubmitDate",false)
	if (completionDate==true)
		disableField("producerOnBoardingRecordCompletionDate",true)
	else
		disableField("producerOnBoardingRecordCompletionDate",false)
	if (vendor==true)
		disableField("producerOnBoardingRecordVendor",true)
	else
		disableField("producerOnBoardingRecordVendor",false)
		
	
}

function disableButtons(cancel, del, sub, exp){
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
	getById("export").disabled = exp;
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true"){		
		if(getById("operation").value == "UPDATE"){
			disableButtons(false,false,false,true);
		}else{
			disableButtons(false,true,false,true);
		}	
	}
}


