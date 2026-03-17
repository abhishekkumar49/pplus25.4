package com.csc.fsg.life.aa.arch.bo;

import com.csc.fsg.life.biz.meta.MetaData;

public interface EatrxAgtModel {

	public Long getSeqNo();
	
	public void setSeqNo(Long seqNo);
	
	@MetaData (size=10)
	public String getL1AgtId();
	
	public void setL1AgtId(String l1AgtId);
	
	@MetaData (size=3)
	public String getL1AgtPro();
	
	public void setL1AgtPro(String l1AgtPro);
	
	public Double getCommPct1st();
	
	public void setCommPct1st(Double commPct1st);
	
	public Double getCommPctRnl();
	
	public void setCommPctRnl(Double commPctRnl);
	
	public Double getProdPct1st();
	
	public void setProdPct1st(Double prodPct1st);
	
	public Double getProdPctRnl();
	
	public void setProdPctRnl(Double prodPctRnl);
}
