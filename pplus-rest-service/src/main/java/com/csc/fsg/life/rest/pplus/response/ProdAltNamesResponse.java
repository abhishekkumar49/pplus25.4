package com.csc.fsg.life.rest.pplus.response;

import java.util.List;

import com.csc.fsg.life.rest.pplus.model.ProducerAltNames;

/* Modifications : ENH1359 */

public class ProdAltNamesResponse extends PPlusBaseResponse {
	
	private List<ProducerAltNames> prodAltNamesList;

	public List<ProducerAltNames> getProdAltNameList() {
		return prodAltNamesList;
	}

	public void setProdAltNameList(List<ProducerAltNames> prodAltNamesList) {
		this.prodAltNamesList = prodAltNamesList;
	}
}
