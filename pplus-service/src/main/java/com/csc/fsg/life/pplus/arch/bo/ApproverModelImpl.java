package com.csc.fsg.life.pplus.arch.bo;

/* Modifications: ENH1152 */

import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

public class ApproverModelImpl extends BaseBusinessObject implements ApproverModel {

	
	private String approverUserId;
	private Date approvalDate;
	
	public String getApproverUserId(){
		return approverUserId;
	}
	
	public void setApproverUserId(String approverUserId){
		this.approverUserId = approverUserId;
	}
	
	public Date getApprovalDate(){
		return this.approvalDate;
	}
	
	public void setApprovalDate(Date value){
		this.approvalDate = value;
	}
}
