package com.csc.fsg.life.rest.pplus.id;

import com.csc.fsg.life.rest.encryption.InvalidEncryptedValueException;
import com.csc.fsg.life.rest.encryption.aes.EncryptionProvider;
import com.csc.fsg.life.rest.exception.BadRequestException;

/* Modifications: ENH1332 */

public class AddressId extends BaseId {

	private String encryptedId = null;
	private String addressType = null;
	
	public AddressId(){
		
	}

	public AddressId(String addressType)
	{
		if (addressType == null || addressType.trim().length() == 0)
			throw new IllegalArgumentException("Unable to create an instance of Producer Id: missing addressType");

		this.addressType = addressType.trim();

		StringBuilder buf = new StringBuilder();
		buf.append(this.addressType);

		String compositeKey = buf.toString();
		encryptedId = EncryptionProvider.getInstance().encrypt(compositeKey);
	}

	public String decryption(String encryptedId)
	{
		if (encryptedId == null)
			throw new IllegalArgumentException("Unable to create an instance of Producer ID: missing encryptedId");

		this.encryptedId = encryptedId;
		String compositeKey = null;
		try {
			compositeKey = EncryptionProvider.getInstance().decrypt(this.encryptedId);
		}
		catch (InvalidEncryptedValueException e) {
			throw new BadRequestException("Invalid Address Id");
		}

		String[] keyComponents = compositeKey.split(DELIMITER, -1);
		if (keyComponents.length != 1)
			throw new IllegalArgumentException("Unable to create an instance of Producer ID: invalid contents of encryptedId");

		addressType = keyComponents[0];
		return addressType;
	}

	
	public String getEncryptedId()
	{
		return encryptedId;
	}
	
	public String getAddressType(){
		return addressType;
	}

}
