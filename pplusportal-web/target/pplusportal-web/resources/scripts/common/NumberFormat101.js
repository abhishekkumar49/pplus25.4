/* Modifications: CCCV-D973, WMA-529, WMA-2658, T0221, WMA-2712 */
<!--
/*
 * NumberFormat v1.01
 * 20-July-2001
 * http://www.mredkj.com
 */

/*
 * NumberFormat -The constructor
 * num - The number to be formatted
 */

 /*
 *File modified to add Maximum number of digits allowed and set control for focus
 *Bhaskar
 */
function NumberFormat(num)
{
	// member variables
	this.num;
	this.isCommas;
	this.isCurrency;
	this.currencyPrefix;
	this.isPercent;
	this.percentSuffix;
	this.places;
	this.maxNum;
	this.control;
	this.successFlag = false;
	this.pctGreater100 = false;
	this.suppressAlerts = false;

	// external methods
	this.setNumber = setNumberNF;
	this.toUnformatted = toUnformattedNF;
	this.setCommas = setCommasNF;
	this.setCurrency = setCurrencyNF;
	this.setCurrencyPrefix = setCurrencyPrefixNF;
	this.setPercent = setPercentNF;
	this.setPercentSuffix = setPercentSuffixNF;
	this.setPlaces = setPlacesNF;
	this.setMaxNum = setMaxNumNF;
	this.setControl = setControlNF;
	this.toFormatted = toFormattedNF;
	this.displayMsg = displayMsgNF;
	this.setSuppressAlerts = setSuppressAlertsNF;

	// internal methods
	this.getRounded = getRoundedNF;
	this.preserveZeros = preserveZerosNF;

	// setup defaults
	this.setNumber((num==null) ? 0 : num);
	this.setCommas(true);
	this.setCurrency(false);
	this.setPercent(false);
	this.setCurrencyPrefix('$');
	this.setPercentSuffix('%');
	this.setPlaces(2);
	this.setMaxNum(9);
}

/**
   Display function.  Use the custom function override to
   override the aler(); default behavior.
**/
function displayMsgNF(str)
{
	if (this.suppressAlerts)
		return;
	
	if (typeof displayMsgFunc == "undefined")
		alert(str);
	else if (displayMsgFunc == null)
		alert(str);
	else
		displayMsgFunc(str);
}

/*
 * setControl - Html control
 * 
 */
function setControlNF(con)
{
	this.control = con;
}

/*
 * setNumber - Sets the number
 * num - The number to be formatted
 */
function setNumberNF(num)
{
	this.num = num;
	
}

/*
* setMaxNum - allows max digts for the number
* i.e 9 digits , 11 digits
*/
function setMaxNumNF(max)
{
	this.maxNum = max;
}
/*
 * toUnformatted - Returns the number as is (a number)
 */
function toUnformattedNF()
{
	return (this.num);
}

/*
 * setCommas - Sets a switch that indicates if there should be commas
 * isC - true, if should be commas; false, if no commas
 */
function setCommasNF(isC)
{
	this.isCommas = isC;
}

/*
 * setCurrency - Sets a switch that indicates if should be displayed as currency
 * isC - true, if should be currency; false, if not currency
 */
function setCurrencyNF(isC)
{
	this.isCurrency = isC;
}

function setSuppressAlertsNF(suppressAlerts)
{
	this.suppressAlerts = suppressAlerts;
}
 
/*
 * setCurrencyPrefix - Sets the symbol that precedes currency.
 * cp - The symbol
 */
function setCurrencyPrefixNF(cp)
{
	this.currencyPrefix = cp;
}

/*
 * setCurrency - Sets a switch that indicates if should be displayed as currency
 * isC - true, if should be currency; false, if not currency
 */
function setPercentNF(isP)
{
	this.isPercent = isP;
}

/*
 * setCurrencyPrefix - Sets the symbol that precedes currency.
 * cp - The symbol
 */
function setPercentSuffixNF(ps)
{
	this.percentSuffix = ps;
}

/*
 * setPlaces - Sets the precision of decimal places
 * p - The number of places. Any number of places less than or equal to zero is considered zero.
 */
function setPlacesNF(p)
{
	this.places = p;
}

/*
 * toFormatted - Returns the number formatted according to the settings (a string)
 */
function toFormattedNF(noWarnings)
{
	var pos;	
	var minpos;
	var minStr;
	var nNum = this.num; // v1.0.1 - number as a number
	var max = this.maxNum; // maximum digits allowed
	var min = this.places;
	var obj = this.control; // html element
	var nStr;            // v1.0.1 - number as a string
	
	// round decimal places
	//nNum = this.getRounded(nNum);
	var signcheck = ("" + nNum).substring(0,1);
	if (signcheck == '-') {
		nStr = ("" + nNum).substring(1);
	    nStr = this.preserveZeros(nStr);
	}
	else
	    nStr = this.preserveZeros(nNum);

	// For values corresponding to fields defined with no digits
	// to the left of decimal point, e.g. PIC V9(6), strip the leading zeros
	if (max === 0) 
		nStr = nStr.replace(/^0+\./, ".");

	if (this.isCommas) {
		pos = nStr.indexOf('.');
		if (pos == -1) {
			pos = nStr.length;
		}
		if (pos >= 0) {
			var decimalPointOffset = pos;
			if (pos === 0) {
				nStr = '0' + nStr;
				pos = 1;
			}
			minStr = nStr.substring(pos+1,nStr.length);				
			minpos = minStr.length;
			if(decimalPointOffset > max){
				if (noWarnings == false){
					this.displayMsg("You cannot enter more than "+ max + " digits");				
					indicateField(obj, false, true);
				}
				return this.num;
			}
			// checking if percentage is not greater then 100
			if (this.isPercent) {
				var perStr = nStr.substring(0,pos);								
				if (perStr > 100) {
					if (noWarnings == false){
						this.displayMsg("Percentage cannot be more than 100");
						indicateField(obj, false, true);
					}
					this.pctGreater100 = true;
					return this.num;
				}
				if (perStr  == 100) {	
					if (minStr > 0){
						if (noWarnings == false) {
							this.displayMsg("Percentage cannot be more than 100");
							indicateField(obj, false, true);
						}
						this.pctGreater100 = true;
						return this.num;						
					}
				}
			}	
		}
		
		while (pos > 0) {
			pos -= 3;
			if (pos <= 0) break;
			nStr = nStr.substring(0,pos) + ',' + nStr.substring(pos, nStr.length);
		}
		
		if (minpos > min) {
			if (noWarnings == false){
				if (min == 0) {
					this.displayMsg("No decimal places allowed. ");				
					indicateField(obj, false, true);
				}
				else {					
					this.displayMsg("You cannot enter more than "+ min + " decimal");				
					indicateField(obj, false, true);
				}					
			}
			return this.num;
		}
		
		
	}
	else{
		pos = nStr.indexOf('.');
		if (pos == -1)
			pos = nStr.length;
			
		if (pos >= 0) {
			var decimalPointOffset = pos;
			if (pos === 0) {
				nStr = '0' + nStr;
				pos = 1;
			}
			minStr = nStr.substring(pos+1,nStr.length);		
			minpos = minStr.length;			
			if (decimalPointOffset > max){
				if (noWarnings == false){
					this.displayMsg("You cannot enter more than "+ max + " digits");				
					indicateField(obj, false, true);
				}
				return this.num;
			}
			// checking if percentage is not greater then 100
			if (this.isPercent) {
				var perStr = nStr.substring(0,pos);								
				if (perStr > 100) {
					if (noWarnings == false){
						this.displayMsg("Percentage cannot be more than 100");
						indicateField(obj, false, true);
					}
					this.pctGreater100 = true;
					return this.num;
				}
				if (perStr  == 100) {
					if (minStr > 0) {
						if (noWarnings == false) {
							this.displayMsg("Percentage cannot be more than 100");
							indicateField(obj, false, true);
						}
						this.pctGreater100 = true;
						return this.num;						
					}
				}
			}	
		}
		if (minpos > min) {
			if (noWarnings == false) {
				if(min == 0) {
					this.displayMsg("No decimal places allowed. ");				
					indicateField(obj, false, true);
				}
				else {
					this.displayMsg("You cannot enter more than "+ min + " decimal");				
					indicateField(obj, false, true);
				}					
			}
			return this.num;
		}
	}

	if (this.isCurrency) {
		// add dollar sign in front
		nStr = this.currencyPrefix + nStr;
	}
	else if(this.isPercent) {
		// percent sign in back		
		nStr = nStr+this.percentSuffix;
	}
	
	nStr = (nNum < 0) ? "(" + nStr + ")" : nStr; // v1.0.1

	this.successFlag = true;
	return (nStr);
}

/*
 * getRounded - Used internally to round a value
 * val - The number to be rounded
 */
function getRoundedNF(val)
{
	var factor;
	var i;

	// round to a certain precision
	factor = 1;
	for (i=0; i<this.places; i++) {	
	    factor *= 10; 
	}
	val *= factor;
	val = Math.round(val);
	val /= factor;

	return (val);
}

/*
 * preserveZeros - Used internally to make the number a string
 * 	that preserves zeros at the end of the number
 * val - The number
 */
function preserveZerosNF(val)
{
	var i;

	// make a string - to preserve the zeros at the end
	val = val + '';
	if (this.places <= 0) return val; // leave now. no zeros are necessary - v1.0.1 less than or equal
	
	var decimalPos = val.indexOf('.');
	if (decimalPos == -1){
		val += '.';
		for (i=0; i<this.places; i++) {
			val += '0';
		}
	}
	else{
		var actualDecimals = (val.length - 1) - decimalPos;
		var difference = this.places - actualDecimals;
		for (i=0; i<difference; i++) {
			val += '0';
		}
	}
	
	return val;
}
//-->
