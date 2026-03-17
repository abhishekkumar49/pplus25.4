package com.csc.fsg.life.rest.pplus.response;

import com.csc.fsg.life.rest.pplus.model.ProducerMasterRecordChange;

/* Modifications : ENH 1359 */

public class MasterRecordChangeResponse extends PPlusBaseResponse {

	private ProducerMasterRecordChange MasterRecordChangeList;

	public ProducerMasterRecordChange getMasterRecordChangeList() {
		return MasterRecordChangeList;
	}

	public void setMasterRecordChangeList(ProducerMasterRecordChange masterRecordChangeList) {
		MasterRecordChangeList = masterRecordChangeList;
	}
}
