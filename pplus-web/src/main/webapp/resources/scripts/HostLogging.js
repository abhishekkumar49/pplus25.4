/* Modifications: T0190, PPLUS-659 */
function adjustWidth()
{
    self.moveTo(0,0);

    if (document.all) {
    	self.resizeTo(screen.availWidth,screen.availHeight);
    } else {
      if (top.window.outerHeight < screen.availHeight || top.window.outerWidth < screen.availWidth) {
    	  self.outerHeight = screen.availHeight;
    	  self.outerWidth = screen.availWidth;
      }
    }
}

function hostLogOnClick()
{
	if (!isRowSelected('LogItems')) {
        alert("Must select a log item in order to proceed.");
        return false;
    }
}

function maintenanceEventLogOnClick()
{
	if (!isRowSelected('MaintenanceEventLogItems')) {
        alert("Must select a log item in order to proceed.");
        return false;
    }
}

function transactionLogOnClick()
{
	if (!isRowSelected('TrxLogItems')) {
        alert("Must select a log item in order to proceed.");
        return false;
    }
}

function rulesLogOnClick()
{
	if (!isRowSelected('BusinessRuleLogItems')) {
        alert("Must select a log item in order to proceed.");
        return false;
    }
}

function extractLogOnClick()
{
	if (!isRowSelected('ExtractLogItems')) {
        alert("Must select a log item in order to proceed.");
        return false;
    }
}

function clearLogOnClick()
{
	if (!isRowSelected('TrxLogItems')) {
        alert("Must select a log item in order to proceed.");
        return false;
    }
	
	return confirm("Are you sure you want to clear all the log records with either the selected Policy Number or Agent Id?");
}

function clearMaintenanceEventLogOnClick()
{
	if (!isRowSelected('MaintenanceEventLogItems')) {
        alert("Must select a log item in order to proceed.");
        return false;
    }
	
	return confirm("Are you sure you want to clear all the log records with either the selected Policy Number or Agent Id or Agency Id or Tax Id?");
}