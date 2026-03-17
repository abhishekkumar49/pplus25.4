/* Modifications: T0180, PPLUS-1505 */

function initCustomFinMain(){
	putZeroValues();
}

function onFinancialMaintenanceTabShow(){
	getById("selectedPanelIndex").value = FINANCIAL_MAINTENANCE;
	enableMainButton();
}

function enableMainButton(){
	if(getById("operationMain").value !="HIDE"){
		if((getById("fieldChangeInd").value == "true") && (getById("operationMain").value =="ADD"))		
			disableButtons(false,true,false);
		else if ((getById("fieldChangeInd").value == "true") && (getById("operationMain").value =="UPDATE"))		
			disableButtons(false,false,false);						
		else if(getById("operationMain").value =="ADD")
			disableButtons(true,true,true);
		else
			disableButtons(true,false,true);
	}
}

function financialMaintenancePrimDbCrCode_changed()
{
    if (getById("financialMaintenancePrimDbCrCode") == null)
    	return;
    if(getCheckedRadioInAccPanelByName("financialMaintenancePrimDbCrCode")==null)
    	disableField("financialMaintenancePrimaryAccount", true);
	else
		disableField("financialMaintenancePrimaryAccount", false);
	enableMainButton(); 
}
    
function financialMaintenanceSec1DbCrCode_changed()
{
	if (getById("financialMaintenanceSec1DbCrCode") == null)
		return;
	 if(getCheckedRadioInAccPanelByName("financialMaintenanceSec1DbCrCode")==null)
		 disableField("financialMaintenanceSecondary1Account", true);
	else
		disableField("financialMaintenanceSecondary1Account", false);

	enableMainButton(); 
}

function financialMaintenanceSec2DbCrCode_changed()
{
	if (getById("financialMaintenanceSec2DbCrCode") == null)
    	return;
	if (getCheckedRadioInAccPanelByName("financialMaintenanceSec2DbCrCode") == null)
  		disableField("financialMaintenanceSecondary2Account", true);
	else
		disableField("financialMaintenanceSecondary2Account", false);
	enableMainButton(); 
}

    
function financialMaintenanceDeffDbCrCode_changed()
{
	if (getById("financialMaintenanceDeffDbCrCode") == null)
    	return;
	if (getCheckedRadioInAccPanelByName("financialMaintenanceDeffDbCrCode") == null)
  		disableField("financialMaintenanceDeferredAccount", true);
	else
		disableField("financialMaintenanceDeferredAccount", false);

	enableMainButton(); 
}

function onSubmitFinMain(){
   	getById("zeroField").value="";
   	checkZeroValues("financialMaintenancePrimaryAccount");
   	checkZeroValues("financialMaintenanceSecondary1Account");
   	checkZeroValues("financialMaintenanceSecondary2Account");
   	checkZeroValues("financialMaintenanceDeferredAccount");

   	if(getById("zeroField").value!="")
   		getById("zeroField").value.replace(getById("zeroField").value.charAt(0),"");
}

function onDeleteFinMain(){
   	getById("zeroField").value="";
   	checkZeroValues("financialMaintenancePrimaryAccount");
   	checkZeroValues("financialMaintenanceSecondary1Account");
   	checkZeroValues("financialMaintenanceSecondary2Account");
   	checkZeroValues("financialMaintenanceDeferredAccount");

   	if(getById("zeroField").value!="")
   		getById("zeroField").value.replace(getById("zeroField").value.charAt(0),"");
}

function checkZeroValues(id){
	if(getById(id).value=="0.00")
		getById("zeroField").value=getById("zeroField").value+"|"+id;
}

function putZeroValues(){
	var obj = new Array();
	obj=getById("zeroField").value.split("|");
	for(var i=1;i<obj.length;i++){
		getById(obj[i]).value="0.00";
	}
}

function leaveFinancialMaintenanceTab(){
   enableMainButton();
   financialMaintenancePrimDbCrCode_changed();
   financialMaintenanceSec1DbCrCode_changed();
   financialMaintenanceSec2DbCrCode_changed();
   financialMaintenanceDeffDbCrCode_changed();
}