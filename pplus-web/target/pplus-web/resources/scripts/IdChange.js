/* Modifications :  PPLUSDEV-3781 */

function initCustom()
{	
	disableButtons(true, false, true)
	disableFields(true, true, true, true, true, true, true, true, true, true, true, true)	
	if(getById("operation").value =="ckca"){	    
		disableFields(false, true, false, false, true, true, false, true, false, true, false, false)
	}
	if(getById("operation").value =="ckcb"){
		disableFields(false, true, false, false, true, true, false, false, false, true, false, true)
	}
	if(getById("operation").value =="ckcc"){
		disableFields(false, true, false, false, true, true, false, true, false, false, false, true)
	}
	if(getById("operation").value =="ckcd"){
		disableFields(false, true, false, false, false, false, false, true, false, true, false, true)
	}
}

function disableButtons(cancel, del, sub)
{
	getById("cancelbutton").disabled =  cancel
	getById("deletebutton").disabled = del
	getById("submitbutton").disabled = sub
}

function disableFields(changeType, taxIdAgentId, oldTaxIdNumber19, oldTaxIdSuffix, newTaxIdNumber19, newTaxIdSuffix, oldAgentId, newAgentId, oldAgentProfile, newAgentProfile, oldAgencyNumber, newAgencyNumber)
{
	disableField("changeType" , changeType)
	getById("taxIdAgentId").disabled = taxIdAgentId
	disableField("idChangeOldTaxIdNumber19" , oldTaxIdNumber19)
	disableField("idChangeOldTaxIdSuffix" , oldTaxIdSuffix)
	disableField("idChangeNewTaxIdNumber19" , newTaxIdNumber19)
	disableField("idChangeNewTaxIdSuffix" , newTaxIdSuffix)
	disableField("idChangeOldAgentId" , oldAgentId)
	disableField("idChangeNewAgentId" , newAgentId)
	disableField("idChangeOldAgentProfile" , oldAgentProfile)
	disableField("idChangeNewAgentProfile" , newAgentProfile)
	disableField("idChangeOldAgencyNumber" , oldAgencyNumber)
	disableField("idChangeNewAgencyNumber" , newAgencyNumber)
	
}

function enableButton()
{
	if(getById("fieldChangeInd").value == "true")
		disableButtons(false, false, false)
	else		
		disableButtons(true, false, true)
}
