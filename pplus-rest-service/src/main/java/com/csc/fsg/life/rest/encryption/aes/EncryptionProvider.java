package com.csc.fsg.life.rest.encryption.aes;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Base64;
import java.util.Base64.Decoder;
import java.util.Base64.Encoder;

import jakarta.annotation.PostConstruct;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.csc.fsg.life.rest.config.CustomPropertyManager;
import com.csc.fsg.life.rest.encryption.InvalidEncryptedValueException;
import com.csc.fsg.life.rest.exception.InternalServerErrorException;

/* Modifications: T0247 */

@Component
public class EncryptionProvider
{
	static private EncryptionProvider instance = null;

	@Autowired
	private CustomPropertyManager propManager = null;

	static public EncryptionProvider getInstance()
	{
		return instance;
	}

	@PostConstruct
	private void init()
	{
		instance = this;
	}

	public String encrypt(String clearTextInput)
	{
		return encrypt(clearTextInput, false);
	}

	public String encrypt(String clearTextInput, boolean isUrlEncodingRequired)
	{
		if (clearTextInput == null)
			return null;

		try {
			String initializationVector = propManager.getInitializationVector();
			String encryptionKey = propManager.getEncryptionKey();

			IvParameterSpec initSpec = new IvParameterSpec(initializationVector.getBytes(StandardCharsets.UTF_8));
			SecretKeySpec keySpec = new SecretKeySpec(encryptionKey.getBytes(StandardCharsets.UTF_8), "AES");
			Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
			cipher.init(Cipher.ENCRYPT_MODE, keySpec, initSpec);

			byte[] encryptedBytes = cipher.doFinal(clearTextInput.getBytes(StandardCharsets.UTF_8));
			Encoder encoder = Base64.getUrlEncoder();
			String encryptedOutput = new String(encoder.encode(encryptedBytes), StandardCharsets.UTF_8);

			if (isUrlEncodingRequired)
				encryptedOutput = URLEncoder.encode(encryptedOutput, StandardCharsets.UTF_8.name());

			return encryptedOutput;
		}
		catch (GeneralSecurityException | UnsupportedEncodingException e) {
			throw new InternalServerErrorException(e);
		}
	}

	public String decrypt(String encryptedInput)
		throws InvalidEncryptedValueException
	{
		return decrypt(encryptedInput, true);
	}

	public String decrypt(String encryptedInput, boolean isUrlEncoded)
		throws InvalidEncryptedValueException
	{
		try {
			if (isUrlEncoded)
				encryptedInput = URLDecoder.decode(encryptedInput, StandardCharsets.UTF_8.name());

			String initializationVector = propManager.getInitializationVector();
			String encryptionKey = propManager.getEncryptionKey();

			IvParameterSpec initSpec = new IvParameterSpec(initializationVector.getBytes(StandardCharsets.UTF_8));
			SecretKeySpec keySpec = new SecretKeySpec(encryptionKey.getBytes(StandardCharsets.UTF_8), "AES");
			Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
			cipher.init(Cipher.DECRYPT_MODE, keySpec, initSpec);

			Decoder decoder = Base64.getUrlDecoder();
			byte[] encryptedBytes = decoder.decode(encryptedInput.getBytes(StandardCharsets.UTF_8));
			byte[] clearTextBytes = cipher.doFinal(encryptedBytes);
			return new String(clearTextBytes, StandardCharsets.UTF_8);
		}
		catch (UnsupportedEncodingException | IllegalArgumentException | IllegalBlockSizeException e) {
			throw new InvalidEncryptedValueException();
		}
		catch (GeneralSecurityException e) {
			throw new InternalServerErrorException(e);
		}
	}
}