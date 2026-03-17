package com.csc.fsg.life.cleanup.usecase;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.List;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/* Modifications: T0197 */

class UseCaseListHandler implements Runnable {
	private List<UseCaseInfo> useCaseInfoList;
	private String tag;

	public UseCaseListHandler(List<UseCaseInfo> useCaseInfoList, String tag) {
		this.useCaseInfoList = useCaseInfoList;
		this.tag = tag;
	}

	@Override
	public void run() {
		UseCaseIOHelper useCaseIOHelper = new UseCaseIOHelper();
		UseCase useCase = new UseCase();
		for (UseCaseInfo useCaseInfo : useCaseInfoList) {
			File file = new File(useCaseInfo.getUseCaseName());
			
			if (!file.exists() || !file.isFile()) {
				continue;
			}

			try {
				Document useCaseDocument = useCaseIOHelper.parseUseCase(useCaseInfo);
				useCaseDocument = useCase.removeTag(useCaseDocument, tag, useCaseInfo);

				NodeList historyNodes = useCaseDocument.getElementsByTagName("revision.history");
				Element history = (Element) historyNodes.item(0);
				Element modificationNode = useCaseDocument.createElement("modification");
				modificationNode.setAttribute("number", "T0197");
				history.appendChild(modificationNode);

				FileOutputStream outputStream = new FileOutputStream(useCaseInfo.getUseCaseOutputPath());
				OutputStreamWriter writer = new OutputStreamWriter(outputStream, "UTF-8");
				useCaseIOHelper.writeUseCase(useCaseDocument, writer);
			} catch (Exception ex) {
				System.out.println(ex.toString());
			}
		}
	}
}
