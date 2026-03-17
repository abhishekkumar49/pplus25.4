/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOBMO*/
package com.csc.fsg.life.pw.web.io.descriptor.cd;
import com.csc.fsg.life.pw.web.io.Row;

/* Modifications : ENH1152 */

public class TOBMORow extends Row {
public  	String	companyCode;
public 	String	 getCompanyCode() {	return companyCode;}
public void setCompanyCode(	String	newCompanyCode) {companyCode = newCompanyCode;}
public  	String	userId;
public 	String	 getUserId() {	return userId;}
public void setUserId(	String	newUserId) {userId = newUserId;}
public  	String	transactionCode;
public 	String	 getTransactionCode() {	return transactionCode;}
public void setTransactionCode(	String	newTransactionCode) {transactionCode = newTransactionCode;}
public  	String	effectiveDate;
public 	String	 getEffectiveDate() {	return effectiveDate;}
public void setEffectiveDate(	String	newEffectiveDate) {effectiveDate = newEffectiveDate;}
public  	String	userArea;
public 	String	 getUserArea() {	return userArea;}
public void setUserArea(	String	newUserArea) {userArea = newUserArea;}
public  	String	limitAmount;
public 	String	 getLimitAmount() {	return limitAmount;}
public void setLimitAmount(	String	newLimitAmount) {limitAmount = newLimitAmount;}
}
/*------------End  TOBMOTableRowDescp.java-----------*/
