/* Modifications: ENH1247 */

function init()
{   
	//modifyOnClickSubmitEvent();
	//checkExtractDate();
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
		disableFields(true,true,true,false,false,false);
	}

}

/*function modifyOnClickSubmitEvent(){
	var submitButton = getById("submitbutton");
	
	if(!submitButton)
		return;
	submitButton.onclick = submitOnClick_Custom;
}*/

/*function submitOnClick_Custom(){
	var today = new Date();
	var extractDate = convertStringToDate(getById("nextExtractDate").value);

		if(today > extractDate){
			alert("Next Extract Date cannot be a past date");
    		return false;
		}
	getById('Submit').click();
	return true;
}*/
function checkExtractDate(){
	var today = new Date();
	var extractDate = convertStringToDate(getById("nextExtractDate").value);

		if(today > extractDate){
			alert("Next Extract Date cannot be a past date");
    		return false;
		}
	
}

function onSubmit(){
	checkExtractDate();
	disableFields(false, false, false, false, false, false);
}

function onDelete(){
	disableFields(false, false, false, false, false, false);
}

function disableFields(vendorId,extractType,courseId,vendorCourseId,extractFrequency,nextExtractDate)
{
	if(vendorId==true)
		disableField("vendorId",true)
	else
		disableField("vendorId",false)
    if (extractType==true)
		disableField("extractType",true)
	else
		disableField("extractType",false)
	if (courseId==true)
		disableField("courseId",true)
	else
		disableField("courseId",false)
	if (vendorCourseId==true)
		disableField("vendorCourseId",true)
	else
		disableField("vendorCourseId",false)
	if (extractFrequency==true)
		disableField("extractFrequencyCode",true)
	else
		disableField("extractFrequencyCode",false)
	if (nextExtractDate==true)
		disableField("nextExtractDate",true)
	else
		disableField("nextExtractDate",false)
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


