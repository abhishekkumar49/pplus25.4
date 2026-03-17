package com.csc.fsg.life.aa.arch.bo;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

public interface NatrxAgtModel  extends UserContextAware {

	@MetaData (size=8)
	public Long getSeqNum() ;
	
	public void setSeqNum(Long seqNum) ;
	
	@MetaData (size=2)
	public String getRetAgentRole() ;
	
	public void setRetAgentRole(String retAgentRole) ;
	
	@MetaData (size=10)
	public String getRetAgentID() ;
	
	public void setRetAgentID(String retAgentID) ;
	
	@MetaData (size=3)
	public String getRetAgentPro() ;
	
	public void setRetAgentPro(String retAgentPro) ;
	
	@MetaData (size=11)
	public Double getRetAmount() ;
	
	public void setRetAmount(Double retAmount) ;
	
	@MetaData (size=1)
	public String getRetJournalInd() ;
	
	public void setRetJournalInd(String retJournalInd) ;

	
}
