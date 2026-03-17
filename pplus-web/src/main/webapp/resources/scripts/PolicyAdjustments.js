/* Modifications: ENH1292, PPLUSDEV-6982 */

function initCustom(){
	
 	enableButton()
 	getById("earnedCommissionBtn").className="buttonBig";
 	disableField("reversalCode",true);
 	if(getById("operation").value =="UPDATE")
 	{
	 	if(getById("requestedFromHistory").value == "Y" )
	 	{
	 		disableField("reversalCode",false);
	 		disableFieldsWhenRequestedFromHistory(true)
	 	}
	 	else
	 	{
	 		disableFieldsWhenRequestedFromPending_ErrorEvents(true)
	 	}
 	}
}

function disableButtons(cancel, del, sub){ 
	getById("cancelbutton").disabled = cancel;
	getById("deletebutton").disabled = del;
	getById("submitbutton").disabled = sub;
}

function enableButton(){
	if(getById("operation").value =="UPDATE")
	{
		getById("earnedCommissionBtn").disabled= true;
		if(getById("fieldChangeInd").value == "true")
		{
			if(getById("requestedFromHistory").value == "Y" ){
				disableButtons(true , true, false);
				getById("processAs").disabled = false;
			}
			else{
				disableButtons(false, false, false);
				getById("processAs").disabled = false;
			}
		}
		else
		{
			if(getById("requestedFromHistory").value == "Y" ){
				disableButtons(true , true, true);
				getById("processAs").disabled = true;
			}
			else{
				disableButtons(true, false, true);
				getById("processAs").disabled = true;
			}
		}
	}
	else
	{
		if(getById("fieldChangeInd").value == "true"){
			disableButtons(false, true, false);	
			getById("processAs").disabled = false;
		}else{
			disableButtons(true, true, true);	
			getById("processAs").disabled = true;
		}
		if(getById("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataWritingAgentId").value == ""
	 || getById("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataWritingAgentProfile").value == ""
	 || getById("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTrxCommonAreaKeyAgentId").value == ""
	 || getById("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTrxCommonAreaKeyAgentProfile").value == ""){
		getById("earnedCommissionBtn").disabled = true;
		}
		else
		{
			getById("earnedCommissionBtn").disabled = false;
		}
	}
}

function disableFieldsWhenRequestedFromPending_ErrorEvents(disable)
{
	getById("earnedCommissionBtn").disabled= true;	
	disableField("producerGroup",disable);
	disableField("writingAgentRoleCode",disable);
	disableField("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataWritingAgentId",disable);
	disableField("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataWritingAgentProfile",disable);
	disableField("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTrxCommonAreaKeyAgentId",disable);
	disableField("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTrxCommonAreaKeyAgentProfile",disable);
	disableField("reversalCode", disable);
}

function disableFieldsWhenRequestedFromHistory(disable)
{
	getById("earnedCommissionBtn").disabled= true;
	disableField("producerGroup",disable);
	disableField("writingAgentRoleCode",disable);	
	disableField("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataWritingAgentId",disable);
	disableField("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataWritingAgentProfile",disable);
	disableField("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTrxCommonAreaKeyAgentId",disable);
	disableField("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTrxCommonAreaKeyAgentProfile",disable);
	disableField("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTrxCommonAreaKeyEffectiveDate",disable);
	disableField("agentPolicyCommissionAdjustmentFundNumber",disable);
	disableField("commCategoryInd",disable);
	disableField("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataCommAdjAmt",disable);
	disableField("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataDbCrInd",disable);
	disableField("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataReasonCodeInd",disable);
	disableField("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataDurationInd",disable);
	disableField("journalizationInd",true);
	disableField("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataSourceCodeInd",disable);
	disableField("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataMemoCodeInd",disable);
	disableField("reportToStatementInd",disable);
	disableField("adjEarningsInd",disable);
	disableField("agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataAdjDescription",disable);
}

function onSubmit() {
	if(getById("operation").value == "UPDATE")
	{
		if(getById("requestedFromHistory").value == "Y" )
 			disableFieldsWhenRequestedFromHistory(false);
 		else
			disableFieldsWhenRequestedFromPending_ErrorEvents(false);
		return true;
	}
}

function onDelete() {
	if(getById("operation").value == "UPDATE")
		{
			if(getById("requestedFromHistory").value == "Y" )
	 			disableFieldsWhenRequestedFromHistory(false);
	 		else
				disableFieldsWhenRequestedFromPending_ErrorEvents(false);
		}
	return true;
	}

function onCancel() {
 	disableFieldsWhenRequestedFromHistory(true);
 	return true;
 }
