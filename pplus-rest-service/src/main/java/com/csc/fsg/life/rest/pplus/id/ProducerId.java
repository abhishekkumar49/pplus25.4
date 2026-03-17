package com.csc.fsg.life.rest.pplus.id;

import com.csc.fsg.life.rest.encryption.InvalidEncryptedValueException;
import com.csc.fsg.life.rest.encryption.aes.EncryptionProvider;
import com.csc.fsg.life.rest.exception.BadRequestException;

/* Modifications: ENH1332 */

public class ProducerId
	extends BaseId
{
	private String companyCode = null;
	private String producerId = null;
	private String encryptedId = null;

	public ProducerId(String companyCode, String producerId)
	{
		if (companyCode == null || companyCode.trim().length() == 0)
			throw new IllegalArgumentException("Unable to create an instance of Producer Id: missing companyCode");

		if (producerId == null || producerId.trim().length() == 0)
			throw new IllegalArgumentException("Unable to create an instance of Producer Id: missing producerId");

		this.companyCode = companyCode.trim();
		this.producerId = producerId.trim();

		StringBuilder buf = new StringBuilder();
		buf.append(this.companyCode);
		buf.append(DELIMITER);
		buf.append(this.producerId);

		String compositeKey = buf.toString();
		encryptedId = EncryptionProvider.getInstance().encrypt(compositeKey);
	}

	public ProducerId(String encryptedId)
	{
		if (encryptedId == null)
			throw new IllegalArgumentException("Unable to create an instance of Producer ID: missing encryptedId");

		this.encryptedId = encryptedId;
		String compositeKey = null;
		try {
			compositeKey = EncryptionProvider.getInstance().decrypt(this.encryptedId);
		}
		catch (InvalidEncryptedValueException e) {
			throw new BadRequestException("Invalid Contract Id");
		}

		String[] keyComponents = compositeKey.split(DELIMITER, -1);
		if (keyComponents.length != 2)
			throw new IllegalArgumentException("Unable to create an instance of Producer ID: invalid contents of encryptedId");

		companyCode = keyComponents[0];
		producerId = keyComponents[1];
	}

	public String getCompanyCode()
	{
		return companyCode;
	}

	public String getProducerId()
	{
		return producerId;
	}

	public String getEncryptedId()
	{
		return encryptedId;
	}
}
