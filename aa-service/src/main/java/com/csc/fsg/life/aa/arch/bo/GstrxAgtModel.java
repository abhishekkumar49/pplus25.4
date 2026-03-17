package com.csc.fsg.life.aa.arch.bo;

import com.csc.fsg.life.biz.meta.MetaData;

public interface GstrxAgtModel {

	@MetaData (size=8)
	public Long getSeqNum() ;
	
	public void setSeqNum(Long seqNum) ;
	
	@MetaData (size=10)
	public String getL1AgtId() ;
	
	public void setL1AgtId(String l1AgtId) ;
	
	@MetaData (size=3)
	public String getL1AgtPro() ;
	
	public void setL1AgtPro(String l1AgtPro) ;
	
	@MetaData (size=5)
	public Double getCommPct1st() ;
	
	public void setCommPct1st(Double commPct1st) ;
	
	@MetaData (size=5)
	public Double getCommPctRnl() ;
	
	public void setCommPctRnl(Double commPctRnl) ;
	
	@MetaData (size=5)
	public Double getProdPct1st() ;
	
	public void setProdPct1st(Double prodPct1st) ;
	
	@MetaData (size=5)
	public Double getProdPctRnl() ;
	
	public void setProdPctRnl(Double prodPctRnl) ;

}
