package com.csc.fsg.life.tools.pplusgen.copybook;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.xml.parsers.ParserConfigurationException;

import org.springframework.util.StringUtils;
import org.w3c.dom.Element;
import org.xml.sax.SAXException;

import com.csc.fsg.life.tools.FieldMetaData;
import com.csc.fsg.life.tools.copybook.CopyObjectGeneratorFromList;
import com.csc.fsg.life.tools.copybook.PropertyLoader;
import com.csc.fsg.life.tools.copybook.model.CopybookInfo;
import com.csc.fsg.life.tools.meta.MetaDataParser;

/* Modifications: T0127 */

public class PPlusCopyObjectGeneratorFromList
	extends CopyObjectGeneratorFromList
{
	public static void main(String[] args)
		throws Exception
	{
		if (!areArgumentsValid(args))
			return;

		PropertyLoader props = PropertyLoader.getInstance(args[0]);
		String copybookListFilename = args[1];
		// check validity of copybook lists and ensure at least one exists
		StringBuffer validCopybookListFilenameBuffer = new StringBuffer();
    	String[] pathComponents = copybookListFilename.split(";");
    	for (String pathComponent : pathComponents) {
			File file = new File(pathComponent);
			if (file.exists()) {
				validCopybookListFilenameBuffer.append(pathComponent);
				validCopybookListFilenameBuffer.append(";");
			}
		}
		
		String metadataFilename = args[2];
		String rootDir = args[3];
		PPlusCopyObjectGeneratorFromList gen = new PPlusCopyObjectGeneratorFromList(validCopybookListFilenameBuffer.toString(), metadataFilename, rootDir);

		try {
			gen.generate(props);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Override
	protected Map<String, FieldMetaData> parseMetadataFile(String metadataFileName)
		throws IOException, ParserConfigurationException, SAXException
	{
		Map<String, FieldMetaData> cumulativeMetadata = new HashMap<String, FieldMetaData>();

		// Parse all provided metadata files in reverse order, to ensure that
		// the data in files closer to the beginning of the list overrides data
		// in files further down the list, thus giving it higher precedence
		if (StringUtils.hasText(metadataFileName)) {
			String[] fileNames = metadataFileName.split(";");
			for (int i = fileNames.length - 1; i >= 0; i--) {
				Map<String, FieldMetaData> metadata = MetaDataParser.parse(fileNames[i]);
				cumulativeMetadata.putAll(metadata);
			}
		}

		return cumulativeMetadata;
	}

	public PPlusCopyObjectGeneratorFromList(String copybookListFilename, String metadataFilename, String rootDir)
	{
		super(copybookListFilename, metadataFilename, rootDir);
	}

	@Override
	protected void buildOptionalAttributes(CopybookInfo copybookInfo, Element element)
	{
		String internalNameSize = element.getAttribute("internalNameSize");
		String copybookName = copybookInfo.getName();
		int nameSizeLimit = copybookName.lastIndexOf(".");
		if (nameSizeLimit < 0)
			nameSizeLimit = copybookName.length();
		if (internalNameSize != null && internalNameSize.length() != 0)
			nameSizeLimit = Integer.parseInt(internalNameSize);
		copybookInfo.setInternalNameSize(nameSizeLimit);
	}
	
}
