//Modification : PPLUSDEV-7498
function initCustom()
{
	// TODO initial condition handling
}

function call()
{
	document.mainform.submit();
}


function enableButtons()
{
	if(getById("fieldChangeInd").value == "true"){
		getById("producerAddBtn").disabled=false;
	}else{
		getById("producerAddBtn").disabled=true;
	}
	
	if(getById("autoProducerId").value == "Y" ){
		if(getById("mainform:producerProducerId").value != "" ){
			getById("mainform:producerProducerId").value = "";
		}
	}
}

