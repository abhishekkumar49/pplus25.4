/* Modifications: T0180, PP1402-46, ENH1261 */

function selectOverrideChanged(){
	
	if(getById('rulesLookupSelectOverrideIndicator').checked) {
		getById('rulesLookupCommRateIndicator').disabled=false;
		getById('rulesLookupCommRateElement').value="";
		getById('rulesLookupCommRatePercent').value="";
	}
	else 
	{
		disableFields();
		terminatedChanged();
		getById('rulesLookupCommRateElement').value="";
		getById('rulesLookupCommRatePercent').value="";
		getById('rulesLookupCommRateElement').disabled=true
		getById('rulesLookupCommRateElement').className = 'textInputDisabled';
		getById('rulesLookupCommRatePercent').disabled=true
		getById('rulesLookupCommRatePercent').className = 'textInputDisabled';
		var radioOptions = document.getElementsByName("mainform:rulesLookupCommRateIndicator");
		radioOptions[0].checked = false;
		radioOptions[1].checked = false;
		getById('rulesLookupCommRateIndicator').disabled=true;
	}
	
}
function terminatedChanged(){
	if(getById('rulesLookupTerminatedIndicator').checked) {
		getById('rulesLookupTermReason').disabled=false
		getById('rulesLookupTermReason').className='textInput';
		getById('rulesLookupDurationOfService').disabled=false
		getById('rulesLookupDurationOfService').className = 'textInput';
		getById('rulesLookupPayType').disabled=false
		getById('rulesLookupPayType').className = 'textInput';
		getById('rulesLookupLobCode').disabled=false
		getById('rulesLookupLobCode').className = 'textInput';
	}
	else
	{
		getById('rulesLookupTermReason').value="";
		getById('rulesLookupDurationOfService').value="";
		getById('rulesLookupPayType').value="";
		getById('rulesLookupTermReason').disabled=true
		getById('rulesLookupTermReason').className='textInputDisabled';
		getById('rulesLookupDurationOfService').disabled=true
		getById('rulesLookupDurationOfService').className = 'textInputDisabled';
		getById('rulesLookupPayType').disabled=true
		getById('rulesLookupPayType').className = 'textInputDisabled';
		getById('rulesLookupLobCode').value="";
		getById('rulesLookupLobCode').disabled=true
		getById('rulesLookupLobCode').className = 'textInputDisabled';
	}	
}

function disableFields(){
	if(getById('rulesLookupTrxType').value == ""){
		enableAllFieldsWithBlankValues();
		enableIndicators();
		getById('rulesLookupCoverageQualifier').value="";
		getById('rulesLookupCoverageQualifier').disabled=true
		getById('rulesLookupCoverageQualifier').className = 'textInputDisabled';
	}
	
	if(getById('rulesLookupTrxType').value == 'EA' || getById('rulesLookupTrxType').value == 'ER' 
		|| getById('rulesLookupTrxType').value == 'NEA' || getById('rulesLookupTrxType').value == 'RPEA'
		|| getById('rulesLookupTrxType').value == 'BE'  || getById('rulesLookupTrxType').value == 'NBE'
		|| getById('rulesLookupTrxType').value == 'GS' 
		|| getById('rulesLookupTrxType').value == 'NGS' || getById('rulesLookupTrxType').value == 'BR' 
		|| getById('rulesLookupTrxType').value == 'NBR' || getById('rulesLookupTrxType').value == 'PB' 
		|| getById('rulesLookupTrxType').value == 'QR'  || getById('rulesLookupTrxType').value == 'NQR'){
	
		var radioOptions = document.getElementsByName("mainform:rulesLookupCommRateIndicator");
		radioOptions[0].checked = false;
		radioOptions[1].checked = false;
		getById('rulesLookupCommRateIndicator').disabled=true;
		getById('rulesLookupSelectOverrideIndicator').checked=false 
		getById('rulesLookupTerminatedIndicator').checked=false
		getById('rulesLookupTerminatedIndicator').disabled=true 
		getById('rulesLookupSelectOverrideIndicator').disabled=true
		getById('rulesLookupExpenseAllownceIndicator').checked=false
		getById('rulesLookupExpenseAllownceIndicator').disabled=true 
		
		enableAllFields();

		if(getById('rulesLookupTrxType').value == 'BE'  || getById('rulesLookupTrxType').value == 'NBE'
			|| getById('rulesLookupTrxType').value == 'BR' 
			|| getById('rulesLookupTrxType').value == 'NBR' || getById('rulesLookupTrxType').value == 'PB' 
			|| getById('rulesLookupTrxType').value == 'QR'  || getById('rulesLookupTrxType').value == 'NQR'){
		getById('rulesLookupStatutoryCompanyCode').value="";
		getById('rulesLookupStatutoryCompanyCode').disabled=true
		getById('rulesLookupStatutoryCompanyCode').className = 'textInputDisabled';
		getById('rulesLookupIssueState').value="";
		getById('rulesLookupIssueState').disabled=true
		getById('rulesLookupIssueState').className = 'textInputDisabled';
		
		getById('rulesLookupIntpremiumIndicator').disabled=true
		getById('rulesLookupIntpremiumIndicator').className = 'textInputDisabled';

		getById('rulesLookupPaynameType').disabled=true
		getById('rulesLookupPaynameType').className = 'textInputDisabled';
		
		getById('rulesLookupReferralfeeIndicator').checked=false
		getById('rulesLookupReferralfeeIndicator').disabled=true
		
		}
		
//START  EA fields	
        getById('rulesLookupIssueAge').value="";
		getById('rulesLookupIssueAge').disabled=true
		getById('rulesLookupIssueAge').className = 'textInputDisabled';
		
		getById('rulesLookupCommOption').value="";
		getById('rulesLookupCommOption').disabled=true
		getById('rulesLookupCommOption').className = 'textInputDisabled';
		
		getById('rulesLookupAdvancePlanCode').value="";
		getById('rulesLookupAdvancePlanCode').disabled=true
		getById('rulesLookupAdvancePlanCode').className = 'textInputDisabled';
		
		getById('rulesLookupLobCode').value="";
		getById('rulesLookupLobCode').disabled=true
		getById('rulesLookupLobCode').className = 'textInputDisabled';
		
		getById('rulesLookupNumOfLives').value="";
		getById('rulesLookupNumOfLives').disabled=true
		getById('rulesLookupNumOfLives').className = 'textInputDisabled';
		
		getById('rulesLookupPremClassCode').value="";
		getById('rulesLookupPremClassCode').disabled=true
		getById('rulesLookupPremClassCode').className = 'textInputDisabled';
		
		getById('rulesLookupFundNumber').value="";
		getById('rulesLookupFundNumber').disabled=true
		getById('rulesLookupFundNumber').className = 'textInputDisabled';
		
		getById('rulesLookupCommRateVarCode').value="";
		getById('rulesLookupCommRateVarCode').disabled=true
		getById('rulesLookupCommRateVarCode').className = 'textInputDisabled';
		
		getById('rulesLookupTermReason').value="";
		getById('rulesLookupTermReason').disabled=true
		getById('rulesLookupTermReason').className = 'textInputDisabled';
		
		getById('rulesLookupSexCode').value="";
		getById('rulesLookupSexCode').disabled=true
		getById('rulesLookupSexCode').className = 'textInputDisabled';
		
//		getById('rulesLookupPremiumCategory').value="";
		getById('rulesLookupPremiumCategory').disabled=true
		getById('rulesLookupPremiumCategory').className = 'textInputDisabled';
		
		getById('rulesLookupDuration').value="";
		getById('rulesLookupDuration').disabled=true
		getById('rulesLookupDuration').className = 'textInputDisabled';
		
		getById('rulesLookupBusinessType').value="";
		getById('rulesLookupBusinessType').disabled=true
		getById('rulesLookupBusinessType').className = 'textInputDisabled';
		
		getById('rulesLookupSpecialClassCode').value="";
		getById('rulesLookupSpecialClassCode').disabled=true
		getById('rulesLookupSpecialClassCode').className = 'textInputDisabled';
		
		getById('rulesLookupLookccpa').value="";
		getById('rulesLookupLookccpa').disabled=true
		getById('rulesLookupLookccpa').className = 'textInputDisabled';
		
		getById('rulesLookupDurationOfService').value="";
		getById('rulesLookupDurationOfService').disabled=true
		getById('rulesLookupDurationOfService').className = 'textInputDisabled';
		
		getById('rulesLookupCommRateElement').value="";
		getById('rulesLookupCommRateElement').disabled=true
		getById('rulesLookupCommRateElement').className = 'textInputDisabled';
		
		getById('rulesLookupCommRatePercent').value="";
		getById('rulesLookupCommRatePercent').disabled=true
		getById('rulesLookupCommRatePercent').className = 'textInputDisabled';		
		
		getById('rulesLookupLevelInd').value="";
		getById('rulesLookupLevelInd').disabled=true
		getById('rulesLookupLevelInd').className = 'textInputDisabled';
		
		getById('rulesLookupPayType').value="";
		getById('rulesLookupPayType').disabled=true
		getById('rulesLookupPayType').className = 'textInputDisabled';
		
		getById('rulesLookupPayCode').value="";
		getById('rulesLookupPayCode').disabled=true
		getById('rulesLookupPayCode').className = 'textInputDisabled';
		
		getById('contractType').value="";
		getById('contractType').disabled=true
		getById('contractType').className = 'textInputDisabled';
		
		getById('rulesLookupRole').value="";
		getById('rulesLookupRole').disabled=true
		getById('rulesLookupRole').className = 'textInputDisabled';
		
		getById('rulesLookupCoveragePlanCode').value="";
		getById('rulesLookupCoveragePlanCode').disabled=true
		getById('rulesLookupCoveragePlanCode').className = 'textInputDisabled';
		
		getById('rulesLookupIntpremiumIndicator').value="";
		getById('rulesLookupIntpremiumIndicator').disabled=true
		getById('rulesLookupIntpremiumIndicator').className = 'textInputDisabled';
		
		getById('rulesLookupCoverageQualifier').value="";
		getById('rulesLookupCoverageQualifier').disabled=true
		getById('rulesLookupCoverageQualifier').className = 'textInputDisabled';
//END  EA fields		
	}	

	else if (getById('rulesLookupTrxType').value == 'NA' || getById('rulesLookupTrxType').value == 'MA'
		|| getById('rulesLookupTrxType').value == 'ND' || getById('rulesLookupTrxType').value == 'NF' 
		|| getById('rulesLookupTrxType').value == 'RA' || getById('rulesLookupTrxType').value == 'NP' 
		|| getById('rulesLookupTrxType').value == 'NAI' || getById('rulesLookupTrxType').value == 'NV' 
		|| getById('rulesLookupTrxType').value == 'ME' || getById('rulesLookupTrxType').value == 'ABC'){
		
		var radioOptions = document.getElementsByName("mainform:rulesLookupCommRateIndicator");
		radioOptions[0].checked = false;
		radioOptions[1].checked = false;
		getById('rulesLookupCommRateIndicator').disabled=true;
//		getById('rulesLookupCommRateElement').disabled=true	
//		getById('rulesLookupCommRatePercent').disabled=true	
		getById('rulesLookupSelectOverrideIndicator').checked=false 
		getById('rulesLookupTerminatedIndicator').disabled=false 
		
		getById('rulesLookupTerminatedIndicator').checked=false 
		
		getById('rulesLookupSelectOverrideIndicator').disabled=false
		getById('rulesLookupExpenseAllownceIndicator').disabled=false 
		
		enableAllFields();		
		
		if (getById('rulesLookupTrxType').value == 'ABC' ){		
			getById('rulesLookupIntpremiumIndicator').disabled=true
			getById('rulesLookupIntpremiumIndicator').className = 'textInputDisabled';
		}
		
//START NA fields		
        getById('rulesLookupLobCode').value="";
		getById('rulesLookupLobCode').disabled=true
		getById('rulesLookupLobCode').className = 'textInputDisabled';
		
		getById('rulesLookupAdvancePlanCode').value="";
		getById('rulesLookupAdvancePlanCode').disabled=true
		getById('rulesLookupAdvancePlanCode').className = 'textInputDisabled';
		
		getById('rulesLookupPayType').value="";
		getById('rulesLookupPayType').disabled=true
		getById('rulesLookupPayType').className = 'textInputDisabled';		
		
//		getById('rulesLookupPayCode').value="";
//		getById('rulesLookupPayCode').disabled=true
//		getById('rulesLookupPayCode').className = 'textInputDisabled';
		
		getById('rulesLookupTermReason').value="";
		getById('rulesLookupTermReason').disabled=true
		getById('rulesLookupTermReason').className = 'textInputDisabled';
		
		getById('rulesLookupCoveragePlanCode').value="";
		getById('rulesLookupCoveragePlanCode').disabled=true
		getById('rulesLookupCoveragePlanCode').className = 'textInputDisabled';
		
		//getById('rulesLookupPremiumCategory').value="";
		getById('rulesLookupPremiumCategory').disabled=false
		getById('rulesLookupPremiumCategory').className = 'textInput';
		
		getById('rulesLookupDurationOfService').value="";
		getById('rulesLookupDurationOfService').disabled=true
		getById('rulesLookupDurationOfService').className = 'textInputDisabled';
		
		getById('rulesLookupCommRateElement').value="";
		getById('rulesLookupCommRateElement').disabled=true
		getById('rulesLookupCommRateElement').className = 'textInputDisabled';
		
		getById('rulesLookupCommRatePercent').value="";
		getById('rulesLookupCommRatePercent').disabled=true
		getById('rulesLookupCommRatePercent').className = 'textInputDisabled';			
//END NA fields
	}
		
	else if (getById('rulesLookupTrxType').value == 'AA' || getById('rulesLookupTrxType').value == 'FA' 
		|| getById('rulesLookupTrxType').value == 'NAA'){
		
		
		var radioOptions = document.getElementsByName("mainform:rulesLookupCommRateIndicator");
		radioOptions[0].checked = false;
		radioOptions[1].checked = false;
		getById('rulesLookupCommRateIndicator').disabled=true
		getById('rulesLookupSelectOverrideIndicator').checked=false 
		getById('rulesLookupTerminatedIndicator').checked=false
		getById('rulesLookupTerminatedIndicator').disabled=true
		getById('rulesLookupSelectOverrideIndicator').disabled=false 		
		getById('rulesLookupExpenseAllownceIndicator').checked=false 	
		getById('rulesLookupExpenseAllownceIndicator').disabled=true 
		
		enableAllFields();		
//START AA fields
		
		getById('rulesLookupLobCode').value="";
		getById('rulesLookupLobCode').disabled=true
		getById('rulesLookupLobCode').className = 'textInputDisabled';
		
		getById('rulesLookupPayType').value="";
		getById('rulesLookupPayType').disabled=true
		getById('rulesLookupPayType').className = 'textInputDisabled';		
		
		getById('rulesLookupTermReason').value="";
		getById('rulesLookupTermReason').disabled=true
		getById('rulesLookupTermReason').className = 'textInputDisabled';
		
		getById('rulesLookupCoveragePlanCode').value="";
		getById('rulesLookupCoveragePlanCode').disabled=true
		getById('rulesLookupCoveragePlanCode').className = 'textInputDisabled';
		
		getById('rulesLookupDurationOfService').value="";
		getById('rulesLookupDurationOfService').disabled=true
		getById('rulesLookupDurationOfService').className = 'textInputDisabled';
		
		getById('rulesLookupCommRateElement').value="";
		getById('rulesLookupCommRateElement').disabled=true
		getById('rulesLookupCommRateElement').className = 'textInputDisabled';
		
		getById('rulesLookupCommRatePercent').value="";
		getById('rulesLookupCommRatePercent').disabled=true
		getById('rulesLookupCommRatePercent').className = 'textInputDisabled';
		
		getById('rulesLookupAdvTrx').disabled=false
		getById('rulesLookupAdvTrx').className = 'textInput';
		
		getById('rulesLookupIntpremiumIndicator').value="";
		getById('rulesLookupIntpremiumIndicator').disabled=true
		getById('rulesLookupIntpremiumIndicator').className = 'textInputDisabled';
		
//END AA fields	
	}
	
	else if (getById('rulesLookupTrxType').value == 'TA' ||getById('rulesLookupTrxType').value == 'TB' || getById('rulesLookupTrxType').value == 'TL' 
		|| getById('rulesLookupTrxType').value == 'TQ' || getById('rulesLookupTrxType').value == 'TY' 
		|| getById('rulesLookupTrxType').value == 'TZ' || getById('rulesLookupTrxType').value == 'PA' 
		|| getById('rulesLookupTrxType').value == 'QA' || getById('rulesLookupTrxType').value == 'PHF' 
		|| getById('rulesLookupTrxType').value == 'PJ' || getById('rulesLookupTrxType').value == 'NQA'){
		
		var radioOptions = document.getElementsByName("mainform:rulesLookupCommRateIndicator");
		radioOptions[0].checked = false;
		radioOptions[1].checked = false;
		getById('rulesLookupCommRateIndicator').disabled=true;
		getById('rulesLookupSelectOverrideIndicator').checked=false 
		getById('rulesLookupTerminatedIndicator').checked=false
		getById('rulesLookupTerminatedIndicator').disabled=true 
		getById('rulesLookupSelectOverrideIndicator').disabled=false 
		getById('rulesLookupExpenseAllownceIndicator').checked=false 	
		getById('rulesLookupExpenseAllownceIndicator').disabled=true 
		
		enableAllFields();		
		
		getById('rulesLookupReferralfeeIndicator').checked=false
		getById('rulesLookupReferralfeeIndicator').disabled=true
		
//START TB FIELD
		
		getById('rulesLookupLobCode').value="";
        getById('rulesLookupLobCode').disabled=true
		getById('rulesLookupLobCode').className = 'textInputDisabled';
		
		getById('rulesLookupPayType').value="";
		getById('rulesLookupPayType').disabled=true
		getById('rulesLookupPayType').className = 'textInputDisabled';	
		
		//getById('rulesLookupPaynameType').value="";
		//getById('rulesLookupPaynameType').disabled=true
		//getById('rulesLookupPaynameType').className = 'textInputDisabled';

		getById('rulesLookupTermReason').value="";
		getById('rulesLookupTermReason').disabled=true
		getById('rulesLookupTermReason').className = 'textInputDisabled';

		getById('rulesLookupCoveragePlanCode').value="";
		getById('rulesLookupCoveragePlanCode').disabled=true
		getById('rulesLookupCoveragePlanCode').className = 'textInputDisabled';
		
		getById('rulesLookupDurationOfService').value="";
		getById('rulesLookupDurationOfService').disabled=true
		getById('rulesLookupDurationOfService').className = 'textInputDisabled';
		
		getById('rulesLookupCommRateElement').value="";
		getById('rulesLookupCommRateElement').disabled=true
		getById('rulesLookupCommRateElement').className = 'textInputDisabled';	
		
		getById('rulesLookupCommRatePercent').value="";
		getById('rulesLookupCommRatePercent').disabled=true
		getById('rulesLookupCommRatePercent').className = 'textInputDisabled';	
		
		getById('rulesLookupIntpremiumIndicator').value="";
		getById('rulesLookupIntpremiumIndicator').disabled=true
		getById('rulesLookupIntpremiumIndicator').className = 'textInputDisabled';
		
		getById('rulesLookupCoverageQualifier').value="";
		getById('rulesLookupCoverageQualifier').disabled=true
		getById('rulesLookupCoverageQualifier').className = 'textInputDisabled';
//END TB FIELD
		
	}
	else if (getById('rulesLookupTrxType').value == 'XA'){
		
		var radioOptions = document.getElementsByName("mainform:rulesLookupCommRateIndicator");
		radioOptions[0].checked = false;
		radioOptions[1].checked = false;
		getById('rulesLookupCommRateIndicator').disabled=true;
		getById('rulesLookupSelectOverrideIndicator').checked=false
		getById('rulesLookupTerminatedIndicator').checked=false
		getById('rulesLookupTerminatedIndicator').disabled=false 
		getById('rulesLookupSelectOverrideIndicator').disabled=false
		getById('rulesLookupExpenseAllownceIndicator').checked=false 
		getById('rulesLookupExpenseAllownceIndicator').disabled=true 
		
		enableAllFields();		
		
//START XA fields		
        getById('rulesLookupLobCode').value="";
		getById('rulesLookupLobCode').disabled=true
		getById('rulesLookupLobCode').className = 'textInputDisabled';
		
		getById('rulesLookupAdvancePlanCode').value="";
		getById('rulesLookupAdvancePlanCode').disabled=true
		getById('rulesLookupAdvancePlanCode').className = 'textInputDisabled';
		
		getById('rulesLookupPayType').value="";
		getById('rulesLookupPayType').disabled=true
		getById('rulesLookupPayType').className = 'textInputDisabled';		
		
		getById('rulesLookupTermReason').value="";
		getById('rulesLookupTermReason').disabled=true
		getById('rulesLookupTermReason').className = 'textInputDisabled';
		
		getById('rulesLookupCoveragePlanCode').value="";
		getById('rulesLookupCoveragePlanCode').disabled=true
		getById('rulesLookupCoveragePlanCode').className = 'textInputDisabled';
		
		getById('rulesLookupDurationOfService').value="";
		getById('rulesLookupDurationOfService').disabled=true
		getById('rulesLookupDurationOfService').className = 'textInputDisabled';
		
		getById('rulesLookupCommRateElement').value="";
		getById('rulesLookupCommRateElement').disabled=true
		getById('rulesLookupCommRateElement').className = 'textInputDisabled';
		
		getById('rulesLookupCommRatePercent').value="";
		getById('rulesLookupCommRatePercent').disabled=true
		getById('rulesLookupCommRatePercent').className = 'textInputDisabled';		
		
		getById('rulesLookupIntpremiumIndicator').value="";
		getById('rulesLookupIntpremiumIndicator').disabled=true
		getById('rulesLookupIntpremiumIndicator').className = 'textInputDisabled';
//END XA fields
	}
else if (getById('rulesLookupTrxType').value == 'LBI' || getById('rulesLookupTrxType').value == 'LCI'){
		
		var radioOptions = document.getElementsByName("mainform:rulesLookupCommRateIndicator");
		radioOptions[0].checked = false;
		radioOptions[1].checked = false;
		getById('rulesLookupCommRateIndicator').disabled=true;		
		getById('rulesLookupSelectOverrideIndicator').checked=false 
		getById('rulesLookupTerminatedIndicator').checked=false
		getById('rulesLookupTerminatedIndicator').disabled=true 
		getById('rulesLookupSelectOverrideIndicator').disabled=false
		getById('rulesLookupExpenseAllownceIndicator').checked=false 	
		getById('rulesLookupExpenseAllownceIndicator').disabled=true 
		
		enableAllFields();		
		
//START LBI fields		
        getById('rulesLookupLobCode').value="";
		getById('rulesLookupLobCode').disabled=true
		getById('rulesLookupLobCode').className = 'textInputDisabled';
		
		getById('rulesLookupPayType').value="";
		getById('rulesLookupPayType').disabled=true
		getById('rulesLookupPayType').className = 'textInputDisabled';		
		
		getById('rulesLookupPayCode').value="";
		getById('rulesLookupPayCode').disabled=true
		getById('rulesLookupPayCode').className = 'textInputDisabled';
		
		getById('rulesLookupTermReason').value="";
		getById('rulesLookupTermReason').disabled=true
		getById('rulesLookupTermReason').className = 'textInputDisabled';
		
		getById('rulesLookupCoveragePlanCode').value="";
		getById('rulesLookupCoveragePlanCode').disabled=true
		getById('rulesLookupCoveragePlanCode').className = 'textInputDisabled';
		
		getById('rulesLookupDurationOfService').value="";
		getById('rulesLookupDurationOfService').disabled=true
		getById('rulesLookupDurationOfService').className = 'textInputDisabled';
		
		getById('rulesLookupCommRateElement').value="";
		getById('rulesLookupCommRateElement').disabled=true
		getById('rulesLookupCommRateElement').className = 'textInputDisabled';
		
		getById('rulesLookupCommRatePercent').value="";
		getById('rulesLookupCommRatePercent').disabled=true
		getById('rulesLookupCommRatePercent').className = 'textInputDisabled';	
		
		getById('rulesLookupIntpremiumIndicator').value="";
		getById('rulesLookupIntpremiumIndicator').disabled=true
		getById('rulesLookupIntpremiumIndicator').className = 'textInputDisabled';
		
		getById('rulesLookupCoverageQualifier').value="";
		getById('rulesLookupCoverageQualifier').disabled=true
		getById('rulesLookupCoverageQualifier').className = 'textInputDisabled';
//END LBI fields
	}
}

function commRateElementSelection(){
	
		getById('rulesLookupCommRatePercent').value="";
		getById('rulesLookupCommRatePercent').disabled=true
		getById('rulesLookupCommRatePercent').className = 'textInputDisabled';
		getById('rulesLookupCommRateElement').value="";
		getById('rulesLookupCommRateElement').disabled=false
		getById('rulesLookupCommRateElement').className='textInput';		
		

	if(getById('rulesLookupTrxType').value == 'NA' || getById('rulesLookupTrxType').value == 'MA'
			|| getById('rulesLookupTrxType').value == 'ND' || getById('rulesLookupTrxType').value == 'NF' 
			|| getById('rulesLookupTrxType').value == 'RA' || getById('rulesLookupTrxType').value == 'NP' 
			|| getById('rulesLookupTrxType').value == 'NAI' || getById('rulesLookupTrxType').value == 'NV' 
			|| getById('rulesLookupTrxType').value == 'ME' || getById('rulesLookupTrxType').value == 'ABC') {
		
		getById('rulesLookupCommRatePercent').value="";
		getById('rulesLookupCommRatePercent').disabled=true
		getById('rulesLookupCommRatePercent').className = 'textInputDisabled';	
		getById('rulesLookupCommRateElement').disabled=false
		getById('rulesLookupCommRateElement').className = 'textInput';	
		
		enableAllFields();			
		
		if (getById('rulesLookupTrxType').value == 'ABC' ){		
			getById('rulesLookupIntpremiumIndicator').disabled=true
			getById('rulesLookupIntpremiumIndicator').className = 'textInputDisabled';
		}
//START NA fields		
		
		getById('rulesLookupAdvancePlanCode').value="";
		getById('rulesLookupAdvancePlanCode').disabled=true
		getById('rulesLookupAdvancePlanCode').className = 'textInputDisabled';
		
		getById('contractType').value="";
		getById('contractType').disabled=true
		getById('contractType').className = 'textInputDisabled';
		
		getById('rulesLookupCommOption').value="";
		getById('rulesLookupCommOption').disabled=true
		getById('rulesLookupCommOption').className = 'textInputDisabled';
	
		getById('rulesLookupCoveragePlanCode').value="";
		getById('rulesLookupCoveragePlanCode').disabled=true
		getById('rulesLookupCoveragePlanCode').className = 'textInputDisabled';
		
//		getById('rulesLookupPremiumCategory').value="";
		getById('rulesLookupPremiumCategory').disabled=true
		getById('rulesLookupPremiumCategory').className = 'textInput';
		
		getById('rulesLookupCommRatePercent').value="";
		getById('rulesLookupCommRatePercent').disabled=true
		getById('rulesLookupCommRatePercent').className = 'textInputDisabled';
//END NA fields
	}
	else if(getById('rulesLookupTrxType').value == 'AA' || getById('rulesLookupTrxType').value == 'FA' 
		|| getById('rulesLookupTrxType').value == 'NAA'){
		
		getById('rulesLookupCommRatePercent').value="";
		getById('rulesLookupCommRatePercent').disabled=true
		getById('rulesLookupCommRatePercent').className = 'textInputDisabled';	
		getById('rulesLookupCommRateElement').disabled=false
		getById('rulesLookupCommRateElement').className = 'textInput';	
		
		enableAllFields();				
		
//START AA fields
		
		getById('contractType').value="";
		getById('contractType').disabled=true
		getById('contractType').className = 'textInputDisabled';	
		
		getById('rulesLookupCommOption').value="";
		getById('rulesLookupCommOption').disabled=true
		getById('rulesLookupCommOption').className = 'textInputDisabled';

		getById('rulesLookupCoveragePlanCode').value="";
		getById('rulesLookupCoveragePlanCode').disabled=true
		getById('rulesLookupCoveragePlanCode').className = 'textInputDisabled';
		
//		getById('rulesLookupPremiumCategory').value="";
		getById('rulesLookupPremiumCategory').disabled=true
		getById('rulesLookupPremiumCategory').className = 'textInputDisabled';
		
		getById('rulesLookupAdvTrx').disabled=false
		getById('rulesLookupAdvTrx').className = 'textInput'
			
		getById('rulesLookupIntpremiumIndicator').value="";
		getById('rulesLookupIntpremiumIndicator').disabled=true
		getById('rulesLookupIntpremiumIndicator').className = 'textInputDisabled';	
//END AA fields	
	}
	else if (getById('rulesLookupTrxType').value == 'TA' ||getById('rulesLookupTrxType').value == 'TB' || getById('rulesLookupTrxType').value == 'TL' 
			|| getById('rulesLookupTrxType').value == 'TQ' || getById('rulesLookupTrxType').value == 'TY' 
			|| getById('rulesLookupTrxType').value == 'TZ' || getById('rulesLookupTrxType').value == 'PA' 
			|| getById('rulesLookupTrxType').value == 'QA' || getById('rulesLookupTrxType').value == 'PHF' 
			|| getById('rulesLookupTrxType').value == 'PJ' || getById('rulesLookupTrxType').value == 'NQA'){
		
		getById('rulesLookupCommRatePercent').value="";
		getById('rulesLookupCommRatePercent').disabled=true
		getById('rulesLookupCommRatePercent').className = 'textInputDisabled';	
		getById('rulesLookupCommRateElement').disabled=false
		getById('rulesLookupCommRateElement').className = 'textInput';	
		
		enableAllFields();		
		
		getById('rulesLookupReferralfeeIndicator').checked=false
		getById('rulesLookupReferralfeeIndicator').disabled=true
		
//START TB fields
		
        getById('rulesLookupPaynameType').value="";
		getById('rulesLookupPaynameType').disabled=true
		getById('rulesLookupPaynameType').className = 'textInputDisabled';
		
		getById('rulesLookupAdvancePlanCode').value="";
		getById('rulesLookupAdvancePlanCode').disabled=true
		getById('rulesLookupAdvancePlanCode').className = 'textInputDisabled';		
		
		getById('rulesLookupCommOption').value="";
		getById('rulesLookupCommOption').disabled=true
		getById('rulesLookupCommOption').className = 'textInputDisabled';

		getById('rulesLookupRole').value="";
		getById('rulesLookupRole').disabled=true
		getById('rulesLookupRole').className = 'textInputDisabled';		
		
		getById('rulesLookupCoveragePlanCode').value="";
		getById('rulesLookupCoveragePlanCode').disabled=true
		getById('rulesLookupCoveragePlanCode').className = 'textInputDisabled';
		
//		getById('rulesLookupPremiumCategory').value="";
		getById('rulesLookupPremiumCategory').disabled=true
		getById('rulesLookupPremiumCategory').className = 'textInputDisabled';
		
		getById('rulesLookupIntpremiumIndicator').value="";
		getById('rulesLookupIntpremiumIndicator').disabled=true
		getById('rulesLookupIntpremiumIndicator').className = 'textInputDisabled';
//END TB fields	
	}
	else if (getById('rulesLookupTrxType').value == 'XA' ){
	
		getById('rulesLookupCommRatePercent').value="";
		getById('rulesLookupCommRatePercent').disabled=true
		getById('rulesLookupCommRatePercent').className = 'textInputDisabled';	
		getById('rulesLookupCommRateElement').disabled=false
		getById('rulesLookupCommRateElement').className = 'textInput';	
	
		enableAllFields();	
	
//START XA fields
	
	getById('rulesLookupAdvancePlanCode').value="";
	getById('rulesLookupAdvancePlanCode').disabled=true
	getById('rulesLookupAdvancePlanCode').className = 'textInputDisabled';
	
	getById('contractType').value="";
	getById('contractType').disabled=true
	getById('contractType').className = 'textInputDisabled';	

	
	getById('rulesLookupCommOption').value="";
	getById('rulesLookupCommOption').disabled=true
	getById('rulesLookupCommOption').className = 'textInputDisabled';
	
	getById('rulesLookupCoveragePlanCode').value="";
	getById('rulesLookupCoveragePlanCode').disabled=true
	getById('rulesLookupCoveragePlanCode').className = 'textInputDisabled';
	
	getById('rulesLookupPremiumCategory').value="";
	getById('rulesLookupPremiumCategory').disabled=true
	getById('rulesLookupPremiumCategory').className = 'textInputDisabled';
	
//END XA fields	

	}
	else if (getById('rulesLookupTrxType').value == 'LBI'
		     || getById('rulesLookupTrxType').value == 'LCI'){
		
		getById('rulesLookupCommRatePercent').value="";
		getById('rulesLookupCommRatePercent').disabled=true
		getById('rulesLookupCommRatePercent').className = 'textInputDisabled';	
		getById('rulesLookupCommRateElement').disabled=false
		getById('rulesLookupCommRateElement').className = 'textInput';	
	
		enableAllFields();		
	
//START LBI fields
	getById('contractType').value="";
	getById('contractType').disabled=true
	getById('contractType').className = 'textInputDisabled';	
	
	getById('rulesLookupCommOption').value="";
	getById('rulesLookupCommOption').disabled=true
	getById('rulesLookupCommOption').className = 'textInputDisabled';
	
    getById('rulesLookupPayCode').value="";
	getById('rulesLookupPayCode').disabled=true
	getById('rulesLookupPayCode').className = 'textInputDisabled';
	
	getById('rulesLookupCoveragePlanCode').value="";
	getById('rulesLookupCoveragePlanCode').disabled=true
	getById('rulesLookupCoveragePlanCode').className = 'textInputDisabled';
	
//	getById('rulesLookupPremiumCategory').value="";
	getById('rulesLookupPremiumCategory').disabled=true
	getById('rulesLookupPremiumCategory').className = 'textInputDisabled';
	
	getById('rulesLookupIntpremiumIndicator').value="";
	getById('rulesLookupIntpremiumIndicator').disabled=true
	getById('rulesLookupIntpremiumIndicator').className = 'textInputDisabled';
//END LBI fields	
	}
}

function commRatePercentSelection(){
	
		getById('rulesLookupCommRateElement').value="";
		getById('rulesLookupCommRateElement').disabled=true
		getById('rulesLookupCommRateElement').className = 'textInputDisabled';
		getById('rulesLookupCommRatePercent').disabled=false
		getById('rulesLookupCommRatePercent').className = 'textInput';
		getById('rulesLookupIssueState').value="";
		getById('rulesLookupIssueState').disabled=false
		getById('rulesLookupIssueState').className = 'textInput';
		
		if(getById('rulesLookupTrxType').value == 'NA' || getById('rulesLookupTrxType').value == 'MA'
				|| getById('rulesLookupTrxType').value == 'ND' || getById('rulesLookupTrxType').value == 'NF' 
				|| getById('rulesLookupTrxType').value == 'RA' || getById('rulesLookupTrxType').value == 'NP' 
				|| getById('rulesLookupTrxType').value == 'NAI' || getById('rulesLookupTrxType').value == 'NV' 
				|| getById('rulesLookupTrxType').value == 'ME' || getById('rulesLookupTrxType').value == 'ABC') {
			
			getById('rulesLookupCommRateElement').value="";
			getById('rulesLookupCommRateElement').disabled=true
			getById('rulesLookupCommRateElement').className = 'textInputDisabled';
			getById('rulesLookupCommRatePercent').disabled=false
			getById('rulesLookupCommRatePercent').className = 'textInput'
			
			enableAllFields();		
			
			if (getById('rulesLookupTrxType').value == 'ABC' ){		
				getById('rulesLookupIntpremiumIndicator').disabled=true
				getById('rulesLookupIntpremiumIndicator').className = 'textInputDisabled';
			}
//START NA fields		
			
			getById('rulesLookupCoveragePlanCode').value="";
			getById('rulesLookupCoveragePlanCode').disabled=true
			getById('rulesLookupCoveragePlanCode').className = 'textInputDisabled';
			
//			getById('rulesLookupPremiumCategory').value="";
			getById('rulesLookupPremiumCategory').disabled=true
			getById('rulesLookupPremiumCategory').className = 'textInput';
					
			getById('rulesLookupCommRateVarCode').disabled=true
			getById('rulesLookupCommRateVarCode').className = 'textInputDisabled';
			
			getById('rulesLookupLookccpa').disabled=true
			getById('rulesLookupLookccpa').className = 'textInputDisabled';
			
			getById('rulesLookupCommRateElement').value="";
			getById('rulesLookupCommRateElement').disabled=true
			getById('rulesLookupCommRateElement').className = 'textInputDisabled';
			
			getById('contractType').value="";
			getById('contractType').disabled=true
			getById('contractType').className = 'textInputDisabled';

			getById('rulesLookupCommOption').value="";
			getById('rulesLookupCommOption').disabled=true
			getById('rulesLookupCommOption').className = 'textInputDisabled';

	        getById('rulesLookupIssueAge').value="";
			getById('rulesLookupIssueAge').disabled=true
			getById('rulesLookupIssueAge').className = 'textInputDisabled';

			getById('rulesLookupSexCode').value="";
			getById('rulesLookupSexCode').disabled=true
			getById('rulesLookupSexCode').className = 'textInputDisabled';

			getById('rulesLookupAdvancePlanCode').value="";
			getById('rulesLookupAdvancePlanCode').disabled=true
			getById('rulesLookupAdvancePlanCode').className = 'textInputDisabled';

			getById('rulesLookupNumOfLives').value="";
			getById('rulesLookupNumOfLives').disabled=true
			getById('rulesLookupNumOfLives').className = 'textInputDisabled';

			getById('rulesLookupBusinessType').value="";
			getById('rulesLookupBusinessType').disabled=true
			getById('rulesLookupBusinessType').className = 'textInputDisabled';

			getById('rulesLookupPremClassCode').value="";
			getById('rulesLookupPremClassCode').disabled=true
			getById('rulesLookupPremClassCode').className = 'textInputDisabled';

			getById('rulesLookupSpecialClassCode').value="";
			getById('rulesLookupSpecialClassCode').disabled=true
			getById('rulesLookupSpecialClassCode').className = 'textInputDisabled';

			getById('rulesLookupFundNumber').value="";
			getById('rulesLookupFundNumber').disabled=true
			getById('rulesLookupFundNumber').className = 'textInputDisabled';

			getById('rulesLookupDuration').value="";
			getById('rulesLookupDuration').disabled=true
			getById('rulesLookupDuration').className = 'textInputDisabled';
			
	//END NA fields
		}	
		else if (getById('rulesLookupTrxType').value == 'AA' || getById('rulesLookupTrxType').value == 'FA' 
			|| getById('rulesLookupTrxType').value == 'NAA'){
			
			getById('rulesLookupCommRateElement').value="";
			getById('rulesLookupCommRateElement').disabled=true
			getById('rulesLookupCommRateElement').className = 'textInputDisabled';
			getById('rulesLookupCommRatePercent').disabled=false
			getById('rulesLookupCommRatePercent').className = 'textInput'
			
			enableAllFields();			
//START AA fields
			
			getById('rulesLookupCoveragePlanCode').value="";
			getById('rulesLookupCoveragePlanCode').disabled=true
			getById('rulesLookupCoveragePlanCode').className = 'textInputDisabled';
			
//			getById('rulesLookupPremiumCategory').value="";
			getById('rulesLookupPremiumCategory').disabled=true
			getById('rulesLookupPremiumCategory').className = 'textInput';
					
			getById('rulesLookupCommRateVarCode').disabled=true
			getById('rulesLookupCommRateVarCode').className = 'textInputDisabled';
			
			getById('rulesLookupLookccpa').disabled=true
			getById('rulesLookupLookccpa').className = 'textInputDisabled';
			
			getById('rulesLookupCommRateElement').value="";
			getById('rulesLookupCommRateElement').disabled=true
			getById('rulesLookupCommRateElement').className = 'textInputDisabled';
			
			getById('contractType').value="";
			getById('contractType').disabled=true
			getById('contractType').className = 'textInputDisabled';

			getById('rulesLookupCommOption').value="";
			getById('rulesLookupCommOption').disabled=true
			getById('rulesLookupCommOption').className = 'textInputDisabled';

	        getById('rulesLookupIssueAge').value="";
			getById('rulesLookupIssueAge').disabled=true
			getById('rulesLookupIssueAge').className = 'textInputDisabled';

			getById('rulesLookupSexCode').value="";
			getById('rulesLookupSexCode').disabled=true
			getById('rulesLookupSexCode').className = 'textInputDisabled';

			getById('rulesLookupNumOfLives').value="";
			getById('rulesLookupNumOfLives').disabled=true
			getById('rulesLookupNumOfLives').className = 'textInputDisabled';

			getById('rulesLookupBusinessType').value="";
			getById('rulesLookupBusinessType').disabled=true
			getById('rulesLookupBusinessType').className = 'textInputDisabled';

			getById('rulesLookupPremClassCode').value="";
			getById('rulesLookupPremClassCode').disabled=true
			getById('rulesLookupPremClassCode').className = 'textInputDisabled';

			getById('rulesLookupSpecialClassCode').value="";
			getById('rulesLookupSpecialClassCode').disabled=true
			getById('rulesLookupSpecialClassCode').className = 'textInputDisabled';

			getById('rulesLookupFundNumber').value="";
			getById('rulesLookupFundNumber').disabled=true
			getById('rulesLookupFundNumber').className = 'textInputDisabled';
			
			getById('rulesLookupAdvTrx').disabled=false
			getById('rulesLookupAdvTrx').className = 'textInput'
				
			getById('rulesLookupIntpremiumIndicator').value="";
			getById('rulesLookupIntpremiumIndicator').disabled=true
			getById('rulesLookupIntpremiumIndicator').className = 'textInputDisabled';	
			
	//END AA fields	
		}
		else if (getById('rulesLookupTrxType').value == 'TA' ||getById('rulesLookupTrxType').value == 'TB' || getById('rulesLookupTrxType').value == 'TL' 
			|| getById('rulesLookupTrxType').value == 'TQ' || getById('rulesLookupTrxType').value == 'TY' 
			|| getById('rulesLookupTrxType').value == 'TZ' || getById('rulesLookupTrxType').value == 'PA' 
			|| getById('rulesLookupTrxType').value == 'QA' || getById('rulesLookupTrxType').value == 'PHF' 
			|| getById('rulesLookupTrxType').value == 'PJ' || getById('rulesLookupTrxType').value == 'NQA'){
			
			getById('rulesLookupCommRateElement').value="";
			getById('rulesLookupCommRateElement').disabled=true
			getById('rulesLookupCommRateElement').className = 'textInputDisabled';
			getById('rulesLookupCommRatePercent').disabled=false
			getById('rulesLookupCommRatePercent').className = 'textInput'
			
			enableAllFields();		
			
			getById('rulesLookupReferralfeeIndicator').checked=false
			getById('rulesLookupReferralfeeIndicator').disabled=true
			
//START TB fields
			
			getById('rulesLookupAdvancePlanCode').value="";
			getById('rulesLookupAdvancePlanCode').disabled=true
			getById('rulesLookupAdvancePlanCode').className = 'textInputDisabled';
			
			getById('rulesLookupCoveragePlanCode').value="";
			getById('rulesLookupCoveragePlanCode').disabled=true
			getById('rulesLookupCoveragePlanCode').className = 'textInputDisabled';
			
//			getById('rulesLookupPremiumCategory').value="";
			getById('rulesLookupPremiumCategory').disabled=true
			getById('rulesLookupPremiumCategory').className = 'textInput';
					
			getById('rulesLookupCommRateVarCode').disabled=true
			getById('rulesLookupCommRateVarCode').className = 'textInputDisabled';
			
			getById('rulesLookupLookccpa').disabled=true
			getById('rulesLookupLookccpa').className = 'textInputDisabled';
			
			getById('rulesLookupCommRateElement').value="";
			getById('rulesLookupCommRateElement').disabled=true
			getById('rulesLookupCommRateElement').className = 'textInputDisabled';

			getById('rulesLookupCommOption').value="";
			getById('rulesLookupCommOption').disabled=true
			getById('rulesLookupCommOption').className = 'textInputDisabled';

			getById('rulesLookupRole').value="";
			getById('rulesLookupRole').disabled=true
			getById('rulesLookupRole').className = 'textInputDisabled';

			getById('rulesLookupSexCode').value="";
			getById('rulesLookupSexCode').disabled=true
			getById('rulesLookupSexCode').className = 'textInputDisabled';

			getById('rulesLookupAdvancePlanCode').value="";
			getById('rulesLookupAdvancePlanCode').disabled=true
			getById('rulesLookupAdvancePlanCode').className = 'textInputDisabled';

			getById('rulesLookupNumOfLives').value="";
			getById('rulesLookupNumOfLives').disabled=true
			getById('rulesLookupNumOfLives').className = 'textInputDisabled';

			getById('rulesLookupBusinessType').value="";
			getById('rulesLookupBusinessType').disabled=true
			getById('rulesLookupBusinessType').className = 'textInputDisabled';

			getById('rulesLookupPremClassCode').value="";
			getById('rulesLookupPremClassCode').disabled=true
			getById('rulesLookupPremClassCode').className = 'textInputDisabled';

			getById('rulesLookupSpecialClassCode').value="";
			getById('rulesLookupSpecialClassCode').disabled=true
			getById('rulesLookupSpecialClassCode').className = 'textInputDisabled';

			getById('rulesLookupFundNumber').value="";
			getById('rulesLookupFundNumber').disabled=true
			getById('rulesLookupFundNumber').className = 'textInputDisabled';
			
			getById('rulesLookupPaynameType').value="";
			getById('rulesLookupPaynameType').disabled=true
			getById('rulesLookupPaynameType').className = 'textInputDisabled';

			getById('rulesLookupIntpremiumIndicator').value="";
			getById('rulesLookupIntpremiumIndicator').disabled=true
			getById('rulesLookupIntpremiumIndicator').className = 'textInputDisabled';
			
	//END TB fields	
		}
		else if (getById('rulesLookupTrxType').value == 'XA' ){
			
			getById('rulesLookupCommRateElement').value="";
			getById('rulesLookupCommRateElement').disabled=true
			getById('rulesLookupCommRateElement').className = 'textInputDisabled';
			getById('rulesLookupCommRatePercent').disabled=false
			getById('rulesLookupCommRatePercent').className = 'textInput'
			
			enableAllFields();
//START XA fields
			
			getById('rulesLookupAdvancePlanCode').value="";
			getById('rulesLookupAdvancePlanCode').disabled=true
			getById('rulesLookupAdvancePlanCode').className = 'textInputDisabled';
			
			getById('rulesLookupCoveragePlanCode').value="";
			getById('rulesLookupCoveragePlanCode').disabled=true
			getById('rulesLookupCoveragePlanCode').className = 'textInputDisabled';
			
//			getById('rulesLookupPremiumCategory').value="";
			getById('rulesLookupPremiumCategory').disabled=true
			getById('rulesLookupPremiumCategory').className = 'textInputDisabled';
			
			getById('rulesLookupCommRateVarCode').disabled=true
			getById('rulesLookupCommRateVarCode').className = 'textInputDisabled';
			
			getById('rulesLookupLookccpa').disabled=true
			getById('rulesLookupLookccpa').className = 'textInputDisabled';
			
			getById('contractType').value="";
			getById('contractType').disabled=true
			getById('contractType').className = 'textInputDisabled';

			getById('rulesLookupCommOption').value="";
			getById('rulesLookupCommOption').disabled=true
			getById('rulesLookupCommOption').className = 'textInputDisabled';

	        getById('rulesLookupIssueAge').value="";
			getById('rulesLookupIssueAge').disabled=true
			getById('rulesLookupIssueAge').className = 'textInputDisabled';

			getById('rulesLookupSexCode').value="";
			getById('rulesLookupSexCode').disabled=true
			getById('rulesLookupSexCode').className = 'textInputDisabled';

			getById('rulesLookupAdvancePlanCode').value="";
			getById('rulesLookupAdvancePlanCode').disabled=true
			getById('rulesLookupAdvancePlanCode').className = 'textInputDisabled';

			getById('rulesLookupNumOfLives').value="";
			getById('rulesLookupNumOfLives').disabled=true
			getById('rulesLookupNumOfLives').className = 'textInputDisabled';

			getById('rulesLookupBusinessType').value="";
			getById('rulesLookupBusinessType').disabled=true
			getById('rulesLookupBusinessType').className = 'textInputDisabled';

			getById('rulesLookupPremClassCode').value="";
			getById('rulesLookupPremClassCode').disabled=true
			getById('rulesLookupPremClassCode').className = 'textInputDisabled';

			getById('rulesLookupSpecialClassCode').value="";
			getById('rulesLookupSpecialClassCode').disabled=true
			getById('rulesLookupSpecialClassCode').className = 'textInputDisabled';

			getById('rulesLookupFundNumber').value="";
			getById('rulesLookupFundNumber').disabled=true
			getById('rulesLookupFundNumber').className = 'textInputDisabled';

			getById('rulesLookupDuration').value="";
			getById('rulesLookupDuration').disabled=true
			getById('rulesLookupDuration').className = 'textInputDisabled';
							
	//END XA fields	
		}
		else if (getById('rulesLookupTrxType').value == 'LBI' 
			     || getById('rulesLookupTrxType').value == 'LCI'){
			
			getById('rulesLookupCommRateElement').value="";
			getById('rulesLookupCommRateElement').disabled=true
			getById('rulesLookupCommRateElement').className = 'textInputDisabled';
			getById('rulesLookupCommRatePercent').disabled=false
			getById('rulesLookupCommRatePercent').className = 'textInput'
			enableAllFields();
//START LBI fields
			
			getById('rulesLookupPayCode').value="";
			getById('rulesLookupPayCode').disabled=true
			getById('rulesLookupPayCode').className = 'textInputDisabled';
		
			getById('rulesLookupCoveragePlanCode').value="";
			getById('rulesLookupCoveragePlanCode').disabled=true
			getById('rulesLookupCoveragePlanCode').className = 'textInputDisabled';
			
//			getById('rulesLookupPremiumCategory').value="";
			getById('rulesLookupPremiumCategory').disabled=true
			getById('rulesLookupPremiumCategory').className = 'textInputDisabled';
					
			getById('rulesLookupCommRateVarCode').disabled=true
			getById('rulesLookupCommRateVarCode').className = 'textInputDisabled';
			
			getById('rulesLookupLookccpa').disabled=true
			getById('rulesLookupLookccpa').className = 'textInputDisabled';
			
			getById('contractType').value="";
			getById('contractType').disabled=true
			getById('contractType').className = 'textInputDisabled';

			getById('rulesLookupCommOption').value="";
			getById('rulesLookupCommOption').disabled=true
			getById('rulesLookupCommOption').className = 'textInputDisabled';

	        getById('rulesLookupIssueAge').value="";
			getById('rulesLookupIssueAge').disabled=true
			getById('rulesLookupIssueAge').className = 'textInputDisabled';

			getById('rulesLookupSexCode').value="";
			getById('rulesLookupSexCode').disabled=true
			getById('rulesLookupSexCode').className = 'textInputDisabled';

			getById('rulesLookupNumOfLives').value="";
			getById('rulesLookupNumOfLives').disabled=true
			getById('rulesLookupNumOfLives').className = 'textInputDisabled';

			getById('rulesLookupBusinessType').value="";
			getById('rulesLookupBusinessType').disabled=true
			getById('rulesLookupBusinessType').className = 'textInputDisabled';

			getById('rulesLookupPremClassCode').value="";
			getById('rulesLookupPremClassCode').disabled=true
			getById('rulesLookupPremClassCode').className = 'textInputDisabled';

			getById('rulesLookupSpecialClassCode').value="";
			getById('rulesLookupSpecialClassCode').disabled=true
			getById('rulesLookupSpecialClassCode').className = 'textInputDisabled';

			getById('rulesLookupFundNumber').value="";
			getById('rulesLookupFundNumber').disabled=true
			getById('rulesLookupFundNumber').className = 'textInputDisabled';

			getById('rulesLookupIntpremiumIndicator').value="";
			getById('rulesLookupIntpremiumIndicator').disabled=true
			getById('rulesLookupIntpremiumIndicator').className = 'textInputDisabled';
			
	//END LBI fields	
		}
}

function initRequest(url) { 
	if (window.XMLHttpRequest) {  
		req = new XMLHttpRequest();    
		} else if (window.ActiveXObject) { 
			isIE = true;       
			req = new ActiveXObject("Microsoft.XMLHTTP");   
			}
	}

function numbersonly(e, decimal) {
	var key;
	var keychar;

	if (window.event) {
	   key = window.event.keyCode;
	}
	else if (e) {
	   key = e.which;
	}
	else {
	   return true;
	}
	keychar = String.fromCharCode(key);

	if ((key==null) || (key==0) || (key==8) ||  (key==9) || (key==13) || (key==27) ) {
	   return true;
	}
	else if ((("0123456789").indexOf(keychar) > -1)) {
	   return true;
	}
	else if (decimal && (keychar == ".")) { 
	  return true;
	}
	else{
		alert("Please enter numeric value only");
	   return false;
	}
}

function enableAllFields(){
	getById('rulesLookupIssueState').disabled=false
	getById('rulesLookupIssueState').className = 'textInput';
	
	//getById('rulesLookupAdvancePlanCode').value="";
	getById('rulesLookupAdvancePlanCode').disabled=false
	getById('rulesLookupAdvancePlanCode').className = 'textInput';	
	
	//getById('rulesLookupPayCode').value="";
	getById('rulesLookupPayCode').disabled=false
	getById('rulesLookupPayCode').className = 'textInput';
	
	//getById('rulesLookupCoveragePlanCode').value="";
	getById('rulesLookupCoveragePlanCode').disabled=false
	getById('rulesLookupCoveragePlanCode').className = 'textInput';
	
//	getById('rulesLookupPremiumCategory').value="";
	getById('rulesLookupPremiumCategory').disabled=false
	getById('rulesLookupPremiumCategory').className = 'textInput';
	
	//getById('rulesLookupChargebackEvent').value="";
	//getById('rulesLookupChargebackEvent').disabled=false
	//getById('rulesLookupChargebackEvent').className = 'textInput';
			
	getById('rulesLookupCommRateVarCode').disabled=false
	getById('rulesLookupCommRateVarCode').className = 'textInput';
	
//	getById('rulesLookupCommRateCode').disabled=false
//	getById('rulesLookupCommRateCode').className = 'textInput';
	
	getById('rulesLookupLookccpa').disabled=false
	getById('rulesLookupLookccpa').className = 'textInput';	
	
	//getById('contractType').value="";
	getById('contractType').disabled=false
	getById('contractType').className = 'textInput';

	//getById('rulesLookupCommOption').value="";
	getById('rulesLookupCommOption').disabled=false
	getById('rulesLookupCommOption').className = 'textInput';

	//getById('rulesLookupRole').value="";
	getById('rulesLookupRole').disabled=false
	getById('rulesLookupRole').className = 'textInput';

    //getById('rulesLookupIssueAge').value="";
	getById('rulesLookupIssueAge').disabled=false
	getById('rulesLookupIssueAge').className = 'textInput';

	///getById('rulesLookupSexCode').value="";
	getById('rulesLookupSexCode').disabled=false
	getById('rulesLookupSexCode').className = 'textInput';

	//getById('rulesLookupLevelInd').value="";
	getById('rulesLookupLevelInd').disabled=false
	getById('rulesLookupLevelInd').className = 'textInput';

	//getById('rulesLookupStatutoryCompanyCode').value="";
	getById('rulesLookupStatutoryCompanyCode').disabled=false
	getById('rulesLookupStatutoryCompanyCode').className = 'textInput';

	//getById('rulesLookupAdvancePlanCode').value="";
	getById('rulesLookupAdvancePlanCode').disabled=false
	getById('rulesLookupAdvancePlanCode').className = 'textInput';

	//getById('rulesLookupNumOfLives').value="";
	getById('rulesLookupNumOfLives').disabled=false
	getById('rulesLookupNumOfLives').className = 'textInput';

	//getById('rulesLookupBusinessType').value="";
	getById('rulesLookupBusinessType').disabled=false
	getById('rulesLookupBusinessType').className = 'textInput';

	//getById('rulesLookupPremClassCode').value="";
	getById('rulesLookupPremClassCode').disabled=false
	getById('rulesLookupPremClassCode').className = 'textInput';

	//getById('rulesLookupSpecialClassCode').value="";
	getById('rulesLookupSpecialClassCode').disabled=false
	getById('rulesLookupSpecialClassCode').className = 'textInput';

	//getById('rulesLookupFundNumber').value="";
	getById('rulesLookupFundNumber').disabled=false
	getById('rulesLookupFundNumber').className = 'textInput';

	//getById('rulesLookupDuration').value="";
	getById('rulesLookupDuration').disabled=false
	getById('rulesLookupDuration').className = 'textInput';
	
	getById('rulesLookupAdvTrx').value="";
	getById('rulesLookupAdvTrx').disabled=true
	getById('rulesLookupAdvTrx').className = 'textInputDisabled';
	
	getById('rulesLookupPaynameType').disabled=false
	getById('rulesLookupPaynameType').className = 'textInput';
	
	getById('rulesLookupIntpremiumIndicator').disabled=false
	getById('rulesLookupIntpremiumIndicator').className = 'textInput';
	
	getById('rulesLookupReferralfeeIndicator').disabled=false;
	
	getById('rulesLookupCoverageQualifier').value="";
	getById('rulesLookupCoverageQualifier').disabled=false
	getById('rulesLookupCoverageQualifier').className = 'textInput';
	
//enable all end				
}

function enableAllFieldsWithBlankValues(){
//	getById('rulesLookupIssueState').value="";
	getById('rulesLookupIssueState').disabled=false
	getById('rulesLookupIssueState').className = 'textInput';
	
	getById('rulesLookupAdvancePlanCode').value="";
	getById('rulesLookupAdvancePlanCode').disabled=false
	getById('rulesLookupAdvancePlanCode').className = 'textInput';	
		
	getById('rulesLookupPayCode').value="";
	getById('rulesLookupPayCode').disabled=false
	getById('rulesLookupPayCode').className = 'textInput';
	
	getById('planCode').value="";
	getById('planCode').disabled=false
	getById('planCode').className = 'textInput';
	
	getById('rulesLookupCoveragePlanCode').value="";
	getById('rulesLookupCoveragePlanCode').disabled=false
	getById('rulesLookupCoveragePlanCode').className = 'textInput';
	
	//getById('rulesLookupPremiumCategory').value="";
	getById('rulesLookupPremiumCategory').disabled=false
	getById('rulesLookupPremiumCategory').className = 'textInput';
	
	//getById('rulesLookupChargebackEvent').value="";
	//getById('rulesLookupChargebackEvent').disabled=false
	//getById('rulesLookupChargebackEvent').className = 'textInput';
			
	getById('rulesLookupCommRateVarCode').disabled=false
	getById('rulesLookupCommRateVarCode').className = 'textInput';
	
//	getById('rulesLookupCommRateCode').disabled=false
//	getById('rulesLookupCommRateCode').className = 'textInput';
	
	getById('rulesLookupLookccpa').value="";
	getById('rulesLookupLookccpa').disabled=false
	getById('rulesLookupLookccpa').className = 'textInput';	
	
	getById('contractType').value="";
	getById('contractType').disabled=false
	getById('contractType').className = 'textInput';

	getById('rulesLookupCommOption').value="";
	getById('rulesLookupCommOption').disabled=false
	getById('rulesLookupCommOption').className = 'textInput';

	getById('rulesLookupRole').value="";
	getById('rulesLookupRole').disabled=false
	getById('rulesLookupRole').className = 'textInput';

    getById('rulesLookupIssueAge').value="";
	getById('rulesLookupIssueAge').disabled=false
	getById('rulesLookupIssueAge').className = 'textInput';

	getById('rulesLookupSexCode').value="";
	getById('rulesLookupSexCode').disabled=false
	getById('rulesLookupSexCode').className = 'textInput';

	getById('rulesLookupLevelInd').value="";
	getById('rulesLookupLevelInd').disabled=false
	getById('rulesLookupLevelInd').className = 'textInput';

	getById('rulesLookupStatutoryCompanyCode').value="";
	getById('rulesLookupStatutoryCompanyCode').disabled=false
	getById('rulesLookupStatutoryCompanyCode').className = 'textInput';

	getById('rulesLookupAdvancePlanCode').value="";
	getById('rulesLookupAdvancePlanCode').disabled=false
	getById('rulesLookupAdvancePlanCode').className = 'textInput';

	getById('rulesLookupNumOfLives').value="";
	getById('rulesLookupNumOfLives').disabled=false
	getById('rulesLookupNumOfLives').className = 'textInput';

	getById('rulesLookupBusinessType').value="";
	getById('rulesLookupBusinessType').disabled=false
	getById('rulesLookupBusinessType').className = 'textInput';

	getById('rulesLookupPremClassCode').value="";
	getById('rulesLookupPremClassCode').disabled=false
	getById('rulesLookupPremClassCode').className = 'textInput';

	getById('rulesLookupSpecialClassCode').value="";
	getById('rulesLookupSpecialClassCode').disabled=false
	getById('rulesLookupSpecialClassCode').className = 'textInput';

	getById('rulesLookupFundNumber').value="";
	getById('rulesLookupFundNumber').disabled=false
	getById('rulesLookupFundNumber').className = 'textInput';

	getById('rulesLookupDuration').value="";
	getById('rulesLookupDuration').disabled=false
	getById('rulesLookupDuration').className = 'textInput';
	
	getById('rulesLookupPaynameType').value="";
	getById('rulesLookupPaynameType').disabled=false
	getById('rulesLookupPaynameType').className = 'textInput';
	
	getById('rulesLookupIntpremiumIndicator').value="";
	getById('rulesLookupIntpremiumIndicator').disabled=false
	getById('rulesLookupIntpremiumIndicator').className = 'textInput';
	
//enable all end				
}

function enableIndicators(){
	getById('rulesLookupSelectOverrideIndicator').checked=false 
	getById('rulesLookupTerminatedIndicator').checked=false
	getById('rulesLookupTerminatedIndicator').disabled=false 
	getById('rulesLookupSelectOverrideIndicator').disabled=false
	getById('rulesLookupExpenseAllownceIndicator').checked=false
	getById('rulesLookupExpenseAllownceIndicator').disabled=false 
	
	getById('rulesLookupReferralfeeIndicator').checked=false
	getById('rulesLookupReferralfeeIndicator').disabled=false 
}

function isPlancodeEmpty(){
	
	if(!(getById('rulesLookupCoverageQualifier').disabled)){
		if(getById('rulesLookupCoverageQualifier').value == "00" || getById('rulesLookupCoverageQualifier').value == "0"){
			 alert("Value of Coverage Qualifier should be greater than 00");
			 return false;
		 }
	}
	
	/*if(getById('rulesLookupTrxType').value != "" && getById('rulesLookupEffDate').value != "" && getById('planCode').value == ""){
		var answer = confirm ("You've not provided the plan code in search criteria. This will fetch all the matching plan codes.Are you sure you want to continue?")
		if (answer)
			 document.mainform.submit();
		else
			return false;
	} else		
	{
		document.mainform.submit();
	}*/
	return true;
}
function commRateSelection(){
	
	if(getCheckedRadioByName("rulesLookupCommRateIndicator") != null){
		var nameType = getCheckedRadioByName("rulesLookupCommRateIndicator").value;
		if(nameType == "E"){
			commRateElementSelection();
		}else if(nameType == "P"){
			commRatePercentSelection();
		}
	}
}

