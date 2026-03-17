package com.csc.fsg.life.rest.pplus.model;

import java.sql.Timestamp;
import java.util.Date;

/* Modifications:  ENH1359 */

public class DistributorProdLine extends ResourceWrapper {

	protected String productLine;
	protected String lastChangedBy;
	protected Date lastChangedDate;
	protected Timestamp time;

	public String getProductLine() {
		return productLine;
	}

	public void setProductLine(String productLine) {
		this.productLine = productLine;
	}

	public String getLastChangedBy() {
		return lastChangedBy;
	}

	public void setLastChangedBy(String lastChangedBy) {
		this.lastChangedBy = lastChangedBy;
	}

	public Date getLastChangedDate() {
		return lastChangedDate;
	}

	public void setLastChangedDate(Date lastChangedDate) {
		this.lastChangedDate = lastChangedDate;
	}

	public Timestamp getTime() {
		return time;
	}

	public void setTime(Timestamp time) {
		this.time = time;
	}

}
