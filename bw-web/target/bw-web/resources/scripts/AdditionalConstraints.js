function initCustom() {
	if(getById("fromPlanProd").value == "Y") {
		disableStandardButtons(true, true, true);
		disableFields(true, true, true, true,true);
	} else if(getById("fromPlanProd").value == "N") {
		if (getById("operation") == null || trim(getById("operation").value) == "") {
			disableFields(true, true, true, true,false);
			disableStandardButtons(true, true, true);
		}else if (getById("operation") != null && getById("operation").value == "new") {
			disableFields(false, false, false, false,false);
			disableStandardButtons(true, true, false);
		} else if (getById("operation") != null && getById("operation").value == "update") {
			disableFields(false, false, false, false,false);
			disableStandardButtons(true, false, false);
		}
	}
}

function enableButtons()
{
	if(getById("fieldChangeInd").value == "true"){
		if (getById("operation").value == "update"){
			disableStandardButtons(false, false, false);
		}
		else if (getById("operation").value == "new"){
			disableStandardButtons(false, true, false);
		}
	}
}

function onDatabaseTableChange(obj)
{
	// Condition to check whether the function is called on the change of the
	// field Data Item or on the page load
	if (obj != null && obj.name != "")
		getById("otherConstraintsDisplay").value = "";
}

function disableStandardButtons(sub , del, cancl)
{
	getById("submitbutton").disabled = sub ;
	getById("deletebutton").disabled = del ;
	getById("cancelbutton").disabled = cancl ;
}

function disableFields(otherConstraintOtherConstraintsClass, otherConstraintOtherConstraintsDisplay, otherConstraintOtherConstraintsOper, otherConstraintOtherConstraintsData,addConstraints) {
	
	disableField("otherConstraintsClass", otherConstraintOtherConstraintsClass);
	disableField("otherConstraintsDisplay", otherConstraintOtherConstraintsDisplay);
	disableField("otherConstraintsOper", otherConstraintOtherConstraintsOper);
	disableField("otherConstraintsData", otherConstraintOtherConstraintsData);
	disableField("addConstraints",addConstraints);
}

function onSubmit() {
	
}
