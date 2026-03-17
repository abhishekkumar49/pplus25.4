package com.csc.fsg.life.webservices.handlers;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.Set;

import javax.xml.namespace.QName;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPMessage;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import jakarta.xml.ws.handler.MessageContext;
import jakarta.xml.ws.handler.soap.SOAPHandler;
import jakarta.xml.ws.handler.soap.SOAPMessageContext;

/* Modifications: ENH1247 */

public class SoapErrHandler implements SOAPHandler<SOAPMessageContext> {

	private static final String XG_FAULT_DIR = "XG_FAULT_DIR";
	private String trxFile;

	public SoapErrHandler(String trx) {
		this.setTrxInputFile(trx);
	}

	public boolean handleMessage(SOAPMessageContext mc) {
	/*	if (Boolean.FALSE.equals(mc.get(MessageContext.MESSAGE_OUTBOUND_PROPERTY))) {
			SOAPMessage sm = mc.getMessage();
			try {
				sm.writeTo(System.out);
			} catch (SOAPException e) {
				e.printStackTrace();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}*/
		
		return true;
	}

	public boolean handleFault(SOAPMessageContext mc) {
		if (Boolean.FALSE.equals(mc.get(MessageContext.MESSAGE_OUTBOUND_PROPERTY))) {
			SOAPMessage sm = mc.getMessage();
			String dir = (String) mc.get(XG_FAULT_DIR);
			File file = new File(dir);
			boolean dirExists = false;
			if (!file.exists()) {
				dirExists = file.mkdirs();
				dirExists = true;
			} else {
				dirExists = true;
			}
			if (!dirExists) {
				try {
					sm.writeTo(System.out);
				} catch (SOAPException e) {
					e.printStackTrace();
				} catch (IOException e) {
					e.printStackTrace();
				}
			} else {
				String soapFaultFileName = dir + "\\" + getFilename(getTrxInputFile()) + ".xml";
				try {
					ByteArrayOutputStream out = new ByteArrayOutputStream();
					sm.writeTo(out);
					String soapMsgStr = new String(out.toByteArray());
					String soapMsgStrFormatted = prettyFormat(soapMsgStr, 2);
					writeStringToFile(soapFaultFileName, soapMsgStrFormatted);

				} catch (SOAPException e) {
					e.printStackTrace();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}

		}
		return true;
	}

	public void close(MessageContext context) {
		// TODO Auto-generated method stub
		
	}

	public Set<QName> getHeaders() {
		// TODO Auto-generated method stub
		return null;
	}

	public void writeStringToFile(String fileName, String soapMsgStr) {
		FileWriter fr = null;
		try {
			fr = new FileWriter(fileName);
			fr.write(soapMsgStr);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			if (fr != null) {
				try {
					fr.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
	}

	public void setTrxInputFile(String trx) {
		this.trxFile = trx;
	}

	public String getTrxInputFile() {
		return trxFile;
	}

	public static String prettyFormat(String input, int indent) {
		try {
			Source xmlInput = new StreamSource(new StringReader(input));
			StringWriter stringWriter = new StringWriter();
			StreamResult xmlOutput = new StreamResult(stringWriter);
			TransformerFactory transformerFactory = TransformerFactory
					.newInstance();
			// transformerFactory.setAttribute("indent-number", indent);
			Transformer transformer = transformerFactory.newTransformer();
			transformer.setOutputProperty(OutputKeys.INDENT, "yes");
			transformer.transform(xmlInput, xmlOutput);
			return xmlOutput.getWriter().toString();
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	private String getFilename(String filename){
		 // Remove the extension.
	    int extensionIndex = filename.lastIndexOf(".");
	    if (extensionIndex == -1)
	        return filename;

	    return filename.substring(0, extensionIndex);

	}
}
