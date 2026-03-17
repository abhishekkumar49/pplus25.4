/* Modifications: CCCV-D973, WMA-529, T0221 */
/**
	Called when the text field of the Currency control is exited.
**/
function blurCurrencyControl(control,max,decimal,suppressAlerts)
{	
	var newNum = "";
	var num = control.value;
	if (num == "")
		return true;
	
	var isNegative = false;
	var prefix = num.substring(0, 1);
	if (prefix == "(")
		isNegative = true;
	
	for (var i = 0; i < num.length; i++) {
		if (num.charAt(i) == "$" 
			|| num.charAt(i) == "," 
			|| num.charAt(i) == "%" 
			|| num.charAt(i) == "("
			|| num.charAt(i) == ")") {
			continue;
		}
		newNum += num.charAt(i);		
	}
	
	if (isNegative)
		newNum = "-" + newNum;
	
	if (isNaN(newNum)) {
		if (!suppressAlerts)
			alert("Please type a valid number.");
		indicateField(control, true, true);
		return false;
	} else {
   		var numberTest = new NumberFormat(newNum);
   		numberTest.setControl(control);  	
   		numberTest.setPlaces(decimal);
   		numberTest.setCurrency(true);
   		numberTest.setMaxNum(max);   
   		numberTest.setCurrency(true);
   		numberTest.setSuppressAlerts(suppressAlerts);
   		
		control.value = numberTest.toFormatted(false);
		if (!numberTest.successFlag)
			return false;
   	}
	return true;
}