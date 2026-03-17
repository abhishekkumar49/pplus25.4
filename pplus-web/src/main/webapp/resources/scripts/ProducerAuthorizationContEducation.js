

//ENH1248 changes
function init()
{
	getById("add").className = "buttonBig";
	 disablefields(true,true,true,true,true,true,true,true,true,true);
	 if(getById("operation").value =="ADD"){
		 disableStandardButtons(false,true,false);
		disablefields(false, false,false,false,false,false,false,false,false,true);
	 }else if(getById("operation").value =="UPDATE"){
		 disableStandardButtons(false,false,false);		
			disablefields(true,true,false,true,false,false,false,false,false,false);
	 }else if(getById("operation").value =="INQUIRY"){
		 disablefields(true, true,true,true,true,true,true,true,true,true);
		 disableStandardButtons(true,true,true);
		}
}

function disableStandardButtons(sub , del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}

function disablefields(stateCode,productTraining,courseHours,effDate,termDate,regStatus,compDate,submitDate,userId,exportBtn)
{
	disableField("producerContEducationSegmentStateCode", stateCode);
	disableField("producerContEducationSegmentProductTraining", productTraining);
	disableField("producerContEducationSegmentCourseHours", courseHours);
	disableField("producerContEducationSegmentCeuEffectiveDate", effDate);
	disableField("producerContEducationSegmentCeuExpirationDate", termDate);
	disableField("producerContEducationSegmentRegistrationStatus", regStatus);
	disableField("producerContEducationSegmentCourseCompletionDate", compDate);
	disableField("producerContEducationSegmentRegistrationSubmitDate", submitDate);
	disableField("producerContEducationSegmentUserId", userId);
	getById("export").disabled = exportBtn ;
}

function onSubmit()
{
	 return;
}

function onCancel()
{
	 return;
}

function onDelete()
{
	 return;
}
function onExport()
{
	disablefields(false,false,false,false,false,false,false,false,false);
}

function onAdd()
{	
	if(getById("operation").value =="UPDATE")
	{
		if(getById("ProducerEducation_SelectedRows")!=null)
			{
				var answer=confirm("Do you want to cancel your changes");
				if(answer)
					getById("confirm").value ="yes"
				else
					getById("confirm").value ="no"
			}
	}
	
}

