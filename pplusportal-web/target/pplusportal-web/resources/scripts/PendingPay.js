/* Modifications: PPLUSDEV-11092 */

function enablePolicy() {
	if (getById("searchType2").value == "E") {
		disableField("mainform:policy_input", false);
	} else {
		disableField("mainform:policy_input", true);
	}
}