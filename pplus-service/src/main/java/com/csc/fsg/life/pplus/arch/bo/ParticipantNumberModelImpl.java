package com.csc.fsg.life.pplus.arch.bo;

import org.apache.ibatis.type.Alias;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/* Modifications: ENH1319 */

@Alias("CO_PART_NUM")
public class ParticipantNumberModelImpl extends BaseBusinessObject implements ParticipantNumberModel {
	private String companyCode;
	private String statCompanycode;
	private String extractType;
	private String partNumber;

	/**
	 * Creates a new DtrxModelImpl object.
	 **/
	public ParticipantNumberModelImpl() {
	}

	public void init(UserContext userContext) throws BusinessObjectException {
		if (isInitialized())
			return;

		setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	public ParticipantNumberModelImpl(ParticipantNumberModel model) {
		companyCode = model.getCompanyCode();
		statCompanycode = model.getStatCompanycode();
		extractType = model.getExtractType();
		partNumber = model.getPartNumber();
	}

	public String getStatCompanycode() {
		return statCompanycode;
	}

	public void setStatCompanycode(String statCompanycode) {
		this.statCompanycode = statCompanycode;
	}

	public String getExtractType() {
		return extractType;
	}

	public void setExtractType(String extractType) {
		this.extractType = extractType;
	}

	public String getPartNumber() {
		return partNumber;
	}

	public void setPartNumber(String partNumber) {
		this.partNumber = partNumber;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String toString() {
		StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
		buf.append(companyCode);
		buf.append("\nstatCompanycode: ");
		buf.append(statCompanycode);
		buf.append("\nextractType: ");
		buf.append(extractType);
		buf.append("\npartNumber: ");
		buf.append(partNumber);
		return buf.toString();
	}

}
