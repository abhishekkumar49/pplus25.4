package com.csc.fsg.life.aa.arch.bo;

import org.apache.ibatis.type.Alias;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Scope("prototype")
@Component("gstrxAgtModel")
@Alias("GSTRX_AGT")
public class GstrxAgtModelImpl implements GstrxAgtModel {

	private Long seqNum;
	private String l1AgtId;
	private String l1AgtPro;
	private Double commPct1st;
	private Double commPctRnl;
	private Double prodPct1st;
	private Double prodPctRnl;

	public GstrxAgtModelImpl() {

	}

	public GstrxAgtModelImpl(GstrxAgtModel gstrxAgtModel) {
		seqNum = gstrxAgtModel.getSeqNum();
		l1AgtId = gstrxAgtModel.getL1AgtId();
		l1AgtPro = gstrxAgtModel.getL1AgtPro();
		commPct1st = gstrxAgtModel.getCommPct1st();
		commPctRnl = gstrxAgtModel.getCommPctRnl();
		prodPct1st = gstrxAgtModel.getProdPct1st();
		prodPctRnl = gstrxAgtModel.getProdPctRnl();
	}

	public Long getSeqNum() {
		return seqNum;
	}

	public void setSeqNum(Long seqNum) {
		this.seqNum = seqNum;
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

	public String toString() {
		StringBuffer buf = new StringBuffer();
		buf.append("\nsequenceNum: ");
		buf.append(seqNum);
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
