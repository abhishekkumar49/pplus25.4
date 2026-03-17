package com.csc.fsg.life.aa.arch.bo;

import org.apache.ibatis.type.Alias;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Scope("prototype")
@Component("eatrxAgtModel")
@Alias("EATRX_AGT")
public class EatrxAgtModelImpl implements EatrxAgtModel{

	private Long seqNo;
    private String l1AgtId;
    private String l1AgtPro;
	private Double commPct1st;
    private Double commPctRnl;
	private Double prodPct1st;
    private Double prodPctRnl;
    
    public EatrxAgtModelImpl(){
    	
    }
    
public EatrxAgtModelImpl(EatrxAgtModel model) {
		
		seqNo = model.getSeqNo();
		l1AgtId = model.getL1AgtId();
		l1AgtPro = model.getL1AgtPro();
		commPct1st = model.getCommPct1st();
		commPctRnl = model.getCommPctRnl();
		prodPct1st = model.getProdPct1st();
		prodPctRnl = model.getProdPctRnl();
	}
	
	public Long getSeqNo() {
		return seqNo;
	}
	public void setSeqNo(Long seqNo) {
		this.seqNo = seqNo;
	}
	public String getL1AgtId() {
		return l1AgtId;
	}
	public void setL1AgtId(String l1AgtId) {
		this.l1AgtId = l1AgtId;
	}
	public String getL1AgtPro() {
		return l1AgtPro;
	}
	public void setL1AgtPro(String l1AgtPro) {
		this.l1AgtPro = l1AgtPro;
	}
	public Double getCommPct1st() {
		return commPct1st;
	}
	public void setCommPct1st(Double commPct1st) {
		this.commPct1st = commPct1st;
	}
	public Double getCommPctRnl() {
		return commPctRnl;
	}
	public void setCommPctRnl(Double commPctRnl) {
		this.commPctRnl = commPctRnl;
	}
	public Double getProdPct1st() {
		return prodPct1st;
	}
	public void setProdPct1st(Double prodPct1st) {
		this.prodPct1st = prodPct1st;
	}
	public Double getProdPctRnl() {
		return prodPctRnl;
	}
	public void setProdPctRnl(Double prodPctRnl) {
		this.prodPctRnl = prodPctRnl;
	}
    
	public String toString()
    {
        StringBuffer buf = new StringBuffer();
        //-----------\
        buf.append("\nseqNo: ");
        buf.append(seqNo);
        buf.append("\nl1AgtId: ");
        buf.append(l1AgtId);
        buf.append("\nl1AgtPro: ");
        buf.append(l1AgtPro);
        buf.append("\ncommPct1st: ");
        buf.append(commPct1st);
        buf.append("\ncommPctRnl: ");
        buf.append(commPctRnl);
        buf.append("\nprodPct1st: ");
        buf.append(prodPct1st);
        buf.append("\nprodPctRnl: ");
        buf.append(prodPctRnl);
        return buf.toString();
    }
}
