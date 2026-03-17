package com.csc.fsg.life.aa.arch.bo;

import org.apache.ibatis.type.Alias;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

@Scope("prototype")
@Component("natrxAgtModel")
@Alias("NATRX_AGT")
public class NatrxAgtModelImpl extends BaseBusinessObject implements NatrxAgtModel {

	private Long seqNum;
	private String retAgentRole;
	private String retAgentID;
	private String retAgentPro;
	private Double retAmount;
	private String retJournalInd;
	
	public NatrxAgtModelImpl(){
		
	}
	
	public NatrxAgtModelImpl(NatrxAgtModel natrxAgtModel) {
		seqNum = natrxAgtModel.getSeqNum();
		retAgentRole = natrxAgtModel.getRetAgentRole();
		retAgentID = natrxAgtModel.getRetAgentID();
		retAgentPro = natrxAgtModel.getRetAgentPro();
		retAmount = natrxAgtModel.getRetAmount();
		retJournalInd = natrxAgtModel.getRetJournalInd();
	}
	
	public Long getSeqNum() {
		return seqNum;
	}
	public void setSeqNum(Long seqNum) {
		this.seqNum = seqNum;
	}
	public String getRetAgentRole() {
		return retAgentRole;
	}
	public void setRetAgentRole(String retAgentRole) {
		this.retAgentRole = retAgentRole;
	}
	public String getRetAgentID() {
		return retAgentID;
	}
	public void setRetAgentID(String retAgentID) {
		this.retAgentID = retAgentID;
	}
	public String getRetAgentPro() {
		return retAgentPro;
	}
	public void setRetAgentPro(String retAgentPro) {
		this.retAgentPro = retAgentPro;
	}
	public Double getRetAmount() {
		return retAmount;
	}
	public void setRetAmount(Double retAmount) {
		this.retAmount = retAmount;
	}
	public String getRetJournalInd() {
		return retJournalInd;
	}
	public void setRetJournalInd(String retJournalInd) {
		this.retJournalInd = retJournalInd;
	}

	public String toString() {
		StringBuffer buf = new StringBuffer();
		buf.append("\nsequenceNum: ");
		buf.append(seqNum);
		buf.append("\nretAgentRole: ");
		buf.append(retAgentRole);
		buf.append("\nretAgentId: ");
		buf.append(retAgentID);
		buf.append("\nretAgentPro: ");
		buf.append(retAgentPro);
		buf.append("\nretAmount: ");
		buf.append(retAmount);
		buf.append("\nretJournalInd: ");
		buf.append(retJournalInd);
		return buf.toString();
	}
	
	
}
