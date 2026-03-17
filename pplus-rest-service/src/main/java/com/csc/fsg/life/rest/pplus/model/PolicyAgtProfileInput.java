package com.csc.fsg.life.rest.pplus.model;

/* Modifications: ENH1359 */

public class PolicyAgtProfileInput {

    private String l1AgtId;
    private String l1AgtPro;
	private Double commPct1st;
    private Double commPctRnl;
	private Double prodPct1st;
    private Double prodPctRnl;
    private String salesGroup;
    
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
	
	public String getSalesGroup() {
		return salesGroup;
	}
	
	public void setSalesGroup(String salesGroup) {
		this.salesGroup = salesGroup;
	}
}
